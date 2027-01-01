package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import io.bidmachine.media3.ui.PlayerControlView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class mx7 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerControlView b;
    public final /* synthetic */ nx7 c;

    public /* synthetic */ mx7(nx7 nx7Var, PlayerControlView playerControlView, int i2) {
        this.a = i2;
        this.c = nx7Var;
        this.b = playerControlView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        PlayerControlView playerControlView = this.b;
        nx7 nx7Var = this.c;
        switch (i2) {
            case 0:
                nx7Var.k(1);
                if (nx7Var.v) {
                    playerControlView.post((jx7) nx7Var.y);
                    nx7Var.v = false;
                }
                break;
            case 1:
                nx7Var.k(2);
                if (nx7Var.v) {
                    playerControlView.post((jx7) nx7Var.y);
                    nx7Var.v = false;
                }
                break;
            default:
                nx7Var.k(2);
                if (nx7Var.v) {
                    playerControlView.post((jx7) nx7Var.y);
                    nx7Var.v = false;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        nx7 nx7Var = this.c;
        switch (i2) {
            case 0:
                nx7Var.k(3);
                break;
            case 1:
                nx7Var.k(3);
                break;
            default:
                nx7Var.k(3);
                break;
        }
    }
}
