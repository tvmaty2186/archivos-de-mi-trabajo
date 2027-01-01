package com.newleaf.app.android.victor.report.kissreport;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.applovin.sdk.AppLovinMediationProvider;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ap3;
import defpackage.bu8;
import defpackage.cd1;
import defpackage.do3;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.g58;
import defpackage.gx;
import defpackage.ix1;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.mb1;
import defpackage.os6;
import defpackage.qub;
import defpackage.r32;
import defpackage.tr;
import defpackage.tt8;
import defpackage.v10;
import defpackage.vc8;
import defpackage.xxa;
import defpackage.y87;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ix1 f2314i;
    public final String k;
    public volatile String l;
    public volatile String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public final Lazy j = kotlin.a.b(new vc8(15));

    public c() {
        String strA = bu8.a();
        this.k = strA;
        if (strA.length() == 0) {
            int iRandom = (int) (((Math.random() * 9.0d) + 1.0d) * 1.0E7d);
            String strValueOf = String.valueOf(iRandom);
            if (strValueOf != null) {
                bu8.b = strValueOf;
                bu8.a.j("report_install_id", strValueOf);
                if (!StringsKt.V(strValueOf)) {
                    mb1.b(new tr(null, strValueOf, null, 61, null, null, null));
                }
            }
            this.k = String.valueOf(iRandom);
        }
    }

    public static void B0(c cVar, String str, String str2, String str3, String str4, String str5, String str6, int i2, long j, int i3, long j2, String str7, String str8, int i4, int i5, int i6, String str9, int i7, int i8, String str10, Integer num, String str11, String str12, String str13, String str14, boolean z, String str15, long j3, Integer num2, String str16, String str17, String str18, String str19, String str20, int i9, String str21, String str22, Integer num3, Integer num4, String str23, String str24, String str25, String str26, int i10, Long l, int i11, int i12, int i13, String str27, int i14, Map map, int i15, int i16) {
        int i17 = (i15 & 65536) != 0 ? 0 : i7;
        int i18 = (i15 & 131072) != 0 ? 0 : i8;
        String str28 = (i15 & 262144) != 0 ? "" : str10;
        Integer num5 = (i15 & 524288) != 0 ? null : num;
        String str29 = (i15 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON;
        String str30 = (i15 & 2097152) != 0 ? "" : str11;
        String str31 = (i15 & 4194304) != 0 ? "1.0" : str12;
        String str32 = (i15 & 8388608) != 0 ? "" : str13;
        String str33 = (i15 & 16777216) != 0 ? "" : str14;
        boolean z2 = (i15 & 33554432) != 0 ? false : z;
        String str34 = (i15 & 67108864) != 0 ? "" : str15;
        long j4 = (i15 & 134217728) != 0 ? 0L : j3;
        Integer num6 = (i15 & 268435456) != 0 ? 0 : num2;
        String str35 = (i15 & 536870912) != 0 ? "" : str16;
        String str36 = (i15 & 1073741824) != 0 ? "" : str17;
        String str37 = (i15 & Integer.MIN_VALUE) != 0 ? null : str18;
        String str38 = (i16 & 1) != 0 ? null : str19;
        String str39 = (i16 & 2) != 0 ? null : str20;
        int i19 = (i16 & 4) != 0 ? 0 : i9;
        String str40 = (i16 & 8) != 0 ? "" : str21;
        String str41 = (i16 & 16) != 0 ? "" : str22;
        Integer num7 = (i16 & 32) != 0 ? 0 : num3;
        Integer num8 = (i16 & 64) != 0 ? null : num4;
        String str42 = (i16 & 128) != 0 ? MBridgeConstans.ENDCARD_URL_TYPE_PL : str23;
        String str43 = (i16 & 512) != 0 ? "" : str25;
        String str44 = (i16 & 1024) != 0 ? "" : str26;
        int i20 = (i16 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? -3 : i10;
        Long l2 = (i16 & 4096) != 0 ? 0L : l;
        int i21 = (i16 & 8192) != 0 ? 1 : i11;
        int i22 = (i16 & 16384) != 0 ? -1 : i12;
        int i23 = (32768 & i16) != 0 ? -1 : i13;
        String str45 = (i16 & 65536) != 0 ? "" : str27;
        int i24 = (i16 & 131072) != 0 ? 0 : i14;
        Map mapD = (i16 & 262144) != 0 ? kotlin.collections.b.d() : map;
        cVar.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str28.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$reportPlay$1(cVar, str, str2, str3, str4, str42, str5, str6, i2, j, i3, j2, str7, str8, i4, i5, i6, str9, i17, i18, str28, str30, num5, str29, str31, str32, str40, str41, str33, z2, str24, str43, str44, i24, mapD, i20, str37, str38, num8, str34, j4, num6, str35, str36, str39, i19, num7, l2, i21, i22, i23, str45, null));
    }

    public static /* synthetic */ void E(c cVar, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, int i4, int i5) {
        String str7 = (i5 & 4) != 0 ? "main_scene" : str3;
        String str8 = (i5 & 8) != 0 ? "" : str4;
        String str9 = (i5 & 16) != 0 ? "" : str5;
        cVar.D(str, str2, (i5 & 32) != 0 ? -1 : i2, str7, (i5 & 64) != 0 ? -1 : i3, str8, (i5 & 256) != 0 ? -1 : i4, str9, -1, (i5 & 128) != 0 ? "" : str6);
    }

    public static void F(c cVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, Integer num2, String str12, Integer num3, String str13, String str14, String str15, String str16, String str17, Integer num4, String str18, String str19, Integer num5, Integer num6, String str20, List list, int i2, Map map, HashMap map2, String str21, int i3) {
        String str22 = (i3 & 2) != 0 ? "" : str2;
        String str23 = (i3 & 4) != 0 ? "" : str3;
        String str24 = (i3 & 8) != 0 ? "" : str4;
        String str25 = (i3 & 32) != 0 ? "" : str6;
        String str26 = (i3 & 64) != 0 ? "" : str7;
        Integer num7 = (i3 & 256) != 0 ? 0 : num;
        String str27 = (i3 & 512) != 0 ? "" : str9;
        String str28 = (i3 & 1024) != 0 ? "" : str10;
        String str29 = (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str11;
        Integer num8 = (i3 & 4096) != 0 ? -1 : num2;
        String str30 = (i3 & 8192) != 0 ? "" : str12;
        Integer num9 = (i3 & 16384) != 0 ? -1 : num3;
        String str31 = (32768 & i3) != 0 ? "" : str13;
        String str32 = (65536 & i3) != 0 ? "" : str14;
        String str33 = (131072 & i3) != 0 ? "" : str15;
        String str34 = (262144 & i3) != 0 ? "" : str16;
        String str35 = (524288 & i3) != 0 ? null : str17;
        Integer num10 = (1048576 & i3) != 0 ? 1 : num4;
        String str36 = (2097152 & i3) != 0 ? "" : str18;
        String str37 = (4194304 & i3) != 0 ? null : str19;
        Integer num11 = (8388608 & i3) != 0 ? 0 : num5;
        Integer num12 = (16777216 & i3) != 0 ? -1 : num6;
        String str38 = (33554432 & i3) != 0 ? "" : str20;
        List list2 = (134217728 & i3) != 0 ? null : list;
        int i4 = (268435456 & i3) != 0 ? 0 : i2;
        Map map3 = (536870912 & i3) != 0 ? null : map;
        HashMap map4 = (1073741824 & i3) != 0 ? null : map2;
        String str39 = (i3 & Integer.MIN_VALUE) != 0 ? null : str21;
        cVar.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$paymentEventReport$1(cVar, str, str22, str23, str24, str5, str25, str26, str8, num7, str27, str28, str29, num8, str30, num9, str31, str32, str33, str34, str35, num10, str36, str37, num12, str38, null, list2, i4, map3, num11, str39, map4, null));
    }

    public static void J(int i2, int i3, c cVar, String str, String str2, String str3, String str4, String str5, String str6) {
        if ((i3 & 4) != 0) {
            str3 = "";
        }
        if ((i3 & 64) != 0) {
            str6 = null;
        }
        String str7 = (i3 & 128) != 0 ? null : "";
        cVar.getClass();
        str.getClass();
        str3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str6 == null) {
            str6 = "main_scene";
        }
        linkedHashMap.put("_scene_name", str6);
        linkedHashMap.put("_page_name", str);
        linkedHashMap.put(RequestParameters.POSITION, str2);
        linkedHashMap.put("_story_id", str3);
        if (str7 != null) {
            linkedHashMap.put("_chap_id", str7);
        }
        linkedHashMap.put("actor_id", str4);
        yz0.t(linkedHashMap, "actor_name", str5, i2, "actor_rank");
        cVar.I("m_custom_event", "actor_click", linkedHashMap);
    }

    public static void J0(c cVar, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, Integer num, int i4, List list, int i5, Map map, int i6, int i7) {
        String str8 = (i7 & 256) != 0 ? "player" : str7;
        Integer num2 = (i7 & 512) != 0 ? null : num;
        int i8 = (i7 & 1024) != 0 ? 1 : i4;
        List list2 = (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0 ? list : null;
        int i9 = (i7 & 4096) != 0 ? 0 : i5;
        Map mapD = (i7 & 8192) != 0 ? kotlin.collections.b.d() : map;
        int i10 = (i7 & 16384) == 0 ? i6 : 0;
        cVar.getClass();
        str4.getClass();
        str5.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str3);
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_story_id", str4);
        yz0.t(linkedHashMap, "_chap_id", str5, i2, "_chap_order_id");
        linkedHashMap.put("is_chap_unlock", Integer.valueOf(i3));
        linkedHashMap.put(RequestParameters.POSITION, str8);
        linkedHashMap.put("click_chap_order_id", num2);
        yz0.t(linkedHashMap, "t_book_id", str6, i8, "screen_play_type");
        linkedHashMap.put("prop_info", list2);
        linkedHashMap.put("ongoing_status", Integer.valueOf(i9));
        linkedHashMap.put("update_info", mapD);
        linkedHashMap.put("has_guide_bubble", Integer.valueOf(i10));
        cVar.I("m_custom_event", "chap_list_click", linkedHashMap);
    }

    public static void L(int i2, int i3, c cVar, String str, String str2, String str3, String str4, String str5, String str6) {
        if ((i3 & 8) != 0) {
            str3 = "";
        }
        if ((i3 & 64) != 0) {
            str6 = "";
        }
        cVar.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "app_download");
        linkedHashMap.put("_pre_page_name", str2);
        linkedHashMap.put("_change_amount", str3);
        linkedHashMap.put("app_page", str4);
        linkedHashMap.put("app_name", str5);
        linkedHashMap.put("claim_day", str6);
        if (str.equals("banner_show")) {
            linkedHashMap.put("show_list", "");
        } else {
            linkedHashMap.put("app_rank", Integer.valueOf(i2));
        }
        cVar.I("m_custom_event", "app_download_stat", linkedHashMap);
    }

    public static void M(String str, String str2, String str3, String str4) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("source_host", str2);
        linkedHashMap.put("switch_host", str3);
        if (str4 != null) {
            linkedHashMap.put("switch_reason", str4);
        }
        tt8.a.m("m_custom_log", "host_switch_stat", linkedHashMap);
    }

    public static void N(c cVar, String str, String str2, Integer num, String str3, String str4, ArrayList arrayList) {
        cVar.getClass();
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_story_id", str);
        linkedHashMap.put("_chap_id", str2);
        linkedHashMap.put("_chap_order_id", num);
        linkedHashMap.put("_pre_page_name", str3);
        linkedHashMap.put("rec_reason_name", "");
        linkedHashMap.put("rec_reason_period_id", "");
        linkedHashMap.put("tag_list", arrayList);
        linkedHashMap.put(RequestParameters.POSITION, str4);
        cVar.I("m_custom_event", "detail_page_show", linkedHashMap);
    }

    public static void O0(c cVar, String str, int i2, int i3) {
        String str2 = (i3 & 4) != 0 ? "discover" : "earn_rewards";
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        yz0.t(linkedHashMap, "_page_name", str2, i2, "type");
        cVar.I("m_custom_event", "push_permission_popup", linkedHashMap);
    }

    public static /* synthetic */ void Q0(c cVar, String str, int i2, String str2, int i3, String str3, int i4) {
        if ((i4 & 16) != 0) {
            str3 = "";
        }
        cVar.P0(str, str2, str3, "main_scene", i2, i3, "discover");
    }

    public static /* synthetic */ void S(c cVar, String str, String str2, String str3, String str4, Integer num, int i2, int i3) {
        if ((i3 & 4) != 0) {
            str3 = "";
        }
        if ((i3 & 8) != 0) {
            str4 = "";
        }
        if ((i3 & 16) != 0) {
            num = 0;
        }
        if ((i3 & 32) != 0) {
            i2 = 0;
        }
        cVar.R(str, str2, str3, str4, num, i2, 1);
    }

    public static void S0(int i2, int i3, c cVar, String str, String str2, String str3) {
        String str4 = (i3 & 1) != 0 ? "exchange_click" : "show";
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        if ((i3 & 8) != 0) {
            str2 = "";
        }
        cVar.getClass();
        str3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_app_account_bindtype", xxa.a.d());
        linkedHashMap.put("_action", str4);
        if (i2 != -1) {
            linkedHashMap.put("res_code", Integer.valueOf(i2));
        }
        linkedHashMap.put("redemption_code", str);
        linkedHashMap.put("reward", str2);
        linkedHashMap.put("_pre_page_name", str3);
        cVar.I("m_custom_event", "redemption_code_page_click", linkedHashMap);
    }

    public static /* synthetic */ void V0(c cVar, int i2, int i3, int i4, int i5, int i6, List list, String str, int i7) {
        if ((i7 & 32) != 0) {
            list = null;
        }
        if ((i7 & 64) != 0) {
            str = null;
        }
        cVar.U0(i2, str, "discover", i3, i4, i5, i6, list);
    }

    public static void W(c cVar, String str, String str2, String str3, String str4, Integer num, String str5, int i2, int i3, String str6, String str7, String str8, String str9, int i4, String str10, int i5, int i6) {
        int i7 = (i6 & 64) != 0 ? 0 : i2;
        String str11 = (i6 & 512) != 0 ? "" : str7;
        String str12 = (i6 & 1024) != 0 ? "" : str8;
        String str13 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str9;
        int i8 = (i6 & 4096) == 0 ? i4 : 0;
        String str14 = (i6 & 8192) != 0 ? "" : str10;
        int i9 = (i6 & 16384) != 0 ? -1 : i5;
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_story_id", str3);
        linkedHashMap.put("_chap_id", str4);
        linkedHashMap.put("_chap_order_id", num);
        yz0.t(linkedHashMap, "prop_name", (str3 == null || str3.length() == 0) ? "universal_movie_ticket" : str5, i7, "prop_time");
        linkedHashMap.put("_change_amount", Integer.valueOf(i3));
        linkedHashMap.put("_change_reason", str6);
        linkedHashMap.put("get_scene", str11);
        linkedHashMap.put("popup_id", str12);
        yz0.t(linkedHashMap, "activity_id", str13, i8, "coupons_time");
        if (str14 != null && str14.length() != 0) {
            linkedHashMap.put("clip_id", str14);
        }
        if (i9 != -1) {
            linkedHashMap.put("_latter_amount", Integer.valueOf(i9));
        }
        cVar.I("m_prop_change", "", linkedHashMap);
    }

    public static void X0(c cVar, String str, String str2, String str3, String str4, int i2, int i3, int i4, String str5, String str6, Integer num, String str7, String str8, String str9, int i5) {
        String str10 = (i5 & 128) != 0 ? null : str5;
        String str11 = (i5 & 256) != 0 ? null : str6;
        Integer num2 = (i5 & 512) != 0 ? null : num;
        String str12 = (i5 & 4096) != 0 ? null : str9;
        cVar.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$reportStoryPopup$1(cVar, str, str2, str3, str4, i2, i3, i4, str7, str8, str10, str11, num2, str12, null));
    }

    public static /* synthetic */ void a1(c cVar, String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, int i2) {
        if ((i2 & 64) != 0) {
            num2 = null;
        }
        if ((i2 & 128) != 0) {
            str6 = null;
        }
        cVar.Z0(str, str2, str3, str4, str5, num, num2, str6);
    }

    public static void c(int i2, c cVar, String str, String str2, String str3) {
        if ((i2 & 8) != 0) {
            str3 = "";
        }
        Integer num = (i2 & 128) != 0 ? null : 1;
        LinkedHashMap linkedHashMapN = v10.n("_action", str2, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", str3);
        linkedHashMapN.put("_story_id", "");
        yz0.t(linkedHashMapN, "_chap_id", "", 0, "_chap_order_id");
        if (num != null) {
            linkedHashMapN.put(TrackingParamKeys.FRONT_BACK_TYPE, num);
        }
        cVar.I("m_event_filter", str, linkedHashMapN);
    }

    public static /* synthetic */ void d0(int i2, c cVar, Integer num, String str, String str2, String str3, String str4) {
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        if ((i2 & 8) != 0) {
            str4 = "";
        }
        if ((i2 & 16) != 0) {
            num = 0;
        }
        cVar.c0(str, str2, str3, str4, num, (i2 & 32) != 0 ? null : 1);
    }

    public static void e1(c cVar, String str, String str2, int i2, int i3, int i4, int i5, String str3, int i6, String str4, String str5, int i7) {
        int i8 = (i7 & 128) != 0 ? 1 : i6;
        cVar.getClass();
        str.getClass();
        str2.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$reportUnlockEvent$1(cVar, str, str2, i2, i4, i3, i5, str3, i8, "", str4, str5, null));
    }

    public static void h1(c cVar, String str, String str2, String str3, Integer num, String str4, int i2, String str5, int i3, int i4, Integer num2, Integer num3, int i5, int i6, int i7, int i8) {
        int i9 = (i8 & 65536) != 0 ? 1 : i5;
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", "player");
        linkedHashMap.put("_story_id", str2);
        linkedHashMap.put("_chap_id", str3);
        linkedHashMap.put("_chap_order_id", num);
        linkedHashMap.put("t_book_id", str4);
        linkedHashMap.put("wait_free_status", 0);
        linkedHashMap.put("chap_num", Integer.valueOf(i2));
        linkedHashMap.put("_change_amount", 0);
        linkedHashMap.put("group", "");
        linkedHashMap.put("option_name", "");
        linkedHashMap.put("play_trace_id", str5);
        linkedHashMap.put("sub_banner_show", 0);
        linkedHashMap.put("auto_unlock_status", Integer.valueOf(i3));
        linkedHashMap.put("ad_status", Integer.valueOf(i4));
        linkedHashMap.put("ad_num", num2);
        linkedHashMap.put("pay_mode", num3);
        linkedHashMap.put("screen_play_type", Integer.valueOf(i9));
        linkedHashMap.put("ad_used", Integer.valueOf(i6));
        linkedHashMap.put("ad_total", Integer.valueOf(i7));
        cVar.I("m_custom_event", "unlock_panel_click", linkedHashMap);
    }

    public static /* synthetic */ void i0(c cVar, String str, String str2, String str3, String str4, String str5, int i2) {
        if ((i2 & 16) != 0) {
            str5 = "";
        }
        cVar.h0(1, str, str2, str3, str4, str5);
    }

    public static void j(c cVar, String str, String str2, String str3, String str4, int i2, int i3, String str5, String str6, String str7, boolean z, Integer num, String str8, String str9, String str10, int i4, int i5, String str11, int i6) {
        String str12 = (i6 & 4) != 0 ? "" : str3;
        String str13 = (i6 & 8) != 0 ? "main_scene" : str4;
        int i7 = (i6 & 32) != 0 ? 0 : i3;
        String str14 = (i6 & 64) != 0 ? "" : str5;
        String str15 = (i6 & 128) != 0 ? "" : str6;
        boolean z2 = (i6 & 512) != 0 ? false : z;
        Integer num2 = (i6 & 1024) != 0 ? 0 : num;
        String str16 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str8;
        String str17 = (i6 & 4096) != 0 ? "" : str9;
        String str18 = (i6 & 8192) != 0 ? "" : str10;
        int i8 = (i6 & 16384) != 0 ? -1 : i4;
        int i9 = (32768 & i6) != 0 ? -1 : i5;
        String str19 = (i6 & 65536) != 0 ? "" : str11;
        cVar.getClass();
        str.getClass();
        str12.getClass();
        str13.getClass();
        B0(cVar, "cover_click", str13, str, str12, str2, "", 0, 0L, 0, 0L, "", "", 0, i2, i7, str14, 0, 0, str15, null, str7, "", null, null, z2, null, 0L, null, null, null, null, null, null, 0, null, null, num2, null, null, str16 == null ? "" : str16, str17, str18, 0, null, 0, i8, i9, str19, 0, null, -40173568, 407775);
    }

    public static void k(c cVar, String str, String str2, String str3, String str4, int i2, String str5, String str6, int i3, int i4) {
        String str7 = (i4 & 64) != 0 ? null : str6;
        int i5 = (i4 & 128) != 0 ? 0 : i3;
        cVar.getClass();
        str4.getClass();
        str5.getClass();
        cVar.v0("m_custom_event", "custom_push_stat", l(str, str2, str3, i2, str4, str5, i5, str7));
    }

    public static LinkedHashMap l(String str, String str2, String str3, int i2, String str4, String str5, int i3, String str6) {
        LinkedHashMap linkedHashMapP = dv9.p(str4, str5, "_action", str);
        linkedHashMapP.put("msg_id", str2);
        linkedHashMapP.put("msg_info", str3);
        linkedHashMapP.put("msg_ui_style", str4);
        yz0.t(linkedHashMapP, "msg_channel", str5, i2, "is_screen_lock");
        if (str.equals("click")) {
            linkedHashMapP.put("button_clicked", Integer.valueOf(i3));
        }
        if (str6 != null) {
            linkedHashMapP.put("hide_reason", str6);
        }
        return linkedHashMapP;
    }

    public static /* synthetic */ void m0(int i2, c cVar, Integer num, String str, String str2, String str3, String str4) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        cVar.l0(num, str, str2, str3, (i2 & 16) != 0 ? null : str4);
    }

    public static void m1(c cVar, String str, String str2, boolean z) {
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put(CampaignEx.JSON_KEY_LINK_TYPE, 3);
        linkedHashMap.put("link_info", str2);
        linkedHashMap.put("_err_info", "");
        linkedHashMap.put("isFirstLaunch", Boolean.valueOf(z));
        cVar.v0("m_custom_event", "w2a_deeplink_stat", linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x018d  */
    public static void n1(c cVar, String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, Integer num3, String str7, String str8, Integer num4, String str9, String str10, int i2, String str11, String str12, String str13, String str14, String str15, Integer num5, String str16, Double d, String str17, String str18, String str19, int i3) {
        Integer num6 = 0;
        Integer num7 = (i3 & 2) != 0 ? num6 : num;
        Integer num8 = (i3 & 4) != 0 ? num6 : num2;
        String str20 = (i3 & 8) != 0 ? "" : str2;
        String str21 = (i3 & 16) != 0 ? "" : str3;
        String str22 = (i3 & 32) != 0 ? "" : str4;
        String str23 = (i3 & 64) != 0 ? "" : str5;
        String str24 = (i3 & 128) != 0 ? "" : str6;
        Integer num9 = (i3 & 256) != 0 ? num6 : num3;
        String str25 = (i3 & 512) != 0 ? "" : str7;
        String str26 = (i3 & 1024) != 0 ? "" : str8;
        num6 = (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0 ? num4 : 0;
        String str27 = (i3 & 4096) != 0 ? AppLovinMediationProvider.ADMOB : str9;
        String str28 = "";
        String str29 = (i3 & 8192) != 0 ? str28 : str10;
        int i4 = (i3 & 16384) != 0 ? -3 : i2;
        String str30 = (i3 & 32768) != 0 ? str28 : str11;
        String str31 = (i3 & 65536) != 0 ? str28 : str12;
        String str32 = (i3 & 131072) != 0 ? str28 : str13;
        String str33 = (i3 & 262144) != 0 ? null : str14;
        String str34 = (i3 & 524288) != 0 ? null : str15;
        Integer num10 = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : num5;
        String str35 = (i3 & 2097152) != 0 ? null : str16;
        Double d2 = (i3 & 4194304) != 0 ? null : d;
        String str36 = (i3 & 8388608) != 0 ? null : str17;
        String str37 = (i3 & 16777216) != 0 ? null : str18;
        String str38 = (i3 & 33554432) != 0 ? null : str19;
        cVar.getClass();
        try {
            if (str.equals("invoke")) {
                cVar.g = String.valueOf(System.currentTimeMillis());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_action", str);
            linkedHashMap.put("_admoney_app_placeid", num8);
            linkedHashMap.put("_admoney_sdk_placeid", str20);
            linkedHashMap.put("_admoney_sdk_name", str27);
            linkedHashMap.put("_admoney_network_name", str21);
            linkedHashMap.put("_admoney_impression_callback", str22);
            linkedHashMap.put("_change_amount", num7);
            linkedHashMap.put("_story_id", str23);
            linkedHashMap.put("_chap_id", str24);
            linkedHashMap.put("_chap_order_id", num9);
            linkedHashMap.put("t_book_id", str25);
            linkedHashMap.put("err_info", str26);
            linkedHashMap.put("_event_duration", num6);
            linkedHashMap.put("rs_ad_id", str29);
            if (i4 > -3) {
                linkedHashMap.put("ad_play_position", Integer.valueOf(i4));
            }
            linkedHashMap.put("play_trace_id", str30);
            int iHashCode = str.hashCode();
            if (iHashCode != -1183693704) {
                if (iHashCode != -599445191) {
                    if (iHashCode == 109757538 && str.equals("start")) {
                        linkedHashMap.put("ad_trace_id", cVar.g);
                    } else {
                        str28 = str28;
                        linkedHashMap.put("ad_trace_id", str28);
                        cVar = cVar;
                    }
                } else if (str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)) {
                    linkedHashMap.put("ad_trace_id", cVar.g);
                } else {
                    str28 = str28;
                    linkedHashMap.put("ad_trace_id", str28);
                    cVar = cVar;
                }
            } else if (str.equals("invoke")) {
                linkedHashMap.put("ad_trace_id", cVar.g);
            } else {
                str28 = str28;
                linkedHashMap.put("ad_trace_id", str28);
                cVar = cVar;
            }
            linkedHashMap.put("ad_response_id", str31);
            linkedHashMap.put("reason", str32);
            String str39 = str33;
            if (str39 != null) {
                linkedHashMap.put("network_init_duration", str39);
            }
            String str40 = str34;
            if (str40 != null) {
                linkedHashMap.put("recommend_story_list", str40);
            }
            if (num10 != null) {
                linkedHashMap.put("ad_duration", Integer.valueOf(num10.intValue()));
            }
            String str41 = str35;
            if (str41 != null) {
                linkedHashMap.put("recommend_story_id", str41);
            }
            Double d3 = d2;
            if (d3 != null) {
                linkedHashMap.put("ad_value", d3);
            }
            String str42 = str36;
            if (str42 != null) {
                linkedHashMap.put("ad_value_currency", str42);
            }
            String str43 = str37;
            if (str43 != null) {
                linkedHashMap.put("ad_value_precision", str43);
            }
            String str44 = str38;
            if (str44 != null) {
                linkedHashMap.put("_hot_id", str44);
            }
            cVar.v0("m_admoney_event", str28, linkedHashMap);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC != null) {
                firebaseCrashlyticsC.recordException(e);
            }
        }
    }

    public static /* synthetic */ void o(c cVar, String str, String str2, String str3, String str4, String str5, String str6, long j, int i2, boolean z, int i3) {
        if ((i3 & 2) != 0) {
            str2 = "";
        }
        if ((i3 & 4) != 0) {
            str3 = "";
        }
        if ((i3 & 8) != 0) {
            str4 = "";
        }
        if ((i3 & 16) != 0) {
            str5 = "";
        }
        if ((i3 & 128) != 0) {
            j = -1;
        }
        if ((i3 & 256) != 0) {
            i2 = -1;
        }
        if ((i3 & 512) != 0) {
            z = false;
        }
        long j2 = j;
        cVar.n(str, str2, str3, str4, str5, str6, 0, j2, i2, z);
    }

    public static /* synthetic */ void q1(c cVar, String str, String str2, String str3, String str4, String str5, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            str = "main_scene";
        }
        String str6 = str;
        if ((i4 & 2) != 0) {
            str2 = "discover";
        }
        cVar.p1(str6, str2, str3, (i4 & 8) != 0 ? "" : str4, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, (i4 & 16) != 0 ? "" : str5, 1);
    }

    public static void r(c cVar, String str, String str2, String str3, String str4, String str5, int i2) {
        String str6 = (i2 & 4) != 0 ? "" : str3;
        String str7 = (i2 & 8) != 0 ? "" : str4;
        String str8 = (i2 & 16) != 0 ? "" : str5;
        cVar.getClass();
        s(cVar, str, str2, str6, str7, str8, 0, 0, "", "", null, 512);
    }

    public static void s(c cVar, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, ArrayList arrayList, int i4) {
        if ((i4 & 8) != 0) {
            str4 = "";
        }
        if ((i4 & 16) != 0) {
            str5 = "";
        }
        if ((i4 & 32) != 0) {
            i2 = 0;
        }
        if ((i4 & 64) != 0) {
            i3 = 0;
        }
        if ((i4 & 128) != 0) {
            str6 = "";
        }
        if ((i4 & 256) != 0) {
            str7 = "";
        }
        if ((i4 & 512) != 0) {
            arrayList = null;
        }
        cVar.getClass();
        str3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_err_code", str);
        linkedHashMap.put("_err_info", str2);
        linkedHashMap.put("_story_id", str4);
        yz0.t(linkedHashMap, "_chap_id", str5, i2, "_chap_order_id");
        yz0.t(linkedHashMap, "err_api", str3, i3, "video_type");
        if (str6 != null && str6.length() != 0) {
            linkedHashMap.put("player_engine", str6);
        }
        if (str7 != null && str7.length() != 0) {
            linkedHashMap.put("player_engine_version", str7);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            linkedHashMap.put("source_urls", arrayList);
        }
        cVar.I("m_error_log", "", linkedHashMap);
    }

    public static void t(c cVar, String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, int i3, int i4) {
        if ((i4 & 128) != 0) {
            str7 = null;
        }
        if ((i4 & 256) != 0) {
            i3 = 0;
        }
        cVar.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("analytics_label", str4);
        linkedHashMap.put("fcm_message_id", str2);
        yz0.t(linkedHashMap, "fcm_ui_style", str5, i2, "is_screen_lock");
        linkedHashMap.put("fcm_info", str3);
        linkedHashMap.put("fcm_channel", str6);
        if (str.equals("click")) {
            linkedHashMap.put("button_clicked", Integer.valueOf(i3));
        }
        if (str7 != null) {
            linkedHashMap.put("hide_reason", str7);
        }
        cVar.v0("m_custom_event", "fcm_push_stat", linkedHashMap);
    }

    public static void u1(int i2, c cVar, String str) {
        cVar.getClass();
        str.getClass();
        LinkedHashMap linkedHashMapN = v10.n("_action", "show", "package_type", "");
        linkedHashMapN.put("order", 0);
        linkedHashMapN.put("_app_sku", 0);
        linkedHashMapN.put("_channel_sku", "");
        linkedHashMapN.put("price", "");
        linkedHashMapN.put("sub_type", Integer.valueOf(xxa.a.x()));
        linkedHashMapN.put("tab_name", Integer.valueOf(i2));
        linkedHashMapN.put("appEntry", str);
        cVar.I("m_custom_event", "store_page_click", linkedHashMapN);
    }

    public static void w(c cVar, String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, int i3, int i4, int i5, int i6, String str8, ArrayList arrayList, Integer num, Integer num2, String str9, Integer num3, ds5 ds5Var, int i7) {
        Integer num4 = -1;
        String str10 = (i7 & 2) != 0 ? "main_scene" : str2;
        String str11 = (i7 & 16) != 0 ? "" : str5;
        String str12 = (i7 & 32) != 0 ? "" : str6;
        int i8 = (i7 & 64) != 0 ? -1 : i2;
        String str13 = (i7 & 128) != 0 ? "" : str7;
        int i9 = (i7 & 256) != 0 ? -1 : i3;
        int i10 = (i7 & 512) != 0 ? -1 : i4;
        int i11 = (i7 & 1024) != 0 ? -1 : i5;
        int i12 = (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? -1 : i6;
        String str14 = (i7 & 4096) != 0 ? null : str8;
        ArrayList arrayList2 = (i7 & 8192) != 0 ? null : arrayList;
        Integer num5 = (i7 & 16384) != 0 ? 0 : num;
        Integer num6 = (i7 & 32768) != 0 ? num4 : num2;
        String str15 = (i7 & 65536) == 0 ? str9 : "";
        num4 = (i7 & 131072) == 0 ? num3 : -1;
        ds5 ds5Var2 = (i7 & 262144) != 0 ? null : ds5Var;
        cVar.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        Integer num7 = num5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ds5 ds5Var3 = ds5Var2;
        Integer num8 = num4;
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", str10);
        linkedHashMap.put("_page_name", str3);
        linkedHashMap.put("sub_type", Integer.valueOf(xxa.a.x()));
        if (str4 != null && str4.length() != 0) {
            linkedHashMap.put("iad_info", str4);
        }
        if (str11.length() > 0) {
            linkedHashMap.put("_story_id", str11);
        }
        if (str12.length() > 0) {
            linkedHashMap.put("_chap_id", str12);
        }
        if (i8 != -1) {
            linkedHashMap.put("_chap_order_id", Integer.valueOf(i8));
        }
        if (str13.length() > 0) {
            linkedHashMap.put("video_id", str13);
        }
        if (i9 != -1) {
            linkedHashMap.put("video_type", Integer.valueOf(i9));
        }
        if (i10 != -1) {
            linkedHashMap.put("show_position", Integer.valueOf(i10));
        }
        if (i11 != -1) {
            linkedHashMap.put("ad_size", Integer.valueOf(i11));
        }
        if (i12 != -1) {
            linkedHashMap.put("shelf_id", Integer.valueOf(i12));
        }
        if (str14 != null && str14.length() != 0) {
            linkedHashMap.put("sub_page_id", str14);
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            linkedHashMap.put("tag_list", arrayList2);
        }
        linkedHashMap.put("cornermark_id", Integer.valueOf(num7 != null ? num7.intValue() : 0));
        linkedHashMap.put("is_video", Integer.valueOf(num6.intValue()));
        if (str15.length() != 0) {
            linkedHashMap.put("son_tab_id", str15);
        }
        if (num8.intValue() != -1) {
            linkedHashMap.put("hall_id", num8);
        }
        cVar.r1(ds5Var3, linkedHashMap, "iad_track_stat");
    }

    public static /* synthetic */ void x0(c cVar, String str, String str2, ArrayList arrayList, String str3, Integer num, String str4, int i2) {
        if ((i2 & 32) != 0) {
            num = null;
        }
        cVar.w0(str, str2, arrayList, str3, num, str4, -1);
    }

    public static /* synthetic */ void y(c cVar, String str, String str2, Integer num, String str3, int i2) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            num = 0;
        }
        if ((i2 & 8) != 0) {
            str3 = "";
        }
        String str4 = str2;
        cVar.x(num, str, str4, str3, null);
    }

    public static void y0(c cVar, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, int i2, ShowPayMethodBean showPayMethodBean, List list, int i3) {
        int i4 = (i3 & 16384) != 0 ? 1 : 2;
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", str2);
        linkedHashMap.put("_page_name", str3);
        linkedHashMap.put("_order_src", str4);
        linkedHashMap.put("_story_id", str5);
        linkedHashMap.put("_chap_id", str6);
        linkedHashMap.put("_chap_order_id", num);
        linkedHashMap.put("t_book_id", str7);
        linkedHashMap.put("play_trace_id", str10);
        linkedHashMap.put("clip_id", str8);
        yz0.t(linkedHashMap, "click_clip_id", str9, i2, "choose_pay_method");
        linkedHashMap.put("show_pay_method_list", showPayMethodBean);
        linkedHashMap.put("channel_discount_info", list);
        linkedHashMap.put("ui_type", Integer.valueOf(i4));
        linkedHashMap.put("retention_popup_type", null);
        linkedHashMap.put("retention_promotion_type", null);
        cVar.I("m_custom_event", "pay_method_choose_stat_v2", linkedHashMap);
    }

    public final void A(String str, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", str2);
        linkedHashMap.put("_page_name", str3);
        linkedHashMap.put("popup_scene", str4);
        I("m_custom_event", "login_guide_popup", linkedHashMap);
    }

    public final void A0(String str, String str2) {
        I("m_custom_event", "sys_PIP_popup", v10.n("_action", str, "popup_type", str2));
    }

    public final void B(boolean z) {
        String str = this.l;
        if (str == null || str.length() == 0) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$loginReport$1(z, this, null));
    }

    public final void C() {
        g58 g58Var = bu8.a;
        if (!g58Var.a("user_first_logo_show", false).booleanValue()) {
            c(120, this, "new_user_funnel", "logo_show", null);
            g58Var.g("user_first_logo_show", true);
        }
        c(120, this, "dau_user_funnel", "logo_show", null);
    }

    public final void C0(String str, String str2, String str3, int i2, String str4, String str5, String str6) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_page_name", "player");
        linkedHashMapN.put("real_clarity", str5 != null ? StringsKt.toIntOrNull(str5) : null);
        linkedHashMapN.put("_story_id", str3);
        yz0.t(linkedHashMapN, "_chap_id", str4, i2, "_chap_order_id");
        linkedHashMapN.put("play_trace_id", str6);
        if (str.equals("trial_end_show")) {
            linkedHashMapN.put("banner_type", str2);
        }
        I("m_custom_event", "video_clarity_trial", linkedHashMapN);
    }

    public final void D(String str, String str2, int i2, String str3, int i3, String str4, int i4, String str5, int i5, String str6) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", str3);
        linkedHashMapN.put("_page_name", str2);
        if (str4 != null && str4.length() > 0) {
            linkedHashMapN.put("_story_id", str4);
        }
        if (str5 != null && str5.length() > 0) {
            linkedHashMapN.put("_chap_id", str5);
        }
        if (i2 != -1) {
            linkedHashMapN.put("_chap_order_id", Integer.valueOf(i2));
        }
        if (i3 != -1) {
            linkedHashMapN.put("sub_page_id", Integer.valueOf(i3));
        }
        if (str6 != null && str6.length() > 0) {
            linkedHashMapN.put("son_tab_id", str6);
        }
        if (i4 != -1) {
            linkedHashMapN.put("shelf_id", Integer.valueOf(i4));
        }
        if (i5 != -1) {
            linkedHashMapN.put("feedback_id", Integer.valueOf(i5));
        }
        I("m_custom_event", "negative_feedback_card_click", linkedHashMapN);
    }

    public final void D0(String str, String str2, int i2, String str3, String str4, Integer num, Integer num2, String str5, String str6) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", str3);
        linkedHashMapN.put("_page_name", str2);
        linkedHashMapN.put("_story_id", str4);
        yz0.t(linkedHashMapN, "_chap_id", str5, i2, "_chap_order_id");
        linkedHashMapN.put("t_book_id", str6);
        linkedHashMapN.put("video_type", num);
        linkedHashMapN.put("shelf_id", num2);
        I("m_custom_event", "chap_more", linkedHashMapN);
    }

    public final void E0(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", "player");
        linkedHashMapN.put("_story_id", str2);
        yz0.t(linkedHashMapN, "_chap_id", str3, i2, "_chap_order_id");
        linkedHashMapN.put("t_book_id", str4);
        linkedHashMapN.put("option", str5);
        linkedHashMapN.put("show_option_list", str6);
        linkedHashMapN.put("default_clarity", str7);
        linkedHashMapN.put("player_engine", AppConfig.INSTANCE.getPlayerEngine());
        I("m_custom_event", "video_clarity_click", linkedHashMapN);
    }

    public final void G(String str, String str2, String str3, String str4, boolean z) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str3, "_scene_name", str);
        linkedHashMapN.put("_page_name", str2);
        yz0.t(linkedHashMapN, "type", str4, z ? 1 : 0, "is_send_coupons");
        I("m_custom_event", "system_permission_popup", linkedHashMapN);
    }

    public final void G0(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", str2);
        linkedHashMapN.put("_page_name", str3);
        linkedHashMapN.put("_story_id", str4);
        yz0.t(linkedHashMapN, "_chap_id", str5, i2, "_chap_order_id");
        linkedHashMapN.put("t_book_id", str6);
        linkedHashMapN.put("option", str7);
        I("m_custom_event", "play_speed_click", linkedHashMapN);
    }

    public final void H(boolean z, String str, String str2, String str3, int i2, String str4, String str5) {
        str2.getClass();
        str3.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$playListCollectReport$1(this, z, str, str2, str3, i2, str4, str5, null));
    }

    public final void I(String str, String str2, LinkedHashMap linkedHashMap) {
        str.getClass();
        str2.getClass();
        linkedHashMap.getClass();
        LinkedHashMap<String, Object> linkedHashMapT1 = t1(str, str2, linkedHashMap);
        ReportParams reportParams = new ReportParams();
        reportParams.properties = linkedHashMapT1;
        ((b) this.j.getValue()).getClass();
        b.f(reportParams);
    }

    public final void I0(int i2, String str, String str2, String str3, String str4, String str5) {
        LinkedHashMap linkedHashMapN = v10.n("panel_type", "subtitles", "_action", str);
        linkedHashMapN.put("_story_id", str2);
        yz0.t(linkedHashMapN, "_chap_id", str3, i2, "_chap_order_id");
        linkedHashMapN.put("option", str4);
        linkedHashMapN.put("click_option", str5);
        I("m_custom_event", "player_setting_panel_click", linkedHashMapN);
    }

    public final void K(int i2, int i3, int i4, int i5, int i6, String str, String str2, String str3, String str4, String str5) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", str5);
        linkedHashMapN.put("_story_id", str2);
        yz0.t(linkedHashMapN, "_chap_id", str3, i2, "_chap_order_id");
        linkedHashMapN.put("chap_num", Integer.valueOf(i3));
        linkedHashMapN.put("ad_num", Integer.valueOf(i4));
        linkedHashMapN.put("ad_used", Integer.valueOf(i5));
        linkedHashMapN.put("ad_total", Integer.valueOf(i6));
        linkedHashMapN.put("play_trace_id", str4);
        I("m_custom_event", "ad_unlock_popup", linkedHashMapN);
    }

    public final void K0(int i2, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapP = dv9.p(str, str2, "_story_id", str);
        yz0.t(linkedHashMapP, "_chap_id", str2, i2, "_chap_order_id");
        linkedHashMapP.put("t_book_id", str3);
        I("m_custom_event", "player_tool_show", linkedHashMapP);
    }

    public final void L0(String str, String str2, String str3) {
        str3.getClass();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_action", str);
            linkedHashMap.put("_scene_name", "main_scene");
            linkedHashMap.put("_page_name", str2);
            linkedHashMap.put("_pre_page_name", str3);
            I("m_custom_event", "my_props_stat", linkedHashMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void M0(String str, String str2, String str3, String str4, String str5, Integer num, int i2, int i3) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", str, "_page_name", str2);
        linkedHashMapN.put("_story_id", str4);
        linkedHashMapN.put("_chap_id", str5);
        linkedHashMapN.put("_chap_order_id", num);
        yz0.t(linkedHashMapN, "_action", str3, i2, "type");
        linkedHashMapN.put("screen_play_type", Integer.valueOf(i3));
        I("m_custom_event", "pay_exception_popup", linkedHashMapN);
    }

    public final void N0(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("popup_type", 3);
        linkedHashMap.put("scene", 3);
        linkedHashMap.put("_page_name", this.a);
        linkedHashMap.put("_pre_page_name", this.b);
        linkedHashMap.put("_scene_name", "main_scene");
        I("m_custom_event", "bonus_validity_notification_popup", linkedHashMap);
    }

    public final void O(String str, String str2, String str3, String str4, Integer num, String str5, Integer num2, Integer num3, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$reportChangeCoins$1(this, str, str2, str3, str4, num, str5, num2, num3, str6, str7, str8, str9, str10, str11, str12, null));
    }

    public final void P0(String str, String str2, String str3, String str4, int i2, int i3, String str5) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_scene_name", str4);
        linkedHashMapP.put("_page_name", str5);
        linkedHashMapP.put(RequestParameters.POSITION, str);
        yz0.t(linkedHashMapP, "_story_id", str2, i3, "period_id");
        yz0.t(linkedHashMapP, "rec_reason_name", str3, i2, "item_rank");
        I("m_custom_event", "rec_reason_click", linkedHashMapP);
    }

    public final void Q(String str, String str2, Integer num, Integer num2) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$reportChangePoints$1(this, str, str2, "vc_03", num, num2, "recharge_gift_get", null));
    }

    public final void R(String str, String str2, String str3, String str4, Integer num, int i2, int i3) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", this.a);
        linkedHashMap.put("_element_name", str2);
        linkedHashMap.put("_story_id", str3);
        linkedHashMap.put("_chap_id", str4);
        linkedHashMap.put("_chap_order_id", num);
        linkedHashMap.put("shelf_id", Integer.valueOf(i2));
        linkedHashMap.put("screen_play_type", Integer.valueOf(i3));
        I("m_widget_click", "", linkedHashMap);
    }

    public final void R0(String str, String str2) {
        I("m_custom_event", "red_dot_stat", kotlin.collections.b.g(new Pair("_scene_name", "main_scene"), new Pair("_page_name", str), new Pair("_action", "show"), new Pair(RequestParameters.POSITION, str2)));
    }

    public final void T(String str) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_action", str);
            I("m_custom_event", "coins_history", linkedHashMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void T0(String str, String str2, String str3, String str4) {
        str3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_story_id", str3);
        linkedHashMap.put("user_scene", str4);
        I("m_custom_event", "book_remind_success", linkedHashMap);
    }

    public final void U(String str, String str2) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "discover");
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_story_id", str2);
        I("m_custom_event", "finish_play_feedback_popup", linkedHashMap);
    }

    public final void U0(int i2, String str, String str2, int i3, int i4, int i5, int i6, List list) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("item_rank", Integer.valueOf(i2));
        linkedHashMap.put("show_time", Long.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("item_type", Integer.valueOf(i3));
        linkedHashMap.put("tag_list", list);
        if (str != null) {
            linkedHashMap.put("pic_url", str);
        }
        linkedHashMap.put("shelf_id", Integer.valueOf(i4));
        linkedHashMap.put("shelf_rank", Integer.valueOf(i5));
        linkedHashMap.put("sub_page_id", Integer.valueOf(i6));
        linkedHashMapN.put("item_list", cd1.k(linkedHashMap));
        I("m_custom_event", "page_item_impression", linkedHashMapN);
    }

    public final void V(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_scene_name", "main_scene");
        linkedHashMapP.put("_page_name", "discover");
        linkedHashMapP.put("_action", str);
        linkedHashMapP.put("_story_id", str2);
        linkedHashMapP.put("coupons_story_id", str3);
        linkedHashMapP.put("type", str4);
        I("m_custom_event", "finish_play_feedback_page", linkedHashMapP);
    }

    public final void W0(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("vip_shelf_id", str);
        jSONObject.put("iap_shelf_id", str2);
        LinkedHashMap linkedHashMapO = jl5.o("type", "store_preload");
        linkedHashMapO.put("report", jSONObject.toString());
        I("m_custom_event", "temp_issue_report", linkedHashMapO);
    }

    public final void X(int i2, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("info_type", Integer.valueOf(i2));
        linkedHashMap.put("info_content", str);
        I("m_custom_event", "user_info", linkedHashMap);
    }

    public final void Y(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str4, "_action", str);
        linkedHashMapP.put("_scene_name", "main_scene");
        linkedHashMapP.put("_page_name", "security_binding");
        linkedHashMapP.put("bind_email", str2);
        linkedHashMapP.put("original_email", str3);
        linkedHashMapP.put("appEntry", str4);
        linkedHashMapP.put("_app_account_bindtype", xxa.a.d());
        I("m_custom_event", "security_binding_page_click", linkedHashMapP);
    }

    public final void Y0(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", str4);
        linkedHashMapN.put("_page_name", "story_detail");
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMapN.put("_story_id", str2);
        if (str.equals("book_click")) {
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMapN.put("clicked_story_id", str3);
        }
        I("m_custom_event", "story_season_banner_click", linkedHashMapN);
    }

    public final void Z(String str, String str2) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "email_login");
        linkedHashMap.put("email", str2);
        I("m_custom_event", "login_email_page_click", linkedHashMap);
    }

    public final void Z0(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6) {
        str.getClass();
        str3.getClass();
        str5.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str6 == null) {
            str6 = "main_scene";
        }
        linkedHashMap.put("_scene_name", str6);
        linkedHashMap.put("_page_name", str);
        linkedHashMap.put(RequestParameters.POSITION, str2);
        linkedHashMap.put("_story_id", str3);
        linkedHashMap.put("tag_id", str4);
        linkedHashMap.put("tag_name", str5);
        linkedHashMap.put("item_rank", Integer.valueOf(num.intValue()));
        if (num2 != null) {
            linkedHashMap.put("tag_rank", Integer.valueOf(num2.intValue()));
        }
        I("m_custom_event", "tag_click", linkedHashMap);
    }

    public final void a(Activity activity, int i2) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$appLaunchDeal$1(this, activity, i2, null));
    }

    public final void a0(String str, String str2, int i2, String str3, String str4, Integer num, Integer num2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_pre_page_name", str3);
        if (num != null) {
            linkedHashMap.put("shelf_id", num);
        }
        if (num2 != null) {
            linkedHashMap.put("entry_type", num2);
        }
        linkedHashMap.put("from_type", Integer.valueOf(i2));
        linkedHashMap.put("msg_id", str4);
        I("m_page_enter", "", linkedHashMap);
    }

    public final void b() {
        boolean zB;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AppConfig appConfig = AppConfig.INSTANCE;
        linkedHashMap.put("fcm_push", Integer.valueOf(ji1.b(appConfig.getApplication()) ? 1 : 2));
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                zB = y87.d(appConfig.getApplication()).b();
            } catch (Exception unused) {
                zB = true;
            }
            linkedHashMap.put("intent_push", Integer.valueOf(zB ? 1 : 2));
        }
        v0("m_custom_event", "backstage_heart", linkedHashMap);
    }

    public final void b0(long j, String str, String str2) {
        UserInfoDetail user_info;
        Account account;
        LinkedHashMap linkedHashMapP = dv9.p(str, str2, "_scene_name", str);
        linkedHashMapP.put("_page_name", str2);
        linkedHashMapP.put("_event_duration", Long.valueOf(j));
        l lVar = xxa.a;
        linkedHashMapP.put("vip_status", Integer.valueOf(lVar.x()));
        UserInfo userInfoB = lVar.B();
        linkedHashMapP.put("pay_amount", Integer.valueOf((userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) ? 0 : account.getPay_amount()));
        I("m_page_exit", "", linkedHashMapP);
    }

    public final void b1(String str, String str2, String str3, Integer num, String str4, String str5, String str6) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
        linkedHashMapN.put("_action", str);
        linkedHashMapN.put("_story_id", str2);
        linkedHashMapN.put("_chap_id", str3);
        linkedHashMapN.put("_chap_order_id", num);
        linkedHashMapN.put("t_book_id", str4);
        linkedHashMapN.put("kiss_story_id", str5);
        linkedHashMapN.put("kiss_book_title", str6);
        I("m_custom_event", "reelshort_to_kiss_popup", linkedHashMapN);
    }

    public final void c0(String str, String str2, String str3, String str4, Integer num, Integer num2) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", "for_you");
        linkedHashMapN.put("_pre_page_name", str2);
        linkedHashMapN.put("_story_id", str3);
        linkedHashMapN.put("_chap_id", str4);
        linkedHashMapN.put("_chap_order_id", num);
        linkedHashMapN.put("hide_reason", num2);
        I("m_custom_event", "continue_reading_card_stat", linkedHashMapN);
    }

    public final void c1(String str, String str2, String str3) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_scene_name", str);
        linkedHashMapP.put("_page_name", str2);
        linkedHashMapP.put("toast_info", str3);
        I("m_custom_event", "toast_collect", linkedHashMapP);
    }

    public final void d(String str, String str2, String str3, String str4, String str5) {
        str3.getClass();
        str4.getClass();
        str5.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("click_bindtype", str2);
        linkedHashMap.put("_scene_name", str3);
        linkedHashMap.put("_page_name", str4);
        linkedHashMap.put("user_scene", str5);
        I("m_bindaccount", "binding", linkedHashMap);
    }

    public final void e(Integer num, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_action", str);
        linkedHashMapP.put("_scene_name", str2);
        linkedHashMapP.put("_page_name", str3);
        if (num != null) {
            linkedHashMapP.put("error_type", num);
        }
        I("m_custom_event", "email_guide_popup", linkedHashMapP);
    }

    public final void e0(int i2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str4.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", str2);
        linkedHashMap.put("_page_name", str3);
        linkedHashMap.put("_story_id", str4);
        linkedHashMap.put("_chap_id", str5);
        linkedHashMap.put("_chap_order_id", num);
        yz0.t(linkedHashMap, "rec_reason", str6, i2, "jump_type");
        linkedHashMap.put(RequestParameters.POSITION, str7);
        I("m_custom_event", "rec_reason_click_v2", linkedHashMap);
    }

    public final void f(String str, String str2) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "bind_email");
        linkedHashMap.put("bind_email", str2);
        I("m_custom_event", "bind_email_page_cilck", linkedHashMap);
    }

    public final void f1(String str, String str2, String str3, int i2, String str4, Integer num, Integer num2, int i3, int i4, int i5, String str5, int i6, int i7, Integer num3, Integer num4, int i8, int i9, String str6) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", str6);
        linkedHashMapN.put("_story_id", str2);
        yz0.t(linkedHashMapN, "_chap_id", str3, i2, "_chap_order_id");
        linkedHashMapN.put("t_book_id", str4);
        linkedHashMapN.put("_change_amount", num2);
        linkedHashMapN.put("chap_num", num);
        linkedHashMapN.put("ad_num", Integer.valueOf(i3));
        linkedHashMapN.put("ad_used", Integer.valueOf(i4));
        linkedHashMapN.put("ad_total", Integer.valueOf(i5));
        yz0.t(linkedHashMapN, "play_trace_id", str5, i6, "auto_unlock_status");
        linkedHashMapN.put("ad_status", Integer.valueOf(i7));
        linkedHashMapN.put("entry_target", num3);
        linkedHashMapN.put("pay_mode", num4);
        linkedHashMapN.put("screen_play_type", Integer.valueOf(i8));
        linkedHashMapN.put("page_type", Integer.valueOf(i9));
        if (str.equals("show")) {
            linkedHashMapN.put("remain_amount", Integer.valueOf(xxa.a.y()));
        }
        I("m_custom_event", "unlock_page_click", linkedHashMapN);
    }

    public final void g(String str, String str2, int i2, boolean z, String str3, String str4, String str5, int i3, String str6, String str7, String str8) {
        do3.r(str, str2, str3, str4, str6);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$bookCollect$1(this, z, str3, str4, str, str2, i2, str5, i3, str6, str7, str8, null));
    }

    public final void g0(int i2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$reportForYouToPlayerEvent$1(this, str, str2, str3, i2, str4, str5, str6, str7, num, null));
    }

    public final void h(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        qub.D(str, str2, str6);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ReportManage$bookLike$1(this, z, str3, str4, str, str2, i2, str5, i3, str6, str7, null));
    }

    public final void h0(int i2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("popup_name", str2);
        linkedHashMap.put("_scene_name", str3);
        linkedHashMap.put("_page_name", str4);
        yz0.t(linkedHashMap, "popup_info", str5, i2, "screen_play_type");
        I("m_custom_event", "genral_notification_popup", linkedHashMap);
    }

    public final void i(String str, String str2, String str3, String str4, String str5, String str6) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str3, "_scene_name", str);
        linkedHashMapN.put("_page_name", str2);
        linkedHashMapN.put("_story_id", str5);
        linkedHashMapN.put("user_scene", str4);
        linkedHashMapN.put("type", str6);
        I("m_custom_event", "book_remind", linkedHashMapN);
    }

    public final void i1(boolean z) {
        boolean zB;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("fcm_push", Integer.valueOf(z ? 1 : 2));
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                zB = y87.d(AppConfig.INSTANCE.getApplication()).b();
            } catch (Exception unused) {
                zB = true;
            }
            linkedHashMap.put("intent_push", Integer.valueOf(zB ? 1 : 2));
        }
        I("m_custom_event", "user_preferrence_conf", linkedHashMap);
    }

    public final void j0(int i2, String str) {
        LinkedHashMap linkedHashMapO = jl5.o("_action", str);
        linkedHashMapO.put("response_code", Integer.valueOf(i2));
        I("m_custom_event", "in_app_msg", linkedHashMapO);
    }

    public final void j1(String str, String str2, String str3) {
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_action", str);
            linkedHashMap.put("appEntry", str2);
            l lVar = xxa.a;
            linkedHashMap.put("sub_type", Integer.valueOf(lVar.x()));
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null && (user_info2 = userInfoB.getUser_info()) != null && (account2 = user_info2.getAccount()) != null) {
                linkedHashMap.put("is_auto_renewal", Integer.valueOf(account2.is_vip_renew()));
            }
            linkedHashMap.put("discount_info", str3);
            UserInfo userInfoB2 = lVar.B();
            linkedHashMap.put("pause_status", (userInfoB2 == null || (user_info = userInfoB2.getUser_info()) == null || (account = user_info.getAccount()) == null) ? null : Integer.valueOf(account.getSub_paused_status()));
            I("m_custom_event", "my_vip_page_click", linkedHashMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void k0(Integer num, String str, String str2) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "landing_page");
        linkedHashMapN.put("_story_id", str2);
        linkedHashMapN.put("_action", str);
        linkedHashMapN.put("page_type", num);
        I("m_custom_event", "landing_page_click", linkedHashMapN);
    }

    public final void l0(Integer num, String str, String str2, String str3, String str4) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_page_name", str2);
        if (str3 != null && str3.length() > 0) {
            linkedHashMap.put("delete_list", str3);
        }
        if (num != null) {
            linkedHashMap.put("delete_amount", num);
        }
        if (str4 != null) {
            linkedHashMap.put("tab_name", str4);
        }
        I("m_custom_event", "library_page_click", linkedHashMap);
    }

    public final void l1(String str) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "discover");
        linkedHashMapN.put("_action", str);
        I("m_custom_event", "vpn_banned_popup", linkedHashMapN);
    }

    public final void m(String str, String str2, String str3) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_ret_stat", str);
        linkedHashMap.put("_attribution_channel", "af");
        linkedHashMap.put("_raw_json_info", str2);
        linkedHashMap.put("_err_info", str3);
        v0("m_attribution_event", "", linkedHashMap);
    }

    public final void n(String str, String str2, String str3, String str4, String str5, String str6, int i2, long j, int i3, boolean z) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_dlink_channel", str2);
        linkedHashMapN.put("_dlink_type", str3);
        linkedHashMapN.put("_content_type", "video");
        linkedHashMapN.put("_story_id", str4);
        yz0.t(linkedHashMapN, "_chap_id", str5, i2, "_chap_order_id");
        linkedHashMapN.put("dlink_info", str6);
        linkedHashMapN.put("event_duration", Long.valueOf(j));
        linkedHashMapN.put("unexecuted_reason", Integer.valueOf(i3));
        linkedHashMapN.put("isFirstLaunch", Boolean.valueOf(z));
        v0("m_dlink_event", "", linkedHashMapN);
    }

    public final void n0(long j, String str) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", "signin");
        linkedHashMapN.put("previous_account", String.valueOf(j));
        I("m_custom_event", "login_information_popup", linkedHashMapN);
    }

    public final void o0(String str) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", "setting");
        I("m_custom_event", "logout_popup", linkedHashMapN);
    }

    public final void o1(Integer num, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_play_scene", "_page_name", "for_you");
        linkedHashMapN.put("_story_id", str);
        linkedHashMapN.put("_chap_id", str2);
        linkedHashMapN.put("_chap_order_id", num);
        linkedHashMapN.put("_action", str3);
        I("m_custom_event", "watch_full_drama_popup", linkedHashMapN);
    }

    public final void p() {
        g58 g58Var = bu8.a;
        if (!g58Var.a("user_first_enter_hall", false).booleanValue()) {
            c(PsExtractor.VIDEO_STREAM_MASK, this, "new_user_funnel", "enter_hall", "discover");
            g58Var.g("user_first_enter_hall", true);
        }
        c(PsExtractor.VIDEO_STREAM_MASK, this, "dau_user_funnel", "enter_hall", "discover");
    }

    public final void p0(String str, int i2, int i3, Object obj) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "discover");
        linkedHashMapN.put("shelf_id", Integer.valueOf(i3));
        linkedHashMapN.put("click_type", str);
        if (obj != null) {
            linkedHashMapN.put("module_info", obj);
        }
        linkedHashMapN.put("item_rank", Integer.valueOf(i2));
        I("m_custom_event", "module_click", linkedHashMapN);
    }

    public final void p1(String str, String str2, String str3, String str4, int i2, int i3, String str5, int i4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", str);
        linkedHashMap.put("_page_name", str2);
        linkedHashMap.put("_element_name", str3);
        linkedHashMap.put("_story_id", str4);
        yz0.t(linkedHashMap, "_chap_id", str5, i2, "_chap_order_id");
        linkedHashMap.put("shelf_id", Integer.valueOf(i3));
        linkedHashMap.put("screen_play_type", Integer.valueOf(i4));
        I("m_custom_event", "widget_show", linkedHashMap);
    }

    public final void q(String str, String str2, String str3, String str4, String str5) {
        str3.getClass();
        s(this, str, str2, str3, str4, str5, 0, 0, "", "", null, 512);
    }

    public final void r0(String str, String str2, String str3, int i2, int i3, String str4, String str5, String str6, String str7) {
        str7.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", str5.equals("player_exit") ? "chap_play_scene" : "main_scene");
        linkedHashMap.put("_page_name", str4);
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_story_id", str2);
        if (str2 == null || str2.length() == 0) {
            str3 = "universal_movie_ticket";
        }
        yz0.t(linkedHashMap, "prop_name", str3, i2, "prop_time");
        linkedHashMap.put("_change_amount", Integer.valueOf(i3));
        linkedHashMap.put("user_scene", str5);
        linkedHashMap.put("get_scene", str6);
        linkedHashMap.put("type", str7);
        I("m_custom_event", "movie_ticket_popup", linkedHashMap);
    }

    public final void r1(ds5 ds5Var, LinkedHashMap linkedHashMap, String str) {
        if (ds5Var == null) {
            I("m_custom_event", str, linkedHashMap);
        } else {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.a(new ReportManage$reportWithResumed$1(ds5Var, this, "m_custom_event", str, linkedHashMap, null));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    public final void s1(String str) {
        String str2;
        str.getClass();
        this.b = this.a;
        this.a = str;
        switch (this.a) {
            case "player":
                str2 = "chap_play_scene";
                break;
            case "for_you":
                str2 = "main_play_scene";
                break;
            case "comic_reader":
            case "novel_reader":
                str2 = "chap_play_scene";
                break;
            default:
                str2 = "main_scene";
                break;
        }
        this.c = str2;
    }

    public final void t0(String str, String str2, int i2, int i3, String str3, String str4, boolean z, String str5, String str6) {
        LinkedHashMap linkedHashMapP = dv9.p(str2, str4, "_scene_name", "main_scene");
        linkedHashMapP.put("_page_name", "props_management");
        linkedHashMapP.put("_action", str);
        yz0.t(linkedHashMapP, "_story_id", str2, i2, "order");
        yz0.t(linkedHashMapP, "prop_name", str5, i3, "amount");
        linkedHashMapP.put(NotificationCompat.CATEGORY_STATUS, str3);
        yz0.t(linkedHashMapP, "coupons_time", str4, z ? 1 : 0, "has_trailer");
        linkedHashMapP.put("enter_page", str6);
        I("m_custom_event", "my_coupons_list", linkedHashMapP);
    }

    public final LinkedHashMap t1(String str, String str2, LinkedHashMap linkedHashMap) {
        str.getClass();
        str2.getClass();
        linkedHashMap.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(TrackingParamKeys.APP_ID, AppConstants.APPID);
        Lazy lazy = gx.a;
        Application application = AppConfig.INSTANCE.getApplication();
        application.getClass();
        String packageName = application.getPackageName();
        packageName.getClass();
        linkedHashMap2.put(TrackingParamKeys.PACKAGE_NAME, packageName);
        linkedHashMap2.put(TrackingParamKeys.APP_CHANNEL_ID, AppConstants.CHANNEL_ID);
        linkedHashMap2.put(TrackingParamKeys.APP_VERSION, gx.f());
        linkedHashMap2.put(TrackingParamKeys.APP_GAME_VERSION, "");
        linkedHashMap2.put(TrackingParamKeys.APP_RES_VERSION, "");
        linkedHashMap2.put(TrackingParamKeys.APP_INSTALL_ID, this.k);
        linkedHashMap2.put(TrackingParamKeys.APP_ACTIVATE_ID, this.l);
        linkedHashMap2.put(TrackingParamKeys.DEVICE_ID, gx.g());
        l lVar = xxa.a;
        String strI = lVar.i();
        linkedHashMap2.put(TrackingParamKeys.AD_ID, strI != null ? strI : "");
        linkedHashMap2.put(TrackingParamKeys.OS_TYPE, "android");
        linkedHashMap2.put(TrackingParamKeys.OS_VERSION, Build.VERSION.RELEASE);
        linkedHashMap2.put(TrackingParamKeys.OS_TIMEZONE_OFFSET, ji1.q());
        linkedHashMap2.put(TrackingParamKeys.OS_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
        linkedHashMap2.put(TrackingParamKeys.APP_USER_ID, lVar.A());
        linkedHashMap2.put(TrackingParamKeys.APP_LANG, r32.s());
        linkedHashMap2.put("_event_name", str);
        linkedHashMap2.put(TrackingParamKeys.SUB_EVENT_NAME, str2);
        linkedHashMap2.put(TrackingParamKeys.UNIQUE_EVENT_ID, ji1.e());
        linkedHashMap2.put(TrackingParamKeys.DEVICE_NETWORK_TYPE, Integer.valueOf(r32.v()));
        if (!linkedHashMap.containsKey(TrackingParamKeys.FRONT_BACK_TYPE)) {
            linkedHashMap.put(TrackingParamKeys.FRONT_BACK_TYPE, Integer.valueOf(os6.a.h() ? 1 : 2));
        }
        if (!linkedHashMap.containsKey(TrackingParamKeys.APP_PROCESS_ID)) {
            linkedHashMap.put(TrackingParamKeys.APP_PROCESS_ID, Integer.valueOf(Process.myPid()));
        }
        linkedHashMap2.put(TrackingParamKeys.PROPERTIES, linkedHashMap);
        return linkedHashMap2;
    }

    public final void u(String str, String str2, String str3, String str4, int i2, int i3, String str5) {
        str4.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", "click");
        linkedHashMap.put("msg_id", str);
        linkedHashMap.put("msg_info", str2);
        linkedHashMap.put("msg_ui_style", str3);
        yz0.t(linkedHashMap, "msg_channel", str4, i2, "is_fcm");
        yz0.t(linkedHashMap, "analytics_label", str5, i3, "button_clicked");
        v0("m_custom_event", "intent_stat", linkedHashMap);
    }

    public final void u0(int i2, int i3, int i4, String str, String str2) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        yz0.t(linkedHashMapN, "_page_name", "props_management", i2, "order");
        yz0.t(linkedHashMapN, "prop_name", str2, i3, "amount");
        linkedHashMapN.put("interactive_card_time", Integer.valueOf(i4));
        I("m_custom_event", "redemption_list", linkedHashMapN);
    }

    public final ix1 v() {
        return this.f2314i;
    }

    public final void v0(String str, String str2, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        str2.getClass();
        LinkedHashMap<String, Object> linkedHashMapT1 = t1(str, str2, linkedHashMap);
        ReportParams reportParams = new ReportParams();
        reportParams.level = 1;
        reportParams.properties = linkedHashMapT1;
        ((b) this.j.getValue()).getClass();
        b.f(reportParams);
    }

    public final void v1(String str) {
        g58 g58Var = bu8.a;
        if (!g58Var.a("user_first_signup", false).booleanValue()) {
            c(PsExtractor.VIDEO_STREAM_MASK, this, "new_user_funnel", "user_signup", str);
            g58Var.g("user_first_signup", true);
        }
        c(PsExtractor.VIDEO_STREAM_MASK, this, "dau_user_funnel", "user_signup", str);
    }

    public final void w0(String str, String str2, List list, String str3, Integer num, String str4, int i2) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", str, "_page_name", str2);
        linkedHashMapN.put("pay_channel", 1000);
        linkedHashMapN.put("item_list", list);
        linkedHashMapN.put(RequestParameters.POSITION, str3);
        linkedHashMapN.put("pay_mode", num);
        yz0.t(linkedHashMapN, "_order_src", str4, i2, "ui_style");
        I("m_custom_event", "page_item_impression", linkedHashMapN);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    public final void x(Integer num, String str, String str2, String str3, String str4) {
        String str5;
        LinkedHashMap linkedHashMap;
        UserInfoDetail user_info;
        UserInfoDetail user_info2;
        switch (this.a) {
            case "player":
                str5 = "chap_play_scene";
                break;
            case "for_you":
                str5 = "main_play_scene";
                break;
            case "comic_reader":
            case "PIP":
            case "novel_reader":
                str5 = "chap_play_scene";
                break;
            default:
                str5 = "main_scene";
                break;
        }
        int ad_mode = 0;
        if (Intrinsics.b(this.a, "for_you")) {
            linkedHashMap = new LinkedHashMap();
            l lVar = xxa.a;
            linkedHashMap.put("_app_account_bindtype", lVar.d());
            linkedHashMap.put("_scene_name", str5);
            linkedHashMap.put("_page_name", this.a);
            linkedHashMap.put("_story_id", this.d);
            linkedHashMap.put("_chap_id", this.f);
            linkedHashMap.put("_chap_order_id", num);
            linkedHashMap.put("t_book_id", this.e);
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null && (user_info2 = userInfoB.getUser_info()) != null) {
                ad_mode = user_info2.getAd_mode();
            }
            linkedHashMap.put("ad_mode", Integer.valueOf(ad_mode));
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            l lVar2 = xxa.a;
            linkedHashMap2.put("_app_account_bindtype", lVar2.d());
            linkedHashMap2.put("_scene_name", str5);
            linkedHashMap2.put("_page_name", this.a);
            linkedHashMap2.put("_story_id", str);
            linkedHashMap2.put("_chap_id", str2);
            linkedHashMap2.put("_chap_order_id", num);
            linkedHashMap2.put("t_book_id", str3);
            if (str4 != null) {
                linkedHashMap2.put("clip_id", str4);
            }
            UserInfo userInfoB2 = lVar2.B();
            if (userInfoB2 != null && (user_info = userInfoB2.getUser_info()) != null) {
                ad_mode = user_info.getAd_mode();
            }
            linkedHashMap2.put("ad_mode", Integer.valueOf(ad_mode));
            linkedHashMap = linkedHashMap2;
        }
        I("m_app_heart", "", linkedHashMap);
    }

    public final boolean z(String str) {
        if (str.equals(this.a)) {
            return false;
        }
        return TextUtils.equals("for_you", this.a) || TextUtils.equals("discover", this.a) || TextUtils.equals("earn_rewards", this.a) || TextUtils.equals("profile_main", this.a) || TextUtils.equals("library_main", this.a);
    }

    public final void z0(int i2, int i3, String str, String str2, String str3) {
        str3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_story_id", str2);
        linkedHashMap.put("_chap_order_id", Integer.valueOf(i2));
        linkedHashMap.put("session_id", str3);
        linkedHashMap.put(RequestParameters.POSITION, Integer.valueOf(i3));
        I("m_custom_event", "PIP_suspended_window", linkedHashMap);
    }
}
