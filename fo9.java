package defpackage;

import android.animation.ValueAnimator;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fo9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SmartRefreshLayout b;

    public /* synthetic */ fo9(SmartRefreshLayout smartRefreshLayout, int i2) {
        this.a = i2;
        this.b = smartRefreshLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SmartRefreshLayout smartRefreshLayout = this.b;
        switch (i2) {
            case 0:
                ne7 ne7Var = smartRefreshLayout.a0;
                if (ne7Var != null) {
                    ne7Var.o(smartRefreshLayout);
                } else if (smartRefreshLayout.b0 == null) {
                    smartRefreshLayout.p(2000);
                }
                break;
            default:
                if (smartRefreshLayout.A0 == RefreshState.Refreshing) {
                    ValueAnimator valueAnimator = smartRefreshLayout.I0;
                    if (valueAnimator != null) {
                        valueAnimator.setDuration(0L);
                        smartRefreshLayout.I0.cancel();
                        smartRefreshLayout.I0 = null;
                    }
                    smartRefreshLayout.j = smartRefreshLayout.getMeasuredWidth() / 2.0f;
                    smartRefreshLayout.y0.F(RefreshState.PullDownToRefresh);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(smartRefreshLayout.b, (int) (smartRefreshLayout.i0 * 1.0f));
                    smartRefreshLayout.I0 = valueAnimatorOfInt;
                    valueAnimatorOfInt.setDuration(300L);
                    smartRefreshLayout.I0.setInterpolator(new ko9());
                    smartRefreshLayout.I0.addUpdateListener(new cr0(this, 6));
                    smartRefreshLayout.I0.addListener(new i5(this, 18));
                    smartRefreshLayout.I0.start();
                    break;
                }
                break;
        }
    }
}
