package com.newleaf.app.android.victor.database.room;

import android.content.Context;
import android.util.AtomicFile;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bJ&\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\rJ\u0006\u0010\u0019\u001a\u00020\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/VictorDatabaseMigrationStateStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "stateDirectory", "Ljava/io/File;", "stateFile", "Landroid/util/AtomicFile;", "isBackupCompleted", "", "markBackupCompleted", "", VictorDatabaseMigrationStateStore.KEY_DB_BACKED_UP, VictorDatabaseMigrationStateStore.KEY_WAL_BACKED_UP, "recordFailedTable", "tableName", "", "legacyTableName", "oldVersion", "", "cause", "", "recordRoomOpenSuccess", "backupDirectory", "readState", "Lorg/json/JSONObject;", "writeState", "state", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VictorDatabaseMigrationStateStore {

    @Deprecated
    @NotNull
    public static final String BACKUP_DIRECTORY = "backup_to_v19";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String KEY_BACKUP_COMPLETED = "backupCompleted";

    @Deprecated
    @NotNull
    public static final String KEY_BACKUP_COMPLETED_AT = "backupCompletedAt";

    @Deprecated
    @NotNull
    public static final String KEY_CLEANUP_MIN_VERSION_CODE = "cleanupMinVersionCode";

    @Deprecated
    @NotNull
    public static final String KEY_DB_BACKED_UP = "dbBackedUp";

    @Deprecated
    @NotNull
    public static final String KEY_FAILED_TABLES = "failedTables";

    @Deprecated
    @NotNull
    public static final String KEY_FALLBACK_RECOVERY_CONFIRMED = "fallbackRecoveryConfirmed";

    @Deprecated
    @NotNull
    public static final String KEY_LAST_ROOM_OPEN_SUCCESS_AT = "lastRoomOpenSuccessAt";

    @Deprecated
    @NotNull
    public static final String KEY_ROOM_OPEN_SUCCESS_COUNT = "roomOpenSuccessCount";

    @Deprecated
    @NotNull
    public static final String KEY_WAL_BACKED_UP = "walBackedUp";

    @Deprecated
    @NotNull
    public static final String STATE_DIRECTORY = "victor_db_migration";

    @Deprecated
    @NotNull
    public static final String STATE_FILE_NAME = "state_v19.json";

    @NotNull
    private final File stateDirectory;

    @NotNull
    private final AtomicFile stateFile;

    public VictorDatabaseMigrationStateStore(@NotNull Context context) {
        context.getClass();
        File file = new File(context.getNoBackupFilesDir(), STATE_DIRECTORY);
        this.stateDirectory = file;
        this.stateFile = new AtomicFile(new File(file, STATE_FILE_NAME));
    }

    private final JSONObject readState() {
        Object objH;
        if (!this.stateFile.getBaseFile().exists()) {
            return new JSONObject();
        }
        try {
            px8 px8Var = Result.Companion;
            FileInputStream fileInputStreamOpenRead = this.stateFile.openRead();
            fileInputStreamOpenRead.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8), 8192);
            try {
                JSONObject jSONObject = new JSONObject(ki1.G(bufferedReader));
                bufferedReader.close();
                objH = Result.m806constructorimpl(jSONObject);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th3);
        }
        JSONObject jSONObject2 = new JSONObject();
        if (Result.m812isFailureimpl(objH)) {
            objH = jSONObject2;
        }
        return (JSONObject) objH;
    }

    private final void writeState(JSONObject state) throws IOException {
        this.stateDirectory.mkdirs();
        FileOutputStream fileOutputStreamStartWrite = this.stateFile.startWrite();
        try {
            String string = state.toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStreamStartWrite.write(bytes);
            this.stateFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            this.stateFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    @NotNull
    public final File backupDirectory() {
        return new File(this.stateDirectory, BACKUP_DIRECTORY);
    }

    public final synchronized boolean isBackupCompleted() {
        return readState().optBoolean(KEY_BACKUP_COMPLETED, false);
    }

    public final synchronized void markBackupCompleted(boolean dbBackedUp, boolean walBackedUp) {
        try {
            JSONObject state = readState();
            state.put(KEY_BACKUP_COMPLETED, true);
            state.put(KEY_DB_BACKED_UP, dbBackedUp);
            state.put(KEY_WAL_BACKED_UP, walBackedUp);
            state.put(KEY_BACKUP_COMPLETED_AT, System.currentTimeMillis());
            if (!state.has(KEY_CLEANUP_MIN_VERSION_CODE)) {
                state.put(KEY_CLEANUP_MIN_VERSION_CODE, JSONObject.NULL);
            }
            if (!state.has(KEY_FALLBACK_RECOVERY_CONFIRMED)) {
                state.put(KEY_FALLBACK_RECOVERY_CONFIRMED, false);
            }
            writeState(state);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void recordFailedTable(@NotNull String tableName, @NotNull String legacyTableName, int oldVersion, @NotNull Throwable cause) {
        try {
            tableName.getClass();
            legacyTableName.getClass();
            cause.getClass();
            JSONObject state = readState();
            JSONArray jSONArrayOptJSONArray = state.optJSONArray(KEY_FAILED_TABLES);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tableName", tableName);
            jSONObject.put("legacyTableName", legacyTableName);
            jSONObject.put("oldVersion", oldVersion);
            String message = cause.getMessage();
            if (message == null) {
                message = "";
            }
            jSONObject.put("reason", message);
            jSONObject.put("recordedAt", System.currentTimeMillis());
            jSONArrayOptJSONArray.put(jSONObject);
            state.put(KEY_FAILED_TABLES, jSONArrayOptJSONArray);
            state.put(KEY_FALLBACK_RECOVERY_CONFIRMED, false);
            writeState(state);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void recordRoomOpenSuccess() {
        JSONObject state = readState();
        state.put(KEY_ROOM_OPEN_SUCCESS_COUNT, state.optInt(KEY_ROOM_OPEN_SUCCESS_COUNT, 0) + 1);
        state.put(KEY_LAST_ROOM_OPEN_SUCCESS_AT, System.currentTimeMillis());
        writeState(state);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/VictorDatabaseMigrationStateStore$Companion;", "", "<init>", "()V", "STATE_DIRECTORY", "", "STATE_FILE_NAME", "BACKUP_DIRECTORY", "KEY_BACKUP_COMPLETED", "KEY_DB_BACKED_UP", "KEY_WAL_BACKED_UP", "KEY_BACKUP_COMPLETED_AT", "KEY_FAILED_TABLES", "KEY_CLEANUP_MIN_VERSION_CODE", "KEY_FALLBACK_RECOVERY_CONFIRMED", "KEY_ROOM_OPEN_SUCCESS_COUNT", "KEY_LAST_ROOM_OPEN_SUCCESS_AT", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
