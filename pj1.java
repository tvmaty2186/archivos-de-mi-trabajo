package defpackage;

import android.animation.Animator;
import com.newleaf.app.android.victor.player.view.CompletePlayRewardView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pj1 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ CompletePlayRewardView b;

    public /* synthetic */ pj1(CompletePlayRewardView completePlayRewardView, int i2) {
        this.a = i2;
        this.b = completePlayRewardView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        CompletePlayRewardView completePlayRewardView = this.b;
        switch (i2) {
            case 0:
                completePlayRewardView.setVisibility(8);
                Function0<Unit> onComplete = completePlayRewardView.getOnComplete();
                if (onComplete != null) {
                    onComplete.invoke();
                }
                break;
            default:
                animator.getClass();
                completePlayRewardView.postDelayed(new oj1(completePlayRewardView, 2), 4000L);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
