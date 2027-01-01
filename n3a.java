package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n3a extends Animation {
    public final /* synthetic */ int a;
    public final /* synthetic */ SwipeRefreshLayout b;

    public /* synthetic */ n3a(SwipeRefreshLayout swipeRefreshLayout, int i2) {
        this.a = i2;
        this.b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i2 = this.a;
        SwipeRefreshLayout swipeRefreshLayout = this.b;
        switch (i2) {
            case 0:
                swipeRefreshLayout.setAnimationProgress(f);
                break;
            case 1:
                swipeRefreshLayout.setAnimationProgress(1.0f - f);
                break;
            case 2:
                boolean z = swipeRefreshLayout.G;
                int iAbs = swipeRefreshLayout.x;
                if (!z) {
                    iAbs -= Math.abs(swipeRefreshLayout.w);
                }
                int i3 = swipeRefreshLayout.v;
                swipeRefreshLayout.setTargetOffsetTopAndBottom((i3 + ((int) ((iAbs - i3) * f))) - swipeRefreshLayout.t.getTop());
                m71 m71Var = swipeRefreshLayout.z;
                float f2 = 1.0f - f;
                j71 j71Var = m71Var.a;
                if (f2 != j71Var.p) {
                    j71Var.p = f2;
                }
                m71Var.invalidateSelf();
                break;
            default:
                swipeRefreshLayout.k(f);
                break;
        }
    }
}
