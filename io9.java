package defpackage;

import android.view.animation.AnimationUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class io9 implements Runnable {
    public final int b;
    public float e;
    public final /* synthetic */ SmartRefreshLayout f;
    public int a = 0;
    public float d = 0.0f;
    public long c = AnimationUtils.currentAnimationTimeMillis();

    public io9(SmartRefreshLayout smartRefreshLayout, float f, int i2) {
        this.f = smartRefreshLayout;
        this.e = f;
        this.b = i2;
        smartRefreshLayout.x0.postDelayed(this, 10L);
        si5 si5Var = smartRefreshLayout.y0;
        if (f > 0.0f) {
            si5Var.F(RefreshState.PullDownToRefresh);
        } else {
            si5Var.F(RefreshState.PullUpToLoad);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.f;
        si5 si5Var = smartRefreshLayout.y0;
        if (smartRefreshLayout.H0 != this || smartRefreshLayout.z0.isFinishing) {
            return;
        }
        int iAbs = Math.abs(smartRefreshLayout.b);
        int i2 = this.b;
        int iAbs2 = Math.abs(i2);
        float f = this.e;
        if (iAbs >= iAbs2) {
            int i3 = this.a;
            if (i2 != 0) {
                int i4 = i3 + 1;
                this.a = i4;
                this.e = (float) (Math.pow(0.44999998807907104d, i4 * 2) * ((double) f));
            } else {
                int i5 = i3 + 1;
                this.a = i5;
                this.e = (float) (Math.pow(0.8500000238418579d, i5 * 2) * ((double) f));
            }
        } else {
            int i6 = this.a + 1;
            this.a = i6;
            this.e = (float) (Math.pow(0.949999988079071d, i6 * 2) * ((double) f));
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f2 = this.e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
        if (Math.abs(f2) >= 1.0f) {
            this.c = jCurrentAnimationTimeMillis;
            float f3 = this.d + f2;
            this.d = f3;
            smartRefreshLayout.x(f3);
            smartRefreshLayout.x0.postDelayed(this, 10L);
            return;
        }
        RefreshState refreshState = smartRefreshLayout.A0;
        boolean z = refreshState.isDragging;
        if (z && refreshState.isHeader) {
            si5Var.F(RefreshState.PullDownCanceled);
        } else if (z && refreshState.isFooter) {
            si5Var.F(RefreshState.PullUpCanceled);
        }
        smartRefreshLayout.H0 = null;
        if (Math.abs(smartRefreshLayout.b) >= Math.abs(i2)) {
            smartRefreshLayout.m(i2, 0, smartRefreshLayout.z, Math.min(Math.max((int) (Math.abs(smartRefreshLayout.b - i2) / ko9.a), 30), 100) * 10);
        }
    }
}
