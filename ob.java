package defpackage;

import android.graphics.Color;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.ComicLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.comic.view.ComicRecyclerView;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailFragment;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.crazymaple.reelshort.novel.widget.recyclerview.NovelRecyclerView;
import com.github.rubensousa.gravitysnaphelper.OrientationAwareRecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.ranking.b;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.view.PagerLayoutManager;
import com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.view.AutoPollRecyclerViewV2;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import com.newleaf.app.android.victor.view.HallBannerIndicatorView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.SmartRefreshLayoutV2;
import com.newleaf.app.android.victor.view.TryCrashStaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ob extends rp8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ob(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.rp8
    public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        Integer numH;
        View childAt;
        BookChapterEntity bookChapterEntity;
        int i3;
        sh7 sh7Var;
        Integer numH2;
        Integer numH3;
        ForYouChannelInfo forYouChannelInfo;
        ForYouChannelInfo forYouChannelInfo2;
        ee6 ee6Var;
        df7 df7Var;
        View viewFindSnapView;
        int i4 = this.a;
        int iIntValue = 0;
        Object obj = this.b;
        switch (i4) {
            case 0:
                pb pbVar = (pb) obj;
                recyclerView.removeCallbacks(pbVar.f3870i);
                if (i2 == 0) {
                    pbVar.c();
                    return;
                }
                return;
            case 1:
                if (i2 == 0) {
                    AutoPollRecyclerViewV2 autoPollRecyclerViewV2 = (AutoPollRecyclerViewV2) obj;
                    if (autoPollRecyclerViewV2.f2336h) {
                        autoPollRecyclerViewV2.f2336h = false;
                        if (autoPollRecyclerViewV2.c) {
                            autoPollRecyclerViewV2.c = false;
                            autoPollRecyclerViewV2.removeCallbacks(autoPollRecyclerViewV2.a);
                            autoPollRecyclerViewV2.stopScroll();
                        }
                        autoPollRecyclerViewV2.d = true;
                        autoPollRecyclerViewV2.c = true;
                        autoPollRecyclerViewV2.postDelayed(autoPollRecyclerViewV2.a, autoPollRecyclerViewV2.resumeInterval);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                BannerRecyclerView bannerRecyclerView = (BannerRecyclerView) obj;
                LinearLayoutManager linearLayoutManager = bannerRecyclerView.f2340h;
                Iterator it = bannerRecyclerView.f2341i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return;
                    }
                    nq2 nq2Var = (nq2) it.next();
                    if (i2 == 0) {
                        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                        if (iFindFirstCompletelyVisibleItemPosition == -1) {
                            return;
                        }
                        nq2Var.a(iFindFirstCompletelyVisibleItemPosition % bannerRecyclerView.getRealCount(), linearLayoutManager.findViewByPosition(iFindFirstCompletelyVisibleItemPosition));
                        if (bannerRecyclerView.getAutoSwitchEnable()) {
                            bannerRecyclerView.e(iFindFirstCompletelyVisibleItemPosition);
                        }
                    } else if (i2 == 1) {
                        bannerRecyclerView.f();
                    }
                    nq2Var.getClass();
                }
                break;
            case 3:
                CategoryFilterFragment categoryFilterFragment = (CategoryFilterFragment) obj;
                mr6 mr6Var = categoryFilterFragment.v().f1999h;
                if (mr6Var.getValue() == null || mr6Var.getValue() == UIStatus.STATE_ENABLE_LOADMORE) {
                    yt9 yt9Var = categoryFilterFragment.v().t;
                    if (yt9Var == null || !yt9Var.isActive()) {
                        v vVar = categoryFilterFragment.f1996i;
                        if (vVar instanceof GridLayoutManager) {
                            iIntValue = ((GridLayoutManager) vVar).findLastVisibleItemPosition();
                        } else if ((vVar instanceof StaggeredGridLayoutManager) && (numH = oz.H(((StaggeredGridLayoutManager) vVar).t())) != null) {
                            iIntValue = numH.intValue();
                        }
                        if (categoryFilterFragment.v().q.size() - iIntValue < categoryFilterFragment.v().p / 2) {
                            categoryFilterFragment.v().m();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
            case 5:
            case 12:
            case 17:
            case 20:
            case 21:
            case 26:
            case 27:
            default:
                return;
            case 6:
                ComicReadFragment comicReadFragment = (ComicReadFragment) obj;
                comicReadFragment.z().W.setValue(Boolean.FALSE);
                Object value = comicReadFragment.z().o().getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.b(value, bool)) {
                    comicReadFragment.z().o().setValue(bool);
                }
                if (i2 == 0) {
                    comicReadFragment.w();
                    ComicLayoutManager comicLayoutManagerX = comicReadFragment.x();
                    comicLayoutManagerX.getClass();
                    ArrayList arrayList = new ArrayList();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= comicLayoutManagerX.getChildCount()) {
                            int size = arrayList.size();
                            childAt = null;
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj2 = arrayList.get(i6);
                                i6++;
                                View view = (View) obj2;
                                if (childAt == null || Math.abs(childAt.getTop()) > Math.abs(view.getTop())) {
                                    childAt = view;
                                }
                            }
                            break;
                        }
                        childAt = comicLayoutManagerX.getChildAt(i5);
                        if (childAt != null && (sh7Var = comicLayoutManagerX.c) != null && sh7Var.e(childAt) < comicLayoutManagerX.c.g() && comicLayoutManagerX.c.b(childAt) > comicLayoutManagerX.c.k()) {
                            if (comicLayoutManagerX.c.e(childAt) >= comicLayoutManagerX.c.k() && comicLayoutManagerX.c.b(childAt) <= comicLayoutManagerX.c.g()) {
                                break;
                            } else {
                                arrayList.add(childAt);
                            }
                        }
                        i5++;
                    }
                    int position = childAt == null ? -1 : comicReadFragment.x().getPosition(childAt);
                    if (position == -1 || comicReadFragment.z().Q().size() <= position) {
                        return;
                    }
                    ed0 ed0Var = (ed0) comicReadFragment.z().Q().get(position);
                    if (ed0Var instanceof ag1) {
                        ag1 ag1Var = (ag1) ed0Var;
                        bookChapterEntity = ag1Var.f;
                        i3 = ag1Var.g;
                    } else {
                        bookChapterEntity = ed0Var instanceof wg1 ? ((wg1) ed0Var).f : null;
                        i3 = 0;
                    }
                    if (bookChapterEntity != null) {
                        comicReadFragment.z().Y.setValue(new Pair(Boolean.FALSE, Integer.valueOf(i3)));
                        comicReadFragment.z().a0.setValue(new tg1(false, position, childAt.getTop()));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((ComicRecyclerView) obj).d = System.currentTimeMillis();
                return;
            case 8:
                DiscoverCategoryFragment discoverCategoryFragment = (DiscoverCategoryFragment) obj;
                if (!Intrinsics.b(((a) discoverCategoryFragment.l()).r.getValue(), Boolean.TRUE) || ((a) discoverCategoryFragment.l()).G) {
                    return;
                }
                int size2 = ((a) discoverCategoryFragment.l()).f2035i.size();
                TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager = discoverCategoryFragment.j;
                if (tryCrashStaggeredGridLayoutManager != null && (numH2 = oz.H(tryCrashStaggeredGridLayoutManager.t())) != null) {
                    iIntValue = numH2.intValue();
                }
                int i7 = size2 - iIntValue;
                if (i7 < 12) {
                    ((a) discoverCategoryFragment.l()).A();
                    return;
                }
                return;
            case 9:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) obj;
                if (!Intrinsics.b(((c) discoverContentFragment.l()).r.getValue(), Boolean.TRUE) || ((c) discoverContentFragment.l()).I) {
                    return;
                }
                int size3 = ((c) discoverContentFragment.l()).f2035i.size();
                TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager2 = discoverContentFragment.j;
                if (tryCrashStaggeredGridLayoutManager2 != null && (numH3 = oz.H(tryCrashStaggeredGridLayoutManager2.t())) != null) {
                    iIntValue = numH3.intValue();
                }
                int i8 = size3 - iIntValue;
                if (i8 < 12) {
                    ((c) discoverContentFragment.l()).F();
                    return;
                }
                return;
            case 10:
                DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = (DiscoverFilterRankingBookFragment) obj;
                int size4 = ((d) discoverFilterRankingBookFragment.l()).n.size();
                LinearLayoutManager linearLayoutManager2 = discoverFilterRankingBookFragment.g;
                if (linearLayoutManager2 == null) {
                    Intrinsics.h("layoutManager");
                    throw null;
                }
                if (size4 - linearLayoutManager2.findLastVisibleItemPosition() >= ((d) discoverFilterRankingBookFragment.l()).u / 2 || !((d) discoverFilterRankingBookFragment.l()).w) {
                    return;
                }
                d.n((d) discoverFilterRankingBookFragment.l(), 2);
                return;
            case 11:
                DiscoverSeriesCombineFragment discoverSeriesCombineFragment = (DiscoverSeriesCombineFragment) obj;
                if (!Intrinsics.b(((g) discoverSeriesCombineFragment.l()).r.getValue(), Boolean.TRUE) || ((g) discoverSeriesCombineFragment.l()).D) {
                    return;
                }
                LinearLayoutManager linearLayoutManager3 = discoverSeriesCombineFragment.j;
                int size5 = ((g) discoverSeriesCombineFragment.l()).f2035i.size() - (linearLayoutManager3 != null ? linearLayoutManager3.findLastVisibleItemPosition() : 0);
                if (size5 < 12) {
                    ((g) discoverSeriesCombineFragment.l()).A();
                    return;
                }
                return;
            case 13:
                FilterRankingBookFragment filterRankingBookFragment = (FilterRankingBookFragment) obj;
                int size6 = ((b) filterRankingBookFragment.l()).g.size();
                LinearLayoutManager linearLayoutManager4 = filterRankingBookFragment.g;
                if (linearLayoutManager4 == null) {
                    Intrinsics.h("layoutManager");
                    throw null;
                }
                if (size6 - linearLayoutManager4.findLastVisibleItemPosition() >= ((b) filterRankingBookFragment.l()).m / 2 || !((b) filterRankingBookFragment.l()).r) {
                    return;
                }
                ((b) filterRankingBookFragment.l()).k(false);
                return;
            case 14:
                FilterTagBookActivity filterTagBookActivity = (FilterTagBookActivity) obj;
                int i9 = FilterTagBookActivity.H;
                int size7 = ((com.newleaf.app.android.victor.hall.tag.a) filterTagBookActivity.D()).f2078i.size();
                LinearLayoutManager linearLayoutManager5 = filterTagBookActivity.F;
                if (linearLayoutManager5 == null) {
                    Intrinsics.h("layoutManager");
                    throw null;
                }
                if (size7 - linearLayoutManager5.findLastVisibleItemPosition() >= ((com.newleaf.app.android.victor.hall.tag.a) filterTagBookActivity.D()).j / 2 || !((com.newleaf.app.android.victor.hall.tag.a) filterTagBookActivity.D()).r) {
                    return;
                }
                ((com.newleaf.app.android.victor.hall.tag.a) filterTagBookActivity.D()).j(false);
                return;
            case 15:
                ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) obj;
                int size8 = ((com.newleaf.app.android.victor.hall.foryou.viewmodel.d) forYouNewBookFragment.l()).k.size();
                LinearLayoutManager linearLayoutManager6 = forYouNewBookFragment.j;
                if (size8 - (linearLayoutManager6 != null ? linearLayoutManager6.findLastVisibleItemPosition() : 0) >= ((com.newleaf.app.android.victor.hall.foryou.viewmodel.d) forYouNewBookFragment.l()).m / 2 || !forYouNewBookFragment.f2043i || (forYouChannelInfo = ((com.newleaf.app.android.victor.hall.foryou.viewmodel.d) forYouNewBookFragment.l()).f2050i) == null) {
                    return;
                }
                ((com.newleaf.app.android.victor.hall.foryou.viewmodel.d) forYouNewBookFragment.l()).k(forYouChannelInfo, false);
                return;
            case 16:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) obj;
                if (i2 != 0) {
                    forYouNewFragment.z(false);
                } else {
                    try {
                        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = forYouNewFragment.g;
                        if (pagerLayoutWithCacheManager == null) {
                            Intrinsics.h("layoutManager");
                            throw null;
                        }
                        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager.findFirstVisibleItemPosition();
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "ForYouNewFragment onScrollStateChanged curPosition=" + iFindFirstVisibleItemPosition);
                        c0 c0VarFindViewHolderForLayoutPosition = ((c04) forYouNewFragment.k()).u.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
                        com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar = c0VarFindViewHolderForLayoutPosition instanceof com.newleaf.app.android.victor.hall.foryou.adapterMul.a ? (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) c0VarFindViewHolderForLayoutPosition : null;
                        if (aVar != null) {
                            aVar.u((HallBookBean) CollectionsKt.R(iFindFirstVisibleItemPosition, ((f) forYouNewFragment.l()).f2054i));
                        }
                        ForYouNewFragment.v(forYouNewFragment);
                    } catch (Exception e) {
                        e.printStackTrace();
                        zy5 zy5Var2 = zy5.a;
                        zy5.a.f("reelshort", "ForYouNewFragment onScrollStateChanged Exception=" + e);
                    }
                }
                int size9 = ((f) forYouNewFragment.l()).f2054i.size();
                PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = forYouNewFragment.g;
                if (pagerLayoutWithCacheManager2 == null) {
                    Intrinsics.h("layoutManager");
                    throw null;
                }
                if (size9 - pagerLayoutWithCacheManager2.findLastVisibleItemPosition() > ((f) forYouNewFragment.l()).l || (forYouChannelInfo2 = forYouNewFragment.m) == null) {
                    return;
                }
                f.l((f) forYouNewFragment.l(), forYouChannelInfo2, null, 22);
                return;
            case 18:
                MyFollowedActorActivity myFollowedActorActivity = (MyFollowedActorActivity) obj;
                int i10 = MyFollowedActorActivity.G;
                if (((com.newleaf.app.android.victor.profile.actor.a) myFollowedActorActivity.D()).g.size() - ((LinearLayoutManager) myFollowedActorActivity.E.getValue()).findLastVisibleItemPosition() >= ((com.newleaf.app.android.victor.profile.actor.a) myFollowedActorActivity.D()).j / 2 || !myFollowedActorActivity.F) {
                    return;
                }
                ((com.newleaf.app.android.victor.profile.actor.a) myFollowedActorActivity.D()).j(false);
                return;
            case 19:
                if (i2 == 0) {
                    NewVipListView.f((NewVipListView) obj);
                    return;
                }
                return;
            case 22:
                ((NovelRecyclerView) obj).a = System.currentTimeMillis();
                return;
            case 23:
                ((OrientationAwareRecyclerView) obj).c = i2 != 0;
                return;
            case 24:
                PagerLayoutManager pagerLayoutManager = (PagerLayoutManager) obj;
                if (i2 != 0) {
                    return;
                }
                pagerLayoutManager.d = true;
                hj7 hj7Var = pagerLayoutManager.a;
                hj7Var.getClass();
                View viewFindSnapView2 = hj7Var.findSnapView(pagerLayoutManager);
                if (viewFindSnapView2 == null) {
                    return;
                }
                int position2 = pagerLayoutManager.getPosition(viewFindSnapView2);
                if (position2 != pagerLayoutManager.c) {
                    pagerLayoutManager.c = position2;
                    ee6 ee6Var2 = pagerLayoutManager.b;
                    if (ee6Var2 != null) {
                        pagerLayoutManager.getItemCount();
                        ee6Var2.onPageSelected(position2);
                    }
                } else {
                    ee6 ee6Var3 = pagerLayoutManager.b;
                    if (ee6Var3 != null) {
                        pagerLayoutManager.getItemCount();
                        ee6Var3.l(position2);
                    }
                }
                int i11 = pagerLayoutManager.e;
                if (i11 <= 0 || (ee6Var = pagerLayoutManager.b) == null) {
                    return;
                }
                ee6Var.g(i11);
                return;
            case 25:
                PagerLayoutWithCacheManager pagerLayoutWithCacheManager3 = (PagerLayoutWithCacheManager) obj;
                pagerLayoutWithCacheManager3.c = i2;
                df7 df7Var2 = pagerLayoutWithCacheManager3.b;
                if (df7Var2 != null) {
                    df7Var2.k(i2);
                }
                if (pagerLayoutWithCacheManager3.c != 0) {
                    return;
                }
                pagerLayoutWithCacheManager3.e = true;
                hj7 hj7Var2 = pagerLayoutWithCacheManager3.a;
                hj7Var2.getClass();
                View viewFindSnapView3 = hj7Var2.findSnapView(pagerLayoutWithCacheManager3);
                if (viewFindSnapView3 == null) {
                    return;
                }
                int position3 = pagerLayoutWithCacheManager3.getPosition(viewFindSnapView3);
                if (position3 != pagerLayoutWithCacheManager3.d) {
                    pagerLayoutWithCacheManager3.d = position3;
                    df7 df7Var3 = pagerLayoutWithCacheManager3.b;
                    if (df7Var3 != null) {
                        pagerLayoutWithCacheManager3.getItemCount();
                        df7Var3.onPageSelected(position3);
                    }
                } else {
                    df7 df7Var4 = pagerLayoutWithCacheManager3.b;
                    if (df7Var4 != null) {
                        pagerLayoutWithCacheManager3.getItemCount();
                        df7Var4.l(position3);
                    }
                }
                int i12 = pagerLayoutWithCacheManager3.f2245h;
                if (i12 <= 0 || (df7Var = pagerLayoutWithCacheManager3.b) == null) {
                    return;
                }
                df7Var.g(i12);
                return;
            case 28:
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = (PlayerExitRecommendLayoutManager) obj;
                if (i2 != 0 || (viewFindSnapView = playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager)) == null) {
                    return;
                }
                int position4 = playerExitRecommendLayoutManager.getPosition(viewFindSnapView);
                df7 df7Var5 = playerExitRecommendLayoutManager.B;
                if (df7Var5 != null) {
                    playerExitRecommendLayoutManager.getItemCount();
                    df7Var5.onPageSelected(position4);
                }
                Function1 function1 = playerExitRecommendLayoutManager.C;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(position4));
                    return;
                }
                return;
        }
    }

    @Override // defpackage.rp8
    public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        SmartRefreshLayoutV2 smartRefreshLayoutV2;
        MaxHeightRecyclerView maxHeightRecyclerView;
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 2:
                BannerRecyclerView bannerRecyclerView = (BannerRecyclerView) obj;
                LinearLayoutManager linearLayoutManager = bannerRecyclerView.f2340h;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null) {
                    float fAbs = Math.abs(viewFindViewByPosition.getLeft()) / bannerRecyclerView.getWidth();
                    ic0 ic0Var = bannerRecyclerView.j;
                    if (ic0Var != null) {
                        iFindFirstVisibleItemPosition %= ((ArrayList) ic0Var.j).size();
                    }
                    for (nq2 nq2Var : bannerRecyclerView.f2341i) {
                        switch (nq2Var.a) {
                            case 0:
                                HallBannerIndicatorView hallBannerIndicatorView = ((a95) nq2Var.b).r;
                                hallBannerIndicatorView.e = iFindFirstVisibleItemPosition;
                                hallBannerIndicatorView.f2364h = fAbs;
                                hallBannerIndicatorView.invalidate();
                                break;
                            case 1:
                                HallBannerIndicatorView hallBannerIndicatorView2 = ((b95) nq2Var.b).t;
                                hallBannerIndicatorView2.e = iFindFirstVisibleItemPosition;
                                hallBannerIndicatorView2.f2364h = fAbs;
                                hallBannerIndicatorView2.invalidate();
                                break;
                            default:
                                HallBannerIndicatorView hallBannerIndicatorView3 = ((c95) nq2Var.b).t;
                                hallBannerIndicatorView3.e = iFindFirstVisibleItemPosition;
                                hallBannerIndicatorView3.f2364h = fAbs;
                                hallBannerIndicatorView3.invalidate();
                                break;
                        }
                    }
                }
                break;
            case 4:
                ComicBookDetailFragment comicBookDetailFragment = (ComicBookDetailFragment) obj;
                try {
                    int iComputeVerticalScrollOffset = ((cz3) comicBookDetailFragment.k()).z.computeVerticalScrollOffset();
                    if (iComputeVerticalScrollOffset >= ((cz3) comicBookDetailFragment.k()).t.s.getMeasuredHeight()) {
                        ((cz3) comicBookDetailFragment.k()).s.setAlpha(0.0f);
                        ((cz3) comicBookDetailFragment.k()).t.t.setAlpha(1.0f);
                        ((cz3) comicBookDetailFragment.k()).t.s.setBackgroundColor(ji1.g(R.color.color_black));
                    } else {
                        double measuredHeight = (((double) iComputeVerticalScrollOffset) * 1.0d) / ((double) ((cz3) comicBookDetailFragment.k()).t.s.getMeasuredHeight());
                        float f = (float) (1.0d * measuredHeight);
                        if (f > 1.0f) {
                            f = 1.0f;
                        }
                        ((cz3) comicBookDetailFragment.k()).t.t.setAlpha(f);
                        ((cz3) comicBookDetailFragment.k()).s.setAlpha(1.0f - f);
                        ((cz3) comicBookDetailFragment.k()).t.s.setBackgroundColor(Color.argb((int) (255.0d * measuredHeight), 0, 0, 0));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 5:
                ComicCatalogFragment comicCatalogFragment = (ComicCatalogFragment) obj;
                try {
                    if (!comicCatalogFragment.r && i3 > 0 && ((dz3) comicCatalogFragment.k()).r.C) {
                        v layoutManager = ((dz3) comicCatalogFragment.k()).s.getLayoutManager();
                        LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (comicCatalogFragment.n.size() - (linearLayoutManager2 != null ? linearLayoutManager2.findLastVisibleItemPosition() : 0) < comicCatalogFragment.q / 2) {
                            comicCatalogFragment.z(true);
                            rv.S("ComicCatalogDialog", "onScrolled  auto loadMore  mNextPageIndex= " + comicCatalogFragment.p);
                        }
                        break;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    rv.S("ComicCatalogDialog", "onScrolled  loadMoreData  error= " + e2);
                    return;
                }
                break;
            case 8:
                ((DiscoverCategoryFragment) obj).H();
                break;
            case 9:
                ((DiscoverContentFragment) obj).H();
                break;
            case 10:
                DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = (DiscoverFilterRankingBookFragment) obj;
                Fragment parentFragment = discoverFilterRankingBookFragment.getParentFragment();
                DiscoverFilterRankingFragment discoverFilterRankingFragment = parentFragment instanceof DiscoverFilterRankingFragment ? (DiscoverFilterRankingFragment) parentFragment : null;
                if (discoverFilterRankingFragment != null) {
                    discoverFilterRankingFragment.J(discoverFilterRankingBookFragment);
                }
                break;
            case 11:
                ((DiscoverSeriesCombineFragment) obj).H();
                break;
            case 12:
                ik3 ik3Var = (ik3) obj;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset2 = recyclerView.computeVerticalScrollOffset();
                int i5 = ik3Var.a;
                int iComputeVerticalScrollRange = ik3Var.s.computeVerticalScrollRange();
                int i6 = ik3Var.r;
                ik3Var.t = iComputeVerticalScrollRange - i6 > 0 && i6 >= i5;
                int iComputeHorizontalScrollRange = ik3Var.s.computeHorizontalScrollRange();
                int i7 = ik3Var.q;
                boolean z = iComputeHorizontalScrollRange - i7 > 0 && i7 >= i5;
                ik3Var.u = z;
                boolean z2 = ik3Var.t;
                if (z2 || z) {
                    if (z2) {
                        float f2 = i6;
                        ik3Var.l = (int) ((((f2 / 2.0f) + iComputeVerticalScrollOffset2) * f2) / iComputeVerticalScrollRange);
                        ik3Var.k = Math.min(i6, (i6 * i6) / iComputeVerticalScrollRange);
                    }
                    if (ik3Var.u) {
                        float f3 = iComputeHorizontalScrollOffset;
                        float f4 = i7;
                        ik3Var.o = (int) ((((f4 / 2.0f) + f3) * f4) / iComputeHorizontalScrollRange);
                        ik3Var.n = Math.min(i7, (i7 * i7) / iComputeHorizontalScrollRange);
                    }
                    int i8 = ik3Var.v;
                    if (i8 == 0 || i8 == 1) {
                        ik3Var.i(1);
                    }
                } else if (ik3Var.v != 0) {
                    ik3Var.i(0);
                }
                break;
            case 15:
                ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) obj;
                if (recyclerView.canScrollVertically(-1)) {
                    forYouNewBookFragment.g += i3;
                } else {
                    forYouNewBookFragment.g = 0;
                }
                ((sz3) forYouNewBookFragment.k()).q.setTranslationY(-(forYouNewBookFragment.g * 1.0f));
                break;
            case 17:
                ((ForYouPlaylistFragment) obj).w();
                break;
            case 20:
                NovelBookDetailFragment novelBookDetailFragment = (NovelBookDetailFragment) obj;
                try {
                    int iComputeVerticalScrollOffset3 = ((d14) novelBookDetailFragment.k()).z.computeVerticalScrollOffset();
                    if (iComputeVerticalScrollOffset3 >= ((d14) novelBookDetailFragment.k()).t.s.getMeasuredHeight()) {
                        ((d14) novelBookDetailFragment.k()).s.setAlpha(0.0f);
                        ((d14) novelBookDetailFragment.k()).t.t.setAlpha(1.0f);
                        ((d14) novelBookDetailFragment.k()).t.s.setBackgroundColor(ji1.g(R.color.color_black));
                    } else {
                        double measuredHeight2 = (((double) iComputeVerticalScrollOffset3) * 1.0d) / ((double) ((d14) novelBookDetailFragment.k()).t.s.getMeasuredHeight());
                        float f5 = (float) (1.0d * measuredHeight2);
                        if (f5 > 1.0f) {
                            f5 = 1.0f;
                        }
                        ((d14) novelBookDetailFragment.k()).t.t.setAlpha(f5);
                        ((d14) novelBookDetailFragment.k()).s.setAlpha(1.0f - f5);
                        ((d14) novelBookDetailFragment.k()).t.s.setBackgroundColor(Color.argb((int) (255.0d * measuredHeight2), 0, 0, 0));
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
                break;
            case 21:
                NovelCatalogDialog novelCatalogDialog = (NovelCatalogDialog) obj;
                try {
                    if (!novelCatalogDialog.p && i3 > 0) {
                        w7b w7bVar = novelCatalogDialog.c;
                        bl2 bl2Var = (bl2) w7bVar;
                        if (bl2Var != null && (smartRefreshLayoutV2 = bl2Var.u) != null && smartRefreshLayoutV2.C) {
                            bl2 bl2Var2 = (bl2) w7bVar;
                            v layoutManager2 = (bl2Var2 == null || (maxHeightRecyclerView = bl2Var2.v) == null) ? null : maxHeightRecyclerView.getLayoutManager();
                            LinearLayoutManager linearLayoutManager3 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                            if (novelCatalogDialog.f816h.size() - (linearLayoutManager3 != null ? linearLayoutManager3.findLastVisibleItemPosition() : 0) < novelCatalogDialog.o / 2) {
                                novelCatalogDialog.B(true);
                                rv.S("NovelCatalogDialog", "onScrolled  auto loadMore  mNextPageIndex= " + novelCatalogDialog.n);
                            }
                            break;
                        }
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
                break;
            case 26:
                int i9 = PlantGrassSeriesDetailActivity.G;
                ((PlantGrassSeriesDetailActivity) obj).L();
                break;
            case 27:
                ql4.J(recyclerView, (ds5) obj);
                break;
            case 28:
                df7 df7Var = ((PlayerExitRecommendLayoutManager) obj).B;
                if (df7Var != null) {
                    df7Var.h(i2);
                }
                break;
            case 29:
                PlayingDetailFragment playingDetailFragment = (PlayingDetailFragment) obj;
                if (recyclerView.canScrollVertically(-1)) {
                    playingDetailFragment.g += i3;
                } else {
                    playingDetailFragment.g = 0;
                }
                playingDetailFragment.x(playingDetailFragment.g);
                break;
        }
    }

    private final void a(RecyclerView recyclerView, int i2, int i3) {
    }

    private final void b(RecyclerView recyclerView, int i2, int i3) {
    }

    private final void c(RecyclerView recyclerView, int i2, int i3) {
    }
}
