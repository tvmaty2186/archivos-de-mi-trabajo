package defpackage;

import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d16 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LotteryFloatingView b;

    public /* synthetic */ d16(LotteryFloatingView lotteryFloatingView, int i2) {
        this.a = i2;
        this.b = lotteryFloatingView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        boolean z = true;
        LotteryFloatingView lotteryFloatingView = this.b;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                LotteryFloatingView lotteryFloatingView2 = (LotteryFloatingView) entry.getValue();
                if (lotteryFloatingView2 == lotteryFloatingView) {
                    z = false;
                } else {
                    lotteryFloatingView2.p();
                }
                return Boolean.valueOf(z);
            default:
                int i3 = LotteryFloatingView.T;
                lotteryFloatingView.n(true);
                return Unit.a;
        }
    }
}
