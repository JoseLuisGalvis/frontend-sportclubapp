package com.sportclub.app.data.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.sportclub.app.data.db.dao.CuotaDao;
import com.sportclub.app.data.db.dao.CuotaDao_Impl;
import com.sportclub.app.data.db.dao.NoSocioDao;
import com.sportclub.app.data.db.dao.NoSocioDao_Impl;
import com.sportclub.app.data.db.dao.PagoDao;
import com.sportclub.app.data.db.dao.PagoDao_Impl;
import com.sportclub.app.data.db.dao.PersonaDao;
import com.sportclub.app.data.db.dao.PersonaDao_Impl;
import com.sportclub.app.data.db.dao.SocioDao;
import com.sportclub.app.data.db.dao.SocioDao_Impl;
import com.sportclub.app.data.db.dao.UsuarioDao;
import com.sportclub.app.data.db.dao.UsuarioDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SportClubDatabase_Impl extends SportClubDatabase {
  private volatile PersonaDao _personaDao;

  private volatile UsuarioDao _usuarioDao;

  private volatile SocioDao _socioDao;

  private volatile NoSocioDao _noSocioDao;

  private volatile CuotaDao _cuotaDao;

  private volatile PagoDao _pagoDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `persona` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT NOT NULL, `apellido` TEXT NOT NULL, `dni` TEXT NOT NULL, `telefono` TEXT, `email` TEXT, `tipoPersona` TEXT NOT NULL, `fechaRegistro` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_persona_dni` ON `persona` (`dni`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `usuario` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `username` TEXT NOT NULL, `password` TEXT NOT NULL, `rol` TEXT NOT NULL, `activo` INTEGER NOT NULL, `personaId` INTEGER, `fechaCreacion` INTEGER NOT NULL, FOREIGN KEY(`personaId`) REFERENCES `persona`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_usuario_username` ON `usuario` (`username`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_usuario_personaId` ON `usuario` (`personaId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `socio` (`nroSocio` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `personaId` INTEGER NOT NULL, `fechaAlta` INTEGER NOT NULL, `habilitado` INTEGER NOT NULL, `aptoFisico` INTEGER NOT NULL, `carnet` TEXT, `fotoCarnet` BLOB, `fotoTipo` TEXT, `stripeSessionId` TEXT, `stripePaymentIntentId` TEXT, `estadoPago` TEXT NOT NULL, `fechaPago` INTEGER, `montoPago` REAL NOT NULL, `carnetEntregado` INTEGER NOT NULL, `fechaEntregaCarnet` INTEGER, FOREIGN KEY(`personaId`) REFERENCES `persona`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_socio_personaId` ON `socio` (`personaId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `nosocio` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `personaId` INTEGER NOT NULL, `habilitado` INTEGER NOT NULL, `fechaVisita` INTEGER, `fotoVisita` BLOB, `fotoTipo` TEXT, `stripeSessionId` TEXT, `stripePaymentIntentId` TEXT, `estadoPago` TEXT NOT NULL, `fechaPago` INTEGER, `montoPago` REAL NOT NULL, FOREIGN KEY(`personaId`) REFERENCES `persona`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_nosocio_personaId` ON `nosocio` (`personaId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `cuota` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `socioId` INTEGER NOT NULL, `monto` REAL NOT NULL, `fechaVencimiento` INTEGER NOT NULL, `estado` TEXT NOT NULL, `tipoCuota` TEXT NOT NULL, `metodoPago` TEXT, `fechaCreacion` INTEGER NOT NULL, `stripeSessionId` TEXT, `stripePaymentIntentId` TEXT, FOREIGN KEY(`socioId`) REFERENCES `socio`(`nroSocio`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_cuota_socioId` ON `cuota` (`socioId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_cuota_estado` ON `cuota` (`estado`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_cuota_fechaVencimiento` ON `cuota` (`fechaVencimiento`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `pago` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `fechaPago` INTEGER NOT NULL, `monto` REAL NOT NULL, `metodoPago` TEXT NOT NULL, `cuotaId` INTEGER, `socioId` INTEGER NOT NULL, `numeroComprobante` TEXT, `observaciones` TEXT, `stripePaymentIntentId` TEXT, FOREIGN KEY(`socioId`) REFERENCES `socio`(`nroSocio`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`cuotaId`) REFERENCES `cuota`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_pago_socioId` ON `pago` (`socioId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_pago_cuotaId` ON `pago` (`cuotaId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7198095e4d3c6f4d6e6d277e9a08754a')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `persona`");
        db.execSQL("DROP TABLE IF EXISTS `usuario`");
        db.execSQL("DROP TABLE IF EXISTS `socio`");
        db.execSQL("DROP TABLE IF EXISTS `nosocio`");
        db.execSQL("DROP TABLE IF EXISTS `cuota`");
        db.execSQL("DROP TABLE IF EXISTS `pago`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsPersona = new HashMap<String, TableInfo.Column>(8);
        _columnsPersona.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersona.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersona.put("apellido", new TableInfo.Column("apellido", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersona.put("dni", new TableInfo.Column("dni", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersona.put("telefono", new TableInfo.Column("telefono", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersona.put("email", new TableInfo.Column("email", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersona.put("tipoPersona", new TableInfo.Column("tipoPersona", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersona.put("fechaRegistro", new TableInfo.Column("fechaRegistro", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPersona = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPersona = new HashSet<TableInfo.Index>(1);
        _indicesPersona.add(new TableInfo.Index("index_persona_dni", true, Arrays.asList("dni"), Arrays.asList("ASC")));
        final TableInfo _infoPersona = new TableInfo("persona", _columnsPersona, _foreignKeysPersona, _indicesPersona);
        final TableInfo _existingPersona = TableInfo.read(db, "persona");
        if (!_infoPersona.equals(_existingPersona)) {
          return new RoomOpenHelper.ValidationResult(false, "persona(com.sportclub.app.data.db.entities.Persona).\n"
                  + " Expected:\n" + _infoPersona + "\n"
                  + " Found:\n" + _existingPersona);
        }
        final HashMap<String, TableInfo.Column> _columnsUsuario = new HashMap<String, TableInfo.Column>(7);
        _columnsUsuario.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("username", new TableInfo.Column("username", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("password", new TableInfo.Column("password", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("rol", new TableInfo.Column("rol", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("activo", new TableInfo.Column("activo", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("personaId", new TableInfo.Column("personaId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("fechaCreacion", new TableInfo.Column("fechaCreacion", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsuario = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysUsuario.add(new TableInfo.ForeignKey("persona", "SET NULL", "NO ACTION", Arrays.asList("personaId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesUsuario = new HashSet<TableInfo.Index>(2);
        _indicesUsuario.add(new TableInfo.Index("index_usuario_username", true, Arrays.asList("username"), Arrays.asList("ASC")));
        _indicesUsuario.add(new TableInfo.Index("index_usuario_personaId", false, Arrays.asList("personaId"), Arrays.asList("ASC")));
        final TableInfo _infoUsuario = new TableInfo("usuario", _columnsUsuario, _foreignKeysUsuario, _indicesUsuario);
        final TableInfo _existingUsuario = TableInfo.read(db, "usuario");
        if (!_infoUsuario.equals(_existingUsuario)) {
          return new RoomOpenHelper.ValidationResult(false, "usuario(com.sportclub.app.data.db.entities.Usuario).\n"
                  + " Expected:\n" + _infoUsuario + "\n"
                  + " Found:\n" + _existingUsuario);
        }
        final HashMap<String, TableInfo.Column> _columnsSocio = new HashMap<String, TableInfo.Column>(15);
        _columnsSocio.put("nroSocio", new TableInfo.Column("nroSocio", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("personaId", new TableInfo.Column("personaId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("fechaAlta", new TableInfo.Column("fechaAlta", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("habilitado", new TableInfo.Column("habilitado", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("aptoFisico", new TableInfo.Column("aptoFisico", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("carnet", new TableInfo.Column("carnet", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("fotoCarnet", new TableInfo.Column("fotoCarnet", "BLOB", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("fotoTipo", new TableInfo.Column("fotoTipo", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("stripeSessionId", new TableInfo.Column("stripeSessionId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("stripePaymentIntentId", new TableInfo.Column("stripePaymentIntentId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("estadoPago", new TableInfo.Column("estadoPago", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("fechaPago", new TableInfo.Column("fechaPago", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("montoPago", new TableInfo.Column("montoPago", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("carnetEntregado", new TableInfo.Column("carnetEntregado", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSocio.put("fechaEntregaCarnet", new TableInfo.Column("fechaEntregaCarnet", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSocio = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysSocio.add(new TableInfo.ForeignKey("persona", "CASCADE", "NO ACTION", Arrays.asList("personaId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesSocio = new HashSet<TableInfo.Index>(1);
        _indicesSocio.add(new TableInfo.Index("index_socio_personaId", true, Arrays.asList("personaId"), Arrays.asList("ASC")));
        final TableInfo _infoSocio = new TableInfo("socio", _columnsSocio, _foreignKeysSocio, _indicesSocio);
        final TableInfo _existingSocio = TableInfo.read(db, "socio");
        if (!_infoSocio.equals(_existingSocio)) {
          return new RoomOpenHelper.ValidationResult(false, "socio(com.sportclub.app.data.db.entities.Socio).\n"
                  + " Expected:\n" + _infoSocio + "\n"
                  + " Found:\n" + _existingSocio);
        }
        final HashMap<String, TableInfo.Column> _columnsNosocio = new HashMap<String, TableInfo.Column>(11);
        _columnsNosocio.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("personaId", new TableInfo.Column("personaId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("habilitado", new TableInfo.Column("habilitado", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("fechaVisita", new TableInfo.Column("fechaVisita", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("fotoVisita", new TableInfo.Column("fotoVisita", "BLOB", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("fotoTipo", new TableInfo.Column("fotoTipo", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("stripeSessionId", new TableInfo.Column("stripeSessionId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("stripePaymentIntentId", new TableInfo.Column("stripePaymentIntentId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("estadoPago", new TableInfo.Column("estadoPago", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("fechaPago", new TableInfo.Column("fechaPago", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNosocio.put("montoPago", new TableInfo.Column("montoPago", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNosocio = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysNosocio.add(new TableInfo.ForeignKey("persona", "CASCADE", "NO ACTION", Arrays.asList("personaId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesNosocio = new HashSet<TableInfo.Index>(1);
        _indicesNosocio.add(new TableInfo.Index("index_nosocio_personaId", true, Arrays.asList("personaId"), Arrays.asList("ASC")));
        final TableInfo _infoNosocio = new TableInfo("nosocio", _columnsNosocio, _foreignKeysNosocio, _indicesNosocio);
        final TableInfo _existingNosocio = TableInfo.read(db, "nosocio");
        if (!_infoNosocio.equals(_existingNosocio)) {
          return new RoomOpenHelper.ValidationResult(false, "nosocio(com.sportclub.app.data.db.entities.NoSocio).\n"
                  + " Expected:\n" + _infoNosocio + "\n"
                  + " Found:\n" + _existingNosocio);
        }
        final HashMap<String, TableInfo.Column> _columnsCuota = new HashMap<String, TableInfo.Column>(10);
        _columnsCuota.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("socioId", new TableInfo.Column("socioId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("monto", new TableInfo.Column("monto", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("fechaVencimiento", new TableInfo.Column("fechaVencimiento", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("estado", new TableInfo.Column("estado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("tipoCuota", new TableInfo.Column("tipoCuota", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("metodoPago", new TableInfo.Column("metodoPago", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("fechaCreacion", new TableInfo.Column("fechaCreacion", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("stripeSessionId", new TableInfo.Column("stripeSessionId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCuota.put("stripePaymentIntentId", new TableInfo.Column("stripePaymentIntentId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCuota = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysCuota.add(new TableInfo.ForeignKey("socio", "CASCADE", "NO ACTION", Arrays.asList("socioId"), Arrays.asList("nroSocio")));
        final HashSet<TableInfo.Index> _indicesCuota = new HashSet<TableInfo.Index>(3);
        _indicesCuota.add(new TableInfo.Index("index_cuota_socioId", false, Arrays.asList("socioId"), Arrays.asList("ASC")));
        _indicesCuota.add(new TableInfo.Index("index_cuota_estado", false, Arrays.asList("estado"), Arrays.asList("ASC")));
        _indicesCuota.add(new TableInfo.Index("index_cuota_fechaVencimiento", false, Arrays.asList("fechaVencimiento"), Arrays.asList("ASC")));
        final TableInfo _infoCuota = new TableInfo("cuota", _columnsCuota, _foreignKeysCuota, _indicesCuota);
        final TableInfo _existingCuota = TableInfo.read(db, "cuota");
        if (!_infoCuota.equals(_existingCuota)) {
          return new RoomOpenHelper.ValidationResult(false, "cuota(com.sportclub.app.data.db.entities.Cuota).\n"
                  + " Expected:\n" + _infoCuota + "\n"
                  + " Found:\n" + _existingCuota);
        }
        final HashMap<String, TableInfo.Column> _columnsPago = new HashMap<String, TableInfo.Column>(9);
        _columnsPago.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("fechaPago", new TableInfo.Column("fechaPago", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("monto", new TableInfo.Column("monto", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("metodoPago", new TableInfo.Column("metodoPago", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("cuotaId", new TableInfo.Column("cuotaId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("socioId", new TableInfo.Column("socioId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("numeroComprobante", new TableInfo.Column("numeroComprobante", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("observaciones", new TableInfo.Column("observaciones", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPago.put("stripePaymentIntentId", new TableInfo.Column("stripePaymentIntentId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPago = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysPago.add(new TableInfo.ForeignKey("socio", "CASCADE", "NO ACTION", Arrays.asList("socioId"), Arrays.asList("nroSocio")));
        _foreignKeysPago.add(new TableInfo.ForeignKey("cuota", "SET NULL", "NO ACTION", Arrays.asList("cuotaId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPago = new HashSet<TableInfo.Index>(2);
        _indicesPago.add(new TableInfo.Index("index_pago_socioId", false, Arrays.asList("socioId"), Arrays.asList("ASC")));
        _indicesPago.add(new TableInfo.Index("index_pago_cuotaId", false, Arrays.asList("cuotaId"), Arrays.asList("ASC")));
        final TableInfo _infoPago = new TableInfo("pago", _columnsPago, _foreignKeysPago, _indicesPago);
        final TableInfo _existingPago = TableInfo.read(db, "pago");
        if (!_infoPago.equals(_existingPago)) {
          return new RoomOpenHelper.ValidationResult(false, "pago(com.sportclub.app.data.db.entities.Pago).\n"
                  + " Expected:\n" + _infoPago + "\n"
                  + " Found:\n" + _existingPago);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "7198095e4d3c6f4d6e6d277e9a08754a", "e9aa0ebf5752a8ea0882bb9b2179eac3");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "persona","usuario","socio","nosocio","cuota","pago");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `persona`");
      _db.execSQL("DELETE FROM `usuario`");
      _db.execSQL("DELETE FROM `socio`");
      _db.execSQL("DELETE FROM `nosocio`");
      _db.execSQL("DELETE FROM `cuota`");
      _db.execSQL("DELETE FROM `pago`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(PersonaDao.class, PersonaDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UsuarioDao.class, UsuarioDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SocioDao.class, SocioDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NoSocioDao.class, NoSocioDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CuotaDao.class, CuotaDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PagoDao.class, PagoDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public PersonaDao personaDao() {
    if (_personaDao != null) {
      return _personaDao;
    } else {
      synchronized(this) {
        if(_personaDao == null) {
          _personaDao = new PersonaDao_Impl(this);
        }
        return _personaDao;
      }
    }
  }

  @Override
  public UsuarioDao usuarioDao() {
    if (_usuarioDao != null) {
      return _usuarioDao;
    } else {
      synchronized(this) {
        if(_usuarioDao == null) {
          _usuarioDao = new UsuarioDao_Impl(this);
        }
        return _usuarioDao;
      }
    }
  }

  @Override
  public SocioDao socioDao() {
    if (_socioDao != null) {
      return _socioDao;
    } else {
      synchronized(this) {
        if(_socioDao == null) {
          _socioDao = new SocioDao_Impl(this);
        }
        return _socioDao;
      }
    }
  }

  @Override
  public NoSocioDao noSocioDao() {
    if (_noSocioDao != null) {
      return _noSocioDao;
    } else {
      synchronized(this) {
        if(_noSocioDao == null) {
          _noSocioDao = new NoSocioDao_Impl(this);
        }
        return _noSocioDao;
      }
    }
  }

  @Override
  public CuotaDao cuotaDao() {
    if (_cuotaDao != null) {
      return _cuotaDao;
    } else {
      synchronized(this) {
        if(_cuotaDao == null) {
          _cuotaDao = new CuotaDao_Impl(this);
        }
        return _cuotaDao;
      }
    }
  }

  @Override
  public PagoDao pagoDao() {
    if (_pagoDao != null) {
      return _pagoDao;
    } else {
      synchronized(this) {
        if(_pagoDao == null) {
          _pagoDao = new PagoDao_Impl(this);
        }
        return _pagoDao;
      }
    }
  }
}
