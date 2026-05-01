package com.sportclub.app.data.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.sportclub.app.data.db.entities.Cuota;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CuotaDao_Impl implements CuotaDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Cuota> __insertionAdapterOfCuota;

  private final EntityDeletionOrUpdateAdapter<Cuota> __updateAdapterOfCuota;

  private final SharedSQLiteStatement __preparedStmtOfActualizarVencidas;

  private final SharedSQLiteStatement __preparedStmtOfMarcarPagada;

  public CuotaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCuota = new EntityInsertionAdapter<Cuota>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `cuota` (`id`,`socioId`,`monto`,`fechaVencimiento`,`estado`,`tipoCuota`,`metodoPago`,`fechaCreacion`,`stripeSessionId`,`stripePaymentIntentId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Cuota entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getSocioId());
        statement.bindDouble(3, entity.getMonto());
        statement.bindLong(4, entity.getFechaVencimiento());
        statement.bindString(5, entity.getEstado());
        statement.bindString(6, entity.getTipoCuota());
        if (entity.getMetodoPago() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getMetodoPago());
        }
        statement.bindLong(8, entity.getFechaCreacion());
        if (entity.getStripeSessionId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getStripeSessionId());
        }
        if (entity.getStripePaymentIntentId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getStripePaymentIntentId());
        }
      }
    };
    this.__updateAdapterOfCuota = new EntityDeletionOrUpdateAdapter<Cuota>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `cuota` SET `id` = ?,`socioId` = ?,`monto` = ?,`fechaVencimiento` = ?,`estado` = ?,`tipoCuota` = ?,`metodoPago` = ?,`fechaCreacion` = ?,`stripeSessionId` = ?,`stripePaymentIntentId` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Cuota entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getSocioId());
        statement.bindDouble(3, entity.getMonto());
        statement.bindLong(4, entity.getFechaVencimiento());
        statement.bindString(5, entity.getEstado());
        statement.bindString(6, entity.getTipoCuota());
        if (entity.getMetodoPago() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getMetodoPago());
        }
        statement.bindLong(8, entity.getFechaCreacion());
        if (entity.getStripeSessionId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getStripeSessionId());
        }
        if (entity.getStripePaymentIntentId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getStripePaymentIntentId());
        }
        statement.bindLong(11, entity.getId());
      }
    };
    this.__preparedStmtOfActualizarVencidas = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE cuota SET estado = 'Vencida' WHERE estado = 'Pendiente' AND fechaVencimiento < ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarcarPagada = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE cuota SET estado = 'Pagada', metodoPago = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final Cuota cuota, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCuota.insertAndReturnId(cuota);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Cuota cuota, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCuota.handle(cuota);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object actualizarVencidas(final long ahora,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfActualizarVencidas.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, ahora);
        try {
          __db.beginTransaction();
          try {
            final Integer _result = _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfActualizarVencidas.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object marcarPagada(final int id, final String metodo,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarcarPagada.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, metodo);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfMarcarPagada.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final int id, final Continuation<? super Cuota> $completion) {
    final String _sql = "SELECT * FROM cuota WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Cuota>() {
      @Override
      @Nullable
      public Cuota call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfFechaVencimiento = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVencimiento");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfTipoCuota = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoCuota");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final Cuota _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final long _tmpFechaVencimiento;
            _tmpFechaVencimiento = _cursor.getLong(_cursorIndexOfFechaVencimiento);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpTipoCuota;
            _tmpTipoCuota = _cursor.getString(_cursorIndexOfTipoCuota);
            final String _tmpMetodoPago;
            if (_cursor.isNull(_cursorIndexOfMetodoPago)) {
              _tmpMetodoPago = null;
            } else {
              _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            }
            final long _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getLong(_cursorIndexOfFechaCreacion);
            final String _tmpStripeSessionId;
            if (_cursor.isNull(_cursorIndexOfStripeSessionId)) {
              _tmpStripeSessionId = null;
            } else {
              _tmpStripeSessionId = _cursor.getString(_cursorIndexOfStripeSessionId);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _result = new Cuota(_tmpId,_tmpSocioId,_tmpMonto,_tmpFechaVencimiento,_tmpEstado,_tmpTipoCuota,_tmpMetodoPago,_tmpFechaCreacion,_tmpStripeSessionId,_tmpStripePaymentIntentId);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getBySocio(final int socioId, final Continuation<? super List<Cuota>> $completion) {
    final String _sql = "SELECT * FROM cuota WHERE socioId = ? ORDER BY fechaVencimiento ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, socioId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Cuota>>() {
      @Override
      @NonNull
      public List<Cuota> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfFechaVencimiento = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVencimiento");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfTipoCuota = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoCuota");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Cuota> _result = new ArrayList<Cuota>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Cuota _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final long _tmpFechaVencimiento;
            _tmpFechaVencimiento = _cursor.getLong(_cursorIndexOfFechaVencimiento);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpTipoCuota;
            _tmpTipoCuota = _cursor.getString(_cursorIndexOfTipoCuota);
            final String _tmpMetodoPago;
            if (_cursor.isNull(_cursorIndexOfMetodoPago)) {
              _tmpMetodoPago = null;
            } else {
              _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            }
            final long _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getLong(_cursorIndexOfFechaCreacion);
            final String _tmpStripeSessionId;
            if (_cursor.isNull(_cursorIndexOfStripeSessionId)) {
              _tmpStripeSessionId = null;
            } else {
              _tmpStripeSessionId = _cursor.getString(_cursorIndexOfStripeSessionId);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Cuota(_tmpId,_tmpSocioId,_tmpMonto,_tmpFechaVencimiento,_tmpEstado,_tmpTipoCuota,_tmpMetodoPago,_tmpFechaCreacion,_tmpStripeSessionId,_tmpStripePaymentIntentId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getImpagas(final Continuation<? super List<Cuota>> $completion) {
    final String _sql = "SELECT * FROM cuota WHERE estado IN ('Pendiente','Vencida') ORDER BY fechaVencimiento ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Cuota>>() {
      @Override
      @NonNull
      public List<Cuota> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfFechaVencimiento = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVencimiento");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfTipoCuota = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoCuota");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Cuota> _result = new ArrayList<Cuota>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Cuota _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final long _tmpFechaVencimiento;
            _tmpFechaVencimiento = _cursor.getLong(_cursorIndexOfFechaVencimiento);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpTipoCuota;
            _tmpTipoCuota = _cursor.getString(_cursorIndexOfTipoCuota);
            final String _tmpMetodoPago;
            if (_cursor.isNull(_cursorIndexOfMetodoPago)) {
              _tmpMetodoPago = null;
            } else {
              _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            }
            final long _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getLong(_cursorIndexOfFechaCreacion);
            final String _tmpStripeSessionId;
            if (_cursor.isNull(_cursorIndexOfStripeSessionId)) {
              _tmpStripeSessionId = null;
            } else {
              _tmpStripeSessionId = _cursor.getString(_cursorIndexOfStripeSessionId);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Cuota(_tmpId,_tmpSocioId,_tmpMonto,_tmpFechaVencimiento,_tmpEstado,_tmpTipoCuota,_tmpMetodoPago,_tmpFechaCreacion,_tmpStripeSessionId,_tmpStripePaymentIntentId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getPendientes(final Continuation<? super List<Cuota>> $completion) {
    final String _sql = "SELECT * FROM cuota WHERE estado = 'Pendiente' ORDER BY fechaVencimiento ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Cuota>>() {
      @Override
      @NonNull
      public List<Cuota> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfFechaVencimiento = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVencimiento");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfTipoCuota = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoCuota");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Cuota> _result = new ArrayList<Cuota>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Cuota _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final long _tmpFechaVencimiento;
            _tmpFechaVencimiento = _cursor.getLong(_cursorIndexOfFechaVencimiento);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpTipoCuota;
            _tmpTipoCuota = _cursor.getString(_cursorIndexOfTipoCuota);
            final String _tmpMetodoPago;
            if (_cursor.isNull(_cursorIndexOfMetodoPago)) {
              _tmpMetodoPago = null;
            } else {
              _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            }
            final long _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getLong(_cursorIndexOfFechaCreacion);
            final String _tmpStripeSessionId;
            if (_cursor.isNull(_cursorIndexOfStripeSessionId)) {
              _tmpStripeSessionId = null;
            } else {
              _tmpStripeSessionId = _cursor.getString(_cursorIndexOfStripeSessionId);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Cuota(_tmpId,_tmpSocioId,_tmpMonto,_tmpFechaVencimiento,_tmpEstado,_tmpTipoCuota,_tmpMetodoPago,_tmpFechaCreacion,_tmpStripeSessionId,_tmpStripePaymentIntentId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getVencidas(final long hoy, final Continuation<? super List<Cuota>> $completion) {
    final String _sql = "SELECT * FROM cuota WHERE estado IN ('Pendiente','Vencida') AND fechaVencimiento < ? ORDER BY fechaVencimiento ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, hoy);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Cuota>>() {
      @Override
      @NonNull
      public List<Cuota> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfFechaVencimiento = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVencimiento");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfTipoCuota = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoCuota");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Cuota> _result = new ArrayList<Cuota>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Cuota _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final long _tmpFechaVencimiento;
            _tmpFechaVencimiento = _cursor.getLong(_cursorIndexOfFechaVencimiento);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpTipoCuota;
            _tmpTipoCuota = _cursor.getString(_cursorIndexOfTipoCuota);
            final String _tmpMetodoPago;
            if (_cursor.isNull(_cursorIndexOfMetodoPago)) {
              _tmpMetodoPago = null;
            } else {
              _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            }
            final long _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getLong(_cursorIndexOfFechaCreacion);
            final String _tmpStripeSessionId;
            if (_cursor.isNull(_cursorIndexOfStripeSessionId)) {
              _tmpStripeSessionId = null;
            } else {
              _tmpStripeSessionId = _cursor.getString(_cursorIndexOfStripeSessionId);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Cuota(_tmpId,_tmpSocioId,_tmpMonto,_tmpFechaVencimiento,_tmpEstado,_tmpTipoCuota,_tmpMetodoPago,_tmpFechaCreacion,_tmpStripeSessionId,_tmpStripePaymentIntentId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getQueVencenHoy(final long hoyInicio, final long hoyFin,
      final Continuation<? super List<Cuota>> $completion) {
    final String _sql = "SELECT * FROM cuota WHERE estado = 'Pendiente' AND fechaVencimiento >= ? AND fechaVencimiento <= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, hoyInicio);
    _argIndex = 2;
    _statement.bindLong(_argIndex, hoyFin);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Cuota>>() {
      @Override
      @NonNull
      public List<Cuota> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfFechaVencimiento = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVencimiento");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfTipoCuota = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoCuota");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Cuota> _result = new ArrayList<Cuota>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Cuota _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final long _tmpFechaVencimiento;
            _tmpFechaVencimiento = _cursor.getLong(_cursorIndexOfFechaVencimiento);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpTipoCuota;
            _tmpTipoCuota = _cursor.getString(_cursorIndexOfTipoCuota);
            final String _tmpMetodoPago;
            if (_cursor.isNull(_cursorIndexOfMetodoPago)) {
              _tmpMetodoPago = null;
            } else {
              _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            }
            final long _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getLong(_cursorIndexOfFechaCreacion);
            final String _tmpStripeSessionId;
            if (_cursor.isNull(_cursorIndexOfStripeSessionId)) {
              _tmpStripeSessionId = null;
            } else {
              _tmpStripeSessionId = _cursor.getString(_cursorIndexOfStripeSessionId);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Cuota(_tmpId,_tmpSocioId,_tmpMonto,_tmpFechaVencimiento,_tmpEstado,_tmpTipoCuota,_tmpMetodoPago,_tmpFechaCreacion,_tmpStripeSessionId,_tmpStripePaymentIntentId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object countVencidasPorSocio(final int socioId, final long ahora,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM cuota WHERE socioId = ? AND estado IN ('Pendiente','Vencida') AND fechaVencimiento < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, socioId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, ahora);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAll(final Continuation<? super List<Cuota>> $completion) {
    final String _sql = "SELECT * FROM cuota ORDER BY fechaVencimiento ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Cuota>>() {
      @Override
      @NonNull
      public List<Cuota> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfFechaVencimiento = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVencimiento");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfTipoCuota = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoCuota");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Cuota> _result = new ArrayList<Cuota>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Cuota _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final long _tmpFechaVencimiento;
            _tmpFechaVencimiento = _cursor.getLong(_cursorIndexOfFechaVencimiento);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpTipoCuota;
            _tmpTipoCuota = _cursor.getString(_cursorIndexOfTipoCuota);
            final String _tmpMetodoPago;
            if (_cursor.isNull(_cursorIndexOfMetodoPago)) {
              _tmpMetodoPago = null;
            } else {
              _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            }
            final long _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getLong(_cursorIndexOfFechaCreacion);
            final String _tmpStripeSessionId;
            if (_cursor.isNull(_cursorIndexOfStripeSessionId)) {
              _tmpStripeSessionId = null;
            } else {
              _tmpStripeSessionId = _cursor.getString(_cursorIndexOfStripeSessionId);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Cuota(_tmpId,_tmpSocioId,_tmpMonto,_tmpFechaVencimiento,_tmpEstado,_tmpTipoCuota,_tmpMetodoPago,_tmpFechaCreacion,_tmpStripeSessionId,_tmpStripePaymentIntentId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
