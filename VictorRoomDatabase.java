package com.newleaf.app.android.victor.database.room;

import android.app.Application;
import androidx.room.RoomDatabase;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.dd1;
import defpackage.e05;
import defpackage.jg8;
import defpackage.nk6;
import defpackage.s2a;
import defpackage.sz8;
import defpackage.tz8;
import defpackage.xz8;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/VictorRoomDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "victorDao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VictorRoomDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DATABASE_FOLDER_NAME = "victor";

    @NotNull
    private static final String DATABASE_NAME = "victor.db";
    public static final int VERSION = 21;

    @NotNull
    public static final VictorRoomDatabase create(@NotNull Application application) {
        return INSTANCE.create(application);
    }

    @NotNull
    public abstract VictorRoomDao victorDao();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/VictorRoomDatabase$Companion;", "", "<init>", "()V", "VERSION", "", "DATABASE_FOLDER_NAME", "", "DATABASE_NAME", "create", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDatabase;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VictorRoomDatabase create(@NotNull Application application) {
            application.getClass();
            File file = new File(application.getApplicationInfo().dataDir, VictorRoomDatabase.DATABASE_FOLDER_NAME);
            file.mkdirs();
            File file2 = new File(file, VictorRoomDatabase.DATABASE_NAME);
            final VictorDatabaseMigrationStateStore victorDatabaseMigrationStateStore = new VictorDatabaseMigrationStateStore(application);
            new VictorDatabaseBackupManager(victorDatabaseMigrationStateStore).backupBeforeFirstRoomOpen(file2);
            IntRange intRangeJ = jg8.j(1, 21);
            ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
            e05 it = intRangeJ.iterator();
            while (it.c) {
                arrayList.add(new Room19Migration(it.nextInt(), victorDatabaseMigrationStateStore));
            }
            Room19Migration[] room19MigrationArr = (Room19Migration[]) arrayList.toArray(new Room19Migration[0]);
            sz8 sz8VarY = xz8.y(application, VictorRoomDatabase.class, file2.getAbsolutePath());
            sz8VarY.f4156i = true;
            sz8VarY.a((nk6[]) Arrays.copyOf(room19MigrationArr, room19MigrationArr.length));
            sz8VarY.d.add(new tz8() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDatabase$Companion$create$database$1
                @Override // defpackage.tz8
                public void onOpen(s2a db) {
                    db.getClass();
                    victorDatabaseMigrationStateStore.recordRoomOpenSuccess();
                }
            });
            VictorRoomDatabase victorRoomDatabase = (VictorRoomDatabase) sz8VarY.b();
            victorRoomDatabase.getOpenHelper().getWritableDatabase();
            return victorRoomDatabase;
        }

        private Companion() {
        }
    }
}
