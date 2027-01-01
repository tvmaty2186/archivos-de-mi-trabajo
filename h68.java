package defpackage;

import android.animation.Animator;
import com.newleaf.app.android.victor.view.PriceAnimTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h68 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PriceAnimTextView b;

    public /* synthetic */ h68(PriceAnimTextView priceAnimTextView, int i2) {
        this.a = i2;
        this.b = priceAnimTextView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                PriceAnimTextView priceAnimTextView = this.b;
                priceAnimTextView.setText(priceAnimTextView.f2377h);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                PriceAnimTextView priceAnimTextView = this.b;
                priceAnimTextView.setText(priceAnimTextView.f2377h);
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
}
