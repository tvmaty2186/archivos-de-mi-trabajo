package defpackage;

import android.os.SystemClock;
import defpackage.cn5;
import defpackage.gq;
import defpackage.lq;
import defpackage.vq;
import defpackage.ya;
import defpackage.zm5;
import java.io.File;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cn5 implements zp {
    public final vq a;
    public final nq b;
    public final we c;
    public final hb d;
    public final Function0 e;
    public final cr f;
    public final File g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f463i;
    public final Lazy j;
    public ScheduledFuture k;
    public JSONArray l;
    public volatile Long m;
    public volatile boolean n;
    public final AtomicBoolean o;
    public boolean p;
    public Pair q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;

    public cn5(vq vqVar, nq nqVar, we weVar, hb hbVar) {
        uo4 uo4Var = new uo4(29);
        this.a = vqVar;
        this.b = nqVar;
        this.c = weVar;
        this.d = hbVar;
        this.e = uo4Var;
        this.f = new cr(vqVar.a);
        this.g = new File(vqVar.e, "rate.json");
        this.f462h = new Object();
        this.j = a.b(new uo4(28));
        this.l = new JSONArray();
        final int i2 = 0;
        this.o = new AtomicBoolean(false);
        this.r = a.b(new Function0(this) { // from class: com.crazymaple.apm.runtime.capability.c
            public final /* synthetic */ cn5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                cn5 cn5Var = this.b;
                int i4 = 2;
                int i5 = 1;
                switch (i3) {
                    case 0:
                        vq vqVar2 = cn5Var.a;
                        gq gqVar = vqVar2.b;
                        return new com.crazymaple.apm.runtime.incident.a(gqVar, gqVar.k(), cn5Var.g, vqVar2.j.d, (2 & vqVar2.a.getApplicationInfo().flags) != 0, new lq(cn5Var, 5), new lq(cn5Var, 6), new ya(cn5Var, 16), new LagCapability$reportsPipeline$2$4(cn5Var), vqVar2.d.k, vqVar2.k);
                    default:
                        return new com.crazymaple.apm.stability.a(new LagCapability$monitorDelegate$1$1(cn5Var), new zm5(cn5Var, 8), new lq(cn5Var, 7), new lq(cn5Var, i5), new lq(cn5Var, i4), new lq(cn5Var, 3), new zm5(cn5Var, 0), new zm5(cn5Var, 1), new zm5(cn5Var, 2), new lq(cn5Var, 4), cn5Var.a.f4405i);
                }
            }
        });
        final int i3 = 1;
        this.s = a.b(new Function0(this) { // from class: com.crazymaple.apm.runtime.capability.c
            public final /* synthetic */ cn5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                cn5 cn5Var = this.b;
                int i5 = 2;
                int i6 = 1;
                switch (i4) {
                    case 0:
                        vq vqVar2 = cn5Var.a;
                        gq gqVar = vqVar2.b;
                        return new com.crazymaple.apm.runtime.incident.a(gqVar, gqVar.k(), cn5Var.g, vqVar2.j.d, (2 & vqVar2.a.getApplicationInfo().flags) != 0, new lq(cn5Var, 5), new lq(cn5Var, 6), new ya(cn5Var, 16), new LagCapability$reportsPipeline$2$4(cn5Var), vqVar2.d.k, vqVar2.k);
                    default:
                        return new com.crazymaple.apm.stability.a(new LagCapability$monitorDelegate$1$1(cn5Var), new zm5(cn5Var, 8), new lq(cn5Var, 7), new lq(cn5Var, i6), new lq(cn5Var, i5), new lq(cn5Var, 3), new zm5(cn5Var, 0), new zm5(cn5Var, 1), new zm5(cn5Var, 2), new lq(cn5Var, 4), cn5Var.a.f4405i);
                }
            }
        });
        this.t = a.b(new zm5(this, 7));
    }

    public static final boolean g(cn5 cn5Var, long j, dn5 dn5Var) {
        Long l;
        if (cn5Var.n && (l = cn5Var.m) != null && l.longValue() == j && !cn5Var.f463i && cn5Var.a.l.g.a) {
            return dn5Var == null || dn5Var.c();
        }
        return false;
    }

    @Override // defpackage.zp
    public final boolean a(iq iqVar) {
        iqVar.getClass();
        return iqVar.e;
    }

    @Override // defpackage.zp
    public final void b(vq vqVar) {
        if (this.a == vqVar) {
            i(new zm5(this, 6));
        } else {
            j2b.h("Check failed.");
        }
    }

    @Override // defpackage.zp
    public final void c() {
        i(new zm5(this, 5));
    }

    @Override // defpackage.zp
    public final void close() {
        this.f463i = true;
        synchronized (this.f462h) {
            try {
                if (this.s.isInitialized()) {
                    ((com.crazymaple.apm.stability.a) this.s.getValue()).c(false);
                }
                j(null);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zp
    public final void d(boolean z) {
        i(new zm5(this, 4));
    }

    public final JSONObject e() {
        return this.a.j.e;
    }

    public final void f() {
        synchronized (this.f462h) {
            try {
                if (!this.f463i && this.a.c.e.e && ((Boolean) this.c.invoke()).booleanValue() && ((in5) this.t.getValue()).a()) {
                    com.crazymaple.apm.stability.a aVar = (com.crazymaple.apm.stability.a) this.s.getValue();
                    if (!this.f463i) {
                        aVar.b();
                    }
                } else if (this.s.isInitialized()) {
                    ((com.crazymaple.apm.stability.a) this.s.getValue()).c((this.f463i || !((in5) this.t.getValue()).a() || this.a.d.j.g.a) ? false : true);
                    j(null);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() throws JSONException {
        if (!this.f463i && this.n && this.a.l.g.a) {
            JSONObject jSONObject = new JSONObject(((s78) this.j.getValue()).a());
            Pair pair = this.q;
            if (pair != null) {
                jSONObject.put("memory_footprint_mb", ((Number) pair.component2()).doubleValue()).put("memory_sample_elapsed_ms", ((Number) pair.component1()).longValue());
            }
            this.l.put(jSONObject);
            if (jSONObject.has("memory_footprint_mb")) {
                e().put("memory_mb", jSONObject.getDouble("memory_footprint_mb")).put("memory_sample_elapsed_ms", jSONObject.optLong("memory_sample_elapsed_ms")).put("last_elapsed_ms", SystemClock.elapsedRealtime());
            }
        }
    }

    public final void i(Function0 function0) {
        if (this.f463i) {
            return;
        }
        kr.b().execute(new oi5(1, this, function0));
    }

    public final void j(Long l) throws JSONException {
        ScheduledFuture scheduledFuture = this.k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.k = null;
        this.n = false;
        if (l == null || this.f463i) {
            return;
        }
        vq vqVar = this.a;
        if (vqVar.c.e.e && vqVar.l.g.a) {
            this.n = true;
            this.m = l;
            ((s78) this.j.getValue()).b();
            this.p = false;
            this.q = null;
            this.l = new JSONArray();
            h();
            this.k = kr.b().scheduleWithFixedDelay(new lw3(this, 15), 500L, 500L, TimeUnit.MILLISECONDS);
        }
    }
}
