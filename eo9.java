package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class eo9 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ SmartRefreshLayout c;

    public /* synthetic */ eo9(SmartRefreshLayout smartRefreshLayout, boolean z, int i2) {
        this.a = i2;
        this.c = smartRefreshLayout;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        SmartRefreshLayout smartRefreshLayout = this.c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                if (animator == null || animator.getDuration() != 0) {
                    smartRefreshLayout.setStateDirectLoading(z);
                }
                break;
            default:
                if (animator == null || animator.getDuration() != 0) {
                    smartRefreshLayout.B0 = System.currentTimeMillis();
                    smartRefreshLayout.y(RefreshState.Refreshing);
                    ve7 ve7Var = smartRefreshLayout.W;
                    if (ve7Var != null) {
                        if (z) {
                            ve7Var.a(smartRefreshLayout);
                        }
                    } else if (smartRefreshLayout.b0 == null) {
                        smartRefreshLayout.t(3000, true, Boolean.FALSE);
                    }
                    yq8 yq8Var = smartRefreshLayout.t0;
                    if (yq8Var != null) {
                        int i3 = smartRefreshLayout.i0;
                        ((SimpleComponent) yq8Var).g(smartRefreshLayout, i3, (int) (smartRefreshLayout.o0 * i3));
                    }
                    v57 v57Var = smartRefreshLayout.b0;
                    if (v57Var != null && smartRefreshLayout.t0 != null) {
                        if (z) {
                            v57Var.getClass();
                        }
                        smartRefreshLayout.b0.getClass();
                        break;
                    }
                }
                break;
        }
    }
}
