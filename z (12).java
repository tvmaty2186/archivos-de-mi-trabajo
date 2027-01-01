package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z {
    public int a;
    public int b;
    public int c;
    public int d;
    public Interpolator e;
    public boolean f;
    public int g;

    public final void a(RecyclerView recyclerView) {
        int i2 = this.d;
        if (i2 >= 0) {
            this.d = -1;
            recyclerView.jumpToPositionForSmoothScroller(i2);
            this.f = false;
            return;
        }
        if (!this.f) {
            this.g = 0;
            return;
        }
        Interpolator interpolator = this.e;
        if (interpolator != null && this.c < 1) {
            j2b.h("If you provide an interpolator, you must set a positive duration");
            return;
        }
        int i3 = this.c;
        if (i3 < 1) {
            j2b.h("Scroll duration must be a positive number");
            return;
        }
        recyclerView.mViewFlinger.d(this.a, this.b, interpolator, i3);
        int i4 = this.g + 1;
        this.g = i4;
        if (i4 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f = false;
    }

    public final void b(int i2, int i3, Interpolator interpolator, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.e = interpolator;
        this.f = true;
    }
}
