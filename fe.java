package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cms.ad.sdk.interceptor.AdRequestBaseInterceptor;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fe implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fe(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iF0;
        FragmentActivity activity;
        FragmentActivity activity2;
        int i2 = this.a;
        int i3 = 3;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                return AdRequestBaseInterceptor.startLoad$lambda$0((AdRequestBaseInterceptor) obj4, (CoroutineResult) obj, (AdLinkInfo) obj2, (AdUnitState) obj3);
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                NativeBridge bridge = ((yq) obj4).f.getBridge();
                if (bridge != null) {
                    try {
                        px8 px8Var = Result.Companion;
                        if (str == null) {
                            str = "";
                        }
                        bridge.updateUserId(str);
                        if (str2 == null) {
                            str2 = "";
                        }
                        bridge.updateUserEmail(str2);
                        if (str3 == null) {
                            str3 = "";
                        }
                        bridge.updateUserName(str3);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    break;
                }
                return Unit.a;
            case 2:
                ((Function1) obj4).invoke((Throwable) obj);
                return Unit.a;
            case 3:
                ComicCatalogFragment comicCatalogFragment = (ComicCatalogFragment) obj4;
                ((Integer) obj).getClass();
                List list = (List) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                comicCatalogFragment.r = false;
                if (comicCatalogFragment.o == 1) {
                    ((dz3) comicCatalogFragment.k()).r.B = false;
                }
                if (zBooleanValue) {
                    ((dz3) comicCatalogFragment.k()).r.A(false);
                }
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    ((dz3) comicCatalogFragment.k()).q.f();
                    comicCatalogFragment.n.setNewData(list2);
                    try {
                        int iW = comicCatalogFragment.w(list);
                        if (iW >= 0 && iW < list.size()) {
                            ((dz3) comicCatalogFragment.k()).s.post(new s20(comicCatalogFragment, iW, i3));
                        }
                        rv.S("ComicCatalogDialog", "ComicCatalogFragment   scrollToTargetPosition  position=" + iW + "  catalogs size=" + list.size() + " ");
                    } catch (Exception e) {
                        e.printStackTrace();
                        rv.S("ComicCatalogDialog", "ComicCatalogFragment   scrollToTargetPosition  error=" + e);
                    }
                    break;
                } else {
                    ((dz3) comicCatalogFragment.k()).q.h();
                }
                return Unit.a;
            case 4:
                c6 c6Var = (c6) obj4;
                String str4 = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                str4.getClass();
                ConcurrentHashMap concurrentHashMap = sg1.a;
                sg1.b().post(new my0(c6Var, str4, iIntValue, iIntValue2, 2));
                return Unit.a;
            case 5:
                t01 t01Var = (t01) obj4;
                String str5 = (String) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj3).intValue();
                str5.getClass();
                ConcurrentHashMap concurrentHashMap2 = sg1.a;
                sg1.b().post(new my0(t01Var, str5, iIntValue3, iIntValue4, 4));
                return Unit.a;
            case 6:
                a aVar = (a) obj4;
                a.j.set(aVar, null);
                aVar.b(null);
                return Unit.a;
            case 7:
                NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) obj4;
                RecommendBook recommendBook = (RecommendBook) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                String str6 = (String) obj3;
                recommendBook.getClass();
                str6.getClass();
                novelControlPanelFragment.C();
                int i4 = str6.equals("complete_play") ? 30005 : Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE;
                String strJ = ji1.j(1, i4, iIntValue5 + 1);
                FragmentActivity activity3 = novelControlPanelFragment.getActivity();
                if (activity3 != null) {
                    if (recommendBook.getBook_type() == 4) {
                        int i5 = NovelActivity.E;
                        mf9.k(activity3, "novel_reader", recommendBook.getBook_id(), (3976 & 8) != 0 ? null : null, i4, recommendBook.getReport(), strJ, (3976 & 128) != 0 ? -1 : 0, (3976 & 256) != 0 ? -1 : 0, (3976 & 512) != 0 ? "" : null, false, (3976 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? false : false);
                    } else {
                        com.newleaf.app.android.victor.common.a.f(activity3, recommendBook.getBook_id(), recommendBook.getBook_type(), null, null, "novel_reader", false, i4, strJ, recommendBook.getStart_play(), null, null, recommendBook.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852828);
                        activity3.finish();
                    }
                }
                novelControlPanelFragment.o = null;
                return Unit.a;
            case 8:
                RecommendBook recommendBook2 = (RecommendBook) obj;
                String str7 = (String) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                recommendBook2.getClass();
                str7.getClass();
                ((PlayerContainerFragment) obj4).O(recommendBook2, str7, iIntValue6, null);
                return Unit.a;
            case 9:
                return PlayerRecommendVideoCardView.x((PlayerRecommendVideoCardView) obj4, (HallBookBean) obj, (String) obj2, ((Integer) obj3).intValue());
            case 10:
                PlayingDetailFragment playingDetailFragment = (PlayingDetailFragment) obj4;
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int iIntValue8 = ((Integer) obj3).intValue();
                bookDetailSeriesItem.getClass();
                c cVar = lt8.a;
                sp4 sp4Var = ((k) playingDetailFragment.l()).l;
                cVar.Y0("book_click", sp4Var != null ? sp4Var.getBookId() : null, te6.B0(bookDetailSeriesItem), ((k) playingDetailFragment.l()).l());
                String strB0 = te6.B0(bookDetailSeriesItem);
                if (strB0 != null) {
                    sp4 sp4Var2 = ((k) playingDetailFragment.l()).l;
                    if (!strB0.equals(sp4Var2 != null ? sp4Var2.getBookId() : null)) {
                        String strK = ji1.k(-1, iIntValue8, iIntValue7 >= 0 ? iIntValue7 + 1 : -1, String.valueOf(((k) playingDetailFragment.l()).r));
                        String strC0 = te6.C0(bookDetailSeriesItem);
                        if (te6.l0(bookDetailSeriesItem)) {
                            HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                            if (book_info != null ? book_info.getHave_trailer() : true) {
                                iF0 = te6.F0(bookDetailSeriesItem);
                                activity = playingDetailFragment.getActivity();
                                if (activity != null) {
                                    com.newleaf.app.android.victor.common.a.f(activity, strB0, iF0, "", null, "story_detail", false, iIntValue8, strK, te6.D0(bookDetailSeriesItem), null, null, strC0, false, 0, 0, null, null, null, null, null, false, true, 268417112);
                                }
                                if (iF0 != 3) {
                                    activity2.finish();
                                }
                            } else {
                                Context context = playingDetailFragment.getContext();
                                if (context != null) {
                                    w childFragmentManager = playingDetailFragment.getChildFragmentManager();
                                    childFragmentManager.getClass();
                                    qr5 lifecycle = playingDetailFragment.getLifecycle();
                                    lifecycle.getClass();
                                    b.a(context, childFragmentManager, lifecycle, "story_detail", strB0, iIntValue8, strK, strC0, ((k) playingDetailFragment.l()).l(), null, 512);
                                }
                            }
                        } else {
                            iF0 = te6.F0(bookDetailSeriesItem);
                            activity = playingDetailFragment.getActivity();
                            if (activity != null) {
                                com.newleaf.app.android.victor.common.a.f(activity, strB0, iF0, "", null, "story_detail", false, iIntValue8, strK, te6.D0(bookDetailSeriesItem), null, null, strC0, false, 0, 0, null, null, null, null, null, false, true, 268417112);
                            }
                            if (iF0 != 3 && iF0 != 4 && (activity2 = playingDetailFragment.getActivity()) != null) {
                                activity2.finish();
                            }
                        }
                    }
                }
                return Unit.a;
            default:
                ((kotlinx.coroutines.sync.b) obj4).e();
                return Unit.a;
        }
    }

    public /* synthetic */ fe(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
