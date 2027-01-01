package com.newleaf.app.android.victor.manager;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.AppRateConfig;
import com.newleaf.app.android.victor.bean.AppRateLocalInfo;
import com.newleaf.app.android.victor.bean.DeepLinkConfig;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.SysConfigInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.a5a;
import defpackage.b46;
import defpackage.bh7;
import defpackage.g58;
import defpackage.ij6;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.q21;
import defpackage.qc4;
import defpackage.rv;
import defpackage.rz6;
import defpackage.sa2;
import defpackage.xxa;
import defpackage.yj9;
import defpackage.yzb;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final k k = a5a.a;
    public volatile SysConfigInfo b;
    public volatile UserSysConfigInfo c;
    public long d;
    public volatile OtpPhoneLoginConfig j;
    public final String a = k.class.getSimpleName();
    public final Object e = new Object();
    public final Object f = new Object();
    public volatile int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile int f2143h = -2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2144i = new Object();

    public static boolean a() {
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var != null) {
            return g58Var.a("dynamic_domain_switch", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static List f() {
        List listB;
        AtomicReference atomicReference = com.newleaf.app.android.victor.util.g.d;
        List list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        String strE = g58Var.e("network_monitor_urls");
        if (StringsKt.V(strE)) {
            listB = rz6.b();
        } else {
            try {
                List list2 = (List) qc4.a.fromJson(strE, new yj9().getType());
                if (list2 == null || (listB = CollectionsKt.q0(list2)) == null) {
                    listB = rz6.b();
                }
            } catch (Throwable unused) {
                listB = rz6.b();
            }
        }
        ij6.z(atomicReference, listB);
        List list3 = (List) atomicReference.get();
        return list3 == null ? listB : list3;
    }

    public static PayWays g(k kVar) {
        UserSysConfigInfo userSysConfigInfoT = kVar.t();
        return yzb.G(userSysConfigInfoT != null ? userSysConfigInfoT.getApp_pay_ways() : null, null);
    }

    public static boolean k() {
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var != null) {
            return g58Var.a("boot_applovin_switch", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static boolean y() {
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var != null) {
            return g58Var.a("vpn_switch", false).booleanValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public final void b(Integer num, String str) {
        int i2 = (num != null && num.intValue() == 1) ? 1 : 0;
        if (num != null && num.intValue() != 0 && num.intValue() != 1) {
            rv.C(this.a, "cacheUacFreeState illegal value=" + num + " source=" + str);
        }
        synchronized (this.f2144i) {
            try {
                this.g = i2;
                if (str.equals("userLogin") && s() == -1) {
                    this.f2143h = i2;
                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                    com.newleaf.app.android.victor.util.g.v0(i2);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        if (this.d == 0) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var != null) {
                this.d = g58Var.d(0L, "system_config_update_time").longValue();
                return;
            } else {
                Intrinsics.h("preferences");
                throw null;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
        g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (jCurrentTimeMillis - g58Var2.d(0L, "system_config_update_time").longValue() > 43200000) {
            rv.C("SysConfigManager", "checkUpdateSystemConfig true");
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, "api/video/sys/getSysCfg", null, new SysConfigManager$checkUpdateSystemConfig$1(null));
        }
    }

    public final String d() {
        if (!TextUtils.isEmpty(r().getAdult_remain_text())) {
            String adult_remain_text = r().getAdult_remain_text();
            return adult_remain_text == null ? "" : adult_remain_text;
        }
        String strO = ji1.o(R.string.adult_remind_text);
        strO.getClass();
        return strO;
    }

    public final ArrayList e() {
        ArrayList<String> all_product = r().getAll_product();
        if (all_product != null) {
            return all_product;
        }
        return null;
    }

    public final ArrayList h() {
        return r().getSubscribe_product();
    }

    public final String i() {
        return r().getThird_pay_web_url();
    }

    public final String j() {
        if (!TextUtils.isEmpty(r().getAdult_remain_text())) {
            String scary_pop_text = r().getScary_pop_text();
            return scary_pop_text == null ? "" : scary_pop_text;
        }
        String strO = ji1.o(R.string.adult_remind_text);
        strO.getClass();
        return strO;
    }

    public final boolean l() {
        Boolean email_bind_old_switch = r().getEmail_bind_old_switch();
        if (email_bind_old_switch != null) {
            return email_bind_old_switch.booleanValue();
        }
        return false;
    }

    public final boolean m() {
        String phone_dial_code;
        OtpPhoneLoginConfig otpPhoneLoginConfig = this.j;
        return (otpPhoneLoginConfig == null || (phone_dial_code = otpPhoneLoginConfig.getPhone_dial_code()) == null || StringsKt.V(phone_dial_code) || otpPhoneLoginConfig.getNumberRegex() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    public final boolean n(int i2) {
        AppRateConfig gradePop;
        AppRateLocalInfo appRateLocalInfo;
        AppRateLocalInfo appRateLocalInfo2;
        UserSysConfigInfo userSysConfigInfoT = t();
        if (userSysConfigInfoT != null && (gradePop = userSysConfigInfoT.getGradePop()) != null) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            int iT = com.newleaf.app.android.victor.util.g.t();
            boolean zV = com.newleaf.app.android.victor.util.g.v();
            ArrayList<AppRateLocalInfo> sceneList = gradePop.getSceneList();
            Boolean boolValueOf = null;
            if (sceneList != null) {
                int size = sceneList.size();
                int i3 = 0;
                do {
                    if (i3 >= size) {
                        appRateLocalInfo2 = null;
                        break;
                    }
                    appRateLocalInfo2 = sceneList.get(i3);
                    i3++;
                } while (appRateLocalInfo2.getSceneType() != 3);
                appRateLocalInfo = appRateLocalInfo2;
            } else {
                appRateLocalInfo = null;
            }
            if (appRateLocalInfo != null) {
                if (i2 == appRateLocalInfo.getPreNum()) {
                    g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.h(0, "user_payment_total_count_" + xxa.a.A());
                }
                boolean z = true;
                if (gradePop.getFreqType() != 1) {
                    com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
                    long jU = com.newleaf.app.android.victor.util.g.u();
                    boolean z2 = ((int) jU) == 0 || ((int) (((double) (System.currentTimeMillis() - jU)) / 1000.0d)) > gradePop.getIntervalMin();
                    if (iT >= gradePop.getLimitTimes() || i2 < appRateLocalInfo.getPreNum() || !z2 || zV) {
                        z = false;
                    }
                } else if (iT > 0 || i2 < appRateLocalInfo.getPreNum() || zV) {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    public final boolean o(int i2) {
        AppRateConfig gradePop;
        AppRateLocalInfo appRateLocalInfo;
        AppRateLocalInfo appRateLocalInfo2;
        UserSysConfigInfo userSysConfigInfoT = t();
        if (userSysConfigInfoT != null && (gradePop = userSysConfigInfoT.getGradePop()) != null) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            int iT = com.newleaf.app.android.victor.util.g.t();
            boolean zV = com.newleaf.app.android.victor.util.g.v();
            ArrayList<AppRateLocalInfo> sceneList = gradePop.getSceneList();
            Boolean boolValueOf = null;
            if (sceneList != null) {
                int size = sceneList.size();
                int i3 = 0;
                do {
                    if (i3 >= size) {
                        appRateLocalInfo2 = null;
                        break;
                    }
                    appRateLocalInfo2 = sceneList.get(i3);
                    i3++;
                } while (appRateLocalInfo2.getSceneType() != 4);
                appRateLocalInfo = appRateLocalInfo2;
            } else {
                appRateLocalInfo = null;
            }
            if (appRateLocalInfo != null) {
                boolean z = true;
                if (gradePop.getFreqType() != 1) {
                    com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
                    long jU = com.newleaf.app.android.victor.util.g.u();
                    boolean z2 = ((int) jU) == 0 || ((int) (((double) (System.currentTimeMillis() - jU)) / 1000.0d)) > gradePop.getIntervalMin();
                    if (iT >= gradePop.getLimitTimes() || i2 != appRateLocalInfo.getPreNum() || !z2 || zV) {
                        z = false;
                    }
                } else if (iT > 0 || i2 != appRateLocalInfo.getPreNum() || zV) {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    public final boolean p(int i2) {
        AppRateConfig gradePop;
        AppRateLocalInfo appRateLocalInfo;
        AppRateLocalInfo appRateLocalInfo2;
        UserSysConfigInfo userSysConfigInfoT = t();
        if (userSysConfigInfoT != null && (gradePop = userSysConfigInfoT.getGradePop()) != null) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            int iT = com.newleaf.app.android.victor.util.g.t();
            boolean zV = com.newleaf.app.android.victor.util.g.v();
            ArrayList<AppRateLocalInfo> sceneList = gradePop.getSceneList();
            Boolean boolValueOf = null;
            if (sceneList != null) {
                int size = sceneList.size();
                int i3 = 0;
                do {
                    if (i3 >= size) {
                        appRateLocalInfo2 = null;
                        break;
                    }
                    appRateLocalInfo2 = sceneList.get(i3);
                    i3++;
                } while (appRateLocalInfo2.getSceneType() != 2);
                appRateLocalInfo = appRateLocalInfo2;
            } else {
                appRateLocalInfo = null;
            }
            if (appRateLocalInfo != null) {
                if (i2 == appRateLocalInfo.getPreNum()) {
                    g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.h(0, "user_see_out_total_count_" + xxa.a.A());
                }
                boolean z = true;
                if (gradePop.getFreqType() != 1) {
                    com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
                    long jU = com.newleaf.app.android.victor.util.g.u();
                    boolean z2 = ((int) jU) == 0 || ((int) (((double) (System.currentTimeMillis() - jU)) / 1000.0d)) > gradePop.getIntervalMin();
                    if (iT >= gradePop.getLimitTimes() || i2 < appRateLocalInfo.getPreNum() || !z2 || zV) {
                        z = false;
                    }
                } else if (iT > 0 || i2 < appRateLocalInfo.getPreNum() || zV) {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    public final boolean q() {
        int iS;
        int i2 = this.f2143h;
        if (i2 == -2) {
            synchronized (this.f2144i) {
                iS = s();
            }
            i2 = iS;
        }
        return i2 == 1;
    }

    public final SysConfigInfo r() {
        SysConfigInfo sysConfigInfo = this.b;
        if (sysConfigInfo != null) {
            return sysConfigInfo;
        }
        synchronized (this.e) {
            try {
                SysConfigInfo sysConfigInfo2 = this.b;
                if (sysConfigInfo2 != null) {
                    return sysConfigInfo2;
                }
                g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                SysConfigInfo sysConfigInfo3 = null;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                SysConfigInfo sysConfigInfo4 = (SysConfigInfo) qc4.a.fromJson(g58Var.e("system_config"), SysConfigInfo.class);
                if (sysConfigInfo4 != null) {
                    sysConfigInfo3 = sysConfigInfo4;
                }
                if (sysConfigInfo3 == null) {
                    sysConfigInfo3 = new SysConfigInfo(false, false, null, null, false, false, false, false, null, null, false, null, false, false, false, false, null, null, null, false, false, false, 0, false, null, null, null, false, false, null, false, false, null, false, 0, null, false, null, null, null, false, false, null, false, null, null, 0, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, false, null, false, -1, -1, 1023, null);
                }
                this.b = sysConfigInfo3;
                return sysConfigInfo3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int s() {
        if (this.f2143h == -2) {
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            this.f2143h = g58Var.b(-1, "uac_free_applied_state_" + xxa.a.A()).intValue();
        }
        return this.f2143h;
    }

    public final UserSysConfigInfo t() {
        UserSysConfigInfo userSysConfigInfo = this.c;
        if (userSysConfigInfo != null) {
            return userSysConfigInfo;
        }
        synchronized (this.f) {
            UserSysConfigInfo userSysConfigInfo2 = this.c;
            if (userSysConfigInfo2 != null) {
                return userSysConfigInfo2;
            }
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            UserSysConfigInfo userSysConfigInfo3 = null;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            UserSysConfigInfo userSysConfigInfo4 = (UserSysConfigInfo) qc4.a.fromJson(g58Var.e("user_config"), UserSysConfigInfo.class);
            if (userSysConfigInfo4 != null) {
                userSysConfigInfo3 = userSysConfigInfo4;
            }
            this.c = userSysConfigInfo3;
            return userSysConfigInfo3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000b  */
    public final void u(Integer num) {
        int i2;
        if (num != null) {
            i2 = num.intValue() != 1 ? 0 : 1;
        }
        synchronized (this.f2144i) {
            this.g = i2;
            this.f2143h = i2;
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            com.newleaf.app.android.victor.util.g.v0(i2);
            Unit unit = Unit.a;
        }
    }

    public final void v(boolean z) {
        UserSysConfigInfo userSysConfigInfoT = t();
        if (userSysConfigInfoT != null) {
            if (z) {
                userSysConfigInfoT.setCollectCount(userSysConfigInfoT.getCollectCount() + 1);
            } else {
                userSysConfigInfoT.setCollectCount(userSysConfigInfoT.getCollectCount() - 1);
            }
            if (userSysConfigInfoT.getCollectCount() < 0) {
                userSysConfigInfoT.setCollectCount(0);
            }
        }
    }

    public final void w(SysConfigInfo sysConfigInfo) {
        q21 q21Var = q21.a;
        q21.b = sysConfigInfo.getCdn_dispatch();
        q21.e();
        OtpPhoneLoginConfig otpPhoneLogin = sysConfigInfo.getOtpPhoneLogin();
        if (otpPhoneLogin != null) {
            otpPhoneLogin.prepareNumberRegex$common();
        } else {
            otpPhoneLogin = null;
        }
        this.j = otpPhoneLogin;
        this.b = sysConfigInfo;
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.j("system_config", qc4.a.toJson(sysConfigInfo));
        g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var2.i(System.currentTimeMillis(), "system_config_update_time");
        if (com.newleaf.app.android.victor.util.g.T()) {
            g58 g58Var3 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var3 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            Boolean log_manager_switch = sysConfigInfo.getLog_manager_switch();
            g58Var3.g("log_manager_switch", log_manager_switch != null ? log_manager_switch.booleanValue() : true);
            g58 g58Var4 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var4 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var4.g("boot_applovin_switch", sysConfigInfo.getApplovin_switch());
            g58 g58Var5 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var5 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            Boolean need_upload_log = sysConfigInfo.getNeed_upload_log();
            Boolean bool = Boolean.TRUE;
            g58Var5.g("boot_need_upload_log", Intrinsics.b(need_upload_log, bool));
            g58 g58Var6 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var6 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var6.g("boot_report_code_execution_time", Intrinsics.b(sysConfigInfo.getReport_code_execution_time(), bool));
            g58 g58Var7 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var7 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var7.g("vpn_switch", sysConfigInfo.getVpn_switch());
            g58 g58Var8 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var8 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            DeepLinkConfig deepLinkConfig = sysConfigInfo.getDeepLinkConfig();
            g58Var8.h(deepLinkConfig != null ? deepLinkConfig.getJumpY() : 30, "deepLink_jumpY");
            g58 g58Var9 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var9 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var9.g("is_emulator_switch", sysConfigInfo.getIs_emulator_switch());
            g58 g58Var10 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var10 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var10.g("dynamic_domain_switch", sysConfigInfo.getDynamic_domain_switch());
            g58 g58Var11 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var11 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var11.g("close_android_front_service", sysConfigInfo.getClose_android_front_service());
            g58 g58Var12 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var12 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var12.h(sysConfigInfo.getWorkmanager_loop_minute(), "workmanager_loop_minute");
            g58 g58Var13 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var13 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var13.g("report_new_switch", sysConfigInfo.getReport_new_switch());
            g58 g58Var14 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var14 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var14.g("push_full_intent_switch", sysConfigInfo.getPush_full_intent_switch());
            g58 g58Var15 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var15 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            Boolean push_trace_question_switch = sysConfigInfo.getPush_trace_question_switch();
            g58Var15.g("push_trace_question_switch", push_trace_question_switch != null ? push_trace_question_switch.booleanValue() : false);
            g58 g58Var16 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var16 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var16.g("adjoe_switch", sysConfigInfo.getAdjoe_switch());
            g58 g58Var17 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var17 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            Boolean imgMonitorSwitch = sysConfigInfo.getImgMonitorSwitch();
            g58Var17.g("img_monitor_switch", imgMonitorSwitch != null ? imgMonitorSwitch.booleanValue() : false);
            g58 g58Var18 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var18 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            Boolean imgCompressionSwitch = sysConfigInfo.getImgCompressionSwitch();
            g58Var18.g("img_compression_switch", imgCompressionSwitch != null ? imgCompressionSwitch.booleanValue() : false);
            g58 g58Var19 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var19 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var19.h(sysConfigInfo.getPersonalImgRate(), "personal_img_rate");
        }
        String str = com.newleaf.app.android.victor.skin.b.b;
        bh7.v().a();
    }

    public final Object x(UserSysConfigInfo userSysConfigInfo, Continuation continuation) throws Throwable {
        UserSysConfigInfo userSysConfigInfo2;
        PayWays app_pay_ways;
        PayWays app_pay_ways2;
        if (userSysConfigInfo != null) {
            this.c = userSysConfigInfo;
            UserSysConfigInfo userSysConfigInfo3 = this.c;
            if (((userSysConfigInfo3 == null || (app_pay_ways2 = userSysConfigInfo3.getApp_pay_ways()) == null) ? 1 : app_pay_ways2.getShow_num()) <= 0 && (userSysConfigInfo2 = this.c) != null && (app_pay_ways = userSysConfigInfo2.getApp_pay_ways()) != null) {
                app_pay_ways.setShow_num(1);
            }
            com.newleaf.app.android.victor.paylib.a aVar = com.newleaf.app.android.victor.paylib.a.l;
            sa2.A().g(userSysConfigInfo.is_third_pay_blocked());
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            Gson gson = qc4.a;
            g58Var.j("user_config", gson.toJson(userSysConfigInfo));
            g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var2.h(userSysConfigInfo.getNetwork_monitor_count(), "network_monitor_count");
            g58 g58Var3 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var3 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var3.g("network_monitor_switch", userSysConfigInfo.getNetwork_monitor_switch());
            boolean watchVideoFloatSwitchHall = userSysConfigInfo.getWatchVideoFloatSwitchHall();
            g58 g58Var4 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var4 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var4.g("video_float_switch", watchVideoFloatSwitchHall);
            boolean watchVideoFloatSwitchForyou = userSysConfigInfo.getWatchVideoFloatSwitchForyou();
            g58 g58Var5 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var5 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var5.g("video_float_switch_foryou", watchVideoFloatSwitchForyou);
            List<String> network_monitor_urls = userSysConfigInfo.getNetwork_monitor_urls();
            if (network_monitor_urls == null) {
                network_monitor_urls = rz6.b();
            }
            List listQ0 = CollectionsKt.q0(network_monitor_urls);
            String json = gson.toJson(listQ0);
            g58 g58Var6 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var6 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var6.j("network_monitor_urls", json);
            com.newleaf.app.android.victor.util.g.d.set(listQ0);
            LiveEventBus.get(EventBusConfigKt.EVENT_USE_CONFIG_UPDATE).post("");
            Lazy lazy = h.a;
            h.a(userSysConfigInfo.getReward_guide_lottie());
            pa2 pa2Var = ow2.a;
            Object objS = ki1.S(b46.a, new SysConfigManager$setUserSysConfigInfo$2$1(userSysConfigInfo, null), continuation);
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                return objS;
            }
        }
        return Unit.a;
    }
}
