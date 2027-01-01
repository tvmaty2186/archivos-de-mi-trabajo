package defpackage;

import android.animation.Animator;
import android.widget.ImageView;
import com.newleaf.app.android.victor.player.view.CleanScreenButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l81 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ CleanScreenButton b;

    public /* synthetic */ l81(CleanScreenButton cleanScreenButton, int i2) {
        this.a = i2;
        this.b = cleanScreenButton;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        CleanScreenButton cleanScreenButton = this.b;
        switch (i2) {
            case 0:
                cleanScreenButton.f = false;
                break;
            case 1:
                ImageView imageView = cleanScreenButton.c;
                imageView.setScaleX(1.0f);
                imageView.setScaleY(1.0f);
                break;
            default:
                cleanScreenButton.f = false;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }
}
