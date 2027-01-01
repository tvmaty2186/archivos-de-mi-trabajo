package defpackage;

import android.content.Context;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class sz8 {
    public final c81 a;
    public final Context b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;
    public Executor f;
    public Executor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public st0 f4155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4156i;
    public final RoomDatabase.JournalMode j;
    public final long k;
    public final vz8 l;
    public final LinkedHashSet m;
    public final LinkedHashSet n;
    public final ArrayList o;
    public boolean p;
    public boolean q;
    public final boolean r;

    public sz8(Context context, Class cls, String str) {
        context.getClass();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.j = RoomDatabase.JournalMode.AUTOMATIC;
        this.k = -1L;
        this.l = new vz8(0);
        this.m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.o = new ArrayList();
        this.p = true;
        this.r = true;
        this.a = wq8.a(cls);
        this.b = context;
        this.c = str;
    }

    public final void a(nk6... nk6VarArr) {
        for (nk6 nk6Var : nk6VarArr) {
            Integer numValueOf = Integer.valueOf(nk6Var.startVersion);
            LinkedHashSet linkedHashSet = this.n;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(nk6Var.endVersion));
        }
        nk6[] nk6VarArr2 = (nk6[]) Arrays.copyOf(nk6VarArr, nk6VarArr.length);
        vz8 vz8Var = this.l;
        vz8Var.getClass();
        for (nk6 nk6Var2 : nk6VarArr2) {
            vz8Var.a(nk6Var2);
        }
    }

    public final RoomDatabase b() {
        String name;
        RoomDatabase roomDatabase;
        ClassNotFoundException classNotFoundException;
        String str;
        Executor executor = this.f;
        if (executor == null && this.g == null) {
            sx sxVar = tx.l;
            this.g = sxVar;
            this.f = sxVar;
        } else if (executor != null && this.g == null) {
            this.g = executor;
        } else if (executor == null) {
            this.f = this.g;
        }
        LinkedHashSet linkedHashSet = this.n;
        linkedHashSet.getClass();
        LinkedHashSet linkedHashSet2 = this.m;
        linkedHashSet2.getClass();
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                    gha.i(dv9.h("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ", iIntValue));
                    return null;
                }
            }
        }
        u2a xj6Var = this.f4155h;
        if (xj6Var == null) {
            xj6Var = new xj6(22);
        }
        u2a u2aVar = xj6Var;
        if (this.k > 0) {
            if (this.c != null) {
                zg0.p("Required value was null.");
                return null;
            }
            zg0.p("Cannot create auto-closing database for an in-memory database.");
            return null;
        }
        boolean z = this.f4156i;
        RoomDatabase.JournalMode journalMode = this.j;
        Context context = this.b;
        RoomDatabase.JournalMode journalModeResolve$room_runtime = journalMode.resolve$room_runtime(context);
        Executor executor2 = this.f;
        if (executor2 == null) {
            zg0.p("Required value was null.");
            return null;
        }
        Executor executor3 = this.g;
        if (executor3 == null) {
            zg0.p("Required value was null.");
            return null;
        }
        n22 n22Var = new n22(context, this.c, u2aVar, this.l, this.d, z, journalModeResolve$room_runtime, executor2, executor3, null, this.p, this.q, linkedHashSet2, null, null, null, this.e, this.o, false, null, null);
        n22Var.v = this.r;
        Class clsH = rv.H(this.a);
        Package r0 = clsH.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = clsH.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            try {
                if (name.length() == 0) {
                    str = strConcat;
                } else {
                    try {
                        str = name + '.' + strConcat;
                    } catch (ClassNotFoundException e) {
                        classNotFoundException = e;
                        roomDatabase = null;
                        gx8.j("Cannot find implementation for ", clsH.getCanonicalName(), ". ", strConcat, " does not exist. Is Room annotation processor correctly configured?", classNotFoundException);
                        return roomDatabase;
                    }
                }
                Class<?> cls = Class.forName(str, true, clsH.getClassLoader());
                cls.getClass();
                RoomDatabase roomDatabase2 = (RoomDatabase) cls.getDeclaredConstructor(null).newInstance(null);
                roomDatabase2.init(n22Var);
                return roomDatabase2;
            } catch (ClassNotFoundException e2) {
                roomDatabase = null;
                classNotFoundException = e2;
            }
        } catch (IllegalAccessException e3) {
            gx8.h(clsH.getCanonicalName(), e3, "Cannot access the constructor ");
            return null;
        } catch (InstantiationException e4) {
            gx8.h(clsH.getCanonicalName(), e4, "Failed to create an instance of ");
            return null;
        }
    }
}
