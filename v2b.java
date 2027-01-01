package defpackage;

import android.animation.Animator;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v2b implements Animator.AnimatorListener {
    public final /* synthetic */ VictorRefreshLayoutV3 a;

    public v2b(VictorRefreshLayoutV3 victorRefreshLayoutV3) {
        this.a = victorRefreshLayoutV3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        LottieAnimationView lottieAnimationViewG;
        animator.getClass();
        VictorRefreshLayoutV3 victorRefreshLayoutV3 = this.a;
        nq4 nq4Var = victorRefreshLayoutV3.b;
        if (nq4Var != null && (lottieAnimationViewG = nq4Var.g()) != null) {
            lottieAnimationViewG.e.b.removeListener(this);
        }
        victorRefreshLayoutV3.c();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
