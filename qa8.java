package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.foryou.manage.b;
import com.newleaf.app.android.victor.hall.foryou.manage.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qa8 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qa8(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        int i3 = 0;
        switch (i2) {
            case 0:
                ((ObjectAnimator) obj2).addListener(new qf1((gdb) obj3, 5));
                break;
            case 1:
                c cVar = (c) obj2;
                if (abc.C(cVar.e)) {
                    AdvertPopBean advertPopBean = (AdvertPopBean) obj3;
                    Function1 function1 = (Function1) obj;
                    gdb gdbVar = cVar.b;
                    if (gdbVar != null) {
                        ObjectAnimator duration = ObjectAnimator.ofFloat(gdbVar.q, "alpha", 0.0f, 1.0f).setDuration(200L);
                        duration.getClass();
                        ObjectAnimator duration2 = ObjectAnimator.ofFloat(gdbVar.r, "alpha", 0.0f, 1.0f).setDuration(200L);
                        duration2.getClass();
                        duration.addListener(new qa8(duration2, i3, gdbVar, gdbVar));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playSequentially(duration, duration2);
                        animatorSet.addListener(new b(cVar, advertPopBean, function1));
                        gf8.f(animatorSet, null, 3);
                        break;
                    }
                }
                break;
            default:
                gdb gdbVar2 = (gdb) obj3;
                c cVar2 = (c) obj2;
                if (abc.C(cVar2.e)) {
                    MotionLayout motionLayout = gdbVar2.t;
                    ConstraintLayout constraintLayout = gdbVar2.s;
                    motionLayout.getClass();
                    motionLayout.setVisibility(8);
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(0);
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(constraintLayout, PropertyValuesHolder.ofFloat("scaleX", 0.8f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.8f, 1.0f), PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f));
                    objectAnimatorOfPropertyValuesHolder.setDuration(300L);
                    objectAnimatorOfPropertyValuesHolder.addListener(new ra8(0, (Function1) obj));
                    gf8.f(objectAnimatorOfPropertyValuesHolder, null, 3);
                    cVar2.g = objectAnimatorOfPropertyValuesHolder;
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
        switch (this.a) {
            case 0:
                ((gdb) this.d).q.setBackgroundResource(R.drawable.bg_4de52e2e_corner_4);
                break;
        }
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
}
