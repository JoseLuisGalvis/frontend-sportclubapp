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
import com.sportclub.app.data.db.entities.NoSocio;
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
public final class NoSocioDao_Impl implements NoSocioDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<NoSocio> __insertionAdapterOfNoSocio;

  private final EntityDeletionOrUpdateAdapter<NoSocio> __updateAdapterOfNoSocio;

  private final SharedSQLiteStatement __preparedStmtOfMarcarPagoCompletado;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStripeSession;

  public NoSocioDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfNoSocio = new EntityInsertionAdapter<NoSocio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `nosocio` (`id`,`personaId`,`habilitado`,`fechaVisita`,`fotoVisita`,`fotoTipo`,`stripeSessionId`,`stripePaymentIntentId`,`estadoPago`,`fechaPago`,`montoPago`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final NoSocio entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPersonaId());
        final int _tmp = entity.getHabilitado() ? 1 : 0;
        statement.bindLong(3, _tmp);
        if (entity.getFechaVisita() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getFechaVisita());
        }
        if (entity.getFotoVisita() == null) {
          statement.bindNull(5);
        } else {
          statement.bindBlob(5, entity.getFotoVisita());
        }
        if (entity.getFotoTipo() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getFotoTipo());
        }
        if (entity.getStripeSessionId() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getStripeSessionId());
        }
        if (entity.getStripePaymentIntentId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getStripePaymentIntentId());
        }
        statement.bindString(9, entity.getEstadoPago());
        if (entity.getFechaPago() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getFechaPago());
        }
        statement.bindDouble(11, entity.getMontoPago());
      }
    };
    this.__updateAdapterOfNoSocio = new EntityDeletionOrUpdateAdapter<NoSocio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `nosocio` SET `id` = ?,`personaId` = ?,`habilitado` = ?,`fechaVisita` = ?,`fotoVisita` = ?,`fotoTipo` = ?,`stripeSessionId` = ?,`stripePaymentIntentId` = ?,`estadoPago` = ?,`fechaPago` = ?,`montoPago` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final NoSocio entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPersonaId());
        final int _tmp = entity.getHabilitado() ? 1 : 0;
        statement.bindLong(3, _tmp);
        if (entity.getFechaVisita() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getFechaVisita());
        }
        if (entity.getFotoVisita() == null) {
          statement.bindNull(5);
        } else {
          statement.bindBlob(5, entity.getFotoVisita());
        }
        if (entity.getFotoTipo() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getFotoTipo());
        }
        if (entity.getStripeSessionId() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getStripeSessionId());
        }
        if (entity.getStripePaymentIntentId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getStripePaymentIntentId());
        }
        statement.bindString(9, entity.getEstadoPago());
        if (entity.getFechaPago() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getFechaPago());
        }
        statement.bindDouble(11, entity.getMontoPago());
        statement.bindLong(12, entity.getId());
      }
    };
    this.__preparedStmtOfMarcarPagoCompletado = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE nosocio SET estadoPago = 'Completado', stripePaymentIntentId = ?, fechaPago = ?, habilitado = 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateStripeSession = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE nosocio SET stripeSessionId = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final NoSocio noSocio, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfNoSocio.insertAndReturnId(noSocio);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final NoSocio noSocio, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfNoSocio.handle(noSocio);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object marcarPagoCompletado(final int id, final String paymentIntentId, final long ahora,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarcarPagoCompletado.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, paymentIntentId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, ahora);
        _argIndex = 3;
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
          __preparedStmtOfMarcarPagoCompletado.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStripeSession(final int id, final String sessionId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStripeSession.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, sessionId);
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
          __preparedStmtOfUpdateStripeSession.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getByPersonaId(final int personaId,
      final Continuation<? super NoSocio> $completion) {
    final String _sql = "SELECT * FROM nosocio WHERE personaId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, personaId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<NoSocio>() {
      @Override
      @Nullable
      public NoSocio call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPersonaId = CursorUtil.getColumnIndexOrThrow(_cursor, "personaId");
          final int _cursorIndexOfHabilitado = CursorUtil.getColumnIndexOrThrow(_cursor, "habilitado");
          final int _cursorIndexOfFechaVisita = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVisita");
          final int _cursorIndexOfFotoVisita = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoVisita");
          final int _cursorIndexOfFotoTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoTipo");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final int _cursorIndexOfEstadoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "estadoPago");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMontoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "montoPago");
          final NoSocio _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpPersonaId;
            _tmpPersonaId = _cursor.getInt(_cursorIndexOfPersonaId);
            final boolean _tmpHabilitado;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHabilitado);
            _tmpHabilitado = _tmp != 0;
            final Long _tmpFechaVisita;
            if (_cursor.isNull(_cursorIndexOfFechaVisita)) {
              _tmpFechaVisita = null;
            } else {
              _tmpFechaVisita = _cursor.getLong(_cursorIndexOfFechaVisita);
            }
            final byte[] _tmpFotoVisita;
            if (_cursor.isNull(_cursorIndexOfFotoVisita)) {
              _tmpFotoVisita = null;
            } else {
              _tmpFotoVisita = _cursor.getBlob(_cursorIndexOfFotoVisita);
            }
            final String _tmpFotoTipo;
            if (_cursor.isNull(_cursorIndexOfFotoTipo)) {
              _tmpFotoTipo = null;
            } else {
              _tmpFotoTipo = _cursor.getString(_cursorIndexOfFotoTipo);
            }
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
            final String _tmpEstadoPago;
            _tmpEstadoPago = _cursor.getString(_cursorIndexOfEstadoPago);
            final Long _tmpFechaPago;
            if (_cursor.isNull(_cursorIndexOfFechaPago)) {
              _tmpFechaPago = null;
            } else {
              _tmpFechaPago = _cursor.getLong(_cursorIndexOfFechaPago);
            }
            final double _tmpMontoPago;
            _tmpMontoPago = _cursor.getDouble(_cursorIndexOfMontoPago);
            _result = new NoSocio(_tmpId,_tmpPersonaId,_tmpHabilitado,_tmpFechaVisita,_tmpFotoVisita,_tmpFotoTipo,_tmpStripeSessionId,_tmpStripePaymentIntentId,_tmpEstadoPago,_tmpFechaPago,_tmpMontoPago);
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
  public Object getById(final int id, final Continuation<? super NoSocio> $completion) {
    final String _sql = "SELECT * FROM nosocio WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<NoSocio>() {
      @Override
      @Nullable
      public NoSocio call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPersonaId = CursorUtil.getColumnIndexOrThrow(_cursor, "personaId");
          final int _cursorIndexOfHabilitado = CursorUtil.getColumnIndexOrThrow(_cursor, "habilitado");
          final int _cursorIndexOfFechaVisita = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVisita");
          final int _cursorIndexOfFotoVisita = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoVisita");
          final int _cursorIndexOfFotoTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoTipo");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final int _cursorIndexOfEstadoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "estadoPago");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMontoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "montoPago");
          final NoSocio _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpPersonaId;
            _tmpPersonaId = _cursor.getInt(_cursorIndexOfPersonaId);
            final boolean _tmpHabilitado;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHabilitado);
            _tmpHabilitado = _tmp != 0;
            final Long _tmpFechaVisita;
            if (_cursor.isNull(_cursorIndexOfFechaVisita)) {
              _tmpFechaVisita = null;
            } else {
              _tmpFechaVisita = _cursor.getLong(_cursorIndexOfFechaVisita);
            }
            final byte[] _tmpFotoVisita;
            if (_cursor.isNull(_cursorIndexOfFotoVisita)) {
              _tmpFotoVisita = null;
            } else {
              _tmpFotoVisita = _cursor.getBlob(_cursorIndexOfFotoVisita);
            }
            final String _tmpFotoTipo;
            if (_cursor.isNull(_cursorIndexOfFotoTipo)) {
              _tmpFotoTipo = null;
            } else {
              _tmpFotoTipo = _cursor.getString(_cursorIndexOfFotoTipo);
            }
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
            final String _tmpEstadoPago;
            _tmpEstadoPago = _cursor.getString(_cursorIndexOfEstadoPago);
            final Long _tmpFechaPago;
            if (_cursor.isNull(_cursorIndexOfFechaPago)) {
              _tmpFechaPago = null;
            } else {
              _tmpFechaPago = _cursor.getLong(_cursorIndexOfFechaPago);
            }
            final double _tmpMontoPago;
            _tmpMontoPago = _cursor.getDouble(_cursorIndexOfMontoPago);
            _result = new NoSocio(_tmpId,_tmpPersonaId,_tmpHabilitado,_tmpFechaVisita,_tmpFotoVisita,_tmpFotoTipo,_tmpStripeSessionId,_tmpStripePaymentIntentId,_tmpEstadoPago,_tmpFechaPago,_tmpMontoPago);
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
  public Object getAll(final Continuation<? super List<NoSocio>> $completion) {
    final String _sql = "SELECT * FROM nosocio ORDER BY id ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<NoSocio>>() {
      @Override
      @NonNull
      public List<NoSocio> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPersonaId = CursorUtil.getColumnIndexOrThrow(_cursor, "personaId");
          final int _cursorIndexOfHabilitado = CursorUtil.getColumnIndexOrThrow(_cursor, "habilitado");
          final int _cursorIndexOfFechaVisita = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaVisita");
          final int _cursorIndexOfFotoVisita = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoVisita");
          final int _cursorIndexOfFotoTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoTipo");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final int _cursorIndexOfEstadoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "estadoPago");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMontoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "montoPago");
          final List<NoSocio> _result = new ArrayList<NoSocio>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final NoSocio _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpPersonaId;
            _tmpPersonaId = _cursor.getInt(_cursorIndexOfPersonaId);
            final boolean _tmpHabilitado;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHabilitado);
            _tmpHabilitado = _tmp != 0;
            final Long _tmpFechaVisita;
            if (_cursor.isNull(_cursorIndexOfFechaVisita)) {
              _tmpFechaVisita = null;
            } else {
              _tmpFechaVisita = _cursor.getLong(_cursorIndexOfFechaVisita);
            }
            final byte[] _tmpFotoVisita;
            if (_cursor.isNull(_cursorIndexOfFotoVisita)) {
              _tmpFotoVisita = null;
            } else {
              _tmpFotoVisita = _cursor.getBlob(_cursorIndexOfFotoVisita);
            }
            final String _tmpFotoTipo;
            if (_cursor.isNull(_cursorIndexOfFotoTipo)) {
              _tmpFotoTipo = null;
            } else {
              _tmpFotoTipo = _cursor.getString(_cursorIndexOfFotoTipo);
            }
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
            final String _tmpEstadoPago;
            _tmpEstadoPago = _cursor.getString(_cursorIndexOfEstadoPago);
            final Long _tmpFechaPago;
            if (_cursor.isNull(_cursorIndexOfFechaPago)) {
              _tmpFechaPago = null;
            } else {
              _tmpFechaPago = _cursor.getLong(_cursorIndexOfFechaPago);
            }
            final double _tmpMontoPago;
            _tmpMontoPago = _cursor.getDouble(_cursorIndexOfMontoPago);
            _item = new NoSocio(_tmpId,_tmpPersonaId,_tmpHabilitado,_tmpFechaVisita,_tmpFotoVisita,_tmpFotoTipo,_tmpStripeSessionId,_tmpStripePaymentIntentId,_tmpEstadoPago,_tmpFechaPago,_tmpMontoPago);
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
  public Object count(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM nosocio";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
