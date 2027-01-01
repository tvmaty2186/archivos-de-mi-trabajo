package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wx6 extends r3 {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ xx6 f;

    public wx6(xx6 xx6Var, int i2, boolean z) {
        this.f = xx6Var;
        this.d = i2;
        this.e = z;
    }

    @Override // defpackage.r3
    public final void e(View view, l4 l4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, l4Var.a);
        fy6 fy6Var = this.f.l;
        int i2 = this.d;
        int i3 = i2;
        for (int i4 = 0; i4 < i2; i4++) {
            if (fy6Var.e.getItemViewType(i4) == 2 || fy6Var.e.getItemViewType(i4) == 3) {
                i3--;
            }
        }
        l4Var.t(k4.a(i3, 1, 1, 1, this.e, view.isSelected()));
    }
}
