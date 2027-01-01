package defpackage;

import android.animation.Animator;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x2b implements Animator.AnimatorListener {
    public final /* synthetic */ VictorRefreshLayoutV4 a;

    public x2b(VictorRefreshLayoutV4 victorRefreshLayoutV4) {
        this.a = victorRefreshLayoutV4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        LottieAnimationView lottieAnimationViewG;
        animator.getClass();
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = this.a;
        oq4 oq4Var = victorRefreshLayoutV4.b;
        if (oq4Var != null && (lottieAnimationViewG = oq4Var.g()) != null) {
            lottieAnimationViewG.e.b.removeListener(this);
        }
        victorRefreshLayoutV4.d();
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
