package defpackage;

import io.bidmachine.iab.mraid.MraidView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ar4 {
    public final MraidView a;
    public final iy4 b;
    public boolean c = false;
    public float d = 0.0f;
    public long e = 0;
    public long f = 0;
    public final z6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c6 f288h;

    public ar4(MraidView mraidView, iy4 iy4Var) {
        z6 z6Var = new z6(this, 7);
        this.g = z6Var;
        this.f288h = new c6(this, 27);
        this.a = mraidView;
        this.b = iy4Var;
        mraidView.getViewTreeObserver().addOnGlobalLayoutListener(z6Var);
        a();
    }

    public final void a() {
        MraidView mraidView = this.a;
        boolean zIsShown = mraidView.isShown();
        if (this.c == zIsShown) {
            return;
        }
        this.c = zIsShown;
        c6 c6Var = this.f288h;
        if (!zIsShown) {
            mraidView.removeCallbacks(c6Var);
            return;
        }
        long j = this.e;
        if (j == 0 || this.f >= j || !mraidView.isShown() || this.e == 0) {
            return;
        }
        mraidView.postDelayed(c6Var, 16L);
    }
}
