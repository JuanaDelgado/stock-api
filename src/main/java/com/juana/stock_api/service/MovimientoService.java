package com.juana.stock_api.service;

import com.juana.stock_api.dto.EntradaRequest;
import com.juana.stock_api.dto.MovimientoResponse;
import com.juana.stock_api.dto.SalidaRequest;
import com.juana.stock_api.dto.TransferenciaRequest;
import com.juana.stock_api.exception.ReglaNegocioException;
import com.juana.stock_api.exception.StockInsuficienteException;
import com.juana.stock_api.mapper.MovimientoMapper;
import com.juana.stock_api.model.*;
import com.juana.stock_api.repository.MovimientoRepository;
import com.juana.stock_api.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MovimientoService {

    private static final LocalDateTime FECHA_MINIMA = LocalDateTime.of(2000, 1, 1, 0, 0);
    private static final LocalDateTime FECHA_MAXIMA = LocalDateTime.of(2999, 12, 31, 23, 59);

    private final MovimientoRepository movimientoRepository;
    private final StockRepository stockRepository;
    private final ProductoService productoService;
    private final DepositoService depositoService;
    private final MovimientoMapper movimientoMapper;

    @Transactional
    public MovimientoResponse registrarEntrada(EntradaRequest request) {
        Producto producto = obtenerProductoActivo(request.productoId());
        Deposito deposito = depositoService.buscarPorId(request.depositoId());

        sumar(producto, deposito, request.cantidad());

        return guardar(TipoMovimiento.ENTRADA, producto, null, deposito,
                request.cantidad(), request.motivo());
    }

    @Transactional
    public MovimientoResponse registrarSalida(SalidaRequest request) {
        Producto producto = obtenerProductoActivo(request.productoId());
        Deposito deposito = depositoService.buscarPorId(request.depositoId());

        restar(producto, deposito, request.cantidad());

        return guardar(TipoMovimiento.SALIDA, producto, deposito, null,
                request.cantidad(), request.motivo());
    }

    @Transactional
    public MovimientoResponse registrarTransferencia(TransferenciaRequest request) {
        if (request.depositoOrigenId().equals(request.depositoDestinoId())) {
            throw new ReglaNegocioException("El depósito de origen y el de destino tienen que ser distintos");
        }
        Producto producto = obtenerProductoActivo(request.productoId());
        Deposito origen = depositoService.buscarPorId(request.depositoOrigenId());
        Deposito destino = depositoService.buscarPorId(request.depositoDestinoId());

        restar(producto, origen, request.cantidad());
        sumar(producto, destino, request.cantidad());

        return guardar(TipoMovimiento.TRANSFERENCIA, producto, origen, destino,
                request.cantidad(), request.motivo());
    }

    @Transactional(readOnly = true)
    public Page<MovimientoResponse> buscar(Long productoId, TipoMovimiento tipo,
                                           LocalDateTime desde, LocalDateTime hasta,
                                           Pageable pageable) {
        LocalDateTime inicio = (desde == null) ? FECHA_MINIMA : desde;
        LocalDateTime fin = (hasta == null) ? FECHA_MAXIMA : hasta;
        return movimientoRepository.buscar(productoId, tipo, inicio, fin, pageable)
                .map(movimientoMapper::toResponse);
    }

    private Producto obtenerProductoActivo(Long productoId) {
        Producto producto = productoService.obtener(productoId);
        if (!producto.getActivo()) {
            throw new ReglaNegocioException("El producto " + producto.getSku()
                    + " está desactivado y no admite movimientos");
        }
        return producto;
    }

    private void sumar(Producto producto, Deposito deposito, int cantidad) {
        Stock stock = stockRepository.findByProductoIdAndDepositoId(producto.getId(), deposito.getId())
                .orElseGet(() -> new Stock(null, producto, deposito, 0, null));
        stock.setCantidad(stock.getCantidad() + cantidad);
        stockRepository.save(stock);
    }

    private void restar(Producto producto, Deposito deposito, int cantidad) {
        Stock stock = stockRepository.findByProductoIdAndDepositoId(producto.getId(), deposito.getId())
                .orElseThrow(() -> new StockInsuficienteException(
                        producto.getSku(), deposito.getNombre(), 0, cantidad));
        if (stock.getCantidad() < cantidad) {
            throw new StockInsuficienteException(
                    producto.getSku(), deposito.getNombre(), stock.getCantidad(), cantidad);
        }
        stock.setCantidad(stock.getCantidad() - cantidad);
    }

    private MovimientoResponse guardar(TipoMovimiento tipo, Producto producto,
                                       Deposito origen, Deposito destino,
                                       int cantidad, String motivo) {
        Movimiento movimiento = new Movimiento(null, tipo, producto, origen, destino,
                cantidad, LocalDateTime.now(), motivo);
        return movimientoMapper.toResponse(movimientoRepository.save(movimiento));
    }
}
