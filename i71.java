package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.newleaf.app.android.victor.dialog.RewardGuideView;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import com.newleaf.app.android.victor.view.floatview.c;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i71 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i71(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            default:
                animator.getClass();
                Function0 function0 = (Function0) this.c;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
            case 1:
                break;
            case 2:
                if (((RewardGuideView) obj2).g != null) {
                    ((oy8) obj).invoke();
                }
                break;
            case 3:
                c cVar = (c) obj2;
                if (!cVar.k) {
                    zy5.a.f("StatisticsTask", "ValueAnimator doOnEnd");
                    if (!cVar.e()) {
                        Object animatedValue = ((ValueAnimator) obj).getAnimatedValue();
                        animatedValue.getClass();
                        if (((Float) animatedValue).floatValue() == 100.0f) {
                            Lazy lazy = q.a;
                            if (q.e() != null && !cVar.l) {
                                Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = cVar.m;
                                if (test3WatchTaskFloatChildView != null) {
                                    test3WatchTaskFloatChildView.i();
                                }
                                if (q.h()) {
                                    cVar.l = true;
                                }
                            }
                        }
                    }
                    cVar.c();
                    break;
                }
                break;
            case 4:
                Test3WatchTaskFloatChildView test3WatchTaskFloatChildView2 = (Test3WatchTaskFloatChildView) obj2;
                ObjectAnimator objectAnimator = test3WatchTaskFloatChildView2.f;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((View) obj, "translationY", 1.0f);
                objectAnimatorOfFloat.setDuration(165L);
                objectAnimatorOfFloat.start();
                test3WatchTaskFloatChildView2.f = objectAnimatorOfFloat;
                break;
            default:
                animator.getClass();
                Function0 function0 = (Function0) obj2;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                m71 m71Var = (m71) obj2;
                j71 j71Var = (j71) obj;
                m71Var.a(1.0f, j71Var, true);
                j71Var.k = j71Var.e;
                j71Var.l = j71Var.f;
                j71Var.m = j71Var.g;
                j71Var.a((j71Var.j + 1) % j71Var.f3377i.length);
                if (!m71Var.f) {
                    m71Var.e += 1.0f;
                } else {
                    m71Var.f = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    if (j71Var.n) {
                        j71Var.n = false;
                    }
                }
                break;
            case 1:
                l71 l71Var = (l71) obj2;
                k71 k71Var = (k71) obj;
                l71.a(l71Var, 1.0f, k71Var, true);
                k71Var.j = k71Var.d;
                k71Var.k = k71Var.e;
                k71Var.l = k71Var.f;
                int i3 = k71Var.f3463i + 1;
                int[] iArr = k71Var.f3462h;
                int length = i3 % iArr.length;
                k71Var.f3463i = length;
                k71Var.o = iArr[length];
                if (!l71Var.e) {
                    l71Var.d += 1.0f;
                } else {
                    l71Var.e = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                }
                break;
            case 2:
            case 3:
            case 4:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ((m71) obj).e = 0.0f;
                break;
            case 1:
                ((l71) obj).d = 0.0f;
                break;
            case 2:
            case 3:
            case 4:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    public /* synthetic */ i71(Drawable drawable, Object obj, int i2) {
        this.a = i2;
        this.c = drawable;
        this.b = obj;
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

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }
}
