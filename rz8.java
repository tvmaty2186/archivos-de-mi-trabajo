package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.d;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rz8 {
    public boolean a;
    public boolean b;
    public final n22 c;
    public final a09 d;
    public final List e;
    public final fn1 f;
    public final v2a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s2a f4084h;

    public rz8(n22 n22Var, a09 a09Var, Function2 function2) {
        int i2;
        fn1 fn1VarC0;
        n22Var.getClass();
        this.c = n22Var;
        this.d = a09Var;
        List list = n22Var.e;
        RoomDatabase.JournalMode journalMode = n22Var.g;
        u2a u2aVar = n22Var.c;
        h29 h29Var = n22Var.t;
        String str = n22Var.b;
        this.e = list == null ? EmptyList.INSTANCE : list;
        if (h29Var != null) {
            this.g = null;
            if (h29Var.e()) {
                fn1VarC0 = new d(new j8c(this, h29Var), str == null ? ":memory:" : str, function2);
            } else if (str == null) {
                fn1VarC0 = lu0.d0(new j8c(this, h29Var));
            } else {
                j8c j8cVar = new j8c(this, h29Var);
                journalMode.getClass();
                int[] iArr = yg0.$EnumSwitchMapping$0;
                int i3 = iArr[journalMode.ordinal()];
                if (i3 == 1) {
                    i2 = 1;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + journalMode + '\'').toString());
                    }
                    i2 = 4;
                }
                int i4 = iArr[journalMode.ordinal()];
                if (i4 != 1 && i4 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + journalMode + '\'').toString());
                }
                fn1VarC0 = lu0.c0(j8cVar, str, i2);
            }
            this.f = fn1VarC0;
        } else {
            if (u2aVar == null) {
                zg0.p("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            Context context = n22Var.a;
            context.getClass();
            v2a v2aVarB = u2aVar.b(new t2a(context, str, new qz8(this, a09Var.getVersion()), false, false));
            this.g = v2aVarB;
            this.f = new d(new qp9(v2aVarB), str == null ? ":memory:" : str, function2);
        }
        boolean z = journalMode == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        v2a v2aVar = this.g;
        if (v2aVar != null) {
            v2aVar.setWriteAheadLoggingEnabled(z);
        }
    }

    public static final void a(rz8 rz8Var, g29 g29Var) throws Throwable {
        Object objH;
        a09 a09Var = rz8Var.d;
        n22 n22Var = rz8Var.c;
        RoomDatabase.JournalMode journalMode = n22Var.g;
        RoomDatabase.JournalMode journalMode2 = RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        if (journalMode == journalMode2) {
            l8c.h("PRAGMA journal_mode = WAL", g29Var);
        } else {
            l8c.h("PRAGMA journal_mode = TRUNCATE", g29Var);
        }
        if (n22Var.g == journalMode2) {
            l8c.h("PRAGMA synchronous = NORMAL", g29Var);
        } else {
            l8c.h("PRAGMA synchronous = FULL", g29Var);
        }
        b(g29Var);
        n29 n29VarO = g29Var.O("PRAGMA user_version");
        try {
            n29VarO.N();
            int i2 = (int) n29VarO.getLong(0);
            abc.t(n29VarO, null);
            if (i2 != a09Var.getVersion()) {
                l8c.h("BEGIN EXCLUSIVE TRANSACTION", g29Var);
                try {
                    px8 px8Var = Result.Companion;
                    if (i2 == 0) {
                        rz8Var.c(g29Var);
                    } else {
                        rz8Var.d(g29Var, i2, a09Var.getVersion());
                    }
                    l8c.h("PRAGMA user_version = " + a09Var.getVersion(), g29Var);
                    objH = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m813isSuccessimpl(objH)) {
                    l8c.h("END TRANSACTION", g29Var);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    l8c.h("ROLLBACK TRANSACTION", g29Var);
                    throw thM809exceptionOrNullimpl;
                }
            }
            rz8Var.e(g29Var);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                abc.t(n29VarO, th2);
                throw th3;
            }
        }
    }

    public static void b(g29 g29Var) {
        n29 n29VarO = g29Var.O("PRAGMA busy_timeout");
        try {
            n29VarO.N();
            long j = n29VarO.getLong(0);
            abc.t(n29VarO, null);
            if (j < 3000) {
                l8c.h("PRAGMA busy_timeout = 3000", g29Var);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public final void c(g29 g29Var) {
        g29Var.getClass();
        n29 n29VarO = g29Var.O("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (n29VarO.N() && n29VarO.getLong(0) == 0) {
                z = true;
            }
            abc.t(n29VarO, null);
            a09 a09Var = this.d;
            a09Var.createAllTables(g29Var);
            if (!z) {
                zz8 zz8VarOnValidateSchema = a09Var.onValidateSchema(g29Var);
                if (!zz8VarOnValidateSchema.a) {
                    gx8.g(zz8VarOnValidateSchema.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            f(g29Var);
            a09Var.onCreate(g29Var);
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                ((tz8) it.next()).onCreate(g29Var);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public final void d(g29 g29Var, int i2, int i3) {
        g29Var.getClass();
        n22 n22Var = this.c;
        List listN = ki1.n(n22Var.d, i2, i3);
        a09 a09Var = this.d;
        if (listN != null) {
            a09Var.onPreMigrate(g29Var);
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                ((nk6) it.next()).migrate(g29Var);
            }
            zz8 zz8VarOnValidateSchema = a09Var.onValidateSchema(g29Var);
            if (!zz8VarOnValidateSchema.a) {
                gx8.g(zz8VarOnValidateSchema.b, "Migration didn't properly handle: ");
                return;
            } else {
                a09Var.onPostMigrate(g29Var);
                f(g29Var);
                return;
            }
        }
        if (ki1.y(n22Var, i2, i3)) {
            throw new IllegalStateException(("A migration from " + i2 + " to " + i3 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (n22Var.s) {
            n29 n29VarO = g29Var.O("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                ListBuilder listBuilderA = a.a();
                while (n29VarO.N()) {
                    String strT0 = n29VarO.t0(0);
                    if (!kotlin.text.d.y(strT0, "sqlite_", false) && !strT0.equals("android_metadata")) {
                        listBuilderA.add(new Pair(strT0, Boolean.valueOf(Intrinsics.b(n29VarO.t0(1), MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW))));
                    }
                }
                List<Pair> listBuild = listBuilderA.build();
                abc.t(n29VarO, null);
                for (Pair pair : listBuild) {
                    String str = (String) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        l8c.h("DROP VIEW IF EXISTS `" + str + '`', g29Var);
                    } else {
                        l8c.h("DROP TABLE IF EXISTS `" + str + '`', g29Var);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    abc.t(n29VarO, th);
                    throw th2;
                }
            }
        } else {
            a09Var.dropAllTables(g29Var);
        }
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((tz8) it2.next()).onDestructiveMigration(g29Var);
        }
        a09Var.createAllTables(g29Var);
    }

    public final void e(g29 g29Var) throws Throwable {
        Object objH;
        g29Var.getClass();
        n29 n29VarO = g29Var.O("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = n29VarO.N() && n29VarO.getLong(0) != 0;
            abc.t(n29VarO, null);
            a09 a09Var = this.d;
            if (z) {
                n29 n29VarO2 = g29Var.O("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strT0 = n29VarO2.N() ? n29VarO2.t0(0) : null;
                    abc.t(n29VarO2, null);
                    if (!Intrinsics.b(a09Var.getIdentityHash(), strT0) && !Intrinsics.b(a09Var.getLegacyIdentityHash(), strT0)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + a09Var.getIdentityHash() + ", found: " + strT0).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        abc.t(n29VarO2, th);
                        throw th2;
                    }
                }
            } else {
                l8c.h("BEGIN EXCLUSIVE TRANSACTION", g29Var);
                try {
                    px8 px8Var = Result.Companion;
                    zz8 zz8VarOnValidateSchema = a09Var.onValidateSchema(g29Var);
                    if (!zz8VarOnValidateSchema.a) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + zz8VarOnValidateSchema.b).toString());
                    }
                    a09Var.onPostMigrate(g29Var);
                    f(g29Var);
                    objH = Result.m806constructorimpl(Unit.a);
                    if (Result.m813isSuccessimpl(objH)) {
                        l8c.h("END TRANSACTION", g29Var);
                    }
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                    if (thM809exceptionOrNullimpl != null) {
                        l8c.h("ROLLBACK TRANSACTION", g29Var);
                        throw thM809exceptionOrNullimpl;
                    }
                    Result.m805boximpl(objH);
                } catch (Throwable th3) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th3);
                }
            }
            a09Var.onOpen(g29Var);
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                ((tz8) it.next()).onOpen(g29Var);
            }
            this.a = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                abc.t(n29VarO, th4);
                throw th5;
            }
        }
    }

    public final void f(g29 g29Var) {
        l8c.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", g29Var);
        l8c.h(f94.n(this.d.getIdentityHash()), g29Var);
    }

    public rz8(n22 n22Var, rz7 rz7Var, Function2 function2) {
        n22Var.getClass();
        RoomDatabase.JournalMode journalMode = n22Var.g;
        this.c = n22Var;
        this.d = new pz8(-1, "", "");
        List list = n22Var.e;
        this.e = list == null ? EmptyList.INSTANCE : list;
        ArrayList arrayListC0 = CollectionsKt.c0(list == null ? EmptyList.INSTANCE : list, new n81(new rz7(this, 17)));
        Context context = n22Var.a;
        String str = n22Var.b;
        u2a u2aVar = n22Var.c;
        vz8 vz8Var = n22Var.d;
        boolean z = n22Var.f;
        Executor executor = n22Var.f3694h;
        Executor executor2 = n22Var.f3695i;
        Intent intent = n22Var.j;
        boolean z2 = n22Var.k;
        boolean z3 = n22Var.l;
        Set set = n22Var.m;
        String str2 = n22Var.n;
        File file = n22Var.o;
        Callable callable = n22Var.p;
        List list2 = n22Var.q;
        List list3 = n22Var.r;
        boolean z4 = n22Var.s;
        h29 h29Var = n22Var.t;
        CoroutineContext coroutineContext = n22Var.u;
        context.getClass();
        vz8Var.getClass();
        journalMode.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        v2a v2aVar = (v2a) rz7Var.invoke(new n22(context, str, u2aVar, vz8Var, arrayListC0, z, journalMode, executor, executor2, intent, z2, z3, set, str2, file, callable, list2, list3, z4, h29Var, coroutineContext));
        this.g = v2aVar;
        qp9 qp9Var = new qp9(v2aVar);
        String str3 = n22Var.b;
        this.f = new d(qp9Var, str3 == null ? ":memory:" : str3, function2);
        boolean z5 = journalMode == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        if (v2aVar != null) {
            v2aVar.setWriteAheadLoggingEnabled(z5);
        }
    }
}
