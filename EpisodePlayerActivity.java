package com.newleaf.app.android.victor.player.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.applovin.sdk.AppLovinMediationProvider;
import com.crazymaple.apm.ApmScene;
import com.crazymaple.apm.SpanResult;
import com.crazymaple.common.base.AppConfig;
import com.facebook.v;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$CmsAdPageName;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.common.PlayExitScene;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.NoticeDaoRepository;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.LandingPageActivity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.unity3d.ads.BuildConfig;
import defpackage.a86;
import defpackage.aa4;
import defpackage.abc;
import defpackage.ai;
import defpackage.b72;
import defpackage.bq7;
import defpackage.cd1;
import defpackage.cy7;
import defpackage.d7b;
import defpackage.dv9;
import defpackage.e16;
import defpackage.f0;
import defpackage.fea;
import defpackage.g58;
import defpackage.gd7;
import defpackage.gf8;
import defpackage.go4;
import defpackage.igb;
import defpackage.ih1;
import defpackage.ij6;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.js1;
import defpackage.ks6;
import defpackage.la3;
import defpackage.lb0;
import defpackage.lk6;
import defpackage.lt8;
import defpackage.ma3;
import defpackage.mb1;
import defpackage.mi1;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.n39;
import defpackage.n67;
import defpackage.na4;
import defpackage.o67;
import defpackage.ofa;
import defpackage.oq7;
import defpackage.os6;
import defpackage.p67;
import defpackage.ps7;
import defpackage.px8;
import defpackage.q67;
import defpackage.qc9;
import defpackage.qo2;
import defpackage.qs7;
import defpackage.qy9;
import defpackage.r32;
import defpackage.r34;
import defpackage.r6b;
import defpackage.rp4;
import defpackage.rv;
import defpackage.sd0;
import defpackage.t07;
import defpackage.te6;
import defpackage.to4;
import defpackage.tt8;
import defpackage.tv7;
import defpackage.u8b;
import defpackage.ub1;
import defpackage.uc;
import defpackage.uka;
import defpackage.wo4;
import defpackage.wq8;
import defpackage.wu7;
import defpackage.wv7;
import defpackage.x20;
import defpackage.xi9;
import defpackage.xw3;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.ya;
import defpackage.yi;
import defpackage.yt9;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zv7;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/EpisodePlayerActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lwu7;", "Lcom/newleaf/app/android/victor/player/view/h;", "Luc;", "<init>", "()V", "com/newleaf/app/android/victor/player/view/c", "ai", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EpisodePlayerActivity extends BaseVMActivity<wu7, h> implements uc {
    public static final Regex c0 = new Regex("adSourceName=([^,}]+)");
    public final LinkedHashMap E;
    public final int F;
    public boolean G;
    public String H;
    public String I;
    public int J;
    public boolean K;
    public String L;
    public CacheBookEntity M;
    public int N;
    public final Lazy O;
    public boolean P;
    public long Q;
    public boolean R;
    public String S;
    public StartPlay T;
    public HallBookBean U;
    public boolean V;
    public boolean W;
    public Boolean X;
    public final ai Y;
    public xw3 Z;
    public PlayerContainerView2 a0;
    public final sd0 b0;

    public EpisodePlayerActivity() {
        super(0);
        this.E = new LinkedHashMap();
        this.F = 1;
        this.G = true;
        this.L = "";
        this.O = kotlin.a.b(new la3(this, 9));
        this.S = "";
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.Y = new ai(this, looperMyLooper, 6);
        this.b0 = new sd0(this, 1);
    }

    @Override // defpackage.uc
    public final void A(String str, double d, String str2, AdFormat adFormat) {
        str2.getClass();
        adFormat.getClass();
        rv.r("PlayEpisode", jl5.i("[Ad] ", K(str2, AppLovinMediationProvider.ADMOB, str), "EpisodePlayerActivity: onAdImpression adUnitId:", str2, "  type= admob"));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.player_activity_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        int popupBundleSwitch;
        StartPlay startPlay;
        boolean z = false;
        z = false;
        z = false;
        lk6 lk6VarD = mb1.d("player_activity_init_data", new ub1("EpisodePlayerActivity", z ? 1 : 0, "initData", ApmScene.PLAYER));
        try {
            Integer num = com.newleaf.app.android.victor.marketing.a.d;
            if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
                UserInfo userInfoB = xxa.a.B();
                popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
            } else {
                popupBundleSwitch = num.intValue();
            }
            if (popupBundleSwitch != 1) {
                com.newleaf.app.android.victor.lottery.a aVar = com.newleaf.app.android.victor.lottery.a.a;
                if (!com.newleaf.app.android.victor.lottery.a.c) {
                    com.newleaf.app.android.victor.lottery.a.e = true;
                    if (com.newleaf.app.android.victor.lottery.a.d) {
                        com.newleaf.app.android.victor.lottery.a.e = false;
                        aVar.d(false);
                    }
                }
            }
            String stringExtra = getIntent().getStringExtra("book_id");
            String str = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.H = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("chapter_id");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.I = stringExtra2;
            ((h) D()).A1 = getIntent().getLongExtra("seek_to_duration", -1L);
            this.K = getIntent().getBooleanExtra("is_from_for_you", false);
            String stringExtra3 = getIntent().getStringExtra("page_from");
            if (stringExtra3 != null) {
                if (StringsKt.V(stringExtra3)) {
                    stringExtra3 = null;
                }
                if (stringExtra3 != null) {
                    ((h) D()).B1 = stringExtra3;
                }
            }
            this.N = getIntent().getIntExtra("shelf_id", 0);
            ps7 ps7Var = ((h) D()).v1;
            String stringExtra4 = getIntent().getStringExtra("from_spm_id");
            if (stringExtra4 == null) {
                stringExtra4 = BuildConfig.FLAVOR;
            }
            ps7Var.getClass();
            ps7Var.n = stringExtra4;
            h hVar = (h) D();
            String stringExtra5 = getIntent().getStringExtra("play_trace_id");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            hVar.R0 = stringExtra5;
            h hVar2 = (h) D();
            String stringExtra6 = getIntent().getStringExtra("play_list_id");
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            if (!Intrinsics.b(hVar2.S0, stringExtra6)) {
                hVar2.g.setValue(null);
                hVar2.m = SystemClock.elapsedRealtime();
            }
            hVar2.S0 = stringExtra6;
            ((h) D()).P = getIntent().getBooleanExtra("is_from_deeplink", false);
            ((h) D()).Q = getIntent().getBooleanExtra("is_from_push", false);
            ((h) D()).R = ((h) D()).P;
            h hVar3 = (h) D();
            if (getIntent().getBooleanExtra("opening_anim_candidate", false) && !((h) D()).P && !((h) D()).Q) {
                z = true;
            }
            hVar3.U = z;
            ((h) D()).S = System.currentTimeMillis();
            getIntent().getIntExtra("from_video_type", 1);
            getIntent().getStringExtra("video_pic");
            this.R = getIntent().getBooleanExtra("need_show_catalog", true);
            String stringExtra7 = getIntent().getStringExtra("preVideoId");
            if (stringExtra7 == null) {
                stringExtra7 = "";
            }
            this.S = stringExtra7;
            getIntent().getStringExtra("play_info");
            try {
                startPlay = (StartPlay) getIntent().getSerializableExtra("start_play");
            } catch (Throwable unused) {
                startPlay = null;
            }
            this.T = startPlay;
            this.U = (HallBookBean) getIntent().getSerializableExtra("hall_book_bean");
            String stringExtra8 = getIntent().getStringExtra("play_type");
            if (stringExtra8 == null) {
                stringExtra8 = "";
            }
            this.L = stringExtra8;
            ((h) D()).O1 = getIntent().getIntExtra("hall_data_id", -1);
            ((h) D()).P1 = getIntent().getIntExtra("first_channel_id", -1);
            h hVar4 = (h) D();
            String stringExtra9 = getIntent().getStringExtra("second_channel_id");
            if (stringExtra9 == null) {
                stringExtra9 = "";
            }
            hVar4.Q1 = stringExtra9;
            h hVar5 = (h) D();
            String stringExtra10 = getIntent().getStringExtra("report_info");
            if (stringExtra10 == null) {
                stringExtra10 = "";
            }
            hVar5.x1 = stringExtra10;
            ps7 ps7Var2 = ((h) D()).v1;
            if (ps7Var2.C == 0) {
                ps7Var2.C = System.currentTimeMillis();
            }
            ((h) D()).r1 = getIntent().getBooleanExtra("need_show_exit_recommend", true);
            h hVar6 = (h) D();
            String stringExtra11 = getIntent().getStringExtra("from_web_scene");
            if (stringExtra11 == null) {
                stringExtra11 = "";
            }
            hVar6.R1 = stringExtra11;
            ((h) D()).S1 = (LandingPageRecBook) getIntent().getSerializableExtra("landing_rec_book");
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                } catch (Throwable unused2) {
                    getIntent().getSerializableExtra("extras_finish_recommend");
                }
            } else {
                getIntent().getSerializableExtra("extras_finish_recommend");
            }
            if (((h) D()).P) {
                ContinueWatchCardView.C = true;
            }
            h hVar7 = (h) D();
            String str2 = this.H;
            if (hVar7.P && !com.newleaf.app.android.victor.deeplink.b.I.s && str2 != null && str2.length() > 0) {
                h hVar8 = (h) D();
                String str3 = this.H;
                if (str3 == null) {
                    str3 = "";
                }
                hVar8.h("api/ms/hall/getRecommendHallByType", new gd7(12), new PlayerViewModel$getRecommendHallByType$2(hVar8, str3, null));
            }
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            String str4 = this.H;
            if (str4 == null) {
                str4 = "";
            }
            bVar.getClass();
            bVar.C = str4;
            if (TextUtils.isEmpty(this.I)) {
                StartPlay startPlay2 = this.T;
                this.I = startPlay2 != null ? startPlay2.getChapter_id() : null;
            }
            if (!this.K || this.U == null) {
                h hVar9 = (h) D();
                String str5 = this.H;
                str5.getClass();
                hVar9.G(str5, this.I, this.T);
            } else {
                h hVar10 = (h) D();
                HallBookBean hallBookBean = this.U;
                hallBookBean.getClass();
                hVar10.h(null, null, new PlayerViewModel$directPlayFromForYou$1(hVar10, hallBookBean, hVar10.w0, ((h) D()).A1, null));
            }
            com.newleaf.app.android.victor.paylib.iap.b bVar2 = na4.a;
            if (bVar2.r()) {
                com.newleaf.app.android.victor.manager.k kVar = com.newleaf.app.android.victor.manager.k.k;
                com.newleaf.app.android.victor.paylib.iap.b.t(bVar2, kVar.e(), "inapp");
                com.newleaf.app.android.victor.paylib.iap.b.t(bVar2, kVar.h(), "subs");
            }
            com.newleaf.app.android.victor.ad.mapleAd.a aVar2 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
            com.newleaf.app.android.victor.ad.mapleAd.a.l(this);
            PlayerContainerView2 playerContainerView2 = ((wu7) C()).r;
            playerContainerView2.getClass();
            this.a0 = playerContainerView2;
            AtomicBoolean atomicBoolean = oq7.o;
            if (lb0.E()) {
                oq7 oq7Var = ((h) D()).w1;
                PlayerContainerView2 playerContainerView3 = this.a0;
                if (playerContainerView3 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                oq7Var.d(this, playerContainerView3);
            }
            ((h) D()).z();
            if (this.N == 95100) {
                h hVar11 = (h) D();
                String str6 = this.H;
                if (str6 != null) {
                    str = str6;
                }
                hVar11.s1 = str;
            }
            Window window = getWindow();
            if (window != null) {
                View decorView = window.getDecorView();
                defpackage.j jVar = new defpackage.j(23, this, window);
                WeakHashMap weakHashMap = d7b.a;
                r6b.u(decorView, jVar);
            }
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            com.newleaf.app.android.victor.util.g.V();
            Unit unit = Unit.a;
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
        } catch (Throwable th) {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
            throw th;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        Window window;
        lk6 lk6VarD = mb1.d("player_activity_init_view", new ub1("EpisodePlayerActivity", 0, "initView", ApmScene.PLAYER));
        try {
            if (u8b.n(this) && (window = getWindow()) != null) {
                u8b.j(window, true);
            }
            ((wu7) C()).q.setNeedShowBack(true);
            ((wu7) C()).q.setBackNeedMarginStatusBar(true);
            ((wu7) C()).q.setDark(true);
            PlayerContainerView2 playerContainerView2 = this.a0;
            if (playerContainerView2 == null) {
                Intrinsics.h("playerContainer");
                throw null;
            }
            playerContainerView2.setViewModel((h) D());
            ((h) D()).I = this.N;
            h hVar = (h) D();
            String str = this.S;
            str.getClass();
            hVar.K = str;
            Unit unit = Unit.a;
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
        } catch (Throwable th) {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
            throw th;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return h.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final boolean I() {
        AppConfig appConfig = AppConfig.INSTANCE;
        if (appConfig.getInitAliPlayerSDK() == 2) {
            return false;
        }
        boolean zI = os6.a.i();
        rv.C("PlayEpisode", "[Init] AliSDK not init error " + zI);
        aa4 aa4Var = tt8.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("AliYunNot", 1);
        linkedHashMap.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(appConfig.getInitAliPlayerSDK()));
        linkedHashMap.put("Main", Boolean.valueOf(zI));
        linkedHashMap.put("currentController", Controller.COMMON);
        linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis()));
        Unit unit = Unit.a;
        aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
        if (appConfig.getInitAliPlayerSDK() == 0 && zI) {
            rv.C("PlayEpisode", "[Init] AliSDK init again");
            Application application = appConfig.getApplication();
            VictorApplication victorApplication = application instanceof VictorApplication ? (VictorApplication) application : null;
            if (victorApplication != null) {
                victorApplication.a();
            }
        }
        super.finish();
        return true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 2;
        ((h) D()).b.observe(this, new f(this, i2));
        final int i3 = 0;
        LiveEventBus.get("reload_book_data", String.class).observe(this, new jc7(this) { // from class: na3
            public final /* synthetic */ EpisodePlayerActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x006a  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                int i4 = i3;
                EpisodePlayerActivity episodePlayerActivity = this.b;
                switch (i4) {
                    case 0:
                        Regex regex = EpisodePlayerActivity.c0;
                        ((wu7) episodePlayerActivity.C()).q.k();
                        episodePlayerActivity.getIntent().putExtra("chapter_id", "");
                        episodePlayerActivity.H = (String) obj;
                        episodePlayerActivity.J = 0;
                        episodePlayerActivity.I = "";
                        return;
                    case 1:
                        String str = (String) obj;
                        Regex regex2 = EpisodePlayerActivity.c0;
                        PlayletEntity playletEntity = ((h) episodePlayerActivity.D()).E;
                        if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                            book_id = episodePlayerActivity.H;
                        } else {
                            if (book_id.length() <= 0) {
                                book_id = null;
                            }
                            if (book_id == null) {
                                book_id = episodePlayerActivity.H;
                            }
                        }
                        if (str == null || str.length() == 0 || !str.equals(book_id)) {
                            return;
                        }
                        PlayerContainerView2 playerContainerView2 = episodePlayerActivity.a0;
                        if (playerContainerView2 != null) {
                            episodePlayerActivity.W = playerContainerView2.getIsUserPause();
                            return;
                        } else {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                    default:
                        Regex regex3 = EpisodePlayerActivity.c0;
                        ((wu7) episodePlayerActivity.C()).q.k();
                        episodePlayerActivity.J = 0;
                        episodePlayerActivity.I = "";
                        ((h) episodePlayerActivity.D()).A1 = 0L;
                        episodePlayerActivity.getIntent().putExtra("chapter_id", "");
                        PlayerContainerView2 playerContainerView3 = episodePlayerActivity.a0;
                        if (playerContainerView3 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        String str2 = episodePlayerActivity.H;
                        str2.getClass();
                        rp4.b(playerContainerView3, str2, null, 6);
                        ((h) episodePlayerActivity.D()).z();
                        return;
                }
            }
        });
        final int i4 = 1;
        LiveEventBus.get("event_resume_play_after_detail", String.class).observe(this, new jc7(this) { // from class: na3
            public final /* synthetic */ EpisodePlayerActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x006a  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                int i5 = i4;
                EpisodePlayerActivity episodePlayerActivity = this.b;
                switch (i5) {
                    case 0:
                        Regex regex = EpisodePlayerActivity.c0;
                        ((wu7) episodePlayerActivity.C()).q.k();
                        episodePlayerActivity.getIntent().putExtra("chapter_id", "");
                        episodePlayerActivity.H = (String) obj;
                        episodePlayerActivity.J = 0;
                        episodePlayerActivity.I = "";
                        return;
                    case 1:
                        String str = (String) obj;
                        Regex regex2 = EpisodePlayerActivity.c0;
                        PlayletEntity playletEntity = ((h) episodePlayerActivity.D()).E;
                        if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                            book_id = episodePlayerActivity.H;
                        } else {
                            if (book_id.length() <= 0) {
                                book_id = null;
                            }
                            if (book_id == null) {
                                book_id = episodePlayerActivity.H;
                            }
                        }
                        if (str == null || str.length() == 0 || !str.equals(book_id)) {
                            return;
                        }
                        PlayerContainerView2 playerContainerView2 = episodePlayerActivity.a0;
                        if (playerContainerView2 != null) {
                            episodePlayerActivity.W = playerContainerView2.getIsUserPause();
                            return;
                        } else {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                    default:
                        Regex regex3 = EpisodePlayerActivity.c0;
                        ((wu7) episodePlayerActivity.C()).q.k();
                        episodePlayerActivity.J = 0;
                        episodePlayerActivity.I = "";
                        ((h) episodePlayerActivity.D()).A1 = 0L;
                        episodePlayerActivity.getIntent().putExtra("chapter_id", "");
                        PlayerContainerView2 playerContainerView3 = episodePlayerActivity.a0;
                        if (playerContainerView3 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        String str2 = episodePlayerActivity.H;
                        str2.getClass();
                        rp4.b(playerContainerView3, str2, null, 6);
                        ((h) episodePlayerActivity.D()).z();
                        return;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: na3
            public final /* synthetic */ EpisodePlayerActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x006a  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                int i5 = i2;
                EpisodePlayerActivity episodePlayerActivity = this.b;
                switch (i5) {
                    case 0:
                        Regex regex = EpisodePlayerActivity.c0;
                        ((wu7) episodePlayerActivity.C()).q.k();
                        episodePlayerActivity.getIntent().putExtra("chapter_id", "");
                        episodePlayerActivity.H = (String) obj;
                        episodePlayerActivity.J = 0;
                        episodePlayerActivity.I = "";
                        return;
                    case 1:
                        String str = (String) obj;
                        Regex regex2 = EpisodePlayerActivity.c0;
                        PlayletEntity playletEntity = ((h) episodePlayerActivity.D()).E;
                        if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                            book_id = episodePlayerActivity.H;
                        } else {
                            if (book_id.length() <= 0) {
                                book_id = null;
                            }
                            if (book_id == null) {
                                book_id = episodePlayerActivity.H;
                            }
                        }
                        if (str == null || str.length() == 0 || !str.equals(book_id)) {
                            return;
                        }
                        PlayerContainerView2 playerContainerView2 = episodePlayerActivity.a0;
                        if (playerContainerView2 != null) {
                            episodePlayerActivity.W = playerContainerView2.getIsUserPause();
                            return;
                        } else {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                    default:
                        Regex regex3 = EpisodePlayerActivity.c0;
                        ((wu7) episodePlayerActivity.C()).q.k();
                        episodePlayerActivity.J = 0;
                        episodePlayerActivity.I = "";
                        ((h) episodePlayerActivity.D()).A1 = 0L;
                        episodePlayerActivity.getIntent().putExtra("chapter_id", "");
                        PlayerContainerView2 playerContainerView3 = episodePlayerActivity.a0;
                        if (playerContainerView3 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        String str2 = episodePlayerActivity.H;
                        str2.getClass();
                        rp4.b(playerContainerView3, str2, null, 6);
                        ((h) episodePlayerActivity.D()).z();
                        return;
                }
            }
        });
    }

    public final String K(String str, String str2, String str3) {
        String str4 = null;
        if (str3 != null) {
            MatchResult matchResultFind$default = Regex.find$default(c0, str3, 0, 2, null);
            String str5 = matchResultFind$default != null ? (String) CollectionsKt.R(1, matchResultFind$default.c()) : null;
            if (str5 != null && !StringsKt.V(str5)) {
                str4 = str5;
            }
        }
        LinkedHashMap linkedHashMap = this.E;
        if (str4 == null || StringsKt.V(str4)) {
            CharSequence charSequence = (CharSequence) linkedHashMap.get(str);
            if (charSequence != null && !StringsKt.V(charSequence)) {
                Object obj = linkedHashMap.get(str);
                obj.getClass();
                str2 = (String) obj;
            } else if (StringsKt.V(str2)) {
                str2 = "unknown";
            }
        } else {
            linkedHashMap.put(str, str4);
            str2 = str4;
        }
        return yz0.h("adSource=", str2, "  ");
    }

    public final void L() {
        PlayletEntity playletEntity = ((h) D()).E;
        if (playletEntity == null || playletEntity.getIsInstanceEntity() || ((h) D()).F == null || !os6.a.g() || ((h) D()).w1.e(this)) {
            return;
        }
        PlayletEntity playletEntity2 = ((h) D()).E;
        playletEntity2.getClass();
        EpisodeEntity episodeEntity = ((h) D()).F;
        episodeEntity.getClass();
        com.newleaf.app.android.victor.notification.a.c(this, playletEntity2, episodeEntity, 1, ((h) D()).R0);
    }

    public final void M() {
        int popupBundleSwitch;
        String book_id;
        String chapter_id;
        String t_book_id;
        boolean z = z69.a;
        int i2 = 1;
        boolean z2 = getResources().getConfiguration().smallestScreenWidthDp >= 600 || z69.c;
        int i3 = getResources().getConfiguration().smallestScreenWidthDp;
        int i4 = getResources().getConfiguration().screenWidthDp;
        if (u8b.n(this) && (Build.VERSION.SDK_INT <= 35 || !z69.c)) {
            setRequestedOrientation(1);
            if (!z2) {
                return;
            }
        }
        PlayerContainerView2 playerContainerView2 = this.a0;
        if (playerContainerView2 == null || !playerContainerView2.P0()) {
            Q();
            return;
        }
        Integer num = com.newleaf.app.android.victor.marketing.a.d;
        if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
            UserInfo userInfoB = xxa.a.B();
            popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
        } else {
            popupBundleSwitch = num.intValue();
        }
        String str = "";
        if (popupBundleSwitch != 1) {
            yt9 yt9Var = com.newleaf.app.android.victor.lottery.a.j;
            if ((yt9Var == null || !yt9Var.isActive()) && com.newleaf.app.android.victor.lottery.a.k == null) {
                PlayletEntity playletEntity = ((h) D()).E;
                String book_id2 = playletEntity != null ? playletEntity.getBook_id() : null;
                if (book_id2 == null) {
                    book_id2 = "";
                }
                PlayletEntity playletEntity2 = ((h) D()).E;
                String t_book_id2 = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
                if (t_book_id2 == null) {
                    t_book_id2 = "";
                }
                EpisodeEntity episodeEntity = ((h) D()).F;
                String chapter_id2 = episodeEntity != null ? episodeEntity.getChapter_id() : null;
                str = chapter_id2 != null ? chapter_id2 : "";
                EpisodeEntity episodeEntity2 = ((h) D()).F;
                int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
                String str2 = ((h) D()).R0;
                String str3 = ((h) D()).x1;
                PlayletEntity playletEntity3 = ((h) D()).E;
                Integer book_source = playletEntity3 != null ? playletEntity3.getBook_source() : null;
                CopyOnWriteArrayList copyOnWriteArrayList = ((h) D()).t;
                PlayletEntity playletEntity4 = ((h) D()).E;
                Integer numA = com.newleaf.app.android.victor.lottery.a.a(copyOnWriteArrayList, playletEntity4 != null ? Integer.valueOf(playletEntity4.getChapter_count()) : null);
                EpisodePlayerActivity$exitAction$1 episodePlayerActivity$exitAction$1 = new EpisodePlayerActivity$exitAction$1(D());
                ma3 ma3Var = new ma3(this, i2);
                str2.getClass();
                com.newleaf.app.android.victor.lottery.a.h(this, 3, book_id2, t_book_id2, str, serial_number, str2, str3, book_source, numA, episodePlayerActivity$exitAction$1, ma3Var);
                return;
            }
            return;
        }
        VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr = {VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL};
        yt9 yt9Var2 = com.newleaf.app.android.victor.lottery.a.j;
        if ((yt9Var2 == null || !yt9Var2.isActive()) && com.newleaf.app.android.victor.lottery.a.k == null && !igb.d.a(vipLimitTimeDiscountManager$DialogShowSceneArr[0])) {
            EpisodeEntity episodeEntity3 = ((h) D()).F;
            boolean z3 = !((h) D()).y1;
            Integer numValueOf = Integer.valueOf(((h) D()).l1.getPay_mode());
            h hVar = (h) D();
            cy7 cy7VarA = com.newleaf.app.android.victor.marketing.b.a(hVar, hVar.F);
            ReportBean reportBean = new ReportBean();
            if (episodeEntity3 == null || (book_id = episodeEntity3.getBook_id()) == null) {
                book_id = "";
            }
            reportBean.setBookId(book_id);
            if (episodeEntity3 == null || (chapter_id = episodeEntity3.getChapter_id()) == null) {
                chapter_id = "";
            }
            reportBean.setChapterId(chapter_id);
            reportBean.setChapterOrderId(episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : 0);
            if (episodeEntity3 != null && (t_book_id = episodeEntity3.getT_book_id()) != null) {
                str = t_book_id;
            }
            reportBean.setTBookId(str);
            reportBean.setPlayTraceId(((h) D()).R0);
            reportBean.setReportInfo(((h) D()).x1);
            reportBean.setPageName("player");
            reportBean.setSceneName("chap_play_scene");
            reportBean.setUnlockFlow(Integer.valueOf(((h) D()).l1.getUnlock_flow()));
            reportBean.setPayMode(Integer.valueOf(((h) D()).l1.getPay_mode()));
            Unit unit = Unit.a;
            a86.c(new uka(this, 105, null, vipLimitTimeDiscountManager$DialogShowSceneArr, z3, false, numValueOf, cy7VarA, null, reportBean, episodeEntity3, null, false, null, new la3(this, 5), null, new ya(this, 8), null, 356964), new ma3(this, 4));
        }
    }

    public final xw5 N() {
        return (xw5) this.O.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021d  */
    /* JADX WARN: Code duplicated, block: B:112:0x028a A[PHI: r1
      0x028a: PHI (r1v40 java.lang.Integer) = (r1v37 java.lang.Integer), (r1v37 java.lang.Integer), (r1v114 java.lang.Integer) binds: [B:120:0x02b2, B:122:0x02b8, B:110:0x027f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7  */
    public final void O() {
        EpisodeEntity curEpisodeEntity;
        String chapter_id;
        int width;
        int height;
        String chapter_id2;
        String str;
        String chapter_id3;
        int i2 = 2;
        if (((h) D()).P().isEmpty() || ((h) D()).t.isEmpty()) {
            ((wu7) C()).q.setOnClickRefresh(new la3(this, i2));
            rv.C("PlayEpisode", "[Init] getPlayletSuccess error");
            ((wu7) C()).q.i();
            return;
        }
        String str2 = "";
        int i3 = 0;
        if (this.K) {
            EpisodeEntity episodeEntity = ((h) D()).F;
            String chapter_id4 = episodeEntity != null ? episodeEntity.getChapter_id() : null;
            if (TextUtils.isEmpty(chapter_id4)) {
                h hVar = (h) D();
                HallBookBean hallBookBean = this.U;
                if (hallBookBean == null || (chapter_id3 = hallBookBean.getChapter_id()) == null) {
                    chapter_id3 = "";
                }
                Iterator it = hVar.P().iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = 0;
                        break;
                    }
                    Object next = it.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (Intrinsics.b(((EpisodeEntity) next).getChapter_id(), chapter_id3)) {
                        break;
                    } else {
                        i4 = i5;
                    }
                }
                if (i4 < hVar.P().size() - 1) {
                    chapter_id3 = ((EpisodeEntity) hVar.P().get(i4 + 1)).getChapter_id();
                }
                this.I = chapter_id3;
                ((h) D()).D = 0L;
            } else {
                this.I = chapter_id4;
                h hVar2 = (h) D();
                EpisodeEntity episodeEntity2 = ((h) D()).F;
                hVar2.D = episodeEntity2 != null ? episodeEntity2.getStartPlayDuration() : 0L;
            }
            h hVar3 = (h) D();
            String str3 = this.I;
            if (str3 == null) {
                str3 = "";
            }
            int iN = hVar3.N(str3);
            this.J = iN;
            if (iN == -1) {
                this.J = 0;
                this.I = ((EpisodeEntity) ((h) D()).P().get(this.J)).getChapter_id();
            }
        } else {
            boolean booleanExtra = getIntent().getBooleanExtra("fixed_chapter", false);
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            if (TextUtils.equals("plv", this.L)) {
                this.I = getIntent().getStringExtra("chapter_id");
            } else {
                if (!booleanExtra) {
                    h hVar4 = (h) D();
                    String str4 = this.H;
                    str4.getClass();
                    CacheBookEntity cacheBookEntityS = hVar4.S(str4);
                    this.M = cacheBookEntityS;
                    this.I = cacheBookEntityS != null ? cacheBookEntityS.chapterId : null;
                }
                if (TextUtils.isEmpty(this.I)) {
                    this.I = getIntent().getStringExtra("chapter_id");
                }
                if (TextUtils.isEmpty(this.I)) {
                    this.I = ((h) D()).N0;
                }
                if (TextUtils.isEmpty(this.I)) {
                    EpisodeEntity episodeEntity3 = ((h) D()).F;
                    this.I = episodeEntity3 != null ? episodeEntity3.getChapter_id() : null;
                }
                dv9.v("[Init] book record chapter id: ", this.I, "PlayEpisode");
            }
            h hVar5 = (h) D();
            String str5 = this.I;
            if (str5 == null) {
                str5 = "";
            }
            int iN2 = hVar5.N(str5);
            this.J = iN2;
            if (iN2 == -1) {
                this.J = 0;
                CacheBookEntity cacheBookEntity = this.M;
                if (cacheBookEntity != null) {
                    cacheBookEntity.playedTime = 0L;
                }
                this.I = ((EpisodeEntity) ((h) D()).P().get(this.J)).getChapter_id();
            }
            if (this.J < ((h) D()).t.size()) {
                CatalogBean catalogBean = (CatalogBean) gf8.z(this.J, ((h) D()).t);
                if (catalogBean == null || catalogBean.is_lock() != 1 || booleanExtra) {
                    if (!TextUtils.equals("plv", this.L) || booleanExtra) {
                        ((h) D()).A1 = 0L;
                    } else if (this.M != null) {
                        h hVar6 = (h) D();
                        CacheBookEntity cacheBookEntity2 = this.M;
                        hVar6.A1 = ((cacheBookEntity2 == null || !cacheBookEntity2.isCompleted) && cacheBookEntity2 != null) ? cacheBookEntity2.playedTime : 0L;
                    }
                    ((h) D()).D = ((h) D()).A1;
                } else {
                    this.J = 0;
                    this.I = ((EpisodeEntity) ((h) D()).P().get(this.J)).getChapter_id();
                    ((h) D()).A1 = 0L;
                }
            } else {
                if (TextUtils.equals("plv", this.L)) {
                    ((h) D()).A1 = 0L;
                } else {
                    ((h) D()).A1 = 0L;
                }
                ((h) D()).D = ((h) D()).A1;
            }
        }
        ((h) D()).y0((EpisodeEntity) ((h) D()).P().get(this.J));
        Integer numValueOf = 0;
        Float fValueOf = Float.valueOf(0.0f);
        if (((h) D()).F != null) {
            EpisodeEntity episodeEntity4 = ((h) D()).F;
            numValueOf = episodeEntity4 != null ? Integer.valueOf(episodeEntity4.getScreen_mode()) : null;
            EpisodeEntity episodeEntity5 = ((h) D()).F;
            if (episodeEntity5 != null) {
                fValueOf = Float.valueOf(episodeEntity5.getAspectRatio());
            } else {
                fValueOf = null;
            }
        } else if (((h) D()).E != null) {
            PlayletEntity playletEntity = ((h) D()).E;
            numValueOf = playletEntity != null ? Integer.valueOf(playletEntity.getScreen_mode()) : null;
            PlayletEntity playletEntity2 = ((h) D()).E;
            if (playletEntity2 == null || (curEpisodeEntity = playletEntity2.getCurEpisodeEntity()) == null) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(curEpisodeEntity.getAspectRatio());
            }
        }
        com.newleaf.app.android.victor.player.realPlayer.b bVar2 = ((h) D()).H1;
        EpisodeEntity episodeEntity6 = ((h) D()).F;
        if ((episodeEntity6 == null || (chapter_id = episodeEntity6.getChapter_id()) == null) && (chapter_id = this.I) == null) {
            chapter_id = "";
        }
        PlayInfo playInfoH = bVar2.h(chapter_id);
        PlayMapInfo currentMapInfo = playInfoH != null ? playInfoH.getCurrentMapInfo() : null;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        if (currentMapInfo != null) {
            width = currentMapInfo.getWidth();
        } else {
            width = Intrinsics.a(0.0f, fValueOf) ? 540 : 0;
        }
        if (currentMapInfo != null) {
            height = currentMapInfo.getHeight();
        } else {
            height = Intrinsics.a(0.0f, fValueOf) ? 960 : 0;
        }
        int iE = com.newleaf.app.android.victor.common.a.e(iIntValue, fValueOf != null ? fValueOf.floatValue() : 0.0f, width, height);
        PlayerContainerView2 playerContainerView2 = this.a0;
        if (playerContainerView2 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        playerContainerView2.setViewStrategy(iE);
        if (u8b.n(this)) {
            Window window = getWindow();
            if (window != null) {
                u8b.j(window, true);
            }
        } else {
            Window window2 = getWindow();
            if (window2 != null) {
                u8b.x(window2);
            }
        }
        if (this.K && this.R && ((h) D()).A1 >= 0 && !((h) D()).o0()) {
            boolean zB = Intrinsics.b(((h) D()).b0.getValue(), Boolean.TRUE);
            PlayerContainerView2 playerContainerView3 = this.a0;
            if (zB) {
                if (playerContainerView3 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                playerContainerView3.R0();
            } else {
                if (playerContainerView3 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                playerContainerView3.needShowCatalogDialog = true;
                playerContainerView3.actionHandler.sendEmptyMessageDelayed(1025, 1000L);
            }
        }
        js1.q(this.J, "[Init] init position from cache: ", "PlayEpisode");
        PlayerContainerView2 playerContainerView4 = this.a0;
        if (playerContainerView4 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        boolean a = playerContainerView4.getA();
        PlayerContainerView2 playerContainerView5 = this.a0;
        if (a) {
            if (playerContainerView5 == null) {
                Intrinsics.h("playerContainer");
                throw null;
            }
            int i6 = this.J;
            lk6 lk6VarD = mb1.d("player_container_reinit", new ub1("PlayerContainerView2", i3, "reInitData", ApmScene.PLAYER));
            try {
                rv.S("PlayCommon", "reInitData");
                playerContainerView5.k = -1;
                playerContainerView5.getMViewModel().j1 = false;
                playerContainerView5.getMViewModel().H1.f2230i = false;
                playerContainerView5.getMViewModel().G1.a();
                h mViewModel = playerContainerView5.getMViewModel();
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                mViewModel.e1 = com.newleaf.app.android.victor.util.g.k();
                playerContainerView5.getMViewModel().g1 = playerContainerView5.getMViewModel().e1 == 2 ? 1 : -1;
                playerContainerView5.g1();
                playerContainerView5.m0(i6);
                playerContainerView5.getMViewModel().o.setValue(0L);
                playerContainerView5.mCurrentPosition = i6;
                l lVar = playerContainerView5.d;
                if (lVar != null) {
                    lVar.b(playerContainerView5.getMViewModel().P(), new zv7(playerContainerView5, 4));
                }
                playerContainerView5.getMViewModel().y0((EpisodeEntity) playerContainerView5.getMViewModel().P().get(playerContainerView5.mCurrentPosition));
                playerContainerView5.R.F();
                playerContainerView5.getMViewModel().G0 = null;
                playerContainerView5.getMViewModel().d1 = false;
                playerContainerView5.getMViewModel().C();
                playerContainerView5.getMViewModel().Y0 = 1.0f;
                playerContainerView5.getMViewModel().W0 = null;
                playerContainerView5.getMViewModel().H1.f();
                playerContainerView5.R.getClass();
                playerContainerView5.getMViewModel().u(playerContainerView5.mCurrentPosition, playerContainerView5.getMViewModel().F, true);
                playerContainerView5.getMViewModel().z = -1;
                playerContainerView5.getMViewModel().v1.getClass();
                playerContainerView5.getMViewModel().v1.l = true;
                playerContainerView5.getMViewModel().v1.m = playerContainerView5.getMViewModel().I;
                Unit unit = Unit.a;
                lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                this.I = null;
            } catch (Throwable th) {
                lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                throw th;
            }
        } else {
            if (playerContainerView5 == null) {
                Intrinsics.h("playerContainer");
                throw null;
            }
            playerContainerView5.h0((h) D(), this.J);
        }
        if (!((h) D()).O && !((h) D()).W) {
            h hVar7 = (h) D();
            String str6 = this.H;
            str6.getClass();
            if (TextUtils.isEmpty(this.I)) {
                EpisodeEntity episodeEntity7 = (EpisodeEntity) gf8.z(this.J, ((h) D()).P());
                if (episodeEntity7 != null && (chapter_id2 = episodeEntity7.getChapter_id()) != null) {
                    str = chapter_id2;
                }
                h.i0(hVar7, str6, str, 0, 0, null, 492);
            } else {
                str2 = this.I;
                str2.getClass();
            }
            str = str2;
            h.i0(hVar7, str6, str, 0, 0, null, 492);
        }
        h hVar8 = (h) D();
        hVar8.h("api/video/book/startRead", null, new PlayerViewModel$startRead$1(hVar8, null));
        ((wu7) C()).q.f();
        N().dismiss();
        this.K = false;
    }

    public final void P() {
        String book_id;
        String chapter_id;
        try {
            EpisodeEntity episodeEntityK = ((h) D()).K();
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            PlayletEntity playletEntity = ((h) D()).E;
            if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                book_id = this.H;
            }
            if (episodeEntityK == null || (chapter_id = episodeEntityK.getChapter_id()) == null) {
                chapter_id = this.I;
            }
            Integer numValueOf = Integer.valueOf(episodeEntityK != null ? episodeEntityK.getSerial_number() : 0);
            PlayletEntity playletEntity2 = ((h) D()).E;
            com.newleaf.app.android.victor.report.kissreport.c.y(cVar, book_id, chapter_id, numValueOf, playletEntity2 != null ? playletEntity2.getT_book_id() : null, 16);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0207  */
    /* JADX WARN: Code duplicated, block: B:168:0x0306  */
    /* JADX WARN: Code duplicated, block: B:170:0x0310  */
    /* JADX WARN: Code duplicated, block: B:171:0x0315  */
    /* JADX WARN: Code duplicated, block: B:174:0x0331  */
    /* JADX WARN: Code duplicated, block: B:175:0x0336  */
    /* JADX WARN: Code duplicated, block: B:177:0x0339  */
    /* JADX WARN: Code duplicated, block: B:218:0x03ee  */
    public final void Q() {
        String strD0;
        RecommendBean recommendBean;
        String exit_retain;
        RecommendBean recommendBean2;
        String exit_retain2;
        String exit_retain3;
        String chapter_id;
        String book_id;
        EpisodeEntity episodeEntity;
        AdvUnlockEntity advUnlock;
        AdvUnlockEntity advUnlock2;
        String book_id2;
        Function0 function0;
        ji1.t();
        rv.S("PlayEpisode", "[Exit] user back exitAction");
        com.newleaf.app.android.victor.player.ad.e eVarW = ((h) D()).W();
        if (eVarW.i().f2166i == null && !eVarW.j().m) {
            EpisodeEntity episodeEntity2 = ((h) D()).F;
            if (episodeEntity2 == null || episodeEntity2.getViewType() != 0) {
                finish();
                return;
            }
            PlayerContainerView2 playerContainerView2 = this.a0;
            if (playerContainerView2 == null) {
                Intrinsics.h("playerContainer");
                throw null;
            }
            go4 n = playerContainerView2.getN();
            int i2 = 1;
            if (n == null || !n.l.z) {
                Lazy lazy = wo4.r;
                if (te6.h0().q.z) {
                    return;
                }
                PlayerContainerView2 playerContainerView3 = this.a0;
                if (playerContainerView3 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                go4 n2 = playerContainerView3.getN();
                if (n2 != null) {
                    n2.b();
                }
                PlayerContainerView2 playerContainerView4 = this.a0;
                if (playerContainerView4 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                ExitRecommendDialog recommendFragment = playerContainerView4.getRecommendFragment();
                if (recommendFragment != null && recommendFragment.d) {
                    PlayerContainerView2 playerContainerView5 = this.a0;
                    if (playerContainerView5 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    ExitRecommendDialog recommendFragment2 = playerContainerView5.getRecommendFragment();
                    Function0 function1 = recommendFragment2 != null ? recommendFragment2.j : null;
                    PlayerContainerView2 playerContainerView6 = this.a0;
                    if (function1 == null) {
                        if (playerContainerView6 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        ExitRecommendDialog recommendFragment3 = playerContainerView6.getRecommendFragment();
                        if (recommendFragment3 != null) {
                            recommendFragment3.dismissAllowingStateLoss();
                        }
                        finish();
                        return;
                    }
                    if (playerContainerView6 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    ExitRecommendDialog recommendFragment4 = playerContainerView6.getRecommendFragment();
                    if (recommendFragment4 == null || (function0 = recommendFragment4.j) == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
                int i3 = 5;
                com.newleaf.app.android.victor.notice.c cVar = new com.newleaf.app.android.victor.notice.c(5);
                PlayletEntity playletEntity = ((h) D()).E;
                int i4 = 6;
                int i5 = 3;
                int i6 = 0;
                if (playletEntity == null || playletEntity.is_preview() != 1) {
                    h hVar = (h) D();
                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                    strD0 = mq5.d0(System.currentTimeMillis());
                    strD0.getClass();
                    if (com.newleaf.app.android.victor.util.g.D(strD0) < com.newleaf.app.android.victor.manager.k.k.r().getRewards_guide_limit_count() || (episodeEntity = hVar.F) == null || episodeEntity.getIs_lock() != 1) {
                        recommendBean = ((h) D()).G0;
                        if (recommendBean != null) {
                            exit_retain = recommendBean.getExit_retain();
                        } else {
                            exit_retain = null;
                        }
                        rv.S("PlayEpisode", "[Exit] exit retain=" + exit_retain);
                        recommendBean2 = ((h) D()).G0;
                        if (recommendBean2 != null) {
                            exit_retain2 = recommendBean2.getExit_retain();
                        } else {
                            exit_retain2 = null;
                        }
                        if (exit_retain2 != null || exit_retain2.length() == 0) {
                            T();
                        } else {
                            PlayerContainerView2 playerContainerView7 = this.a0;
                            if (playerContainerView7 == null) {
                                Intrinsics.h("playerContainer");
                                throw null;
                            }
                            if (playerContainerView7.o0() || ((h) D()).F == null || ((h) D()).t.isEmpty()) {
                                T();
                            } else if (!N().isShowing()) {
                                N().show();
                                PlayerContainerView2 playerContainerView8 = this.a0;
                                if (playerContainerView8 == null) {
                                    Intrinsics.h("playerContainer");
                                    throw null;
                                }
                                rp4.a(playerContainerView8, "EpisodePlayerActivity.showExitRetainLoading", 6);
                                h hVar2 = (h) D();
                                PlayletEntity playletEntity2 = ((h) D()).E;
                                String str = (playletEntity2 == null || (book_id = playletEntity2.getBook_id()) == null) ? "" : book_id;
                                EpisodeEntity episodeEntity3 = ((h) D()).F;
                                String str2 = (episodeEntity3 == null || (chapter_id = episodeEntity3.getChapter_id()) == null) ? "" : chapter_id;
                                RecommendBean recommendBean3 = ((h) D()).G0;
                                String str3 = (recommendBean3 == null || (exit_retain3 = recommendBean3.getExit_retain()) == null) ? "" : exit_retain3;
                                ma3 ma3Var = new ma3(this, i3);
                                hVar2.h("api/video/book/getExitRetain", new ks6(ma3Var, 29), new PlayerViewModel$getExitRetainBean$2(hVar2, str, str2, str3, new la3(this, i4), ma3Var, null));
                            }
                        }
                    } else {
                        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                        if (lVar.p0()) {
                            recommendBean = ((h) D()).G0;
                            if (recommendBean != null) {
                                exit_retain = recommendBean.getExit_retain();
                            } else {
                                exit_retain = null;
                            }
                            rv.S("PlayEpisode", "[Exit] exit retain=" + exit_retain);
                            recommendBean2 = ((h) D()).G0;
                            if (recommendBean2 != null) {
                                exit_retain2 = recommendBean2.getExit_retain();
                            } else {
                                exit_retain2 = null;
                            }
                            if (exit_retain2 != null) {
                                T();
                            } else {
                                T();
                            }
                        } else {
                            int iY = lVar.y();
                            EpisodeEntity episodeEntity4 = hVar.F;
                            if (iY >= (episodeEntity4 != null ? episodeEntity4.getUnlock_cost() : 0) || !hVar.N || os6.a.f(wq8.a(LandingPageActivity.class).getSimpleName()) || hVar.l1.getPay_mode() == 4 || hVar.l1.getPay_mode() == 5 || hVar.l1.getUnlock_flow() == 3) {
                                recommendBean = ((h) D()).G0;
                                if (recommendBean != null) {
                                    exit_retain = recommendBean.getExit_retain();
                                } else {
                                    exit_retain = null;
                                }
                                rv.S("PlayEpisode", "[Exit] exit retain=" + exit_retain);
                                recommendBean2 = ((h) D()).G0;
                                if (recommendBean2 != null) {
                                    exit_retain2 = recommendBean2.getExit_retain();
                                } else {
                                    exit_retain2 = null;
                                }
                                if (exit_retain2 != null) {
                                    T();
                                } else {
                                    T();
                                }
                            } else {
                                EpisodeEntity episodeEntity5 = hVar.F;
                                if (episodeEntity5 == null || episodeEntity5.getEarn_reward_guide() != 0) {
                                    EpisodeEntity episodeEntity6 = hVar.F;
                                    int adv_used_times = (episodeEntity6 == null || (advUnlock2 = episodeEntity6.getAdvUnlock()) == null) ? 0 : advUnlock2.getAdv_used_times();
                                    EpisodeEntity episodeEntity7 = hVar.F;
                                    if (adv_used_times >= ((episodeEntity7 == null || (advUnlock = episodeEntity7.getAdvUnlock()) == null) ? 0 : advUnlock.getAdv_limit_times())) {
                                        recommendBean = ((h) D()).G0;
                                        if (recommendBean != null) {
                                            exit_retain = recommendBean.getExit_retain();
                                        } else {
                                            exit_retain = null;
                                        }
                                        rv.S("PlayEpisode", "[Exit] exit retain=" + exit_retain);
                                        recommendBean2 = ((h) D()).G0;
                                        if (recommendBean2 != null) {
                                            exit_retain2 = recommendBean2.getExit_retain();
                                        } else {
                                            exit_retain2 = null;
                                        }
                                        if (exit_retain2 != null) {
                                            T();
                                        } else {
                                            T();
                                        }
                                    }
                                }
                                PlayerContainerView2 playerContainerView9 = this.a0;
                                if (playerContainerView9 == null) {
                                    Intrinsics.h("playerContainer");
                                    throw null;
                                }
                                rp4.a(playerContainerView9, "EpisodePlayerActivity.showEarnRewardDialog", 6);
                                PlayerContainerView2 playerContainerView10 = this.a0;
                                if (playerContainerView10 == null) {
                                    Intrinsics.h("playerContainer");
                                    throw null;
                                }
                                fea feaVar = playerContainerView10.t;
                                if (feaVar != null && feaVar.isShowing()) {
                                    fea feaVar2 = playerContainerView10.t;
                                    if (feaVar2 != null) {
                                        feaVar2.dismiss();
                                    }
                                    playerContainerView10.t = null;
                                }
                                Context context = playerContainerView10.getContext();
                                context.getClass();
                                fea feaVar3 = new fea(context, playerContainerView10.getMViewModel().F, null, null);
                                playerContainerView10.t = feaVar3;
                                feaVar3.show();
                                String strD1 = mq5.d0(System.currentTimeMillis());
                                strD1.getClass();
                                String strD2 = mq5.d0(System.currentTimeMillis());
                                strD2.getClass();
                                com.newleaf.app.android.victor.util.g.u0(com.newleaf.app.android.victor.util.g.D(strD2) + 1, strD1);
                            }
                        }
                    }
                } else {
                    PlayletEntity playletEntity3 = ((h) D()).E;
                    String book_id3 = playletEntity3 != null ? playletEntity3.getBook_id() : null;
                    book_id3.getClass();
                    if (NoticeDaoRepository.INSTANCE.getInstance().queryNoticeWithBookId(book_id3) != null) {
                        h hVar3 = (h) D();
                        com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
                        strD0 = mq5.d0(System.currentTimeMillis());
                        strD0.getClass();
                        if (com.newleaf.app.android.victor.util.g.D(strD0) < com.newleaf.app.android.victor.manager.k.k.r().getRewards_guide_limit_count()) {
                            recommendBean = ((h) D()).G0;
                            if (recommendBean != null) {
                                exit_retain = recommendBean.getExit_retain();
                            } else {
                                exit_retain = null;
                            }
                            rv.S("PlayEpisode", "[Exit] exit retain=" + exit_retain);
                            recommendBean2 = ((h) D()).G0;
                            if (recommendBean2 != null) {
                                exit_retain2 = recommendBean2.getExit_retain();
                            } else {
                                exit_retain2 = null;
                            }
                            if (exit_retain2 != null) {
                                T();
                            } else {
                                T();
                            }
                        } else {
                            recommendBean = ((h) D()).G0;
                            if (recommendBean != null) {
                                exit_retain = recommendBean.getExit_retain();
                            } else {
                                exit_retain = null;
                            }
                            rv.S("PlayEpisode", "[Exit] exit retain=" + exit_retain);
                            recommendBean2 = ((h) D()).G0;
                            if (recommendBean2 != null) {
                                exit_retain2 = recommendBean2.getExit_retain();
                            } else {
                                exit_retain2 = null;
                            }
                            if (exit_retain2 != null) {
                                T();
                            } else {
                                T();
                            }
                        }
                    } else {
                        this.V = true;
                        PlayerContainerView2 playerContainerView11 = this.a0;
                        if (playerContainerView11 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        rp4.a(playerContainerView11, "EpisodePlayerActivity.exitTrailerSubscribe", 6);
                        if (cVar.d() && cVar.l()) {
                            finish();
                        } else {
                            PlayletEntity playletEntity4 = ((h) D()).E;
                            Long lValueOf = playletEntity4 != null ? Long.valueOf(playletEntity4.getOnline_count_down()) : null;
                            lValueOf.getClass();
                            if (lValueOf.longValue() > 0) {
                                PlayletEntity playletEntity5 = ((h) D()).E;
                                book_id2 = playletEntity5 != null ? playletEntity5.getBook_id() : null;
                                book_id2.getClass();
                                int i7 = 2;
                                ma3 ma3Var2 = new ma3(this, i7);
                                if (com.newleaf.app.android.victor.notice.c.f.add(book_id2)) {
                                    cVar.c = com.newleaf.app.android.victor.notice.c.s(book_id2, ma3Var2);
                                    Lazy lazy2 = com.newleaf.app.android.victor.notice.a.d;
                                    NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(book_id2);
                                    int couponStatus = noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponStatus() : 0;
                                    boolean zD = cVar.d();
                                    Activity activity = cVar.b;
                                    if (zD) {
                                        activity.getClass();
                                        n67 n67Var = new n67(activity, 5, 5, couponStatus);
                                        n67Var.m = new p67(cVar, book_id2, n67Var, i4);
                                        n67Var.l = new q67(cVar, book_id2, i7);
                                        n67Var.n = new o67(cVar, i6);
                                        n67Var.show();
                                    } else if (cVar.l()) {
                                        activity.getClass();
                                        n67 n67Var2 = new n67(activity, 4, 5, couponStatus);
                                        n67Var2.m = new p67(cVar, book_id2, n67Var2, i6);
                                        n67Var2.l = new q67(cVar, book_id2, i6);
                                        n67Var2.n = new o67(cVar, i2);
                                        n67Var2.show();
                                    } else {
                                        activity.getClass();
                                        n67 n67Var3 = new n67(activity, 3, 5, couponStatus);
                                        n67Var3.m = new p67(cVar, book_id2, n67Var3, i2);
                                        n67Var3.l = new p67(cVar, book_id2, n67Var3, i7);
                                        n67Var3.n = new o67(cVar, i7);
                                        n67Var3.show();
                                    }
                                } else {
                                    ma3Var2.invoke(Boolean.FALSE);
                                }
                            } else if (cVar.d()) {
                                finish();
                            } else {
                                PlayletEntity playletEntity6 = ((h) D()).E;
                                book_id2 = playletEntity6 != null ? playletEntity6.getBook_id() : null;
                                book_id2.getClass();
                                cVar.p(book_id2, new ma3(this, i5));
                            }
                        }
                    }
                }
                ((h) D()).F0 = false;
            }
        }
    }

    public final void R() {
        Boolean boolValueOf;
        int i2;
        int i3;
        if (((h) D()).F1 != 2) {
            return;
        }
        setRequestedOrientation(0);
        Configuration configuration = new Configuration(getResources().getConfiguration());
        configuration.orientation = 2;
        int i4 = configuration.screenWidthDp;
        if (i4 > 0 && (i3 = configuration.screenHeightDp) > 0 && i4 < i3) {
            configuration.screenWidthDp = i3;
            configuration.screenHeightDp = i4;
        }
        int i5 = configuration.screenWidthDp;
        if (i5 <= 0 || (i2 = configuration.screenHeightDp) <= 0) {
            boolValueOf = Boolean.TRUE;
        } else {
            boolValueOf = Boolean.valueOf(i5 > i2);
        }
        r32.m = boolValueOf;
    }

    public final void S() {
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.postDelayed(new qo2(this, 9), 200L);
        }
        setRequestedOrientation(1);
        if (getResources().getConfiguration().orientation != 1) {
            getResources().getConfiguration().orientation = 1;
            createConfigurationContext(getResources().getConfiguration());
            getResources().updateConfiguration(getResources().getConfiguration(), getResources().getDisplayMetrics());
            z69.p();
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x009b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    public final void T() {
        boolean z;
        String book_id;
        String book_id2;
        RecommendData exitRecommend;
        String book_id3;
        EpisodeEntity episodeEntity;
        String chapter_id;
        CatalogBean catalogBean;
        String chapter_id2;
        PlayerContainerView2 playerContainerView2;
        String chapter_id3;
        String trigger_chapter_id;
        RecommendData exitRecommend2;
        RecommendData exitRecommend3;
        RecommendData exitRecommend4;
        int i2 = 3;
        String str = "";
        if (((h) D()).r1) {
            h hVar = (h) D();
            if (hVar.F == null || hVar.t.isEmpty()) {
                z = false;
            } else {
                RecommendBean recommendBean = hVar.G0;
                if (ji1.s((recommendBean == null || (exitRecommend4 = recommendBean.getExitRecommend()) == null) ? null : exitRecommend4.getBooks())) {
                    z = false;
                } else {
                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                    String strD0 = mq5.d0(System.currentTimeMillis());
                    strD0.getClass();
                    EpisodeEntity episodeEntity2 = hVar.F;
                    if (episodeEntity2 == null || (book_id3 = episodeEntity2.getBook_id()) == null) {
                        book_id3 = "";
                    }
                    int iC = com.newleaf.app.android.victor.util.g.C(strD0, book_id3);
                    RecommendBean recommendBean2 = hVar.G0;
                    if (iC >= ((recommendBean2 == null || (exitRecommend3 = recommendBean2.getExitRecommend()) == null) ? 3 : exitRecommend3.getExit_recommend_num())) {
                        episodeEntity = hVar.F;
                        if (episodeEntity != null) {
                            chapter_id = episodeEntity.getChapter_id();
                        } else {
                            chapter_id = null;
                        }
                        catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                        if (catalogBean != null) {
                            chapter_id2 = catalogBean.getChapter_id();
                        } else {
                            chapter_id2 = null;
                        }
                        if (Intrinsics.b(chapter_id, chapter_id2) || hVar.F0) {
                            playerContainerView2 = this.a0;
                            if (playerContainerView2 != null) {
                                Intrinsics.h("playerContainer");
                                throw null;
                            }
                            if (!playerContainerView2.o0()) {
                                z = true;
                            }
                        }
                    } else {
                        EpisodeEntity episodeEntity3 = hVar.F;
                        if (episodeEntity3 == null || (chapter_id3 = episodeEntity3.getChapter_id()) == null) {
                            chapter_id3 = "";
                        }
                        int iM = hVar.M(chapter_id3);
                        RecommendBean recommendBean3 = hVar.G0;
                        if (recommendBean3 == null || (exitRecommend2 = recommendBean3.getExitRecommend()) == null || (trigger_chapter_id = exitRecommend2.getTrigger_chapter_id()) == null) {
                            trigger_chapter_id = "";
                        }
                        if (iM < hVar.M(trigger_chapter_id)) {
                            episodeEntity = hVar.F;
                            if (episodeEntity != null) {
                                chapter_id = episodeEntity.getChapter_id();
                            } else {
                                chapter_id = null;
                            }
                            catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                            if (catalogBean != null) {
                                chapter_id2 = catalogBean.getChapter_id();
                            } else {
                                chapter_id2 = null;
                            }
                            if (Intrinsics.b(chapter_id, chapter_id2)) {
                                playerContainerView2 = this.a0;
                                if (playerContainerView2 != null) {
                                    Intrinsics.h("playerContainer");
                                    throw null;
                                }
                                if (!playerContainerView2.o0()) {
                                    z = true;
                                }
                            } else {
                                playerContainerView2 = this.a0;
                                if (playerContainerView2 != null) {
                                    Intrinsics.h("playerContainer");
                                    throw null;
                                }
                                if (!playerContainerView2.o0()) {
                                    z = true;
                                }
                            }
                        } else {
                            playerContainerView2 = this.a0;
                            if (playerContainerView2 != null) {
                                Intrinsics.h("playerContainer");
                                throw null;
                            }
                            if (!playerContainerView2.o0()) {
                                z = true;
                            }
                        }
                    }
                    z = false;
                }
            }
        } else {
            z = false;
        }
        com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        int iIntValue = g58Var.b(Integer.MAX_VALUE, "exit_recommend_interval_time").intValue();
        if (z) {
            RecommendBean recommendBean4 = ((h) D()).G0;
            if (iIntValue > ((recommendBean4 == null || (exitRecommend = recommendBean4.getExitRecommend()) == null) ? 0 : exitRecommend.getPop_interval_num())) {
                g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
                if (g58Var2 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var2.h(1, "exit_recommend_interval_time");
                if (!u8b.m(this)) {
                    PlayerContainerView2 playerContainerView3 = this.a0;
                    if (playerContainerView3 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    getLifecycle().getClass();
                    playerContainerView3.f1(false, true);
                    playerContainerView3.y0();
                    playerContainerView3.getMViewModel().v0();
                    ExitRecommendV3Dialog exitRecommendV3Dialog = playerContainerView3.g;
                    if (exitRecommendV3Dialog != null && exitRecommendV3Dialog.d) {
                        exitRecommendV3Dialog.dismissAllowingStateLoss();
                        playerContainerView3.g = null;
                    }
                    if (playerContainerView3.getMViewModel().F == null || playerContainerView3.getMViewModel().G0 == null) {
                        return;
                    }
                    playerContainerView3.playerLayoutManager.e = false;
                    ExitRecommendV3Dialog exitRecommendV3Dialog2 = new ExitRecommendV3Dialog();
                    playerContainerView3.g = exitRecommendV3Dialog2;
                    Bundle bundle = new Bundle();
                    RecommendBean recommendBean5 = playerContainerView3.getMViewModel().G0;
                    bundle.putSerializable("extra_param_recommend_bean", recommendBean5 != null ? recommendBean5.getExitRecommend() : null);
                    bundle.putSerializable("extra_param_current_entity", playerContainerView3.getMViewModel().F);
                    bundle.putString("play_trace_id", playerContainerView3.getMViewModel().R0);
                    exitRecommendV3Dialog2.setArguments(bundle);
                    ExitRecommendV3Dialog exitRecommendV3Dialog3 = playerContainerView3.g;
                    if (exitRecommendV3Dialog3 != null) {
                        exitRecommendV3Dialog3.f2207h = new wv7(playerContainerView3, i2);
                    }
                    if (exitRecommendV3Dialog3 != null) {
                        exitRecommendV3Dialog3.j = new tv7(playerContainerView3, 12);
                    }
                    if (exitRecommendV3Dialog3 != null) {
                        Context context = playerContainerView3.getContext();
                        context.getClass();
                        w supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        exitRecommendV3Dialog3.x(supportFragmentManager);
                    }
                    String strD1 = mq5.d0(System.currentTimeMillis());
                    strD1.getClass();
                    EpisodeEntity episodeEntity4 = playerContainerView3.getMViewModel().F;
                    if (episodeEntity4 == null || (book_id = episodeEntity4.getBook_id()) == null) {
                        book_id = "";
                    }
                    String strD2 = mq5.d0(System.currentTimeMillis());
                    strD2.getClass();
                    EpisodeEntity episodeEntity5 = playerContainerView3.getMViewModel().F;
                    if (episodeEntity5 != null && (book_id2 = episodeEntity5.getBook_id()) != null) {
                        str = book_id2;
                    }
                    int iC2 = com.newleaf.app.android.victor.util.g.C(strD2, str) + 1;
                    g58 g58Var3 = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var3 != null) {
                        g58Var3.h(iC2, dv9.k(strD1, "_", book_id, "_play_exit_recommend_time_by_day"));
                        return;
                    } else {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                }
            } else {
                int i3 = iIntValue + 1;
                g58 g58Var4 = com.newleaf.app.android.victor.util.g.b;
                if (g58Var4 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var4.h(i3, "exit_recommend_interval_time");
            }
        }
        rv.S("PlayEpisode", "[Exit] no need show exit recommend");
        finish();
    }

    public final void U(Function0 function0) {
        PlayletEntity playletEntity = ((h) D()).E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        String str = book_id == null ? "" : book_id;
        PlayletEntity playletEntity2 = ((h) D()).E;
        String t_book_id = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
        String str2 = t_book_id == null ? "" : t_book_id;
        EpisodeEntity episodeEntity = ((h) D()).F;
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        String str3 = chapter_id == null ? "" : chapter_id;
        EpisodeEntity episodeEntity2 = ((h) D()).F;
        int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
        String str4 = ((h) D()).R0;
        String str5 = ((h) D()).x1;
        PlayletEntity playletEntity3 = ((h) D()).E;
        Integer book_source = playletEntity3 != null ? playletEntity3.getBook_source() : null;
        CopyOnWriteArrayList copyOnWriteArrayList = ((h) D()).t;
        PlayletEntity playletEntity4 = ((h) D()).E;
        com.newleaf.app.android.victor.lottery.a.f(this, str, str2, str3, serial_number, str4, str5, book_source, com.newleaf.app.android.victor.lottery.a.a(copyOnWriteArrayList, playletEntity4 != null ? Integer.valueOf(playletEntity4.getChapter_count()) : null), new EpisodePlayerActivity$showLotteryAfterPayment$2(D()), new ih1(3, function0));
    }

    @Override // defpackage.uc
    public final void d(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        StringBuilder sbO = dv9.o("[Ad] ", K(str, str2, null), "EpisodePlayerActivity: onAdClicked  adUnitId:", str, " type= ");
        sbO.append(str2);
        rv.r("PlayEpisode", sbO.toString());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    @Override // android.app.Activity
    public final void finish() {
        boolean deepLinkRefreshHallSwitch;
        boolean z;
        PlayExitScene playExitScene;
        PlayerContainerView2 playerContainerView2 = this.a0;
        if (playerContainerView2 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        playerContainerView2.X();
        setResult(101);
        oq7 oq7Var = ((h) D()).w1;
        oq7Var.getClass();
        if (getTaskId() != oq7Var.d) {
            finishAndRemoveTask();
        } else {
            super.finish();
        }
        if (((h) D()).f2 != null) {
            LiveEventBus.get(EventBusConfigKt.EVENT_DEEPLINK_READ_BACK_DISCOVER_JUMP_CHANNEL).post(((h) D()).f2);
        }
        long jCurrentTimeMillis = ((h) D()).S > 0 ? System.currentTimeMillis() - ((h) D()).S : 0L;
        rv.S("PlayEpisode", "[Exit] EpisodePlayerActivity finish stayDuration=" + jCurrentTimeMillis);
        if (!((h) D()).R) {
            if (((h) D()).T <= 0 || jCurrentTimeMillis < ((long) ((h) D()).T) * 1000) {
                deepLinkRefreshHallSwitch = false;
            } else {
                z = true;
            }
            Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER);
            String str = this.H;
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            long jI = com.newleaf.app.android.victor.util.g.i();
            if (((h) D()).R) {
                playExitScene = PlayExitScene.DEEPLINK;
            } else {
                playExitScene = PlayExitScene.NONE;
            }
            observable.post(new qs7(str, jI, playExitScene, 1, z));
            com.newleaf.app.android.victor.util.g.Y();
            lt8.a.f2314i = null;
        }
        UserSysConfigInfo userSysConfigInfoT = com.newleaf.app.android.victor.manager.k.k.t();
        deepLinkRefreshHallSwitch = userSysConfigInfoT != null ? userSysConfigInfoT.getDeepLinkRefreshHallSwitch() : true;
        z = deepLinkRefreshHallSwitch;
        Observable<Object> observable2 = LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER);
        String str2 = this.H;
        com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
        long jI2 = com.newleaf.app.android.victor.util.g.i();
        if (((h) D()).R) {
            playExitScene = PlayExitScene.DEEPLINK;
        } else {
            playExitScene = PlayExitScene.NONE;
        }
        observable2.post(new qs7(str2, jI2, playExitScene, 1, z));
        com.newleaf.app.android.victor.util.g.Y();
        lt8.a.f2314i = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    @Override // defpackage.uc
    public final void h(String str, String str2, AdFormat adFormat) {
        Integer numValueOf;
        str.getClass();
        str2.getClass();
        adFormat.getClass();
        StringBuilder sbO = dv9.o("[Ad] ", K(str, str2, null), "EpisodePlayerActivity: onAdDismissedFullScreenContent adUnitId:", str, "  type= ");
        sbO.append(str2);
        rv.r("PlayEpisode", sbO.toString());
        lk6 lk6VarD = mb1.d("ad_dismiss_callback", new ub1("EpisodePlayerActivity", 0, "onAdDismissedFullScreenContent", ApmScene.AD));
        try {
            this.E.remove(str);
            if (adFormat == AdFormat.REWARDED) {
                long j = this.Q;
                boolean z = this.P;
                if (j <= 0 || z || !os6.a.h()) {
                    numValueOf = null;
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                    if (jElapsedRealtime < 0) {
                        jElapsedRealtime = 0;
                    }
                    long j2 = jElapsedRealtime / 1000;
                    if (j2 > 2147483647L) {
                        j2 = 2147483647L;
                    }
                    int i2 = (int) j2;
                    numValueOf = Integer.valueOf(i2);
                    int ad_play_min_time = com.newleaf.app.android.victor.manager.k.k.r().getAd_play_min_time();
                    if (ad_play_min_time <= 0) {
                        ad_play_min_time = 60;
                    }
                    if (i2 < ad_play_min_time) {
                        numValueOf = null;
                    }
                }
                if (this.P) {
                    ((h) D()).b.setValue(1);
                    h hVar = (h) D();
                    mr6 mr6Var = h.h2;
                    hVar.u0(null, null);
                } else if (numValueOf != null) {
                    ((h) D()).b.setValue(1);
                    ((h) D()).u0(numValueOf, 1);
                }
                this.Q = 0L;
                this.P = false;
            } else if (adFormat == AdFormat.INTERSTITIAL) {
                PlayerContainerView2 playerContainerView2 = this.a0;
                if (playerContainerView2 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                ExitRecommendDialog recommendFragment = playerContainerView2.getRecommendFragment();
                if (recommendFragment != null && recommendFragment.d) {
                    PlayerContainerView2 playerContainerView3 = this.a0;
                    if (playerContainerView3 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    ExitRecommendDialog recommendFragment2 = playerContainerView3.getRecommendFragment();
                    if (recommendFragment2 != null) {
                        recommendFragment2.dismissAllowingStateLoss();
                    }
                    rv.S("PlayEpisode", "[Ad][Exit] onAdDismissedFullScreenContent show exit recommend finish");
                    finish();
                }
            }
            Unit unit = Unit.a;
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
        } catch (Throwable th) {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
            throw th;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        b72 b72Var = xi9.a;
        xi9.b(i2, i3, intent);
        if (i3 == 101) {
            if (intent != null ? intent.getBooleanExtra("isLoginNewUser", true) : true) {
                U(new la3(this, 7));
                return;
            }
            return;
        }
        if (i2 == 64206) {
            PlayerContainerView2 playerContainerView2 = this.a0;
            if (playerContainerView2 == null) {
                Intrinsics.h("playerContainer");
                throw null;
            }
            v facebookLoginCallback = playerContainerView2.getFacebookLoginCallback();
            if (facebookLoginCallback != null) {
                ((com.facebook.internal.h) facebookLoginCallback).a(i2, i3, intent);
                return;
            }
            return;
        }
        if (i3 == 10011) {
            U(new la3(this, 8));
            return;
        }
        if (i3 == 105) {
            PlayerContainerView2 playerContainerView3 = this.a0;
            if (playerContainerView3 != null) {
                playerContainerView3.K();
            } else {
                Intrinsics.h("playerContainer");
                throw null;
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        PlayerContainerView2 playerContainerView2 = this.a0;
        if (playerContainerView2 != null) {
            playerContainerView2.onConfigurationChanged(configuration);
        } else {
            Intrinsics.h("playerContainer");
            throw null;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            e16 e16Var = e16.a;
            e16.f(this);
        }
        if (!xxa.a.b()) {
            getWindow().addFlags(8192);
        }
        getWindow().addFlags(128);
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        try {
            t07.c(applicationContext);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        t07.f.observe(this, new f0(25, new ma3(this, 0)));
        r34.g(getOnBackPressedDispatcher(), this, new ma3(this, 6));
        getOnBackPressedDispatcher().a(this, this.b0);
        lt8.a.i1(ji1.b(this));
        try {
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            List<Fragment> listF = getSupportFragmentManager().c.f();
            listF.getClass();
            for (Fragment fragment : listF) {
                if (fragment instanceof DialogFragment) {
                    aVar.k(fragment);
                }
            }
            aVar.f(false);
        } catch (Exception e2) {
            e2.printStackTrace();
            rv.C("PlayEpisode", "[Init] remove last fragment exception=" + e2);
        }
        AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
        com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.ENTER_PLAY_PAGE);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ApmScene apmScene = ApmScene.PLAYER;
        String str = "EpisodePlayerActivity";
        int i2 = 0;
        String str2 = "onDestroy";
        lk6 lk6VarD = mb1.d("player_destroy_core", new ub1(str, i2, str2, apmScene));
        try {
            PlayerContainerView2 playerContainerView2 = this.a0;
            if (playerContainerView2 != null) {
                playerContainerView2.X();
            }
            yi.a();
            Unit unit = Unit.a;
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
            lk6 lk6VarD2 = mb1.d("player_destroy_cleanup", new ub1(str, i2, str2, apmScene));
            try {
                Lazy lazy = com.newleaf.app.android.victor.ad.g.u;
                n39.o().p();
                com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                com.newleaf.app.android.victor.ad.mapleAd.a.n();
                if (this.A != null) {
                    try {
                        if (N().isShowing()) {
                            N().dismiss();
                        }
                    } catch (Exception unused) {
                    }
                }
                rv.S("PlayEpisode", "[Lifecycle] EpisodePlayerActivity onDestroy");
                Unit unit2 = Unit.a;
                lk6VarD2.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                super.onDestroy();
                qc9 qc9Var = qc9.a;
                qc9.c();
            } catch (Throwable th) {
                lk6VarD2.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                throw th;
            }
        } catch (Throwable th2) {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Code duplicated, block: B:60:0x016a  */
    /* JADX WARN: Code duplicated, block: B:61:0x018c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0190  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e7  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        EpisodeEntity episodeEntity;
        PlayerContainerView2 playerContainerView2;
        PlayerContainerView2 playerContainerView3;
        StartPlay startPlay;
        intent.getClass();
        super.onNewIntent(intent);
        if (this.A == null || this.a0 == null) {
            rv.C("PlayEpisode", "[Lifecycle] ignore onNewIntent: player page not ready or finishing");
            return;
        }
        String stringExtra = intent.getStringExtra("book_id");
        String stringExtra2 = intent.getStringExtra("page_from");
        if (stringExtra2 != null) {
            if (StringsKt.V(stringExtra2)) {
                stringExtra2 = null;
            }
            if (stringExtra2 != null) {
                ((h) D()).B1 = stringExtra2;
            }
        }
        ((h) D()).I = intent.getIntExtra("shelf_id", 0);
        h hVar = (h) D();
        String stringExtra3 = intent.getStringExtra("play_trace_id");
        if (stringExtra3 == null) {
            stringExtra3 = ((h) D()).R0;
        }
        stringExtra3.getClass();
        hVar.R0 = stringExtra3;
        String str = ((h) D()).S0;
        h hVar2 = (h) D();
        String stringExtra4 = intent.getStringExtra("play_list_id");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        if (!Intrinsics.b(hVar2.S0, stringExtra4)) {
            hVar2.g.setValue(null);
            hVar2.m = SystemClock.elapsedRealtime();
        }
        hVar2.S0 = stringExtra4;
        ((h) D()).P = intent.getBooleanExtra("is_from_deeplink", false);
        ((h) D()).Q = intent.getBooleanExtra("is_from_push", false);
        ((h) D()).R = ((h) D()).P;
        ((h) D()).U = false;
        ((h) D()).x1 = intent.getStringExtra("report_info");
        if (!((h) D()).w1.e(this)) {
            S();
        }
        if (stringExtra != null && stringExtra.length() > 0) {
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            bVar.getClass();
            bVar.C = stringExtra;
        }
        if (stringExtra == null) {
            if (!Intrinsics.b(str, ((h) D()).S0) && xxa.a.h0()) {
                ((h) D()).D0();
            }
            if (intent.getBooleanExtra("needReload", false)) {
                playerContainerView3 = this.a0;
                if (playerContainerView3 != null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                playerContainerView3.H0(true);
                h hVar3 = (h) D();
                PlayletEntity playletEntity = ((h) D()).E;
                playletEntity.getClass();
                h.h0(hVar3, playletEntity.getBook_id(), true, false, 0, 8);
            } else {
                episodeEntity = ((h) D()).F;
                if (episodeEntity != null || episodeEntity.getIs_lock() != 1 || ((h) D()).X()) {
                    playerContainerView2 = this.a0;
                    if (playerContainerView2 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    playerContainerView2.H0(true);
                }
            }
        } else {
            PlayletEntity playletEntity2 = ((h) D()).E;
            if (stringExtra.equals(playletEntity2 != null ? playletEntity2.getBook_id() : null)) {
                if (!Intrinsics.b(str, ((h) D()).S0)) {
                    ((h) D()).D0();
                }
                if (intent.getBooleanExtra("needReload", false)) {
                    playerContainerView3 = this.a0;
                    if (playerContainerView3 != null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    playerContainerView3.H0(true);
                    h hVar4 = (h) D();
                    PlayletEntity playletEntity3 = ((h) D()).E;
                    playletEntity3.getClass();
                    h.h0(hVar4, playletEntity3.getBook_id(), true, false, 0, 8);
                } else {
                    episodeEntity = ((h) D()).F;
                    if (episodeEntity != null) {
                        playerContainerView2 = this.a0;
                        if (playerContainerView2 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        playerContainerView2.H0(true);
                    } else {
                        playerContainerView2 = this.a0;
                        if (playerContainerView2 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        playerContainerView2.H0(true);
                    }
                }
            } else {
                if (((h) D()).I == 95100) {
                    ((h) D()).s1 = stringExtra;
                } else {
                    ((h) D()).s1 = "";
                }
                try {
                    startPlay = (StartPlay) intent.getSerializableExtra("start_play");
                } catch (Throwable unused) {
                    startPlay = null;
                }
                this.T = startPlay;
                PlayerContainerView2 playerContainerView4 = this.a0;
                if (playerContainerView4 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                rp4.b(playerContainerView4, stringExtra, startPlay, 8);
            }
        }
        PlayerContainerView2 playerContainerView5 = this.a0;
        if (playerContainerView5 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        EpisodeVoteDialog u = playerContainerView5.getU();
        if (u == null || !u.c) {
            return;
        }
        PlayerContainerView2 playerContainerView6 = this.a0;
        if (playerContainerView6 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        EpisodeVoteDialog u2 = playerContainerView6.getU();
        if (u2 != null) {
            try {
                px8 px8Var = Result.Companion;
                u2.F(true);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        PlayletEntity playletEntity;
        to4 to4Var;
        super.onPause();
        if (((h) D()).w1.e(this)) {
            lt8.a.s1("PIP");
            return;
        }
        this.Y.removeMessages(this.F);
        ((h) D()).v0();
        ((h) D()).w0(true);
        if (!isFinishing()) {
            ApmScene apmScene = ApmScene.PLAYER;
            String str = "EpisodePlayerActivity";
            int i2 = 0;
            String str2 = "onPause";
            lk6 lk6VarD = mb1.d("player_ima_pause", new ub1(str, i2, str2, apmScene));
            try {
                Lazy lazy = wo4.r;
                to4 to4Var2 = te6.h0().j;
                if (to4Var2 != null) {
                    to4Var2.a();
                }
                PlayerContainerView2 playerContainerView2 = this.a0;
                if (playerContainerView2 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                go4 n = playerContainerView2.getN();
                if (n != null && (to4Var = n.k) != null) {
                    to4Var.a();
                    Unit unit = Unit.a;
                }
                lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                lk6 lk6VarD2 = mb1.d("player_container_pause", new ub1(str, i2, str2, apmScene));
                try {
                    PlayerContainerView2 playerContainerView3 = this.a0;
                    if (playerContainerView3 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    rp4.a(playerContainerView3, "EpisodePlayerActivity.onPause", 6);
                    Unit unit2 = Unit.a;
                    lk6VarD2.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                } catch (Throwable th) {
                    lk6VarD2.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                    throw th;
                }
            } catch (Throwable th2) {
                lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                throw th2;
            }
        }
        PlayerContainerView2 playerContainerView4 = this.a0;
        if (playerContainerView4 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        playerContainerView4.t0();
        EpisodeEntity episodeEntityK = ((h) D()).K();
        if (episodeEntityK != null) {
            if (((h) D()).w || episodeEntityK.getStatus() == 3 || !((h) D()).Y() || !Intrinsics.b(((h) D()).b0.getValue(), Boolean.TRUE) || ((playletEntity = ((h) D()).E) != null && playletEntity.getStatus() == 2)) {
                PlayerContainerView2 playerContainerView5 = this.a0;
                if (playerContainerView5 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                EpisodeEntity episodeEntityK2 = playerContainerView5.getMViewModel().K();
                if (playerContainerView5.getMViewModel().E != null && episodeEntityK2 != null && episodeEntityK2.getIs_lock() != 1) {
                    Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.c(null, null, null, new PlayerContainerView2$deleteCachedBook$1(playerContainerView5, episodeEntityK2, null));
                }
            } else {
                PlayerContainerView2 playerContainerView6 = this.a0;
                if (playerContainerView6 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                playerContainerView6.M(true);
            }
        }
        ((h) D()).g("chap_play_scene", "player");
        rv.S("PlayEpisode", "[Lifecycle] EpisodePlayerActivity onPause");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        View view;
        View view2;
        configuration.getClass();
        super.onPictureInPictureModeChanged(z, configuration);
        rv.S("PlayEpisode", "[Lifecycle] onPictureInPictureModeChanged isInPictureInPictureMode=" + z + " ,lifecycle=" + getLifecycle().b());
        z69.p();
        oq7 oq7Var = ((h) D()).w1;
        oq7Var.j = false;
        oq7Var.k = null;
        if (z) {
            bq7.b = false;
        } else {
            TextureView textureView = oq7Var.f3831h;
            if (textureView != null) {
                Object tag = textureView.getTag(R.id.pip_listen_layout_change);
                if (tag instanceof ViewTreeObserver.OnGlobalLayoutListener) {
                    textureView.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) tag);
                    textureView.setTag(R.id.pip_listen_layout_change, null);
                }
            }
        }
        oq7Var.f3832i = z;
        if (z) {
            x20.M(this, getLifecycle());
            ((wu7) C()).q.setNeedShowBack(false);
            mi1 mi1Var = ((wu7) C()).q.s;
            if (mi1Var != null && (view2 = mi1Var.d) != null) {
                view2.setVisibility(8);
            }
            PlayerContainerView2 playerContainerView2 = this.a0;
            if (playerContainerView2 != null) {
                playerContainerView2.c0();
                return;
            } else {
                Intrinsics.h("playerContainer");
                throw null;
            }
        }
        if (getLifecycle().b() != Lifecycle$State.CREATED) {
            ((wu7) C()).q.setNeedShowBack(true);
            mi1 mi1Var2 = ((wu7) C()).q.s;
            if (mi1Var2 != null && (view = mi1Var2.d) != null) {
                view.setVisibility(0);
            }
            PlayerContainerView2 playerContainerView3 = this.a0;
            if (playerContainerView3 != null) {
                playerContainerView3.d0();
                return;
            } else {
                Intrinsics.h("playerContainer");
                throw null;
            }
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        EpisodeEntity episodeEntity = ((h) D()).F;
        String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        String str = book_id;
        EpisodeEntity episodeEntity2 = ((h) D()).F;
        int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
        PlayerContainerView2 playerContainerView4 = this.a0;
        if (playerContainerView4 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        String strValueOf = String.valueOf(playerContainerView4.getViewModel().u1);
        PlayerContainerView2 playerContainerView5 = this.a0;
        if (playerContainerView5 == null) {
            Intrinsics.h("playerContainer");
            throw null;
        }
        cVar.z0(serial_number, (int) (playerContainerView5.getPlayerPositionTime() / 1000.0f), "close", str, strValueOf);
        L();
        onPause();
        rv.S("PlayEpisode", "[Lifecycle][Exit] onPictureInPictureModeChanged finish when click close button in pip mode");
        finish();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        boolean z;
        to4 to4Var;
        xw3 xw3Var;
        ai aiVar = this.Y;
        super.onResume();
        String str = "EpisodePlayerActivity";
        int i2 = 0;
        String str2 = "onResume";
        lk6 lk6VarD = mb1.d("player_resume_restore_state", new ub1(str, i2, str2, ApmScene.PLAYER));
        try {
            R();
            try {
                if (AppConfig.INSTANCE.getDensity() != getResources().getDisplayMetrics().density) {
                    abc.I(this);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            ((h) D()).v1.a();
            Unit unit = Unit.a;
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
            AppConfig appConfig = AppConfig.INSTANCE;
            rv.S("PlayEpisode", "[Lifecycle] EpisodePlayerActivity onResume initAliPlayerSDK = " + appConfig.getInitAliPlayerSDK() + " ,initTTVPlayerSDK = " + appConfig.getInitTTVPlayerSDK());
            ApmScene apmScene = ApmScene.PLAYER;
            lk6 lk6VarD2 = mb1.d("player_container_resume", new ub1(str, i2, str2, apmScene));
            try {
                if (this.G) {
                    z = false;
                } else {
                    PlayerContainerView2 playerContainerView2 = this.a0;
                    if (playerContainerView2 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    ExitRecommendDialog recommendFragment = playerContainerView2.getRecommendFragment();
                    z = true;
                    if (recommendFragment == null || !recommendFragment.d) {
                        PlayerContainerView2 playerContainerView3 = this.a0;
                        if (playerContainerView3 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        fea t = playerContainerView3.getT();
                        if ((t == null || !t.isShowing()) && (((xw3Var = this.Z) == null || !xw3Var.isShowing()) && !this.V && ji1.w(this))) {
                            PlayerContainerView2 playerContainerView4 = this.a0;
                            if (playerContainerView4 == null) {
                                Intrinsics.h("playerContainer");
                                throw null;
                            }
                            if (!playerContainerView4.q0() && !((h) D()).q1 && !((h) D()).P().isEmpty()) {
                                PlayerContainerView2 playerContainerView5 = this.a0;
                                if (playerContainerView5 == null) {
                                    Intrinsics.h("playerContainer");
                                    throw null;
                                }
                                go4 n = playerContainerView5.getN();
                                if (n == null || !n.l.z) {
                                    Lazy lazy = wo4.r;
                                    if (!te6.h0().q.z) {
                                        PlayerContainerView2 playerContainerView6 = this.a0;
                                        if (playerContainerView6 == null) {
                                            Intrinsics.h("playerContainer");
                                            throw null;
                                        }
                                        if (!Intrinsics.b(playerContainerView6.getVipSubscribeDialogStatus(), Boolean.TRUE)) {
                                            PlayerContainerView2 playerContainerView7 = this.a0;
                                            if (playerContainerView7 == null) {
                                                Intrinsics.h("playerContainer");
                                                throw null;
                                            }
                                            EpisodeVoteDialog u = playerContainerView7.getU();
                                            if (u != null && u.c) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z = false;
                }
                if (this.W && z) {
                    this.W = false;
                    PlayerContainerView2 playerContainerView8 = this.a0;
                    if (playerContainerView8 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    playerContainerView8.setUserPauseStatus(false);
                }
                PlayerContainerView2 playerContainerView9 = this.a0;
                if (playerContainerView9 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                if (!playerContainerView9.getIsUserPause() && z) {
                    PlayerContainerView2 playerContainerView10 = this.a0;
                    if (playerContainerView10 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    rp4.c(playerContainerView10, false, null, false, 7);
                }
                PlayerContainerView2 playerContainerView11 = this.a0;
                if (playerContainerView11 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                playerContainerView11.K0();
                PlayerContainerView2 playerContainerView12 = this.a0;
                if (playerContainerView12 == null) {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
                playerContainerView12.u0();
                lk6VarD2.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                lk6 lk6VarD3 = mb1.d("player_ima_resume", new ub1(str, i2, str2, apmScene));
                try {
                    Integer num = (Integer) ((h) D()).z1.getValue();
                    if ((num != null ? num.intValue() : 0) <= 0) {
                        Lazy lazy2 = wo4.r;
                        to4 to4Var2 = te6.h0().j;
                        if (to4Var2 != null) {
                            to4Var2.d();
                        }
                        PlayerContainerView2 playerContainerView13 = this.a0;
                        if (playerContainerView13 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        go4 n2 = playerContainerView13.getN();
                        if (n2 != null && (to4Var = n2.k) != null) {
                            to4Var.d();
                        }
                    }
                    lk6VarD3.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                    lk6 lk6VarD4 = mb1.d("player_resume_business", new ub1(str, i2, str2, apmScene));
                    try {
                        aiVar.removeCallbacksAndMessages(null);
                        aiVar.sendEmptyMessageDelayed(this.F, 30000L);
                        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "chap_play_scene", "player", ((h) D()).B1, Integer.valueOf(this.N), false, null, com.newleaf.app.android.victor.fcm.b.d, 48);
                        com.newleaf.app.android.victor.fcm.b.d = null;
                        lt8.a.s1("player");
                        Lazy lazy3 = com.newleaf.app.android.victor.ad.g.u;
                        n39.o().o(this);
                        com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                        com.newleaf.app.android.victor.ad.mapleAd.a.o(this);
                        this.G = false;
                    } finally {
                        lk6VarD4.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                    }
                } catch (Throwable th) {
                    lk6VarD3.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                    throw th;
                }
            } catch (Throwable th2) {
                lk6VarD2.a(SpanResult.SUCCESS, kotlin.collections.b.d());
                throw th2;
            }
        } catch (Throwable th3) {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
            throw th3;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        String str = "EpisodePlayerActivity";
        lk6 lk6VarD = mb1.d("player_on_stop", new ub1(str, 0, "onStop", ApmScene.PLAYER));
        try {
            rv.S("PlayEpisode", "[Lifecycle] EpisodePlayerActivity onStop");
            L();
            Unit unit = Unit.a;
        } finally {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public final void onUserEarnedReward(RewardItem rewardItem) {
        rewardItem.getClass();
        rv.r("PlayEpisode", "[Ad] EpisodePlayerActivity: onUserEarnedReward");
        this.P = true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onUserLeaveHint() {
        EpisodeEntity episodeEntity;
        super.onUserLeaveHint();
        rv.S("PlayEpisode", "[Lifecycle] onUserLeaveHint");
        try {
            if (ji1.t()) {
                return;
            }
            AtomicBoolean atomicBoolean = oq7.o;
            if (lb0.E()) {
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                if (com.newleaf.app.android.victor.util.g.S() && (episodeEntity = ((h) D()).F) != null && episodeEntity.getViewType() == 0) {
                    PlayerContainerView2 playerContainerView2 = this.a0;
                    if (playerContainerView2 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    if (!playerContainerView2.R.isPlaying() || ((h) D()).w(null)) {
                        return;
                    }
                    PlayerContainerView2 playerContainerView3 = this.a0;
                    if (playerContainerView3 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    Pair videoDimensions = playerContainerView3.getVideoDimensions();
                    int iIntValue = ((Number) videoDimensions.component1()).intValue();
                    int iIntValue2 = ((Number) videoDimensions.component2()).intValue();
                    PlayerContainerView2 playerContainerView4 = this.a0;
                    if (playerContainerView4 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    playerContainerView4.x0();
                    oq7 oq7Var = ((h) D()).w1;
                    EpisodeEntity episodeEntity2 = ((h) D()).F;
                    oq7Var.c(this, episodeEntity2 != null ? episodeEntity2.getScreen_mode() : 0, iIntValue, iIntValue2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.uc
    public final void s(LoadAdError loadAdError, String str, AdFormat adFormat) {
        str.getClass();
        adFormat.getClass();
        rv.r("PlayEpisode", "[Ad] EpisodePlayerActivity: onAdFailedToLoad adUnitId:" + str + "  type= admob error=" + loadAdError.getMessage());
    }

    @Override // defpackage.uc
    public final void t(String str) {
        str.getClass();
        rv.r("PlayEpisode", K(str, AppLovinMediationProvider.ADMOB, null) + "EpisodePlayerActivity: onAdLoaded adUnitId:" + str + " type= admob");
        PlayerContainerView2 playerContainerView2 = this.a0;
        if (playerContainerView2 != null) {
            playerContainerView2.I();
        } else {
            Intrinsics.h("playerContainer");
            throw null;
        }
    }

    @Override // defpackage.uc
    public final void u(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        StringBuilder sbO = dv9.o("[Ad] ", K(str, str2, null), "EpisodePlayerActivity: onAdShowedFullScreenContent adUnitId:", str, "  type= ");
        sbO.append(str2);
        rv.r("PlayEpisode", sbO.toString());
        lk6 lk6VarD = mb1.d("ad_show_callback", new ub1("EpisodePlayerActivity", 0, "onAdShowedFullScreenContent", ApmScene.AD));
        try {
            if (adFormat == AdFormat.REWARDED) {
                this.P = false;
                this.Q = SystemClock.elapsedRealtime();
            }
            if (adFormat == AdFormat.INTERSTITIAL) {
                ((h) D()).W().d().i();
            }
            Unit unit = Unit.a;
        } finally {
            lk6VarD.a(SpanResult.SUCCESS, kotlin.collections.b.d());
        }
    }

    @Override // defpackage.uc
    public final void v(AdError adError, String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        String strK = K(str, str2, null);
        String message = adError.getMessage();
        StringBuilder sbO = dv9.o("[Ad] ", strK, "EpisodePlayerActivity: onAdFailedToShowFullScreenContent adUnitId:", str, "  type= ");
        sbO.append(str2);
        sbO.append(" error=");
        sbO.append(message);
        rv.r("PlayEpisode", sbO.toString());
        this.E.remove(str);
        if (adFormat == AdFormat.REWARDED) {
            this.Q = 0L;
            this.P = false;
        }
        if (adFormat == AdFormat.INTERSTITIAL) {
            PlayerContainerView2 playerContainerView2 = this.a0;
            if (playerContainerView2 == null) {
                Intrinsics.h("playerContainer");
                throw null;
            }
            ExitRecommendDialog recommendFragment = playerContainerView2.getRecommendFragment();
            if (recommendFragment == null || !recommendFragment.d) {
                rv.S("PlayEpisode", "[Ad] onAdFailedToShowFullScreenContent resume startPlay");
                PlayerContainerView2 playerContainerView3 = this.a0;
                if (playerContainerView3 != null) {
                    playerContainerView3.d1(((h) D()).y);
                    return;
                } else {
                    Intrinsics.h("playerContainer");
                    throw null;
                }
            }
            PlayerContainerView2 playerContainerView4 = this.a0;
            if (playerContainerView4 == null) {
                Intrinsics.h("playerContainer");
                throw null;
            }
            ExitRecommendDialog recommendFragment2 = playerContainerView4.getRecommendFragment();
            if (recommendFragment2 != null) {
                recommendFragment2.dismissAllowingStateLoss();
            }
            rv.S("PlayEpisode", "[Ad][Exit] onAdFailedToShowFullScreenContent show exit recommend finish");
            finish();
        }
    }
}
