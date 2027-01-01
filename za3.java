package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class za3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EpisodeVoteFragmentV2 b;

    public /* synthetic */ za3(EpisodeVoteFragmentV2 episodeVoteFragmentV2, int i2) {
        this.a = i2;
        this.b = episodeVoteFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.b;
        switch (i2) {
            case 0:
                episodeVoteFragmentV2.v();
                return Unit.a;
            case 1:
                Fragment fragmentRequireParentFragment = episodeVoteFragmentV2.requireParentFragment().requireParentFragment().requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            default:
                Context context = episodeVoteFragmentV2.getContext();
                if (context != null) {
                    int i3 = EpisodeVoteActivity.E;
                    sa2.G(context, new bb3(episodeVoteFragmentV2, 1));
                }
                return Unit.a;
        }
    }
}
