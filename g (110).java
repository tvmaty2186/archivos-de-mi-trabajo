package com.newleaf.app.android.victor.util;

import android.os.SystemClock;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.cd1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.g58;
import defpackage.jl5;
import defpackage.js1;
import defpackage.qc4;
import defpackage.r32;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static g58 b;
    public static g58 c;
    public static String e;
    public static final g a = new g();
    public static final AtomicReference d = new AtomicReference(null);

    public static String A() {
        return do3.j("get_splash_screen_config_", xxa.a.A(), "_", r32.s());
    }

    public static boolean B() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("thread_shrinking", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static int C(String str, String str2) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.b(0, dv9.k(str, "_", str2, "_play_exit_recommend_time_by_day")).intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static int D(String str) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.b(0, str.concat("_jump_to_earn_reward")).intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static Object E(Object obj, String str) {
        str.getClass();
        if (obj instanceof String) {
            g58 g58Var = b;
            if (g58Var != null) {
                return g58Var.f(str, (String) obj);
            }
            Intrinsics.h("preferences");
            throw null;
        }
        if (obj instanceof Boolean) {
            g58 g58Var2 = b;
            if (g58Var2 != null) {
                return g58Var2.a(str, ((Boolean) obj).booleanValue());
            }
            Intrinsics.h("preferences");
            throw null;
        }
        if (obj instanceof Long) {
            g58 g58Var3 = b;
            if (g58Var3 != null) {
                return g58Var3.d(((Number) obj).longValue(), str);
            }
            Intrinsics.h("preferences");
            throw null;
        }
        if (obj instanceof Integer) {
            g58 g58Var4 = b;
            if (g58Var4 != null) {
                return g58Var4.b(((Number) obj).intValue(), str);
            }
            Intrinsics.h("preferences");
            throw null;
        }
        if (!(obj instanceof Float)) {
            return obj;
        }
        g58 g58Var5 = b;
        if (g58Var5 != null) {
            return Float.valueOf(g58Var5.c().d(str, ((Number) obj).floatValue()));
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static g58 F() {
        if (c == null) {
            c = new g58("Victor_mkv", 0);
        }
        g58 g58Var = c;
        if (g58Var != null) {
            return g58Var;
        }
        Intrinsics.h("victorPreferences");
        throw null;
    }

    public static int G(String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.b(0, dv9.k(str, SubSlotAdStatusManager.SPLIT_S, xxa.a.A(), "#vip_limit_discount_float_close_count")).intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean H() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("enter_foryou_page", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean I() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("interact_play_guide_options_free", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean J() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("interact_play_guide_options_paid", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean K() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.a("has_show_vip_expired_toast" + xxa.a.A(), false).booleanValue();
    }

    public static boolean L() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var.a("vip_new_benefits_guide_dialog_show", false).booleanValue()) {
            return true;
        }
        g58 g58Var2 = b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        String strA = xxa.a.A();
        StringBuilder sb = new StringBuilder("vip_new_benefits_guide_dialog_show");
        sb.append(strA);
        return g58Var2.a(sb.toString(), false).booleanValue();
    }

    public static boolean M() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("continue_email", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean N() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("continue_facebook", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean O() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("continue_google", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean P() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("continue_phone", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean Q() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("continue_tiktok", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean R() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("first_launch", true).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean S() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
        int iIntValue = g58Var.b(-1, "user_switch_pip_key_" + lVar.z()).intValue();
        if (iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        UserInfo userInfoB = lVar.B();
        if (userInfoB != null) {
            return userInfoB.getPip_default_status_switch();
        }
        return false;
    }

    public static boolean T() {
        return b != null;
    }

    public static boolean U(SharedPUtil$SerialBookFollowGuideScene sharedPUtil$SerialBookFollowGuideScene) {
        sharedPUtil$SerialBookFollowGuideScene.getClass();
        String strW = w(sharedPUtil$SerialBookFollowGuideScene);
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a(strW, false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static void V() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
        int iIntValue = g58Var.b(0, "user_high_quality_look_expired_" + lVar.A()).intValue();
        int i2 = Calendar.getInstance().get(6);
        if (i2 != iIntValue || lVar.p0()) {
            g58 g58Var2 = b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var2.h(i2, "user_high_quality_look_expired_" + lVar.A());
            q0(0);
        }
        if (i2 != iIntValue) {
            j0(0);
        }
    }

    public static boolean W(Integer num) {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        long jLongValue = g58Var.d(0L, "picture_in_picture_permissions_date_" + xxa.a.A()).longValue();
        if (jLongValue == 0) {
            return true;
        }
        if (num == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jLongValue));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(System.currentTimeMillis()));
        return calendar2.get(6) - calendar.get(6) >= num.intValue();
    }

    public static void X(Object obj, String str) {
        str.getClass();
        if (obj instanceof String) {
            g58 g58Var = b;
            if (g58Var != null) {
                g58Var.j(str, (String) obj);
                return;
            } else {
                Intrinsics.h("preferences");
                throw null;
            }
        }
        if (obj instanceof Boolean) {
            g58 g58Var2 = b;
            if (g58Var2 != null) {
                g58Var2.g(str, ((Boolean) obj).booleanValue());
                return;
            } else {
                Intrinsics.h("preferences");
                throw null;
            }
        }
        if (obj instanceof Long) {
            g58 g58Var3 = b;
            if (g58Var3 != null) {
                g58Var3.i(((Number) obj).longValue(), str);
                return;
            } else {
                Intrinsics.h("preferences");
                throw null;
            }
        }
        if (obj instanceof Integer) {
            g58 g58Var4 = b;
            if (g58Var4 != null) {
                g58Var4.h(((Number) obj).intValue(), str);
                return;
            } else {
                Intrinsics.h("preferences");
                throw null;
            }
        }
        if (obj instanceof Float) {
            g58 g58Var5 = b;
            if (g58Var5 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var5.c().k(str, ((Number) obj).floatValue());
        }
    }

    public static void Y() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.i(System.currentTimeMillis(), jl5.h("exit_play_timestamp_record_", xxa.a.A()));
    }

    public static void Z(String str, List list) {
        str.getClass();
        list.getClass();
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.j(do3.j("interact_archive_", xxa.a.A(), "_", str), CollectionsKt.U(list, ",", null, null, null, 62));
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static void a() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.c().t(jl5.h("push_request_time__", xxa.a.A()));
    }

    public static void a0(long j, String str) {
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.i(j, js1.i(xxa.a.A(), SubSlotAdStatusManager.SPLIT_S, str));
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static int b() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.b(0, xxa.a.A() + "#bind_dialog_popup_daily_count").intValue();
    }

    public static void b0(HashMap map) {
        String strEncryptSrc;
        if (map == null || map.isEmpty()) {
            g58 g58Var = b;
            if (g58Var != null) {
                g58Var.c().t("login_request_data");
                return;
            } else {
                Intrinsics.h("preferences");
                throw null;
            }
        }
        try {
            strEncryptSrc = SBUtil.encryptSrc(qc4.a.toJson(map), SBUtil.PRIVATE_KEY_OLD_VERSION);
        } catch (Exception e2) {
            e2.printStackTrace();
            strEncryptSrc = "";
        }
        if (strEncryptSrc == null || strEncryptSrc.length() == 0) {
            return;
        }
        g58 g58Var2 = b;
        if (g58Var2 != null) {
            g58Var2.j("login_request_data", strEncryptSrc);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static long c() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.d(0L, xxa.a.A() + "#bind_dialog_popup_last_show_time").longValue();
    }

    public static int c0() {
        int iR = r() + 1;
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.h(iR, "user_payment_total_count_" + xxa.a.A());
        return iR;
    }

    public static int d() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.b(0, xxa.a.A() + "#bind_dialog_popup_total_count").intValue();
    }

    public static void d0(int i2) {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.h(i2, xxa.a.A() + "player_select_resolution_mode");
    }

    public static String e() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.f("earn_reward_manual_close_float_time_record_" + xxa.a.A(), "");
    }

    public static void e0() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.g("app_rate_show_to_gp_" + xxa.a.A(), true);
    }

    public static int f() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(6) + (calendar.get(1) * 1000);
    }

    public static int f0() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
        int iIntValue = g58Var.b(0, "user_see_out_total_count_" + lVar.A()).intValue() + 1;
        g58 g58Var2 = b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var2.h(iIntValue, "user_see_out_total_count_" + lVar.A());
        return iIntValue;
    }

    public static int g(String str) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.b(0, dv9.k(str, SubSlotAdStatusManager.SPLIT_S, xxa.a.A(), "#discover_h5_floating_manual_close_count")).intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static void g0(UserInfo userInfo) {
        if (userInfo != null) {
            Lazy lazy = c.a;
            c.c(null, null, null, new SharedPUtil$saveUserInfo$1$1(userInfo, null));
        }
    }

    public static long h() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.d(0L, "enter_earn_reward_timestamp_record_" + xxa.a.A()).longValue();
    }

    public static void h0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.g("has_cancel_collect_book" + xxa.a.A() + str, true);
    }

    public static long i() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.d(0L, "exit_play_timestamp_record_" + xxa.a.A()).longValue();
    }

    public static void i0(int i2) {
        String strI = do3.i(xxa.a.A(), "#user_coins_experience_dialog_counts");
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.h(i2, strI);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static boolean j() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.a(xxa.a.A() + "#foryou_new_book_play_sound_switch", false).booleanValue();
    }

    public static void j0(int i2) {
        String strI = do3.i(xxa.a.A(), "#user_coins_experience_look_enable");
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.h(i2, strI);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static int k() {
        String strI = do3.i(xxa.a.A(), "#user_high_quality_look");
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.b(0, strI).intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static void k0() {
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.g("continue_email", true);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static List l(String str) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        String strF = g58Var.f(do3.j("interact_archive_", xxa.a.A(), "_", str), "");
        if (strF.length() == 0) {
            return new ArrayList();
        }
        return StringsKt.M(strF, ",", false) ? StringsKt__StringsKt.split$default(strF, new String[]{","}, false, 0, 6, null) : cd1.k(strF);
    }

    public static void l0() {
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.g("continue_facebook", true);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static int m() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.b(0, "last_login_channel").intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static void m0() {
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.g("continue_google", true);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static boolean n() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.a("show_for_you_new_channel_red_point", true).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static void n0() {
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.g("continue_tiktok", true);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static boolean o() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.a(xxa.a.A() + "#earn_reward_new_user_has_enter_player", false).booleanValue();
    }

    public static void o0(int i2, String str) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.j("email_code_valid_time_record", str + SubSlotAdStatusManager.SPLIT_S + i2 + SubSlotAdStatusManager.SPLIT_S + SystemClock.elapsedRealtime());
    }

    public static Pair p() {
        int iF = f();
        try {
            g58 g58Var = b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            String strF = g58Var.f("novel_exit_recommend_dialog_show_record", "");
            if (strF.length() == 0) {
                return new Pair(Integer.valueOf(iF), 0);
            }
            if (!StringsKt.M(strF, SubSlotAdStatusManager.SPLIT_S, false)) {
                return new Pair(Integer.valueOf(iF), 0);
            }
            List listSplit$default = StringsKt__StringsKt.split$default(strF, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            if (listSplit$default.size() != 2) {
                return new Pair(Integer.valueOf(iF), 0);
            }
            Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(0));
            int iIntValue = intOrNull != null ? intOrNull.intValue() : iF;
            Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default.get(1));
            return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 0));
        } catch (Exception e2) {
            e2.printStackTrace();
            return new Pair(Integer.valueOf(iF), 0);
        }
    }

    public static void p0() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.i(System.currentTimeMillis(), jl5.h("picture_in_picture_permissions_date_", xxa.a.A()));
    }

    public static Pair q() {
        String strI = do3.i(xxa.a.A(), "_opening_anim_shown_by_day");
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        String strF = g58Var.f(strI, "");
        if (strF.length() == 0 || !StringsKt.M(strF, SubSlotAdStatusManager.SPLIT_S, false)) {
            return new Pair(0, EmptyList.INSTANCE);
        }
        List listSplit$default = StringsKt__StringsKt.split$default(strF, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
        if (listSplit$default.size() < 2) {
            return new Pair(0, EmptyList.INSTANCE);
        }
        if (!Intrinsics.b(listSplit$default.get(0), String.valueOf(f()))) {
            return new Pair(0, EmptyList.INSTANCE);
        }
        Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1));
        return new Pair(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0), (listSplit$default.size() < 3 || ((CharSequence) listSplit$default.get(2)).length() <= 0) ? EmptyList.INSTANCE : StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(2), new String[]{","}, false, 0, 6, null));
    }

    public static void q0(int i2) {
        String strI = do3.i(xxa.a.A(), "#user_high_quality_look");
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.h(i2, strI);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static int r() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.b(0, "user_payment_total_count_" + xxa.a.A()).intValue();
    }

    public static void r0(int i2) {
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.h(i2, "last_login_channel");
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static int s() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.b(0, xxa.a.A() + "player_select_resolution_mode").intValue();
    }

    public static void s0(boolean z) {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.g("has_show_vip_expired_toast" + xxa.a.A(), z);
    }

    public static int t() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.b(0, "app_rate_show_count_" + xxa.a.A()).intValue();
    }

    public static void t0(String str) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.j(A(), str);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static long u() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.d(0L, "app_rate_show_time_stamp_" + xxa.a.A()).longValue();
    }

    public static void u0(int i2, String str) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.h(i2, str.concat("_jump_to_earn_reward"));
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static boolean v() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        return g58Var.a("app_rate_show_to_gp_" + xxa.a.A(), false).booleanValue();
    }

    public static void v0(int i2) {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.h(i2, "uac_free_applied_state_" + xxa.a.A());
    }

    public static String w(SharedPUtil$SerialBookFollowGuideScene sharedPUtil$SerialBookFollowGuideScene) {
        return js1.i(xxa.a.A(), "#serial_book_follow_guide_show#", sharedPUtil$SerialBookFollowGuideScene.getValue());
    }

    public static void w0() {
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.g("user_protocol", false);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static String x(String str) {
        StringBuilder sbO = dv9.o("s_count_", xxa.a.A(), "_", r32.s(), "_");
        sbO.append(str);
        return sbO.toString();
    }

    public static void x0(String str) {
        str.getClass();
        g58 g58Var = b;
        if (g58Var != null) {
            g58Var.j("vip_click_guide_show_time_daily", str);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public static String y(String str) {
        StringBuilder sbO = dv9.o("s_date_", xxa.a.A(), "_", r32.s(), "_");
        sbO.append(str);
        return sbO.toString();
    }

    public static boolean y0() {
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        boolean zBooleanValue = g58Var.a("collect_guide", true).booleanValue();
        if (!zBooleanValue) {
            return zBooleanValue;
        }
        g58 g58Var2 = b;
        if (g58Var2 != null) {
            g58Var2.g("collect_guide", false);
            return zBooleanValue;
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static String z() {
        g58 g58Var = b;
        if (g58Var != null) {
            return g58Var.f(A(), "");
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public final synchronized boolean z0(SharedPUtil$SerialBookFollowGuideScene sharedPUtil$SerialBookFollowGuideScene) {
        String strW = w(sharedPUtil$SerialBookFollowGuideScene);
        g58 g58Var = b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var.a(strW, false).booleanValue()) {
            return false;
        }
        g58 g58Var2 = b;
        if (g58Var2 != null) {
            g58Var2.g(strW, true);
            return true;
        }
        Intrinsics.h("preferences");
        throw null;
    }
}
