package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.BookVoteBean;
import defpackage.e94;
import defpackage.hya;
import defpackage.ki1;
import defpackage.mr6;
import defpackage.p2b;
import kotlin.Lazy;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.newleaf.app.android.victor.base.mvvm.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Arguments f1944h;
    public int l;
    public volatile boolean m;
    public boolean n;
    public Boolean o;
    public Integer p;
    public ActivityInfo q;
    public long r;
    public long s;
    public long t;
    public boolean u;
    public long v;
    public int w;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f1945i = e94.d(0, 0, null, 7);
    public final ObservableArrayList j = new ObservableArrayList();
    public final ObservableArrayList k = new ObservableArrayList();

    public final void j(String str, String str2) {
        long j = this.t + 1;
        this.t = j;
        ki1.C(hya.L(this), null, null, new EpisodeVoteViewModelV2$fetchBookVoteData$1(str, str2, j, this, this.r, this.v, null), 3);
    }

    public final void k(String str, String str2, String str3, p2b p2bVar) {
        str3.getClass();
        if (this.m) {
            return;
        }
        this.m = true;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "/api/video/book/voteRecommend", new EpisodeVoteViewModelV2$reportLikeNum$1(this, null), new EpisodeVoteViewModelV2$reportLikeNum$2(str, str2, str3, this, p2bVar, null));
    }

    public final void l(String str, String str2, int i2, p2b p2bVar) {
        long j = this.s + 1;
        this.s = j;
        long j2 = this.r;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "/api/video/book/vote", new EpisodeVoteViewModelV2$reportVoteNum$1(j, this, j2, p2bVar, null), new EpisodeVoteViewModelV2$reportVoteNum$2(str, str2, i2, j, this, j2, p2bVar, null));
    }

    public final void m(BookVoteBean bookVoteBean, boolean z, boolean z2) {
        if (z2) {
            this.o = Boolean.valueOf(bookVoteBean.getExpired());
        }
        this.q = bookVoteBean.getWeb_vote_task_info();
        if (z) {
            this.r++;
            this.s++;
            this.u = false;
            this.p = Integer.valueOf(bookVoteBean.getDaily_left());
        }
    }
}
