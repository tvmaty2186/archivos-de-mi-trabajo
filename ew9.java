package defpackage;

import android.animation.Animator;
import com.newleaf.app.android.victor.view.floatview.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ew9 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ ew9(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                cVar.k = true;
                if (cVar.j != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - cVar.j;
                    zy5.a.f("StatisticsTask", "doOnCancel(),offsetTime-->" + jCurrentTimeMillis);
                    cVar.b(jCurrentTimeMillis);
                    cVar.j = 0L;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.k = false;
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
}
