package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.c;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jjb implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ View c;

    public /* synthetic */ jjb(c cVar, View view, int i2) {
        this.a = i2;
        this.b = cVar;
        this.c = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        c cVar = this.b;
        View view = this.c;
        switch (i2) {
            case 0:
                if (!cVar.f1935i) {
                    Path path = new Path();
                    path.moveTo(1.04f, 1.04f);
                    path.lineTo(1.0f, 1.0f);
                    Unit unit = Unit.a;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", "scaleY", path);
                    objectAnimatorOfFloat.setDuration(67L);
                    gf8.e(objectAnimatorOfFloat, view, R.id.tag_view_vote_btn_animator);
                }
                break;
            case 1:
                if (!cVar.f1934h) {
                    cVar.d(view);
                }
                break;
            default:
                if (!cVar.g) {
                    view.setTranslationY(0.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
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
