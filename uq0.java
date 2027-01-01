package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class uq0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ BottomAppBar b;

    public /* synthetic */ uq0(BottomAppBar bottomAppBar, int i2) {
        this.a = i2;
        this.b = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        BottomAppBar bottomAppBar = this.b;
        switch (i2) {
            case 1:
                int i3 = BottomAppBar.u0;
                bottomAppBar.W = null;
                break;
            case 2:
                int i4 = BottomAppBar.u0;
                bottomAppBar.m0 = false;
                bottomAppBar.a0 = null;
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        BottomAppBar bottomAppBar = this.b;
        switch (i2) {
            case 0:
                if (!bottomAppBar.m0) {
                    bottomAppBar.G(bottomAppBar.b0, bottomAppBar.n0);
                }
                break;
            case 1:
                int i3 = BottomAppBar.u0;
                break;
            case 2:
                int i4 = BottomAppBar.u0;
                break;
            default:
                bottomAppBar.s0.onAnimationStart(animator);
                View viewC = bottomAppBar.C();
                FloatingActionButton floatingActionButton = viewC instanceof FloatingActionButton ? (FloatingActionButton) viewC : null;
                if (floatingActionButton != null) {
                    floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
                }
                break;
        }
    }
}
