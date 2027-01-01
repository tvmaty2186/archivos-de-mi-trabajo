package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallRankChannelInfo;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTag;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.hb;
import defpackage.mr6;
import defpackage.o57;
import defpackage.ve1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.newleaf.app.android.victor.base.mvvm.a {
    public volatile boolean B;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HallSecondChannelDetail f2026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f2027i;
    public f j;
    public d k;
    public boolean l;
    public boolean m;
    public int v;
    public int g = -1;
    public final ObservableArrayList n = new ObservableArrayList();
    public final LinkedHashMap o = new LinkedHashMap();
    public int p = 1;
    public final mr6 q = new mr6();
    public final mr6 r = new mr6();
    public final mr6 s = new mr6();
    public final mr6 t = new mr6();
    public final int u = 24;
    public boolean w = true;
    public int x = -1;
    public String y = "-1";
    public final int z = 87;
    public String A = "";

    public static /* synthetic */ void m(d dVar, RefreshScene refreshScene, int i2) {
        if ((i2 & 1) != 0) {
            refreshScene = RefreshScene.OTHER;
        }
        dVar.l(refreshScene, true);
    }

    public static void n(d dVar, int i2) {
        boolean z = (i2 & 1) != 0;
        RefreshScene refreshScene = RefreshScene.OTHER;
        if (dVar.B) {
            return;
        }
        dVar.B = true;
        if (z) {
            dVar.q.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        dVar.h("api/ms/hall/getLeaderboardPageV4", new ve1(z, dVar, refreshScene, 3), new DiscoverFilterRankingViewModel$getNetData$2(z, dVar, refreshScene, null));
    }

    public final void j(ItemPageList itemPageList) {
        int iIsFinished = itemPageList.isFinished();
        mr6 mr6Var = this.s;
        if (iIsFinished != 1) {
            mr6Var.setValue(UIStatus.STATE_ENABLE_LOADMORE);
            return;
        }
        ObservableArrayList observableArrayList = this.n;
        if (!(CollectionsKt.V(observableArrayList) instanceof o57)) {
            observableArrayList.add(new o57(null, 3));
        }
        mr6Var.setValue(UIStatus.STATE_CLOSE_LOADMORE);
    }

    public final RankingPageResponse k(HallBookShelf hallBookShelf, String str) {
        List<RankingPageFilterTag> arrayList;
        ItemPageList itemPageList = new ItemPageList("", hallBookShelf.isFinished(), this.A, hallBookShelf.getBooks(), hallBookShelf.getActor_rank_list());
        HallRankChannelInfo rankInfo = hallBookShelf.getRankInfo();
        String backImg = rankInfo != null ? rankInfo.getBackImg() : null;
        HallRankChannelInfo rankInfo2 = hallBookShelf.getRankInfo();
        String title = rankInfo2 != null ? rankInfo2.getTitle() : null;
        HallRankChannelInfo rankInfo3 = hallBookShelf.getRankInfo();
        String copywriting = rankInfo3 != null ? rankInfo3.getCopywriting() : null;
        HallRankChannelInfo rankInfo4 = hallBookShelf.getRankInfo();
        if (rankInfo4 == null || (arrayList = rankInfo4.getTimeFilter()) == null) {
            arrayList = new ArrayList<>();
        }
        HallRankChannelInfo rankInfo5 = hallBookShelf.getRankInfo();
        return new RankingPageResponse(backImg, title, copywriting, arrayList, itemPageList, rankInfo5 != null ? rankInfo5.getCurrentPage() : 0, str);
    }

    public final void l(RefreshScene refreshScene, boolean z) {
        if (this.l) {
            return;
        }
        this.l = true;
        if (z) {
            p(UIStatus.STATE_SHOW_LOADING, refreshScene);
        }
        h("api/ms/hall/infoV4", new hb(24, this, refreshScene), new DiscoverFilterRankingViewModel$getFirstNetData$2(this, refreshScene, null));
    }

    public final String o() {
        HallSecondChannelTag tag;
        String tagId;
        HallSecondChannelTab tab;
        String strValueOf;
        HallSecondChannelDetail hallSecondChannelDetail = this.f2026h;
        if (hallSecondChannelDetail == null || hallSecondChannelDetail.getType() != 0) {
            HallSecondChannelDetail hallSecondChannelDetail2 = this.f2026h;
            return (hallSecondChannelDetail2 == null || (tag = hallSecondChannelDetail2.getTag()) == null || (tagId = tag.getTagId()) == null) ? "" : tagId;
        }
        HallSecondChannelDetail hallSecondChannelDetail3 = this.f2026h;
        return (hallSecondChannelDetail3 == null || (tab = hallSecondChannelDetail3.getTab()) == null || (strValueOf = String.valueOf(tab.getTabId())) == null) ? "" : strValueOf;
    }

    public final void p(UIStatus uIStatus, RefreshScene refreshScene) {
        if (refreshScene == RefreshScene.DROP_DOWN || refreshScene == RefreshScene.CLICK_TAB) {
            this.r.postValue(uIStatus);
        } else {
            this.q.postValue(uIStatus);
        }
    }
}
