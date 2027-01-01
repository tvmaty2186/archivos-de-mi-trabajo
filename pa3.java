package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.PreviousWinsTopBean;
import com.newleaf.app.android.victor.common.vote.VoteRuleDialog;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.common.vote.v2.c;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pa3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EpisodeVoteChannelFragment b;

    public /* synthetic */ pa3(EpisodeVoteChannelFragment episodeVoteChannelFragment, int i2) {
        this.a = i2;
        this.b = episodeVoteChannelFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StartPlay start_play;
        StartPlay start_play2;
        String chapter_id;
        StartPlay start_play3;
        String book_id;
        String book_id2;
        String voteId;
        int needVotePage;
        String bookId;
        FragmentActivity activity;
        String voteId2;
        String bookId2;
        FragmentActivity activity2;
        FragmentActivity activity3;
        int i2 = this.a;
        String str = "";
        EpisodeVoteChannelFragment episodeVoteChannelFragment = this.b;
        switch (i2) {
            case 0:
                Context contextRequireContext = episodeVoteChannelFragment.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
            case 1:
                PreviousWinsTopBean previousWinsTopBean = (PreviousWinsTopBean) ((c) episodeVoteChannelFragment.l()).p.getValue();
                int chapter_index = -1;
                if (previousWinsTopBean != null && (book_id2 = previousWinsTopBean.getBook_id()) != null) {
                    String str2 = !StringsKt.V(book_id2) ? book_id2 : null;
                    if (str2 != null) {
                        Context context = ((oz3) episodeVoteChannelFragment.k()).d.getContext();
                        context.getClass();
                        a.f(context, str2, previousWinsTopBean.getBook_type(), null, null, lt8.a.a, false, 95208, ji1.j(-1, 95208, -1), previousWinsTopBean.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                    }
                }
                PreviousWinsTopBean previousWinsTopBean2 = (PreviousWinsTopBean) ((c) episodeVoteChannelFragment.l()).p.getValue();
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String str3 = Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene";
                String str4 = cVar.a;
                String str5 = (previousWinsTopBean2 == null || (start_play3 = previousWinsTopBean2.getStart_play()) == null || (book_id = start_play3.getBook_id()) == null) ? "" : book_id;
                String str6 = (previousWinsTopBean2 == null || (start_play2 = previousWinsTopBean2.getStart_play()) == null || (chapter_id = start_play2.getChapter_id()) == null) ? "" : chapter_id;
                if (previousWinsTopBean2 != null && (start_play = previousWinsTopBean2.getStart_play()) != null) {
                    chapter_index = start_play.getChapter_index();
                }
                p57.p("watch_this_season_click", str3, str4, str5, str6, chapter_index, 0, 0, 0, 0, 0, null, null, null, 0, 32704);
                return Unit.a;
            case 2:
                episodeVoteChannelFragment.q = null;
                episodeVoteChannelFragment.r = false;
                return Unit.a;
            case 3:
                Arguments arguments = ((c) episodeVoteChannelFragment.l()).f1943i;
                if (arguments == null || !arguments.getIsHall()) {
                    c cVar2 = (c) episodeVoteChannelFragment.l();
                    Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    if (arguments2 == null || (voteId = arguments2.getVoteId()) == null) {
                        voteId = "";
                    }
                    Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    if (arguments3 != null && (bookId = arguments3.getBookId()) != null) {
                        str = bookId;
                    }
                    Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    needVotePage = arguments4 != null ? arguments4.getNeedVotePage() : 0;
                    Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    cVar2.m(needVotePage, arguments5 != null ? arguments5.getPageType() : 1, voteId, str);
                } else {
                    ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                }
                return Unit.a;
            case 4:
                if (!episodeVoteChannelFragment.L() && (activity = episodeVoteChannelFragment.getActivity()) != null) {
                    activity.finish();
                }
                return Unit.a;
            case 5:
                String str7 = ((c) episodeVoteChannelFragment.l()).j;
                if (str7 != null && str7.length() != 0) {
                    w childFragmentManager = episodeVoteChannelFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    VoteRuleDialog voteRuleDialog = new VoteRuleDialog();
                    Bundle bundle = new Bundle();
                    bundle.putString("content", str7);
                    voteRuleDialog.setArguments(bundle);
                    voteRuleDialog.D(childFragmentManager);
                }
                p57.p("rule_click", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                return Unit.a;
            case 6:
                Arguments arguments6 = ((c) episodeVoteChannelFragment.l()).f1943i;
                if (arguments6 == null || !arguments6.getIsHall()) {
                    c cVar3 = (c) episodeVoteChannelFragment.l();
                    Arguments arguments7 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    if (arguments7 == null || (voteId2 = arguments7.getVoteId()) == null) {
                        voteId2 = "";
                    }
                    Arguments arguments8 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    if (arguments8 != null && (bookId2 = arguments8.getBookId()) != null) {
                        str = bookId2;
                    }
                    Arguments arguments9 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    needVotePage = arguments9 != null ? arguments9.getNeedVotePage() : 0;
                    Arguments arguments10 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    cVar3.m(needVotePage, arguments10 != null ? arguments10.getPageType() : 1, voteId2, str);
                } else {
                    ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                }
                return Unit.a;
            case 7:
                if (!(episodeVoteChannelFragment.getActivity() instanceof MainActivity) && (activity2 = episodeVoteChannelFragment.getActivity()) != null) {
                    activity2.finish();
                }
                return Unit.a;
            default:
                if (!(episodeVoteChannelFragment.getActivity() instanceof MainActivity) && (activity3 = episodeVoteChannelFragment.getActivity()) != null) {
                    activity3.finish();
                }
                return Unit.a;
        }
    }
}
