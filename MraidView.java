package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import defpackage.ab1;
import defpackage.ar4;
import defpackage.cf;
import defpackage.g00;
import defpackage.gb6;
import defpackage.gi5;
import defpackage.hp6;
import defpackage.iy4;
import defpackage.lp6;
import defpackage.mp6;
import defpackage.np6;
import defpackage.sya;
import defpackage.uq4;
import defpackage.vq4;
import defpackage.z81;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.view.CloseableLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public class MraidView extends CloseableLayout implements ab1, uq4 {
    public static final /* synthetic */ int I = 0;
    public final IabElementStyle A;
    public final IabElementStyle B;
    public final IabElementStyle C;
    public boolean D;
    public final ar4 E;
    public final vq4 F;
    public boolean G;
    public Integer H;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableContextWrapper f3161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MraidAdView f3162i;
    public CloseableLayout j;
    public vq4 k;
    public WeakReference l;
    public String m;
    public np6 n;
    public final MraidAdMeasurer o;
    public final CacheControl p;
    public final float q;
    public final float r;
    public final float s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final AtomicBoolean x;
    public final AtomicBoolean y;
    public final cf z;

    public MraidView(Context context, lp6 lp6Var) {
        super(context);
        this.x = new AtomicBoolean(false);
        this.y = new AtomicBoolean(false);
        this.D = false;
        this.G = false;
        this.f3161h = new MutableContextWrapper(context);
        this.n = lp6Var.e;
        this.p = lp6Var.b;
        this.q = lp6Var.k;
        this.r = lp6Var.l;
        float f = lp6Var.m;
        this.s = f;
        this.t = lp6Var.n;
        this.u = lp6Var.o;
        this.v = lp6Var.p;
        this.w = lp6Var.q;
        MraidAdMeasurer mraidAdMeasurer = lp6Var.f;
        this.o = mraidAdMeasurer;
        this.A = lp6Var.g;
        this.B = lp6Var.f3587h;
        this.C = lp6Var.f3588i;
        IabElementStyle iabElementStyle = lp6Var.j;
        Context applicationContext = context.getApplicationContext();
        MraidPlacementType mraidPlacementType = lp6Var.a;
        gb6 gb6Var = new gb6(this);
        applicationContext.getClass();
        MraidAdView mraidAdView = new MraidAdView(applicationContext, mraidPlacementType, lp6Var.c, lp6Var.d, null, null, null, lp6Var.r, gb6Var, null, null);
        this.f3162i = mraidAdView;
        addView(mraidAdView, new FrameLayout.LayoutParams(-1, -1, 17));
        if (f > 0.0f) {
            vq4 vq4Var = new vq4(4, null);
            this.F = vq4Var;
            vq4Var.b(context, this, iabElementStyle);
            ar4 ar4Var = new ar4(this, new iy4(this));
            this.E = ar4Var;
            if (ar4Var.d != f) {
                ar4Var.d = f;
                ar4Var.e = (long) (f * 1000.0f);
                if (isShown() && ar4Var.e != 0) {
                    postDelayed(ar4Var.f288h, 16L);
                }
            }
        }
        this.z = new cf(this, 7);
        setCloseClickListener(this);
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.registerAdContainer(this);
            mraidAdMeasurer.registerAdView(mraidAdView.getWebView());
        }
    }

    @Override // defpackage.uq4
    public final void a() {
        setLoadingVisible(false);
    }

    @Override // defpackage.uq4
    public final void b() {
        MraidAdMeasurer mraidAdMeasurer = this.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdClicked();
        }
    }

    @Override // defpackage.ab1
    public final void c() {
        m();
    }

    @Override // defpackage.ab1
    public final void e() {
        if (!this.f3162i.n.get() && this.v && this.s == 0.0f) {
            n();
        }
    }

    @Override // io.bidmachine.iab.view.CloseableLayout
    public final boolean f() {
        if (getOnScreenTimeMs() > 30000) {
            return true;
        }
        h hVar = this.f3162i.t;
        if (hVar.k) {
            return true;
        }
        if (this.t || !hVar.j) {
            return super.f();
        }
        return false;
    }

    public final void h(int i2) {
        if (this.w) {
            boolean z = this.G && i2 == 0;
            if (this.y.compareAndSet(!z, z)) {
                this.f3162i.k(z);
            }
        }
    }

    public final void i(hp6 hp6Var) {
        if (hp6Var == null) {
            return;
        }
        Activity activityQ = q();
        e.a("MraidView", "applyOrientation: %s", hp6Var);
        int i2 = 0;
        if (activityQ == null) {
            e.a("MraidView", "no any interacted activities", new Object[0]);
            return;
        }
        this.H = Integer.valueOf(activityQ.getRequestedOrientation());
        int i3 = activityQ.getResources().getConfiguration().orientation == 1 ? 1 : 0;
        int i4 = hp6Var.b;
        if (i4 == 0) {
            i2 = 1;
        } else if (i4 != 1) {
            i2 = hp6Var.a ? -1 : i3;
        }
        activityQ.setRequestedOrientation(i2);
    }

    public final void j(CloseableLayout closeableLayout, boolean z) {
        setCloseClickListener(this);
        closeableLayout.setCloseStyle(this.A);
        closeableLayout.setCountDownStyle(this.B);
        k(z);
    }

    public final void k(boolean z) {
        boolean z2 = !z || this.t;
        CloseableLayout closeableLayout = this.j;
        float f = this.r;
        if (closeableLayout != null) {
            closeableLayout.g(f, z2);
        } else if (this.f3162i.h()) {
            if (this.D) {
                f = 0.0f;
            }
            g(f, z2);
        }
    }

    public final void l() {
        Integer num;
        this.n = null;
        this.l = null;
        Activity activityQ = q();
        if (activityQ != null && (num = this.H) != null) {
            activityQ.setRequestedOrientation(num.intValue());
            this.H = null;
        }
        CloseableLayout closeableLayout = this.j;
        if (closeableLayout != null) {
            closeableLayout.removeAllViews();
            sya.h(closeableLayout);
        }
        this.f3162i.e();
        ar4 ar4Var = this.E;
        if (ar4Var != null) {
            MraidView mraidView = ar4Var.a;
            mraidView.removeCallbacks(ar4Var.f288h);
            mraidView.getViewTreeObserver().removeGlobalOnLayoutListener(ar4Var.g);
        }
    }

    public final void m() {
        if (this.f3162i.n.get() || !this.u) {
            sya.g(new gi5(this, 8));
        } else {
            n();
        }
    }

    public final void n() {
        getContext();
        IabElementStyle iabElementStyleB = g00.b(this.A);
        Integer horizontalPosition = iabElementStyleB.getHorizontalPosition();
        horizontalPosition.getClass();
        Integer verticalPosition = iabElementStyleB.getVerticalPosition();
        verticalPosition.getClass();
        this.f3162i.g(new z81(null, horizontalPosition, verticalPosition));
    }

    public final void o() {
        np6 np6Var;
        if (this.x.getAndSet(true) || (np6Var = this.n) == null) {
            return;
        }
        np6Var.z(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        h(getVisibility());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        h(getVisibility());
    }

    @Override // io.bidmachine.iab.view.CloseableLayout, android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        h(i2);
    }

    public final void p(String str) {
        MraidAdMeasurer mraidAdMeasurer = this.o;
        if (mraidAdMeasurer != null && str != null) {
            str = mraidAdMeasurer.prepareCreativeForMeasure(str);
        }
        int i2 = mp6.a[this.p.ordinal()];
        MraidAdView mraidAdView = this.f3162i;
        if (i2 == 1) {
            mraidAdView.i(str);
            return;
        }
        if (i2 == 2) {
            this.m = str;
            o();
        } else {
            if (i2 != 3) {
                return;
            }
            o();
            mraidAdView.i(str);
        }
    }

    public final Activity q() {
        WeakReference weakReference = this.l;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final void r(Activity activity) {
        int i2 = mp6.a[this.p.ordinal()];
        MraidAdView mraidAdView = this.f3162i;
        if (i2 != 1) {
            float f = this.q;
            cf cfVar = this.z;
            if (i2 == 2) {
                if (mraidAdView.h()) {
                    setCloseClickListener(cfVar);
                    g(f, true);
                }
                mraidAdView.i(this.m);
                this.m = null;
            } else if (i2 == 3) {
                if (mraidAdView.j.get()) {
                    if (mraidAdView.h()) {
                        j(this, mraidAdView.t.j);
                    }
                } else if (mraidAdView.h()) {
                    setCloseClickListener(cfVar);
                    g(f, true);
                }
            }
        } else if (mraidAdView.h()) {
            j(this, mraidAdView.t.j);
        }
        if (mraidAdView.l.compareAndSet(false, true) && mraidAdView.j.get() && mraidAdView.k.compareAndSet(false, true)) {
            mraidAdView.t.g("mraid.fireReadyEvent();");
        }
        setLastInteractedActivity(activity);
        i(mraidAdView.getLastOrientationProperties());
    }

    public void setLastInteractedActivity(@Nullable Activity activity) {
        if (activity != null) {
            this.l = new WeakReference(activity);
            this.f3161h.setBaseContext(activity);
        }
    }

    public void setLoadingVisible(boolean z) {
        vq4 vq4Var = this.k;
        if (!z) {
            if (vq4Var != null) {
                vq4Var.g(8);
                return;
            }
            return;
        }
        if (vq4Var == null) {
            vq4 vq4Var2 = new vq4(3, null);
            this.k = vq4Var2;
            vq4Var2.b(getContext(), this, this.C);
        }
        this.k.g(0);
        View view = this.k.b;
        if (view != null) {
            view.bringToFront();
        }
    }
}
