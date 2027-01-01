package defpackage;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.VoteRetentionScene;
import com.newleaf.app.android.victor.common.vote.VoteRetentionType;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.common.vote.v2.d;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xa3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EpisodeVoteDialog b;

    public /* synthetic */ xa3(EpisodeVoteDialog episodeVoteDialog, int i2) {
        this.a = i2;
        this.b = episodeVoteDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        fkb fkbVar;
        int i2 = this.a;
        EpisodeVoteDialog episodeVoteDialog = this.b;
        switch (i2) {
            case 0:
                episodeVoteDialog.j = null;
                episodeVoteDialog.k = false;
                return Unit.a;
            case 1:
                episodeVoteDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 2:
                if (!(episodeVoteDialog.getActivity() instanceof EpisodePlayerActivity)) {
                    episodeVoteDialog.F(false);
                } else if (!episodeVoteDialog.k) {
                    FragmentActivity activity = episodeVoteDialog.getActivity();
                    EpisodePlayerActivity episodePlayerActivity = activity instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) activity : null;
                    if (episodePlayerActivity == null || !episodeVoteDialog.isAdded() || !episodeVoteDialog.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) || episodePlayerActivity.isFinishing() || episodePlayerActivity.isDestroyed() || episodeVoteDialog.getParentFragmentManager().N()) {
                        episodeVoteDialog.F(false);
                    } else {
                        EpisodeVoteFragmentV2 episodeVoteFragmentV2 = episodeVoteDialog.f1930h;
                        if (episodeVoteFragmentV2 != null) {
                            d dVar = (d) episodeVoteFragmentV2.l();
                            fkbVar = new fkb(VoteRetentionScene.PLAYER, dVar.o, dVar.p, Integer.valueOf(dVar.w), dVar.q);
                        } else {
                            fkbVar = null;
                        }
                        if (fkbVar == null) {
                            episodeVoteDialog.F(false);
                        } else {
                            gc1 gc1Var = episodeVoteDialog.f1931i;
                            dkb dkbVarA = ekb.a.a();
                            gc1Var.getClass();
                            yk7 yk7VarC = gc1.c(fkbVar, dkbVarA);
                            if (yk7VarC.equals(xjb.q)) {
                                episodeVoteDialog.F(false);
                            } else if (yk7VarC instanceof yjb) {
                                episodeVoteDialog.I(VoteRetentionType.REMAINING_VOTES, ((yjb) yk7VarC).q, new nt2(16));
                            } else {
                                if (!(yk7VarC instanceof zjb)) {
                                    l2c.g();
                                    return null;
                                }
                                zjb zjbVar = (zjb) yk7VarC;
                                episodeVoteDialog.I(VoteRetentionType.VOTE_TASKS, zjbVar.r, new gr1(23, episodeVoteDialog, zjbVar));
                            }
                        }
                    }
                }
                return Unit.a;
            default:
                episodeVoteDialog.F(false);
                return Unit.a;
        }
    }
}
