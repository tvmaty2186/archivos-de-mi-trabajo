package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f16 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ LotteryFloatingView b;

    public /* synthetic */ f16(LotteryFloatingView lotteryFloatingView, int i2) {
        this.a = i2;
        this.b = lotteryFloatingView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i2 = this.a;
        LotteryFloatingView lotteryFloatingView = this.b;
        switch (i2) {
            case 0:
                if (!lotteryFloatingView.M) {
                    lotteryFloatingView.m();
                }
                break;
            case 1:
                lotteryFloatingView.O = false;
                if (!lotteryFloatingView.M) {
                    lotteryFloatingView.m();
                }
                break;
            case 2:
                int i3 = LotteryFloatingView.T;
                ViewParent parent = lotteryFloatingView.getParent();
                viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(lotteryFloatingView);
                }
                break;
            case 3:
                if (!lotteryFloatingView.M) {
                    rv.C("LotteryFloating", "stage=render_timeout");
                    lotteryFloatingView.n(false);
                }
                break;
            default:
                int i4 = LotteryFloatingView.T;
                ViewParent parent2 = lotteryFloatingView.getParent();
                viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup != null) {
                    int width = (viewGroup.getWidth() - lotteryFloatingView.getWidth()) - lotteryFloatingView.e(2.0f);
                    lotteryFloatingView.setX(width >= 0 ? width : 0);
                    lotteryFloatingView.setY(viewGroup.getHeight() * 0.6f);
                    lotteryFloatingView.m();
                    break;
                }
                break;
        }
    }
}
