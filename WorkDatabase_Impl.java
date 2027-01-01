package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import defpackage.cf2;
import defpackage.d09;
import defpackage.fvb;
import defpackage.jvb;
import defpackage.jw;
import defpackage.lvb;
import defpackage.n22;
import defpackage.nk6;
import defpackage.ok6;
import defpackage.p5a;
import defpackage.pq;
import defpackage.py5;
import defpackage.q48;
import defpackage.rub;
import defpackage.s2a;
import defpackage.t2a;
import defpackage.tg8;
import defpackage.v2a;
import defpackage.xj6;
import defpackage.xub;
import defpackage.zub;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile cf2 _dependencyDao;
    private volatile q48 _preferenceDao;
    private volatile tg8 _rawWorkInfoDao;
    private volatile p5a _systemIdInfoDao;
    private volatile xub _workNameDao;
    private volatile zub _workProgressDao;
    private volatile fvb _workSpecDao;
    private volatile lvb _workTagDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        s2a writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.S("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.S("DELETE FROM `Dependency`");
            writableDatabase.S("DELETE FROM `WorkSpec`");
            writableDatabase.S("DELETE FROM `WorkTag`");
            writableDatabase.S("DELETE FROM `SystemIdInfo`");
            writableDatabase.S("DELETE FROM `WorkName`");
            writableDatabase.S("DELETE FROM `WorkProgress`");
            writableDatabase.S("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.r0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.u()) {
                writableDatabase.S("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public androidx.room.b createInvalidationTracker() {
        return new androidx.room.b(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public v2a createOpenHelper(@NonNull n22 n22Var) {
        d09 d09Var = new d09(n22Var, new rub(this), "86254750241babac4b8d52996a675549", "1cbd3130fa23b59692c061c594c16cc0");
        Context context = n22Var.a;
        context.getClass();
        return n22Var.c.b(new t2a(context, n22Var.b, d09Var, false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public cf2 dependencyDao() {
        cf2 cf2Var;
        if (this._dependencyDao != null) {
            return this._dependencyDao;
        }
        synchronized (this) {
            try {
                if (this._dependencyDao == null) {
                    this._dependencyDao = new py5(this, 6);
                }
                cf2Var = this._dependencyDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cf2Var;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public List<nk6> getAutoMigrations(@NonNull Map<Class<Object>, Object> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ok6(13, 14, 10));
        arrayList.add(new ok6(11));
        int i2 = 17;
        arrayList.add(new ok6(16, i2, 12));
        int i3 = 18;
        arrayList.add(new ok6(i2, i3, 13));
        arrayList.add(new ok6(i3, 19, 14));
        arrayList.add(new ok6(15));
        arrayList.add(new ok6(20, 21, 16));
        arrayList.add(new ok6(22, 23, 17));
        return arrayList;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(fvb.class, list);
        map.put(cf2.class, list);
        map.put(lvb.class, list);
        map.put(p5a.class, list);
        map.put(xub.class, list);
        map.put(zub.class, list);
        map.put(q48.class, list);
        map.put(tg8.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public q48 preferenceDao() {
        q48 q48Var;
        if (this._preferenceDao != null) {
            return this._preferenceDao;
        }
        synchronized (this) {
            try {
                if (this._preferenceDao == null) {
                    this._preferenceDao = new py5(this, 15);
                }
                q48Var = this._preferenceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q48Var;
    }

    public tg8 rawWorkInfoDao() {
        tg8 tg8Var;
        if (this._rawWorkInfoDao != null) {
            return this._rawWorkInfoDao;
        }
        synchronized (this) {
            try {
                if (this._rawWorkInfoDao == null) {
                    this._rawWorkInfoDao = new xj6(26);
                }
                tg8Var = this._rawWorkInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tg8Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public p5a systemIdInfoDao() {
        p5a p5aVar;
        if (this._systemIdInfoDao != null) {
            return this._systemIdInfoDao;
        }
        synchronized (this) {
            try {
                if (this._systemIdInfoDao == null) {
                    this._systemIdInfoDao = new pq(this, 1);
                }
                p5aVar = this._systemIdInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p5aVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public xub workNameDao() {
        xub xubVar;
        if (this._workNameDao != null) {
            return this._workNameDao;
        }
        synchronized (this) {
            try {
                if (this._workNameDao == null) {
                    this._workNameDao = new py5(this, 23);
                }
                xubVar = this._workNameDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xubVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public zub workProgressDao() {
        zub zubVar;
        if (this._workProgressDao != null) {
            return this._workProgressDao;
        }
        synchronized (this) {
            try {
                if (this._workProgressDao == null) {
                    this._workProgressDao = new pq(this, 6);
                }
                zubVar = this._workProgressDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zubVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public fvb workSpecDao() {
        fvb fvbVar;
        if (this._workSpecDao != null) {
            return this._workSpecDao;
        }
        synchronized (this) {
            try {
                if (this._workSpecDao == null) {
                    this._workSpecDao = new jvb(this);
                }
                fvbVar = this._workSpecDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fvbVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public lvb workTagDao() {
        lvb lvbVar;
        if (this._workTagDao != null) {
            return this._workTagDao;
        }
        synchronized (this) {
            try {
                if (this._workTagDao == null) {
                    this._workTagDao = new jw(this);
                }
                lvbVar = this._workTagDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lvbVar;
    }
}
