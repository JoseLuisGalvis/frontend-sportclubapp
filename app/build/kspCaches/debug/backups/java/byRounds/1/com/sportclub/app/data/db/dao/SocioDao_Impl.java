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
import com.sportclub.app.data.db.entities.Socio;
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
public final class SocioDao_Impl implements SocioDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Socio> __insertionAdapterOfSocio;

  private final EntityDeletionOrUpdateAdapter<Socio> __updateAdapterOfSocio;

  private final SharedSQLiteStatement __preparedStmtOfMarcarPagoCompletado;

  private final SharedSQLiteStatement __preparedStmtOfMarcarPagoCompletadoLocal;

  private final SharedSQLiteStatement __preparedStmtOfMarcarCarnetEntregado;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStripeSession;

  public SocioDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSocio = new EntityInsertionAdapter<Socio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `socio` (`nroSocio`,`personaId`,`fechaAlta`,`habilitado`,`aptoFisico`,`carnet`,`fotoCarnet`,`fotoTipo`,`stripeSessionId`,`stripePaymentIntentId`,`estadoPago`,`fechaPago`,`montoPago`,`carnetEntregado`,`fechaEntregaCarnet`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Socio entity) {
        statement.bindLong(1, entity.getNroSocio());
        statement.bindLong(2, entity.getPersonaId());
        statement.bindLong(3, entity.getFechaAlta());
        final int _tmp = entity.getHabilitado() ? 1 : 0;
        statement.bindLong(4, _tmp);
        final int _tmp_1 = entity.getAptoFisico() ? 1 : 0;
        statement.bindLong(5, _tmp_1);
        if (entity.getCarnet() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getCarnet());
        }
        if (entity.getFotoCarnet() == null) {
          statement.bindNull(7);
        } else {
          statement.bindBlob(7, entity.getFotoCarnet());
        }
        if (entity.getFotoTipo() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getFotoTipo());
        }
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
        statement.bindString(11, entity.getEstadoPago());
        if (entity.getFechaPago() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getFechaPago());
        }
        statement.bindDouble(13, entity.getMontoPago());
        final int _tmp_2 = entity.getCarnetEntregado() ? 1 : 0;
        statement.bindLong(14, _tmp_2);
        if (entity.getFechaEntregaCarnet() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getFechaEntregaCarnet());
        }
      }
    };
    this.__updateAdapterOfSocio = new EntityDeletionOrUpdateAdapter<Socio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `socio` SET `nroSocio` = ?,`personaId` = ?,`fechaAlta` = ?,`habilitado` = ?,`aptoFisico` = ?,`carnet` = ?,`fotoCarnet` = ?,`fotoTipo` = ?,`stripeSessionId` = ?,`stripePaymentIntentId` = ?,`estadoPago` = ?,`fechaPago` = ?,`montoPago` = ?,`carnetEntregado` = ?,`fechaEntregaCarnet` = ? WHERE `nroSocio` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Socio entity) {
        statement.bindLong(1, entity.getNroSocio());
        statement.bindLong(2, entity.getPersonaId());
        statement.bindLong(3, entity.getFechaAlta());
        final int _tmp = entity.getHabilitado() ? 1 : 0;
        statement.bindLong(4, _tmp);
        final int _tmp_1 = entity.getAptoFisico() ? 1 : 0;
        statement.bindLong(5, _tmp_1);
        if (entity.getCarnet() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getCarnet());
        }
        if (entity.getFotoCarnet() == null) {
          statement.bindNull(7);
        } else {
          statement.bindBlob(7, entity.getFotoCarnet());
        }
        if (entity.getFotoTipo() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getFotoTipo());
        }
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
        statement.bindString(11, entity.getEstadoPago());
        if (entity.getFechaPago() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getFechaPago());
        }
        statement.bindDouble(13, entity.getMontoPago());
        final int _tmp_2 = entity.getCarnetEntregado() ? 1 : 0;
        statement.bindLong(14, _tmp_2);
        if (entity.getFechaEntregaCarnet() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getFechaEntregaCarnet());
        }
        statement.bindLong(16, entity.getNroSocio());
      }
    };
    this.__preparedStmtOfMarcarPagoCompletado = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE socio SET estadoPago = 'Completado', stripePaymentIntentId = ?, fechaPago = ?, habilitado = 1 WHERE nroSocio = ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarcarPagoCompletadoLocal = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE socio SET estadoPago = 'Completado', fechaPago = ?, habilitado = 1 WHERE nroSocio = ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarcarCarnetEntregado = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE socio SET carnetEntregado = 1, carnet = ?, fechaEntregaCarnet = ? WHERE nroSocio = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateStripeSession = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE socio SET stripeSessionId = ? WHERE nroSocio = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final Socio socio, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfSocio.insertAndReturnId(socio);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Socio socio, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSocio.handle(socio);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object marcarPagoCompletado(final int nroSocio, final String paymentIntentId,
      final long ahora, final Continuation<? super Unit> $completion) {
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
        _stmt.bindLong(_argIndex, nroSocio);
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
  public Object marcarPagoCompletadoLocal(final int nroSocio, final long ahora,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarcarPagoCompletadoLocal.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, ahora);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, nroSocio);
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
          __preparedStmtOfMarcarPagoCompletadoLocal.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object marcarCarnetEntregado(final int nroSocio, final String codigo, final long ahora,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarcarCarnetEntregado.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, codigo);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, ahora);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, nroSocio);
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
          __preparedStmtOfMarcarCarnetEntregado.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStripeSession(final int nroSocio, final String sessionId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStripeSession.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, sessionId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, nroSocio);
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
  public Object getByPersonaId(final int personaId, final Continuation<? super Socio> $completion) {
    final String _sql = "SELECT * FROM socio WHERE personaId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, personaId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Socio>() {
      @Override
      @Nullable
      public Socio call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfNroSocio = CursorUtil.getColumnIndexOrThrow(_cursor, "nroSocio");
          final int _cursorIndexOfPersonaId = CursorUtil.getColumnIndexOrThrow(_cursor, "personaId");
          final int _cursorIndexOfFechaAlta = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaAlta");
          final int _cursorIndexOfHabilitado = CursorUtil.getColumnIndexOrThrow(_cursor, "habilitado");
          final int _cursorIndexOfAptoFisico = CursorUtil.getColumnIndexOrThrow(_cursor, "aptoFisico");
          final int _cursorIndexOfCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "carnet");
          final int _cursorIndexOfFotoCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoCarnet");
          final int _cursorIndexOfFotoTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoTipo");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final int _cursorIndexOfEstadoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "estadoPago");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMontoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "montoPago");
          final int _cursorIndexOfCarnetEntregado = CursorUtil.getColumnIndexOrThrow(_cursor, "carnetEntregado");
          final int _cursorIndexOfFechaEntregaCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaEntregaCarnet");
          final Socio _result;
          if (_cursor.moveToFirst()) {
            final int _tmpNroSocio;
            _tmpNroSocio = _cursor.getInt(_cursorIndexOfNroSocio);
            final int _tmpPersonaId;
            _tmpPersonaId = _cursor.getInt(_cursorIndexOfPersonaId);
            final long _tmpFechaAlta;
            _tmpFechaAlta = _cursor.getLong(_cursorIndexOfFechaAlta);
            final boolean _tmpHabilitado;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHabilitado);
            _tmpHabilitado = _tmp != 0;
            final boolean _tmpAptoFisico;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAptoFisico);
            _tmpAptoFisico = _tmp_1 != 0;
            final String _tmpCarnet;
            if (_cursor.isNull(_cursorIndexOfCarnet)) {
              _tmpCarnet = null;
            } else {
              _tmpCarnet = _cursor.getString(_cursorIndexOfCarnet);
            }
            final byte[] _tmpFotoCarnet;
            if (_cursor.isNull(_cursorIndexOfFotoCarnet)) {
              _tmpFotoCarnet = null;
            } else {
              _tmpFotoCarnet = _cursor.getBlob(_cursorIndexOfFotoCarnet);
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
            final boolean _tmpCarnetEntregado;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfCarnetEntregado);
            _tmpCarnetEntregado = _tmp_2 != 0;
            final Long _tmpFechaEntregaCarnet;
            if (_cursor.isNull(_cursorIndexOfFechaEntregaCarnet)) {
              _tmpFechaEntregaCarnet = null;
            } else {
              _tmpFechaEntregaCarnet = _cursor.getLong(_cursorIndexOfFechaEntregaCarnet);
            }
            _result = new Socio(_tmpNroSocio,_tmpPersonaId,_tmpFechaAlta,_tmpHabilitado,_tmpAptoFisico,_tmpCarnet,_tmpFotoCarnet,_tmpFotoTipo,_tmpStripeSessionId,_tmpStripePaymentIntentId,_tmpEstadoPago,_tmpFechaPago,_tmpMontoPago,_tmpCarnetEntregado,_tmpFechaEntregaCarnet);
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
  public Object getByNroSocio(final int nroSocio, final Continuation<? super Socio> $completion) {
    final String _sql = "SELECT * FROM socio WHERE nroSocio = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, nroSocio);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Socio>() {
      @Override
      @Nullable
      public Socio call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfNroSocio = CursorUtil.getColumnIndexOrThrow(_cursor, "nroSocio");
          final int _cursorIndexOfPersonaId = CursorUtil.getColumnIndexOrThrow(_cursor, "personaId");
          final int _cursorIndexOfFechaAlta = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaAlta");
          final int _cursorIndexOfHabilitado = CursorUtil.getColumnIndexOrThrow(_cursor, "habilitado");
          final int _cursorIndexOfAptoFisico = CursorUtil.getColumnIndexOrThrow(_cursor, "aptoFisico");
          final int _cursorIndexOfCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "carnet");
          final int _cursorIndexOfFotoCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoCarnet");
          final int _cursorIndexOfFotoTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoTipo");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final int _cursorIndexOfEstadoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "estadoPago");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMontoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "montoPago");
          final int _cursorIndexOfCarnetEntregado = CursorUtil.getColumnIndexOrThrow(_cursor, "carnetEntregado");
          final int _cursorIndexOfFechaEntregaCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaEntregaCarnet");
          final Socio _result;
          if (_cursor.moveToFirst()) {
            final int _tmpNroSocio;
            _tmpNroSocio = _cursor.getInt(_cursorIndexOfNroSocio);
            final int _tmpPersonaId;
            _tmpPersonaId = _cursor.getInt(_cursorIndexOfPersonaId);
            final long _tmpFechaAlta;
            _tmpFechaAlta = _cursor.getLong(_cursorIndexOfFechaAlta);
            final boolean _tmpHabilitado;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHabilitado);
            _tmpHabilitado = _tmp != 0;
            final boolean _tmpAptoFisico;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAptoFisico);
            _tmpAptoFisico = _tmp_1 != 0;
            final String _tmpCarnet;
            if (_cursor.isNull(_cursorIndexOfCarnet)) {
              _tmpCarnet = null;
            } else {
              _tmpCarnet = _cursor.getString(_cursorIndexOfCarnet);
            }
            final byte[] _tmpFotoCarnet;
            if (_cursor.isNull(_cursorIndexOfFotoCarnet)) {
              _tmpFotoCarnet = null;
            } else {
              _tmpFotoCarnet = _cursor.getBlob(_cursorIndexOfFotoCarnet);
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
            final boolean _tmpCarnetEntregado;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfCarnetEntregado);
            _tmpCarnetEntregado = _tmp_2 != 0;
            final Long _tmpFechaEntregaCarnet;
            if (_cursor.isNull(_cursorIndexOfFechaEntregaCarnet)) {
              _tmpFechaEntregaCarnet = null;
            } else {
              _tmpFechaEntregaCarnet = _cursor.getLong(_cursorIndexOfFechaEntregaCarnet);
            }
            _result = new Socio(_tmpNroSocio,_tmpPersonaId,_tmpFechaAlta,_tmpHabilitado,_tmpAptoFisico,_tmpCarnet,_tmpFotoCarnet,_tmpFotoTipo,_tmpStripeSessionId,_tmpStripePaymentIntentId,_tmpEstadoPago,_tmpFechaPago,_tmpMontoPago,_tmpCarnetEntregado,_tmpFechaEntregaCarnet);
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
  public Object getAll(final Continuation<? super List<Socio>> $completion) {
    final String _sql = "SELECT * FROM socio ORDER BY nroSocio ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Socio>>() {
      @Override
      @NonNull
      public List<Socio> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfNroSocio = CursorUtil.getColumnIndexOrThrow(_cursor, "nroSocio");
          final int _cursorIndexOfPersonaId = CursorUtil.getColumnIndexOrThrow(_cursor, "personaId");
          final int _cursorIndexOfFechaAlta = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaAlta");
          final int _cursorIndexOfHabilitado = CursorUtil.getColumnIndexOrThrow(_cursor, "habilitado");
          final int _cursorIndexOfAptoFisico = CursorUtil.getColumnIndexOrThrow(_cursor, "aptoFisico");
          final int _cursorIndexOfCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "carnet");
          final int _cursorIndexOfFotoCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoCarnet");
          final int _cursorIndexOfFotoTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoTipo");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final int _cursorIndexOfEstadoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "estadoPago");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMontoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "montoPago");
          final int _cursorIndexOfCarnetEntregado = CursorUtil.getColumnIndexOrThrow(_cursor, "carnetEntregado");
          final int _cursorIndexOfFechaEntregaCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaEntregaCarnet");
          final List<Socio> _result = new ArrayList<Socio>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Socio _item;
            final int _tmpNroSocio;
            _tmpNroSocio = _cursor.getInt(_cursorIndexOfNroSocio);
            final int _tmpPersonaId;
            _tmpPersonaId = _cursor.getInt(_cursorIndexOfPersonaId);
            final long _tmpFechaAlta;
            _tmpFechaAlta = _cursor.getLong(_cursorIndexOfFechaAlta);
            final boolean _tmpHabilitado;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHabilitado);
            _tmpHabilitado = _tmp != 0;
            final boolean _tmpAptoFisico;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAptoFisico);
            _tmpAptoFisico = _tmp_1 != 0;
            final String _tmpCarnet;
            if (_cursor.isNull(_cursorIndexOfCarnet)) {
              _tmpCarnet = null;
            } else {
              _tmpCarnet = _cursor.getString(_cursorIndexOfCarnet);
            }
            final byte[] _tmpFotoCarnet;
            if (_cursor.isNull(_cursorIndexOfFotoCarnet)) {
              _tmpFotoCarnet = null;
            } else {
              _tmpFotoCarnet = _cursor.getBlob(_cursorIndexOfFotoCarnet);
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
            final boolean _tmpCarnetEntregado;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfCarnetEntregado);
            _tmpCarnetEntregado = _tmp_2 != 0;
            final Long _tmpFechaEntregaCarnet;
            if (_cursor.isNull(_cursorIndexOfFechaEntregaCarnet)) {
              _tmpFechaEntregaCarnet = null;
            } else {
              _tmpFechaEntregaCarnet = _cursor.getLong(_cursorIndexOfFechaEntregaCarnet);
            }
            _item = new Socio(_tmpNroSocio,_tmpPersonaId,_tmpFechaAlta,_tmpHabilitado,_tmpAptoFisico,_tmpCarnet,_tmpFotoCarnet,_tmpFotoTipo,_tmpStripeSessionId,_tmpStripePaymentIntentId,_tmpEstadoPago,_tmpFechaPago,_tmpMontoPago,_tmpCarnetEntregado,_tmpFechaEntregaCarnet);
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
  public Object getSociosConPagoCompletado(final Continuation<? super List<Socio>> $completion) {
    final String _sql = "SELECT * FROM socio WHERE estadoPago = 'Completado' ORDER BY fechaPago ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Socio>>() {
      @Override
      @NonNull
      public List<Socio> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfNroSocio = CursorUtil.getColumnIndexOrThrow(_cursor, "nroSocio");
          final int _cursorIndexOfPersonaId = CursorUtil.getColumnIndexOrThrow(_cursor, "personaId");
          final int _cursorIndexOfFechaAlta = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaAlta");
          final int _cursorIndexOfHabilitado = CursorUtil.getColumnIndexOrThrow(_cursor, "habilitado");
          final int _cursorIndexOfAptoFisico = CursorUtil.getColumnIndexOrThrow(_cursor, "aptoFisico");
          final int _cursorIndexOfCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "carnet");
          final int _cursorIndexOfFotoCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoCarnet");
          final int _cursorIndexOfFotoTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoTipo");
          final int _cursorIndexOfStripeSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripeSessionId");
          final int _cursorIndexOfStripePaymentIntentId = CursorUtil.getColumnIndexOrThrow(_cursor, "stripePaymentIntentId");
          final int _cursorIndexOfEstadoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "estadoPago");
          final int _cursorIndexOfFechaPago = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaPago");
          final int _cursorIndexOfMontoPago = CursorUtil.getColumnIndexOrThrow(_cursor, "montoPago");
          final int _cursorIndexOfCarnetEntregado = CursorUtil.getColumnIndexOrThrow(_cursor, "carnetEntregado");
          final int _cursorIndexOfFechaEntregaCarnet = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaEntregaCarnet");
          final List<Socio> _result = new ArrayList<Socio>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Socio _item;
            final int _tmpNroSocio;
            _tmpNroSocio = _cursor.getInt(_cursorIndexOfNroSocio);
            final int _tmpPersonaId;
            _tmpPersonaId = _cursor.getInt(_cursorIndexOfPersonaId);
            final long _tmpFechaAlta;
            _tmpFechaAlta = _cursor.getLong(_cursorIndexOfFechaAlta);
            final boolean _tmpHabilitado;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHabilitado);
            _tmpHabilitado = _tmp != 0;
            final boolean _tmpAptoFisico;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAptoFisico);
            _tmpAptoFisico = _tmp_1 != 0;
            final String _tmpCarnet;
            if (_cursor.isNull(_cursorIndexOfCarnet)) {
              _tmpCarnet = null;
            } else {
              _tmpCarnet = _cursor.getString(_cursorIndexOfCarnet);
            }
            final byte[] _tmpFotoCarnet;
            if (_cursor.isNull(_cursorIndexOfFotoCarnet)) {
              _tmpFotoCarnet = null;
            } else {
              _tmpFotoCarnet = _cursor.getBlob(_cursorIndexOfFotoCarnet);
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
            final boolean _tmpCarnetEntregado;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfCarnetEntregado);
            _tmpCarnetEntregado = _tmp_2 != 0;
            final Long _tmpFechaEntregaCarnet;
            if (_cursor.isNull(_cursorIndexOfFechaEntregaCarnet)) {
              _tmpFechaEntregaCarnet = null;
            } else {
              _tmpFechaEntregaCarnet = _cursor.getLong(_cursorIndexOfFechaEntregaCarnet);
            }
            _item = new Socio(_tmpNroSocio,_tmpPersonaId,_tmpFechaAlta,_tmpHabilitado,_tmpAptoFisico,_tmpCarnet,_tmpFotoCarnet,_tmpFotoTipo,_tmpStripeSessionId,_tmpStripePaymentIntentId,_tmpEstadoPago,_tmpFechaPago,_tmpMontoPago,_tmpCarnetEntregado,_tmpFechaEntregaCarnet);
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
    final String _sql = "SELECT COUNT(*) FROM socio";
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
