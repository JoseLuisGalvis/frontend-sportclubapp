# SportClubApp — ProGuard rules

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keep @androidx.room.Dao class *

# BCrypt
-keep class org.mindrot.jbcrypt.** { *; }

# ZXing
-keep class com.google.zxing.** { *; }

# Modelos
-keep class com.sportclub.app.data.db.entities.** { *; }
-keep class com.sportclub.app.data.repository.** { *; }

# ViewBinding
-keep class com.sportclub.app.databinding.** { *; }
