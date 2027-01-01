package defpackage;

import android.widget.LinearLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l16 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LotteryWebDialog b;

    public /* synthetic */ l16(LotteryWebDialog lotteryWebDialog, int i2) {
        this.a = i2;
        this.b = lotteryWebDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        LotteryWebDialog lotteryWebDialog = this.b;
        switch (i2) {
            case 0:
                lotteryWebDialog.H();
                break;
            default:
                lotteryWebDialog.p.removeCallbacksAndMessages(null);
                FragmentContainerView fragmentContainerView = ((fj2) lotteryWebDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                LinearLayout linearLayout = ((fj2) lotteryWebDialog.o()).q;
                linearLayout.getClass();
                linearLayout.setVisibility(8);
                break;
        }
        return Unit.a;
    }
}
