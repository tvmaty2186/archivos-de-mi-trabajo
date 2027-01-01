package defpackage;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s16 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ LottieAnimationView b;

    public s16(LottieAnimationView lottieAnimationView, boolean z) {
        this.a = z;
        this.b = lottieAnimationView;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view;
        boolean z = this.a;
        LottieAnimationView lottieAnimationView2 = this.b;
        if (z) {
            lottieAnimationView2.i();
        } else {
            lottieAnimationView2.k();
        }
        lottieAnimationView.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        ((LottieAnimationView) view).removeOnAttachStateChangeListener(this);
    }
}
