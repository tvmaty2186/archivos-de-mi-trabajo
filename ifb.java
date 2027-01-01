package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ifb extends hfb {
    @Override // defpackage.l55
    public final float J(View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.l55
    public final void V(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.hfb
    public final void b0(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // defpackage.hfb
    public final void c0(View view, int i2, int i3, int i4, int i5) {
        view.setLeftTopRightBottom(i2, i3, i4, i5);
    }

    @Override // defpackage.hfb
    public final void d0(View view, int i2) {
        view.setTransitionVisibility(i2);
    }

    @Override // defpackage.hfb
    public final void e0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.hfb
    public final void f0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
