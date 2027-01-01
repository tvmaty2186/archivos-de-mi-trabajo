package defpackage;

import android.widget.FrameLayout;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class oy8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RewardGuideDialog b;

    public /* synthetic */ oy8(RewardGuideDialog rewardGuideDialog, int i2) {
        this.a = i2;
        this.b = rewardGuideDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        RewardGuideDialog rewardGuideDialog = this.b;
        switch (i2) {
            case 0:
                rewardGuideDialog.dismissAllowingStateLoss();
                rewardGuideDialog.J("click");
                break;
            case 1:
                FrameLayout frameLayout = ((im2) rewardGuideDialog.o()).r;
                frameLayout.getClass();
                if (frameLayout.getVisibility() == 0) {
                    rewardGuideDialog.dismissAllowingStateLoss();
                    Function0 function0 = rewardGuideDialog.q;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    rewardGuideDialog.J("click");
                }
                break;
            default:
                ((im2) rewardGuideDialog.o()).u.j();
                ((im2) rewardGuideDialog.o()).u.c(new ry8(rewardGuideDialog, 0));
                try {
                    RewardGuideDialog.H(rewardGuideDialog);
                } catch (Exception unused) {
                    Function0 function1 = rewardGuideDialog.p;
                    if (function1 != null) {
                        function1.invoke();
                    }
                    rewardGuideDialog.dismissAllowingStateLoss();
                }
                break;
        }
        return Unit.a;
    }
}
