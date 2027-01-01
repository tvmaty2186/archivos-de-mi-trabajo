package defpackage;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o16 implements n26 {
    public final /* synthetic */ int a;
    public final WeakReference b;

    public o16(LottieAnimationView lottieAnimationView, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new WeakReference(lottieAnimationView);
                break;
            default:
                this.b = new WeakReference(lottieAnimationView);
                break;
        }
    }

    @Override // defpackage.n26
    public final void onResult(Object obj) {
        int i2 = this.a;
        WeakReference weakReference = this.b;
        switch (i2) {
            case 0:
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView != null) {
                    int i3 = lottieAnimationView.d;
                    if (i3 != 0) {
                        lottieAnimationView.setImageResource(i3);
                    }
                    n26 n26Var = lottieAnimationView.c;
                    if (n26Var == null) {
                        n26Var = LottieAnimationView.n;
                    }
                    n26Var.onResult(th);
                    break;
                }
                break;
            default:
                v16 v16Var = (v16) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(v16Var);
                    break;
                }
                break;
        }
    }
}
