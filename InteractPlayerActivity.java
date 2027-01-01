package com.newleaf.app.android.victor.interackPlayer;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.c0;
import com.applovin.sdk.AppLovinMediationProvider;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.common.PlayExitScene;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.hall.LandingPageActivity;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.util.c;
import defpackage.a25;
import defpackage.aa4;
import defpackage.ai;
import defpackage.b25;
import defpackage.b35;
import defpackage.b72;
import defpackage.d25;
import defpackage.do3;
import defpackage.dv9;
import defpackage.g58;
import defpackage.ij6;
import defpackage.ix3;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.js1;
import defpackage.lt8;
import defpackage.mq5;
import defpackage.n39;
import defpackage.na4;
import defpackage.nv7;
import defpackage.os6;
import defpackage.ps7;
import defpackage.qc9;
import defpackage.qs7;
import defpackage.qy9;
import defpackage.r25;
import defpackage.r34;
import defpackage.rea;
import defpackage.rv;
import defpackage.sx7;
import defpackage.t07;
import defpackage.t4b;
import defpackage.tt8;
import defpackage.u8b;
import defpackage.uc;
import defpackage.un4;
import defpackage.wq8;
import defpackage.xc;
import defpackage.xi9;
import defpackage.xw3;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y25;
import defpackage.yz0;
import defpackage.z69;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/InteractPlayerActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ld25;", "Lcom/newleaf/app/android/victor/interackPlayer/viewmodel/a;", "Luc;", "<init>", "()V", "com/newleaf/app/android/victor/interackPlayer/b", "ai", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractPlayerActivity extends BaseVMActivity<d25, com.newleaf.app.android.victor.interackPlayer.viewmodel.a> implements uc {
    public static final Regex X = new Regex("adSourceName=([^,}]+)");
    public final LinkedHashMap E;
    public final int F;
    public String G;
    public String H;
    public int I;
    public long J;
    public boolean K;
    public CacheBookEntity L;
    public int M;
    public final Lazy N;
    public boolean O;
    public long P;
    public String Q;
    public StartPlay R;
    public PlayerContainerFragment S;
    public boolean T;
    public Boolean U;
    public final ai V;
    public xw3 W;

    public InteractPlayerActivity() {
        super(0);
        this.E = new LinkedHashMap();
        this.F = 1;
        this.N = kotlin.a.b(new b25(this, 2));
        this.Q = "";
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.V = new ai(this, looperMyLooper, 9);
    }

    @Override // defpackage.uc
    public final void A(String str, double d, String str2, AdFormat adFormat) {
        str2.getClass();
        adFormat.getClass();
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", K(str2, AppLovinMediationProvider.ADMOB, str) + "InteractPlayerActivity: onAdImpression:adUnitId=" + str2 + " type=admob");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.interact_player_activity_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        String stringExtra;
        String stringExtra2 = getIntent().getStringExtra("book_id");
        String str = "";
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.G = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("chapter_id");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.H = stringExtra3;
        this.J = getIntent().getLongExtra("seek_to_duration", -1L);
        this.K = getIntent().getBooleanExtra("is_from_for_you", false);
        String stringExtra4 = getIntent().getStringExtra("page_from");
        if (stringExtra4 != null) {
            if (StringsKt.V(stringExtra4)) {
                stringExtra4 = null;
            }
            if (stringExtra4 != null) {
                ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).Z = stringExtra4;
                PlayerContainerFragment playerContainerFragment = this.S;
                if (playerContainerFragment != null) {
                    playerContainerFragment.n = stringExtra4;
                }
            }
        }
        this.M = getIntent().getIntExtra("shelf_id", 0);
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
        String stringExtra5 = getIntent().getStringExtra("play_trace_id");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        aVar.w = stringExtra5;
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).a0 = getIntent().getBooleanExtra("is_from_deeplink", false);
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).b0 = getIntent().getBooleanExtra("is_from_push", false);
        getIntent().getStringExtra("video_pic");
        getIntent().getBooleanExtra("need_show_catalog", true);
        String stringExtra6 = getIntent().getStringExtra("preVideoId");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.Q = stringExtra6;
        this.R = (StartPlay) getIntent().getSerializableExtra("start_play");
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar2 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
        String stringExtra7 = getIntent().getStringExtra("report_info");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        aVar2.W = stringExtra7;
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).c0 = getIntent().getIntExtra("hall_data_id", -1);
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).d0 = getIntent().getIntExtra("first_channel_id", -1);
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar3 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
        String stringExtra8 = getIntent().getStringExtra("second_channel_id");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        aVar3.e0 = stringExtra8;
        getIntent().getStringExtra("from_web_scene");
        if (((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).a0) {
            ContinueWatchCardView.C = true;
        }
        com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
        String str2 = this.G;
        if (str2 == null) {
            str2 = "";
        }
        bVar.getClass();
        bVar.C = str2;
        if (this.K) {
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar4 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
            String str3 = this.G;
            str3.getClass();
            aVar4.D(str3, null);
        } else {
            if (TextUtils.isEmpty(this.H)) {
                StartPlay startPlay = this.R;
                this.H = startPlay != null ? startPlay.getChapter_id() : null;
            }
            if (getIntent().getBooleanExtra("fixed_chapter", false) && (stringExtra = getIntent().getStringExtra("chapter_id")) != null) {
                str = stringExtra;
            }
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar5 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
            String str4 = this.G;
            str4.getClass();
            aVar5.p(str4, this.H, this.R, str);
        }
        ps7 ps7Var = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).V;
        ps7Var.getClass();
        ps7Var.f = System.currentTimeMillis();
        com.newleaf.app.android.victor.paylib.iap.b bVar2 = na4.a;
        if (bVar2.r()) {
            k kVar = k.k;
            com.newleaf.app.android.victor.paylib.iap.b.t(bVar2, kVar.e(), "inapp");
            com.newleaf.app.android.victor.paylib.iap.b.t(bVar2, kVar.h(), "subs");
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        Window window;
        if (u8b.n(this) && (window = getWindow()) != null) {
            u8b.j(window, true);
        }
        ((d25) C()).q.setNeedShowBack(true);
        ((d25) C()).q.setDark(true);
        PlayerContainerFragment playerContainerFragment = new PlayerContainerFragment();
        this.S = playerContainerFragment;
        String str = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).Z;
        str.getClass();
        playerContainerFragment.n = str;
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.d(R.id.player_container, playerContainerFragment, "playerContainer");
        aVar.f(false);
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).v = this.M;
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar2 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
        String str2 = this.Q;
        str2.getClass();
        aVar2.x = str2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return com.newleaf.app.android.victor.interackPlayer.viewmodel.a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).b.observe(this, new jc7() { // from class: com.newleaf.app.android.victor.interackPlayer.a
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String book_id;
                String t_book_id;
                t4b t4bVar;
                Integer num = (Integer) obj;
                Regex regex = InteractPlayerActivity.X;
                InteractPlayerActivity interactPlayerActivity = this.a;
                int i2 = 1;
                int i3 = 0;
                if (num != null && num.intValue() == -1) {
                    interactPlayerActivity.N().dismiss();
                    xw3 xw3Var = interactPlayerActivity.W;
                    if (xw3Var != null) {
                        xw3Var.dismiss();
                    }
                    ((d25) interactPlayerActivity.C()).q.i();
                    ((d25) interactPlayerActivity.C()).q.setOnClickRefresh(new b25(interactPlayerActivity, 3));
                    PlayerContainerFragment playerContainerFragment = interactPlayerActivity.S;
                    if (playerContainerFragment != null && (t4bVar = playerContainerFragment.L().x) != null) {
                        t4bVar.onError(-2002, "no network");
                    }
                    PlayerContainerFragment playerContainerFragment2 = interactPlayerActivity.S;
                    if (playerContainerFragment2 != null) {
                        playerContainerFragment2.n0(false, false);
                    }
                    PlayerContainerFragment playerContainerFragment3 = interactPlayerActivity.S;
                    if (playerContainerFragment3 != null) {
                        playerContainerFragment3.L().a();
                    }
                    interactPlayerActivity.L(true);
                    return;
                }
                if (num == null || num.intValue() != -2) {
                    if (num != null && num.intValue() == -3) {
                        ((d25) interactPlayerActivity.C()).q.i();
                        ((d25) interactPlayerActivity.C()).q.setOnClickRefresh(new b25(interactPlayerActivity, 4));
                        return;
                    }
                    if (num != null && num.intValue() == 0) {
                        ((d25) interactPlayerActivity.C()).q.f();
                        if (interactPlayerActivity.N().isShowing()) {
                            interactPlayerActivity.N().dismiss();
                            return;
                        }
                        return;
                    }
                    if (num != null && num.intValue() == 1) {
                        if (((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r == null) {
                            ((d25) interactPlayerActivity.C()).q.k();
                            return;
                        } else {
                            interactPlayerActivity.N().show();
                            return;
                        }
                    }
                    return;
                }
                ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).V.d("InteractPlayerActivity_observe_");
                InteractPlayletEntity interactPlayletEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                if (interactPlayletEntity != null && interactPlayletEntity.getStatus() == 2) {
                    rea.l(R.string.book_offline_tips);
                    Observable<Object> observable = LiveEventBus.get("book_offline");
                    InteractPlayletEntity interactPlayletEntity2 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                    observable.post(interactPlayletEntity2 != null ? interactPlayletEntity2.getBook_id() : null);
                    Lazy lazy = c.a;
                    c.c(null, null, null, new InteractPlayerActivity$observe$1$2(interactPlayerActivity, null));
                    interactPlayerActivity.finish();
                    return;
                }
                if (((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).a0) {
                    InteractPlayletEntity interactPlayletEntity3 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                    if (interactPlayletEntity3 != null) {
                        interactPlayletEntity3.setAdult_content_remind(0);
                    }
                } else if (!((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).z && !((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).z()) {
                    String adult_content_remind_text = null;
                    InteractPlayletEntity interactPlayletEntity4 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                    if (interactPlayletEntity4 != null) {
                        adult_content_remind_text = interactPlayletEntity4.getAdult_content_remind_text();
                    }
                    String str = adult_content_remind_text;
                    InteractPlayletEntity interactPlayletEntity5 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                    if (interactPlayletEntity5 == null || (book_id = interactPlayletEntity5.getBook_id()) == null) {
                        book_id = "";
                    }
                    InteractPlayletEntity interactPlayletEntity6 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                    if (interactPlayletEntity6 == null || (t_book_id = interactPlayletEntity6.getT_book_id()) == null) {
                        t_book_id = "";
                    }
                    InteractPlayletEntity interactPlayletEntity7 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                    int screen_mode = interactPlayletEntity7 != null ? interactPlayletEntity7.getScreen_mode() : 0;
                    InteractPlayletEntity interactPlayletEntity8 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) interactPlayerActivity.D()).r;
                    xw3 xw3Var2 = new xw3(interactPlayerActivity, str, book_id, t_book_id, screen_mode, interactPlayletEntity8 != null ? interactPlayletEntity8.getAdult_content_remind() : 1, new b25(interactPlayerActivity, i3), new b25(interactPlayerActivity, i2));
                    interactPlayerActivity.W = xw3Var2;
                    xw3Var2.show();
                    return;
                }
                interactPlayerActivity.O();
            }
        });
        final int i2 = 0;
        LiveEventBus.get("interact_reload_book_data", String.class).observe(this, new jc7(this) { // from class: c25
            public final /* synthetic */ InteractPlayerActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x004a  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String str;
                String book_id;
                int i3 = i2;
                InteractPlayerActivity interactPlayerActivity = this.b;
                switch (i3) {
                    case 0:
                        Regex regex = InteractPlayerActivity.X;
                        ((d25) interactPlayerActivity.C()).q.k();
                        interactPlayerActivity.G = (String) obj;
                        interactPlayerActivity.I = 0;
                        interactPlayerActivity.H = "";
                        interactPlayerActivity.J = 0L;
                        break;
                    case 1:
                        String str2 = (String) obj;
                        Regex regex2 = InteractPlayerActivity.X;
                        InteractPlayletEntity interactPlayletEntity = ((a) interactPlayerActivity.D()).r;
                        if (interactPlayletEntity == null || (book_id = interactPlayletEntity.getBook_id()) == null) {
                            str = interactPlayerActivity.G;
                        } else {
                            str = book_id.length() > 0 ? book_id : null;
                            if (str == null) {
                                str = interactPlayerActivity.G;
                            }
                        }
                        if (str2 != null && str2.length() != 0 && str2.equals(str)) {
                            interactPlayerActivity.T = ((a) interactPlayerActivity.D()).P;
                            break;
                        }
                        break;
                    default:
                        Regex regex3 = InteractPlayerActivity.X;
                        ((d25) interactPlayerActivity.C()).q.k();
                        interactPlayerActivity.I = 0;
                        interactPlayerActivity.H = "";
                        interactPlayerActivity.J = 0L;
                        PlayerContainerFragment playerContainerFragment = interactPlayerActivity.S;
                        if (playerContainerFragment != null) {
                            String str3 = interactPlayerActivity.G;
                            str3.getClass();
                            playerContainerFragment.S(str3, null);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get("event_resume_play_after_detail", String.class).observe(this, new jc7(this) { // from class: c25
            public final /* synthetic */ InteractPlayerActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x004a  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String str;
                String book_id;
                int i4 = i3;
                InteractPlayerActivity interactPlayerActivity = this.b;
                switch (i4) {
                    case 0:
                        Regex regex = InteractPlayerActivity.X;
                        ((d25) interactPlayerActivity.C()).q.k();
                        interactPlayerActivity.G = (String) obj;
                        interactPlayerActivity.I = 0;
                        interactPlayerActivity.H = "";
                        interactPlayerActivity.J = 0L;
                        break;
                    case 1:
                        String str2 = (String) obj;
                        Regex regex2 = InteractPlayerActivity.X;
                        InteractPlayletEntity interactPlayletEntity = ((a) interactPlayerActivity.D()).r;
                        if (interactPlayletEntity == null || (book_id = interactPlayletEntity.getBook_id()) == null) {
                            str = interactPlayerActivity.G;
                        } else {
                            str = book_id.length() > 0 ? book_id : null;
                            if (str == null) {
                                str = interactPlayerActivity.G;
                            }
                        }
                        if (str2 != null && str2.length() != 0 && str2.equals(str)) {
                            interactPlayerActivity.T = ((a) interactPlayerActivity.D()).P;
                            break;
                        }
                        break;
                    default:
                        Regex regex3 = InteractPlayerActivity.X;
                        ((d25) interactPlayerActivity.C()).q.k();
                        interactPlayerActivity.I = 0;
                        interactPlayerActivity.H = "";
                        interactPlayerActivity.J = 0L;
                        PlayerContainerFragment playerContainerFragment = interactPlayerActivity.S;
                        if (playerContainerFragment != null) {
                            String str3 = interactPlayerActivity.G;
                            str3.getClass();
                            playerContainerFragment.S(str3, null);
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: c25
            public final /* synthetic */ InteractPlayerActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x004a  */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                String str;
                String book_id;
                int i5 = i4;
                InteractPlayerActivity interactPlayerActivity = this.b;
                switch (i5) {
                    case 0:
                        Regex regex = InteractPlayerActivity.X;
                        ((d25) interactPlayerActivity.C()).q.k();
                        interactPlayerActivity.G = (String) obj;
                        interactPlayerActivity.I = 0;
                        interactPlayerActivity.H = "";
                        interactPlayerActivity.J = 0L;
                        break;
                    case 1:
                        String str2 = (String) obj;
                        Regex regex2 = InteractPlayerActivity.X;
                        InteractPlayletEntity interactPlayletEntity = ((a) interactPlayerActivity.D()).r;
                        if (interactPlayletEntity == null || (book_id = interactPlayletEntity.getBook_id()) == null) {
                            str = interactPlayerActivity.G;
                        } else {
                            str = book_id.length() > 0 ? book_id : null;
                            if (str == null) {
                                str = interactPlayerActivity.G;
                            }
                        }
                        if (str2 != null && str2.length() != 0 && str2.equals(str)) {
                            interactPlayerActivity.T = ((a) interactPlayerActivity.D()).P;
                            break;
                        }
                        break;
                    default:
                        Regex regex3 = InteractPlayerActivity.X;
                        ((d25) interactPlayerActivity.C()).q.k();
                        interactPlayerActivity.I = 0;
                        interactPlayerActivity.H = "";
                        interactPlayerActivity.J = 0L;
                        PlayerContainerFragment playerContainerFragment = interactPlayerActivity.S;
                        if (playerContainerFragment != null) {
                            String str3 = interactPlayerActivity.G;
                            str3.getClass();
                            playerContainerFragment.S(str3, null);
                        }
                        break;
                }
            }
        });
    }

    public final String K(String str, String str2, String str3) {
        String str4 = null;
        if (str3 != null) {
            MatchResult matchResultFind$default = Regex.find$default(X, str3, 0, 2, null);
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

    public final void L(boolean z) {
        Window window;
        ViewGroup.LayoutParams layoutParams = ((d25) C()).r.q.getLayoutParams();
        layoutParams.getClass();
        if (z) {
            layoutParams.height = z69.b;
        } else {
            layoutParams.height = 0;
        }
        layoutParams.width = z ? -1 : 0;
        if (z && (window = getWindow()) != null) {
            u8b.x(window);
        }
        ((d25) C()).r.q.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        InteractEntity interactEntity;
        InteractPlayerOptionsView interactPlayerOptionsView;
        InteractPlayerOptionsView interactPlayerOptionsView2;
        Fragment fragmentD = getSupportFragmentManager().D("BottomFragment");
        if ((fragmentD instanceof un4) && fragmentD.isAdded() && (interactPlayerOptionsView2 = ((InteractPlayerOptionsFragment) ((un4) fragmentD)).k) != null && interactPlayerOptionsView2.B()) {
            return;
        }
        Fragment fragmentD2 = getSupportFragmentManager().D(AppConfig.OPTIONS_PANEL_TAG);
        if ((fragmentD2 instanceof un4) && fragmentD2.isAdded() && (interactPlayerOptionsView = ((InteractPlayerOptionsFragment) ((un4) fragmentD2)).k) != null && interactPlayerOptionsView.B()) {
            return;
        }
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        String strD0 = mq5.d0(System.currentTimeMillis());
        strD0.getClass();
        if (com.newleaf.app.android.victor.util.g.D(strD0) >= k.k.r().getRewards_guide_limit_count() || (interactEntity = aVar.s) == null || interactEntity.getIs_lock() != 1) {
            finish();
        } else {
            l lVar = xxa.a;
            if (lVar.p0()) {
                finish();
            } else {
                int iY = lVar.y();
                InteractEntity interactEntity2 = aVar.s;
                if (iY >= (interactEntity2 != null ? interactEntity2.getUnlock_cost() : 0) || !aVar.y || os6.a.f(wq8.a(LandingPageActivity.class).getSimpleName()) || aVar.R.getPay_mode() == 4 || aVar.R.getPay_mode() == 5 || aVar.R.getUnlock_flow() == 3) {
                    finish();
                } else {
                    PlayerContainerFragment playerContainerFragment = this.S;
                    if (playerContainerFragment != null) {
                        playerContainerFragment.e0();
                    }
                    String strD1 = mq5.d0(System.currentTimeMillis());
                    strD1.getClass();
                    String strD2 = mq5.d0(System.currentTimeMillis());
                    strD2.getClass();
                    com.newleaf.app.android.victor.util.g.u0(com.newleaf.app.android.victor.util.g.D(strD2) + 1, strD1);
                }
            }
        }
    }

    public final xw5 N() {
        return (xw5) this.N.getValue();
    }

    public final void O() {
        String stringExtra;
        String clip_id;
        InteractEntity interactEntity;
        InteractEntity interactEntity2;
        UserInfoDetail user_info;
        Account account;
        String chapter_id;
        String clip_id2;
        if (((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).t().isEmpty()) {
            ((d25) C()).q.setOnClickRefresh(new b25(this, 5));
            ((d25) C()).q.i();
            return;
        }
        ps7 ps7Var = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).V;
        ps7Var.getClass();
        ps7Var.f = System.currentTimeMillis();
        String str = this.G;
        str.getClass();
        List<CacheBookEntity> listQueryByBookId = CacheBookRepository.INSTANCE.getInstance().queryByBookId(str);
        this.L = !listQueryByBookId.isEmpty() ? listQueryByBookId.get(0) : null;
        boolean booleanExtra = getIntent().getBooleanExtra("fixed_chapter", false);
        if (booleanExtra) {
            stringExtra = getIntent().getStringExtra("chapter_id");
        } else {
            CacheBookEntity cacheBookEntity = this.L;
            stringExtra = cacheBookEntity != null ? cacheBookEntity.chapterId : null;
        }
        this.H = stringExtra;
        dv9.v("book record chapter id: ", stringExtra, "InteractPlayerActivity");
        if (TextUtils.isEmpty(this.H)) {
            this.H = getIntent().getStringExtra("chapter_id");
        }
        if (TextUtils.isEmpty(this.H)) {
            InteractEntity interactEntity3 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).s;
            this.H = interactEntity3 != null ? interactEntity3.getChapter_id() : null;
        }
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
        String str2 = this.H;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        int iS = aVar.s(str2);
        this.I = iS;
        if (iS == -1) {
            rv.S("InteractPlayerActivity", "init book jump to 0");
            this.I = 0;
            CacheBookEntity cacheBookEntity2 = this.L;
            if (cacheBookEntity2 != null) {
                cacheBookEntity2.playedTime = 0L;
            }
            this.H = ((InteractEntity) ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).t().get(this.I)).getChapter_id();
        }
        int i2 = 1;
        if (((InteractCatalogBean) ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).j.get(this.I)).is_lock() != 1 || booleanExtra) {
            if (booleanExtra) {
                this.J = 0L;
            } else if (!this.K || !Intrinsics.b(getIntent().getStringExtra("chapter_id"), this.H)) {
                Q();
            }
            ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).q = this.J;
        } else {
            int i3 = this.I;
            if (i3 > 0) {
                this.I = i3 - 1;
            }
            rv.S("InteractPlayerActivity", "record on lock episode, jump to last " + this.I);
            this.H = ((InteractEntity) ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).t().get(this.I)).getChapter_id();
            this.J = 0L;
        }
        if (z69.m(this) || z69.g() >= 2.0d) {
            rv.C("InteractPlayerActivity", "InteractPlayerActivity use older strategy");
            L(true);
        } else {
            rv.C("InteractPlayerActivity", "InteractPlayerActivity use new strategy");
            L(false);
        }
        js1.q(this.I, "init position from cache: ", "InteractPlayerActivity");
        this.K = false;
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        String str4 = this.G;
        str4.getClass();
        String str5 = this.H;
        Lazy lazy = qy9.a;
        if (str5 == null) {
            str5 = "";
        }
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        l lVar = xxa.a;
        StringBuilder sbO = dv9.o("interact_player_clip_recode_", lVar.A(), "_", str4, "_");
        sbO.append(str5);
        String strF = g58Var.f(sbO.toString(), "");
        rv.S("InteractPlayerActivity", "book record clipId id: ".concat(strF));
        PlayerContainerFragment playerContainerFragment = this.S;
        if (playerContainerFragment != null && playerContainerFragment.b) {
            int i4 = this.I;
            playerContainerFragment.J().g.setValue(0L);
            playerContainerFragment.j = i4;
            ((sx7) playerContainerFragment.l()).f4154i = playerContainerFragment.j;
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ = playerContainerFragment.J();
            InteractEntity interactEntity4 = (InteractEntity) playerContainerFragment.J().t().get(playerContainerFragment.j);
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ2 = playerContainerFragment.J();
            playerContainerFragment.J();
            aVarJ2.O(com.newleaf.app.android.victor.interackPlayer.viewmodel.a.q(interactEntity4, strF));
            sx7 sx7Var = (sx7) playerContainerFragment.l();
            InteractClipEntity interactClipEntity = playerContainerFragment.J().t;
            if (interactClipEntity != null && (clip_id2 = interactClipEntity.getClip_id()) != null) {
                strF = clip_id2;
            }
            sx7Var.f4153h = strF;
            aVarJ.s = interactEntity4;
            ((r25) playerContainerFragment.k()).r.getClass();
            playerContainerFragment.L().a();
            b35 b35Var = playerContainerFragment.g;
            if (b35Var != null) {
                b35Var.b(playerContainerFragment.J().t(), new nv7(playerContainerFragment, i2));
            }
            playerContainerFragment.J();
            playerContainerFragment.J();
            playerContainerFragment.J().V.getClass();
            this.H = null;
        } else if (playerContainerFragment != null) {
            int i5 = this.I;
            playerContainerFragment.b = true;
            if (playerContainerFragment.L().x == null) {
                playerContainerFragment.L().x = playerContainerFragment.E;
            }
            playerContainerFragment.j = i5;
            UserInfo userInfoB = lVar.B();
            if (((userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) ? 0 : account.getSub_status()) == 2 && (interactEntity = playerContainerFragment.J().s) != null && interactEntity.getIs_lock() == 0 && (interactEntity2 = playerContainerFragment.J().s) != null && interactEntity2.is_unlock_by_self() == 1) {
                rea.g(R.string.vip_expired);
                playerContainerFragment.j = 0;
                strF = "";
            }
            if (playerContainerFragment.j >= playerContainerFragment.J().t().size()) {
                playerContainerFragment.j = 0;
            } else {
                str3 = strF;
            }
            ((sx7) playerContainerFragment.l()).f4154i = playerContainerFragment.j;
            ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ3 = playerContainerFragment.J();
            InteractEntity interactEntity5 = (InteractEntity) playerContainerFragment.J().t().get(playerContainerFragment.j);
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ4 = playerContainerFragment.J();
            playerContainerFragment.J();
            aVarJ4.O(com.newleaf.app.android.victor.interackPlayer.viewmodel.a.q(interactEntity5, str3));
            sx7 sx7Var2 = (sx7) playerContainerFragment.l();
            InteractClipEntity interactClipEntity2 = playerContainerFragment.J().t;
            if (interactClipEntity2 != null && (clip_id = interactClipEntity2.getClip_id()) != null) {
                str3 = clip_id;
            }
            sx7Var2.f4153h = str3;
            aVarJ3.s = interactEntity5;
            ((r25) playerContainerFragment.k()).r.getClass();
            playerContainerFragment.J().V.getClass();
        }
        if (!((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).z && !((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).Q) {
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar2 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
            String str6 = this.G;
            str6.getClass();
            if (TextUtils.isEmpty(this.H)) {
                chapter_id = ((InteractCatalogBean) ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).j.get(this.I)).getChapter_id();
            } else {
                chapter_id = this.H;
                chapter_id.getClass();
            }
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a.G(aVar2, str6, chapter_id, 0, 0, 108);
        }
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).k.clear();
        List list = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).k;
        String str7 = this.G;
        str7.getClass();
        list.addAll(com.newleaf.app.android.victor.util.g.l(str7));
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).P();
        ((d25) C()).q.f();
        N().dismiss();
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).V.d("InteractPlayerActivity_getPlayletSuccess");
    }

    public final void P() {
        String book_id;
        String chapter_id;
        try {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            InteractPlayletEntity interactPlayletEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r;
            if (interactPlayletEntity == null || (book_id = interactPlayletEntity.getBook_id()) == null) {
                book_id = this.G;
            }
            String str = book_id;
            InteractEntity interactEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).s;
            if (interactEntity == null || (chapter_id = interactEntity.getChapter_id()) == null) {
                chapter_id = this.H;
            }
            String str2 = chapter_id;
            InteractEntity interactEntity2 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).s;
            Integer numValueOf = Integer.valueOf(interactEntity2 != null ? interactEntity2.getSerial_number() : 0);
            InteractPlayletEntity interactPlayletEntity2 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r;
            String t_book_id = interactPlayletEntity2 != null ? interactPlayletEntity2.getT_book_id() : null;
            InteractClipEntity interactClipEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).t;
            cVar.x(numValueOf, str, str2, t_book_id, interactClipEntity != null ? interactClipEntity.getClip_id() : null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void Q() {
        CacheBookEntity cacheBookEntity = this.L;
        long j = (((cacheBookEntity == null || !cacheBookEntity.isCompleted) && cacheBookEntity != null) ? cacheBookEntity.playedTime : 0L) - DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.J = j;
        if (j < 0) {
            this.J = 0L;
        }
    }

    @Override // defpackage.uc
    public final void d(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", do3.k(K(str, str2, null), "InteractPlayerActivity: onAdClicked:adUnitId=", str, " type=", str2));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    @Override // android.app.Activity
    public final void finish() {
        boolean z;
        PlayerContainerFragment playerContainerFragment = this.S;
        if (playerContainerFragment != null && playerContainerFragment.isAdded()) {
            playerContainerFragment.H();
        }
        setResult(101);
        super.finish();
        Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER);
        String str = this.G;
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        long jI = com.newleaf.app.android.victor.util.g.i();
        PlayExitScene playExitScene = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).a0 ? PlayExitScene.DEEPLINK : PlayExitScene.NONE;
        if (((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).a0) {
            UserSysConfigInfo userSysConfigInfoT = k.k.t();
            z = userSysConfigInfoT != null ? userSysConfigInfoT.getDeepLinkRefreshHallSwitch() : true;
        }
        observable.post(new qs7(str, jI, playExitScene, 2, z));
        com.newleaf.app.android.victor.util.g.Y();
        lt8.a.f2314i = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    @Override // defpackage.uc
    public final void h(String str, String str2, AdFormat adFormat) {
        Integer numValueOf;
        ij6.v(str, str2, adFormat);
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", do3.k(K(str, str2, null), "InteractPlayerActivity: onAdDismissedFullScreenContent:adUnitId=", str, " type=", str2));
        this.E.remove(str);
        if (adFormat == AdFormat.REWARDED) {
            long j = this.P;
            boolean z = this.O;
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
                int ad_play_min_time = k.k.r().getAd_play_min_time();
                if (ad_play_min_time <= 0) {
                    ad_play_min_time = 60;
                }
                if (i2 < ad_play_min_time) {
                    numValueOf = null;
                }
            }
            if (this.O) {
                N().show();
                ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).N(null, null);
            } else if (numValueOf != null) {
                N().show();
                ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).N(numValueOf, 1);
            }
            this.P = 0L;
            this.O = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        PlayerContainerFragment playerContainerFragment;
        InteractPlayerOptionsFragment interactPlayerOptionsFragment;
        InteractNewRechargeDialog interactNewRechargeDialog;
        super.onActivityResult(i2, i3, intent);
        b72 b72Var = xi9.a;
        xi9.b(i2, i3, intent);
        if (i3 == 101) {
            PlayerContainerFragment playerContainerFragment2 = this.S;
            if (playerContainerFragment2 != null) {
                try {
                    Fragment fragmentD = playerContainerFragment2.getParentFragmentManager().D(AppConfig.OPTIONS_PANEL_TAG);
                    interactPlayerOptionsFragment = fragmentD instanceof InteractPlayerOptionsFragment ? (InteractPlayerOptionsFragment) fragmentD : null;
                    if (interactPlayerOptionsFragment != null) {
                        InteractNewRechargeDialog interactNewRechargeDialog2 = interactPlayerOptionsFragment.g;
                        if (interactNewRechargeDialog2 != null && interactNewRechargeDialog2.d) {
                            interactPlayerOptionsFragment.y();
                            return;
                        }
                    }
                    com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ = playerContainerFragment2.J();
                    InteractEntity interactEntity = playerContainerFragment2.J().s;
                    interactEntity.getClass();
                    String chapter_id = interactEntity.getChapter_id();
                    Integer num = (Integer) playerContainerFragment2.J().m.getValue();
                    com.newleaf.app.android.victor.interackPlayer.viewmodel.a.G(aVarJ, null, chapter_id, 1, num != null ? num.intValue() : 0, 113);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (i2 == 64206) {
            return;
        }
        if (i3 == 10011) {
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
            InteractPlayletEntity interactPlayletEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r;
            interactPlayletEntity.getClass();
            aVar.E(interactPlayletEntity.getBook_id(), true, false);
            return;
        }
        if (i3 != 105 || (playerContainerFragment = this.S) == null) {
            return;
        }
        Fragment fragmentD2 = playerContainerFragment.getParentFragmentManager().D(AppConfig.OPTIONS_PANEL_TAG);
        interactPlayerOptionsFragment = fragmentD2 instanceof InteractPlayerOptionsFragment ? (InteractPlayerOptionsFragment) fragmentD2 : null;
        if (interactPlayerOptionsFragment != null && (interactNewRechargeDialog = interactPlayerOptionsFragment.g) != null && interactNewRechargeDialog.d) {
            interactPlayerOptionsFragment.y();
            return;
        }
        InteractEntity interactEntity2 = playerContainerFragment.J().s;
        if (interactEntity2 == null || interactEntity2.getIs_lock() != 1) {
            return;
        }
        if (interactEntity2.is_auto() == 1 && xxa.a.y() >= interactEntity2.getUnlock_cost()) {
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ2 = playerContainerFragment.J();
            String chapter_id2 = interactEntity2.getChapter_id();
            Integer num2 = (Integer) playerContainerFragment.J().m.getValue();
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a.G(aVarJ2, null, chapter_id2, 0, num2 != null ? num2.intValue() : 0, 113);
            return;
        }
        if (playerContainerFragment.J().R.getUnlock_flow() != 3 || playerContainerFragment.Q()) {
            return;
        }
        InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ3 = playerContainerFragment.J();
        interactUnlockControlHelpView.getClass();
        interactUnlockControlHelpView.setVisibility(0);
        interactUnlockControlHelpView.c = aVarJ3;
        interactUnlockControlHelpView.i();
        ((r25) playerContainerFragment.k()).r.h();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        PlayerContainerFragment playerContainerFragment = this.S;
        if (playerContainerFragment != null) {
            playerContainerFragment.onConfigurationChanged(configuration);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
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
        int i2 = 1;
        t07.f.observe(this, new ix3(i2, new a25(this, i2)));
        r34.g(getOnBackPressedDispatcher(), this, new a25(this, 0));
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
            rv.C("InteractPlayerActivity", " remove last fragment exception=" + e2);
        }
        rv.S("InteractPlayerActivity", "onCreate");
        AppConfig appConfig = AppConfig.INSTANCE;
        if (appConfig.getInitAliPlayerSDK() != 2) {
            rv.C("InteractPlayerActivity", "AliSDK not init error");
            aa4 aa4Var = tt8.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("AliYunNot", 2);
            linkedHashMap.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(appConfig.getInitAliPlayerSDK()));
            linkedHashMap.put("Main", Boolean.valueOf(os6.a.i()));
            linkedHashMap.put("uuidKey", this.G + "_" + this.H);
            linkedHashMap.put("currentController", Controller.INTERACT);
            linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis()));
            Unit unit = Unit.a;
            aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
            if (appConfig.getInitAliPlayerSDK() == 0) {
                rv.C("InteractPlayerActivity", "AliSDK init again");
                Application application = appConfig.getApplication();
                VictorApplication victorApplication = application instanceof VictorApplication ? (VictorApplication) application : null;
                if (victorApplication != null) {
                    victorApplication.a();
                }
            }
            finish();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        PlayerContainerFragment playerContainerFragment = this.S;
        if (playerContainerFragment != null && playerContainerFragment.isAdded()) {
            playerContainerFragment.H();
        }
        Lazy lazy = g.u;
        n39.o().p();
        com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
        com.newleaf.app.android.victor.ad.mapleAd.a.n();
        super.onDestroy();
        qc9 qc9Var = qc9.a;
        qc9.c();
        rv.S("InteractPlayerActivity", "onDestroy");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        PlayerContainerFragment playerContainerFragment;
        intent.getClass();
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("book_id");
        String stringExtra2 = intent.getStringExtra("page_from");
        StartPlay startPlay = null;
        if (stringExtra2 != null) {
            if (StringsKt.V(stringExtra2)) {
                stringExtra2 = null;
            }
            if (stringExtra2 != null) {
                ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).Z = stringExtra2;
                PlayerContainerFragment playerContainerFragment2 = this.S;
                if (playerContainerFragment2 != null) {
                    playerContainerFragment2.n = stringExtra2;
                }
            }
        }
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).a0 = intent.getBooleanExtra("is_from_deeplink", false);
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).b0 = intent.getBooleanExtra("is_from_push", false);
        if (stringExtra != null && stringExtra.length() > 0) {
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            bVar.getClass();
            bVar.C = stringExtra;
        }
        if (stringExtra != null) {
            InteractPlayletEntity interactPlayletEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r;
            if (!stringExtra.equals(interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null)) {
                try {
                    startPlay = (StartPlay) intent.getSerializableExtra("start_play");
                } catch (Throwable unused) {
                }
                this.R = startPlay;
                PlayerContainerFragment playerContainerFragment3 = this.S;
                if (playerContainerFragment3 != null) {
                    playerContainerFragment3.S(stringExtra, startPlay);
                    return;
                }
                return;
            }
        }
        if (!intent.getBooleanExtra("needReload", false)) {
            InteractEntity interactEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).s;
            if ((interactEntity == null || interactEntity.getIs_lock() != 1) && (playerContainerFragment = this.S) != null) {
                playerContainerFragment.b0();
                return;
            }
            return;
        }
        PlayerContainerFragment playerContainerFragment4 = this.S;
        if (playerContainerFragment4 != null) {
            playerContainerFragment4.b0();
        }
        com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
        InteractPlayletEntity interactPlayletEntity2 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r;
        interactPlayletEntity2.getClass();
        aVar.E(interactPlayletEntity2.getBook_id(), true, false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        InteractPlayletEntity interactPlayletEntity;
        PlayerContainerFragment playerContainerFragment;
        super.onPause();
        this.V.removeMessages(this.F);
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).z();
        if (!isFinishing() && (playerContainerFragment = this.S) != null) {
            playerContainerFragment.U("pause_on");
        }
        InteractEntity interactEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).s;
        if (interactEntity != null) {
            if (((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).l || interactEntity.getStatus() == 3 || !((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).z() || ((interactPlayletEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r) != null && interactPlayletEntity.getStatus() == 2)) {
                PlayerContainerFragment playerContainerFragment2 = this.S;
                if (playerContainerFragment2 != null) {
                    playerContainerFragment2.F();
                }
            } else {
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D();
                PlayerContainerFragment playerContainerFragment3 = this.S;
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a.y(aVar, playerContainerFragment3 != null ? playerContainerFragment3.M() : 0L, 6);
                PlayerContainerFragment playerContainerFragment4 = this.S;
                if (playerContainerFragment4 != null) {
                    playerContainerFragment4.z(false, true);
                }
            }
        }
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).g("chap_play_scene", "player");
        rv.S("InteractPlayerActivity", "onPause");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        xw3 xw3Var = this.W;
        if ((xw3Var == null || !xw3Var.isShowing()) && !((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).Y) {
            ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).V.a();
            if (this.T) {
                this.T = false;
                ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).P = false;
            }
            PlayerContainerFragment playerContainerFragment = this.S;
            if (playerContainerFragment != null) {
                ((r25) playerContainerFragment.k()).v.getClass();
                if (!playerContainerFragment.J().P) {
                    Integer num = (Integer) ((sx7) playerContainerFragment.l()).l.getValue();
                    if ((num != null ? num.intValue() : 0) <= 0) {
                        PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                    }
                }
            }
        }
        this.V.sendEmptyMessageDelayed(this.F, 30000L);
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "chap_play_scene", "player", ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).Z, Integer.valueOf(this.M), false, null, com.newleaf.app.android.victor.fcm.b.d, 48);
        com.newleaf.app.android.victor.fcm.b.d = null;
        lt8.a.s1("player");
        Lazy lazy = g.u;
        n39.o().o(this);
        com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
        com.newleaf.app.android.victor.ad.mapleAd.a.o(this);
        ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).Y = false;
        rv.S("InteractPlayerActivity", "onResume");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        InteractPlayletEntity interactPlayletEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r;
        if (interactPlayletEntity == null || interactPlayletEntity.getIsInstanceEntity() || ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).s == null || !os6.a.g()) {
            return;
        }
        InteractPlayletEntity interactPlayletEntity2 = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).r;
        interactPlayletEntity2.getClass();
        InteractEntity interactEntity = ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).s;
        interactEntity.getClass();
        com.newleaf.app.android.victor.notification.a.c(this, interactPlayletEntity2, interactEntity, 2, ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) D()).w);
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public final void onUserEarnedReward(RewardItem rewardItem) {
        rewardItem.getClass();
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", "InteractPlayerActivity: onUserEarnedReward");
        this.O = true;
    }

    @Override // defpackage.uc
    public final void s(LoadAdError loadAdError, String str, AdFormat adFormat) {
        str.getClass();
        adFormat.getClass();
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", jl5.i("InteractPlayerActivity: onAdFailedToLoad:adUnitId=", str, " ", loadAdError.getMessage(), " type=admob"));
    }

    @Override // defpackage.uc
    public final void t(String str) {
        InteractNewPlayerPanelView interactNewPlayerPanelView;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdReportInfo adReportInfoConvertToAdReportInfo2;
        str.getClass();
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", K(str, AppLovinMediationProvider.ADMOB, null) + "InteractPlayerActivity: onAdLoaded:adUnitId=" + str + " type=admob");
        PlayerContainerFragment playerContainerFragment = this.S;
        if (playerContainerFragment != null) {
            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
            InteractNewWatchAdDialog interactNewWatchAdDialog = interactUnlockControlHelpView.e;
            if (interactNewWatchAdDialog != null) {
                Lazy lazy2 = interactNewWatchAdDialog.j;
                if (((xc) lazy2.getValue()).a()) {
                    g gVarO = n39.o();
                    InteractEntity interactEntity = interactNewWatchAdDialog.F().s;
                    if (interactEntity == null || (adReportInfoConvertToAdReportInfo2 = interactEntity.convertToAdReportInfo()) == null) {
                        adReportInfoConvertToAdReportInfo2 = null;
                    } else {
                        adReportInfoConvertToAdReportInfo2.setBookType(2);
                        adReportInfoConvertToAdReportInfo2.setLocation(20002);
                        adReportInfoConvertToAdReportInfo2.setPlayTraceId(interactNewWatchAdDialog.F().w);
                    }
                    gVarO.r(adReportInfoConvertToAdReportInfo2, true);
                }
                ((xc) lazy2.getValue()).c();
            }
            InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = interactUnlockControlHelpView.g;
            if (interactNewAdAndSubUnlockDialog != null) {
                Lazy lazy3 = interactNewAdAndSubUnlockDialog.r;
                if (((xc) lazy3.getValue()).a()) {
                    xw5 xw5Var = interactNewAdAndSubUnlockDialog.j;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    g gVarO2 = n39.o();
                    InteractEntity interactEntity2 = interactNewAdAndSubUnlockDialog.y().s;
                    if (interactEntity2 == null || (adReportInfoConvertToAdReportInfo = interactEntity2.convertToAdReportInfo()) == null) {
                        adReportInfoConvertToAdReportInfo = null;
                    } else {
                        adReportInfoConvertToAdReportInfo.setBookType(2);
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(interactNewAdAndSubUnlockDialog.y().w);
                    }
                    gVarO2.r(adReportInfoConvertToAdReportInfo, true);
                }
                ((xc) lazy3.getValue()).c();
            }
            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
            y25 y25Var = c0VarFindViewHolderForAdapterPosition instanceof y25 ? (y25) c0VarFindViewHolderForAdapterPosition : null;
            if (y25Var == null || (interactNewPlayerPanelView = y25Var.d) == null) {
                return;
            }
            interactNewPlayerPanelView.e();
        }
    }

    @Override // defpackage.uc
    public final void u(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", do3.k(K(str, str2, null), "InteractPlayerActivity: onAdShowedFullScreenContent:adUnitId=", str, " type=", str2));
        if (adFormat == AdFormat.REWARDED) {
            this.O = false;
            this.P = SystemClock.elapsedRealtime();
        }
    }

    @Override // defpackage.uc
    public final void v(AdError adError, String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        Lazy lazy = g.u;
        rv.r("AdmobAdManager", K(str, str2, null) + "InteractPlayerActivity: onAdFailedToShowFullScreenContent:adUnitId=" + str + " " + adError.getMessage() + " type=" + str2);
        this.E.remove(str);
        if (adFormat == AdFormat.REWARDED) {
            this.P = 0L;
            this.O = false;
        }
    }
}
