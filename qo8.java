package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.common.vote.v2.VoteCurrentRankingFragment;
import com.newleaf.app.android.victor.common.vote.v2.VoteHistoryFragment;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.seeall.a;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.hall.serieslist.b;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qo8 extends rp8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qo8(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        View viewFindSnapView;
        LinearLayoutManager linearLayoutManager;
        switch (this.a) {
            case 0:
                RecommendView recommendView = (RecommendView) this.b;
                ArrayList arrayList = recommendView.c;
                if (i2 != 0 || (viewFindSnapView = recommendView.getPageHelper().findSnapView(recommendView.getLayoutManager())) == null) {
                    return;
                }
                recommendView.setCurPosition(recommendView.getLayoutManager().getPosition(viewFindSnapView));
                if (recommendView.getCurPosition() == 0) {
                    recommendView.getMBinding().q.setVisibility(8);
                } else {
                    recommendView.getMBinding().q.setVisibility(0);
                }
                if (recommendView.getCurPosition() == arrayList.size() - 1) {
                    recommendView.getMBinding().r.setVisibility(8);
                } else {
                    recommendView.getMBinding().r.setVisibility(0);
                }
                BaseEpisodeEntity curEpisodeEntity = recommendView.getCurEpisodeEntity();
                if (curEpisodeEntity != null) {
                    try {
                        RecommendBook recommendBook = (RecommendBook) CollectionsKt.R(recommendView.getCurPosition(), arrayList);
                        if (recommendBook == null) {
                            return;
                        }
                        c.X0(lt8.a, "book_switch", recommendBook.getBook_id(), curEpisodeEntity.getBook_id(), curEpisodeEntity.getChapter_id(), curEpisodeEntity.getSerial_number(), 2, recommendView.getCurPosition() + 1, recommendBook.getRecallLevel(), recommendBook.getRankLevel(), recommendBook.isManual(), recommendView.k, recommendBook.getReport(), null, 4096);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 1:
                SameTagDialog sameTagDialog = (SameTagDialog) this.b;
                int size = ((h) sameTagDialog.p()).f2058i.size();
                GridLayoutManager gridLayoutManager = sameTagDialog.k;
                if (gridLayoutManager == null) {
                    Intrinsics.h("layoutManager");
                    throw null;
                }
                if (size - gridLayoutManager.findLastVisibleItemPosition() >= ((h) sameTagDialog.p()).j / 2 || !sameTagDialog.l) {
                    return;
                }
                ((h) sameTagDialog.p()).j(false);
                return;
            case 2:
                SeeAllActivity seeAllActivity = (SeeAllActivity) this.b;
                int i3 = SeeAllActivity.M;
                int size2 = ((a) seeAllActivity.D()).f2065i.size();
                GridLayoutManager gridLayoutManager2 = seeAllActivity.K;
                if (gridLayoutManager2 == null) {
                    Intrinsics.h("layoutManager");
                    throw null;
                }
                if (size2 - gridLayoutManager2.findLastVisibleItemPosition() >= ((a) seeAllActivity.D()).j / 2 || !seeAllActivity.L) {
                    return;
                }
                ((a) seeAllActivity.D()).j(false);
                return;
            case 3:
                SeriesBookFragment seriesBookFragment = (SeriesBookFragment) this.b;
                int size3 = ((com.newleaf.app.android.victor.hall.series.c) seriesBookFragment.l()).j.size();
                LinearLayoutManager linearLayoutManager2 = seriesBookFragment.g;
                if (linearLayoutManager2 == null) {
                    Intrinsics.h("layoutManager");
                    throw null;
                }
                if (size3 - linearLayoutManager2.findLastVisibleItemPosition() >= ((com.newleaf.app.android.victor.hall.series.c) seriesBookFragment.l()).r / 2 || !seriesBookFragment.f2068h) {
                    return;
                }
                ((com.newleaf.app.android.victor.hall.series.c) seriesBookFragment.l()).k(false);
                return;
            case 4:
                if (i2 == 0) {
                    ((td9) this.b).f(recyclerView);
                    return;
                }
                return;
            case 5:
                SeriesSecondActivity seriesSecondActivity = (SeriesSecondActivity) this.b;
                LinearLayoutManager linearLayoutManager3 = seriesSecondActivity.E;
                if (linearLayoutManager3 == null) {
                    return;
                }
                com.newleaf.app.android.victor.hall.series.second.c cVar = (com.newleaf.app.android.victor.hall.series.second.c) seriesSecondActivity.D();
                int iFindLastVisibleItemPosition = linearLayoutManager3.findLastVisibleItemPosition();
                if (iFindLastVisibleItemPosition < 0 || cVar.v || !cVar.o || (cVar.g.size() - iFindLastVisibleItemPosition) - 1 >= 12 || cVar.v) {
                    return;
                }
                if (cVar.o) {
                    com.newleaf.app.android.victor.hall.series.second.c.k(cVar, 2);
                    return;
                } else {
                    cVar.f2073i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    return;
                }
            case 6:
                v layoutManager = recyclerView.getLayoutManager();
                linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager == null) {
                    return;
                }
                b bVar = (b) ((SeriesSecondaryListFragment) this.b).l();
                int iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                if (iFindLastVisibleItemPosition2 < 0 || bVar.p || !bVar.j || (bVar.g.size() - iFindLastVisibleItemPosition2) - 1 >= 12 || bVar.p) {
                    return;
                }
                if (bVar.j) {
                    bVar.j(false);
                    return;
                } else {
                    bVar.f2076i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    return;
                }
            case 7:
                if (i2 == 1) {
                    UgcPlaylistEditFragment ugcPlaylistEditFragment = (UgcPlaylistEditFragment) this.b;
                    if (ugcPlaylistEditFragment.l) {
                        ugcPlaylistEditFragment.y();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                if (i2 == 0) {
                    VipListViewV2 vipListViewV2 = (VipListViewV2) this.b;
                    if (vipListViewV2.n) {
                        VipListViewV2.e(vipListViewV2);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                if (i2 == 0) {
                    VipListViewV3 vipListViewV3 = (VipListViewV3) this.b;
                    if (vipListViewV3.o) {
                        VipListViewV3.g(vipListViewV3);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                if (i2 == 0) {
                    VipListViewV4 vipListViewV4 = (VipListViewV4) this.b;
                    if (vipListViewV4.l) {
                        VipListViewV4.g(vipListViewV4);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                if (i2 == 0) {
                    v layoutManager2 = ((p24) ((VoteCurrentRankingFragment) this.b).k()).r.getLayoutManager();
                    linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                    if (linearLayoutManager != null) {
                        VoteCurrentRankingFragment voteCurrentRankingFragment = (VoteCurrentRankingFragment) this.b;
                        int iFindLastVisibleItemPosition3 = linearLayoutManager.findLastVisibleItemPosition();
                        ImageView imageView = ((p24) voteCurrentRankingFragment.k()).q;
                        imageView.getClass();
                        imageView.setVisibility(iFindLastVisibleItemPosition3 >= 15 ? 0 : 8);
                        ImageView imageView2 = ((p24) voteCurrentRankingFragment.k()).q;
                        imageView2.getClass();
                        if (imageView2.getVisibility() == 0) {
                            p57.p("return_top_show", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i2 == 0) {
                    v layoutManager3 = ((q24) ((VoteHistoryFragment) this.b).k()).r.getLayoutManager();
                    linearLayoutManager = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                    if (linearLayoutManager != null) {
                        VoteHistoryFragment voteHistoryFragment = (VoteHistoryFragment) this.b;
                        int iFindLastVisibleItemPosition4 = linearLayoutManager.findLastVisibleItemPosition();
                        ImageView imageView3 = ((q24) voteHistoryFragment.k()).q;
                        imageView3.getClass();
                        imageView3.setVisibility(iFindLastVisibleItemPosition4 >= 15 ? 0 : 8);
                        ImageView imageView4 = ((q24) voteHistoryFragment.k()).q;
                        imageView4.getClass();
                        if (imageView4.getVisibility() == 0) {
                            p57.p("return_top_show", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.rp8
    public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        int i4 = this.a;
    }

    private final void a(RecyclerView recyclerView, int i2, int i3) {
    }

    private final void b(RecyclerView recyclerView, int i2, int i3) {
    }

    private final void c(RecyclerView recyclerView, int i2, int i3) {
    }

    private final void d(RecyclerView recyclerView, int i2, int i3) {
    }
}
