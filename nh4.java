package defpackage;

import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.common.vote.Arguments;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class nh4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InterestDetail b;

    public /* synthetic */ nh4(InterestDetail interestDetail, int i2) {
        this.a = i2;
        this.b = interestDetail;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        InterestDetail interestDetail = this.b;
        Arguments arguments = (Arguments) obj;
        switch (i2) {
            case 0:
                arguments.getClass();
                String vote_id = interestDetail.getVote_id();
                arguments.setVoteId(vote_id != null ? vote_id : "");
                arguments.setAppEntry("my_vip");
                break;
            default:
                arguments.getClass();
                String vote_id2 = interestDetail.getVote_id();
                arguments.setVoteId(vote_id2 != null ? vote_id2 : "");
                arguments.setAppEntry("my_vip");
                break;
        }
        return Unit.a;
    }
}
