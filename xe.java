package defpackage;

import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xe implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xw5 b;

    public /* synthetic */ xe(xw5 xw5Var, int i2) {
        this.a = i2;
        this.b = xw5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LottieAnimationView lottieAnimationView;
        FrameLayout frameLayout;
        int i2 = this.a;
        xw5 xw5Var = this.b;
        switch (i2) {
            case 0:
                if (xw5Var.isShowing()) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 1:
                return (oj2) z02.c(xw5Var.getLayoutInflater(), R.layout.dialog_common_view_loading, null, false);
            default:
                oj2 oj2VarP = xw5Var.p();
                if (oj2VarP != null && (frameLayout = oj2VarP.q) != null) {
                    frameLayout.setVisibility(0);
                }
                oj2 oj2VarP2 = xw5Var.p();
                if (oj2VarP2 != null && (lottieAnimationView = oj2VarP2.r) != null) {
                    lottieAnimationView.setVisibility(0);
                    lottieAnimationView.i();
                }
                return Unit.a;
        }
    }
}
