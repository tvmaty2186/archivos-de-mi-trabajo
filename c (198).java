package com.newleaf.app.android.victor.webReward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.common.Scopes;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.h;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.e;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.hall.bean.HallCheckDialogBean;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.rewards.bean.RewardConstant$UpdateStatusName;
import com.newleaf.app.android.victor.util.g;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.aa4;
import defpackage.ai3;
import defpackage.apb;
import defpackage.bpb;
import defpackage.c94;
import defpackage.cpb;
import defpackage.dpb;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.e16;
import defpackage.ehb;
import defpackage.epb;
import defpackage.eq8;
import defpackage.fl0;
import defpackage.fob;
import defpackage.fpb;
import defpackage.fy8;
import defpackage.g58;
import defpackage.geb;
import defpackage.gob;
import defpackage.gpb;
import defpackage.gx;
import defpackage.hob;
import defpackage.hpb;
import defpackage.hw6;
import defpackage.i2b;
import defpackage.i98;
import defpackage.iob;
import defpackage.ipb;
import defpackage.iw6;
import defpackage.ji1;
import defpackage.job;
import defpackage.jpb;
import defpackage.kob;
import defpackage.kpb;
import defpackage.l7a;
import defpackage.l8c;
import defpackage.lob;
import defpackage.lpb;
import defpackage.lt8;
import defpackage.mob;
import defpackage.mpb;
import defpackage.mq5;
import defpackage.na4;
import defpackage.nob;
import defpackage.oc4;
import defpackage.oob;
import defpackage.os6;
import defpackage.p2b;
import defpackage.pob;
import defpackage.px8;
import defpackage.qob;
import defpackage.r32;
import defpackage.rob;
import defpackage.s2b;
import defpackage.sk;
import defpackage.sob;
import defpackage.tob;
import defpackage.uob;
import defpackage.v57;
import defpackage.vob;
import defpackage.vr9;
import defpackage.wd0;
import defpackage.wg;
import defpackage.wob;
import defpackage.xob;
import defpackage.xxa;
import defpackage.y96;
import defpackage.yob;
import defpackage.yt9;
import defpackage.zob;
import defpackage.zy5;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final AtomicLong a = new AtomicLong(0);
    public static String b = "";

    public static void a(UserInfo userInfo) {
        String uname;
        String openid;
        String pic;
        String loginEmail;
        UserInfoDetail user_info;
        if (userInfo != null && (user_info = userInfo.getUser_info()) != null) {
            int sid = user_info.getSid();
            g gVar = g.a;
            g.r0(sid);
            if (sid == 2) {
                g.l0();
            } else if (sid == 3) {
                g.m0();
            } else if (sid == 4) {
                g.k0();
            } else if (sid == 5) {
                g.n0();
            } else if (sid == 7) {
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.g("continue_phone", true);
            }
        }
        if (userInfo != null) {
            HashMap map = new HashMap();
            UserInfoDetail user_info2 = userInfo.getUser_info();
            if (user_info2 == null || (uname = user_info2.getUname()) == null) {
                uname = "";
            }
            map.put("uname", uname);
            UserInfoDetail user_info3 = userInfo.getUser_info();
            map.put("sid", String.valueOf(user_info3 != null ? user_info3.getSid() : 0));
            UserInfoDetail user_info4 = userInfo.getUser_info();
            if (user_info4 == null || (openid = user_info4.getOpenid()) == null) {
                openid = "";
            }
            map.put(Scopes.OPEN_ID, openid);
            map.put("dev_model", gx.h());
            UserInfoDetail user_info5 = userInfo.getUser_info();
            if (user_info5 == null || (pic = user_info5.getPic()) == null) {
                pic = "";
            }
            map.put("pic", pic);
            UserInfoDetail user_info6 = userInfo.getUser_info();
            if (user_info6 == null || (loginEmail = user_info6.getLoginEmail()) == null) {
                loginEmail = "";
            }
            map.put("email", loginEmail);
            map.put("network_operator", r32.u());
            g gVar2 = g.a;
            g.b0(map);
        }
        l lVar = xxa.a;
        lVar.w0(userInfo);
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).post("");
        com.newleaf.app.android.victor.fcm.b.b();
        com.newleaf.app.android.victor.util.b.j();
        com.newleaf.app.android.victor.util.b.l();
        UserInfo userInfoB = lVar.B();
        if (userInfoB != null ? userInfoB.getIs_russia_user() : false) {
            Lazy lazy = s2b.a;
            if (s2b.q()) {
                return;
            }
            com.newleaf.app.android.victor.util.b.h();
        }
    }

    public static Context b(Context context) {
        if (context != null) {
            return context;
        }
        Activity activityD = os6.a.d();
        activityD.getClass();
        return activityD;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Context context, ds5 ds5Var, WebProtocol webProtocol, Function1 function1, Function1 function2, Function1 function3) {
        JsonObject params;
        String strOptString;
        Object objOptString;
        UserInfo loginInfo;
        UserInfoDetail user_info;
        AppInfoBean appInfo;
        WebProtocol webProtocol2;
        JsonObject asJsonObject;
        WebProtocol webProtocol3;
        Object body;
        Function1 function4;
        WebProtocol webProtocol4;
        Function1 function5;
        Object objM806constructorimpl;
        List<VipSkuDetail> vips;
        String str;
        int i2;
        Object objM806constructorimpl2;
        String str2;
        BillingPriceIAP billingPriceIAP;
        UserInfoDetail user_info2;
        Object objM806constructorimpl3;
        Function1 function6 = function2;
        function1.getClass();
        if (function3 == null || !((Boolean) function3.invoke(webProtocol)).booleanValue()) {
            String name = webProtocol.getName();
            int i3 = 3;
            String str3 = "";
            switch (name.hashCode()) {
                case -2135619222:
                    if (name.equals("showSubscriptionPanel")) {
                        if (!ji1.t() && (params = webProtocol.getParams()) != null) {
                            Object objInvoke = function1.invoke("_page_name");
                            Object objInvoke2 = function1.invoke("_scene_name");
                            try {
                                JSONObject jSONObject = new JSONObject(c94.H(params));
                                strOptString = jSONObject.optString("_order_src", "");
                                strOptString.getClass();
                                try {
                                    objOptString = jSONObject.optString("_page_name", (String) objInvoke);
                                    objOptString.getClass();
                                    try {
                                        String strOptString2 = jSONObject.optString("_scene_name", (String) objInvoke2);
                                        strOptString2.getClass();
                                        objInvoke2 = strOptString2;
                                    } catch (Exception unused) {
                                        objInvoke = objOptString;
                                        str3 = strOptString;
                                        strOptString = str3;
                                        objOptString = objInvoke;
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            Activity activityB = com.newleaf.app.android.victor.common.a.b(b(context));
                            AppCompatActivity appCompatActivity = activityB instanceof AppCompatActivity ? (AppCompatActivity) activityB : null;
                            if (appCompatActivity != null) {
                                com.newleaf.app.android.victor.dialog.vip.a.a(appCompatActivity, strOptString, (String) objOptString, (String) objInvoke2, new wd0(function1, 27, function6, webProtocol));
                                Unit unit = Unit.a;
                            }
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit2 = Unit.a;
                    break;
                case -2131879013:
                    if (name.equals("changeUser")) {
                        JsonObject params2 = webProtocol.getParams();
                        if (params2 == null) {
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params is null", webProtocol.getName(), null)));
                            Unit unit3 = Unit.a;
                        } else {
                            try {
                                Gson gsonR = r32.r();
                                String strH = c94.H(params2);
                                Type type = new ipb().getType();
                                type.getClass();
                                ChangeUserResp changeUserResp = (ChangeUserResp) gsonR.fromJson(strH, type);
                                if (((changeUserResp == null || (loginInfo = changeUserResp.getLoginInfo()) == null || (user_info = loginInfo.getUser_info()) == null) ? 0L : user_info.getUid()) > 0) {
                                    a(changeUserResp.getLoginInfo());
                                    function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                                } else {
                                    function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "loginInfo params error", webProtocol.getName(), null)));
                                }
                            } catch (Exception e) {
                                zy5 zy5Var = zy5.a;
                                zy5.a.e("reelshort", "WebJsFunctionHelper(), changeUser exception-->" + e);
                                function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 2, "exception:" + e, webProtocol.getName(), null)));
                                return;
                            }
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit4 = Unit.a;
                    break;
                case -2044107623:
                    if (name.equals("goTrafficTasks")) {
                        JsonObject params3 = webProtocol.getParams();
                        if (params3 != null) {
                            Gson gsonR2 = r32.r();
                            String strH2 = c94.H(params3);
                            Type type2 = new sob().getType();
                            type2.getClass();
                            TrafficTaskParams trafficTaskParams = (TrafficTaskParams) gsonR2.fromJson(strH2, type2);
                            String app_id = (trafficTaskParams == null || (appInfo = trafficTaskParams.getAppInfo()) == null) ? null : appInfo.getApp_id();
                            if (app_id == null || app_id.length() == 0) {
                                zy5 zy5Var2 = zy5.a;
                                zy5.a.h("reelshort", "traffic task appId is null");
                            } else {
                                int i4 = AppChannelActivity.L;
                                hw6.r0(b(context), app_id, trafficTaskParams.getPosition(), (String) function1.invoke("_page_name"));
                            }
                        } else {
                            zy5 zy5Var3 = zy5.a;
                            zy5.a.h("reelshort", "traffic task params is null");
                            function6.invoke(dv9.i(webProtocol.getId(), 3, "traffic task params is null", webProtocol.getName(), null));
                            Unit unit5 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit6 = Unit.a;
                    break;
                case -2029613982:
                    if (name.equals("switchToPrimaryTab")) {
                        JsonObject params4 = webProtocol.getParams();
                        if (params4 != null) {
                            Gson gsonR3 = r32.r();
                            String strH3 = c94.H(params4);
                            Type type3 = new nob().getType();
                            type3.getClass();
                            PrimaryTabParams primaryTabParams = (PrimaryTabParams) gsonR3.fromJson(strH3, type3);
                            if (Intrinsics.b(primaryTabParams.getTabName(), "home") || Intrinsics.b(primaryTabParams.getTabName(), "forYou") || Intrinsics.b(primaryTabParams.getTabName(), "library") || Intrinsics.b(primaryTabParams.getTabName(), "rewards") || Intrinsics.b(primaryTabParams.getTabName(), "profile")) {
                                if (os6.a.d() instanceof MainActivity) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_WEB_JUMP_PRIMARY_TAB, PrimaryTabParams.class).post(primaryTabParams);
                                } else {
                                    boolean z = MainActivity.P;
                                    Context contextB = b(context);
                                    Intent intent = new Intent(contextB, (Class<?>) MainActivity.class);
                                    Bundle bundle = new Bundle();
                                    bundle.putString("home_primary_route_message_id", String.valueOf(System.currentTimeMillis()));
                                    bundle.putParcelable("PrimaryTabParams", primaryTabParams);
                                    Unit unit7 = Unit.a;
                                    intent.putExtras(bundle);
                                    intent.addFlags(67108864);
                                    if (!(contextB instanceof Activity)) {
                                        intent.addFlags(268435456);
                                    }
                                    contextB.startActivity(intent);
                                }
                                function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                            } else {
                                function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                            }
                        } else {
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                            Unit unit8 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit9 = Unit.a;
                    break;
                case -2016012975:
                    if (name.equals("checkInAppRating")) {
                        JsonObject params5 = webProtocol.getParams();
                        if (params5 != null) {
                            Gson gsonR4 = r32.r();
                            String strH4 = c94.H(params5);
                            Type type4 = new uob().getType();
                            type4.getClass();
                            if (k.k.o(((CheckInAppRatingParams) gsonR4.fromJson(strH4, type4)).getCheckDay())) {
                                ScoringDialog scoringDialog = new ScoringDialog();
                                scoringDialog.n = context;
                                String str4 = (String) function1.invoke("_scene_name");
                                str4.getClass();
                                scoringDialog.o = str4;
                                String str5 = (String) function1.invoke("_page_name");
                                str5.getClass();
                                scoringDialog.p = str5;
                                scoringDialog.B("check_in");
                                w supportFragmentManager = ((AppCompatActivity) b(context)).getSupportFragmentManager();
                                supportFragmentManager.getClass();
                                scoringDialog.x(supportFragmentManager);
                            }
                        } else {
                            zy5 zy5Var4 = zy5.a;
                            zy5.a.h("reelshort", "app scoring params is null");
                            function6.invoke(dv9.i(webProtocol.getId(), 3, "app scoring params is null", webProtocol.getName(), null));
                            Unit unit10 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11 = Unit.a;
                    break;
                case -1974099155:
                    if (name.equals("refreshIfNeeded")) {
                        JsonObject params6 = webProtocol.getParams();
                        if (params6 != null) {
                            Gson gsonR5 = r32.r();
                            String strH5 = c94.H(params6);
                            Type type5 = new kob().getType();
                            type5.getClass();
                            ((AppRefreshPage) gsonR5.fromJson(strH5, type5)).getScene();
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                        } else {
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                            Unit unit12 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit13 = Unit.a;
                    break;
                case -1885636504:
                    webProtocol2 = webProtocol;
                    if (name.equals(HallCheckDialogBean.TYPE_CONTINUOUS_WATCH)) {
                        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(null, null, null, new WebJsFunctionHelper$process$51(context, function1, function6, webProtocol2, null));
                    }
                    webProtocol3 = webProtocol2;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit14 = Unit.a;
                    break;
                case -1663683564:
                    webProtocol2 = webProtocol;
                    if (name.equals("getCurrencyCode")) {
                        try {
                            JsonObject params7 = webProtocol2.getParams();
                            if (params7 == null || (asJsonObject = params7.getAsJsonObject("data")) == null) {
                                function6.invoke(c94.G(new NativeProtocol(webProtocol2.getId(), 3, "params error", webProtocol2.getName(), null)));
                                Unit unit15 = Unit.a;
                            } else {
                                Gson gsonR6 = r32.r();
                                String strH6 = c94.H(asJsonObject);
                                Type type6 = new apb().getType();
                                type6.getClass();
                                VipSkuDetail vipSkuDetail = (VipSkuDetail) gsonR6.fromJson(strH6, type6);
                                ProductDetails.PricingPhase pricingPhaseO = na4.a.o(vipSkuDetail.getProduct_id(), vipSkuDetail.getIdentifier(), vipSkuDetail.getBasePlanId());
                                function6.invoke(c94.G(new NativeProtocol(webProtocol2.getId(), 0, null, webProtocol2.getName(), pricingPhaseO != null ? mq5.G(pricingPhaseO.getPriceCurrencyCode()) : "$", 6, null)));
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        Unit unit16 = Unit.a;
                    }
                    webProtocol3 = webProtocol2;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit17 = Unit.a;
                    break;
                case -1660091284:
                    webProtocol2 = webProtocol;
                    if (name.equals("hasRewardAd")) {
                        JsonObject params8 = webProtocol2.getParams();
                        if (params8 != null) {
                            Gson gsonR7 = r32.r();
                            String strH7 = c94.H(params8);
                            Type type7 = new cpb().getType();
                            type7.getClass();
                            HasRewardAdParams hasRewardAdParams = (HasRewardAdParams) gsonR7.fromJson(strH7, type7);
                            if (hasRewardAdParams.getType() == 1) {
                                function6.invoke(c94.G(new NativeProtocol(webProtocol2.getId(), 0, null, webProtocol2.getName(), new HasRewardAdResp(hasRewardAdParams.getType(), 0), 6, null)));
                            } else {
                                function6.invoke(dv9.i(webProtocol2.getId(), 3, dv9.h("has cache ad params type not support, type==>", hasRewardAdParams.getType()), webProtocol2.getName(), null));
                            }
                        } else {
                            function6.invoke(dv9.i(webProtocol2.getId(), 3, "has cache ad params is null", webProtocol2.getName(), null));
                            Unit unit18 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol2;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit19 = Unit.a;
                    break;
                case -1587059009:
                    webProtocol2 = webProtocol;
                    if (name.equals("getLastBookHistory")) {
                        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(ds5Var != null ? androidx.lifecycle.b.a(ds5Var) : null, null, null, new WebJsFunctionHelper$process$66(function6, webProtocol2, null));
                    }
                    webProtocol3 = webProtocol2;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit110 = Unit.a;
                    break;
                case -1524771507:
                    webProtocol2 = webProtocol;
                    if (name.equals("getVipParams")) {
                        String id = webProtocol2.getId();
                        String name2 = webProtocol2.getName();
                        p pVar = p.a;
                        function6.invoke(c94.G(new NativeProtocol(id, 0, null, name2, new GetVipParamsResp(!p.r() ? 1 : 0), 6, null)));
                        Unit unit20 = Unit.a;
                    }
                    webProtocol3 = webProtocol2;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit111 = Unit.a;
                    break;
                case -944790632:
                    webProtocol2 = webProtocol;
                    if (name.equals("cmsAdSdkReportEvent")) {
                        JsonObject params9 = webProtocol2.getParams();
                        if (params9 != null) {
                            Gson gsonR8 = r32.r();
                            Type type8 = new kpb().getType();
                            type8.getClass();
                            String pageName = ((CmsAdSdkReportEvent) gsonR8.fromJson(params9, type8)).getPageName();
                            if (pageName != null) {
                                AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                                com.newleaf.app.android.victor.ad.cmsAd.c.o(pageName);
                                Unit unit21 = Unit.a;
                            }
                            function6.invoke(c94.G(new NativeProtocol(webProtocol2.getId(), 0, null, webProtocol2.getName(), null, 6, null)));
                        } else {
                            function6.invoke(c94.G(new NativeProtocol(webProtocol2.getId(), 3, "params is null", webProtocol2.getName(), null)));
                            Unit unit22 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol2;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit112 = Unit.a;
                    break;
                case -940738021:
                    if (name.equals("updateStatus")) {
                        JsonObject params10 = webProtocol.getParams();
                        if (params10 != null) {
                            Gson gsonR9 = r32.r();
                            String strH8 = c94.H(params10);
                            Type type9 = new vob().getType();
                            type9.getClass();
                            UpdateStatusParams updateStatusParams = (UpdateStatusParams) gsonR9.fromJson(strH8, type9);
                            String name3 = updateStatusParams.getName();
                            if (Intrinsics.b(name3, RewardConstant$UpdateStatusName.GashaponLottery.getValue())) {
                                function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), updateStatusParams, 6, null)));
                                if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                                    e16 e16Var = e16.a;
                                    e16.e();
                                    Unit unit23 = Unit.a;
                                } else {
                                    new Handler(Looper.getMainLooper()).post(new i98(10));
                                }
                            } else {
                                if (Intrinsics.b(name3, RewardConstant$UpdateStatusName.VipCheckIn.getValue())) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_VIP_CHECK_IN_SUCCESS).post(Boolean.TRUE);
                                } else if (Intrinsics.b(name3, RewardConstant$UpdateStatusName.RewardCheckIn.getValue())) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_REWARD_CHECK_IN_SUCCESS).post(Boolean.TRUE);
                                } else if (Intrinsics.b(name3, RewardConstant$UpdateStatusName.AisActivateSuccess.getValue())) {
                                    ehb ehbVar = new ehb(19);
                                    p2b p2bVar = new p2b(25);
                                    Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                                    com.newleaf.app.android.victor.util.c.c(null, "api/video/user/getUserInfo", new WebJsFunctionHelper$updateUserInfo$1(p2bVar, null), new WebJsFunctionHelper$updateUserInfo$2(ehbVar, p2bVar, null));
                                } else if (Intrinsics.b(name3, RewardConstant$UpdateStatusName.UpdateVotes.getValue()) && (body = updateStatusParams.getBody()) != null) {
                                    Gson gsonR10 = r32.r();
                                    String strH9 = c94.H(body);
                                    Type type10 = new wob().getType();
                                    type10.getClass();
                                    RewardVotesBean rewardVotesBean = (RewardVotesBean) gsonR10.fromJson(strH9, type10);
                                    if (rewardVotesBean != null) {
                                        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_REWARD_VOTE).post(Integer.valueOf(rewardVotesBean.getVotes()));
                                        LiveEventBus.get(EventBusConfigKt.EVENT_TODAY_VOTE_TASK_LEFT, Integer.TYPE).post(Integer.valueOf(rewardVotesBean.getTaskVoteLeft()));
                                        Unit unit24 = Unit.a;
                                    }
                                }
                                function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), updateStatusParams, 6, null)));
                            }
                        } else {
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                            Unit unit25 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit113 = Unit.a;
                    break;
                case -842261974:
                    if (name.equals("updatePopConfig")) {
                        yt9 yt9Var = e.a;
                        e.h();
                        function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                        Unit unit26 = Unit.a;
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit114 = Unit.a;
                    break;
                case -791079371:
                    if (name.equals("openH5Popup")) {
                        Gson gsonR11 = r32.r();
                        JsonObject params11 = webProtocol.getParams();
                        String strH10 = params11 != null ? c94.H(params11) : null;
                        Type type11 = new fob().getType();
                        type11.getClass();
                        if (Intrinsics.b(((ComebackGiftActionParams) gsonR11.fromJson(strH10, type11)).getId(), "returnGift")) {
                            LiveEventBus.get(EventBusConfigKt.EVENT_COMEBACK_GIFT_SHOW).post("");
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 1, "success", webProtocol.getName(), null)));
                        } else {
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 4, "Method UnImplementation", webProtocol.getName(), null)));
                        }
                        Unit unit27 = Unit.a;
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit115 = Unit.a;
                    break;
                case -734922488:
                    if (name.equals("fetchNativeToken")) {
                        JsonObject params12 = webProtocol.getParams();
                        if (params12 != null) {
                            Gson gsonR12 = r32.r();
                            String strH11 = c94.H(params12);
                            Type type12 = new job().getType();
                            type12.getClass();
                            ((FetchTokenParams) gsonR12.fromJson(strH11, type12)).getOriDomain();
                            Unit unit28 = Unit.a;
                        }
                        function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), new FetchTokenResp(d.u(gx.e(), "\n", "", false), fy8.d().f()), 6, null)));
                        Unit unit29 = Unit.a;
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit116 = Unit.a;
                    break;
                case -724697319:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("openInBrowser")) {
                        JsonObject params13 = webProtocol4.getParams();
                        if (params13 != null) {
                            Gson gsonR13 = r32.r();
                            String strH12 = c94.H(params13);
                            Type type13 = new jpb().getType();
                            type13.getClass();
                            BrowserParams browserParams = (BrowserParams) gsonR13.fromJson(strH12, type13);
                            Ref$IntRef ref$IntRef = new Ref$IntRef();
                            ref$IntRef.element = 1;
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            ref$ObjectRef.element = "success";
                            if (browserParams.isInApp() == 1) {
                                Lazy lazy4 = b.d;
                                b bVarP = v57.p();
                                String resourceId = browserParams.getResourceId();
                                String str6 = resourceId == null ? "" : resourceId;
                                String url = browserParams.getUrl();
                                String str7 = url == null ? "" : url;
                                String version = browserParams.getVersion();
                                function5 = function4;
                                b.m(bVarP, str6, str7, version == null ? "" : version, null, new sk(context, ref$IntRef, ref$ObjectRef, browserParams, 4), 24);
                                Unit unit30 = Unit.a;
                            } else {
                                function5 = function4;
                                String url2 = browserParams.getUrl();
                                if (url2 == null || url2.length() == 0) {
                                    zy5 zy5Var5 = zy5.a;
                                    zy5.a.e("reelshort", "url is empty");
                                    ref$IntRef.element = 3;
                                    ref$ObjectRef.element = "params error";
                                    Unit unit31 = Unit.a;
                                } else {
                                    try {
                                        px8 px8Var = Result.Companion;
                                        Uri uri = Uri.parse(browserParams.getUrl());
                                        Context contextB2 = b(context);
                                        Intent intent2 = new Intent("android.intent.action.VIEW", uri);
                                        if (!(b(context) instanceof Activity)) {
                                            intent2.addFlags(268435456);
                                        }
                                        contextB2.startActivity(intent2);
                                        objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                                    } catch (Throwable th) {
                                        px8 px8Var2 = Result.Companion;
                                        objM806constructorimpl = Result.m806constructorimpl(kotlin.b.a(th));
                                    }
                                    Result.m805boximpl(objM806constructorimpl);
                                }
                            }
                            function5.invoke(c94.G(new NativeProtocol(webProtocol.getId(), ref$IntRef.element, (String) ref$ObjectRef.element, webProtocol.getName(), null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                            Unit unit32 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit117 = Unit.a;
                    break;
                case -600251781:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("floatingBoxAction")) {
                        JsonObject params14 = webProtocol4.getParams();
                        if (params14 != null) {
                            Gson gsonR14 = r32.r();
                            String strH13 = c94.H(params14);
                            Type type14 = new iob().getType();
                            type14.getClass();
                            FloatingBoxActionParams floatingBoxActionParams = (FloatingBoxActionParams) gsonR14.fromJson(strH13, type14);
                            if (Intrinsics.b(floatingBoxActionParams.getAction(), "close")) {
                                if (Intrinsics.b(floatingBoxActionParams.getId(), "returnGift")) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_COMEBACK_FLOATING, String.class).post("close");
                                } else {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_REWARD_FLOATING, String.class).post("close");
                                }
                            } else if (Intrinsics.b(floatingBoxActionParams.getAction(), "show")) {
                                if (Intrinsics.b(floatingBoxActionParams.getId(), "returnGift")) {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_COMEBACK_FLOATING, String.class).post("show");
                                } else {
                                    LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_REWARD_FLOATING, String.class).post("show");
                                }
                            }
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit33 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit118 = Unit.a;
                    break;
                case -482608985:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("closePage")) {
                        AppCompatActivity appCompatActivity2 = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                        if (appCompatActivity2 != null) {
                            if (!(appCompatActivity2 instanceof MainActivity)) {
                                appCompatActivity2.finish();
                            }
                            Unit unit34 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit119 = Unit.a;
                    break;
                case -374324045:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("savePictureToAlbum")) {
                        JsonObject params15 = webProtocol4.getParams();
                        if (params15 != null) {
                            Gson gsonR15 = r32.r();
                            String strH14 = c94.H(params15);
                            Type type15 = new epb().getType();
                            type15.getClass();
                            SaveImageParams saveImageParams = (SaveImageParams) gsonR15.fromJson(strH14, type15);
                            String url3 = saveImageParams.getUrl();
                            if (url3 == null || url3.length() == 0) {
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "save image url params isNullOrEmpty", webProtocol4.getName(), null)));
                                Unit unit35 = Unit.a;
                            } else {
                                Lazy lazy5 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.e(new WebJsFunctionHelper$process$54$1(function4, webProtocol4, null), new WebJsFunctionHelper$process$54$2(saveImageParams, function4, webProtocol4, null));
                            }
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "save image to album params error", webProtocol4.getName(), null)));
                            Unit unit36 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1110 = Unit.a;
                    break;
                case -347642116:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("switchHost")) {
                        JsonObject params16 = webProtocol4.getParams();
                        if (params16 != null) {
                            Lazy lazy6 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, null, null, new WebJsFunctionHelper$process$36$1(params16, function4, webProtocol4, null));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit37 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1111 = Unit.a;
                    break;
                case -270512698:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("reportEvent")) {
                        JsonObject params17 = webProtocol4.getParams();
                        if (params17 != null) {
                            Gson gsonR16 = r32.r();
                            String strH15 = c94.H(params17);
                            Type type16 = new hob().getType();
                            type16.getClass();
                            ReportParams reportParams = (ReportParams) gsonR16.fromJson(strH15, type16);
                            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                            String eventName = reportParams.getEventName();
                            String childEventName = reportParams.getChildEventName();
                            cVar.I(eventName, childEventName != null ? childEventName : "", (LinkedHashMap) reportParams.getProperties());
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit38 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1112 = Unit.a;
                    break;
                case 70853480:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("updateRedPoint")) {
                        JsonObject params18 = webProtocol4.getParams();
                        if (params18 != null) {
                            Gson gsonR17 = r32.r();
                            String strH16 = c94.H(params18);
                            Type type17 = new rob().getType();
                            type17.getClass();
                            MsgRedPointBean redPointInfo = ((UpdateRedPoint) gsonR17.fromJson(strH16, type17)).getRedPointInfo();
                            if (redPointInfo != null) {
                                eq8 eq8Var = eq8.a;
                                eq8.g(redPointInfo);
                                Unit unit39 = Unit.a;
                            }
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                        } else {
                            zy5 zy5Var6 = zy5.a;
                            zy5.a.h("reelshort", "update red point params is null");
                            function4.invoke(dv9.i(webProtocol4.getId(), 3, "update red point params is null", webProtocol4.getName(), null));
                            Unit unit40 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1113 = Unit.a;
                    break;
                case 189040132:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("getBillingPrice")) {
                        JsonObject params19 = webProtocol4.getParams();
                        if (params19 != null) {
                            Gson gsonR18 = r32.r();
                            String strH17 = c94.H(params19);
                            Type type18 = new lob().getType();
                            type18.getClass();
                            QueryBillingPrice queryBillingPrice = (QueryBillingPrice) gsonR18.fromJson(strH17, type18);
                            ArrayList arrayList = new ArrayList();
                            for (QueryPriceParams queryPriceParams : queryBillingPrice.getList()) {
                                String strN = com.newleaf.app.android.victor.paylib.iap.b.n(na4.a, queryPriceParams.getProductId(), queryPriceParams.getBasePlanId(), queryPriceParams.getOfferId(), 8);
                                String str8 = strN == null ? "" : strN;
                                String productId = queryPriceParams.getProductId();
                                arrayList.add(new RetBillingPrice.BillingPrice(productId == null ? "" : productId, str8, null, null, null, null, 60, null));
                            }
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), new RetBillingPrice(arrayList), 6, null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit41 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1114 = Unit.a;
                    break;
                case 451310959:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("vibrate")) {
                        JsonObject params20 = webProtocol4.getParams();
                        if (params20 != null) {
                            Gson gsonR19 = r32.r();
                            String strH18 = c94.H(params20);
                            Type type19 = new bpb().getType();
                            type19.getClass();
                            String level = ((VibrateParams) gsonR19.fromJson(strH18, type19)).getLevel();
                            if (level != null) {
                                switch (level.hashCode()) {
                                    case 49:
                                        if (level.equals("1")) {
                                            i2b.g();
                                            Unit unit42 = Unit.a;
                                        }
                                        break;
                                    case 50:
                                        if (level.equals("2")) {
                                            i2b.d();
                                            Unit unit43 = Unit.a;
                                        }
                                        break;
                                    case 51:
                                        if (level.equals(ExtrasKt.KISS_TYPE_COMIC_STR)) {
                                            i2b.e();
                                            Unit unit44 = Unit.a;
                                        }
                                        break;
                                }
                            }
                            i2b.g();
                            Unit unit45 = Unit.a;
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit46 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1115 = Unit.a;
                    break;
                case 533312410:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("shareContent")) {
                        JsonObject params21 = webProtocol4.getParams();
                        if (params21 != null) {
                            Gson gsonR20 = r32.r();
                            String strH19 = c94.H(params21);
                            Type type20 = new zob().getType();
                            type20.getClass();
                            ShareContentParams shareContentParams = (ShareContentParams) gsonR20.fromJson(strH19, type20);
                            if (shareContentParams.getShareType() == 0 || shareContentParams.getShareType() == 1) {
                                Activity activityD = os6.a.d();
                                AppCompatActivity appCompatActivity3 = activityD instanceof AppCompatActivity ? (AppCompatActivity) activityD : null;
                                if (appCompatActivity3 != null) {
                                    String title = shareContentParams.getTitle();
                                    if (title == null) {
                                        title = "";
                                    }
                                    String content = shareContentParams.getContent();
                                    int i5 = 28;
                                    com.newleaf.app.android.victor.share.ui.a.a(appCompatActivity3, title, content != null ? content : "", new wd0(function4, i5, webProtocol4, shareContentParams), new l7a(shareContentParams, i5));
                                    Unit unit47 = Unit.a;
                                }
                            } else {
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "not support share type", webProtocol4.getName(), null)));
                                Unit unit48 = Unit.a;
                            }
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit49 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1116 = Unit.a;
                    break;
                case 545117537:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("watchAds")) {
                        JsonObject params22 = webProtocol4.getParams();
                        if (params22 != null) {
                            Gson gsonR21 = r32.r();
                            String strH20 = c94.H(params22);
                            Type type21 = new tob().getType();
                            type21.getClass();
                            WatchAdsParams watchAdsParams = (WatchAdsParams) gsonR21.fromJson(strH20, type21);
                            int type22 = watchAdsParams.getType();
                            if (type22 == 0 || type22 == 1) {
                                AppCompatActivity appCompatActivity4 = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                                if (appCompatActivity4 != null) {
                                    int location = watchAdsParams.getLocation();
                                    watchAdsParams.getType();
                                    h hVar = new h(context, location, watchAdsParams.getBonus());
                                    hVar.c(new vr9(24, appCompatActivity4, ds5Var));
                                    hVar.b(new geb(webProtocol4, watchAdsParams, function4, hVar));
                                    AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                                    if (com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
                                        hVar.i();
                                    } else {
                                        wg.c.h().b(appCompatActivity4, (String) function1.invoke("_scene_name"), (String) function1.invoke("_page_name"), new ai3(hVar, i3));
                                    }
                                } else {
                                    function4.invoke(dv9.i(webProtocol4.getId(), 2, "watch ads task , context is null", webProtocol4.getName(), null));
                                    Unit unit50 = Unit.a;
                                }
                            } else {
                                function4.invoke(dv9.i(webProtocol4.getId(), 3, dv9.h("watch ads task params type not support, type==>", watchAdsParams.getType()), webProtocol4.getName(), null));
                                Unit unit51 = Unit.a;
                            }
                        } else {
                            zy5 zy5Var7 = zy5.a;
                            zy5.a.h("reelshort", "watch ads task params is null");
                            function4.invoke(dv9.i(webProtocol4.getId(), 3, "watch ads task params is null", webProtocol4.getName(), null));
                            Unit unit52 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1117 = Unit.a;
                    break;
                case 731981780:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("getUserABTest")) {
                        UserInfo userInfoB = l8c.m().B();
                        function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), new GetUserABT(userInfoB != null ? userInfoB.getTest_group() : null), 6, null)));
                        Unit unit53 = Unit.a;
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1118 = Unit.a;
                    break;
                case 769661017:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("webPayFeedback")) {
                        String strJ = iw6.J("Purchase Failed", "", "", "", "");
                        if (strJ != null) {
                            try {
                                b(context).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            Unit unit54 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit1119 = Unit.a;
                    break;
                case 814446029:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("navigateToPlayer")) {
                        JsonObject params23 = webProtocol4.getParams();
                        if (params23 != null) {
                            Gson gsonR22 = r32.r();
                            String strH21 = c94.H(params23);
                            Type type23 = new gob().getType();
                            type23.getClass();
                            JumpPlayerParams jumpPlayerParams = (JumpPlayerParams) gsonR22.fromJson(strH21, type23);
                            Context contextB3 = b(context);
                            String bookId = jumpPlayerParams.getBookId();
                            int bookType = jumpPlayerParams.getBookType();
                            String chapterId = jumpPlayerParams.getChapterId();
                            String str9 = lt8.a.a;
                            String chapterId2 = jumpPlayerParams.getChapterId();
                            com.newleaf.app.android.victor.common.a.f(contextB3, bookId, bookType, chapterId, 0L, str9, false, jumpPlayerParams.getShelfId(), ji1.j(-1, jumpPlayerParams.getShelfId(), -1), jumpPlayerParams.getStart_play(), null, null, null, !(chapterId2 == null || chapterId2.length() == 0), 0, 0, null, jumpPlayerParams.getScene(), null, null, null, false, false, 534640960);
                            if (Intrinsics.b((String) function1.invoke("appEntry"), "story_detail")) {
                                os6.a.b("PlayingDetailActivity");
                            }
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit55 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11110 = Unit.a;
                    break;
                case 820642229:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("webToWebEvent")) {
                        JsonObject params24 = webProtocol4.getParams();
                        if (params24 != null) {
                            Gson gsonR23 = r32.r();
                            String strH22 = c94.H(params24);
                            Type type24 = new dpb().getType();
                            type24.getClass();
                            LiveEventBus.get(EventBusConfigKt.EVENT_WEB_TO_WEB_EVENT, WebToWebEventParams.class).post((WebToWebEventParams) gsonR23.fromJson(strH22, type24));
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "WebToWebEvent params error", webProtocol4.getName(), null)));
                            Unit unit56 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11111 = Unit.a;
                    break;
                case 821765105:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("checkUpdate")) {
                        Lazy lazy7 = b.d;
                        v57.p().d();
                        function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                        Unit unit57 = Unit.a;
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11112 = Unit.a;
                    break;
                case 898750488:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("updateVipProducts")) {
                        JsonObject params25 = webProtocol4.getParams();
                        if (params25 != null) {
                            Gson gsonR24 = r32.r();
                            String strH23 = c94.H(params25);
                            Type type25 = new fpb().getType();
                            type25.getClass();
                            UpdateVipProductsData data = ((UpdateVipProductsParams) gsonR24.fromJson(strH23, type25)).getData();
                            if (data == null || (vips = data.getVips()) == null) {
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "data is null", webProtocol4.getName(), null)));
                                Unit unit58 = Unit.a;
                            } else {
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                                LiveEventBus.get(EventBusConfigKt.EVENT_CHRISTMAS_VIP_SUB_SKU).post(vips);
                            }
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params is null", webProtocol4.getName(), null)));
                            Unit unit59 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11113 = Unit.a;
                    break;
                case 912385200:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("openSystemRoute")) {
                        JsonObject params26 = webProtocol4.getParams();
                        if (params26 != null) {
                            Gson gsonR25 = r32.r();
                            String strH24 = c94.H(params26);
                            Type type26 = new mpb().getType();
                            type26.getClass();
                            OneLinkParams oneLinkParams = (OneLinkParams) gsonR25.fromJson(strH24, type26);
                            String url4 = oneLinkParams.getUrl();
                            if (url4 == null || url4.length() == 0) {
                                zy5 zy5Var8 = zy5.a;
                                zy5.a.e("reelshort", "url is empty");
                                Unit unit60 = Unit.a;
                                str = "params error";
                                i2 = 3;
                            } else {
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    Uri uri2 = Uri.parse(oneLinkParams.getUrl());
                                    Context contextB4 = b(context);
                                    Intent intent3 = new Intent("android.intent.action.VIEW", uri2);
                                    if (!(b(context) instanceof Activity)) {
                                        intent3.addFlags(268435456);
                                    }
                                    contextB4.startActivity(intent3);
                                    objM806constructorimpl2 = Result.m806constructorimpl(Unit.a);
                                } catch (Throwable th2) {
                                    px8 px8Var4 = Result.Companion;
                                    objM806constructorimpl2 = Result.m806constructorimpl(kotlin.b.a(th2));
                                }
                                Result.m805boximpl(objM806constructorimpl2);
                                str = "success";
                                i2 = 1;
                            }
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), i2, str, webProtocol4.getName(), null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit61 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11114 = Unit.a;
                    break;
                case 978035875:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("isAppInstalled")) {
                        JsonObject params27 = webProtocol4.getParams();
                        if (params27 != null) {
                            Gson gsonR26 = r32.r();
                            String strH25 = c94.H(params27);
                            Type type27 = new yob().getType();
                            type27.getClass();
                            AppInstalledParams appInstalledParams = (AppInstalledParams) gsonR26.fromJson(strH25, type27);
                            String appId = appInstalledParams.getAppId();
                            if (appId == null || appId.length() == 0) {
                                zy5 zy5Var9 = zy5.a;
                                zy5.a.e("reelshort", "RewardWebView(), isAppInstalled params is empty or null");
                                function4.invoke(dv9.i(webProtocol4.getId(), 3, "params is empty or null", webProtocol4.getName(), null));
                            } else {
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), new AppInstalledRet(ji1.c(appInstalledParams.getAppId())), 6, null)));
                            }
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit62 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11115 = Unit.a;
                    break;
                case 992525564:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("getBillingPriceNew")) {
                        try {
                            JsonObject params28 = webProtocol4.getParams();
                            if (params28 != null) {
                                Gson gsonR27 = r32.r();
                                String strH26 = c94.H(params28);
                                Type type28 = new mob().getType();
                                type28.getClass();
                                QueryBillingPrice queryBillingPrice2 = (QueryBillingPrice) gsonR27.fromJson(strH26, type28);
                                ArrayList arrayList2 = new ArrayList();
                                for (QueryPriceParams queryPriceParams2 : queryBillingPrice2.getList()) {
                                    com.newleaf.app.android.victor.paylib.iap.b bVar = na4.a;
                                    String strN2 = com.newleaf.app.android.victor.paylib.iap.b.n(bVar, queryPriceParams2.getProductId(), queryPriceParams2.getBasePlanId(), null, 12);
                                    String offerId = queryPriceParams2.getOfferId();
                                    if (offerId == null || offerId.length() <= 0) {
                                        str2 = "";
                                    } else {
                                        String strL = bVar.l(queryPriceParams2.getProductId(), queryPriceParams2.getBasePlanId(), queryPriceParams2.getOfferId());
                                        if (strL == null) {
                                            strL = "";
                                        }
                                        str2 = strL;
                                    }
                                    ProductDetails.PricingPhase pricingPhaseO2 = bVar.o(queryPriceParams2.getProductId(), null, queryPriceParams2.getBasePlanId());
                                    ProductDetails.PricingPhase pricingPhaseO3 = bVar.o(queryPriceParams2.getProductId(), queryPriceParams2.getOfferId(), queryPriceParams2.getBasePlanId());
                                    if (strN2 != null && strN2.length() > 0) {
                                        String productId2 = queryPriceParams2.getProductId();
                                        arrayList2.add(new RetBillingPrice.BillingPrice(productId2 == null ? "" : productId2, strN2, queryPriceParams2.getOfferId(), str2, pricingPhaseO2 != null ? Long.valueOf(pricingPhaseO2.getPriceAmountMicros()) : null, pricingPhaseO3 != null ? Long.valueOf(pricingPhaseO3.getPriceAmountMicros()) : null));
                                    }
                                }
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), !arrayList2.isEmpty() ? 1 : -1, arrayList2.isEmpty() ? "fail" : "success", webProtocol4.getName(), new RetBillingPrice(arrayList2))));
                            } else {
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                                Unit unit63 = Unit.a;
                            }
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                            zy5 zy5Var10 = zy5.a;
                            zy5.a.e("reelshort", "RewardWebService(), getBillingPriceNew exception-->" + th3);
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                            Unit unit64 = Unit.a;
                            return;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11116 = Unit.a;
                    break;
                case 1085444827:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals(ToolBar.REFRESH)) {
                        function4.invoke(c94.G(new NativeProtocol(null, 0, null, ToolBar.REFRESH, new RefreshWeb(d.u(gx.e(), "\n", "", false)), 7, null)));
                        Unit unit65 = Unit.a;
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11117 = Unit.a;
                    break;
                case 1278943136:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("getBillingPriceV2")) {
                        try {
                            JsonObject params29 = webProtocol4.getParams();
                            if (params29 != null) {
                                Gson gsonR28 = r32.r();
                                String strH27 = c94.H(params29);
                                Type type29 = new gpb().getType();
                                type29.getClass();
                                GetBillingPriceV2 getBillingPriceV2 = (GetBillingPriceV2) gsonR28.fromJson(strH27, type29);
                                ArrayList arrayList3 = new ArrayList();
                                for (BillingPriceV2Item billingPriceV2Item : getBillingPriceV2.getList()) {
                                    Gson gsonR29 = r32.r();
                                    String strH28 = c94.H(billingPriceV2Item.getSkuDetail());
                                    Type type30 = new hpb().getType();
                                    type30.getClass();
                                    VipSkuDetail vipSkuDetail2 = (VipSkuDetail) gsonR29.fromJson(strH28, type30);
                                    if (vipSkuDetail2 != null) {
                                        if (fl0.g(vipSkuDetail2)) {
                                            billingPriceIAP = new BillingPriceVip(fl0.a(vipSkuDetail2), fl0.b(vipSkuDetail2), fl0.c(vipSkuDetail2));
                                            billingPriceIAP.setHas_discount(fl0.f(vipSkuDetail2) ? 1 : 0);
                                            billingPriceIAP.setPrice(fl0.d(vipSkuDetail2));
                                            billingPriceIAP.setPriceNum(fl0.e(vipSkuDetail2));
                                        } else {
                                            billingPriceIAP = new BillingPriceIAP();
                                            billingPriceIAP.setHas_discount(fl0.f(vipSkuDetail2) ? 1 : 0);
                                            billingPriceIAP.setPrice(fl0.d(vipSkuDetail2));
                                            billingPriceIAP.setPriceNum(fl0.e(vipSkuDetail2));
                                        }
                                        arrayList3.add(new BillingPriceEntry(billingPriceV2Item.getSkuDetail(), billingPriceIAP));
                                        Unit unit66 = Unit.a;
                                    }
                                }
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), new BillingPriceResp(arrayList3), 6, null)));
                            } else {
                                function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params error", webProtocol4.getName(), null)));
                                Unit unit67 = Unit.a;
                            }
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                            zy5 zy5Var11 = zy5.a;
                            zy5.a.e("reelshort", "WebJsFunctionHelper(), getBillingPriceV2 exception-->" + th4);
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 2, "exception:" + th4, webProtocol4.getName(), null)));
                            Unit unit68 = Unit.a;
                            return;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11118 = Unit.a;
                    break;
                case 1307548133:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("trackPerformance")) {
                        JsonObject params30 = webProtocol4.getParams();
                        if (params30 != null) {
                            Gson gsonR30 = r32.r();
                            String strH29 = c94.H(params30);
                            Type type31 = new lpb().getType();
                            type31.getClass();
                            PerformanceReportParams performanceReportParams = (PerformanceReportParams) gsonR30.fromJson(strH29, type31);
                            String subEventName = performanceReportParams.getSubEventName();
                            str3 = subEventName != null ? subEventName : "";
                            Boolean welfare_monitor_switch = k.k.r().getWelfare_monitor_switch();
                            if (welfare_monitor_switch != null ? welfare_monitor_switch.booleanValue() : false) {
                                zy5 zy5Var12 = zy5.a;
                                performanceReportParams.toString();
                                aa4 aa4VarG = aa4.g();
                                LinkedHashMap linkedHashMap = (LinkedHashMap) performanceReportParams.getInfo();
                                if (linkedHashMap == null) {
                                    linkedHashMap = new LinkedHashMap();
                                }
                                aa4VarG.m("m_performance_event", str3, linkedHashMap);
                            }
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 0, null, webProtocol4.getName(), null, 6, null)));
                        } else {
                            function4.invoke(c94.G(new NativeProtocol(webProtocol4.getId(), 3, "params is null", webProtocol4.getName(), null)));
                            Unit unit69 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit11119 = Unit.a;
                    break;
                case 1621697828:
                    function4 = function6;
                    webProtocol4 = webProtocol;
                    if (name.equals("updateAccount")) {
                        JsonObject params31 = webProtocol4.getParams();
                        if (params31 != null) {
                            Gson gsonR31 = r32.r();
                            String strH30 = c94.H(params31);
                            Type type32 = new qob().getType();
                            type32.getClass();
                            Account account = ((UpdateAccount) gsonR31.fromJson(strH30, type32)).getAccount();
                            if (account != null) {
                                l8c.m().B0(Integer.valueOf(account.getAd_free_status()));
                                UserInfo userInfoB2 = l8c.m().B();
                                if (userInfoB2 != null && (user_info2 = userInfoB2.getUser_info()) != null) {
                                    user_info2.setCoins(account.getCoins());
                                    user_info2.setBonus(account.getBonus());
                                    Account account2 = user_info2.getAccount();
                                    if (account2 != null) {
                                        account2.setCoins(account.getCoins());
                                        account2.setBonus(account.getBonus());
                                        account2.setVip_status(account.getVip_status());
                                        account2.setVipPoints(account.getVipPoints());
                                        account2.setTotal_option_cards(account.getTotal_option_cards());
                                        Unit unit70 = Unit.a;
                                    }
                                }
                            }
                            d();
                        } else {
                            zy5 zy5Var13 = zy5.a;
                            zy5.a.h("reelshort", "update account params is null");
                            function4.invoke(dv9.i(webProtocol4.getId(), 3, "update account params is null", webProtocol4.getName(), null));
                            Unit unit71 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol4;
                    function6 = function4;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit111110 = Unit.a;
                    break;
                case 1728285917:
                    if (name.equals("openInPopup")) {
                        try {
                            px8 px8Var5 = Result.Companion;
                            Gson gsonR32 = r32.r();
                            JsonObject params32 = webProtocol.getParams();
                            String strH31 = params32 != null ? c94.H(params32) : null;
                            Type type33 = new xob().getType();
                            type33.getClass();
                            objM806constructorimpl3 = Result.m806constructorimpl((PopupParams) gsonR32.fromJson(strH31, type33));
                        } catch (Throwable th5) {
                            px8 px8Var6 = Result.Companion;
                            objM806constructorimpl3 = Result.m806constructorimpl(kotlin.b.a(th5));
                        }
                        if (Result.m812isFailureimpl(objM806constructorimpl3)) {
                            objM806constructorimpl3 = null;
                        }
                        PopupParams popupParams = (PopupParams) objM806constructorimpl3;
                        String url5 = popupParams != null ? popupParams.getUrl() : null;
                        if (url5 == null || StringsKt.V(url5)) {
                            function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 3, "params error", webProtocol.getName(), null)));
                            Unit unit72 = Unit.a;
                        } else {
                            new Handler(Looper.getMainLooper()).post(new y96(context, url5, popupParams, function1, function2, webProtocol, 2));
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit111111 = Unit.a;
                    break;
                case 1788379042:
                    if (name.equals("putValue")) {
                        JsonObject params33 = webProtocol.getParams();
                        if (params33 != null) {
                            Gson gson = (Gson) oc4.a.getValue();
                            String strH32 = c94.H(params33);
                            Type type34 = new oob().getType();
                            type34.getClass();
                            PutKeyValueParams putKeyValueParams = (PutKeyValueParams) gson.fromJson(strH32, type34);
                            String key = putKeyValueParams.getKey();
                            if (key == null || key.length() == 0 || putKeyValueParams.getValue() == null) {
                                function6.invoke(dv9.i(webProtocol.getId(), 3, "put key-value params is null,key==>" + putKeyValueParams.getKey() + ", value==>" + putKeyValueParams.getValue(), webProtocol.getName(), null));
                            } else {
                                g gVar = g.a;
                                g.X(putKeyValueParams.getValue(), putKeyValueParams.getKey());
                                function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null)));
                            }
                        } else {
                            zy5 zy5Var14 = zy5.a;
                            zy5.a.h("reelshort", "put key-value params is null");
                            function6.invoke(dv9.i(webProtocol.getId(), 3, "put key-value params is null", webProtocol.getName(), null));
                            Unit unit73 = Unit.a;
                        }
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit111112 = Unit.a;
                    break;
                case 1811096719:
                    if (name.equals("getUserInfo")) {
                        long jZ = l8c.m().z();
                        HashMap map = new HashMap();
                        if (jZ <= 0) {
                            jZ = l8c.m().l();
                        }
                        map.put("uid", Long.valueOf(jZ));
                        map.put("clientVer", gx.f());
                        map.put("devModel", gx.c());
                        map.put(Keys.WebAuth.QUERY_LANGUAGE, r32.s());
                        map.put("channelId", AppConstants.CHANNEL_ID);
                        map.put("sid", Integer.valueOf(l8c.m().w()));
                        function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), map, 6, null)));
                        Unit unit74 = Unit.a;
                    }
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit111113 = Unit.a;
                    break;
                case 1967798203:
                    if (name.equals("getValue")) {
                        JsonObject params34 = webProtocol.getParams();
                        if (params34 == null) {
                            zy5 zy5Var15 = zy5.a;
                            zy5.a.h("reelshort", "get key-value params is null");
                            function6.invoke(dv9.i(webProtocol.getId(), 3, "get key-value params is null", webProtocol.getName(), null));
                            Unit unit75 = Unit.a;
                            break;
                        } else {
                            Gson gson2 = (Gson) oc4.a.getValue();
                            String strH33 = c94.H(params34);
                            Type type35 = new pob().getType();
                            type35.getClass();
                            GutKeyValueParams gutKeyValueParams = (GutKeyValueParams) gson2.fromJson(strH33, type35);
                            String key2 = gutKeyValueParams.getKey();
                            if (key2 != null && key2.length() != 0) {
                                g gVar2 = g.a;
                                function6.invoke(c94.G(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), g.E(gutKeyValueParams.getDefault(), gutKeyValueParams.getKey()), 6, null)));
                                break;
                            }
                        }
                    }
                default:
                    webProtocol3 = webProtocol;
                    function6.invoke(c94.G(new NativeProtocol(webProtocol3.getId(), 4, "Method UnImplementation", webProtocol3.getName(), null)));
                    Unit unit111114 = Unit.a;
                    break;
            }
        }
    }

    public static void d() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/user/getUserInfo", new WebJsFunctionHelper$updateUserInfo$1(null, null), new WebJsFunctionHelper$updateUserInfo$2(null, null, null));
    }
}
