package io.adjoe.core.net;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import defpackage.ij6;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sd extends SQLiteOpenHelper {
    public static final LogTag a = f7.d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(Context context) {
        super(context, "adjoe.db", (SQLiteDatabase.CursorFactory) null, 23);
        context.getClass();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerApp (package_name VARCHAR(255) PRIMARY KEY, install_clicked BIGINT, installed INTEGER, hide_engagement_notif INTEGER DEFAULT 0 NOT NULL, click_uuid VARCHAR(255), view_uuid VARCHAR(255), creative_set_uuid VARCHAR(255), targeting_group_uuid VARCHAR(255), click_url VARCHAR(255), view_url VARCHAR(255), campaign_uuid VARCHAR(255), usage BIGINT DEFAULT 0, last_reward_time BIGINT DEFAULT 0,app_name VARCHAR(255),installed_at BIGINT,campaign_type VARCHAR(255), post_install_reward_coins INTEGER DEFAULT 0 NOT NULL)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppSignature (package_name VARCHAR(255) PRIMARY KEY, signature VARCHAR(255))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.getClass();
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AppActivityLog");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS PartnerApp");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS RewardLevel");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AppList");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS PartnerAppIcon");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AppLaunchActivity");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerApp (package_name VARCHAR(255) PRIMARY KEY, install_clicked BIGINT, installed INTEGER, hide_engagement_notif INTEGER DEFAULT 0 NOT NULL, click_uuid VARCHAR(255), view_uuid VARCHAR(255), creative_set_uuid VARCHAR(255), targeting_group_uuid VARCHAR(255), click_url VARCHAR(255), view_url VARCHAR(255), campaign_uuid VARCHAR(255), usage BIGINT DEFAULT 0, last_reward_time BIGINT DEFAULT 0,app_name VARCHAR(255),installed_at BIGINT,campaign_type VARCHAR(255), post_install_reward_coins INTEGER DEFAULT 0 NOT NULL)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppSignature (package_name VARCHAR(255) PRIMARY KEY, signature VARCHAR(255))");
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Successfully Downgraded DB from " + i2 + " to " + i3);
            logTrace.withTag(a);
            logTrace.log();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception in DB downgrade"), new LogTag[]{a}, e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.getClass();
        if (i2 < 2) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS RewardLevel");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES AppActivityLog)");
        }
        if (i2 < 3) {
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN ad_format VARCHAR(255) DEFAULT 'offerwall'");
        }
        if (i2 < 4) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS RewardLevel");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), ad_format VARCHAR(100), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name, ad_format), FOREIGN KEY (package_name) REFERENCES AppActivityLog)");
        }
        if (i2 < 5) {
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN creative_set_uuid VARCHAR(255)");
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN targeting_group_uuid VARCHAR(255)");
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN click_url VARCHAR(255)");
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN view_url VARCHAR(255)");
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN campaign_uuid VARCHAR(255)");
        }
        if (i2 < 6) {
            sQLiteDatabase.execSQL("ALTER TABLE AppActivityLog ADD COLUMN is_sending INTEGER DEFAULT 0");
        }
        if (i2 < 7) {
            if (sQLiteDatabase.inTransaction()) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("migrateSchema called with pending transaction");
                logWarn.withTag(a);
                logWarn.log();
            } else {
                String strK = ij6.k(i2, "_RewardLevel_", "_old");
                String strK2 = ij6.k(i2, "_RewardLevel_", "_old");
                Lazy lazy = e7.a;
                JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("migrating table RewardLevel with columns *");
                LogTag logTag = a;
                logDebug.withTag(logTag);
                logDebug.log();
                JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("using migration table ".concat(strK2));
                logDebug2.withTag(logTag);
                logDebug2.log();
                JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("disabling FK constraints");
                logDebug3.withTag(logTag);
                logDebug3.log();
                sQLiteDatabase.setForeignKeyConstraintsEnabled(false);
                try {
                    try {
                        JoeLogger.Log logDebug4 = ((JoeLogger) lazy.getValue()).debug("starting transaction");
                        logDebug4.withTag(logTag);
                        logDebug4.log();
                        sQLiteDatabase.beginTransaction();
                        JoeLogger.Log logDebug5 = ((JoeLogger) lazy.getValue()).debug("backing up old table");
                        logDebug5.withTag(logTag);
                        logDebug5.log();
                        sQLiteDatabase.execSQL("CREATE TABLE " + strK + " AS SELECT * FROM RewardLevel");
                        JoeLogger.Log logDebug6 = ((JoeLogger) lazy.getValue()).debug("creating migration table with new schema");
                        logDebug6.withTag(logTag);
                        logDebug6.log();
                        sQLiteDatabase.execSQL("CREATE TABLE " + strK2 + " (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), ad_format VARCHAR(100), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name, ad_format), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
                        JoeLogger.Log logDebug7 = ((JoeLogger) lazy.getValue()).debug("inserting data into migration table");
                        logDebug7.withTag(logTag);
                        logDebug7.log();
                        sQLiteDatabase.execSQL("INSERT INTO " + strK2 + " SELECT * FROM RewardLevel;");
                        JoeLogger.Log logDebug8 = ((JoeLogger) lazy.getValue()).debug("dropping old table");
                        logDebug8.withTag(logTag);
                        logDebug8.log();
                        sQLiteDatabase.execSQL("DROP TABLE RewardLevel");
                        JoeLogger.Log logDebug9 = ((JoeLogger) lazy.getValue()).debug("renaming migration table");
                        logDebug9.withTag(logTag);
                        logDebug9.log();
                        sQLiteDatabase.execSQL("ALTER TABLE " + strK2 + " RENAME TO RewardLevel;");
                        sQLiteDatabase.setTransactionSuccessful();
                        JoeLogger.Log logDebug10 = ((JoeLogger) lazy.getValue()).debug("ending transaction");
                        logDebug10.withTag(logTag);
                        logDebug10.log();
                        sQLiteDatabase.endTransaction();
                        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
                        JoeLogger.Log logDebug11 = ((JoeLogger) lazy.getValue()).debug("enabled FK constraints");
                        logDebug11.withTag(logTag);
                        logDebug11.log();
                    } catch (SQLException e) {
                        Lazy lazy2 = e7.a;
                        JoeLogger.Log logError = ((JoeLogger) lazy2.getValue()).error("migration failed: " + e);
                        LogTag logTag2 = a;
                        logError.withTag(logTag2);
                        logError.withError(e);
                        logError.log();
                        JoeLogger.Log logDebug12 = ((JoeLogger) lazy2.getValue()).debug("ending transaction");
                        logDebug12.withTag(logTag2);
                        logDebug12.log();
                        sQLiteDatabase.endTransaction();
                        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
                        JoeLogger.Log logDebug13 = ((JoeLogger) lazy2.getValue()).debug("enabled FK constraints");
                        logDebug13.withTag(logTag2);
                        logDebug13.log();
                    }
                } catch (Throwable th) {
                    Lazy lazy3 = e7.a;
                    JoeLogger.Log logDebug14 = ((JoeLogger) lazy3.getValue()).debug("ending transaction");
                    LogTag logTag3 = a;
                    logDebug14.withTag(logTag3);
                    logDebug14.log();
                    sQLiteDatabase.endTransaction();
                    sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
                    JoeLogger.Log logDebug15 = ((JoeLogger) lazy3.getValue()).debug("enabled FK constraints");
                    logDebug15.withTag(logTag3);
                    logDebug15.log();
                    throw th;
                }
            }
        }
        if (i2 < 8) {
            sQLiteDatabase.delete("RewardLevel", "ad_format != 'offerwall'", new String[0]);
            sQLiteDatabase.delete("PartnerApp", "ad_format != 'offerwall'", new String[0]);
        }
        if (i2 < 9) {
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN app_name VARCHAR(255)");
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN installed_at BIGINT");
        }
        if (i2 < 10) {
            sQLiteDatabase.execSQL("DROP TABLE RewardLevel");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
        }
        if (i2 < 11) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN app_name VARCHAR(255)");
                sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN installed_at BIGINT");
            } catch (SQLiteException e2) {
                String message = e2.getMessage();
                message.getClass();
                if (!kotlin.text.d.y(message, "duplicate column name: app_name", false)) {
                    throw e2;
                }
            }
        }
        if (i2 < 14) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
        }
        if (i2 < 15) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        }
        if (i2 < 16) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        }
        if (i2 < 17) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        }
        if (i2 < 18) {
            sQLiteDatabase.execSQL("ALTER TABLE AppActivityLog ADD COLUMN transaction_id VARCHAR(36)");
            sQLiteDatabase.execSQL("ALTER TABLE AppActivityLog ADD COLUMN updated_at BIGINT DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN post_install_reward_coins INTEGER DEFAULT 0 NOT NULL");
        }
        if (i2 < 19) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS AppActivityLog");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        }
        if (i2 < 20) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN post_install_reward_coins INTEGER DEFAULT 0 NOT NULL");
            } catch (Exception unused) {
                JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Column already exists");
                logWarn2.withTag(a);
                logWarn2.log();
            }
        }
        if (i2 < 21) {
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN hide_engagement_notif INTEGER DEFAULT 0 NOT NULL");
        }
        if (i2 < 22) {
            sQLiteDatabase.execSQL("ALTER TABLE PartnerApp ADD COLUMN campaign_type VARCHAR(255)");
        }
        if (i2 < 23) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppSignature (package_name VARCHAR(255) PRIMARY KEY, signature VARCHAR(255))");
        }
    }
}
