package defpackage;

import com.airbnb.lottie.LottieAnimationView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q16 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ LottieAnimationView b;

    public /* synthetic */ q16(LottieAnimationView lottieAnimationView, int i2) {
        this.a = i2;
        this.b = lottieAnimationView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        LottieAnimationView lottieAnimationView = this.b;
        switch (i2) {
            case 0:
                WeakHashMap weakHashMap = d7b.a;
                if (lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.d();
                    lottieAnimationView.setProgress(0.0f);
                }
                break;
            case 1:
                WeakHashMap weakHashMap2 = d7b.a;
                if (lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.k();
                }
                break;
            default:
                WeakHashMap weakHashMap3 = d7b.a;
                if (lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.h();
                }
                break;
        }
    }
}
