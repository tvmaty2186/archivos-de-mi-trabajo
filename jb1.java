package defpackage;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.RoomDatabase;
import androidx.sqlite.driver.a;
import com.crazymaple.im.tracking.CmImEventTrackingDatabase_Impl;
import com.moloco.sdk.acm.db.MetricsDb_Impl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class jb1 extends c09 {
    public final /* synthetic */ int b;
    public final /* synthetic */ RoomDatabase c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jb1(RoomDatabase roomDatabase, int i2) {
        super(1);
        this.b = i2;
        this.c = roomDatabase;
    }

    @Override // defpackage.c09
    public final void a(l34 l34Var) {
        switch (this.b) {
            case 0:
                SQLiteDatabase sQLiteDatabase = l34Var.a;
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `cm_im_event_tracking_marker` (`id` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f98409c0c0ceaeb18cad1eb87130c6e0')");
                break;
            default:
                SQLiteDatabase sQLiteDatabase2 = l34Var.a;
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `eventType` TEXT NOT NULL, `data` INTEGER, `tags` TEXT NOT NULL)");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                sQLiteDatabase2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b1f78eccdc6d7153084e9120766fe56b')");
                break;
        }
    }

    @Override // defpackage.c09
    public final void c(l34 l34Var) {
        int i2 = this.b;
        RoomDatabase roomDatabase = this.c;
        switch (i2) {
            case 0:
                l34Var.a.execSQL("DROP TABLE IF EXISTS `cm_im_event_tracking_marker`");
                List list = ((RoomDatabase) ((CmImEventTrackingDatabase_Impl) roomDatabase)).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((tz8) it.next()).onDestructiveMigration(l34Var);
                    }
                }
                break;
            default:
                l34Var.a.execSQL("DROP TABLE IF EXISTS `events`");
                MetricsDb_Impl metricsDb_Impl = (MetricsDb_Impl) roomDatabase;
                if (((RoomDatabase) metricsDb_Impl).mCallbacks != null) {
                    int size = ((RoomDatabase) metricsDb_Impl).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((tz8) ((RoomDatabase) metricsDb_Impl).mCallbacks.get(i3)).onDestructiveMigration(l34Var);
                    }
                }
                break;
        }
    }

    @Override // defpackage.c09
    public final void e(l34 l34Var) {
        int i2 = this.b;
        RoomDatabase roomDatabase = this.c;
        switch (i2) {
            case 0:
                List list = ((RoomDatabase) ((CmImEventTrackingDatabase_Impl) roomDatabase)).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((tz8) it.next()).onCreate(l34Var);
                    }
                }
                break;
            default:
                MetricsDb_Impl metricsDb_Impl = (MetricsDb_Impl) roomDatabase;
                if (((RoomDatabase) metricsDb_Impl).mCallbacks != null) {
                    int size = ((RoomDatabase) metricsDb_Impl).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((tz8) ((RoomDatabase) metricsDb_Impl).mCallbacks.get(i3)).onCreate(l34Var);
                    }
                }
                break;
        }
    }

    @Override // defpackage.c09
    public final void g(l34 l34Var) {
        int i2 = this.b;
        RoomDatabase roomDatabase = this.c;
        switch (i2) {
            case 0:
                CmImEventTrackingDatabase_Impl cmImEventTrackingDatabase_Impl = (CmImEventTrackingDatabase_Impl) roomDatabase;
                ((RoomDatabase) cmImEventTrackingDatabase_Impl).mDatabase = l34Var;
                cmImEventTrackingDatabase_Impl.internalInitInvalidationTracker(l34Var);
                List list = ((RoomDatabase) cmImEventTrackingDatabase_Impl).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((tz8) it.next()).onOpen(l34Var);
                    }
                }
                break;
            default:
                MetricsDb_Impl metricsDb_Impl = (MetricsDb_Impl) roomDatabase;
                ((RoomDatabase) metricsDb_Impl).mDatabase = l34Var;
                metricsDb_Impl.internalInitInvalidationTracker(l34Var);
                if (((RoomDatabase) metricsDb_Impl).mCallbacks != null) {
                    int size = ((RoomDatabase) metricsDb_Impl).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((tz8) ((RoomDatabase) metricsDb_Impl).mCallbacks.get(i3)).onOpen(l34Var);
                    }
                }
                break;
        }
    }

    @Override // defpackage.c09
    public final void h(l34 l34Var) {
        switch (this.b) {
            case 0:
                in7.g0(new a(l34Var));
                break;
            default:
                in7.g0(new a(l34Var));
                break;
        }
    }

    @Override // defpackage.c09
    public final eg0 j(l34 l34Var) {
        Object obj = null;
        boolean z = true;
        boolean z2 = false;
        switch (this.b) {
            case 0:
                HashMap map = new HashMap(1);
                z6a z6aVar = new z6a("cm_im_event_tracking_marker", map, qub.m(map, "id", new w6a(1, "id", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarA = z6a.a(l34Var, "cm_im_event_tracking_marker");
                return !z6aVar.equals(z6aVarA) ? new eg0(z2, dv9.j("cm_im_event_tracking_marker(com.crazymaple.im.tracking.CmImEventTrackingDatabase.Marker).\n Expected:\n", z6aVar, "\n Found:\n", z6aVarA)) : new eg0(z, obj);
            default:
                HashMap map2 = new HashMap(6);
                map2.put("id", new w6a(1, "id", "INTEGER", null, true, 1));
                map2.put("name", new w6a(0, "name", "TEXT", null, true, 1));
                map2.put("timestamp", new w6a(0, "timestamp", "INTEGER", null, true, 1));
                map2.put("eventType", new w6a(0, "eventType", "TEXT", null, true, 1));
                map2.put("data", new w6a(0, "data", "INTEGER", null, false, 1));
                z6a z6aVar2 = new z6a("events", map2, qub.m(map2, "tags", new w6a(0, "tags", "TEXT", null, true, 1), 0), new HashSet(0));
                z6a z6aVarA2 = z6a.a(l34Var, "events");
                return !z6aVar2.equals(z6aVarA2) ? new eg0(z2, dv9.j("events(com.moloco.sdk.acm.db.EventEntity).\n Expected:\n", z6aVar2, "\n Found:\n", z6aVarA2)) : new eg0(z, obj);
        }
    }
}
