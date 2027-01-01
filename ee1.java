package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.facebook.appevents.i;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ee1 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ee1(LoadFailView loadFailView, lu2 lu2Var, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder) {
        this.a = 4;
        this.b = loadFailView;
        this.c = baseRecyclerViewRootViewHolder;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        String chapter_id;
        String book_id;
        String chapter_id2;
        String book_id2;
        String chapter_id3;
        String book_id3;
        String chapter_id4;
        String book_id4;
        String chapter_id5;
        String book_id5;
        String str4;
        String str5;
        String str6;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        EpisodeEntity episodeEntity3;
        String id;
        int i2 = this.a;
        int i3 = 2;
        String str7 = "";
        int i4 = 0;
        string = null;
        String string = null;
        Intent intent = null;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                return CombinedContext.writeReplace$lambda$0((CoroutineContext[]) obj4, (Ref$IntRef) obj3, (Unit) obj, (CoroutineContext.Element) obj2);
            case 1:
                ComicCatalogFragment comicCatalogFragment = (ComicCatalogFragment) obj4;
                Context context = (Context) obj3;
                ((Integer) obj).getClass();
                BookCatalog bookCatalog = (BookCatalog) obj2;
                bookCatalog.getClass();
                try {
                    int i5 = comicCatalogFragment.j;
                    CatalogOpenType catalogOpenType = CatalogOpenType.READ;
                    if (i5 == catalogOpenType.getValue()) {
                        String chapterId = bookCatalog.getChapterId();
                        dd0 dd0VarX = comicCatalogFragment.x();
                        if (!Intrinsics.b(chapterId, dd0VarX != null ? dd0VarX.C() : null)) {
                            dd0 dd0VarX2 = comicCatalogFragment.x();
                            c cVar = dd0VarX2 instanceof c ? (c) dd0VarX2 : null;
                            if (cVar != null) {
                                String chapterId2 = bookCatalog.getChapterId();
                                if (chapterId2 != null) {
                                    str7 = chapterId2;
                                }
                                cVar.I(str7, new ba1(5));
                            }
                        }
                    } else {
                        int i6 = ComicActivity.E;
                        String str8 = comicCatalogFragment.k;
                        String chapterId3 = bookCatalog.getChapterId();
                        dd0 dd0VarX3 = comicCatalogFragment.x();
                        int i7 = dd0VarX3 != null ? dd0VarX3.j : 0;
                        dd0 dd0VarX4 = comicCatalogFragment.x();
                        String str9 = (dd0VarX4 == null || (str3 = dd0VarX4.k) == null) ? "" : str3;
                        dd0 dd0VarX5 = comicCatalogFragment.x();
                        String str10 = (dd0VarX5 == null || (str2 = dd0VarX5.l) == null) ? "" : str2;
                        dd0 dd0VarX6 = comicCatalogFragment.x();
                        int i8 = dd0VarX6 != null ? dd0VarX6.p : -1;
                        dd0 dd0VarX7 = comicCatalogFragment.x();
                        int i9 = dd0VarX7 != null ? dd0VarX7.q : -1;
                        dd0 dd0VarX8 = comicCatalogFragment.x();
                        String str11 = (dd0VarX8 == null || (str = dd0VarX8.r) == null) ? "" : str;
                        dd0 dd0VarX9 = comicCatalogFragment.x();
                        jna.J(context, "story_detail", str8, chapterId3, i7, str9, str10, i8, i9, str11, true, dd0VarX9 != null ? dd0VarX9.n : false);
                    }
                    Fragment parentFragment = comicCatalogFragment.getParentFragment();
                    ComicCatalogDialog comicCatalogDialog = parentFragment instanceof ComicCatalogDialog ? (ComicCatalogDialog) parentFragment : null;
                    if (comicCatalogDialog != null) {
                        comicCatalogDialog.dismissAllowingStateLoss();
                    }
                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                    String str12 = comicCatalogFragment.j == catalogOpenType.getValue() ? "chap_play_scene" : "main_scene";
                    String str13 = comicCatalogFragment.j == catalogOpenType.getValue() ? "comic_reader" : "story_detail";
                    String str14 = str12;
                    String str15 = comicCatalogFragment.k;
                    dd0 dd0VarX10 = comicCatalogFragment.x();
                    c cVar3 = dd0VarX10 instanceof c ? (c) dd0VarX10 : null;
                    String strT = cVar3 != null ? cVar3.T() : "-1";
                    dd0 dd0VarX11 = comicCatalogFragment.x();
                    c cVar4 = dd0VarX11 instanceof c ? (c) dd0VarX11 : null;
                    com.newleaf.app.android.victor.report.kissreport.c.J0(cVar2, str14, str13, "chap_click", str15, strT, cVar4 != null ? cVar4.V() : -1, bookCatalog.getLockStatus() == 2 ? 1 : 0, comicCatalogFragment.l, comicCatalogFragment.j != catalogOpenType.getValue() ? "comic_detail_chap_list" : "comic_reader", Integer.valueOf(bookCatalog.getSequence()), 0, null, 0, null, 0, 31744);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 2:
                ((Boolean) obj2).getClass();
                HashMap map = nk2.a;
                TabType tabType = TabType.HOME;
                nk2.a(tabType).o();
                nk2.a(tabType).s();
                ((DiscoverFirstChannelFragment) obj4).L((VipLimitTimeDiscountInfo) obj3);
                return Unit.a;
            case 3:
                DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) obj4;
                FragmentActivity fragmentActivity = (FragmentActivity) obj3;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                String str16 = (String) obj2;
                discoverFirstChannelFragment.H(false);
                t57.l(fragmentActivity, "main_scene", "discover", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, PopPosition.VIP_DISCOUNT.getValue(), (56 & 128) != 0 ? "" : str16, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, discoverFirstChannelFragment.getChildFragmentManager(), (56 & 1024) != 0 ? null : new v71(i3));
                return Unit.a;
            case 4:
                LoadFailView loadFailView = (LoadFailView) obj4;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) obj3;
                List list = (List) obj;
                Parcelable parcelable = (Parcelable) obj2;
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    loadFailView.f();
                    RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rlv_rank_list);
                    q adapter = recyclerView.getAdapter();
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                    if (observableListMultiTypeAdapter != null) {
                        if (list == null) {
                            try {
                                list = EmptyList.INSTANCE;
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                rv.B("DiscoverTrendRankViewHolderV2 setRankListData error=" + e2);
                            }
                        }
                        hya.s0(observableListMultiTypeAdapter, list);
                        recyclerView.post(new ld2(i3, parcelable, recyclerView));
                    }
                    break;
                } else {
                    loadFailView.h();
                }
                return Unit.a;
            case 5:
                InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = (InteractNewAdAndSubUnlockDialog) obj4;
                FragmentActivity fragmentActivity2 = (FragmentActivity) obj3;
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                String str17 = (String) obj2;
                InteractPlayletEntity interactPlayletEntity = interactNewAdAndSubUnlockDialog.y().r;
                if (interactPlayletEntity != null) {
                    interactPlayletEntity.setVip_status(1);
                }
                InteractEntity interactEntity = interactNewAdAndSubUnlockDialog.y().s;
                String str18 = (interactEntity == null || (book_id = interactEntity.getBook_id()) == null) ? "" : book_id;
                InteractEntity interactEntity2 = interactNewAdAndSubUnlockDialog.y().s;
                String str19 = (interactEntity2 == null || (chapter_id = interactEntity2.getChapter_id()) == null) ? "" : chapter_id;
                InteractEntity interactEntity3 = interactNewAdAndSubUnlockDialog.y().s;
                t57.l(fragmentActivity2, "chap_play_scene", "player", str18, str19, interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null, PopPosition.IAA_SUB_PANEL.getValue(), str17, vipSkuDetail2 != null ? vipSkuDetail2.getSubSuccessPopup() : null, interactNewAdAndSubUnlockDialog.getChildFragmentManager(), new b15(interactNewAdAndSubUnlockDialog, i4));
                return Unit.a;
            case 6:
                InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = (InteractNewSubscribeUnlockDialog) obj4;
                FragmentActivity fragmentActivity3 = (FragmentActivity) obj3;
                VipSkuDetail vipSkuDetail3 = (VipSkuDetail) obj;
                String str20 = (String) obj2;
                InteractPlayletEntity interactPlayletEntity2 = interactNewSubscribeUnlockDialog.y().r;
                if (interactPlayletEntity2 != null) {
                    interactPlayletEntity2.setVip_status(1);
                }
                InteractEntity interactEntity4 = interactNewSubscribeUnlockDialog.y().s;
                String str21 = (interactEntity4 == null || (book_id2 = interactEntity4.getBook_id()) == null) ? "" : book_id2;
                InteractEntity interactEntity5 = interactNewSubscribeUnlockDialog.y().s;
                String str22 = (interactEntity5 == null || (chapter_id2 = interactEntity5.getChapter_id()) == null) ? "" : chapter_id2;
                InteractEntity interactEntity6 = interactNewSubscribeUnlockDialog.y().s;
                t57.l(fragmentActivity3, "chap_play_scene", "player", str21, str22, interactEntity6 != null ? Integer.valueOf(interactEntity6.getSerial_number()) : null, PopPosition.SUB_FAST_PAY.getValue(), str20, vipSkuDetail3 != null ? vipSkuDetail3.getSubSuccessPopup() : null, interactNewSubscribeUnlockDialog.getChildFragmentManager(), new s15(interactNewSubscribeUnlockDialog, i4));
                return Unit.a;
            case 7:
                InteractUnlockControlHelpView interactUnlockControlHelpView = (InteractUnlockControlHelpView) obj4;
                InteractEntity interactEntity7 = (InteractEntity) obj3;
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int i10 = InteractUnlockControlHelpView.j;
                if (iIntValue != 1 || zBooleanValue) {
                    InteractUnlockControlHelpView.f(interactUnlockControlHelpView, interactEntity7, 4);
                    return Unit.a;
                }
                interactUnlockControlHelpView.e(interactEntity7, true, false);
                return Unit.a;
            case 8:
                return NativePermissionModule.requestPermission$lambda$1$0((NativePermissionModule) obj4, (AppCompatActivity) obj3, (String) obj, (Function1) obj2);
            case 9:
                NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = (NewAdAndSubUnlockDialog) obj4;
                FragmentActivity fragmentActivity4 = (FragmentActivity) obj3;
                VipSkuDetail vipSkuDetail4 = (VipSkuDetail) obj;
                String str23 = (String) obj2;
                PlayletEntity playletEntity = newAdAndSubUnlockDialog.y().E;
                if (playletEntity != null) {
                    playletEntity.setVip_status(1);
                }
                EpisodeEntity episodeEntity4 = newAdAndSubUnlockDialog.y().F;
                String str24 = (episodeEntity4 == null || (book_id3 = episodeEntity4.getBook_id()) == null) ? "" : book_id3;
                EpisodeEntity episodeEntity5 = newAdAndSubUnlockDialog.y().F;
                String str25 = (episodeEntity5 == null || (chapter_id3 = episodeEntity5.getChapter_id()) == null) ? "" : chapter_id3;
                EpisodeEntity episodeEntity6 = newAdAndSubUnlockDialog.y().F;
                t57.l(fragmentActivity4, "chap_play_scene", "player", str24, str25, episodeEntity6 != null ? Integer.valueOf(episodeEntity6.getSerial_number()) : null, PopPosition.VIP_RETAIN.getValue(), str23, vipSkuDetail4 != null ? vipSkuDetail4.getSubSuccessPopup() : null, newAdAndSubUnlockDialog.getChildFragmentManager(), new y4(newAdAndSubUnlockDialog, 6));
                return Unit.a;
            case 10:
                return NewPlayerPanelView.b((NewPlayerPanelView) obj4, (Activity) obj3, (VipSkuDetail) obj, (String) obj2);
            case 11:
                NewRechargeDialog newRechargeDialog = (NewRechargeDialog) obj4;
                FragmentActivity fragmentActivity5 = (FragmentActivity) obj3;
                VipSkuDetail vipSkuDetail5 = (VipSkuDetail) obj;
                String str26 = (String) obj2;
                PlayletEntity playletEntity2 = newRechargeDialog.A().E;
                if (playletEntity2 != null) {
                    playletEntity2.setVip_status(1);
                }
                EpisodeEntity episodeEntity7 = newRechargeDialog.A().F;
                String str27 = (episodeEntity7 == null || (book_id4 = episodeEntity7.getBook_id()) == null) ? "" : book_id4;
                EpisodeEntity episodeEntity8 = newRechargeDialog.A().F;
                String str28 = (episodeEntity8 == null || (chapter_id4 = episodeEntity8.getChapter_id()) == null) ? "" : chapter_id4;
                EpisodeEntity episodeEntity9 = newRechargeDialog.A().F;
                t57.l(fragmentActivity5, "chap_play_scene", "player", str27, str28, episodeEntity9 != null ? Integer.valueOf(episodeEntity9.getSerial_number()) : null, PopPosition.VIP_RETAIN.getValue(), str26, vipSkuDetail5 != null ? vipSkuDetail5.getSubSuccessPopup() : null, ((AppCompatActivity) fragmentActivity5).getSupportFragmentManager(), new y4(newRechargeDialog, 7));
                return Unit.a;
            case 12:
                NewSubscribeUnlockDialog newSubscribeUnlockDialog = (NewSubscribeUnlockDialog) obj4;
                FragmentActivity fragmentActivity6 = (FragmentActivity) obj3;
                VipSkuDetail vipSkuDetail6 = (VipSkuDetail) obj;
                String str29 = (String) obj2;
                PlayletEntity playletEntity3 = newSubscribeUnlockDialog.y().E;
                if (playletEntity3 != null) {
                    playletEntity3.setVip_status(1);
                }
                EpisodeEntity episodeEntity10 = newSubscribeUnlockDialog.y().F;
                String str30 = (episodeEntity10 == null || (book_id5 = episodeEntity10.getBook_id()) == null) ? "" : book_id5;
                EpisodeEntity episodeEntity11 = newSubscribeUnlockDialog.y().F;
                String str31 = (episodeEntity11 == null || (chapter_id5 = episodeEntity11.getChapter_id()) == null) ? "" : chapter_id5;
                EpisodeEntity episodeEntity12 = newSubscribeUnlockDialog.y().F;
                t57.l(fragmentActivity6, "chap_play_scene", "player", str30, str31, episodeEntity12 != null ? Integer.valueOf(episodeEntity12.getSerial_number()) : null, PopPosition.VIP_RETAIN.getValue(), str29, vipSkuDetail6 != null ? vipSkuDetail6.getSubSuccessPopup() : null, newSubscribeUnlockDialog.getChildFragmentManager(), new y4(newSubscribeUnlockDialog, 8));
                return Unit.a;
            case 13:
                NovelCatalogDialog novelCatalogDialog = (NovelCatalogDialog) obj4;
                Context context2 = (Context) obj3;
                ((Integer) obj).getClass();
                BookCatalog bookCatalog2 = (BookCatalog) obj2;
                bookCatalog2.getClass();
                try {
                    Integer num = novelCatalogDialog.l;
                    CatalogOpenType catalogOpenType2 = CatalogOpenType.READ;
                    int value = catalogOpenType2.getValue();
                    if (num == null || num.intValue() != value) {
                        int i11 = NovelActivity.E;
                        String str32 = novelCatalogDialog.f817i;
                        String chapterId4 = bookCatalog2.getChapterId();
                        sf0 sf0VarA = novelCatalogDialog.A();
                        int i12 = sf0VarA != null ? sf0VarA.j : 0;
                        sf0 sf0VarA2 = novelCatalogDialog.A();
                        String str33 = (sf0VarA2 == null || (str6 = sf0VarA2.k) == null) ? "" : str6;
                        sf0 sf0VarA3 = novelCatalogDialog.A();
                        String str34 = (sf0VarA3 == null || (str5 = sf0VarA3.l) == null) ? "" : str5;
                        sf0 sf0VarA4 = novelCatalogDialog.A();
                        int i13 = sf0VarA4 != null ? sf0VarA4.p : -1;
                        sf0 sf0VarA5 = novelCatalogDialog.A();
                        int i14 = sf0VarA5 != null ? sf0VarA5.q : -1;
                        sf0 sf0VarA6 = novelCatalogDialog.A();
                        String str35 = (sf0VarA6 == null || (str4 = sf0VarA6.r) == null) ? "" : str4;
                        sf0 sf0VarA7 = novelCatalogDialog.A();
                        mf9.k(context2, "story_detail", str32, chapterId4, i12, str33, str34, i13, i14, str35, true, sf0VarA7 != null ? sf0VarA7.n : false);
                    } else if (!Intrinsics.b(bookCatalog2.getChapterId(), novelCatalogDialog.j)) {
                        com.crazymaple.reelshort.novel.read.activity.c cVar5 = (com.crazymaple.reelshort.novel.read.activity.c) novelCatalogDialog.q.getValue();
                        String chapterId5 = bookCatalog2.getChapterId();
                        if (chapterId5 == null) {
                            chapterId5 = "";
                        }
                        cVar5.J(chapterId5, new xt6(29));
                    }
                    novelCatalogDialog.dismissAllowingStateLoss();
                    com.newleaf.app.android.victor.report.kissreport.c cVar6 = lt8.a;
                    Integer num2 = novelCatalogDialog.l;
                    String str36 = (num2 != null && num2.intValue() == catalogOpenType2.getValue()) ? "chap_play_scene" : "main_scene";
                    Integer num3 = novelCatalogDialog.l;
                    String str37 = (num3 != null && num3.intValue() == catalogOpenType2.getValue()) ? "novel_reader" : "story_detail";
                    String str38 = novelCatalogDialog.f817i;
                    sf0 sf0VarA8 = novelCatalogDialog.A();
                    com.crazymaple.reelshort.novel.read.activity.c cVar7 = sf0VarA8 instanceof com.crazymaple.reelshort.novel.read.activity.c ? (com.crazymaple.reelshort.novel.read.activity.c) sf0VarA8 : null;
                    String strT2 = cVar7 != null ? cVar7.T() : "-1";
                    sf0 sf0VarA9 = novelCatalogDialog.A();
                    com.crazymaple.reelshort.novel.read.activity.c cVar8 = sf0VarA9 instanceof com.crazymaple.reelshort.novel.read.activity.c ? (com.crazymaple.reelshort.novel.read.activity.c) sf0VarA9 : null;
                    int iV = cVar8 != null ? cVar8.V() : -1;
                    int i15 = bookCatalog2.getLockStatus() == 2 ? 1 : 0;
                    sf0 sf0VarA10 = novelCatalogDialog.A();
                    String strC = sf0VarA10 != null ? sf0VarA10.C() : "";
                    Integer num4 = novelCatalogDialog.l;
                    com.newleaf.app.android.victor.report.kissreport.c.J0(cVar6, str36, str37, "chap_click", str38, strT2, iV, i15, strC, (num4 == null || num4.intValue() != catalogOpenType2.getValue()) ? "novel_detail_chap_list" : "novel_reader", Integer.valueOf(bookCatalog2.getSequence()), 0, null, 0, null, 0, 31744);
                    break;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                return Unit.a;
            case 14:
                StoreOldFragment storeOldFragment = (StoreOldFragment) obj4;
                FragmentActivity fragmentActivity7 = (FragmentActivity) obj3;
                int iIntValue2 = ((Integer) obj).intValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                if (iIntValue2 == 1) {
                    storeOldFragment.w(zBooleanValue2);
                } else {
                    storeOldFragment.w(true);
                }
                if (storeOldFragment.g == 102) {
                    if (iIntValue2 == 1) {
                        intent = new Intent();
                        intent.putExtra("isLoginNewUser", zBooleanValue2);
                    }
                    fragmentActivity7.setResult(103, intent);
                    fragmentActivity7.finish();
                } else {
                    g gVar = g.a;
                    if (k.k.n(g.c0())) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG).post("top_up");
                    }
                }
                return Unit.a;
            case 15:
                SubscribeVipDialog subscribeVipDialog = (SubscribeVipDialog) obj4;
                FragmentActivity fragmentActivity8 = (FragmentActivity) obj3;
                VipSkuDetail vipSkuDetail7 = (VipSkuDetail) obj;
                String str39 = (String) obj2;
                subscribeVipDialog.m = true;
                ReportBean reportBean = subscribeVipDialog.o;
                String sceneName = reportBean != null ? reportBean.getSceneName() : null;
                ReportBean reportBean2 = subscribeVipDialog.o;
                String pageName = reportBean2 != null ? reportBean2.getPageName() : null;
                h hVar = subscribeVipDialog.r;
                String book_id6 = (hVar == null || (episodeEntity3 = hVar.F) == null) ? null : episodeEntity3.getBook_id();
                h hVar2 = subscribeVipDialog.r;
                String chapter_id6 = (hVar2 == null || (episodeEntity2 = hVar2.F) == null) ? null : episodeEntity2.getChapter_id();
                h hVar3 = subscribeVipDialog.r;
                t57.l(fragmentActivity8, sceneName, pageName, book_id6, chapter_id6, (hVar3 == null || (episodeEntity = hVar3.F) == null) ? null : Integer.valueOf(episodeEntity.getSerial_number()), PopPosition.VIP_RETAIN.getValue(), str39, vipSkuDetail7 != null ? vipSkuDetail7.getSubSuccessPopup() : null, subscribeVipDialog.getChildFragmentManager(), new t0a(subscribeVipDialog, i4));
                return Unit.a;
            case 16:
                ((Boolean) obj2).booleanValue();
                int i16 = UnlockControlHelpView.q;
                ((UnlockControlHelpView) obj4).z((EpisodeEntity) obj3, false);
                return Unit.a;
            case 17:
                SkuDetail skuDetail = (SkuDetail) obj4;
                Pair pair = (Pair) obj3;
                ImageView imageView = (ImageView) obj;
                Integer num5 = (Integer) obj2;
                int iIntValue3 = num5.intValue();
                imageView.getClass();
                String product_image = skuDetail.getProduct_image();
                if (product_image == null || product_image.length() == 0) {
                    imageView.setImageResource(iIntValue3);
                } else {
                    Set set = x94.a;
                    x94.g(skuDetail.getProduct_image(), imageView, num5, null, null, pair, false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(56.0f)), null, null, 6, null), 4056);
                }
                return Unit.a;
            case 18:
                e5b e5bVar = (e5b) obj4;
                HallBookBean hallBookBean = (HallBookBean) obj3;
                SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) obj;
                Integer num6 = (Integer) obj2;
                num6.getClass();
                seriesCombineBookInfo.getClass();
                SeriesCombineInfo playList = hallBookBean.getPlayList();
                if (playList != null && (id = playList.getId()) != null) {
                    string = StringsKt.x0(id).toString();
                }
                String str40 = string == null ? "" : string;
                if (str40.length() > 0) {
                    SeriesCombineInfo playList2 = hallBookBean.getPlayList();
                    ql4.K("book_card_click", 4, 0, 0, 10018, "for_you", str40, playList2 != null ? playList2.getAuditStatus() : -1, "main_play_scene", EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE, null);
                }
                jw3 jw3Var = e5bVar.z;
                if (jw3Var != null) {
                    jw3Var.invoke(seriesCombineBookInfo, num6);
                }
                return Unit.a;
            case 19:
                Integer num7 = (Integer) obj4;
                Integer num8 = (Integer) obj3;
                Context context3 = (Context) obj;
                gr3 gr3Var = (gr3) obj2;
                context3.getClass();
                gr3Var.getClass();
                num7.getClass();
                return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k(context3, gr3Var, num7.intValue(), (int) ((num8 != null ? num8.intValue() : 0) * context3.getResources().getDisplayMetrics().density));
            case 20:
                ((Integer) obj2).getClass();
                a.l((bm6) obj4, (Function1) obj3, (al1) obj, 1);
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                i.i((r) obj4, (bm6) obj3, (al1) obj, 1);
                return Unit.a;
            case 22:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a.c.a((j) obj4, (Function0) obj3, (vc7) obj, (vc7) obj2);
            case 23:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.b.a((Function0) obj4, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.c) obj3, (vc7) obj, (vc7) obj2);
            default:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j.g.a((Function0) obj4, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j) obj3, (vc7) obj, (vc7) obj2);
        }
    }

    public /* synthetic */ ee1(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ee1(Object obj, Object obj2, int i2, int i3) {
        this.a = i3;
        this.b = obj;
        this.c = obj2;
    }
}
