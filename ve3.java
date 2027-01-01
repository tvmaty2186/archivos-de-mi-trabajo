package defpackage;

import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ve3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExitRecommendDialog b;

    public /* synthetic */ ve3(ExitRecommendDialog exitRecommendDialog, int i2) {
        this.a = i2;
        this.b = exitRecommendDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ExitRecommendDialog exitRecommendDialog = this.b;
        switch (i2) {
            case 0:
                RecommendBook recommendBook = exitRecommendDialog.q;
                np0 np0Var = exitRecommendDialog.o;
                exitRecommendDialog.A("exit", recommendBook, np0Var != null ? np0Var.a(exitRecommendDialog.r) : 0);
                Function0 function0 = exitRecommendDialog.f811i;
                if (function0 != null) {
                    function0.invoke();
                } else {
                    exitRecommendDialog.dismissAllowingStateLoss();
                }
                break;
            case 1:
                exitRecommendDialog.z("play_click");
                break;
            case 2:
                exitRecommendDialog.z("complete_play");
                break;
            default:
                int i3 = TestDialogActivity.O;
                exitRecommendDialog.dismissAllowingStateLoss();
                break;
        }
        return Unit.a;
    }
}
