package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import com.facebook.react.views.virtual.viewexperimental.ReactVirtualViewExperimental;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dib {
    public final double a;
    public final double b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final Rect f;
    public final dm8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f2624h;

    public dib(FrameLayout frameLayout) {
        rj8 rj8Var = d12.c;
        this.a = rj8Var.virtualViewPrerenderRatio();
        this.b = rj8Var.virtualViewHysteresisRatio();
        this.c = new Rect();
        this.d = new Rect();
        this.e = new Rect();
        this.f = new Rect();
        dm8 dm8Var = rj8Var.enableVirtualViewWindowFocusDetection() ? new dm8(this, 1) : null;
        this.g = dm8Var;
        this.f2624h = frameLayout;
        if (dm8Var != null) {
            frameLayout.getViewTreeObserver().addOnWindowFocusChangeListener(dm8Var);
        }
    }

    public abstract Collection a();

    public void b(ReactVirtualViewExperimental reactVirtualViewExperimental) {
        a().add(reactVirtualViewExperimental);
        c(reactVirtualViewExperimental);
    }

    public abstract void c(ReactVirtualViewExperimental reactVirtualViewExperimental);
}
