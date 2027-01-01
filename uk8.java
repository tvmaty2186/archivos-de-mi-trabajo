package defpackage;

import android.animation.Animator;
import android.widget.FrameLayout;
import com.facebook.react.views.scroll.ScrollEventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class uk8 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ uk8(FrameLayout frameLayout, int i2) {
        this.a = i2;
        this.b = frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        FrameLayout frameLayout = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                vk8.c(frameLayout, ScrollEventType.MOMENTUM_END, 0.0f, 0.0f);
                animator.removeListener(this);
                break;
            default:
                ((pk8) frameLayout).getReactScrollViewScrollState().d = true;
                vk8.i(frameLayout);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        FrameLayout frameLayout = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                vk8.c(frameLayout, ScrollEventType.MOMENTUM_END, 0.0f, 0.0f);
                animator.removeListener(this);
                break;
            default:
                ((pk8) frameLayout).getReactScrollViewScrollState().e = true;
                vk8.i(frameLayout);
                vk8.p(frameLayout);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        animator.getClass();
        switch (i2) {
            case 0:
                break;
            default:
                tk8 reactScrollViewScrollState = ((pk8) this.b).getReactScrollViewScrollState();
                reactScrollViewScrollState.d = false;
                reactScrollViewScrollState.e = false;
                break;
        }
    }
}
