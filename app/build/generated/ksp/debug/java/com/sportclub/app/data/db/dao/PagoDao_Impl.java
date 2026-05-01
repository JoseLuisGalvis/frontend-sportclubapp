package com.sportclub.app.data.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.sportclub.app.data.db.entities.Pago;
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
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PagoDao_Impl implements PagoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Pago> __insertionAdapterOfPago;

  public PagoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPago = new EntityInsertionAdapter<Pago>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `pago` (`id`,`fechaPago`,`monto`,`metodoPago`,`cuotaId`,`socioId`,`numeroComprobante`,`observaciones`,`stripePaymentIntentId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Pago entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getFechaPago());
        statement.bindDouble(3, entity.getMonto());
        statement.bindString(4, entity.getMetodoPago());
        if (entity.getCuotaId() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getCuotaId());
        }
        statement.bindLong(6, entity.getSocioId());
        if (entity.getNumeroComprobante() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNumeroComprobante());
        }
        if (entity.getObservaciones() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getObservaciones());
        }
        if (entity.getStripePaymentIntentId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getStripePaymentIntentId());
        }
      }
    };
  }

  @Override
  public Object insert(final Pago pago, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPago.insertAndReturnId(pago);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getBySocio(final int socioId, final Continuation<? super List<Pago>> $completion) {
    final String _sql = "SELECT * FROM pago WHERE socioId = ? ORDER BY fechaPago DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, socioId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Pago>>() {
      @Override
      @NonNull
      public List<Pago> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfCuotaId = CursorUtil.getColumnIndexOrThrow(_cursor, "cuotaId");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfNumeroComprobante = CursorUtil.getColumnIndexOrThrow(_cursor, "numeroComprobante");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Pago> _result = new ArrayList<Pago>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Pago _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final long _tmpFechaPago;
            _tmpFechaPago = _cursor.getLong(_cursorIndexOfFechaPago);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final String _tmpMetodoPago;
            _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            final Integer _tmpCuotaId;
            if (_cursor.isNull(_cursorIndexOfCuotaId)) {
              _tmpCuotaId = null;
            } else {
              _tmpCuotaId = _cursor.getInt(_cursorIndexOfCuotaId);
            }
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final String _tmpNumeroComprobante;
            if (_cursor.isNull(_cursorIndexOfNumeroComprobante)) {
              _tmpNumeroComprobante = null;
            } else {
              _tmpNumeroComprobante = _cursor.getString(_cursorIndexOfNumeroComprobante);
            }
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Pago(_tmpId,_tmpFechaPago,_tmpMonto,_tmpMetodoPago,_tmpCuotaId,_tmpSocioId,_tmpNumeroComprobante,_tmpObservaciones,_tmpStripePaymentIntentId);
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
  public Object getAll(final Continuation<? super List<Pago>> $completion) {
    final String _sql = "SELECT * FROM pago ORDER BY fechaPago DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Pago>>() {
      @Override
      @NonNull
      public List<Pago> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMonto = CursorUtil.getColumnIndexOrThrow(_cursor, "monto");
          final int _cursorIndexOfMetodoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "metodoPago");
          final int _cursorIndexOfCuotaId = CursorUtil.getColumnIndexOrThrow(_cursor, "cuotaId");
          final int _cursorIndexOfSocioId = CursorUtil.getColumnIndexOrThrow(_cursor, "socioId");
          final int _cursorIndexOfNumeroComprobante = CursorUtil.getColumnIndexOrThrow(_cursor, "numeroComprobante");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final List<Pago> _result = new ArrayList<Pago>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Pago _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final long _tmpFechaPago;
            _tmpFechaPago = _cursor.getLong(_cursorIndexOfFechaPago);
            final double _tmpMonto;
            _tmpMonto = _cursor.getDouble(_cursorIndexOfMonto);
            final String _tmpMetodoPago;
            _tmpMetodoPago = _cursor.getString(_cursorIndexOfMetodoPago);
            final Integer _tmpCuotaId;
            if (_cursor.isNull(_cursorIndexOfCuotaId)) {
              _tmpCuotaId = null;
            } else {
              _tmpCuotaId = _cursor.getInt(_cursorIndexOfCuotaId);
            }
            final int _tmpSocioId;
            _tmpSocioId = _cursor.getInt(_cursorIndexOfSocioId);
            final String _tmpNumeroComprobante;
            if (_cursor.isNull(_cursorIndexOfNumeroComprobante)) {
              _tmpNumeroComprobante = null;
            } else {
              _tmpNumeroComprobante = _cursor.getString(_cursorIndexOfNumeroComprobante);
            }
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final String _tmpStripePaymentIntentId;
            if (_cursor.isNull(_cursorIndexOfStripePaymentIntentId)) {
              _tmpStripePaymentIntentId = null;
            } else {
              _tmpStripePaymentIntentId = _cursor.getString(_cursorIndexOfStripePaymentIntentId);
            }
            _item = new Pago(_tmpId,_tmpFechaPago,_tmpMonto,_tmpMetodoPago,_tmpCuotaId,_tmpSocioId,_tmpNumeroComprobante,_tmpObservaciones,_tmpStripePaymentIntentId);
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
