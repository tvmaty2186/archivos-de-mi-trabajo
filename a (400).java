package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.bean.ActivityInfo;
import defpackage.ds5;
import defpackage.ejb;
import defpackage.ki1;
import defpackage.xw5;
import defpackage.yt9;
import defpackage.zjb;
import defpackage.zm2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ds5 ds5Var;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                EpisodeVoteChannelFragment episodeVoteChannelFragment = (EpisodeVoteChannelFragment) obj2;
                ActivityInfo activityInfo = ((zjb) obj).q;
                String activityUrl = activityInfo.getActivityUrl();
                if (activityUrl != null) {
                    if (StringsKt.V(activityUrl)) {
                        activityUrl = null;
                    }
                    if (activityUrl != null && (ds5Var = (ds5) episodeVoteChannelFragment.getViewLifecycleOwnerLiveData().getValue()) != null) {
                        yt9 yt9Var = episodeVoteChannelFragment.s;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        episodeVoteChannelFragment.s = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new EpisodeVoteChannelFragment$openVoteTaskPanel$1(activityInfo, activityUrl, ds5Var, null), 3);
                    }
                }
                break;
            default:
                ejb ejbVar = (ejb) obj2;
                zm2 zm2Var = (zm2) obj;
                String vote_id = ejbVar.f2686h.getVote_id();
                if (vote_id != null) {
                    ((xw5) ejbVar.j.getValue()).show();
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.c(null, "/api/video/book/voteWinsRemind", new VoteCloseDialog$onCreate$1$1$1$1$1(ejbVar, null), new VoteCloseDialog$onCreate$1$1$1$1$2(vote_id, ejbVar, zm2Var, null));
                }
                break;
        }
        return Unit.a;
    }
}
