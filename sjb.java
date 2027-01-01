package defpackage;

import com.newleaf.app.android.victor.common.vote.VoteWinnerItemV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class sjb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rg5 b;
    public final /* synthetic */ VoteWinnerItemV2 c;

    public /* synthetic */ sjb(VoteWinnerItemV2 voteWinnerItemV2, rg5 rg5Var) {
        this.a = 2;
        this.c = voteWinnerItemV2;
        this.b = rg5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        rg5 rg5Var = this.b;
        VoteWinnerItemV2 voteWinnerItemV2 = this.c;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i2) {
            case 0:
                if (zBooleanValue) {
                    rg5Var.w.setAlpha(0.3f);
                    voteWinnerItemV2.getNext_season_book().setSet_remind(1);
                }
                break;
            case 1:
                if (zBooleanValue) {
                    rg5Var.w.setAlpha(0.3f);
                    voteWinnerItemV2.getNext_season_book().setSet_remind(1);
                }
                break;
            default:
                if (zBooleanValue) {
                    voteWinnerItemV2.getNext_season_book().setSet_remind(0);
                    rg5Var.w.setAlpha(1.0f);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sjb(rg5 rg5Var, VoteWinnerItemV2 voteWinnerItemV2, int i2) {
        this.a = i2;
        this.b = rg5Var;
        this.c = voteWinnerItemV2;
    }
}
