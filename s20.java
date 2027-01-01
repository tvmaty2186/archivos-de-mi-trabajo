package defpackage;

import android.media.AudioManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import com.applovin.impl.r2;
import com.applovin.impl.sdk.j;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.cms.ad.sdk.strategy.admob.GoogleMobileAdsInitializer;
import com.crazymaple.im.core.MessageProvider;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlay;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.hall.series.SeriesBookDialog;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$RunMode;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.tiktok.appevents.TTAppEventLogger;
import io.bidmachine.media3.exoplayer.a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s20 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s20(a aVar, int i2, boolean z) {
        this.a = 8;
        this.c = aVar;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2;
        RecyclerViewAtViewPager2 recyclerViewAtViewPager3;
        MaxHeightRecyclerView maxHeightRecyclerView;
        Object objH;
        View view2;
        EditText editText;
        ViewGroup.LayoutParams layoutParams = null;
        Unit unit = null;
        switch (this.a) {
            case 0:
                t20 t20Var = (t20) this.c;
                int i2 = this.b;
                v20 v20Var = (v20) t20Var.c;
                if (i2 == -3 || i2 == -2) {
                    if (i2 == -2) {
                        mf3 mf3Var = v20Var.c;
                        if (mf3Var != null) {
                            sf3 sf3Var = mf3Var.a;
                            boolean zQ = sf3Var.q();
                            sf3Var.V(0, zQ ? 2 : 1, zQ);
                        }
                        v20Var.b(2);
                    } else {
                        v20Var.b(3);
                    }
                } else if (i2 == -1) {
                    mf3 mf3Var2 = v20Var.c;
                    if (mf3Var2 != null) {
                        sf3 sf3Var2 = mf3Var2.a;
                        boolean zQ2 = sf3Var2.q();
                        sf3Var2.V(-1, zQ2 ? 2 : 1, zQ2);
                    }
                    v20Var.a();
                } else if (i2 == 1) {
                    v20Var.b(1);
                    mf3 mf3Var3 = v20Var.c;
                    if (mf3Var3 != null) {
                        sf3 sf3Var3 = mf3Var3.a;
                        sf3Var3.V(1, 1, sf3Var3.q());
                    }
                } else {
                    hw6.u0();
                }
                break;
            case 1:
                ((AudioManager.OnAudioFocusChangeListener) ((t20) this.c).c).onAudioFocusChange(this.b);
                break;
            case 2:
                BaseBottomDialog baseBottomDialog = (BaseBottomDialog) this.c;
                int i3 = this.b;
                w7b w7bVar = baseBottomDialog.c;
                if (w7bVar != null && (view = w7bVar.d) != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = i3;
                        layoutParams = layoutParams2;
                    }
                    view.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 3:
                ComicCatalogFragment comicCatalogFragment = (ComicCatalogFragment) this.c;
                int i4 = this.b;
                v layoutManager = ((dz3) comicCatalogFragment.k()).s.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.scrollToPositionWithOffset(i4, 0);
                }
                break;
            case 4:
                DebuggingOverlay debuggingOverlay = (DebuggingOverlay) this.c;
                int i5 = this.b;
                debuggingOverlay.b.remove(Integer.valueOf(i5));
                debuggingOverlay.c.remove(Integer.valueOf(i5));
                debuggingOverlay.invalidate();
                break;
            case 5:
                gg4 gg4Var = (gg4) this.c;
                int i6 = this.b;
                int i7 = gg4Var.c;
                HallBookBean hallBookBean = gg4Var.b;
                HallBannerInfo hallPic = hallBookBean.getHallPic();
                String str = i7 + "-" + i6 + "-" + (hallPic != null ? hallPic.getPic() : null);
                if (!ss2.a().contains(str)) {
                    ss2.a().add(str);
                    c cVar = lt8.a;
                    int i8 = gg4Var.a + 1;
                    int i9 = gg4Var.c;
                    int i10 = gg4Var.d + 1;
                    HallBannerInfo hallPic2 = hallBookBean.getHallPic();
                    c.V0(cVar, i8, 2, i9, i10, i6, null, hallPic2 != null ? hallPic2.getPic() : null, 160);
                }
                break;
            case 6:
                ExitRecommendDialog exitRecommendDialog = (ExitRecommendDialog) this.c;
                int i11 = this.b;
                qo5 qo5Var = (qo5) exitRecommendDialog.c;
                if (qo5Var != null && (recyclerView2 = qo5Var.v) != null) {
                    recyclerView2.scrollToPosition(i11);
                }
                qo5 qo5Var2 = (qo5) exitRecommendDialog.c;
                if (qo5Var2 != null && (recyclerView = qo5Var2.v) != null) {
                    recyclerView.post(new qo2(exitRecommendDialog, 16));
                    break;
                }
                break;
            case 7:
                ExitRecommendV3Dialog exitRecommendV3Dialog = (ExitRecommendV3Dialog) this.c;
                int i12 = this.b;
                ro5 ro5Var = (ro5) exitRecommendV3Dialog.c;
                if (ro5Var != null && (recyclerViewAtViewPager3 = ro5Var.u) != null) {
                    recyclerViewAtViewPager3.scrollToPosition(i12);
                }
                ro5 ro5Var2 = (ro5) exitRecommendV3Dialog.c;
                if (ro5Var2 != null && (recyclerViewAtViewPager2 = ro5Var2.u) != null) {
                    recyclerViewAtViewPager2.post(new qo2(exitRecommendV3Dialog, 17));
                    break;
                }
                break;
            case 8:
                a aVar = (a) this.c;
                int i13 = this.b;
                q52 q52Var = aVar.w;
                int i14 = ((tg0) aVar.a[i13].e).b;
                q52Var.I(q52Var.H(), 1033, new f52(6));
                break;
            case 9:
                FilterRankingBookActivity filterRankingBookActivity = (FilterRankingBookActivity) this.c;
                int i15 = this.b;
                int i16 = FilterRankingBookActivity.G;
                if (!filterRankingBookActivity.isDestroyed() && i15 == ((z7) filterRankingBookActivity.C()).E.getCurrentItem()) {
                    View childAt = ((z7) filterRankingBookActivity.C()).A.getChildAt(0);
                    ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                    if (viewGroup != null) {
                        int childCount = viewGroup.getChildCount();
                        int i17 = 0;
                        while (i17 < childCount) {
                            View childAt2 = viewGroup.getChildAt(i17);
                            ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.setMarginStart(0);
                                marginLayoutParams.setMarginEnd(i17 == viewGroup.getChildCount() - 1 ? 0 : goa.e(8.0f));
                                childAt2.setLayoutParams(marginLayoutParams);
                            }
                            childAt2.setBackground(pq1.getDrawable(filterRankingBookActivity, i17 == i15 ? R.drawable.bg_rs_fills_default_fill_3_stroke_line_default_line_3_corner49 : R.drawable.bg_rs_line_default_line_3_stroke_corner49));
                            TextView textView = (TextView) childAt2.findViewById(R.id.tv_tab_title);
                            if (textView != null) {
                                textView.setIncludeFontPadding(false);
                                if (i17 == i15) {
                                    w34.O(textView);
                                } else {
                                    w34.P(textView, null);
                                }
                            }
                            i17++;
                        }
                        viewGroup.requestLayout();
                        if (!viewGroup.isLaidOut() || viewGroup.isLayoutRequested()) {
                            viewGroup.addOnLayoutChangeListener(new bn3(filterRankingBookActivity, i15));
                            break;
                        } else if (!filterRankingBookActivity.isDestroyed() && i15 == ((z7) filterRankingBookActivity.C()).E.getCurrentItem()) {
                            ((z7) filterRankingBookActivity.C()).A.e();
                            break;
                        }
                    }
                }
                break;
            case 10:
                GoogleMobileAdsInitializer.startInitialization$initializeMobileAds$lambda$1$0((zi1) this.c, this.b);
                break;
            case 11:
                ci4 ci4Var = (ci4) this.c;
                int i18 = this.b;
                Iterator it = ci4Var.a.iterator();
                while (it.hasNext()) {
                    ((di4) it.next()).a(i18);
                }
                break;
            case 12:
                x36 x36Var = (x36) this.c;
                int i19 = this.b;
                if (x36Var.c() && i19 == x36Var.k && ((Boolean) x36Var.a.invoke()).booleanValue()) {
                    x36Var.f4544h = false;
                    x36Var.a(MainActivityStartupTaskOrchestrator$RunMode.MAIN_POST);
                    x36Var.e();
                } else {
                    x36Var.f4544h = false;
                }
                break;
            case 13:
                ((MaxAdPlacer) this.c).a(this.b);
                break;
            case 14:
                ((yg6) this.c).a(Integer.valueOf(this.b));
                break;
            case 15:
                MessageProvider messageProvider = (MessageProvider) this.c;
                int i20 = this.b;
                MessageProvider.Companion companion = MessageProvider.INSTANCE;
                messageProvider.m = null;
                messageProvider.j.set(i20);
                messageProvider.g(i20);
                break;
            case 16:
                NovelCatalogDialog novelCatalogDialog = (NovelCatalogDialog) this.c;
                int i21 = this.b;
                bl2 bl2Var = (bl2) novelCatalogDialog.c;
                v layoutManager2 = (bl2Var == null || (maxHeightRecyclerView = bl2Var.v) == null) ? null : maxHeightRecyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                if (linearLayoutManager2 != null) {
                    linearLayoutManager2.scrollToPositionWithOffset(i21, 0);
                }
                break;
            case 17:
                qf7 qf7Var = (qf7) this.c;
                int i22 = this.b;
                if (!qf7Var.d) {
                    if (i22 != 4) {
                        try {
                            px8 px8Var = Result.Companion;
                            com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = qf7Var.b;
                            if (aVar2 != null) {
                                float f = 1.0f - (0.25f * i22);
                                aVar2.setVolume(f, f);
                                unit = Unit.a;
                            }
                            objH = Result.m806constructorimpl(unit);
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            objH = y02.h(th);
                        }
                        Result.m805boximpl(objH);
                    } else {
                        qf7Var.b();
                    }
                    break;
                }
                break;
            case 18:
                RecyclerView recyclerView3 = (RecyclerView) this.c;
                int i23 = this.b;
                v layoutManager3 = recyclerView3.getLayoutManager();
                LinearLayoutManager linearLayoutManager3 = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                if (linearLayoutManager3 != null) {
                    linearLayoutManager3.scrollToPositionWithOffset(i23, 0);
                }
                break;
            case 19:
                WeakReference weakReference = (WeakReference) this.c;
                int i24 = this.b;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                ReactInstance reactInstance = (ReactInstance) weakReference.get();
                if (reactInstance != null) {
                    reactInstance.e(i24);
                }
                break;
            case 20:
                ReportActivity reportActivity = (ReportActivity) this.c;
                int i25 = this.b;
                int i26 = ReportActivity.L;
                c0 c0VarFindViewHolderForAdapterPosition = ((v9) reportActivity.C()).s.findViewHolderForAdapterPosition(i25);
                if (c0VarFindViewHolderForAdapterPosition != null && (view2 = c0VarFindViewHolderForAdapterPosition.itemView) != null && (editText = (EditText) view2.findViewById(R.id.et_other_description)) != null) {
                    editText.postOnAnimation(new fr7(15, editText, reportActivity));
                    break;
                }
                break;
            case 21:
                ((lu0) this.c).f0(this.b);
                break;
            case 22:
                ((SeriesBookDialog) this.c).z(this.b);
                break;
            case 23:
                SeriesSecondaryListActivity seriesSecondaryListActivity = (SeriesSecondaryListActivity) this.c;
                Lazy lazy = seriesSecondaryListActivity.E;
                int i27 = this.b;
                int i28 = SeriesSecondaryListActivity.F;
                View childAt3 = ((na) seriesSecondaryListActivity.C()).q.getChildAt(0);
                ViewGroup viewGroup2 = childAt3 instanceof ViewGroup ? (ViewGroup) childAt3 : null;
                if (viewGroup2 != null) {
                    int childCount2 = viewGroup2.getChildCount();
                    int i29 = 0;
                    while (i29 < childCount2) {
                        View childAt4 = viewGroup2.getChildAt(i29);
                        ViewGroup.LayoutParams layoutParams4 = childAt4.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.setMarginEnd(i29 == viewGroup2.getChildCount() - 1 ? 0 : goa.e(8.0f));
                            childAt4.setLayoutParams(marginLayoutParams2);
                        }
                        childAt4.setBackground(pq1.getDrawable(seriesSecondaryListActivity, ((Boolean) lazy.getValue()).booleanValue() ? i29 == i27 ? R.drawable.bg_rs_fills_default_fill_3_stroke_line_default_line_3_corner49 : R.drawable.bg_rs_line_default_line_3_stroke_corner49 : i29 == i27 ? R.drawable.bg_tag_primary_normal_r4 : R.drawable.bg_tag_tertiary_normal_r4));
                        TextView textView2 = (TextView) childAt4.findViewById(R.id.tv_tab_title);
                        if (textView2 != null) {
                            textView2.setIncludeFontPadding(false);
                            if (((Boolean) lazy.getValue()).booleanValue()) {
                                textView2.setTextColor(pq1.getColor(seriesSecondaryListActivity, i29 == i27 ? R.color.rs_texticon_default_primary : R.color.rs_texticon_default_secondary));
                            }
                            if (i29 == i27) {
                                w34.O(textView2);
                            } else {
                                w34.P(textView2, null);
                            }
                        }
                        i29++;
                    }
                    break;
                }
                break;
            case 24:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.c;
                int i30 = this.b;
                View view3 = (View) sideSheetBehavior.p.get();
                if (view3 != null) {
                    sideSheetBehavior.z(view3, i30, false);
                }
                break;
            case 25:
                ((TTAppEventLogger) this.c).lambda$doStartScheduler$4(this.b);
                break;
            case 26:
                ((com.applovin.impl.adview.a) this.c).a(this.b);
                break;
            case 27:
                ((j.a) this.c).a(this.b);
                break;
            default:
                ((r2) this.c).a(this.b);
                break;
        }
    }

    public /* synthetic */ s20(Object obj, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
    }
}
