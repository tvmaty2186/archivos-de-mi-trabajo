package defpackage;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.RoomDatabase;
import androidx.sqlite.driver.a;
import androidx.work.impl.WorkDatabase_Impl;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rub extends c09 {
    public final /* synthetic */ WorkDatabase_Impl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rub(WorkDatabase_Impl workDatabase_Impl) {
        super(23);
        this.b = workDatabase_Impl;
    }

    @Override // defpackage.c09
    public final void a(l34 l34Var) {
        SQLiteDatabase sQLiteDatabase = l34Var.a;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    @Override // defpackage.c09
    public final void c(l34 l34Var) {
        SQLiteDatabase sQLiteDatabase = l34Var.a;
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
        List list = ((RoomDatabase) this.b).mCallbacks;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((tz8) it.next()).onDestructiveMigration(l34Var);
            }
        }
    }

    @Override // defpackage.c09
    public final void e(l34 l34Var) {
        List list = ((RoomDatabase) this.b).mCallbacks;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((tz8) it.next()).onCreate(l34Var);
            }
        }
    }

    @Override // defpackage.c09
    public final void g(l34 l34Var) {
        WorkDatabase_Impl workDatabase_Impl = this.b;
        ((RoomDatabase) workDatabase_Impl).mDatabase = l34Var;
        l34Var.a.execSQL("PRAGMA foreign_keys = ON");
        workDatabase_Impl.internalInitInvalidationTracker(l34Var);
        List list = ((RoomDatabase) workDatabase_Impl).mCallbacks;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((tz8) it.next()).onOpen(l34Var);
            }
        }
    }

    @Override // defpackage.c09
    public final void h(l34 l34Var) {
        in7.g0(new a(l34Var));
    }

    @Override // defpackage.c09
    public final eg0 j(l34 l34Var) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new w6a(1, "work_spec_id", "TEXT", null, true, 1));
        HashSet hashSetM = qub.m(map, "prerequisite_id", new w6a(2, "prerequisite_id", "TEXT", null, true, 1), 2);
        hashSetM.add(new x6a("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSetM.add(new x6a("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new y6a("index_Dependency_work_spec_id", Arrays.asList("work_spec_id"), Arrays.asList("ASC"), false));
        hashSet.add(new y6a("index_Dependency_prerequisite_id", Arrays.asList("prerequisite_id"), Arrays.asList("ASC"), false));
        z6a z6aVar = new z6a("Dependency", map, hashSetM, hashSet);
        z6a z6aVarA = z6a.a(l34Var, "Dependency");
        if (!z6aVar.equals(z6aVarA)) {
            return new eg0(false, (Object) dv9.j("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n", z6aVar, "\n Found:\n", z6aVarA));
        }
        HashMap map2 = new HashMap(32);
        map2.put("id", new w6a(1, "id", "TEXT", null, true, 1));
        map2.put("state", new w6a(0, "state", "INTEGER", null, true, 1));
        map2.put("worker_class_name", new w6a(0, "worker_class_name", "TEXT", null, true, 1));
        map2.put("input_merger_class_name", new w6a(0, "input_merger_class_name", "TEXT", null, true, 1));
        map2.put("input", new w6a(0, "input", "BLOB", null, true, 1));
        map2.put("output", new w6a(0, "output", "BLOB", null, true, 1));
        map2.put("initial_delay", new w6a(0, "initial_delay", "INTEGER", null, true, 1));
        map2.put("interval_duration", new w6a(0, "interval_duration", "INTEGER", null, true, 1));
        map2.put("flex_duration", new w6a(0, "flex_duration", "INTEGER", null, true, 1));
        map2.put("run_attempt_count", new w6a(0, "run_attempt_count", "INTEGER", null, true, 1));
        map2.put("backoff_policy", new w6a(0, "backoff_policy", "INTEGER", null, true, 1));
        map2.put("backoff_delay_duration", new w6a(0, "backoff_delay_duration", "INTEGER", null, true, 1));
        map2.put("last_enqueue_time", new w6a(0, "last_enqueue_time", "INTEGER", "-1", true, 1));
        map2.put("minimum_retention_duration", new w6a(0, "minimum_retention_duration", "INTEGER", null, true, 1));
        map2.put("schedule_requested_at", new w6a(0, "schedule_requested_at", "INTEGER", null, true, 1));
        map2.put("run_in_foreground", new w6a(0, "run_in_foreground", "INTEGER", null, true, 1));
        map2.put("out_of_quota_policy", new w6a(0, "out_of_quota_policy", "INTEGER", null, true, 1));
        map2.put("period_count", new w6a(0, "period_count", "INTEGER", MBridgeConstans.ENDCARD_URL_TYPE_PL, true, 1));
        map2.put("generation", new w6a(0, "generation", "INTEGER", MBridgeConstans.ENDCARD_URL_TYPE_PL, true, 1));
        map2.put("next_schedule_time_override", new w6a(0, "next_schedule_time_override", "INTEGER", "9223372036854775807", true, 1));
        map2.put("next_schedule_time_override_generation", new w6a(0, "next_schedule_time_override_generation", "INTEGER", MBridgeConstans.ENDCARD_URL_TYPE_PL, true, 1));
        map2.put("stop_reason", new w6a(0, "stop_reason", "INTEGER", "-256", true, 1));
        map2.put("trace_tag", new w6a(0, "trace_tag", "TEXT", null, false, 1));
        map2.put("required_network_type", new w6a(0, "required_network_type", "INTEGER", null, true, 1));
        map2.put("required_network_request", new w6a(0, "required_network_request", "BLOB", "x''", true, 1));
        map2.put("requires_charging", new w6a(0, "requires_charging", "INTEGER", null, true, 1));
        map2.put("requires_device_idle", new w6a(0, "requires_device_idle", "INTEGER", null, true, 1));
        map2.put("requires_battery_not_low", new w6a(0, "requires_battery_not_low", "INTEGER", null, true, 1));
        map2.put("requires_storage_not_low", new w6a(0, "requires_storage_not_low", "INTEGER", null, true, 1));
        map2.put("trigger_content_update_delay", new w6a(0, "trigger_content_update_delay", "INTEGER", null, true, 1));
        map2.put("trigger_max_content_delay", new w6a(0, "trigger_max_content_delay", "INTEGER", null, true, 1));
        HashSet hashSetM2 = qub.m(map2, "content_uri_triggers", new w6a(0, "content_uri_triggers", "BLOB", null, true, 1), 0);
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new y6a("index_WorkSpec_schedule_requested_at", Arrays.asList("schedule_requested_at"), Arrays.asList("ASC"), false));
        hashSet2.add(new y6a("index_WorkSpec_last_enqueue_time", Arrays.asList("last_enqueue_time"), Arrays.asList("ASC"), false));
        z6a z6aVar2 = new z6a("WorkSpec", map2, hashSetM2, hashSet2);
        z6a z6aVarA2 = z6a.a(l34Var, "WorkSpec");
        if (!z6aVar2.equals(z6aVarA2)) {
            return new eg0(false, (Object) dv9.j("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n", z6aVar2, "\n Found:\n", z6aVarA2));
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new w6a(1, "tag", "TEXT", null, true, 1));
        HashSet hashSetM3 = qub.m(map3, "work_spec_id", new w6a(2, "work_spec_id", "TEXT", null, true, 1), 1);
        hashSetM3.add(new x6a("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet3 = new HashSet(1);
        hashSet3.add(new y6a("index_WorkTag_work_spec_id", Arrays.asList("work_spec_id"), Arrays.asList("ASC"), false));
        z6a z6aVar3 = new z6a("WorkTag", map3, hashSetM3, hashSet3);
        z6a z6aVarA3 = z6a.a(l34Var, "WorkTag");
        if (!z6aVar3.equals(z6aVarA3)) {
            return new eg0(false, (Object) dv9.j("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n", z6aVar3, "\n Found:\n", z6aVarA3));
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new w6a(1, "work_spec_id", "TEXT", null, true, 1));
        map4.put("generation", new w6a(2, "generation", "INTEGER", MBridgeConstans.ENDCARD_URL_TYPE_PL, true, 1));
        HashSet hashSetM4 = qub.m(map4, "system_id", new w6a(0, "system_id", "INTEGER", null, true, 1), 1);
        hashSetM4.add(new x6a("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        z6a z6aVar4 = new z6a("SystemIdInfo", map4, hashSetM4, new HashSet(0));
        z6a z6aVarA4 = z6a.a(l34Var, "SystemIdInfo");
        if (!z6aVar4.equals(z6aVarA4)) {
            return new eg0(false, (Object) dv9.j("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n", z6aVar4, "\n Found:\n", z6aVarA4));
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new w6a(1, "name", "TEXT", null, true, 1));
        HashSet hashSetM5 = qub.m(map5, "work_spec_id", new w6a(2, "work_spec_id", "TEXT", null, true, 1), 1);
        hashSetM5.add(new x6a("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet4 = new HashSet(1);
        hashSet4.add(new y6a("index_WorkName_work_spec_id", Arrays.asList("work_spec_id"), Arrays.asList("ASC"), false));
        z6a z6aVar5 = new z6a("WorkName", map5, hashSetM5, hashSet4);
        z6a z6aVarA5 = z6a.a(l34Var, "WorkName");
        if (!z6aVar5.equals(z6aVarA5)) {
            return new eg0(false, (Object) dv9.j("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n", z6aVar5, "\n Found:\n", z6aVarA5));
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new w6a(1, "work_spec_id", "TEXT", null, true, 1));
        HashSet hashSetM6 = qub.m(map6, "progress", new w6a(0, "progress", "BLOB", null, true, 1), 1);
        hashSetM6.add(new x6a("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        z6a z6aVar6 = new z6a("WorkProgress", map6, hashSetM6, new HashSet(0));
        z6a z6aVarA6 = z6a.a(l34Var, "WorkProgress");
        if (!z6aVar6.equals(z6aVarA6)) {
            return new eg0(false, (Object) dv9.j("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n", z6aVar6, "\n Found:\n", z6aVarA6));
        }
        HashMap map7 = new HashMap(2);
        map7.put(TJKeyValueStorageKt.KEY, new w6a(1, TJKeyValueStorageKt.KEY, "TEXT", null, true, 1));
        z6a z6aVar7 = new z6a("Preference", map7, qub.m(map7, "long_value", new w6a(0, "long_value", "INTEGER", null, false, 1), 0), new HashSet(0));
        z6a z6aVarA7 = z6a.a(l34Var, "Preference");
        return !z6aVar7.equals(z6aVarA7) ? new eg0(false, (Object) dv9.j("Preference(androidx.work.impl.model.Preference).\n Expected:\n", z6aVar7, "\n Found:\n", z6aVarA7)) : new eg0(true, (Object) null);
    }
}
