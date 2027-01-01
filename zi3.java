package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.search.g;
import com.newleaf.app.android.victor.hall.foryou.view.PreferenceSavedTipView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zi3 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public zi3(ik3 ik3Var) {
        this.a = 1;
        this.c = ik3Var;
        this.b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.b = true;
                break;
            case 2:
                animator.getClass();
                this.b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 0:
                if (!this.b) {
                    ((View) obj).setVisibility(4);
                }
                break;
            case 1:
                ik3 ik3Var = (ik3) obj;
                if (this.b) {
                    this.b = false;
                } else if (((Float) ik3Var.z.getAnimatedValue()).floatValue() != 0.0f) {
                    ik3Var.A = 2;
                    ik3Var.s.invalidate();
                } else {
                    ik3Var.A = 0;
                    ik3Var.i(0);
                }
                break;
            case 2:
                animator.getClass();
                PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) obj;
                preferenceSavedTipView.animate().setListener(null);
                if (!this.b && preferenceSavedTipView.z) {
                    preferenceSavedTipView.s();
                    break;
                }
                break;
            default:
                g gVar = (g) obj;
                g.a(gVar, this.b ? 1.0f : 0.0f);
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = gVar.c;
                clippableRoundedCornerLayout.a = null;
                clippableRoundedCornerLayout.b = 0.0f;
                clippableRoundedCornerLayout.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 0:
                if (this.b) {
                    ((View) obj).setVisibility(0);
                }
                break;
            case 3:
                g.a((g) obj, this.b ? 0.0f : 1.0f);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public zi3(PreferenceSavedTipView preferenceSavedTipView) {
        this.a = 2;
        this.c = preferenceSavedTipView;
    }

    public zi3(g gVar, boolean z) {
        this.a = 3;
        this.c = gVar;
        this.b = z;
    }

    public zi3(View view, boolean z) {
        this.a = 0;
        this.b = z;
        this.c = view;
    }
}
