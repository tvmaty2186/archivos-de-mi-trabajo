package defpackage;

import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s94 implements n26 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;

    public /* synthetic */ s94(LottieAnimationView lottieAnimationView) {
        this.b = lottieAnimationView;
    }

    @Override // defpackage.n26
    public final void onResult(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                v16 v16Var = (v16) obj;
                try {
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) ((WeakReference) obj2).get();
                    if (lottieAnimationView != null) {
                        if (!lottieAnimationView.isAttachedToWindow()) {
                            lottieAnimationView.d();
                            lottieAnimationView.j();
                        } else if (lottieAnimationView.getVisibility() == 0) {
                            lottieAnimationView.setComposition(v16Var);
                            lottieAnimationView.i();
                        } else {
                            lottieAnimationView.setComposition(v16Var);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                LottieAnimationViewManager.createViewInstance$lambda$0((LottieAnimationView) obj2, (Throwable) obj);
                break;
        }
    }
}
