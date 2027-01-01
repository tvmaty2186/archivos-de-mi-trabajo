package defpackage;

import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ot6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VoteNextSeasonBean b;

    public /* synthetic */ ot6(VoteNextSeasonBean voteNextSeasonBean, int i2) {
        this.a = i2;
        this.b = voteNextSeasonBean;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        VoteNextSeasonBean voteNextSeasonBean = this.b;
        Arguments arguments = (Arguments) obj;
        switch (i2) {
            case 0:
                arguments.getClass();
                arguments.setVoteId(voteNextSeasonBean.getVote_id());
                arguments.setAppEntry("library_main");
                break;
            case 1:
                arguments.getClass();
                arguments.setVoteId(voteNextSeasonBean.getVote_id());
                arguments.setAppEntry("library_main");
                break;
            default:
                arguments.getClass();
                arguments.setVoteId(voteNextSeasonBean.getVote_id());
                arguments.setAppEntry("story_season");
                break;
        }
        return Unit.a;
    }
}
