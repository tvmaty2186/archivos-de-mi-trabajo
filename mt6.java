package defpackage;

import android.app.Activity;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mt6 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VoteNextSeasonBean b;

    public /* synthetic */ mt6(VoteNextSeasonBean voteNextSeasonBean, BaseVMFragment baseVMFragment, int i2) {
        this.a = i2;
        this.b = voteNextSeasonBean;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VoteNextSeasonBean voteNextSeasonBean = this.b;
        switch (i2) {
            case 0:
                c.w(lt8.a, "click", null, "library_main", ji1.D(voteNextSeasonBean), null, null, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, null, 524274);
                if (voteNextSeasonBean.getVote_id() != null) {
                    Activity activityD = os6.a.d();
                    int i3 = EpisodeVoteActivity.E;
                    activityD.getClass();
                    sa2.G(activityD, new ot6(voteNextSeasonBean, 0));
                } else {
                    zy5 zy5Var = zy5.a;
                    zy5.a.e("reelshort", "vote id is null");
                }
                break;
            default:
                c.w(lt8.a, "click", null, "library_main", ji1.D(voteNextSeasonBean), null, null, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, null, 524274);
                if (voteNextSeasonBean.getVote_id() != null) {
                    Activity activityD2 = os6.a.d();
                    int i4 = EpisodeVoteActivity.E;
                    activityD2.getClass();
                    sa2.G(activityD2, new ot6(voteNextSeasonBean, 1));
                } else {
                    zy5 zy5Var2 = zy5.a;
                    zy5.a.e("reelshort", "vote id is null");
                }
                break;
        }
        return Unit.a;
    }
}
