package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.q;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.crazymaple.reelshort.novel.manager.ThemeColor;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.protobuf.Internal;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.moloco.sdk.Init$SDKInitResponse$SupportedNetworks;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ilrd.m;
import com.moloco.sdk.internal.ilrd.provider.f;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.SplashFragment;
import com.newleaf.app.android.victor.actor.ActorDetailActivity;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.HistoryVotedItem;
import com.newleaf.app.android.victor.common.vote.VoteEpisodeItem;
import com.newleaf.app.android.victor.common.vote.v2.VoteCurrentRankingFragment;
import com.newleaf.app.android.victor.common.vote.v2.VoteHistoryFragment;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog;
import com.newleaf.app.android.victor.common.vote.v2.c;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.player.ad.d;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.AdStrategyReportInfo;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import net.VictorApiUtils$addCollectBook$job$3;
import net.VictorApiUtils$addCollectBook$job$4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ft6 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ft6(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final Object a() {
        VoteEpisodeItem voteEpisodeItem = (VoteEpisodeItem) this.b;
        mg5 mg5Var = (mg5) this.c;
        VotePreviousWinsRankingDialog votePreviousWinsRankingDialog = (VotePreviousWinsRankingDialog) this.d;
        String book_id = voteEpisodeItem.getBook_id();
        if (book_id != null) {
            Context context = mg5Var.r.getContext();
            context.getClass();
            int book_type = voteEpisodeItem.getBook_type();
            Arguments arguments = ((c) votePreviousWinsRankingDialog.g.getValue()).f1943i;
            a.f(context, book_id, book_type, null, null, lt8.a.a, false, (arguments == null || !arguments.getIsHall()) ? 95202 : 95204, "", voteEpisodeItem.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
        }
        return Unit.a;
    }

    private final Object b() {
        String bookId;
        String chapId;
        Integer chapOrderId;
        VipSkuDetail vipSkuDetail = (VipSkuDetail) this.b;
        WebFragment2 webFragment2 = (WebFragment2) this.c;
        WebProtocol webProtocol = (WebProtocol) this.d;
        if ((vipSkuDetail != null ? vipSkuDetail.getVip_type() : 0) > 0) {
            ix1 ix1Var = lt8.a.f2314i;
            WebPageParams webPageParams = webFragment2.l;
            Integer numValueOf = null;
            if (webPageParams == null || (bookId = webPageParams.getBookId()) == null) {
                bookId = ix1Var != null ? ix1Var.a : null;
            }
            WebPageParams webPageParams2 = webFragment2.l;
            if (webPageParams2 == null || (chapId = webPageParams2.getChapId()) == null) {
                chapId = ix1Var != null ? ix1Var.b : null;
            }
            WebPageParams webPageParams3 = webFragment2.l;
            if (webPageParams3 != null && (chapOrderId = webPageParams3.getChapOrderId()) != null) {
                numValueOf = chapOrderId;
            } else if (ix1Var != null) {
                numValueOf = Integer.valueOf(ix1Var.c);
            }
            WebFragment2.v(webFragment2, bookId, chapId, numValueOf);
        }
        String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), new rc8("23"), 6, null));
        json.getClass();
        EarnRewardWebView earnRewardWebView = webFragment2.g;
        if (earnRewardWebView != null) {
            earnRewardWebView.a(json);
        }
        return Unit.a;
    }

    private final Object c() {
        avb avbVar = (avb) this.b;
        UUID uuid = (UUID) this.c;
        androidx.work.a aVar = (androidx.work.a) this.d;
        avbVar.getClass();
        String string = uuid.toString();
        vy5 vy5VarC = vy5.c();
        uuid.toString();
        Objects.toString(aVar);
        vy5VarC.getClass();
        WorkDatabase workDatabase = avbVar.a;
        workDatabase.beginTransaction();
        try {
            evb evbVarH = ((jvb) workDatabase.workSpecDao()).h(string);
            if (evbVarH == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (evbVarH.b == WorkInfo$State.RUNNING) {
                yub yubVar = new yub(string, aVar);
                pq pqVar = (pq) workDatabase.workProgressDao();
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) pqVar.a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                workDatabase_Impl.beginTransaction();
                try {
                    ((r48) pqVar.b).e(yubVar);
                    workDatabase_Impl.setTransactionSuccessful();
                    workDatabase_Impl.endTransaction();
                } catch (Throwable th) {
                    workDatabase_Impl.endTransaction();
                    throw th;
                }
            } else {
                vy5.c().getClass();
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            return null;
        } catch (Throwable th2) {
            try {
                vy5.c().b(avb.c, "Error updating Worker progress", th2);
                throw th2;
            } catch (Throwable th3) {
                workDatabase.endTransaction();
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0478  */
    /* JADX WARN: Code duplicated, block: B:256:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:258:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:292:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:301:0x0914  */
    /* JADX WARN: Code duplicated, block: B:304:0x091c  */
    /* JADX WARN: Code duplicated, block: B:307:0x0922  */
    /* JADX WARN: Code duplicated, block: B:310:0x093e  */
    /* JADX WARN: Code duplicated, block: B:311:0x0944  */
    /* JADX WARN: Code duplicated, block: B:314:0x0952  */
    /* JADX WARN: Code duplicated, block: B:315:0x0959  */
    /* JADX WARN: Code duplicated, block: B:317:0x095d  */
    /* JADX WARN: Code duplicated, block: B:318:0x0964  */
    /* JADX WARN: Code duplicated, block: B:321:0x0970  */
    /* JADX WARN: Code duplicated, block: B:322:0x0975  */
    /* JADX WARN: Code duplicated, block: B:324:0x0978  */
    /* JADX WARN: Code duplicated, block: B:326:0x097e  */
    /* JADX WARN: Code duplicated, block: B:328:0x098f  */
    /* JADX WARN: Code duplicated, block: B:331:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:332:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:334:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:335:0x09be  */
    /* JADX WARN: Code duplicated, block: B:338:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:341:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:343:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:377:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:380:0x0ae3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:381:0x0ae5 A[Catch: Exception -> 0x0aea, TryCatch #0 {Exception -> 0x0aea, blocks: (B:378:0x0adf, B:381:0x0ae5, B:385:0x0aed, B:387:0x0af1, B:388:0x0af6, B:390:0x0afc), top: B:465:0x0adf }] */
    /* JADX WARN: Code duplicated, block: B:384:0x0aec  */
    /* JADX WARN: Code duplicated, block: B:387:0x0af1 A[Catch: Exception -> 0x0aea, TryCatch #0 {Exception -> 0x0aea, blocks: (B:378:0x0adf, B:381:0x0ae5, B:385:0x0aed, B:387:0x0af1, B:388:0x0af6, B:390:0x0afc), top: B:465:0x0adf }] */
    /* JADX WARN: Code duplicated, block: B:390:0x0afc A[Catch: Exception -> 0x0aea, TRY_LEAVE, TryCatch #0 {Exception -> 0x0aea, blocks: (B:378:0x0adf, B:381:0x0ae5, B:385:0x0aed, B:387:0x0af1, B:388:0x0af6, B:390:0x0afc), top: B:465:0x0adf }] */
    /* JADX WARN: Code duplicated, block: B:395:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:396:0x0b25  */
    /* JADX WARN: Code duplicated, block: B:398:0x0b29  */
    /* JADX WARN: Code duplicated, block: B:399:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:402:0x0b4a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:407:0x0b8b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int show_skip_btn_sec;
        int skip_wait_sec;
        int i2;
        int i3;
        zu6 zu6Var;
        NativeAdView nativeAdView;
        String responseId;
        String mediationAdapterClassName;
        Function0 function0;
        ab6 ab6Var;
        bt1 bt1Var;
        ViewGroup viewGroup;
        ViewParent parent;
        int show_skip_btn_sec2;
        int skip_wait_sec2;
        zu6 zu6Var2;
        ViewGroup viewGroup2;
        boolean z;
        String responseId2;
        String adapterClassName;
        Function0 function1;
        ab6 ab6Var2;
        bt1 bt1Var2;
        EpisodeEntity episodeEntityK;
        String nativeAdId;
        kbb kbbVar;
        zu6 zu6Var3;
        int i4;
        String str;
        NativeAdBinder nativeAdBinder;
        boolean z2;
        Object obj;
        CmsAd cmsAd;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        String book_id;
        String book_id2;
        AdStrategyReportInfo ad_strategy_report_info;
        PlayletEntity playletEntity;
        String url;
        BaseVideoCardView baseVideoCardView;
        String actor_id;
        String chapter_id;
        String bookId;
        BookMarkInfo book_mark;
        numValueOf = null;
        Integer numValueOf = null;
        String str2 = "";
        final int i5 = 0;
        switch (this.a) {
            case 0:
                MyListEditView myListEditView = (MyListEditView) this.b;
                LibraryBookBean libraryBookBean = (LibraryBookBean) this.c;
                kb5 kb5Var = (kb5) this.d;
                ImageView imageView = kb5Var.s;
                imageView.getClass();
                View view = kb5Var.t;
                view.getClass();
                MyListEditView.q(myListEditView, libraryBookBean, imageView, view);
                return Unit.a;
            case 1:
                y85 y85Var = (y85) this.b;
                oba obaVar = (oba) this.c;
                t17 t17Var = (t17) this.d;
                int i6 = FilterTagBookActivity.H;
                Context context = y85Var.q.getContext();
                context.getClass();
                String str3 = obaVar.a;
                Lazy lazy = qy9.a;
                String str4 = obaVar.b;
                ForYouChannelInfo forYouChannelInfo = t17Var.b.f2050i;
                q57.g(context, "for_you", str3, 10009, 4, forYouChannelInfo != null ? forYouChannelInfo.getTabId() : -1, "foryou_new", str4, obaVar.c, Integer.valueOf(obaVar.d + 1), null, null, null, null, Integer.valueOf(obaVar.e), null, 48128);
                return Unit.a;
            case 2:
                NewMyListEditView newMyListEditView = (NewMyListEditView) this.b;
                LibraryBookBean libraryBookBean2 = (LibraryBookBean) this.c;
                BookCoverView bookCoverView = ((nb5) this.d).q;
                bookCoverView.getClass();
                e eVar = newMyListEditView.viewModel;
                if (eVar != null) {
                    ArrayList arrayList = eVar.f2124h;
                    libraryBookBean2.setCheck(!libraryBookBean2.isCheck());
                    if (libraryBookBean2.isCheck()) {
                        if (!arrayList.contains(libraryBookBean2)) {
                            arrayList.add(libraryBookBean2);
                        }
                    } else if (arrayList.contains(libraryBookBean2)) {
                        arrayList.remove(libraryBookBean2);
                    }
                    bookCoverView.x(true, libraryBookBean2.isCheck());
                    eVar.z = eVar.x > 0 && arrayList.size() == eVar.x;
                    newMyListEditView.s();
                }
                return Unit.a;
            case 3:
                zb7 zb7Var = (zb7) this.b;
                com.crazymaple.apm.runtime.internal.a aVar = (com.crazymaple.apm.runtime.internal.a) this.c;
                ClientAPMConfig clientAPMConfig = (ClientAPMConfig) this.d;
                if (fi4.g == zb7Var) {
                    aVar.a(clientAPMConfig);
                }
                return Unit.a;
            case 4:
                nr7 nr7Var = (nr7) this.b;
                nr7Var.a.invoke((HallBookBean) this.c, Integer.valueOf(nr7Var.getPosition((QuickMultiTypeViewHolder2.Holder) this.d)));
                return Unit.a;
            case 5:
                pr7 pr7Var = (pr7) this.b;
                fc5 fc5Var = (fc5) this.c;
                or7 or7Var = (or7) this.d;
                String string = StringsKt.x0(or7Var.a).toString();
                if (string.length() != 0) {
                    boolean z3 = or7Var.k;
                    boolean z4 = !z3;
                    or7Var.k = z4;
                    long j = or7Var.j;
                    if (j < 0) {
                        j = 0;
                    }
                    if (z3) {
                        j = j == 0 ? 0L : j - 1;
                    } else if (j != Long.MAX_VALUE) {
                        j++;
                    }
                    or7Var.j = j;
                    fc5Var.x.setText(mq5.R(j));
                    fc5Var.r.setTag(Boolean.valueOf(z4));
                    pr7Var.b(fc5Var, z4, true);
                    net.a.c(fc5Var.j, new ve1(z4, string, pr7Var, 7));
                }
                return Unit.a;
            case 6:
                ((com.newleaf.app.android.victor.player.statistics.e) this.b).v((ss7) this.c, (Function0) this.d);
                return Unit.a;
            case 7:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.b;
                EpisodeEntity episodeEntity = (EpisodeEntity) this.c;
                AppCompatActivity appCompatActivity = (AppCompatActivity) this.d;
                int i7 = PlayerContainerView2.m0;
                playerContainerView2.Y();
                playerContainerView2.R.hide();
                com.newleaf.app.android.victor.player.ad.e eVarW = playerContainerView2.getMViewModel().W();
                tv7 tv7Var = new tv7(playerContainerView2, 18);
                final tv7 tv7Var2 = new tv7(playerContainerView2, 19);
                tv7 tv7Var3 = new tv7(playerContainerView2, 20);
                eVarW.getClass();
                episodeEntity.getClass();
                eVarW.f = tv7Var3;
                int viewType = episodeEntity.getViewType();
                if (viewType == 1) {
                    com.newleaf.app.android.victor.player.ad.c cVarI = eVarW.i();
                    cVarI.getClass();
                    h hVar = cVarI.a;
                    AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                    if (!com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
                        zu6 zu6Var4 = (zu6) cVarI.d().get(episodeEntity.getNativeAdId());
                        Object obj2 = zu6Var4 != null ? zu6Var4.a : null;
                        NativeAd nativeAd = obj2 instanceof NativeAd ? (NativeAd) obj2 : null;
                        ResponseInfo responseInfo = nativeAd != null ? nativeAd.getResponseInfo() : null;
                        com.newleaf.app.android.victor.player.ad.c.i(cVarI, "show", episodeEntity.getNativeAdId(), hVar.K(), responseInfo != null ? responseInfo.getResponseId() : null, null, null, null, null, null, responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, 496);
                        if (((AdChapterFreeConfig) hVar.I().getValue()) != null) {
                            AdChapterFreeConfig adChapterFreeConfig = (AdChapterFreeConfig) hVar.I().getValue();
                            if (adChapterFreeConfig == null) {
                                cVarI.h("admob_ad_vip_config_null");
                            } else {
                                show_skip_btn_sec = adChapterFreeConfig.getShow_skip_btn_sec();
                                skip_wait_sec = adChapterFreeConfig.getSkip_wait_sec();
                                i2 = show_skip_btn_sec;
                                i3 = skip_wait_sec;
                                zu6Var = (zu6) cVarI.d().get(episodeEntity.getNativeAdId());
                                if (zu6Var != null) {
                                    nativeAdView = zu6Var.c;
                                    cVarI.f2166i = tv7Var2;
                                    try {
                                        viewGroup = zu6Var.e;
                                        if (viewGroup != null) {
                                            if (nativeAdView != null) {
                                                parent = nativeAdView.getParent();
                                            } else {
                                                parent = null;
                                            }
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).removeView(nativeAdView);
                                            }
                                            if (viewGroup.getChildCount() <= 0) {
                                                viewGroup.addView(nativeAdView);
                                            }
                                        }
                                    } catch (Exception e) {
                                        yz0.n(e, "showAd: ", "NativeAdManager");
                                    }
                                    episodeEntity.setShowAd(true);
                                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                                    ref$IntRef.element = i2 + i3;
                                    String nativeAdId2 = episodeEntity.getNativeAdId();
                                    EpisodeEntity episodeEntityK2 = hVar.K();
                                    if (responseInfo != null) {
                                        responseId = responseInfo.getResponseId();
                                    } else {
                                        responseId = null;
                                    }
                                    if (responseInfo != null) {
                                        mediationAdapterClassName = responseInfo.getMediationAdapterClassName();
                                    } else {
                                        mediationAdapterClassName = null;
                                    }
                                    com.newleaf.app.android.victor.player.ad.c.i(cVarI, "start", nativeAdId2, episodeEntityK2, responseId, null, null, null, null, null, mediationAdapterClassName, 496);
                                    tv7Var.invoke();
                                    function0 = cVarI.m;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    cVarI.b(null);
                                    dv6 dv6Var = new dv6(ref$IntRef, i3, zu6Var, cVarI, episodeEntity, tv7Var2, responseInfo, nativeAd);
                                    cVarI.j = episodeEntity.getNativeAdId();
                                    cVarI.k = dv6Var;
                                    ab6Var = ct1.a;
                                    if (ab6Var.B().containsKey(1000)) {
                                        Object obj3 = ab6Var.B().get(1000);
                                        obj3.getClass();
                                        bt1Var = (bt1) obj3;
                                    } else {
                                        bt1Var = new bt1(1000);
                                        ab6Var.B().put(1000, bt1Var);
                                    }
                                    bt1Var.b(appCompatActivity, 0L, dv6Var);
                                }
                            }
                        } else {
                            AdChapterFreeConfig adChapterFreeConfig2 = (AdChapterFreeConfig) hVar.H().getValue();
                            if (adChapterFreeConfig2 == null) {
                                cVarI.h("admob_chapter_free_config_null");
                            } else {
                                show_skip_btn_sec = adChapterFreeConfig2.getShow_skip_btn_sec();
                                skip_wait_sec = adChapterFreeConfig2.getSkip_wait_sec();
                                i2 = show_skip_btn_sec;
                                i3 = skip_wait_sec;
                                zu6Var = (zu6) cVarI.d().get(episodeEntity.getNativeAdId());
                                if (zu6Var != null) {
                                    nativeAdView = zu6Var.c;
                                    cVarI.f2166i = tv7Var2;
                                    viewGroup = zu6Var.e;
                                    if (viewGroup != null) {
                                        if (nativeAdView != null) {
                                            parent = nativeAdView.getParent();
                                        } else {
                                            parent = null;
                                        }
                                        if (parent instanceof ViewGroup) {
                                            ((ViewGroup) parent).removeView(nativeAdView);
                                        }
                                        if (viewGroup.getChildCount() <= 0) {
                                            viewGroup.addView(nativeAdView);
                                        }
                                    }
                                    episodeEntity.setShowAd(true);
                                    Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                                    ref$IntRef2.element = i2 + i3;
                                    String nativeAdId3 = episodeEntity.getNativeAdId();
                                    EpisodeEntity episodeEntityK3 = hVar.K();
                                    if (responseInfo != null) {
                                        responseId = responseInfo.getResponseId();
                                    } else {
                                        responseId = null;
                                    }
                                    if (responseInfo != null) {
                                        mediationAdapterClassName = responseInfo.getMediationAdapterClassName();
                                    } else {
                                        mediationAdapterClassName = null;
                                    }
                                    com.newleaf.app.android.victor.player.ad.c.i(cVarI, "start", nativeAdId3, episodeEntityK3, responseId, null, null, null, null, null, mediationAdapterClassName, 496);
                                    tv7Var.invoke();
                                    function0 = cVarI.m;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    cVarI.b(null);
                                    dv6 dv6Var2 = new dv6(ref$IntRef2, i3, zu6Var, cVarI, episodeEntity, tv7Var2, responseInfo, nativeAd);
                                    cVarI.j = episodeEntity.getNativeAdId();
                                    cVarI.k = dv6Var2;
                                    ab6Var = ct1.a;
                                    if (ab6Var.B().containsKey(1000)) {
                                        bt1Var = new bt1(1000);
                                        ab6Var.B().put(1000, bt1Var);
                                    } else {
                                        Object obj4 = ab6Var.B().get(1000);
                                        obj4.getClass();
                                        bt1Var = (bt1) obj4;
                                    }
                                    bt1Var.b(appCompatActivity, 0L, dv6Var2);
                                }
                            }
                        }
                        break;
                    } else {
                        zu6 zu6Var5 = (zu6) cVarI.d().get(episodeEntity.getNativeAdId());
                        Object obj5 = zu6Var5 != null ? zu6Var5.a : null;
                        com.cms.ad.sdk.api.nativeAd.NativeAd nativeAd2 = obj5 instanceof com.cms.ad.sdk.api.nativeAd.NativeAd ? (com.cms.ad.sdk.api.nativeAd.NativeAd) obj5 : null;
                        com.cms.ad.sdk.api.ResponseInfo responseInfo2 = nativeAd2 != null ? nativeAd2.getResponseInfo() : null;
                        com.newleaf.app.android.victor.player.ad.c.i(cVarI, "show", episodeEntity.getNativeAdId(), hVar.K(), responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, responseInfo2 != null ? responseInfo2.getAdapterClassName() : null, 496);
                        if (((AdChapterFreeConfig) hVar.I().getValue()) != null) {
                            AdChapterFreeConfig adChapterFreeConfig3 = (AdChapterFreeConfig) hVar.I().getValue();
                            if (adChapterFreeConfig3 == null) {
                                cVarI.h("cms_ad_vip_config_null");
                            } else {
                                show_skip_btn_sec2 = adChapterFreeConfig3.getShow_skip_btn_sec();
                                skip_wait_sec2 = adChapterFreeConfig3.getSkip_wait_sec();
                                zu6Var2 = (zu6) cVarI.d().get(episodeEntity.getNativeAdId());
                                if (zu6Var2 != null) {
                                    cVarI.f2166i = tv7Var2;
                                    viewGroup2 = zu6Var2.e;
                                    if (viewGroup2 != null) {
                                        episodeEntityK = hVar.K();
                                        Context context2 = viewGroup2.getContext();
                                        context2.getClass();
                                        Object obj6 = zu6Var2.a;
                                        obj6.getClass();
                                        com.cms.ad.sdk.api.nativeAd.NativeAd nativeAd3 = (com.cms.ad.sdk.api.nativeAd.NativeAd) obj6;
                                        nativeAdId = episodeEntity.getNativeAdId();
                                        kbbVar = (kbb) z02.c(LayoutInflater.from((AppCompatActivity) context2), R.layout.view_native_ad_item_layout, null, false);
                                        zu6Var3 = (zu6) cVarI.d().get(nativeAdId);
                                        if (zu6Var3 != null || zu6Var3.e == null) {
                                            i4 = 8;
                                            str = nativeAdId;
                                            nativeAdBinder = null;
                                        } else {
                                            zu6Var3.b = kbbVar;
                                            zu6Var3.d = SystemClock.elapsedRealtime();
                                            ViewGroup viewGroup3 = zu6Var3.e;
                                            viewGroup3.getClass();
                                            kbbVar.getClass();
                                            viewGroup3.addView(kbbVar.d, 0);
                                            kbbVar.u.setText(nativeAd3.getTitle());
                                            TextView textView = kbbVar.r;
                                            textView.setText(nativeAd3.getBody());
                                            textView.setVisibility(nativeAd3.getBody() == null ? 4 : 0);
                                            AppCompatButton appCompatButton = kbbVar.s;
                                            appCompatButton.setText(nativeAd3.callToAction());
                                            appCompatButton.setVisibility(nativeAd3.callToAction() != null ? 0 : 4);
                                            ImageView imageView2 = kbbVar.q;
                                            imageView2.getClass();
                                            jr0.O(imageView2, z69.b(4.0f));
                                            com.cms.ad.sdk.api.nativeAd.NativeAd.Image icon = nativeAd3.getIcon();
                                            Drawable drawable = icon != null ? icon.getDrawable() : null;
                                            if (drawable != null) {
                                                imageView2.setImageDrawable(drawable);
                                            } else {
                                                String string2 = (icon == null || (url = icon.getUrl()) == null) ? null : StringsKt.x0(url).toString();
                                                if (string2 == null || string2.length() == 0 || string2.equalsIgnoreCase("null")) {
                                                    i4 = 8;
                                                    imageView2.setVisibility(8);
                                                } else {
                                                    wu8 wu8VarR = com.bumptech.glide.a.e(imageView2).r(string2);
                                                    wu8VarR.L(new o19(imageView2), null, wu8VarR, lu0.g);
                                                }
                                                NativeAdBinder nativeAdBinder2 = new NativeAdBinder();
                                                nativeAdBinder2.setTitleTextViewId(Integer.valueOf(R.id.ad_headline));
                                                nativeAdBinder2.setBodyTextViewId(Integer.valueOf(R.id.ad_body));
                                                nativeAdBinder2.setIconImageViewId(Integer.valueOf(R.id.ad_app_icon));
                                                nativeAdBinder2.setCallToActionButtonId(Integer.valueOf(R.id.ad_call_to_action));
                                                nativeAdBinder2.setMediaContainerViewGroupId(Integer.valueOf(R.id.layout_top));
                                                nativeAdBinder = nativeAdBinder2;
                                                str = nativeAdId;
                                            }
                                            i4 = 8;
                                            NativeAdBinder nativeAdBinder3 = new NativeAdBinder();
                                            nativeAdBinder3.setTitleTextViewId(Integer.valueOf(R.id.ad_headline));
                                            nativeAdBinder3.setBodyTextViewId(Integer.valueOf(R.id.ad_body));
                                            nativeAdBinder3.setIconImageViewId(Integer.valueOf(R.id.ad_app_icon));
                                            nativeAdBinder3.setCallToActionButtonId(Integer.valueOf(R.id.ad_call_to_action));
                                            nativeAdBinder3.setMediaContainerViewGroupId(Integer.valueOf(R.id.layout_top));
                                            nativeAdBinder = nativeAdBinder3;
                                            str = nativeAdId;
                                        }
                                        if (((AdChapterFreeConfig) hVar.I().getValue()) != null || ((playletEntity = hVar.E) != null && playletEntity.getIs_paid() == 0)) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        LinearLayout linearLayout = kbbVar.w;
                                        linearLayout.getClass();
                                        if (z2) {
                                            i4 = 0;
                                        }
                                        linearLayout.setVisibility(i4);
                                        if (z2) {
                                            goa.n(new yu6(cVarI, str, 0), kbbVar.y);
                                            goa.n(new yu6(cVarI, str, 1), kbbVar.w);
                                        }
                                        obj = zu6Var2.a;
                                        if (obj instanceof CmsAd) {
                                            cmsAd = (CmsAd) obj;
                                        } else {
                                            cmsAd = null;
                                        }
                                        Context context3 = viewGroup2.getContext();
                                        context3.getClass();
                                        Activity activity = (Activity) context3;
                                        if (episodeEntityK != null) {
                                            adReportInfoConvertToAdReportInfo = episodeEntityK.convertToAdReportInfo();
                                        } else {
                                            adReportInfoConvertToAdReportInfo = null;
                                        }
                                        if (episodeEntityK != null) {
                                            book_id = episodeEntityK.getBook_id();
                                        } else {
                                            book_id = null;
                                        }
                                        ki kiVarE = hVar.W().e();
                                        if (episodeEntityK != null) {
                                            book_id2 = episodeEntityK.getBook_id();
                                        } else {
                                            book_id2 = null;
                                        }
                                        if (episodeEntityK != null) {
                                            ad_strategy_report_info = episodeEntityK.getAd_strategy_report_info();
                                        } else {
                                            ad_strategy_report_info = null;
                                        }
                                        com.newleaf.app.android.victor.ad.cmsAd.c.m(cmsAd, activity, viewGroup2, nativeAdBinder, adReportInfoConvertToAdReportInfo, null, book_id, kiVarE.c(book_id2, ad_strategy_report_info, null), 96);
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    episodeEntity.setShowAd(z);
                                    Ref$IntRef ref$IntRef3 = new Ref$IntRef();
                                    ref$IntRef3.element = show_skip_btn_sec2 + skip_wait_sec2;
                                    String nativeAdId4 = episodeEntity.getNativeAdId();
                                    EpisodeEntity episodeEntityK4 = hVar.K();
                                    if (responseInfo2 != null) {
                                        responseId2 = responseInfo2.getResponseId();
                                    } else {
                                        responseId2 = null;
                                    }
                                    if (responseInfo2 != null) {
                                        adapterClassName = responseInfo2.getAdapterClassName();
                                    } else {
                                        adapterClassName = null;
                                    }
                                    com.newleaf.app.android.victor.player.ad.c.i(cVarI, "start", nativeAdId4, episodeEntityK4, responseId2, null, null, null, null, null, adapterClassName, 496);
                                    tv7Var.invoke();
                                    function1 = cVarI.m;
                                    if (function1 != null) {
                                        function1.invoke();
                                    }
                                    cVarI.b(null);
                                    dv6 dv6Var3 = new dv6(ref$IntRef3, skip_wait_sec2, zu6Var2, cVarI, episodeEntity, tv7Var2, responseInfo2);
                                    cVarI.j = episodeEntity.getNativeAdId();
                                    cVarI.k = dv6Var3;
                                    ab6Var2 = ct1.a;
                                    if (ab6Var2.B().containsKey(1000)) {
                                        Object obj7 = ab6Var2.B().get(1000);
                                        obj7.getClass();
                                        bt1Var2 = (bt1) obj7;
                                    } else {
                                        bt1Var2 = new bt1(1000);
                                        ab6Var2.B().put(1000, bt1Var2);
                                    }
                                    bt1Var2.b(appCompatActivity, 0L, dv6Var3);
                                }
                            }
                        } else {
                            AdChapterFreeConfig adChapterFreeConfig4 = (AdChapterFreeConfig) hVar.H().getValue();
                            if (adChapterFreeConfig4 == null) {
                                cVarI.h("cms_chapter_free_config_null");
                            } else {
                                show_skip_btn_sec2 = adChapterFreeConfig4.getShow_skip_btn_sec();
                                skip_wait_sec2 = adChapterFreeConfig4.getSkip_wait_sec();
                                zu6Var2 = (zu6) cVarI.d().get(episodeEntity.getNativeAdId());
                                if (zu6Var2 != null) {
                                    cVarI.f2166i = tv7Var2;
                                    viewGroup2 = zu6Var2.e;
                                    if (viewGroup2 != null) {
                                        episodeEntityK = hVar.K();
                                        Context context4 = viewGroup2.getContext();
                                        context4.getClass();
                                        Object obj8 = zu6Var2.a;
                                        obj8.getClass();
                                        com.cms.ad.sdk.api.nativeAd.NativeAd nativeAd4 = (com.cms.ad.sdk.api.nativeAd.NativeAd) obj8;
                                        nativeAdId = episodeEntity.getNativeAdId();
                                        kbbVar = (kbb) z02.c(LayoutInflater.from((AppCompatActivity) context4), R.layout.view_native_ad_item_layout, null, false);
                                        zu6Var3 = (zu6) cVarI.d().get(nativeAdId);
                                        if (zu6Var3 != null) {
                                            i4 = 8;
                                            str = nativeAdId;
                                            nativeAdBinder = null;
                                        } else {
                                            i4 = 8;
                                            str = nativeAdId;
                                            nativeAdBinder = null;
                                        }
                                        if (((AdChapterFreeConfig) hVar.I().getValue()) != null) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        LinearLayout linearLayout2 = kbbVar.w;
                                        linearLayout2.getClass();
                                        if (z2) {
                                            i4 = 0;
                                        }
                                        linearLayout2.setVisibility(i4);
                                        if (z2) {
                                            goa.n(new yu6(cVarI, str, 0), kbbVar.y);
                                            goa.n(new yu6(cVarI, str, 1), kbbVar.w);
                                        }
                                        obj = zu6Var2.a;
                                        if (obj instanceof CmsAd) {
                                            cmsAd = (CmsAd) obj;
                                        } else {
                                            cmsAd = null;
                                        }
                                        Context context5 = viewGroup2.getContext();
                                        context5.getClass();
                                        Activity activity2 = (Activity) context5;
                                        if (episodeEntityK != null) {
                                            adReportInfoConvertToAdReportInfo = episodeEntityK.convertToAdReportInfo();
                                        } else {
                                            adReportInfoConvertToAdReportInfo = null;
                                        }
                                        if (episodeEntityK != null) {
                                            book_id = episodeEntityK.getBook_id();
                                        } else {
                                            book_id = null;
                                        }
                                        ki kiVarE2 = hVar.W().e();
                                        if (episodeEntityK != null) {
                                            book_id2 = episodeEntityK.getBook_id();
                                        } else {
                                            book_id2 = null;
                                        }
                                        if (episodeEntityK != null) {
                                            ad_strategy_report_info = episodeEntityK.getAd_strategy_report_info();
                                        } else {
                                            ad_strategy_report_info = null;
                                        }
                                        com.newleaf.app.android.victor.ad.cmsAd.c.m(cmsAd, activity2, viewGroup2, nativeAdBinder, adReportInfoConvertToAdReportInfo, null, book_id, kiVarE2.c(book_id2, ad_strategy_report_info, null), 96);
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    episodeEntity.setShowAd(z);
                                    Ref$IntRef ref$IntRef4 = new Ref$IntRef();
                                    ref$IntRef4.element = show_skip_btn_sec2 + skip_wait_sec2;
                                    String nativeAdId5 = episodeEntity.getNativeAdId();
                                    EpisodeEntity episodeEntityK5 = hVar.K();
                                    if (responseInfo2 != null) {
                                        responseId2 = responseInfo2.getResponseId();
                                    } else {
                                        responseId2 = null;
                                    }
                                    if (responseInfo2 != null) {
                                        adapterClassName = responseInfo2.getAdapterClassName();
                                    } else {
                                        adapterClassName = null;
                                    }
                                    com.newleaf.app.android.victor.player.ad.c.i(cVarI, "start", nativeAdId5, episodeEntityK5, responseId2, null, null, null, null, null, adapterClassName, 496);
                                    tv7Var.invoke();
                                    function1 = cVarI.m;
                                    if (function1 != null) {
                                        function1.invoke();
                                    }
                                    cVarI.b(null);
                                    dv6 dv6Var4 = new dv6(ref$IntRef4, skip_wait_sec2, zu6Var2, cVarI, episodeEntity, tv7Var2, responseInfo2);
                                    cVarI.j = episodeEntity.getNativeAdId();
                                    cVarI.k = dv6Var4;
                                    ab6Var2 = ct1.a;
                                    if (ab6Var2.B().containsKey(1000)) {
                                        bt1Var2 = new bt1(1000);
                                        ab6Var2.B().put(1000, bt1Var2);
                                    } else {
                                        Object obj9 = ab6Var2.B().get(1000);
                                        obj9.getClass();
                                        bt1Var2 = (bt1) obj9;
                                    }
                                    bt1Var2.b(appCompatActivity, 0L, dv6Var4);
                                }
                            }
                        }
                    }
                } else if (viewType == 2) {
                    final d dVarJ = eVarW.j();
                    dVarJ.getClass();
                    u3b u3bVar = (u3b) dVarJ.p().get(episodeEntity.getNativeAdId());
                    if (u3bVar != null && (baseVideoCardView = u3bVar.f) != null) {
                        episodeEntity.setShowAd(true);
                        dVarJ.m = true;
                        EpisodeEntity episodeEntity2 = dVarJ.a.W().d;
                        dVarJ.x(episodeEntity2 != null ? episodeEntity2.getChapter_id() : null);
                        baseVideoCardView.setOnCompleted(new Function0() { // from class: s3b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i8 = i5;
                                tv7 tv7Var4 = tv7Var2;
                                d dVar = dVarJ;
                                switch (i8) {
                                    case 0:
                                        dVar.m = false;
                                        tv7Var4.invoke();
                                        break;
                                    default:
                                        dVar.m = false;
                                        tv7Var4.invoke();
                                        uv7 uv7Var = dVar.k;
                                        if (uv7Var != null) {
                                            uv7Var.invoke(Boolean.FALSE);
                                        }
                                        rea.g(R.string.multi_fullcard_load_failed_toast);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        final char c = 1 == true ? 1 : 0;
                        baseVideoCardView.setOnError(new Function0() { // from class: s3b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i8 = c;
                                tv7 tv7Var4 = tv7Var2;
                                d dVar = dVarJ;
                                switch (i8) {
                                    case 0:
                                        dVar.m = false;
                                        tv7Var4.invoke();
                                        break;
                                    default:
                                        dVar.m = false;
                                        tv7Var4.invoke();
                                        uv7 uv7Var = dVar.k;
                                        if (uv7Var != null) {
                                            uv7Var.invoke(Boolean.FALSE);
                                        }
                                        rea.g(R.string.multi_fullcard_load_failed_toast);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        tv7Var.invoke();
                        baseVideoCardView.o();
                    }
                }
                return Unit.a;
            case 8:
                return PlayerRecommendVideoCardView.v((HallBookBean) this.b, (AppCompatActivity) this.c, (PlayerRecommendVideoCardView) this.d);
            case 9:
                return PlayerRecommendVideoCardView.w((PlayerRecommendVideoCardView) this.b, (HallBookBean) this.c, (TagBean) this.d);
            case 10:
                wc5 wc5Var = (wc5) this.b;
                p08 p08Var = (p08) this.c;
                Cast cast = (Cast) this.d;
                int i8 = ActorDetailActivity.E;
                Context context6 = wc5Var.d.getContext();
                context6.getClass();
                g gVar = p08Var.b;
                String str5 = gVar.o;
                if (str5 == null) {
                    str5 = "";
                }
                String actor_id2 = cast.getActor_id();
                h36.p(context6, str5, actor_id2 != null ? actor_id2 : "", gVar.r, 40);
                return Unit.a;
            case 11:
                p08 p08Var2 = (p08) this.b;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.c;
                k49 k49Var = (k49) this.d;
                p08Var2.c();
                View view2 = ((rd5) holder.getDataBinding()).d;
                view2.getClass();
                p08Var2.b(view2, k49Var.g);
                return Unit.a;
            case 12:
                uc5 uc5Var = (uc5) this.b;
                u08 u08Var = (u08) this.c;
                Cast cast2 = (Cast) this.d;
                int i9 = ActorDetailActivity.E;
                Context context7 = uc5Var.d.getContext();
                context7.getClass();
                g gVar2 = u08Var.b;
                String str6 = gVar2.o;
                if (str6 == null) {
                    str6 = "";
                }
                String actor_id3 = cast2.getActor_id();
                h36.p(context7, str6, actor_id3 != null ? actor_id3 : "", gVar2.r, 40);
                return Unit.a;
            case 13:
                u08 u08Var2 = (u08) this.b;
                QuickMultiTypeViewHolder2.Holder holder2 = (QuickMultiTypeViewHolder2.Holder) this.c;
                k49 k49Var2 = (k49) this.d;
                g gVar3 = u08Var2.b;
                sp4 sp4Var = gVar3.q;
                BaseEpisodeEntity curBaseEpisodeEntity = sp4Var != null ? sp4Var.getCurEpisodeEntity() : null;
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String str7 = gVar3.n;
                int i10 = gVar3.f2056i;
                sp4 sp4Var2 = gVar3.q;
                com.newleaf.app.android.victor.report.kissreport.c.S(cVar, str7, "view_all_click", (sp4Var2 == null || (bookId = sp4Var2.getBookId()) == null) ? "" : bookId, (curBaseEpisodeEntity == null || (chapter_id = curBaseEpisodeEntity.getChapter_id()) == null) ? "" : chapter_id, Integer.valueOf(curBaseEpisodeEntity != null ? curBaseEpisodeEntity.getSerial_number() : 0), i10, 64);
                int i11 = ActorDetailActivity.E;
                Context context8 = ((qd5) holder2.getDataBinding()).d.getContext();
                context8.getClass();
                String str8 = gVar3.o;
                if (str8 == null) {
                    str8 = "";
                }
                Cast cast3 = k49Var2.g;
                if (cast3 != null && (actor_id = cast3.getActor_id()) != null) {
                    str2 = actor_id;
                }
                h36.p(context8, str8, str2, gVar3.r, 40);
                return Unit.a;
            case 14:
                z08 z08Var = (z08) this.b;
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) this.c;
                QuickMultiTypeViewHolder2.Holder holder3 = (QuickMultiTypeViewHolder2.Holder) this.d;
                u44 u44Var = z08Var.b;
                if (u44Var != null) {
                    u44Var.invoke(bookDetailSeriesItem, Integer.valueOf(z08Var.getPosition(holder3)), 50008);
                }
                return Unit.a;
            case 15:
                ThemeColor themeColor = (ThemeColor) this.b;
                ReadSettingDialog readSettingDialog = (ReadSettingDialog) this.c;
                cl2 cl2Var = (cl2) this.d;
                ThemeColor themeColor2 = readSettingDialog.f821i;
                if (themeColor2 == null || themeColor.getId() != themeColor2.getId()) {
                    ThemeColor themeColor3 = readSettingDialog.f821i;
                    if (themeColor3 != null) {
                        themeColor3.setSelected(false);
                    }
                    themeColor.setSelected(true);
                    readSettingDialog.f821i = themeColor;
                    q adapter = cl2Var.y.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                    List list = nba.a;
                    int id = themeColor.getId();
                    g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.h(id, "novel_theme_id");
                    ((com.crazymaple.reelshort.novel.read.activity.c) readSettingDialog.f820h.getValue()).Z.setValue(Integer.valueOf(themeColor.getId()));
                    readSettingDialog.y(themeColor);
                }
                return Unit.a;
            case 16:
                QuickMultiTypeViewHolder2.Holder holder4 = (QuickMultiTypeViewHolder2.Holder) this.b;
                ReportActivity reportActivity = (ReportActivity) this.c;
                ot8 ot8Var = (ot8) this.d;
                if (holder4.getBindingAdapterPosition() != -1) {
                    int i12 = ReportActivity.L;
                    ((fu8) reportActivity.D()).l(ot8Var);
                }
                return Unit.a;
            case 17:
                SearchActivity searchActivity = (SearchActivity) this.b;
                QuickMultiTypeViewHolder2.Holder holder5 = (QuickMultiTypeViewHolder2.Holder) this.c;
                BookDetailSeriesItem bookDetailSeriesItem2 = (BookDetailSeriesItem) this.d;
                int i13 = SearchActivity.J;
                ((ja) searchActivity.C()).q.clearFocus();
                int bindingAdapterPosition = holder5.getBindingAdapterPosition() + 1;
                if (bindingAdapterPosition < 1) {
                    bindingAdapterPosition = 1;
                }
                q bindingAdapter = holder5.getBindingAdapter();
                z79 z79Var = bindingAdapter instanceof z79 ? (z79) bindingAdapter : null;
                String strJ = ji1.j(z79Var != null ? z79Var.f4705i : 0, 12004, bindingAdapterPosition);
                String strB0 = te6.B0(bookDetailSeriesItem2);
                String str9 = strB0 == null ? "" : strB0;
                SearchViewModel searchViewModel = (SearchViewModel) searchActivity.D();
                SearchViewModel.SearchAction searchAction = SearchViewModel.SearchAction.STORY_CLICK;
                SearchViewModel.PageType pageType = (SearchViewModel.PageType) ((SearchViewModel) searchActivity.D()).l.getValue();
                String str10 = (String) ((SearchViewModel) searchActivity.D()).f2323i.getValue();
                SearchViewModel.WordSource wordSourceL = SearchViewModel.l((SearchViewModel.PageType) ((SearchViewModel) searchActivity.D()).l.getValue());
                HallBookBean book_info = bookDetailSeriesItem2.getBook_info();
                SearchViewModel.r(searchViewModel, searchAction, null, pageType, str10, wordSourceL, null, null, ((SearchViewModel) searchActivity.D()).s, ((SearchViewModel) searchActivity.D()).t, ((SearchViewModel) searchActivity.D()).u, null, null, str9, Integer.valueOf(bindingAdapterPosition), book_info != null ? book_info.getHitFields() : null, null, null, ((SearchViewModel) searchActivity.D()).y, 101474);
                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                String str11 = searchActivity.D;
                HallBookBean book_info2 = bookDetailSeriesItem2.getBook_info();
                String t_book_id = book_info2 != null ? book_info2.getT_book_id() : null;
                HallBookBean book_info3 = bookDetailSeriesItem2.getBook_info();
                boolean z5 = book_info3 != null && book_info3.getBook_type() == 2;
                HallBookBean book_info4 = bookDetailSeriesItem2.getBook_info();
                if (book_info4 != null && (book_mark = book_info4.getBook_mark()) != null) {
                    numValueOf = Integer.valueOf(book_mark.getType());
                }
                com.newleaf.app.android.victor.report.kissreport.c.j(cVar2, "search", str9, str11, null, 12004, 0, t_book_id, null, strJ, z5, numValueOf, null, null, null, 0, 0, null, 129192);
                if (te6.l0(bookDetailSeriesItem2)) {
                    HallBookBean book_info5 = bookDetailSeriesItem2.getBook_info();
                    if (book_info5 != null ? book_info5.getHave_trailer() : true) {
                        a.f(searchActivity, str9, te6.F0(bookDetailSeriesItem2), null, null, "search", false, 12004, strJ, te6.D0(bookDetailSeriesItem2), null, null, te6.C0(bookDetailSeriesItem2), false, 0, 0, null, null, null, null, null, false, true, 268417372);
                    } else {
                        w supportFragmentManager = searchActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        b.a(searchActivity, supportFragmentManager, searchActivity.getLifecycle(), "search", str9, 12004, strJ, te6.C0(bookDetailSeriesItem2), null, null, 768);
                    }
                } else {
                    a.f(searchActivity, str9, te6.F0(bookDetailSeriesItem2), null, null, "search", false, 12004, strJ, te6.D0(bookDetailSeriesItem2), null, null, te6.C0(bookDetailSeriesItem2), false, 0, 0, null, null, null, null, null, false, true, 268417372);
                }
                return Unit.a;
            case 18:
                f89 f89Var = (f89) this.b;
                SearchActivity searchActivity2 = (SearchActivity) this.c;
                ImageView imageView3 = (ImageView) this.d;
                boolean z6 = !f89Var.c.isCollect();
                rh1 rh1Var = new rh1();
                rh1Var.a = z6;
                HallBookBean hallBookBean = f89Var.c;
                rh1Var.b = hallBookBean.getBook_id();
                rh1Var.e = "main_scene";
                rh1Var.f = "search";
                rh1Var.g = hallBookBean.getT_book_id();
                rh1Var.f4051i = "search";
                rh1Var.l = new ve1(z6, imageView3, f89Var);
                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                yt9 yt9VarC = com.newleaf.app.android.victor.util.c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                qr5 lifecycle = searchActivity2.getLifecycle();
                if (lifecycle != null) {
                    lifecycle.a(new m2b(yt9VarC, 1 == true ? 1 : 0));
                }
                return Unit.a;
            case 19:
                pt2 pt2Var = (pt2) this.b;
                ((Function2) pt2Var.b).invoke((HallBookBean) this.c, Integer.valueOf(pt2Var.getPosition((BaseRecyclerViewRootViewHolder) this.d)));
                return Unit.a;
            case 20:
                FragmentActivity fragmentActivity = (FragmentActivity) this.b;
                mjb mjbVar = (mjb) this.c;
                SplashFragment splashFragment = (SplashFragment) this.d;
                if (!t07.h(fragmentActivity)) {
                    lt8.a.l1("close");
                    w supportFragmentManager2 = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(supportFragmentManager2);
                    aVar2.k(splashFragment);
                    aVar2.f(false);
                    mjbVar.dismiss();
                    fragmentActivity.recreate();
                }
                return Unit.a;
            case 21:
                EpisodeEntity episodeEntity3 = (EpisodeEntity) this.b;
                UnlockControlHelpView unlockControlHelpView = (UnlockControlHelpView) this.c;
                h hVar2 = (h) this.d;
                int i14 = UnlockControlHelpView.q;
                if (xxa.a.y() >= episodeEntity3.getUnlock_cost()) {
                    UnlockControlHelpView.t(unlockControlHelpView, episodeEntity3, false, false, 14);
                } else {
                    unlockControlHelpView.f(true, hVar2, new wd0(unlockControlHelpView, 25, episodeEntity3, hVar2));
                }
                return Unit.a;
            case 22:
                HallBookBean hallBookBean2 = (HallBookBean) this.b;
                Cast cast4 = (Cast) this.c;
                e5b e5bVar = (e5b) this.d;
                com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                String book_id3 = hallBookBean2.getBook_id();
                String actor_id4 = cast4.getActor_id();
                String str12 = actor_id4 == null ? "" : actor_id4;
                String actor_name = cast4.getActor_name();
                com.newleaf.app.android.victor.report.kissreport.c.J(1, 128, cVar3, "for_you", "book_intro", book_id3, str12, actor_name == null ? "" : actor_name, "main_play_scene");
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                w childFragmentManager = e5bVar.k.getChildFragmentManager();
                childFragmentManager.getClass();
                String actor_id5 = cast4.getActor_id();
                List<Cast> cast5 = hallBookBean2.getCast();
                if (cast5 == null) {
                    cast5 = new ArrayList<>();
                }
                mq5.W(childFragmentManager, "", "main_play_scene", "for_you", actor_id5, cast5, e5b.d(hallBookBean2), 1, hallBookBean2.getReport(), new tka(21));
                return Unit.a;
            case 23:
                HallBookBean hallBookBean3 = (HallBookBean) this.b;
                TagBean tagBean = (TagBean) this.c;
                e5b e5bVar2 = (e5b) this.d;
                com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                String book_id4 = hallBookBean3.getBook_id();
                String tagId = tagBean.getTagId();
                String str13 = tagId == null ? "" : tagId;
                String tagName = tagBean.getTagName();
                com.newleaf.app.android.victor.report.kissreport.c.a1(cVar4, "for_you", "book_intro", book_id4, str13, tagName == null ? "" : tagName, 1, null, "main_play_scene", 64);
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                w childFragmentManager2 = e5bVar2.k.getChildFragmentManager();
                childFragmentManager2.getClass();
                n39.H(childFragmentManager2, "", "main_play_scene", "for_you", tagBean, e5b.d(hallBookBean3), 5, Integer.valueOf(hallBookBean3.getBook_type()), new tka(22));
                return Unit.a;
            case 24:
                VoteEpisodeItem voteEpisodeItem = (VoteEpisodeItem) this.b;
                VoteCurrentRankingFragment voteCurrentRankingFragment = (VoteCurrentRankingFragment) this.c;
                mg5 mg5Var = (mg5) this.d;
                String book_id5 = voteEpisodeItem.getBook_id();
                if (book_id5 != null) {
                    Arguments arguments = voteCurrentRankingFragment.v().f1943i;
                    int i15 = (arguments == null || !arguments.getIsHall()) ? 95202 : 95204;
                    Context context9 = mg5Var.r.getContext();
                    context9.getClass();
                    a.f(context9, book_id5, voteEpisodeItem.getBook_type(), null, null, lt8.a.a, false, i15, ji1.j(-1, i15, -1), voteEpisodeItem.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                }
                return Unit.a;
            case 25:
                HistoryVotedItem historyVotedItem = (HistoryVotedItem) this.b;
                VoteHistoryFragment voteHistoryFragment = (VoteHistoryFragment) this.c;
                qg5 qg5Var = (qg5) this.d;
                String book_id6 = historyVotedItem.getBook_id();
                if (book_id6 != null) {
                    Arguments arguments2 = voteHistoryFragment.v().f1943i;
                    int i16 = (arguments2 == null || !arguments2.getIsHall()) ? 95206 : 95205;
                    Context context10 = qg5Var.s.getContext();
                    context10.getClass();
                    a.f(context10, book_id6, historyVotedItem.getBook_type(), null, null, lt8.a.a, false, i16, ji1.j(-1, i16, -1), historyVotedItem.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                }
                return Unit.a;
            case 26:
                return a();
            case 27:
                return b();
            case 28:
                return c();
            default:
                Internal.ListAdapter listAdapter = (Internal.ListAdapter) this.b;
                Context context11 = (Context) this.c;
                uq1 uq1Var = ((m) this.d).a;
                ArrayList arrayList2 = new ArrayList();
                if (listAdapter.contains(Init$SDKInitResponse$SupportedNetworks.MAX)) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Adding AppLovin as ILRD provider", null, false, 12, null);
                    arrayList2.add(new com.moloco.sdk.internal.ilrd.provider.c(context11, uq1Var));
                }
                if (listAdapter.contains(Init$SDKInitResponse$SupportedNetworks.LEVEL_PLAY)) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Adding IronSource as ILRD provider", null, false, 12, null);
                    arrayList2.add(new f(context11, uq1Var));
                }
                return CollectionsKt.q0(arrayList2);
        }
    }
}
