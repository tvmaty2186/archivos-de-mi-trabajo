package defpackage;

import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.common.vote.v2.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bb3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EpisodeVoteFragmentV2 b;

    public /* synthetic */ bb3(EpisodeVoteFragmentV2 episodeVoteFragmentV2, int i2) {
        this.a = i2;
        this.b = episodeVoteFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String voteId;
        int i2 = this.a;
        EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.b;
        switch (i2) {
            case 0:
                ActivityInfo activityInfo = (ActivityInfo) obj;
                activityInfo.getClass();
                episodeVoteFragmentV2.x(activityInfo);
                break;
            default:
                Arguments arguments = (Arguments) obj;
                arguments.getClass();
                Arguments arguments2 = ((d) episodeVoteFragmentV2.l()).f1944h;
                if (arguments2 == null || (voteId = arguments2.getVoteId()) == null) {
                    voteId = "";
                }
                arguments.setVoteId(voteId);
                Arguments arguments3 = ((d) episodeVoteFragmentV2.l()).f1944h;
                arguments.setFromPlayer(arguments3 != null ? arguments3.getIsFromPlayer() : false);
                arguments.setAppEntry("player");
                break;
        }
        return Unit.a;
    }
}
