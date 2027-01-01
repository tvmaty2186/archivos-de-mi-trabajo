package defpackage;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.datasource.c;
import com.facebook.datasource.e;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q0 implements d13 {
    public static final Map q = ImmutableMap.of("component_tag", "drawee");
    public static final Map r = ImmutableMap.of("origin", "memory_bitmap", "origin_sub", "shortcut");
    public static final Class s = q0.class;
    public final e13 a;
    public final oc2 b;
    public final Executor c;
    public pr1 d;
    public final vx3 e;
    public d74 f;
    public n32 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f3922i;
    public boolean j;
    public boolean k;
    public boolean l;
    public e m;
    public Object n;
    public boolean o;
    public Drawable p;

    public q0(oc2 oc2Var, Executor executor) {
        this.a = e13.c ? new e13() : e13.b;
        this.e = new vx3();
        this.o = true;
        this.b = oc2Var;
        this.c = executor;
        f(null, null);
    }

    public final void a(pr1 pr1Var) {
        pr1Var.getClass();
        pr1 pr1Var2 = this.d;
        if (pr1Var2 instanceof p0) {
            ((p0) pr1Var2).a(pr1Var);
            return;
        }
        if (pr1Var2 == null) {
            this.d = pr1Var;
            return;
        }
        w34.y();
        p0 p0Var = new p0();
        p0Var.a(pr1Var2);
        p0Var.a(pr1Var);
        w34.y();
        this.d = p0Var;
    }

    public abstract Drawable b(Object obj);

    public final pr1 c() {
        pr1 pr1Var = this.d;
        return pr1Var == null ? kd0.a : pr1Var;
    }

    public abstract ps4 d(Object obj);

    public final d74 e() {
        d74 d74Var = this.f;
        if (d74Var != null) {
            return d74Var;
        }
        x7c.j(this.f3922i, "mSettableDraweeHierarchy is null; Caller context: ");
        return null;
    }

    public final synchronized void f(Object obj, String str) {
        oc2 oc2Var;
        try {
            w34.y();
            this.a.a(DraweeEventTracker$Event.ON_INIT_CONTROLLER);
            if (!this.o && (oc2Var = this.b) != null) {
                oc2Var.d(this);
            }
            this.j = false;
            n();
            pr1 pr1Var = this.d;
            if (pr1Var instanceof p0) {
                p0 p0Var = (p0) pr1Var;
                synchronized (p0Var) {
                    p0Var.a.clear();
                }
            } else {
                this.d = null;
            }
            d74 d74Var = this.f;
            if (d74Var != null) {
                d74Var.f.v(d74Var.a);
                d74Var.g();
                f09 f09Var = this.f.d;
                f09Var.d = null;
                f09Var.invalidateSelf();
                this.f = null;
            }
            this.g = null;
            xi3.a.getClass();
            if (nl4.z(2)) {
                xi3.j(s, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f3921h, str);
            }
            this.f3921h = str;
            this.f3922i = obj;
            w34.y();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean g(String str, e eVar) {
        if (eVar == null && this.m == null) {
            return true;
        }
        return str.equals(this.f3921h) && eVar == this.m && this.k;
    }

    public final void h(String str, Throwable th) {
        boolean z = nl4.z(2);
        nl4 nl4Var = xi3.a;
        nl4Var.getClass();
        if (z) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.f3921h;
            nl4Var.getClass();
            if (z) {
                nl4.C(2, s.getSimpleName(), String.format(null, "controller %x %s: %s: failure: %s", numValueOf, str2, str, th));
            }
        }
    }

    public final void i(Object obj, String str) {
        boolean z = nl4.z(2);
        xi3.a.getClass();
        if (z) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.f3921h;
            String simpleName = obj != null ? obj.getClass().getSimpleName() : "<null>";
            u62 u62Var = (u62) obj;
            Object[] objArr = {numValueOf, str2, str, simpleName, Integer.valueOf((u62Var == null || !u62Var.s()) ? 0 : System.identityHashCode(u62Var.b.a()))};
            if (z) {
                nl4.C(2, s.getSimpleName(), String.format(null, "controller %x %s: %s: image: %s %x", objArr));
            }
        }
    }

    public final oc2 j(Map map, Map map2) {
        d74 d74Var = this.f;
        if (d74Var != null) {
            String.valueOf(!(d74Var.e(2) instanceof z59) ? null : d74Var.f(2).d);
            if (d74Var.e(2) instanceof z59) {
                d74Var.f(2);
            }
        }
        d74 d74Var2 = this.f;
        Rect bounds = d74Var2 != null ? d74Var2.d.getBounds() : null;
        Object obj = this.f3922i;
        Map map3 = q;
        map3.getClass();
        Map map4 = r;
        map4.getClass();
        oc2 oc2Var = new oc2(4, false);
        if (bounds != null) {
            bounds.width();
            bounds.height();
        }
        oc2Var.b = obj;
        oc2Var.e = map;
        oc2Var.f = map2;
        oc2Var.d = map4;
        oc2Var.c = map3;
        return oc2Var;
    }

    public final void k(String str, e eVar, Throwable th, boolean z) {
        w34.y();
        if (!g(str, eVar)) {
            h("ignore_old_datasource @ onFailure", th);
            eVar.close();
            w34.y();
            return;
        }
        this.a.a(z ? DraweeEventTracker$Event.ON_DATASOURCE_FAILURE : DraweeEventTracker$Event.ON_DATASOURCE_FAILURE_INT);
        vx3 vx3Var = this.e;
        if (z) {
            h("final_failed @ onFailure", th);
            this.m = null;
            this.l = true;
            d74 d74Var = this.f;
            if (d74Var != null) {
                ak3 ak3Var = d74Var.e;
                ak3Var.r++;
                d74Var.c();
                if (ak3Var.c(5) != null) {
                    d74Var.b(5);
                } else {
                    d74Var.b(1);
                }
                ak3Var.a();
            }
            oc2 oc2VarJ = j(eVar == null ? null : ((c) eVar).a, null);
            c().l(this.f3921h, th);
            vx3Var.a(this.f3921h, th, oc2VarJ);
        } else {
            h("intermediate_failed @ onFailure", th);
            c().r(this.f3921h, th);
            vx3Var.c(this.f3921h);
        }
        w34.y();
    }

    public final void l(String str, e eVar, Object obj, float f, boolean z, boolean z2, boolean z3) {
        try {
            w34.y();
            if (!g(str, eVar)) {
                i(obj, "ignore_old_datasource @ onNewResult");
                u62.p((u62) obj);
                eVar.close();
                w34.y();
                return;
            }
            this.a.a(z ? DraweeEventTracker$Event.ON_DATASOURCE_RESULT : DraweeEventTracker$Event.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableB = b(obj);
                Object obj2 = this.n;
                this.n = obj;
                this.p = drawableB;
                try {
                    if (z) {
                        i(obj, "set_final_result @ onNewResult");
                        this.m = null;
                        e().h(drawableB, 1.0f, z2);
                        p(str, obj, eVar);
                    } else if (z3) {
                        i(obj, "set_temporary_result @ onNewResult");
                        e().h(drawableB, 1.0f, z2);
                        p(str, obj, eVar);
                    } else {
                        i(obj, "set_intermediate_result @ onNewResult");
                        e().h(drawableB, f, z2);
                        ps4 ps4VarD = d(obj);
                        c().j(ps4VarD, str);
                        this.e.d(ps4VarD, str);
                    }
                    if (obj2 != null && obj2 != obj) {
                        i(obj2, "release_previous_result @ onNewResult");
                        u62.p((u62) obj2);
                    }
                    w34.y();
                } catch (Throwable th) {
                    if (obj2 != null && obj2 != obj) {
                        i(obj2, "release_previous_result @ onNewResult");
                        u62.p((u62) obj2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                i(obj, "drawable_failed @ onNewResult");
                u62.p((u62) obj);
                k(str, eVar, e, z);
                w34.y();
            }
        } catch (Throwable th2) {
            w34.y();
            throw th2;
        }
    }

    public final void m() {
        this.a.a(DraweeEventTracker$Event.ON_RELEASE_CONTROLLER);
        d74 d74Var = this.f;
        if (d74Var != null) {
            d74Var.f.v(d74Var.a);
            d74Var.g();
        }
        n();
    }

    public final void n() {
        Map map;
        boolean z = this.k;
        this.k = false;
        this.l = false;
        e eVar = this.m;
        Map map2 = null;
        if (eVar != null) {
            map = ((c) eVar).a;
            eVar.close();
            this.m = null;
        } else {
            map = null;
        }
        this.p = null;
        Object obj = this.n;
        if (obj != null) {
            ps4 ps4VarD = d(obj);
            Map extras = ps4VarD == null ? null : ps4VarD.getExtras();
            i(this.n, "release");
            u62.p((u62) this.n);
            this.n = null;
            map2 = extras;
        }
        if (z) {
            c().d(this.f3921h);
            this.e.e(this.f3921h, j(map, map2));
        }
    }

    public final void o(e eVar, ps4 ps4Var) {
        c().q(this.f3922i, this.f3921h);
        this.e.f(this.f3921h, this.f3922i, j(eVar == null ? null : ((c) eVar).a, ps4Var != null ? ps4Var.getExtras() : null));
    }

    public final void p(String str, Object obj, e eVar) {
        ps4 ps4VarD = d(obj);
        pr1 pr1VarC = c();
        Object obj2 = this.p;
        pr1VarC.o(str, ps4VarD, obj2 instanceof Animatable ? (Animatable) obj2 : null);
        this.e.b(str, ps4VarD, j(eVar == null ? null : ((c) eVar).a, ps4VarD != null ? ps4VarD.getExtras() : null));
    }

    public String toString() {
        i93 i93VarJ0 = tv.j0(this);
        i93VarJ0.x("isAttached", this.j);
        i93VarJ0.x("isRequestSubmitted", this.k);
        i93VarJ0.x("hasFetchFailed", this.l);
        u62 u62Var = (u62) this.n;
        i93VarJ0.y(String.valueOf((u62Var == null || !u62Var.s()) ? 0 : System.identityHashCode(u62Var.b.a())), "fetchedImage");
        i93VarJ0.y(this.a.a.toString(), "events");
        return i93VarJ0.toString();
    }
}
