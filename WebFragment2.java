package com.newleaf.app.android.victor.webReward.fragment;

import android.content.Context;
import android.content.Intent;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.crazymaple.apm.ApmScene;
import com.crazymaple.apm.SpanResult;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.JumpValue;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import com.newleaf.app.android.victor.bean.WebRewardUpdateWatchTask;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.common.e;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.MyWebViewClient;
import com.newleaf.app.android.victor.config.WebLoadFailureInfo;
import com.newleaf.app.android.victor.config.WebLoadStatus;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.dialog.bean.PopScene;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.profile.points.VipPointsHistoryActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.profile.wallet.WalletActivity;
import com.newleaf.app.android.victor.rewards.bean.RewardConstant$PermissionName;
import com.newleaf.app.android.victor.rewards.bean.RewardConstant$UpdateStatusName;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.webReward.BindEmailTaskParams;
import com.newleaf.app.android.victor.webReward.ChangePermissionParams;
import com.newleaf.app.android.victor.webReward.CommonPopShowParams;
import com.newleaf.app.android.victor.webReward.EarnRewardClosePageParams;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.FistLoadFinish;
import com.newleaf.app.android.victor.webReward.FollowMediaTaskParams;
import com.newleaf.app.android.victor.webReward.GashaponLotteryResult;
import com.newleaf.app.android.victor.webReward.GetPermissionParams;
import com.newleaf.app.android.victor.webReward.GetPermissionResp;
import com.newleaf.app.android.victor.webReward.GetReportParams;
import com.newleaf.app.android.victor.webReward.LikeBookTaskParams;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.PermissionResult;
import com.newleaf.app.android.victor.webReward.PlaySoundParams;
import com.newleaf.app.android.victor.webReward.PurchaseParams;
import com.newleaf.app.android.victor.webReward.PurchaseV2Params;
import com.newleaf.app.android.victor.webReward.PurchaseV2Report;
import com.newleaf.app.android.victor.webReward.RechargeTaskParams;
import com.newleaf.app.android.victor.webReward.SecondaryPageParams;
import com.newleaf.app.android.victor.webReward.SideSlipState;
import com.newleaf.app.android.victor.webReward.StarMobiAdsTaskParams;
import com.newleaf.app.android.victor.webReward.UpdateStatusParams;
import com.newleaf.app.android.victor.webReward.WatchVideoTaskParams;
import com.newleaf.app.android.victor.webReward.WebMetricsParams;
import com.newleaf.app.android.victor.webReward.WebPerformanceData;
import com.newleaf.app.android.victor.webReward.WebPerformanceParams;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.WebToWebEventParams;
import com.newleaf.app.android.victor.webReward.WhatsappTaskParams;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.a0b;
import defpackage.a15;
import defpackage.aa;
import defpackage.aa4;
import defpackage.anb;
import defpackage.aob;
import defpackage.bnb;
import defpackage.bob;
import defpackage.c94;
import defpackage.ca;
import defpackage.cfa;
import defpackage.cob;
import defpackage.dnb;
import defpackage.dob;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.ehb;
import defpackage.enb;
import defpackage.eob;
import defpackage.eq9;
import defpackage.ez9;
import defpackage.fo8;
import defpackage.gf8;
import defpackage.gnb;
import defpackage.goa;
import defpackage.he9;
import defpackage.hnb;
import defpackage.hu9;
import defpackage.inb;
import defpackage.ix1;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.jnb;
import defpackage.jqb;
import defpackage.jr0;
import defpackage.js1;
import defpackage.jt5;
import defpackage.ki1;
import defpackage.knb;
import defpackage.kp2;
import defpackage.kqb;
import defpackage.l7a;
import defpackage.l8c;
import defpackage.lk6;
import defpackage.lnb;
import defpackage.lt8;
import defpackage.mb1;
import defpackage.mf9;
import defpackage.mnb;
import defpackage.nd4;
import defpackage.nk2;
import defpackage.nnb;
import defpackage.oc7;
import defpackage.ofa;
import defpackage.onb;
import defpackage.oq;
import defpackage.oy1;
import defpackage.p2b;
import defpackage.p57;
import defpackage.pnb;
import defpackage.pq1;
import defpackage.pr9;
import defpackage.px8;
import defpackage.qc4;
import defpackage.qk2;
import defpackage.ql4;
import defpackage.qnb;
import defpackage.qr5;
import defpackage.qs7;
import defpackage.qza;
import defpackage.r32;
import defpackage.rc;
import defpackage.rc7;
import defpackage.rl7;
import defpackage.rnb;
import defpackage.rv;
import defpackage.s24;
import defpackage.sa2;
import defpackage.sd0;
import defpackage.snb;
import defpackage.so7;
import defpackage.t3b;
import defpackage.t57;
import defpackage.t76;
import defpackage.te6;
import defpackage.tnb;
import defpackage.tt8;
import defpackage.tv;
import defpackage.ub1;
import defpackage.unb;
import defpackage.ve9;
import defpackage.vnb;
import defpackage.w34;
import defpackage.wg;
import defpackage.wnb;
import defpackage.x43;
import defpackage.xnb;
import defpackage.xu8;
import defpackage.xw6;
import defpackage.y02;
import defpackage.y9;
import defpackage.yk5;
import defpackage.ynb;
import defpackage.yt9;
import defpackage.yz0;
import defpackage.zmb;
import defpackage.znb;
import defpackage.zy5;
import defpackage.zy8;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/fragment/WebFragment2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ls24;", "Leob;", "Lzy8;", "Lzmb;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebFragment2 extends BaseVMFragment<s24, eob> implements zy8, zmb {
    public static final Regex M = new Regex("(?i)\\b[a-z][a-z0-9+.-]*://\\S+");
    public static final Regex N = new Regex("[\\u0000-\\u001F\\u007F]+");
    public static final Regex O = new Regex("\\s+");
    public Function0 A;
    public nd4 B;
    public pr9 C;
    public final ca D;
    public final ca E;
    public final ca F;
    public final ca G;
    public final ca H;
    public final ca I;
    public final ca J;
    public final ca K;
    public final cfa L;
    public EarnRewardWebView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2429i;
    public Pair j;
    public boolean k;
    public WebPageParams l;
    public String m;
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public Function0 r;
    public Function1 s;
    public Function0 t;
    public Function1 u;
    public Function0 v;
    public x43 w;
    public kp2 x;
    public Function0 y;
    public Function0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebFragment2() {
        super(true);
        final int i2 = 1;
        this.f2429i = kotlin.a.b(new ehb(15));
        this.m = oy1.ONLINE_EXTRAS_KEY;
        this.n = "";
        final int i3 = 2;
        final int i4 = 0;
        ca caVarRegisterForActivityResult = registerForActivityResult(new aa(i3), new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i5 = i4;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i5) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult.getClass();
        this.D = caVarRegisterForActivityResult;
        ca caVarRegisterForActivityResult2 = registerForActivityResult(new aa(i3), new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i5 = i2;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i5) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult2.getClass();
        this.E = caVarRegisterForActivityResult2;
        ca caVarRegisterForActivityResult3 = registerForActivityResult(new aa(i3), new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i5 = i3;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i5) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult3.getClass();
        this.F = caVarRegisterForActivityResult3;
        final int i5 = 3;
        ca caVarRegisterForActivityResult4 = registerForActivityResult(new aa(i3), new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i6 = i5;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i6) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult4.getClass();
        this.G = caVarRegisterForActivityResult4;
        final int i6 = 4;
        ca caVarRegisterForActivityResult5 = registerForActivityResult(new aa(i3), new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i7 = i6;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i7) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult5.getClass();
        this.H = caVarRegisterForActivityResult5;
        final int i7 = 5;
        ca caVarRegisterForActivityResult6 = registerForActivityResult(new aa(i3), new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i8 = i7;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i8) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult6.getClass();
        this.I = caVarRegisterForActivityResult6;
        final int i8 = 6;
        ca caVarRegisterForActivityResult7 = registerForActivityResult(new aa(i3), new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i9 = i8;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i9) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult7.getClass();
        this.J = caVarRegisterForActivityResult7;
        aa aaVar = new aa(i3);
        final int i9 = 7;
        ca caVarRegisterForActivityResult8 = registerForActivityResult(aaVar, new y9(this) { // from class: cnb
            public final /* synthetic */ WebFragment2 b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int add_welcome_bonus_success;
                FragmentActivity activity;
                int i10 = i9;
                WebFragment2 webFragment2 = this.b;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (i10) {
                    case 0:
                        Regex regex = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537) {
                            UserInfo userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                add_welcome_bonus_success = userInfoB.getAdd_welcome_bonus_success();
                                userInfoB.setAdd_welcome_bonus_success(0);
                            } else {
                                add_welcome_bonus_success = 0;
                            }
                            webFragment2.y(false);
                            if (add_welcome_bonus_success <= 0) {
                                FragmentActivity activity2 = webFragment2.getActivity();
                                if (activity2 != null) {
                                    rea.i(activity2, webFragment2.getString(R.string.login_reward_haved_claimed));
                                }
                            } else {
                                WebProtocol webProtocol = ((eob) webFragment2.l()).f2706i;
                                if (webProtocol != null) {
                                    ((eob) webFragment2.l()).f2706i = null;
                                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("rewardCoins", String.valueOf(add_welcome_bonus_success))), 6, null));
                                    json.getClass();
                                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                                    if (earnRewardWebView != null) {
                                        earnRewardWebView.a(json);
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        Regex regex2 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 2:
                        Regex regex3 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 3:
                        Regex regex4 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 4:
                        Regex regex5 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65540) {
                            webFragment2.y(false);
                        }
                        break;
                    case 5:
                        Regex regex6 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    case 6:
                        Regex regex7 = WebFragment2.M;
                        activityResult.getClass();
                        webFragment2.y(false);
                        break;
                    default:
                        Regex regex8 = WebFragment2.M;
                        activityResult.getClass();
                        if (activityResult.getResultCode() == 65537 && !(webFragment2.getActivity() instanceof MainActivity) && (activity = webFragment2.getActivity()) != null) {
                            activity.finish();
                            break;
                        }
                        break;
                }
            }
        });
        caVarRegisterForActivityResult8.getClass();
        this.K = caVarRegisterForActivityResult8;
        this.L = new cfa(this, 8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:165:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:167:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:435:0x0a7f A[PHI: r5
      0x0a7f: PHI (r5v84 java.lang.String) = (r5v83 java.lang.String), (r5v88 java.lang.String) binds: [B:428:0x0a70, B:433:0x0a7c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:562:0x0c5d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final boolean H(final WebFragment2 webFragment2, final WebProtocol webProtocol, WebProtocol webProtocol2) throws IOException {
        String whatsappMsg;
        String id;
        String channelId;
        String groupId;
        String key;
        String timezone;
        String str;
        int i2;
        int i3;
        String str2;
        String str3;
        String appEntry;
        String appEntry2;
        String pageName;
        String sceneName;
        pr9 pr9Var;
        String pageName2;
        String pageName3;
        String pageName4;
        EarnRewardWebView earnRewardWebView;
        String str4;
        JsonObject asJsonObject;
        String pageName5;
        String str5;
        String sceneName2;
        webProtocol2.getClass();
        String name = webProtocol2.getName();
        String str6 = "";
        boolean z = true;
        Object objFromJson = null;
        switch (name.hashCode()) {
            case -2101204392:
                if (!name.equals("setSideSlipState")) {
                    return false;
                }
                JsonObject params = webProtocol.getParams();
                if (params != null) {
                    Gson gsonR = r32.r();
                    String strH = c94.H(params);
                    Type type = new tnb().getType();
                    type.getClass();
                    SideSlipState sideSlipState = (SideSlipState) gsonR.fromJson(strH, type);
                    zy5 zy5Var = zy5.a;
                    zy5.a.f("reelshort", "WebFragment, shouldInterceptBackPressed = " + (sideSlipState.getState() == 2));
                    if (sideSlipState.getState() == 1) {
                        webFragment2.k = false;
                    } else if (sideSlipState.getState() == 2) {
                        webFragment2.k = true;
                    }
                    EarnRewardWebView earnRewardWebView2 = webFragment2.g;
                    if (earnRewardWebView2 != null) {
                        earnRewardWebView2.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                        Unit unit = Unit.a;
                        return true;
                    }
                } else {
                    EarnRewardWebView earnRewardWebView3 = webFragment2.g;
                    if (earnRewardWebView3 != null) {
                        earnRewardWebView3.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                        Unit unit2 = Unit.a;
                        return true;
                    }
                }
                return true;
            case -1627504833:
                if (!name.equals("goWhatsappTask")) {
                    return false;
                }
                JsonObject params2 = webProtocol.getParams();
                if (params2 != null) {
                    Gson gsonR2 = r32.r();
                    String strH2 = c94.H(params2);
                    Type type2 = new dob().getType();
                    type2.getClass();
                    WhatsappTaskParams whatsappTaskParams = (WhatsappTaskParams) gsonR2.fromJson(strH2, type2);
                    String whatsappPhone = whatsappTaskParams.getWhatsappPhone();
                    if (whatsappPhone != null && whatsappPhone.length() != 0 && (whatsappMsg = whatsappTaskParams.getWhatsappMsg()) != null && whatsappMsg.length() != 0) {
                        ((eob) webFragment2.l()).j(new yk5(104, null, false, null, whatsappTaskParams.getWhatsappPhone(), whatsappTaskParams.getWhatsappMsg(), null, null, 1662));
                        Unit unit3 = Unit.a;
                        return true;
                    }
                    zy5 zy5Var2 = zy5.a;
                    zy5.a.h("reelshort", "whatsapp task params is null");
                    EarnRewardWebView earnRewardWebView4 = webFragment2.g;
                    if (earnRewardWebView4 != null) {
                        earnRewardWebView4.a(dv9.i(webProtocol.getId(), 3, "whatsapp task params is null", webProtocol.getName(), null));
                        Unit unit4 = Unit.a;
                        return true;
                    }
                } else {
                    zy5 zy5Var3 = zy5.a;
                    zy5.a.h("reelshort", "whatsapp task params is null");
                    EarnRewardWebView earnRewardWebView5 = webFragment2.g;
                    if (earnRewardWebView5 != null) {
                        earnRewardWebView5.a(dv9.i(webProtocol.getId(), 3, "whatsapp task params is null", webProtocol.getName(), null));
                        Unit unit5 = Unit.a;
                        return true;
                    }
                }
                return true;
            case -1236451120:
                if (!name.equals("goFollowMediaTask")) {
                    return false;
                }
                JsonObject params3 = webProtocol.getParams();
                if (params3 != null) {
                    ((eob) webFragment2.l()).l(webProtocol);
                    Gson gsonR3 = r32.r();
                    String strH3 = c94.H(params3);
                    Type type3 = new lnb().getType();
                    type3.getClass();
                    FollowMediaTaskParams followMediaTaskParams = (FollowMediaTaskParams) gsonR3.fromJson(strH3, type3);
                    int condition = followMediaTaskParams.getCondition();
                    String url = followMediaTaskParams.getUrl();
                    if (url != null && url.length() != 0) {
                        ((eob) webFragment2.l()).j(new yk5(100, url, false, null, null, null, Integer.valueOf(condition), null, 1532));
                        return true;
                    }
                } else {
                    zy5 zy5Var4 = zy5.a;
                    zy5.a.h("reelshort", "follow media task params is null");
                    EarnRewardWebView earnRewardWebView6 = webFragment2.g;
                    if (earnRewardWebView6 != null) {
                        earnRewardWebView6.a(dv9.i(webProtocol.getId(), 3, "follow media task params is null", webProtocol.getName(), null));
                        Unit unit6 = Unit.a;
                        return true;
                    }
                }
                return true;
            case -1213787174:
                if (!name.equals("goAdjoeTask")) {
                    return false;
                }
                FragmentActivity activity = webFragment2.getActivity();
                if (activity != null) {
                    LinkedHashSet linkedHashSet = f.a;
                    f.m(activity, new enb(webFragment2, webProtocol));
                    Unit unit7 = Unit.a;
                    return true;
                }
                return true;
            case -1163978291:
                if (!name.equals("goLikeBookTask")) {
                    return false;
                }
                JsonObject params4 = webProtocol.getParams();
                if (params4 != null) {
                    Gson gsonR4 = r32.r();
                    String strH4 = c94.H(params4);
                    Type type4 = new mnb().getType();
                    type4.getClass();
                    LikeBookTaskParams likeBookTaskParams = (LikeBookTaskParams) gsonR4.fromJson(strH4, type4);
                    ((eob) webFragment2.l()).j(new yk5(likeBookTaskParams.getJumpPos(), null, false, null, null, null, null, likeBookTaskParams.getJumpValue(), 1022));
                    return true;
                }
                zy5 zy5Var5 = zy5.a;
                zy5.a.h("reelshort", "like task params is null");
                EarnRewardWebView earnRewardWebView7 = webFragment2.g;
                if (earnRewardWebView7 != null) {
                    earnRewardWebView7.a(dv9.i(webProtocol.getId(), 3, "like task params is null", webProtocol.getName(), null));
                    Unit unit8 = Unit.a;
                    return true;
                }
                return true;
            case -1144977166:
                if (!name.equals("goStarMobiAdsTask")) {
                    return false;
                }
                JsonObject params5 = webProtocol.getParams();
                if (params5 == null) {
                    zy5 zy5Var6 = zy5.a;
                    zy5.a.h("reelshort", "starmobi ads task params is null");
                    EarnRewardWebView earnRewardWebView8 = webFragment2.g;
                    if (earnRewardWebView8 != null) {
                        earnRewardWebView8.a(dv9.i(webProtocol.getId(), 3, "starmobi ads task params is null", webProtocol.getName(), null));
                        Unit unit9 = Unit.a;
                        return true;
                    }
                    return true;
                }
                ((eob) webFragment2.l()).p(webProtocol);
                Gson gsonR5 = r32.r();
                String strH5 = c94.H(params5);
                Type type5 = new knb().getType();
                type5.getClass();
                StarMobiAdsTaskParams starMobiAdsTaskParams = (StarMobiAdsTaskParams) gsonR5.fromJson(strH5, type5);
                ((eob) webFragment2.l()).n();
                eob eobVar = (eob) webFragment2.l();
                if (starMobiAdsTaskParams == null || (id = starMobiAdsTaskParams.getId()) == null) {
                    id = "";
                }
                eobVar.o(id);
                ve9 ve9Var = hu9.a;
                if (starMobiAdsTaskParams == null || (channelId = starMobiAdsTaskParams.getChannelId()) == null) {
                    channelId = "";
                }
                ve9Var.a0(channelId);
                if (starMobiAdsTaskParams == null || (groupId = starMobiAdsTaskParams.getGroupId()) == null) {
                    groupId = "";
                }
                ve9Var.b0(groupId);
                if (starMobiAdsTaskParams == null || (key = starMobiAdsTaskParams.getKey()) == null) {
                    key = "";
                }
                ve9Var.c0(key);
                if (starMobiAdsTaskParams != null && (timezone = starMobiAdsTaskParams.getTimezone()) != null) {
                    str6 = timezone;
                }
                ve9Var.d0(str6);
                int i4 = WebActivity.R;
                ofa.C(webFragment2, new l7a(starMobiAdsTaskParams, 26));
                return true;
            case -726416940:
                if (!name.equals("goRechargeTask")) {
                    return false;
                }
                JsonObject params6 = webProtocol.getParams();
                if (params6 != null) {
                    Gson gsonR6 = r32.r();
                    String strH6 = c94.H(params6);
                    Type type6 = new nnb().getType();
                    type6.getClass();
                    RechargeTaskParams rechargeTaskParams = (RechargeTaskParams) gsonR6.fromJson(strH6, type6);
                    ((eob) webFragment2.l()).j(new yk5(rechargeTaskParams.getJumpPos(), null, false, null, null, null, null, rechargeTaskParams.getJumpValue(), 1022));
                    return true;
                }
                zy5 zy5Var7 = zy5.a;
                zy5.a.h("reelshort", "recharge task params is null");
                EarnRewardWebView earnRewardWebView9 = webFragment2.g;
                if (earnRewardWebView9 != null) {
                    earnRewardWebView9.a(dv9.i(webProtocol.getId(), 3, "recharge task params is null", webProtocol.getName(), null));
                    Unit unit10 = Unit.a;
                    return true;
                }
                return true;
            case -550301161:
                if (!name.equals("getPermissionStatus")) {
                    return false;
                }
                JsonObject params7 = webProtocol.getParams();
                if (params7 != null) {
                    Gson gsonR7 = r32.r();
                    String strH7 = c94.H(params7);
                    Type type7 = new unb().getType();
                    type7.getClass();
                    GetPermissionParams getPermissionParams = (GetPermissionParams) gsonR7.fromJson(strH7, type7);
                    ArrayList arrayList = new ArrayList();
                    List<String> permission = getPermissionParams.getPermission();
                    if (permission != null) {
                        for (String str7 : permission) {
                            if (Intrinsics.b(str7, RewardConstant$PermissionName.PUSH.getValue())) {
                                arrayList.add(new PermissionResult(str7, tv.f(webFragment2.requireContext()) ? "1" : "2"));
                            } else if (Intrinsics.b(str7, RewardConstant$PermissionName.CALENDAR.getValue())) {
                                arrayList.add(new PermissionResult(str7, pq1.checkSelfPermission(webFragment2.requireContext(), "android.permission.READ_CALENDAR") == 0 && pq1.checkSelfPermission(webFragment2.requireContext(), "android.permission.WRITE_CALENDAR") == 0 ? "1" : "2"));
                            }
                        }
                        Unit unit11 = Unit.a;
                    }
                    EarnRewardWebView earnRewardWebView10 = webFragment2.g;
                    if (earnRewardWebView10 != null) {
                        earnRewardWebView10.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), new GetPermissionResp(arrayList), 6, null)));
                        Unit unit12 = Unit.a;
                        return true;
                    }
                } else {
                    zy5 zy5Var8 = zy5.a;
                    zy5.a.h("reelshort", "get permission params is null");
                    EarnRewardWebView earnRewardWebView11 = webFragment2.g;
                    if (earnRewardWebView11 != null) {
                        earnRewardWebView11.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                        Unit unit13 = Unit.a;
                        return true;
                    }
                }
                return true;
            case -482608985:
                if (!name.equals("closePage") || webFragment2.s == null) {
                    return false;
                }
                JsonObject params8 = webProtocol.getParams();
                if (params8 != null) {
                    Gson gsonR8 = r32.r();
                    String strH8 = c94.H(params8);
                    Type type8 = new inb().getType();
                    type8.getClass();
                    objFromJson = gsonR8.fromJson(strH8, type8);
                    Unit unit14 = Unit.a;
                }
                Function1 function1 = webFragment2.s;
                if (function1 != null) {
                    function1.invoke(objFromJson);
                    Unit unit15 = Unit.a;
                    return true;
                }
                return true;
            case -455879546:
                if (!name.equals("goLoginTask")) {
                    return false;
                }
                if (!l8c.m().Q()) {
                    ((eob) webFragment2.l()).m(webProtocol);
                    ((eob) webFragment2.l()).j(new yk5(1, null, false, null, null, null, null, null, 2046));
                    Unit unit16 = Unit.a;
                    return true;
                }
                zy5 zy5Var9 = zy5.a;
                zy5.a.h("reelshort", "already login, uid==>" + l8c.m().z());
                EarnRewardWebView earnRewardWebView12 = webFragment2.g;
                if (earnRewardWebView12 != null) {
                    earnRewardWebView12.a(dv9.i(webProtocol.getId(), 2, y02.i(l8c.m().z(), "already login, uid==>"), webProtocol.getName(), null));
                    Unit unit17 = Unit.a;
                    return true;
                }
                return true;
            case -413889559:
                if (!name.equals("firstLoadFinish")) {
                    return false;
                }
                JsonObject params9 = webProtocol.getParams();
                if (params9 != null) {
                    Gson gsonR9 = r32.r();
                    String strH9 = c94.H(params9);
                    Type type9 = new jnb().getType();
                    type9.getClass();
                    FistLoadFinish fistLoadFinish = (FistLoadFinish) gsonR9.fromJson(strH9, type9);
                    webFragment2.A().removeCallbacks(webFragment2.L);
                    ((s24) webFragment2.k()).r.f();
                    if (!fistLoadFinish.isSuccess()) {
                        zy5.a.e("WebView", "cmd firstLoadFinish is false");
                        webFragment2.L();
                    }
                    EarnRewardWebView earnRewardWebView13 = webFragment2.g;
                    if (earnRewardWebView13 != null) {
                        earnRewardWebView13.a(c94.G(new NativeProtocol(webProtocol.getId(), 1, "success", webProtocol.getName(), null)));
                        Unit unit18 = Unit.a;
                        return true;
                    }
                } else {
                    zy5 zy5Var10 = zy5.a;
                    zy5.a.h("reelshort", "first load finish params is null");
                    EarnRewardWebView earnRewardWebView14 = webFragment2.g;
                    if (earnRewardWebView14 != null) {
                        earnRewardWebView14.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                        Unit unit19 = Unit.a;
                        return true;
                    }
                }
                return true;
            case -276594791:
                if (!name.equals("goWatchVideoTask")) {
                    return false;
                }
                JsonObject params10 = webProtocol.getParams();
                if (params10 == null) {
                    zy5 zy5Var11 = zy5.a;
                    zy5.a.h("reelshort", "watch video task params is null");
                    EarnRewardWebView earnRewardWebView15 = webFragment2.g;
                    if (earnRewardWebView15 != null) {
                        earnRewardWebView15.a(dv9.i(webProtocol.getId(), 3, "watch video task params is null", webProtocol.getName(), null));
                        Unit unit20 = Unit.a;
                        return true;
                    }
                    return true;
                }
                Gson gsonR10 = r32.r();
                String strH10 = c94.H(params10);
                Type type10 = new vnb().getType();
                type10.getClass();
                WatchVideoTaskParams watchVideoTaskParams = (WatchVideoTaskParams) gsonR10.fromJson(strH10, type10);
                int jumpPos = watchVideoTaskParams.getJumpPos();
                JumpValue jumpValue = watchVideoTaskParams.getJumpValue();
                if (jumpPos == 5 || jumpPos == 6) {
                    Lazy lazy = c.a;
                    c.c(null, null, null, new WebFragment2$processWebMessage$3$4$1(webFragment2, jumpPos, jumpValue, null));
                    return true;
                }
                ((eob) webFragment2.l()).j(new yk5(jumpPos, null, false, null, null, null, null, jumpValue, 1022));
                Unit unit21 = Unit.a;
                return true;
            case -75605984:
                if (!name.equals("getData")) {
                    return false;
                }
                EarnRewardWebView earnRewardWebView16 = webFragment2.g;
                if (earnRewardWebView16 != null) {
                    String id2 = webProtocol.getId();
                    String name2 = webProtocol.getName();
                    Function0 function0 = webFragment2.v;
                    earnRewardWebView16.a(c94.G(new NativeProtocol(id2, 0, null, name2, function0 != null ? function0.invoke() : null, 6, null)));
                    Unit unit22 = Unit.a;
                    return true;
                }
                return true;
            case 248953916:
                if (!name.equals("getPayData")) {
                    return false;
                }
                EarnRewardWebView earnRewardWebView17 = webFragment2.g;
                if (earnRewardWebView17 != null) {
                    earnRewardWebView17.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                    Unit unit23 = Unit.a;
                    return true;
                }
                return true;
            case 297522013:
                if (!name.equals("purchaseV2")) {
                    return false;
                }
                try {
                    JsonObject params11 = webProtocol.getParams();
                    if (params11 != null) {
                        Gson gsonR11 = r32.r();
                        String strH11 = c94.H(params11);
                        Type type11 = new bob().getType();
                        type11.getClass();
                        PurchaseV2Params purchaseV2Params = (PurchaseV2Params) gsonR11.fromJson(strH11, type11);
                        VipSkuDetail skuDetail = purchaseV2Params.getSkuDetail();
                        ReportBean reportBean = new ReportBean();
                        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                        ix1 ix1VarV = cVar.v();
                        reportBean.setBookId(ix1VarV != null ? ix1VarV.a() : null);
                        ix1 ix1VarV2 = cVar.v();
                        reportBean.setChapterId(ix1VarV2 != null ? ix1VarV2.b() : null);
                        ix1 ix1VarV3 = cVar.v();
                        reportBean.setChapterOrderId(ix1VarV3 != null ? Integer.valueOf(ix1VarV3.c()) : null);
                        ix1 ix1VarV4 = cVar.v();
                        reportBean.setTBookId(ix1VarV4 != null ? ix1VarV4.f() : null);
                        ix1 ix1VarV5 = cVar.v();
                        reportBean.setClipId(ix1VarV5 != null ? ix1VarV5.d() : null);
                        ix1 ix1VarV6 = cVar.v();
                        reportBean.setPlayTraceId(ix1VarV6 != null ? ix1VarV6.e() : null);
                        reportBean.setTraceId(ji1.r());
                        PurchaseV2Report report = purchaseV2Params.getReport();
                        reportBean.setReportInfo(report != null ? report.getReportInfo() : null);
                        PurchaseV2Report report2 = purchaseV2Params.getReport();
                        reportBean.setPageName(report2 != null ? report2.getPageName() : null);
                        PurchaseV2Report report3 = purchaseV2Params.getReport();
                        reportBean.setSceneName(report3 != null ? report3.getSceneName() : null);
                        PurchaseV2Report report4 = purchaseV2Params.getReport();
                        reportBean.setOrderSrc(report4 != null ? report4.getOrderSrc() : null);
                        PurchaseV2Report report5 = purchaseV2Params.getReport();
                        reportBean.setAdditionalInfo(report5 != null ? report5.getAdditionalInfo() : null);
                        reportBean.setQuickBuy(0);
                        Integer scene = purchaseV2Params.getScene();
                        if (scene == null) {
                            scene = 0;
                        }
                        reportBean.setPurchaseScene(scene);
                        com.newleaf.app.android.victor.paylib.a aVar = com.newleaf.app.android.victor.paylib.a.l;
                        com.newleaf.app.android.victor.paylib.a aVarA = sa2.A();
                        FragmentActivity fragmentActivityRequireActivity = webFragment2.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        aVarA.h(fragmentActivityRequireActivity, skuDetail, reportBean, new rl7(skuDetail, 22, webFragment2, webProtocol));
                    } else {
                        EarnRewardWebView earnRewardWebView18 = webFragment2.g;
                        if (earnRewardWebView18 != null) {
                            earnRewardWebView18.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params is null", webProtocol.getName(), null)));
                            Unit unit24 = Unit.a;
                        }
                    }
                } catch (Exception e) {
                    zy5 zy5Var12 = zy5.a;
                    yz0.D("WebFragment2, purchasev2 exception==>", e);
                    EarnRewardWebView earnRewardWebView19 = webFragment2.g;
                    if (earnRewardWebView19 != null) {
                        earnRewardWebView19.a(c94.G(new NativeProtocol(webProtocol.getId(), 2, "exception==>" + e, webProtocol.getName(), null)));
                        Unit unit25 = Unit.a;
                    }
                    LinkedHashMap linkedHashMapO = jl5.o("_err_code", "-99001");
                    linkedHashMapO.put("_err_info", "Web js function purchase exception: " + e);
                    lt8.a.I("m_error_log", "", linkedHashMapO);
                    Unit unit26 = Unit.a;
                }
                return true;
            case 304973791:
                if (!name.equals("updateWatchVideoData")) {
                    return false;
                }
                JsonObject params12 = webProtocol.getParams();
                if (params12 != null) {
                    Gson gsonR12 = r32.r();
                    String strH12 = c94.H(params12);
                    Type type12 = new onb().getType();
                    type12.getClass();
                    WebRewardUpdateWatchTask webRewardUpdateWatchTask = (WebRewardUpdateWatchTask) gsonR12.fromJson(strH12, type12);
                    List<WatchVideoTask> multiVideoTask = webRewardUpdateWatchTask.getMultiVideoTask();
                    if (multiVideoTask != null) {
                        for (WatchVideoTask watchVideoTask : multiVideoTask) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("condition==>" + watchVideoTask.getCondition() + ",");
                            sb.append("canStatistics==>" + watchVideoTask.getCanStatistics() + ",");
                            WatchTaskConfig watchVideo = watchVideoTask.getWatchVideo();
                            sb.append("playSeconds==>" + (watchVideo != null ? Integer.valueOf(watchVideo.getPlaySeconds()) : null) + ",");
                            WatchTaskConfig watchVideo2 = watchVideoTask.getWatchVideo();
                            sb.append("totalSeconds==>" + (watchVideo2 != null ? Integer.valueOf(watchVideo2.getTotalSeconds()) : null) + ",");
                            WatchTaskConfig watchVideo3 = watchVideoTask.getWatchVideo();
                            sb.append("statisticsMillisecond==>" + (watchVideo3 != null ? Long.valueOf(watchVideo3.getStatisticsMillisecond()) : null) + ",");
                            WatchTaskConfig watchVideo4 = watchVideoTask.getWatchVideo();
                            sb.append("finished==>" + (watchVideo4 != null ? Integer.valueOf(watchVideo4.getFinished()) : null) + "\n");
                            zy5 zy5Var13 = zy5.a;
                            zy5.a.e("reelshort", "updateWatchVideoData isTotalUpdate==>" + webRewardUpdateWatchTask.isTotalUpdate() + ", task==>" + ((Object) sb));
                        }
                        Unit unit27 = Unit.a;
                    }
                    if (webRewardUpdateWatchTask.isTotalUpdate()) {
                        Lazy lazy2 = q.a;
                        q.l();
                    } else {
                        Lazy lazy3 = q.a;
                        if (q.i() != null) {
                            q.n(webRewardUpdateWatchTask.getMultiVideoTask());
                        }
                    }
                    Lazy lazy4 = q.a;
                    WatchTaskConfig watchTaskConfigD = q.d();
                    if (watchTaskConfigD != null) {
                        if (watchTaskConfigD.getFinished() == 1) {
                            LiveEventBus.get(EventBusConfigKt.EVENT_WATCH_VIDEO_FINISHED).post(Boolean.TRUE);
                        }
                        Unit unit28 = Unit.a;
                        return true;
                    }
                } else {
                    zy5 zy5Var14 = zy5.a;
                    zy5.a.h("reelshort", "update watch video params is null");
                    EarnRewardWebView earnRewardWebView20 = webFragment2.g;
                    if (earnRewardWebView20 != null) {
                        earnRewardWebView20.a(dv9.i(webProtocol.getId(), 3, "update watch video params is null", webProtocol.getName(), null));
                        Unit unit29 = Unit.a;
                        return true;
                    }
                }
                return true;
            case 398254318:
                if (!name.equals("pushToSecondaryPage")) {
                    return false;
                }
                JsonObject params13 = webProtocol.getParams();
                if (params13 != null) {
                    Gson gsonR13 = r32.r();
                    String strH13 = c94.H(params13);
                    Type type13 = new snb().getType();
                    type13.getClass();
                    SecondaryPageParams secondaryPageParams = (SecondaryPageParams) gsonR13.fromJson(strH13, type13);
                    String pageName6 = secondaryPageParams.getPageName();
                    String strI = "success";
                    switch (pageName6.hashCode()) {
                        case -906336856:
                            if (pageName6.equals("search")) {
                                int i5 = SearchActivity.J;
                                Context contextRequireContext = webFragment2.requireContext();
                                contextRequireContext.getClass();
                                String fromPage = secondaryPageParams.getFromPage();
                                if (fromPage == null) {
                                    WebPageParams webPageParams = webFragment2.l;
                                    String pageName7 = webPageParams != null ? webPageParams.getPageName() : null;
                                    fromPage = pageName7 == null ? "" : pageName7;
                                }
                                String searchKey = secondaryPageParams.getSearchKey();
                                jr0.D(contextRequireContext, fromPage, searchKey != null ? searchKey : "");
                                Unit unit30 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit31 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case -709796667:
                            if (pageName6.equals("myWallet")) {
                                int i6 = WalletActivity.F;
                                Context contextRequireContext2 = webFragment2.requireContext();
                                contextRequireContext2.getClass();
                                String fromPage2 = secondaryPageParams.getFromPage();
                                if (fromPage2 == null) {
                                    WebPageParams webPageParams2 = webFragment2.l;
                                    String pageName8 = webPageParams2 != null ? webPageParams2.getPageName() : null;
                                    if (pageName8 != null) {
                                        str6 = pageName8;
                                    }
                                } else {
                                    str6 = fromPage2;
                                }
                                gf8.E(contextRequireContext2, str6);
                                Unit unit32 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit33 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case -689816127:
                            if (pageName6.equals("myCoupons")) {
                                int i7 = MyPropsManageActivity.E;
                                Context contextRequireContext3 = webFragment2.requireContext();
                                contextRequireContext3.getClass();
                                String fromPage3 = secondaryPageParams.getFromPage();
                                if (fromPage3 == null) {
                                    WebPageParams webPageParams3 = webFragment2.l;
                                    String pageName9 = webPageParams3 != null ? webPageParams3.getPageName() : null;
                                    if (pageName9 != null) {
                                        str6 = pageName9;
                                    }
                                } else {
                                    str6 = fromPage3;
                                }
                                p57.l(contextRequireContext3, str6, secondaryPageParams.getMyCouponsTableName());
                                Unit unit34 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit35 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case -215835231:
                            if (pageName6.equals("vipPointHistory")) {
                                int i8 = VipPointsHistoryActivity.F;
                                Context contextRequireContext4 = webFragment2.requireContext();
                                contextRequireContext4.getClass();
                                String fromPage4 = secondaryPageParams.getFromPage();
                                if (fromPage4 == null) {
                                    WebPageParams webPageParams4 = webFragment2.l;
                                    String pageName10 = webPageParams4 != null ? webPageParams4.getPageName() : null;
                                    if (pageName10 != null) {
                                        str6 = pageName10;
                                    }
                                } else {
                                    str6 = fromPage4;
                                }
                                te6.n0(contextRequireContext4, str6);
                                Unit unit36 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit37 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case 103149417:
                            if (pageName6.equals("login")) {
                                if (!l8c.m().Q()) {
                                    FragmentActivity activity2 = webFragment2.getActivity();
                                    if (activity2 != null) {
                                        String fromPage5 = secondaryPageParams.getFromPage();
                                        if (fromPage5 == null) {
                                            WebPageParams webPageParams5 = webFragment2.l;
                                            String pageName11 = webPageParams5 != null ? webPageParams5.getPageName() : null;
                                            fromPage5 = pageName11 == null ? "" : pageName11;
                                        }
                                        if (secondaryPageParams.getCloseCurrentPage()) {
                                            ca caVar = webFragment2.K;
                                            int i9 = LoginNewActivity.L;
                                            String userScene = secondaryPageParams.getUserScene();
                                            caVar.a(t57.j(activity2, fromPage5, userScene != null ? userScene : ""));
                                        } else {
                                            int i10 = LoginNewActivity.L;
                                            String userScene2 = secondaryPageParams.getUserScene();
                                            t57.e(activity2, fromPage5, userScene2 != null ? userScene2 : "", "main_scene", false);
                                        }
                                        Unit unit38 = Unit.a;
                                        i3 = 1;
                                    } else {
                                        Unit unit39 = Unit.a;
                                        strI = "activity is null";
                                    }
                                    Unit unit40 = Unit.a;
                                    i2 = i3;
                                    str = strI;
                                } else {
                                    strI = y02.i(l8c.m().z(), "already login, uid==>");
                                }
                                i3 = 2;
                                Unit unit41 = Unit.a;
                                i2 = i3;
                                str = strI;
                            } else {
                                Unit unit310 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case 109770977:
                            if (pageName6.equals("store")) {
                                int i11 = StoreActivity.E;
                                Context contextRequireContext5 = webFragment2.requireContext();
                                contextRequireContext5.getClass();
                                String fromPage6 = secondaryPageParams.getFromPage();
                                if (fromPage6 == null) {
                                    WebPageParams webPageParams6 = webFragment2.l;
                                    String pageName12 = webPageParams6 != null ? webPageParams6.getPageName() : null;
                                    str2 = pageName12 == null ? "" : pageName12;
                                } else {
                                    str2 = fromPage6;
                                }
                                ql4.F(contextRequireContext5, str2, null, 0, null, null, 60);
                                Unit unit42 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit311 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case 926934164:
                            if (pageName6.equals("history")) {
                                int i12 = MyListActivity.E;
                                Context contextRequireContext6 = webFragment2.requireContext();
                                contextRequireContext6.getClass();
                                String fromPage7 = secondaryPageParams.getFromPage();
                                if (fromPage7 == null) {
                                    WebPageParams webPageParams7 = webFragment2.l;
                                    String pageName13 = webPageParams7 != null ? webPageParams7.getPageName() : null;
                                    if (pageName13 != null) {
                                        str6 = pageName13;
                                    }
                                } else {
                                    str6 = fromPage7;
                                }
                                w34.z(contextRequireContext6, str6, secondaryPageParams.getMyListTableName());
                                Unit unit43 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit312 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case 1057177676:
                            if (pageName6.equals("vipMemberCenter")) {
                                Context contextRequireContext7 = webFragment2.requireContext();
                                contextRequireContext7.getClass();
                                String fromPage8 = secondaryPageParams.getFromPage();
                                if (fromPage8 == null) {
                                    WebPageParams webPageParams8 = webFragment2.l;
                                    String pageName14 = webPageParams8 != null ? webPageParams8.getPageName() : null;
                                    str3 = pageName14 == null ? "" : pageName14;
                                } else {
                                    str3 = fromPage8;
                                }
                                WebPageParams webPageParams9 = webFragment2.l;
                                ql4.D(contextRequireContext7, str3, null, null, null, null, null, 0, (webPageParams9 == null || (appEntry2 = webPageParams9.getAppEntry()) == null) ? "" : appEntry2, new t3b(3, secondaryPageParams, webFragment2), 508);
                                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                                WebPageParams webPageParams10 = webFragment2.l;
                                if (webPageParams10 != null && (appEntry = webPageParams10.getAppEntry()) != null) {
                                    str6 = appEntry;
                                }
                                cVar2.j1("appEntry_click", str6, null);
                                Unit unit44 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit313 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case 1100650276:
                            if (pageName6.equals("rewards")) {
                                int i13 = EarnRewardsActivity.H;
                                Context contextRequireContext8 = webFragment2.requireContext();
                                contextRequireContext8.getClass();
                                String fromPage9 = secondaryPageParams.getFromPage();
                                if (fromPage9 == null) {
                                    WebPageParams webPageParams11 = webFragment2.l;
                                    fromPage9 = webPageParams11 != null ? webPageParams11.getPageName() : null;
                                    str6 = fromPage9 != null ? fromPage9 : "";
                                }
                                mf9.m(contextRequireContext8, str6, null, 28);
                                Unit unit45 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit314 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        case 1280431771:
                            if (pageName6.equals("voteRankingPage")) {
                                int i14 = EpisodeVoteActivity.E;
                                Context contextRequireContext9 = webFragment2.requireContext();
                                contextRequireContext9.getClass();
                                sa2.G(contextRequireContext9, new l7a(secondaryPageParams, 27));
                                Unit unit46 = Unit.a;
                                str = "success";
                                i2 = 1;
                            } else {
                                Unit unit315 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            }
                            break;
                        default:
                            Unit unit316 = Unit.a;
                            str = "params error";
                            i2 = 3;
                            break;
                    }
                    if (secondaryPageParams.getWaitOnExit() == 1 && i2 == 1) {
                        ((eob) webFragment2.l()).r(webProtocol2);
                        return true;
                    }
                    EarnRewardWebView earnRewardWebView21 = webFragment2.g;
                    if (earnRewardWebView21 != null) {
                        earnRewardWebView21.a(c94.G(new NativeProtocol(webProtocol.getId(), i2, str, webProtocol.getName(), null)));
                        return true;
                    }
                } else {
                    EarnRewardWebView earnRewardWebView22 = webFragment2.g;
                    if (earnRewardWebView22 != null) {
                        earnRewardWebView22.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                        Unit unit47 = Unit.a;
                        return true;
                    }
                }
                return true;
            case 417371004:
                if (!name.equals("goBindEmailTask")) {
                    return false;
                }
                JsonObject params14 = webProtocol.getParams();
                if (params14 != null) {
                    Gson gsonR14 = r32.r();
                    String strH14 = c94.H(params14);
                    Type type14 = new cob().getType();
                    type14.getClass();
                    BindEmailTaskParams bindEmailTaskParams = (BindEmailTaskParams) gsonR14.fromJson(strH14, type14);
                    if (k.k.l()) {
                        eob eobVar2 = (eob) webFragment2.l();
                        boolean hasEmailSend = bindEmailTaskParams.getHasEmailSend();
                        String email = bindEmailTaskParams.getEmail();
                        eobVar2.j(new yk5(7, null, hasEmailSend, email == null ? "" : email, null, null, null, null, 1998));
                        Unit unit48 = Unit.a;
                        return true;
                    }
                    String scene2 = bindEmailTaskParams.getScene();
                    Context context = webFragment2.getContext();
                    if (context != null) {
                        int i15 = BindEmailActivityV3.F;
                        te6.o0(context, scene2, "earn_rewards");
                        ((eob) webFragment2.l()).k(webProtocol2);
                        Unit unit49 = Unit.a;
                        return true;
                    }
                } else {
                    zy5 zy5Var15 = zy5.a;
                    zy5.a.h("reelshort", "bind email task params is null");
                    EarnRewardWebView earnRewardWebView23 = webFragment2.g;
                    if (earnRewardWebView23 != null) {
                        earnRewardWebView23.a(dv9.i(webProtocol.getId(), 3, "bind email task params is null", webProtocol.getName(), null));
                        Unit unit50 = Unit.a;
                        return true;
                    }
                }
                return true;
            case 465376638:
                if (!name.equals("goTapjoyTask")) {
                    return false;
                }
                FragmentActivity activity3 = webFragment2.getActivity();
                if (activity3 != null) {
                    ((eob) webFragment2.l()).q(webProtocol);
                    AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                    if (com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
                        CmsAdSdk.INSTANCE.umpCheck(activity3, new qza(activity3));
                    } else {
                        wg wgVarH = wg.c.h();
                        WebPageParams webPageParams12 = webFragment2.l;
                        String str8 = (webPageParams12 == null || (sceneName = webPageParams12.getSceneName()) == null) ? "" : sceneName;
                        WebPageParams webPageParams13 = webFragment2.l;
                        wgVarH.a(activity3, str8, (webPageParams13 == null || (pageName = webPageParams13.getPageName()) == null) ? "" : pageName, false, new a15(activity3, 7), null);
                    }
                    Unit unit51 = Unit.a;
                    return true;
                }
                return true;
            case 769661017:
                if (!name.equals("webPayFeedback") || (pr9Var = webFragment2.C) == null) {
                    return false;
                }
                pr9Var.invoke();
                Unit unit52 = Unit.a;
                return true;
            case 838331092:
                if (!name.equals("clickBanner")) {
                    return false;
                }
                JsonObject params15 = webProtocol.getParams();
                if (params15 != null) {
                    Gson gsonR15 = r32.r();
                    String strH15 = c94.H(params15);
                    Type type15 = new pnb().getType();
                    type15.getClass();
                    HallBannerInfo hallBannerInfo = (HallBannerInfo) gsonR15.fromJson(strH15, type15);
                    String strJ = ji1.j(1, 90001, 1);
                    if (2 == hallBannerInfo.getJumpType() && 2 == hallBannerInfo.getAppPage()) {
                        com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                        WebPageParams webPageParams14 = webFragment2.l;
                        String str9 = (webPageParams14 == null || (pageName4 = webPageParams14.getPageName()) == null) ? "" : pageName4;
                        String book_id = hallBannerInfo.getBook_id();
                        com.newleaf.app.android.victor.report.kissreport.c.j(cVar3, str9, book_id == null ? "" : book_id, null, null, 90001, 0, null, null, strJ, false, null, null, null, null, 0, 0, null, 130796);
                        Context context2 = webFragment2.getContext();
                        if (context2 != null) {
                            w childFragmentManager = webFragment2.getChildFragmentManager();
                            childFragmentManager.getClass();
                            qr5 lifecycle = webFragment2.getLifecycle();
                            lifecycle.getClass();
                            WebPageParams webPageParams15 = webFragment2.l;
                            String str10 = (webPageParams15 == null || (pageName3 = webPageParams15.getPageName()) == null) ? "" : pageName3;
                            String book_id2 = hallBannerInfo.getBook_id();
                            com.newleaf.app.android.victor.hall.discover.dialog.b.a(context2, childFragmentManager, lifecycle, str10, book_id2 == null ? "" : book_id2, 90001, strJ, null, null, null, 896);
                            Unit unit53 = Unit.a;
                            return true;
                        }
                    } else {
                        if (4 == hallBannerInfo.getJumpType()) {
                            ds5 ds5Var = (ds5) webFragment2.getViewLifecycleOwnerLiveData().getValue();
                            if (ds5Var != null) {
                                ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new WebFragment2$processWebMessage$3$22$2(hallBannerInfo, ds5Var, webFragment2, null), 3);
                            }
                            Unit unit54 = Unit.a;
                            return true;
                        }
                        if (2 != hallBannerInfo.getJumpType() || 1 != hallBannerInfo.getAppPage()) {
                            BannerJumpParam jump_param = hallBannerInfo.getJump_param();
                            i.a(hallBannerInfo, 90001, null, "iadBanner", 0, 0, 0, jump_param != null ? jump_param.getStart_play() : null, null, "earnRewardBanner", null, 0, 0, null, null, null, 129772);
                            Unit unit55 = Unit.a;
                            return true;
                        }
                        Context context3 = webFragment2.getContext();
                        if (context3 != null) {
                            int i16 = StoreActivity.E;
                            WebPageParams webPageParams16 = webFragment2.l;
                            ql4.F(context3, (webPageParams16 == null || (pageName2 = webPageParams16.getPageName()) == null) ? "" : pageName2, null, 0, null, null, 60);
                            Unit unit56 = Unit.a;
                            return true;
                        }
                    }
                }
                return true;
            case 863170691:
                if (!name.equals("commonPopShow")) {
                    return false;
                }
                JsonObject params16 = webProtocol.getParams();
                if (params16 != null) {
                    Gson gsonR16 = r32.r();
                    String strH16 = c94.H(params16);
                    Type type16 = new xnb().getType();
                    type16.getClass();
                    CommonPopShowParams commonPopShowParams = (CommonPopShowParams) gsonR16.fromJson(strH16, type16);
                    TabType tabTypeB = nk2.b();
                    zy5 zy5Var16 = zy5.a;
                    zy5.a.f("reelshort", "receive web common pop show, cur tabType==>" + tabTypeB);
                    int condition2 = commonPopShowParams.getCondition();
                    if (condition2 == PopScene.REWARDS_TASK.getCondition()) {
                        yt9 yt9Var = e.a;
                        ArrayList arrayListJ = e.j();
                        if (arrayListJ != null) {
                            int size = arrayListJ.size();
                            int i17 = 0;
                            while (i17 < size) {
                                Object obj = arrayListJ.get(i17);
                                i17++;
                                HashMap map = nk2.a;
                                nk2.a(TabType.REWARDS).a((qk2) obj);
                            }
                            Unit unit57 = Unit.a;
                        }
                        EarnRewardWebView earnRewardWebView24 = webFragment2.g;
                        if (earnRewardWebView24 != null) {
                            earnRewardWebView24.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                            Unit unit58 = Unit.a;
                            return true;
                        }
                    } else if (condition2 == PopScene.REWARDS_VIP.getCondition()) {
                        yt9 yt9Var2 = e.a;
                        ArrayList arrayListK = e.k();
                        if (arrayListK != null) {
                            int size2 = arrayListK.size();
                            int i18 = 0;
                            while (i18 < size2) {
                                Object obj2 = arrayListK.get(i18);
                                i18++;
                                HashMap map2 = nk2.a;
                                nk2.a(TabType.REWARDS).a((qk2) obj2);
                            }
                            Unit unit59 = Unit.a;
                        }
                        EarnRewardWebView earnRewardWebView25 = webFragment2.g;
                        if (earnRewardWebView25 != null) {
                            earnRewardWebView25.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                            Unit unit60 = Unit.a;
                            return true;
                        }
                    } else if (condition2 == PopScene.H5_ACTIVITY.getCondition()) {
                        yt9 yt9Var3 = e.a;
                        ArrayList arrayListD = e.d();
                        if (arrayListD != null) {
                            int size3 = arrayListD.size();
                            int i19 = 0;
                            while (i19 < size3) {
                                Object obj3 = arrayListD.get(i19);
                                i19++;
                                nk2.c().a((qk2) obj3);
                            }
                            Unit unit61 = Unit.a;
                        }
                        EarnRewardWebView earnRewardWebView26 = webFragment2.g;
                        if (earnRewardWebView26 != null) {
                            earnRewardWebView26.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                            Unit unit62 = Unit.a;
                            return true;
                        }
                    } else {
                        EarnRewardWebView earnRewardWebView27 = webFragment2.g;
                        if (earnRewardWebView27 != null) {
                            earnRewardWebView27.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, dv9.h("params condition error,condition==>", commonPopShowParams.getCondition()), webProtocol.getName(), null)));
                            Unit unit63 = Unit.a;
                            return true;
                        }
                    }
                } else {
                    zy5 zy5Var17 = zy5.a;
                    zy5.a.h("reelshort", "common pop show params is null");
                    EarnRewardWebView earnRewardWebView28 = webFragment2.g;
                    if (earnRewardWebView28 != null) {
                        earnRewardWebView28.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                        Unit unit64 = Unit.a;
                        return true;
                    }
                }
                return true;
            case 990353216:
                if (!name.equals("earnRewardClosePage")) {
                    return false;
                }
                JsonObject params17 = webProtocol.getParams();
                if (params17 == null) {
                    zy5 zy5Var18 = zy5.a;
                    zy5.a.h("reelshort", "earn reward close page params is null");
                    Unit unit65 = Unit.a;
                    return true;
                }
                Gson gsonR17 = r32.r();
                String strH17 = c94.H(params17);
                Type type17 = new qnb().getType();
                type17.getClass();
                webFragment2.F(((EarnRewardClosePageParams) gsonR17.fromJson(strH17, type17)).isChecked());
                return true;
            case 1203603838:
                if (!name.equals("webPerformanceMonitor")) {
                    return false;
                }
                JsonObject params18 = webProtocol.getParams();
                if (params18 != null) {
                    Gson gsonR18 = r32.r();
                    String strH18 = c94.H(params18);
                    Type type18 = new ynb().getType();
                    type18.getClass();
                    WebPerformanceParams webPerformanceParams = (WebPerformanceParams) gsonR18.fromJson(strH18, type18);
                    kp2 kp2Var = webFragment2.x;
                    if (kp2Var != null) {
                        webPerformanceParams.getClass();
                        kp2Var.invoke(webPerformanceParams);
                        Unit unit66 = Unit.a;
                    }
                    EarnRewardWebView earnRewardWebView29 = webFragment2.g;
                    if (earnRewardWebView29 != null) {
                        earnRewardWebView29.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                        Unit unit67 = Unit.a;
                        return true;
                    }
                } else {
                    zy5 zy5Var19 = zy5.a;
                    zy5.a.h("reelshort", "web performance monitor params is null");
                    EarnRewardWebView earnRewardWebView30 = webFragment2.g;
                    if (earnRewardWebView30 != null) {
                        earnRewardWebView30.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                        Unit unit68 = Unit.a;
                        return true;
                    }
                }
                return true;
            case 1244539141:
                if (!name.equals("pageRender")) {
                    return false;
                }
                webFragment2.A().removeCallbacks(webFragment2.L);
                ((s24) webFragment2.k()).r.f();
                Function0 function2 = webFragment2.r;
                if (function2 != null) {
                    function2.invoke();
                    Unit unit69 = Unit.a;
                }
                EarnRewardWebView earnRewardWebView31 = webFragment2.g;
                if (earnRewardWebView31 != null) {
                    earnRewardWebView31.a(c94.G(new NativeProtocol(webProtocol.getId(), 1, "success", webProtocol.getName(), null)));
                    Unit unit70 = Unit.a;
                    return true;
                }
                return true;
            case 1359902090:
                if (!name.equals("updatePermissionStatus")) {
                    return false;
                }
                JsonObject params19 = webProtocol.getParams();
                if (params19 != null) {
                    Gson gsonR19 = r32.r();
                    String strH19 = c94.H(params19);
                    Type type19 = new wnb().getType();
                    type19.getClass();
                    final ChangePermissionParams changePermissionParams = (ChangePermissionParams) gsonR19.fromJson(strH19, type19);
                    FragmentActivity activity4 = webFragment2.getActivity();
                    AppCompatActivity appCompatActivity = activity4 instanceof AppCompatActivity ? (AppCompatActivity) activity4 : null;
                    if (appCompatActivity == null) {
                        zy5 zy5Var20 = zy5.a;
                        zy5.a.h("reelshort", "WebFragment already detach from window");
                        EarnRewardWebView earnRewardWebView32 = webFragment2.g;
                        if (earnRewardWebView32 != null) {
                            earnRewardWebView32.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                            Unit unit71 = Unit.a;
                        }
                        Unit unit72 = Unit.a;
                        return true;
                    }
                    String permission2 = changePermissionParams.getPermission();
                    if (Intrinsics.b(permission2, RewardConstant$PermissionName.PUSH.getValue())) {
                        so7 so7VarE0 = tv.E(appCompatActivity).e0("android.permission.POST_NOTIFICATIONS");
                        if (Build.VERSION.SDK_INT >= 33) {
                            so7VarE0.p = new xw6(appCompatActivity, 8);
                        } else {
                            so7VarE0.e(new xw6(appCompatActivity, 9));
                        }
                        final int i20 = 0;
                        so7VarE0.f(new xu8() { // from class: fnb
                            @Override // defpackage.xu8
                            public final void b(boolean z2, ArrayList arrayList2, ArrayList arrayList3) {
                                int i21 = i20;
                                WebProtocol webProtocol3 = webProtocol;
                                WebFragment2 webFragment3 = webFragment2;
                                ChangePermissionParams changePermissionParams2 = changePermissionParams;
                                switch (i21) {
                                    case 0:
                                        Regex regex = WebFragment2.M;
                                        PermissionResult permissionResult = new PermissionResult(changePermissionParams2.getPermission(), z2 ? "1" : "2");
                                        EarnRewardWebView earnRewardWebView33 = webFragment3.g;
                                        if (earnRewardWebView33 != null) {
                                            String json = qc4.a.toJson(new NativeProtocol(webProtocol3.getId(), 0, null, webProtocol3.getName(), permissionResult, 6, null));
                                            json.getClass();
                                            earnRewardWebView33.a(json);
                                        }
                                        break;
                                    default:
                                        Regex regex2 = WebFragment2.M;
                                        PermissionResult permissionResult2 = new PermissionResult(changePermissionParams2.getPermission(), z2 ? "1" : "2");
                                        EarnRewardWebView earnRewardWebView34 = webFragment3.g;
                                        if (earnRewardWebView34 != null) {
                                            String json2 = qc4.a.toJson(new NativeProtocol(webProtocol3.getId(), 0, null, webProtocol3.getName(), permissionResult2, 6, null));
                                            json2.getClass();
                                            earnRewardWebView34.a(json2);
                                        }
                                        break;
                                }
                            }
                        });
                        Unit unit73 = Unit.a;
                        return true;
                    }
                    if (Intrinsics.b(permission2, RewardConstant$PermissionName.CALENDAR.getValue())) {
                        so7 so7VarE1 = tv.E(appCompatActivity).e0("android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR");
                        so7VarE1.p = new xw6(appCompatActivity, 10);
                        final int i21 = 1;
                        so7VarE1.f(new xu8() { // from class: fnb
                            @Override // defpackage.xu8
                            public final void b(boolean z2, ArrayList arrayList2, ArrayList arrayList3) {
                                int i22 = i21;
                                WebProtocol webProtocol3 = webProtocol;
                                WebFragment2 webFragment3 = webFragment2;
                                ChangePermissionParams changePermissionParams2 = changePermissionParams;
                                switch (i22) {
                                    case 0:
                                        Regex regex = WebFragment2.M;
                                        PermissionResult permissionResult = new PermissionResult(changePermissionParams2.getPermission(), z2 ? "1" : "2");
                                        EarnRewardWebView earnRewardWebView33 = webFragment3.g;
                                        if (earnRewardWebView33 != null) {
                                            String json = qc4.a.toJson(new NativeProtocol(webProtocol3.getId(), 0, null, webProtocol3.getName(), permissionResult, 6, null));
                                            json.getClass();
                                            earnRewardWebView33.a(json);
                                        }
                                        break;
                                    default:
                                        Regex regex2 = WebFragment2.M;
                                        PermissionResult permissionResult2 = new PermissionResult(changePermissionParams2.getPermission(), z2 ? "1" : "2");
                                        EarnRewardWebView earnRewardWebView34 = webFragment3.g;
                                        if (earnRewardWebView34 != null) {
                                            String json2 = qc4.a.toJson(new NativeProtocol(webProtocol3.getId(), 0, null, webProtocol3.getName(), permissionResult2, 6, null));
                                            json2.getClass();
                                            earnRewardWebView34.a(json2);
                                        }
                                        break;
                                }
                            }
                        });
                        Unit unit74 = Unit.a;
                        return true;
                    }
                    EarnRewardWebView earnRewardWebView33 = webFragment2.g;
                    if (earnRewardWebView33 != null) {
                        earnRewardWebView33.a(c94.G(new NativeProtocol(webProtocol.getId(), 5, "not support", webProtocol.getName(), null)));
                        Unit unit75 = Unit.a;
                        return true;
                    }
                } else {
                    zy5 zy5Var21 = zy5.a;
                    zy5.a.h("reelshort", "change permission params is null");
                    EarnRewardWebView earnRewardWebView34 = webFragment2.g;
                    if (earnRewardWebView34 != null) {
                        earnRewardWebView34.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                        Unit unit76 = Unit.a;
                        return true;
                    }
                }
                return true;
            case 1643071018:
                if (!name.equals("playEffectSound")) {
                    return false;
                }
                JsonObject params20 = webProtocol.getParams();
                if (params20 != null) {
                    Gson gsonR20 = r32.r();
                    String strH20 = c94.H(params20);
                    Type type20 = new znb().getType();
                    type20.getClass();
                    PlaySoundParams playSoundParams = (PlaySoundParams) gsonR20.fromJson(strH20, type20);
                    String soundFileName = playSoundParams.getSoundFileName();
                    if (soundFileName == null || soundFileName.length() == 0) {
                        EarnRewardWebView earnRewardWebView35 = webFragment2.g;
                        if (earnRewardWebView35 == null) {
                            return true;
                        }
                        earnRewardWebView35.a(dv9.i(webProtocol.getId(), 3, "params soundFileName is null or empty", webProtocol.getName(), null));
                        Unit unit77 = Unit.a;
                        return true;
                    }
                    String[] list = webFragment2.getResources().getAssets().list("audio");
                    if (list != null) {
                        int length = list.length;
                        int i22 = 0;
                        while (true) {
                            if (i22 >= length) {
                                str4 = null;
                                break;
                            }
                            str4 = list[i22];
                            if (d.q(str4, playSoundParams.getSoundFileName(), z)) {
                                break;
                            }
                            i22++;
                            z = true;
                        }
                        if (str4 != null) {
                            SoundPool soundPool = eq9.a;
                            eq9.c(playSoundParams.getSoundFileName());
                            EarnRewardWebView earnRewardWebView36 = webFragment2.g;
                            if (earnRewardWebView36 != null) {
                                earnRewardWebView36.a(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                                Unit unit78 = Unit.a;
                                return true;
                            }
                        } else {
                            earnRewardWebView = webFragment2.g;
                            if (earnRewardWebView != null) {
                                earnRewardWebView.a(dv9.i(webProtocol.getId(), 3, "params file name not found", webProtocol.getName(), null));
                                Unit unit79 = Unit.a;
                                return true;
                            }
                        }
                    } else {
                        earnRewardWebView = webFragment2.g;
                        if (earnRewardWebView != null) {
                            earnRewardWebView.a(dv9.i(webProtocol.getId(), 3, "params file name not found", webProtocol.getName(), null));
                            Unit unit710 = Unit.a;
                            return true;
                        }
                    }
                } else {
                    EarnRewardWebView earnRewardWebView37 = webFragment2.g;
                    if (earnRewardWebView37 != null) {
                        earnRewardWebView37.a(dv9.i(webProtocol.getId(), 3, "params is null", webProtocol.getName(), null));
                        Unit unit80 = Unit.a;
                        return true;
                    }
                }
                return true;
            case 1743324417:
                if (!name.equals("purchase")) {
                    return false;
                }
                try {
                    JsonObject params21 = webProtocol.getParams();
                    if (params21 == null) {
                        EarnRewardWebView earnRewardWebView38 = webFragment2.g;
                        if (earnRewardWebView38 == null) {
                            return true;
                        }
                        earnRewardWebView38.a(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params is null", webProtocol.getName(), null)));
                        Unit unit81 = Unit.a;
                        return true;
                    }
                    Gson gsonR21 = r32.r();
                    String strH21 = c94.H(params21);
                    Type type21 = new aob().getType();
                    type21.getClass();
                    PurchaseParams purchaseParams = (PurchaseParams) gsonR21.fromJson(strH21, type21);
                    if (!Intrinsics.b(purchaseParams.getPayType(), "2")) {
                        EarnRewardWebView earnRewardWebView39 = webFragment2.g;
                        if (earnRewardWebView39 == null) {
                            return true;
                        }
                        earnRewardWebView39.a(c94.G(new NativeProtocol(webProtocol.getId(), 5, "payType is not google", webProtocol.getName(), null)));
                        Unit unit82 = Unit.a;
                        return true;
                    }
                    PurchaseParams.PayParams payParams = purchaseParams.getPayParams();
                    VipSkuDetail vipSkuDetail = (VipSkuDetail) r32.r().fromJson(payParams.getSkuDetail(), VipSkuDetail.class);
                    if (TextUtils.isEmpty(vipSkuDetail != null ? vipSkuDetail.getIdentifier() : null) && vipSkuDetail != null) {
                        vipSkuDetail.setIdentifier(payParams.getOfferId());
                        Unit unit83 = Unit.a;
                    }
                    if (TextUtils.isEmpty(vipSkuDetail != null ? vipSkuDetail.getBasePlanId() : null) && vipSkuDetail != null) {
                        vipSkuDetail.setBasePlanId(payParams.getBasePlanId());
                        Unit unit84 = Unit.a;
                    }
                    ReportBean reportBean2 = new ReportBean();
                    String bookId = payParams.getBookId();
                    if (bookId == null) {
                        bookId = "";
                    }
                    reportBean2.setBookId(bookId);
                    reportBean2.setChapterId(payParams.getChapId());
                    Integer chapOrderId = payParams.getChapOrderId();
                    if (chapOrderId == null) {
                        chapOrderId = 0;
                    }
                    reportBean2.setChapterOrderId(chapOrderId);
                    reportBean2.setTBookId(payParams.getTBookId());
                    reportBean2.setClipId(payParams.getClipId());
                    reportBean2.setPlayTraceId(payParams.getPlayTraceId());
                    reportBean2.setTraceId(ji1.r());
                    reportBean2.setReportInfo(payParams.getReportInfo());
                    String pageName15 = payParams.getPageName();
                    if (pageName15 == null) {
                        pageName15 = "";
                    }
                    reportBean2.setPageName(pageName15);
                    String sceneName3 = payParams.getSceneName();
                    if (sceneName3 == null) {
                        sceneName3 = "";
                    }
                    reportBean2.setSceneName(sceneName3);
                    reportBean2.setOrderSrc(payParams.getOrderSrc());
                    reportBean2.setAdditionalInfo(payParams.getAdditionalInfo());
                    reportBean2.setQuickBuy(0);
                    Integer scene3 = payParams.getScene();
                    if (scene3 == null) {
                        scene3 = 0;
                    }
                    reportBean2.setPurchaseScene(scene3);
                    com.newleaf.app.android.victor.paylib.a aVar2 = com.newleaf.app.android.victor.paylib.a.l;
                    com.newleaf.app.android.victor.paylib.a aVarA2 = sa2.A();
                    FragmentActivity fragmentActivityRequireActivity2 = webFragment2.requireActivity();
                    fragmentActivityRequireActivity2.getClass();
                    aVarA2.h(fragmentActivityRequireActivity2, vipSkuDetail, reportBean2, new hnb(vipSkuDetail, webFragment2, payParams, webProtocol));
                    Unit unit85 = Unit.a;
                    return true;
                } catch (Exception e2) {
                    zy5 zy5Var22 = zy5.a;
                    yz0.D("WebFragment2, purchase exception==>", e2);
                    EarnRewardWebView earnRewardWebView40 = webFragment2.g;
                    if (earnRewardWebView40 != null) {
                        earnRewardWebView40.a(c94.G(new NativeProtocol(webProtocol.getId(), 2, "exception==>" + e2, webProtocol.getName(), null)));
                        Unit unit86 = Unit.a;
                    }
                    LinkedHashMap linkedHashMapO2 = jl5.o("_err_code", "-99001");
                    linkedHashMapO2.put("_err_info", "Web js function purchase exception: " + e2);
                    lt8.a.I("m_error_log", "", linkedHashMapO2);
                    Unit unit87 = Unit.a;
                    return true;
                }
            case 2043160751:
                if (!name.equals("webPaySuccess")) {
                    return false;
                }
                try {
                    JsonObject params22 = webProtocol.getParams();
                    if (params22 == null || (asJsonObject = params22.getAsJsonObject("checkRespon")) == null) {
                        return true;
                    }
                    Gson gsonR22 = r32.r();
                    String string = asJsonObject.toString();
                    Type type22 = new rnb().getType();
                    type22.getClass();
                    webFragment2.getClass();
                    Unit unit88 = Unit.a;
                    return true;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return true;
                }
            case 2071209640:
                if (!name.equals("confirmClick")) {
                    return false;
                }
                Function1 function3 = webFragment2.u;
                if (function3 == null) {
                    return true;
                }
                function3.invoke(webProtocol.getParams());
                Unit unit89 = Unit.a;
                return true;
            case 2126452304:
                if (!name.equals("getReportParams")) {
                    return false;
                }
                EarnRewardWebView earnRewardWebView41 = webFragment2.g;
                if (earnRewardWebView41 == null) {
                    return true;
                }
                String id3 = webProtocol.getId();
                String name3 = webProtocol.getName();
                WebPageParams webPageParams17 = webFragment2.l;
                if (webPageParams17 == null || (pageName5 = webPageParams17.getPageName()) == null) {
                    pageName5 = lt8.a.a;
                }
                String str11 = pageName5;
                WebPageParams webPageParams18 = webFragment2.l;
                String str12 = (webPageParams18 == null || (sceneName2 = webPageParams18.getSceneName()) == null) ? "" : sceneName2;
                WebPageParams webPageParams19 = webFragment2.l;
                if (webPageParams19 == null || (prePageName = webPageParams19.getPrePageName()) == null) {
                    x43 x43Var = webFragment2.w;
                    if (x43Var != null) {
                        String prePageName = (String) x43Var.invoke();
                        str5 = prePageName;
                    } else {
                        str5 = null;
                    }
                } else {
                    str5 = prePageName;
                }
                WebPageParams webPageParams20 = webFragment2.l;
                String bookId2 = webPageParams20 != null ? webPageParams20.getBookId() : null;
                WebPageParams webPageParams21 = webFragment2.l;
                String tBookId = webPageParams21 != null ? webPageParams21.getTBookId() : null;
                WebPageParams webPageParams22 = webFragment2.l;
                String chapId = webPageParams22 != null ? webPageParams22.getChapId() : null;
                WebPageParams webPageParams23 = webFragment2.l;
                Integer chapOrderId2 = webPageParams23 != null ? webPageParams23.getChapOrderId() : null;
                WebPageParams webPageParams24 = webFragment2.l;
                String clipId = webPageParams24 != null ? webPageParams24.getClipId() : null;
                WebPageParams webPageParams25 = webFragment2.l;
                String playTraceId = webPageParams25 != null ? webPageParams25.getPlayTraceId() : null;
                WebPageParams webPageParams26 = webFragment2.l;
                String reportInfo = webPageParams26 != null ? webPageParams26.getReportInfo() : null;
                WebPageParams webPageParams27 = webFragment2.l;
                Integer trigger_timing = webPageParams27 != null ? webPageParams27.getTrigger_timing() : null;
                Function0 function4 = webFragment2.A;
                earnRewardWebView41.a(c94.G(new NativeProtocol(id3, 0, null, name3, new GetReportParams(str11, str12, str5, bookId2, tBookId, chapId, chapOrderId2, clipId, playTraceId, reportInfo, trigger_timing, function4 != null ? ((Number) function4.invoke()).intValue() : -1), 6, null)));
                Unit unit90 = Unit.a;
                return true;
            default:
                return false;
        }
    }

    public static final void v(WebFragment2 webFragment2, String str, String str2, Integer num) {
        WebPageParams webPageParams = webFragment2.l;
        LiveEventBus.get("recharge_success").post(new fo8(str == null ? "" : str, str2 == null ? "" : str2, "reward_web", num != null ? num.intValue() : 0, true, Intrinsics.b(webPageParams != null ? webPageParams.getAppEntry() : null, "interact") ? "interact" : "normal"));
    }

    public final Handler A() {
        return (Handler) this.f2429i.getValue();
    }

    public final void B() {
        FragmentActivity activity = getActivity();
        int i2 = 5;
        if (activity != null) {
            SparseArray sparseArray = rc7.a;
            int iHashCode = activity.hashCode();
            rc7.a.put(iHashCode, new com.newleaf.app.android.victor.ad.i(new a0b(iHashCode, 5)));
            activity.getLifecycle().a(new rc(iHashCode, 1));
        }
        LiveEventBus.get("event_bus_offer_wall_success", oc7.class).observe(this, new bnb(this, i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        String tag;
        EarnRewardWebView earnRewardWebView;
        EarnRewardWebView earnRewardWebView2;
        String tag2;
        EarnRewardWebView earnRewardWebView3 = this.g;
        if (earnRewardWebView3 != null) {
            Stack stack = kqb.a;
            kqb.d(earnRewardWebView3);
        }
        String strI = null;
        this.g = null;
        Context context = getContext();
        if (context != null) {
            z("webview_create_start", false);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Stack stack2 = kqb.a;
            EarnRewardWebView earnRewardWebViewB = kqb.b(context, new oq(2, ref$ObjectRef));
            this.g = earnRewardWebViewB;
            int i2 = 1;
            if (earnRewardWebViewB != null) {
                MyWebViewClient mWebClient = earnRewardWebViewB.getMWebClient();
                WebPageParams webPageParams = this.l;
                String traceId = webPageParams != null ? webPageParams.getTraceId() : null;
                mWebClient.setExtendedLoadFailureEnabled(!(traceId == null || traceId.length() == 0));
                WebPageParams webPageParams2 = this.l;
                if (webPageParams2 == null || (tag2 = webPageParams2.getTag()) == null) {
                    tag2 = "EarnRewardsWebFragment";
                }
                kqb.c.put(Integer.valueOf(System.identityHashCode(earnRewardWebViewB)), new jqb(new WeakReference(earnRewardWebViewB), tag2, kqb.b.contains(tag2)));
                kqb.c(earnRewardWebViewB, true);
            }
            if (Build.VERSION.SDK_INT >= 26 && (earnRewardWebView2 = this.g) != null) {
                earnRewardWebView2.setRendererPriorityPolicy(2, false);
            }
            WebPageParams webPageParams3 = this.l;
            if (webPageParams3 != null && (tag = webPageParams3.getTag()) != null && (earnRewardWebView = this.g) != null) {
                earnRewardWebView.setTag(tag);
            }
            WebPageParams webPageParams4 = this.l;
            if ((webPageParams4 != null ? webPageParams4.getWebViewBackgroundColor() : Integer.MIN_VALUE) != Integer.MIN_VALUE) {
                zy5 zy5Var = zy5.a;
                WebPageParams webPageParams5 = this.l;
                zy5.a.f("reelshort", "WebFragment,set webview background color==>" + (webPageParams5 != null ? Integer.valueOf(webPageParams5.getWebViewBackgroundColor()) : null));
                EarnRewardWebView earnRewardWebView4 = this.g;
                if (earnRewardWebView4 != null) {
                    WebPageParams webPageParams6 = this.l;
                    earnRewardWebView4.setBackgroundColor(webPageParams6 != null ? webPageParams6.getWebViewBackgroundColor() : 0);
                }
                WebPageParams webPageParams7 = this.l;
                if (webPageParams7 != null && webPageParams7.getWebViewBackgroundColor() == 0) {
                    ((s24) k()).r.setBackgroundColor(0);
                }
            }
            EarnRewardWebView earnRewardWebView5 = this.g;
            if (earnRewardWebView5 != null) {
                earnRewardWebView5.setRendererGoneListener(new dnb(this, i2));
                earnRewardWebView5.setFocusable(true);
                earnRewardWebView5.setFocusableInTouchMode(true);
                earnRewardWebView5.setWebViewListener(this);
                earnRewardWebView5.setOnReceiveJsMsg(new a(this, i2));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                ((s24) k()).q.removeAllViews();
                ((s24) k()).q.addView(earnRewardWebView5, 0, layoutParams);
                return;
            }
            Throwable th = (Throwable) ref$ObjectRef.element;
            if (th != null) {
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                strI = js1.i(simpleName, ": ", message);
            }
            K(new WebLoadFailureInfo("webview_create_failed", null, strI, 2, null));
            L();
        }
    }

    public final boolean D(WebLoadStatus webLoadStatus) {
        webLoadStatus.getClass();
        int statusType = webLoadStatus.getStatusType();
        if (statusType == 1) {
            EarnRewardWebView earnRewardWebView = this.g;
            return Intrinsics.b(earnRewardWebView != null ? earnRewardWebView.getMChromeClient() : null, webLoadStatus.getInstance());
        }
        if (statusType != 2 && statusType != 3) {
            return false;
        }
        EarnRewardWebView earnRewardWebView2 = this.g;
        return Intrinsics.b(earnRewardWebView2 != null ? earnRewardWebView2.getMWebClient() : null, webLoadStatus.getInstance());
    }

    public final void E(WebProtocol webProtocol) throws IOException {
        JsonObject params;
        Object objH;
        if (Intrinsics.b(webProtocol.getName(), "updateStatus") && (params = webProtocol.getParams()) != null) {
            JsonElement jsonElement = params.get("name");
            String asString = null;
            if (jsonElement != null) {
                if (!jsonElement.isJsonPrimitive()) {
                    jsonElement = null;
                }
                if (jsonElement != null) {
                    asString = jsonElement.getAsString();
                }
            }
            if (Intrinsics.b(asString, RewardConstant$UpdateStatusName.GashaponLottery.getValue())) {
                try {
                    px8 px8Var = Result.Companion;
                    Gson gson = qc4.a;
                    String strH = c94.H(params);
                    Type type = new gnb().getType();
                    type.getClass();
                    objH = Result.m806constructorimpl((UpdateStatusParams) gson.fromJson(strH, type));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m813isSuccessimpl(objH)) {
                    UpdateStatusParams updateStatusParams = (UpdateStatusParams) objH;
                    nd4 nd4Var = this.B;
                    if (nd4Var != null) {
                        GashaponLotteryResult gashaponLotteryResult = (GashaponLotteryResult) updateStatusParams.getBody();
                        boolean z = false;
                        if (gashaponLotteryResult != null && gashaponLotteryResult.getHasGetRewards() == 1) {
                            z = true;
                        }
                        nd4Var.invoke(Boolean.valueOf(z));
                    }
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    jl5.t("parse gashapon lottery result failed: ", thM809exceptionOrNullimpl.getMessage(), "LotteryWebDialog");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r1 >= ((r10 == null || (r10 = r10.getNotificationPermission()) == null) ? 0 : r10.getSignInPreTimes())) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(boolean r10) {
        /*
            r9 = this;
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            if (r0 == 0) goto L9d
            if (r10 == 0) goto L8c
            androidx.fragment.app.FragmentActivity r10 = r9.requireActivity()
            y87 r1 = new y87
            r1.<init>(r10)
            android.app.NotificationManager r10 = r1.b
            boolean r10 = defpackage.r87.a(r10)
            if (r10 != 0) goto L8c
            com.newleaf.app.android.victor.manager.l r10 = defpackage.xxa.a
            com.newleaf.app.android.victor.bean.UserInfo r1 = r10.B()
            if (r1 == 0) goto L8c
            com.newleaf.app.android.victor.bean.PermissionSwitch r1 = r1.getNotificationPermission()
            if (r1 == 0) goto L8c
            boolean r1 = r1.getSignInSwitch()
            r2 = 1
            if (r1 != r2) goto L8c
            com.newleaf.app.android.victor.util.g r1 = com.newleaf.app.android.victor.util.g.a
            g58 r1 = com.newleaf.app.android.victor.util.g.b
            r2 = 0
            java.lang.String r3 = "preferences"
            if (r1 == 0) goto L88
            r4 = 0
            java.lang.String r6 = "sign_in_push_permission_dialog_time_interval"
            java.lang.Long r1 = r1.d(r4, r6)
            long r7 = r1.longValue()
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L70
            g58 r1 = com.newleaf.app.android.victor.util.g.b
            if (r1 == 0) goto L6c
            java.lang.Long r1 = r1.d(r4, r6)
            long r4 = r1.longValue()
            int r1 = defpackage.ji1.a(r4)
            com.newleaf.app.android.victor.bean.UserInfo r10 = r10.B()
            if (r10 == 0) goto L68
            com.newleaf.app.android.victor.bean.PermissionSwitch r10 = r10.getNotificationPermission()
            if (r10 == 0) goto L68
            int r10 = r10.getSignInPreTimes()
            goto L69
        L68:
            r10 = 0
        L69:
            if (r1 < r10) goto L8c
            goto L70
        L6c:
            kotlin.jvm.internal.Intrinsics.h(r3)
            throw r2
        L70:
            long r9 = java.lang.System.currentTimeMillis()
            g58 r1 = com.newleaf.app.android.victor.util.g.b
            if (r1 == 0) goto L84
            r1.i(r9, r6)
            w71 r9 = new w71
            r9.<init>(r0)
            r9.show()
            return
        L84:
            kotlin.jvm.internal.Intrinsics.h(r3)
            throw r2
        L88:
            kotlin.jvm.internal.Intrinsics.h(r3)
            throw r2
        L8c:
            kotlin.jvm.functions.Function0 r10 = r9.t
            if (r10 == 0) goto L94
            r10.invoke()
            return
        L94:
            androidx.fragment.app.FragmentActivity r9 = r9.getActivity()
            if (r9 == 0) goto L9d
            r9.finish()
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.webReward.fragment.WebFragment2.F(boolean):void");
    }

    public final void I(String str, String str2) {
        WebPageParams webPageParams = this.l;
        String traceId = webPageParams != null ? webPageParams.getTraceId() : null;
        if (traceId == null) {
            traceId = "";
        }
        if (traceId.length() == 0) {
            return;
        }
        WebMetricsParams webMetricsParams = new WebMetricsParams(traceId, str, this.m, str2);
        Boolean welfare_monitor_switch = k.k.r().getWelfare_monitor_switch();
        boolean zBooleanValue = welfare_monitor_switch != null ? welfare_monitor_switch.booleanValue() : false;
        zy5 zy5Var = zy5.a;
        Objects.toString(webMetricsParams);
        if (zBooleanValue) {
            aa4 aa4Var = tt8.a;
            String sub_event_name = webMetricsParams.getSub_event_name();
            if (sub_event_name == null) {
                sub_event_name = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String load_type = webMetricsParams.getLoad_type();
            if (load_type == null) {
                load_type = "";
            }
            linkedHashMap.put("load_type", load_type);
            String trace_id = webMetricsParams.getTrace_id();
            if (trace_id == null) {
                trace_id = "";
            }
            linkedHashMap.put("trace_id", trace_id);
            String failure_reason = webMetricsParams.getFailure_reason();
            if (failure_reason == null) {
                failure_reason = "";
            }
            if (failure_reason.length() > 0) {
                String failure_reason2 = webMetricsParams.getFailure_reason();
                linkedHashMap.put("failure_reason", failure_reason2 != null ? failure_reason2 : "");
            }
            Unit unit = Unit.a;
            aa4Var.m("m_performance_event", sub_event_name, linkedHashMap);
        }
    }

    public final void J() {
        WebPageParams webPageParams = this.l;
        String traceId = webPageParams != null ? webPageParams.getTraceId() : null;
        if (traceId == null) {
            traceId = "";
        }
        if (traceId.length() == 0 || traceId.equals(this.n)) {
            return;
        }
        this.n = traceId;
        I("welfare_webview_create_start", null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void K(WebLoadFailureInfo webLoadFailureInfo) {
        String message = webLoadFailureInfo.getMessage();
        String str = null;
        if (message != null) {
            jt5 jt5Var = new jt5(message);
            str = (String) (jt5Var.hasNext() ? jt5Var.next() : null);
        }
        if (str == null) {
            str = "";
        }
        String string = StringsKt.x0(d.v(O.replace(N.replace(M.replace(str, ""), " "), " "), '|', '/')).toString();
        StringBuilder sb = new StringBuilder();
        sb.append(webLoadFailureInfo.getType());
        Integer code = webLoadFailureInfo.getCode();
        if (code != null) {
            int iIntValue = code.intValue();
            sb.append("|code=");
            sb.append(iIntValue);
        }
        if (string.length() > 0) {
            sb.append("|message=");
            sb.append(string);
        }
        I("welfare_webview_load_fail", ez9.K(256, sb.toString()));
    }

    public final void L() {
        EarnRewardWebView earnRewardWebView = this.g;
        if (earnRewardWebView != null) {
            earnRewardWebView.getMWebClient().setLoadFail(true);
        }
        WebPageParams webPageParams = this.l;
        if (webPageParams == null || !webPageParams.getShowLoadFail()) {
            return;
        }
        ((s24) k()).r.i();
    }

    public final void M(String str, boolean z) {
        LinearLayout linearLayout = ((s24) k()).t.t;
        linearLayout.getClass();
        int i2 = 0;
        linearLayout.setVisibility(z ? 0 : 8);
        ((s24) k()).t.v.setText(str);
        ((s24) k()).t.r.setVisibility(4);
        goa.n(new dnb(this, i2), ((s24) k()).t.q);
    }

    public final void O(String str, String str2) {
        str.getClass();
        this.p = false;
        P(str, str2);
        J();
        if (!ji1.v()) {
            L();
            K(new WebLoadFailureInfo("no_network", null, null, 6, null));
            return;
        }
        if (this.q || this.g == null) {
            this.q = false;
            C();
        }
        if (this.g != null) {
            Q(str);
        }
    }

    public final void P(String str, String str2) {
        MyWebViewClient mWebClient;
        if (this.l == null) {
            Bundle arguments = getArguments();
            this.l = arguments != null ? (WebPageParams) arguments.getParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG) : null;
        }
        WebPageParams webPageParams = this.l;
        if (webPageParams != null) {
            webPageParams.setPageUrl(str);
        }
        WebPageParams webPageParams2 = this.l;
        if (webPageParams2 != null) {
            webPageParams2.setTraceId(str2);
        }
        String scheme = Uri.parse(str).getScheme();
        if (scheme == null) {
            scheme = "";
        }
        this.m = scheme.equalsIgnoreCase("file") ? "offline" : oy1.ONLINE_EXTRAS_KEY;
        if (str2 != null && str2.length() != 0 && !scheme.equalsIgnoreCase("file") && !scheme.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME) && !scheme.equalsIgnoreCase("https")) {
            zy5 zy5Var = zy5.a;
            zy5.a.h("reelshort", "Web metrics unexpected load scheme: ".concat(scheme));
        }
        EarnRewardWebView earnRewardWebView = this.g;
        if (earnRewardWebView == null || (mWebClient = earnRewardWebView.getMWebClient()) == null) {
            return;
        }
        mWebClient.setExtendedLoadFailureEnabled(true ^ (str2 == null || str2.length() == 0));
    }

    public final void Q(String str) {
        str.getClass();
        zy5 zy5Var = zy5.a;
        WebPageParams webPageParams = this.l;
        zy5.a.f("reelshort", (webPageParams != null ? webPageParams.getTag() : null) + ", WebFragment()2,load url --> " + str);
        this.f2428h = false;
        lk6 lk6VarD = mb1.d("reward_web_load_url", new ub1("WebFragment2", 0, "webViewLoadUrl", ApmScene.PAGE));
        try {
            EarnRewardWebView earnRewardWebView = this.g;
            if (earnRewardWebView != null) {
                earnRewardWebView.loadUrl(str);
                Unit unit = Unit.a;
            }
            lk6VarD.a(SpanResult.SUCCESS, b.d());
            Handler handlerA = A();
            cfa cfaVar = this.L;
            handlerA.removeCallbacks(cfaVar);
            ((s24) k()).r.e();
            A().postDelayed(cfaVar, 15000L);
        } catch (Throwable th) {
            lk6VarD.a(SpanResult.SUCCESS, b.d());
            throw th;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_web_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        FragmentActivity activity;
        String pageUrl;
        String str = "WebFragment2";
        int i2 = 0;
        String str2 = "initData";
        lk6 lk6VarD = mb1.d("reward_web_prepare", new ub1(str, i2, str2, ApmScene.PAGE));
        try {
            WebPageParams webPageParams = this.l;
            if (webPageParams == null) {
                Bundle arguments = getArguments();
                webPageParams = arguments != null ? (WebPageParams) arguments.getParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG) : null;
            }
            this.l = webPageParams;
            if (webPageParams != null) {
                String pageUrl2 = webPageParams.getPageUrl();
                if (pageUrl2 == null) {
                    pageUrl2 = "";
                }
                P(pageUrl2, webPageParams.getTraceId());
                J();
            }
            WebPageParams webPageParams2 = this.l;
            if (webPageParams2 != null && (pageUrl = webPageParams2.getPageUrl()) != null && StringsKt.M(pageUrl, "isHiddenNavBar=1", false)) {
                this.o = true;
            }
            if (this.t == null && (activity = getActivity()) != null && !activity.isTaskRoot()) {
                activity.getOnBackPressedDispatcher().a(this, new sd0(this, 13));
            }
            Unit unit = Unit.a;
            lk6VarD.a(SpanResult.SUCCESS, b.d());
            C();
            lk6 lk6VarD2 = mb1.d("reward_web_ad_sdk_init", new ub1(str, i2, str2, ApmScene.SDK));
            try {
                B();
                LiveEventBus.get("event_bus_adjoe_offer_wall_success", oc7.class).observe(this, new bnb(this, 6));
                lk6VarD2.a(SpanResult.SUCCESS, b.d());
                rv.Y(this, new anb(this, i2));
            } catch (Throwable th) {
                lk6VarD2.a(SpanResult.SUCCESS, b.d());
                throw th;
            }
        } catch (Throwable th2) {
            lk6VarD.a(SpanResult.SUCCESS, b.d());
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        String pageUrl;
        String pageTitle;
        ((s24) k()).r.setAsyncBackground(true);
        ((s24) k()).r.setOnClickRefresh(new dnb(this, 2));
        String str = "";
        if (this.o) {
            M("", false);
        } else {
            WebPageParams webPageParams = this.l;
            String pageTitle2 = webPageParams != null ? webPageParams.getPageTitle() : null;
            if (pageTitle2 == null || pageTitle2.length() == 0) {
                M("", false);
            } else {
                WebPageParams webPageParams2 = this.l;
                if (webPageParams2 != null && (pageTitle = webPageParams2.getPageTitle()) != null) {
                    str = pageTitle;
                }
                M(str, true);
            }
        }
        WebPageParams webPageParams3 = this.l;
        if (webPageParams3 == null || (pageUrl = webPageParams3.getPageUrl()) == null) {
            return;
        }
        if (ji1.v()) {
            Q(pageUrl);
            z("webview_create_complete", false);
        } else {
            L();
            K(new WebLoadFailureInfo("no_network", null, null, 6, null));
            z("app_load_failed", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        WebProtocol webProtocol;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 512) {
            y(false);
            return;
        }
        if (i2 == 768 && (webProtocol = ((eob) l()).l) != null) {
            ((eob) l()).l = null;
            String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("condition", String.valueOf(((eob) l()).p)), new Pair("h5AdId", ((eob) l()).q)), 6, null));
            json.getClass();
            EarnRewardWebView earnRewardWebView = this.g;
            if (earnRewardWebView != null) {
                earnRewardWebView.a(json);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        A().removeCallbacks(this.L);
        EarnRewardWebView earnRewardWebView = this.g;
        if (earnRewardWebView != null) {
            Stack stack = kqb.a;
            kqb.d(earnRewardWebView);
        }
        this.g = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        EarnRewardWebView earnRewardWebView = this.g;
        if (earnRewardWebView != null) {
            Stack stack = kqb.a;
            jqb jqbVar = (jqb) kqb.c.get(Integer.valueOf(System.identityHashCode(earnRewardWebView)));
            if (jqbVar != null) {
                jqbVar.d = SystemClock.elapsedRealtime();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        WebProtocol webProtocol;
        super.onResume();
        if (this.p) {
            return;
        }
        Pair pair = this.j;
        if (pair != null) {
            if (SystemClock.elapsedRealtime() - ((Number) pair.getSecond()).longValue() >= 3000 && (webProtocol = ((eob) l()).m) != null) {
                ((eob) l()).m = null;
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), b.f(new Pair("condition", String.valueOf(((Number) pair.getFirst()).intValue()))), 6, null));
                json.getClass();
                EarnRewardWebView earnRewardWebView = this.g;
                if (earnRewardWebView != null) {
                    earnRewardWebView.a(json);
                }
            }
            this.j = null;
        }
        WebProtocol webProtocol2 = ((eob) l()).n;
        if (webProtocol2 != null) {
            EarnRewardWebView earnRewardWebView2 = this.g;
            if (earnRewardWebView2 != null) {
                String json2 = qc4.a.toJson(new NativeProtocol(webProtocol2.getId(), 0, null, webProtocol2.getName(), null, 6, null));
                json2.getClass();
                earnRewardWebView2.a(json2);
            }
            ((eob) l()).n = null;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return eob.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((eob) l()).c.observe(this, new he9(6, new p2b(21)));
        int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_TO_WEB_EVENT, WebToWebEventParams.class).observe(this, new bnb(this, i2));
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new bnb(this, 1));
        LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).observe(this, new bnb(this, 2));
        LiveEventBus.get(CommonWebViewConfigKt.LOAD_TITLE_SUC, String.class).observe(this, new bnb(this, 3));
        ((eob) l()).f2705h.observe(this, new he9(6, new a(this, i2)));
        LiveEventBus.get(EventBusConfigKt.EVENT_BIND_EMAIL_SUCCESS_AND_BACK, Integer.TYPE).observe(this, new bnb(this, 4));
    }

    public final void w(String str) {
        str.getClass();
        EarnRewardWebView earnRewardWebView = this.g;
        if (earnRewardWebView != null) {
            earnRewardWebView.a(str);
        }
    }

    public final void x() {
        if (!this.k) {
            Function0 function0 = this.t;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        EarnRewardWebView earnRewardWebView = this.g;
        if (earnRewardWebView != null) {
            String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "backPressed", null, 23, null));
            json.getClass();
            earnRewardWebView.a(json);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006  */
    public final void y(boolean z) {
        boolean zIsAttachedToWindow;
        Object objH;
        String pageUrl;
        Function0 function0;
        EarnRewardWebView earnRewardWebView = this.g;
        if (earnRewardWebView == null) {
            zIsAttachedToWindow = false;
        } else {
            try {
                zIsAttachedToWindow = earnRewardWebView.isAttachedToWindow();
            } catch (Throwable unused) {
                if (earnRewardWebView.getWindowToken() != null) {
                    zIsAttachedToWindow = true;
                } else {
                    zIsAttachedToWindow = false;
                }
            }
        }
        if (zIsAttachedToWindow || this.p) {
            String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "refreshEarnRewardPage", t76.c(new Pair("needReportPageShow", Boolean.valueOf(z))), 7, null));
            json.getClass();
            EarnRewardWebView earnRewardWebView2 = this.g;
            if (earnRewardWebView2 != null) {
                earnRewardWebView2.a(json);
                return;
            }
            return;
        }
        WebPageParams webPageParams = this.l;
        Unit unit = null;
        String traceId = webPageParams != null ? webPageParams.getTraceId() : null;
        if (traceId != null && traceId.length() != 0 && (function0 = this.z) != null) {
            this.q = true;
            function0.invoke();
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            C();
            WebPageParams webPageParams2 = this.l;
            if (webPageParams2 != null && (pageUrl = webPageParams2.getPageUrl()) != null) {
                if (ji1.v()) {
                    Q(pageUrl);
                    z("webview_create_complete", false);
                } else {
                    L();
                    K(new WebLoadFailureInfo("no_network", null, null, 6, null));
                    z("app_load_failed", true);
                }
                unit = Unit.a;
            }
            objH = Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            try {
                String simpleName = thM809exceptionOrNullimpl.getClass().getSimpleName();
                String message = thM809exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "";
                }
                K(new WebLoadFailureInfo("webview_create_failed", null, simpleName + ": " + message, 2, null));
                L();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                js1.u(th2);
            }
        }
    }

    public final void z(String str, boolean z) {
        String traceId;
        String pageUrl;
        WebPageParams webPageParams = this.l;
        if (webPageParams == null || (traceId = webPageParams.getTraceId()) == null || traceId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        WebPageParams webPageParams2 = this.l;
        int i2 = 0;
        if (webPageParams2 != null && (pageUrl = webPageParams2.getPageUrl()) != null && StringsKt.M(pageUrl, "file:///", false)) {
            i2 = 1;
        }
        WebPerformanceData webPerformanceData = new WebPerformanceData(str, jCurrentTimeMillis, i2);
        WebPageParams webPageParams3 = this.l;
        WebPerformanceParams webPerformanceParams = new WebPerformanceParams(webPageParams3 != null ? webPageParams3.getTraceId() : null, z, webPerformanceData);
        kp2 kp2Var = this.x;
        if (kp2Var != null) {
            kp2Var.invoke(webPerformanceParams);
        }
    }
}
