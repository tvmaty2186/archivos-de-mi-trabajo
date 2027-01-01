package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzdz;
import com.google.android.gms.internal.measurement.zzhx;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class oec implements vec {
    public static volatile oec J;
    public long A;
    public volatile Boolean B;
    public final Boolean C;
    public final Boolean D;
    public volatile boolean E;
    public int F;
    public int G;
    public final long I;
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final gc1 f;
    public final fac g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ydc f3799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final odc f3800i;
    public final gec j;
    public final ngc k;
    public final hhc l;
    public final ldc m;
    public final Clock n;
    public final tfc o;
    public final bfc p;
    public final n9c q;
    public final pfc r;
    public final String s;
    public kdc t;
    public xfc u;
    public obc v;
    public idc w;
    public qfc x;
    public Boolean z;
    public boolean y = false;
    public final AtomicInteger H = new AtomicInteger(0);

    public oec(zec zecVar) {
        Bundle bundle;
        boolean z = false;
        Preconditions.checkNotNull(zecVar);
        Context context = zecVar.a;
        gc1 gc1Var = new gc1(19);
        this.f = gc1Var;
        yzb.s = gc1Var;
        this.a = context;
        this.b = zecVar.b;
        this.c = zecVar.c;
        this.d = zecVar.d;
        this.e = zecVar.f4726h;
        this.B = zecVar.e;
        this.s = zecVar.j;
        this.E = true;
        zzdz zzdzVar = zecVar.g;
        if (zzdzVar != null && (bundle = zzdzVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.C = (Boolean) obj;
            }
            Object obj2 = zzdzVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.D = (Boolean) obj2;
            }
        }
        zzhx.zzb(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.n = defaultClock;
        Long l = zecVar.f4727i;
        this.I = l != null ? l.longValue() : defaultClock.currentTimeMillis();
        fac facVar = new fac(this);
        facVar.e = new hac();
        this.g = facVar;
        ydc ydcVar = new ydc(this);
        ydcVar.K();
        this.f3799h = ydcVar;
        odc odcVar = new odc(this);
        odcVar.K();
        this.f3800i = odcVar;
        hhc hhcVar = new hhc(this);
        hhcVar.K();
        this.l = hhcVar;
        this.m = new ldc(new cfc(this));
        this.q = new n9c(this);
        tfc tfcVar = new tfc(this);
        tfcVar.O();
        this.o = tfcVar;
        bfc bfcVar = new bfc(this);
        bfcVar.O();
        this.p = bfcVar;
        ngc ngcVar = new ngc(this);
        ngcVar.O();
        this.k = ngcVar;
        pfc pfcVar = new pfc(this);
        pfcVar.K();
        this.r = pfcVar;
        gec gecVar = new gec(this);
        gecVar.K();
        this.j = gecVar;
        zzdz zzdzVar2 = zecVar.g;
        boolean z2 = (zzdzVar2 == null || zzdzVar2.zzb == 0) ? false : true;
        if (context.getApplicationContext() instanceof Application) {
            c(bfcVar);
            oec oecVar = (oec) bfcVar.b;
            if (oecVar.a.getApplicationContext() instanceof Application) {
                Application application = (Application) oecVar.a.getApplicationContext();
                if (bfcVar.d == null) {
                    bfcVar.d = new mfc(bfcVar);
                }
                if (!z2) {
                    application.unregisterActivityLifecycleCallbacks(bfcVar.d);
                    application.registerActivityLifecycleCallbacks(bfcVar.d);
                    bfcVar.zzj().o.a("Registered activity lifecycle callback");
                }
            }
        } else {
            e(odcVar);
            odcVar.j.a("Application context is not an Application");
        }
        gecVar.R(new y7a(this, 14, zecVar, z));
    }

    public static oec a(Context context, zzdz zzdzVar, Long l) {
        Bundle bundle;
        if (zzdzVar != null && (zzdzVar.zze == null || zzdzVar.zzf == null)) {
            zzdzVar = new zzdz(zzdzVar.zza, zzdzVar.zzb, zzdzVar.zzc, zzdzVar.zzd, null, null, zzdzVar.zzg, null);
        }
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (J == null) {
            synchronized (oec.class) {
                try {
                    if (J == null) {
                        J = new oec(new zec(context, zzdzVar, l));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (zzdzVar != null && (bundle = zzdzVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            Preconditions.checkNotNull(J);
            J.B = Boolean.valueOf(zzdzVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        Preconditions.checkNotNull(J);
        return J;
    }

    public static void b(ve veVar) {
        if (veVar != null) {
            return;
        }
        j2b.h("Component not created");
    }

    public static void c(ucc uccVar) {
        if (uccVar == null) {
            j2b.h("Component not created");
        } else {
            if (uccVar.c) {
                return;
            }
            j2b.h("Component not initialized: ".concat(String.valueOf(uccVar.getClass())));
        }
    }

    public static void d(bdc bdcVar) {
        if (bdcVar != null) {
            return;
        }
        j2b.h("Component not created");
    }

    public static void e(wec wecVar) {
        if (wecVar == null) {
            j2b.h("Component not created");
        } else {
            if (wecVar.c) {
                return;
            }
            j2b.h("Component not initialized: ".concat(String.valueOf(wecVar.getClass())));
        }
    }

    public final boolean f() {
        return h() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    public final boolean g() {
        boolean z;
        boolean z2;
        ServiceInfo serviceInfo;
        if (!this.y) {
            j2b.h("AppMeasurement is not initialized");
            return false;
        }
        gec gecVar = this.j;
        e(gecVar);
        gecVar.I();
        Boolean bool = this.z;
        Clock clock = this.n;
        if (bool == null || this.A == 0 || (!bool.booleanValue() && Math.abs(clock.elapsedRealtime() - this.A) > 1000)) {
            this.A = clock.elapsedRealtime();
            hhc hhcVar = this.l;
            b(hhcVar);
            if (hhcVar.L0("android.permission.INTERNET") && hhcVar.L0("android.permission.ACCESS_NETWORK_STATE")) {
                Context context = this.a;
                if (!Wrappers.packageManager(context).isCallerInstantApp() && !this.g.U()) {
                    if (hhc.p0(context)) {
                        Preconditions.checkNotNull(context);
                        try {
                            PackageManager packageManager = context.getPackageManager();
                            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null && serviceInfo.enabled) {
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                    }
                    z = false;
                }
                z = true;
            } else {
                z = false;
            }
            this.z = Boolean.valueOf(z);
            if (z) {
                String strQ = j().Q();
                idc idcVarJ = j();
                idcVarJ.N();
                if (!hhcVar.u0(strQ, idcVarJ.o)) {
                    idc idcVarJ2 = j();
                    idcVarJ2.N();
                    z2 = TextUtils.isEmpty(idcVarJ2.o) ? false : true;
                }
                this.z = Boolean.valueOf(z2);
            }
        }
        return this.z.booleanValue();
    }

    public final int h() {
        gec gecVar = this.j;
        e(gecVar);
        gecVar.I();
        Boolean boolQ = this.g.Q("firebase_analytics_collection_deactivated");
        if (boolQ != null && boolQ.booleanValue()) {
            return 1;
        }
        Boolean bool = this.D;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        gec gecVar2 = this.j;
        e(gecVar2);
        gecVar2.I();
        if (!this.E) {
            return 8;
        }
        ydc ydcVar = this.f3799h;
        b(ydcVar);
        ydcVar.I();
        Boolean boolValueOf = ydcVar.P().contains("measurement_enabled") ? Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        Boolean boolQ2 = this.g.Q("firebase_analytics_collection_enabled");
        if (boolQ2 != null) {
            return boolQ2.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.C;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.B == null || this.B.booleanValue()) ? 0 : 7;
    }

    public final obc i() {
        e(this.v);
        return this.v;
    }

    public final idc j() {
        c(this.w);
        return this.w;
    }

    public final kdc k() {
        c(this.t);
        return this.t;
    }

    public final ldc l() {
        return this.m;
    }

    public final qfc m() {
        d(this.x);
        return this.x;
    }

    public final xfc n() {
        c(this.u);
        return this.u;
    }

    public final void o() {
        b(this.l);
    }

    @Override // defpackage.vec
    public final Context zza() {
        return this.a;
    }

    @Override // defpackage.vec
    public final Clock zzb() {
        return this.n;
    }

    @Override // defpackage.vec
    public final gc1 zzd() {
        return this.f;
    }

    @Override // defpackage.vec
    public final odc zzj() {
        odc odcVar = this.f3800i;
        e(odcVar);
        return odcVar;
    }

    @Override // defpackage.vec
    public final gec zzl() {
        gec gecVar = this.j;
        e(gecVar);
        return gecVar;
    }
}
