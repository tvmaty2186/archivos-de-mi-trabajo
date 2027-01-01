package com.newleaf.app.android.victor.database.room;

import android.database.sqlite.SQLiteDatabase;
import defpackage.do3;
import defpackage.jl5;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import defpackage.zg0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/VictorDatabaseBackupManager;", "", "stateStore", "Lcom/newleaf/app/android/victor/database/room/VictorDatabaseMigrationStateStore;", "<init>", "(Lcom/newleaf/app/android/victor/database/room/VictorDatabaseMigrationStateStore;)V", "backupBeforeFirstRoomOpen", "", "databaseFile", "Ljava/io/File;", "readDatabaseVersion", "", "(Ljava/io/File;)Ljava/lang/Integer;", "copyOnce", "source", "target", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VictorDatabaseBackupManager {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int SKIP_BACKUP_FROM_VERSION = 18;

    @NotNull
    private final VictorDatabaseMigrationStateStore stateStore;

    public VictorDatabaseBackupManager(@NotNull VictorDatabaseMigrationStateStore victorDatabaseMigrationStateStore) {
        victorDatabaseMigrationStateStore.getClass();
        this.stateStore = victorDatabaseMigrationStateStore;
    }

    private final void copyOnce(File source, File target) {
        if (target.exists()) {
            return;
        }
        File file = new File(target.getParentFile(), do3.i(target.getName(), ".tmp"));
        FileChannel channel = new FileInputStream(source).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file).getChannel();
            try {
                channel.transferTo(0L, channel.size(), channel2);
                channel2.force(true);
                Unit unit = Unit.a;
                l8c.b(channel2, null);
                l8c.b(channel, null);
                if (target.exists() || !file.renameTo(target)) {
                    zg0.u(jl5.h("无法完成数据库备份：", target.getAbsolutePath()));
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(channel2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(channel, th3);
                throw th4;
            }
        }
    }

    private final Integer readDatabaseVersion(File databaseFile) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(databaseFile.getAbsolutePath(), null, 1);
            try {
                int version = sQLiteDatabaseOpenDatabase.getVersion();
                l8c.b(sQLiteDatabaseOpenDatabase, null);
                objH = Result.m806constructorimpl(Integer.valueOf(version));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(sQLiteDatabaseOpenDatabase, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th3);
        }
        return (Integer) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    public final void backupBeforeFirstRoomOpen(@NotNull File databaseFile) {
        databaseFile.getClass();
        if (this.stateStore.isBackupCompleted()) {
            return;
        }
        boolean z = false;
        if (!databaseFile.exists()) {
            this.stateStore.markBackupCompleted(false, false);
            return;
        }
        Integer databaseVersion = readDatabaseVersion(databaseFile);
        if (databaseVersion != null && databaseVersion.intValue() >= 18) {
            this.stateStore.markBackupCompleted(false, false);
            return;
        }
        File fileBackupDirectory = this.stateStore.backupDirectory();
        fileBackupDirectory.mkdirs();
        File file = new File(fileBackupDirectory, databaseFile.getName());
        copyOnce(databaseFile, file);
        File file2 = new File(do3.i(databaseFile.getPath(), "-wal"));
        File file3 = new File(fileBackupDirectory, file2.getName());
        if (file2.exists()) {
            copyOnce(file2, file3);
        }
        VictorDatabaseMigrationStateStore victorDatabaseMigrationStateStore = this.stateStore;
        boolean zExists = file.exists();
        if (file2.exists() && file3.exists()) {
            z = true;
        }
        victorDatabaseMigrationStateStore.markBackupCompleted(zExists, z);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/VictorDatabaseBackupManager$Companion;", "", "<init>", "()V", "SKIP_BACKUP_FROM_VERSION", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
