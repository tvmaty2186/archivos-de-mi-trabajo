package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o3a extends Animation {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ SwipeRefreshLayout c;

    public o3a(SwipeRefreshLayout swipeRefreshLayout, int i2, int i3) {
        this.c = swipeRefreshLayout;
        this.a = i2;
        this.b = i3;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        m71 m71Var = this.c.z;
        int i2 = this.a;
        m71Var.setAlpha((int) (((this.b - i2) * f) + i2));
    }
}
