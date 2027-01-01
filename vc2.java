package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.constraints.b;
import androidx.work.impl.constraints.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vc2 implements de7 {
    public final Context a;
    public final int b;
    public final tub c;
    public final c5a d;
    public final b e;
    public final Object f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zb9 f4375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f49 f4376i;
    public PowerManager.WakeLock j;
    public boolean k;
    public final mu9 l;
    public final ns1 m;
    public volatile yh5 n;

    static {
        vy5.e("DelayMetCommandHandler");
    }

    public vc2(Context context, int i2, c5a c5aVar, mu9 mu9Var) {
        this.a = context;
        this.b = i2;
        this.d = c5aVar;
        this.c = mu9Var.a;
        this.l = mu9Var;
        sha shaVar = c5aVar.e.j;
        vub vubVar = (vub) c5aVar.b;
        this.f4375h = vubVar.a;
        this.f4376i = vubVar.d;
        this.m = vubVar.b;
        this.e = new b(shaVar);
        this.k = false;
        this.g = 0;
        this.f = new Object();
    }

    public static void a(vc2 vc2Var) {
        int i2 = vc2Var.b;
        f49 f49Var = vc2Var.f4376i;
        Context context = vc2Var.a;
        c5a c5aVar = vc2Var.d;
        tub tubVar = vc2Var.c;
        String str = tubVar.a;
        if (vc2Var.g >= 2) {
            vy5.c().getClass();
            return;
        }
        vc2Var.g = 2;
        vy5.c().getClass();
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        oh1.d(intent, tubVar);
        f49Var.execute(new wu(c5aVar, intent, i2, 4));
        if (!c5aVar.d.e(tubVar.a)) {
            vy5.c().getClass();
            return;
        }
        vy5.c().getClass();
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        oh1.d(intent2, tubVar);
        f49Var.execute(new wu(c5aVar, intent2, i2, 4));
    }

    public static void b(vc2 vc2Var) {
        if (vc2Var.g != 0) {
            vy5 vy5VarC = vy5.c();
            Objects.toString(vc2Var.c);
            vy5VarC.getClass();
            return;
        }
        vc2Var.g = 1;
        vy5 vy5VarC2 = vy5.c();
        Objects.toString(vc2Var.c);
        vy5VarC2.getClass();
        if (!vc2Var.d.d.h(vc2Var.l, null)) {
            vc2Var.c();
            return;
        }
        ovb ovbVar = vc2Var.d.c;
        tub tubVar = vc2Var.c;
        synchronized (ovbVar.d) {
            vy5 vy5VarC3 = vy5.c();
            Objects.toString(tubVar);
            vy5VarC3.getClass();
            ovbVar.a(tubVar);
            nvb nvbVar = new nvb(ovbVar, tubVar);
            ovbVar.b.put(tubVar, nvbVar);
            ovbVar.c.put(tubVar, vc2Var);
            ((Handler) ovbVar.a.b).postDelayed(nvbVar, 600000L);
        }
    }

    public final void c() {
        synchronized (this.f) {
            try {
                if (this.n != null) {
                    this.n.h(null);
                }
                this.d.c.a(this.c);
                PowerManager.WakeLock wakeLock = this.j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    vy5 vy5VarC = vy5.c();
                    Objects.toString(this.j);
                    Objects.toString(this.c);
                    vy5VarC.getClass();
                    this.j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() throws Throwable {
        String str = this.c.a;
        Context context = this.a;
        StringBuilder sbS = ij6.s(str, " (");
        sbS.append(this.b);
        sbS.append(")");
        this.j = hlb.a(context, sbS.toString());
        vy5 vy5VarC = vy5.c();
        Objects.toString(this.j);
        vy5VarC.getClass();
        this.j.acquire();
        evb evbVarH = ((jvb) this.d.e.c.workSpecDao()).h(str);
        if (evbVarH == null) {
            this.f4375h.execute(new uc2(this, 0));
            return;
        }
        boolean zI = evbVarH.i();
        this.k = zI;
        if (zI) {
            this.n = c.a(this.e, evbVarH, this.m, this);
        } else {
            vy5.c().getClass();
            this.f4375h.execute(new uc2(this, 1));
        }
    }

    @Override // defpackage.de7
    public final void e(evb evbVar, uo1 uo1Var) {
        boolean z = uo1Var instanceof so1;
        zb9 zb9Var = this.f4375h;
        if (z) {
            zb9Var.execute(new uc2(this, 1));
        } else {
            zb9Var.execute(new uc2(this, 0));
        }
    }

    public final void f(boolean z) {
        vy5 vy5VarC = vy5.c();
        tub tubVar = this.c;
        Objects.toString(tubVar);
        vy5VarC.getClass();
        c();
        int i2 = this.b;
        c5a c5aVar = this.d;
        f49 f49Var = this.f4376i;
        Context context = this.a;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            oh1.d(intent, tubVar);
            f49Var.execute(new wu(c5aVar, intent, i2, 4));
        }
        if (this.k) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            f49Var.execute(new wu(c5aVar, intent2, i2, 4));
        }
    }
}
