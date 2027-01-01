package com.cms.ad.sdk.store;

import androidx.room.b;
import defpackage.a09;
import defpackage.db;
import defpackage.dv9;
import defpackage.g29;
import defpackage.in7;
import defpackage.l8c;
import defpackage.nk6;
import defpackage.ofa;
import defpackage.w6a;
import defpackage.wq8;
import defpackage.z6a;
import defpackage.zz8;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/cms/ad/sdk/store/AppDatabase_Impl;", "Lcom/cms/ad/sdk/store/AppDatabase;", "<init>", "()V", "La09;", "createOpenDelegate", "()La09;", "Landroidx/room/b;", "createInvalidationTracker", "()Landroidx/room/b;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lnk6;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/cms/ad/sdk/store/AdPointDao;", "adPointDao", "()Lcom/cms/ad/sdk/store/AdPointDao;", "Lkotlin/Lazy;", "_adPointDao", "Lkotlin/Lazy;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppDatabase_Impl extends AppDatabase {

    @NotNull
    private final Lazy _adPointDao = a.b(new db(this, 25));

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdPointDao_Impl _adPointDao$lambda$0(AppDatabase_Impl appDatabase_Impl) {
        return new AdPointDao_Impl(appDatabase_Impl);
    }

    @Override // com.cms.ad.sdk.store.AppDatabase
    @NotNull
    public AdPointDao adPointDao() {
        return (AdPointDao) this._adPointDao.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        performClear(false, "ad_point");
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public List<nk6> createAutoMigrations(@NotNull Map<KClass<Object>, Object> autoMigrationSpecs) {
        autoMigrationSpecs.getClass();
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public b createInvalidationTracker() {
        return new b(this, new LinkedHashMap(), new LinkedHashMap(), "ad_point");
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public a09 createOpenDelegate() {
        return new a09() { // from class: com.cms.ad.sdk.store.AppDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(1, "7639bc469a4ca6909b2efe0b9a3d3089", "6afca1b13e5cab85e047b31ad9849314");
            }

            @Override // defpackage.a09
            public void createAllTables(g29 connection) {
                connection.getClass();
                l8c.h("CREATE TABLE IF NOT EXISTS `ad_point` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `event_name` TEXT, `event_time` TEXT, `point_id` TEXT, `sub_slot_link_id` TEXT, `sub_slot_id` TEXT, `ad_unit_id` TEXT, `data` TEXT NOT NULL)", connection);
                l8c.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
                l8c.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7639bc469a4ca6909b2efe0b9a3d3089')", connection);
            }

            @Override // defpackage.a09
            public void dropAllTables(g29 connection) {
                connection.getClass();
                l8c.h("DROP TABLE IF EXISTS `ad_point`", connection);
            }

            @Override // defpackage.a09
            public void onCreate(g29 connection) {
                connection.getClass();
            }

            @Override // defpackage.a09
            public void onOpen(g29 connection) {
                connection.getClass();
                this.this$0.internalInitInvalidationTracker(connection);
            }

            @Override // defpackage.a09
            public void onPostMigrate(g29 connection) {
                connection.getClass();
            }

            @Override // defpackage.a09
            public void onPreMigrate(g29 connection) {
                connection.getClass();
                in7.g0(connection);
            }

            @Override // defpackage.a09
            public zz8 onValidateSchema(g29 connection) {
                connection.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", new w6a(1, "id", "INTEGER", null, true, 1));
                linkedHashMap.put("event_name", new w6a(0, "event_name", "TEXT", null, false, 1));
                linkedHashMap.put("event_time", new w6a(0, "event_time", "TEXT", null, false, 1));
                linkedHashMap.put("point_id", new w6a(0, "point_id", "TEXT", null, false, 1));
                linkedHashMap.put("sub_slot_link_id", new w6a(0, "sub_slot_link_id", "TEXT", null, false, 1));
                linkedHashMap.put("sub_slot_id", new w6a(0, "sub_slot_id", "TEXT", null, false, 1));
                linkedHashMap.put("ad_unit_id", new w6a(0, "ad_unit_id", "TEXT", null, false, 1));
                linkedHashMap.put("data", new w6a(0, "data", "TEXT", null, true, 1));
                z6a z6aVar = new z6a("ad_point", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                z6a z6aVarN = ofa.N("ad_point", connection);
                return !z6aVar.equals(z6aVarN) ? new zz8(false, dv9.j("ad_point(com.cms.ad.sdk.store.AdPoint).\n Expected:\n", z6aVar, "\n Found:\n", z6aVarN)) : new zz8(true, null);
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public Set<KClass<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(wq8.a(AdPointDao.class), AdPointDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }
}
