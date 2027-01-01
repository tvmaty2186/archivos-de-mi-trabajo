package defpackage;

import android.text.TextUtils;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.manager.l;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s2b {
    public static final Lazy a = a.b(new tka(14));

    public static void A(boolean z) {
        try {
            k().g("admob_ad_revenue_total_0005_" + xxa.a.A(), z);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void B(boolean z) {
        try {
            k().g("admob_ad_revenue_total_001_" + xxa.a.A(), z);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void C(Integer num, String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    String str2 = "member_marketing_strategy_first_condition_" + xxa.a.A();
                    String str3 = (String) CollectionsKt.R(1, StringsKt__StringsKt.split$default(k().e(str2), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null));
                    int iIntValue = str3 != null ? Integer.parseInt(str3) : 0;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    k().j(str2, str + SubSlotAdStatusManager.SPLIT_S + iIntValue);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static int E(String str) {
        return v("member_marketing_strategy_scene_trigger_count", str);
    }

    public static int F(String str) {
        return v("member_marketing_strategy_pay_cancel_count", str);
    }

    public static int G() {
        g58 g58VarK = k();
        l lVar = xxa.a;
        int iIntValue = g58VarK.b(0, lVar.A() + "#russia_attribute_request_time").intValue() + 1;
        k().h(iIntValue, lVar.A() + "#russia_attribute_request_time");
        return iIntValue;
    }

    public static List H(List list) {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = xxa.a.B();
        int i2 = 0;
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i3);
                i3++;
            } while (!"third_pay_default_entry".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        if (!Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "open")) {
            return list == null ? new ArrayList() : list;
        }
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        int iIntValue = k().b(0, "last_success_pay_report_channel").intValue();
        if (iIntValue <= 0 || list.size() <= 1) {
            return list;
        }
        Iterator it = list.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i4 = -1;
                break;
            }
            if (((PurchaseItem) it.next()).getReport_channel() == iIntValue) {
                break;
            }
            i4++;
        }
        if (i4 <= 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(i4));
        for (Object obj : list) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            PurchaseItem purchaseItem = (PurchaseItem) obj;
            if (i2 != i4) {
                arrayList.add(purchaseItem);
            }
            i2 = i5;
        }
        return arrayList;
    }

    public static void I(String str) {
        Object obj;
        if (str != null) {
            try {
                if (n().length() > 0) {
                    y(str);
                }
                l lVar = xxa.a;
                String str2 = "member_marketing_strategy_display_date_" + lVar.A();
                List listSplit$default = StringsKt__StringsKt.split$default(k().e(str2), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                if (listSplit$default != null && (!listSplit$default.isEmpty())) {
                    String str3 = (String) CollectionsKt.R(1, listSplit$default);
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str5 = (String) CollectionsKt.R(2, listSplit$default);
                    if (str5 != null) {
                        str4 = str5;
                    }
                    k().j(str2, str + SubSlotAdStatusManager.SPLIT_S + str3 + SubSlotAdStatusManager.SPLIT_S + str4);
                }
                C(null, str);
                String str6 = "member_marketing_strategy_scene_trigger_count_" + lVar.A();
                List listSplit$default2 = StringsKt__StringsKt.split$default(k().e(str6), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                if (listSplit$default2 == null || (obj = (String) CollectionsKt.R(1, listSplit$default2)) == null) {
                    obj = 0;
                }
                k().j(str6, str + SubSlotAdStatusManager.SPLIT_S + obj);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a() {
        try {
            l lVar = xxa.a;
            k().c().t("member_marketing_strategy_triggered_flag_" + lVar.A());
            k().c().t("member_marketing_strategy_display_date_" + lVar.A());
            k().c().t("member_marketing_strategy_first_condition_" + lVar.A());
            k().c().t("member_marketing_strategy_scene_trigger_count_" + lVar.A());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int b(String str) {
        String str2;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    List listSplit$default = StringsKt__StringsKt.split$default(k().e("member_marketing_strategy_retain_show_limit_" + xxa.a.A()), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                    if (TextUtils.equals((CharSequence) CollectionsKt.R(0, listSplit$default), str) && (str2 = (String) CollectionsKt.R(1, listSplit$default)) != null) {
                        return Integer.parseInt(str2);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static String c() {
        return k().f(xxa.a.A() + "#christmas_dialog_show_in_paywall_time", "");
    }

    public static int d() {
        try {
            return k().b(0, "comeback_checkpop_close_time_" + xxa.a.A()).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int e(int i2) {
        try {
            return k().b(0, "comeback_strategy_scene_count_" + i2 + "_" + xxa.a.A()).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String f() {
        try {
            return k().f("discover_tab_red_point_mark_".concat(r32.s()), "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Pair g() {
        try {
            String strE = k().e("discover_vip_entry_record_mark_" + xxa.a.A());
            if (strE.length() <= 0) {
                return null;
            }
            List listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            String str = (String) CollectionsKt.R(0, listSplit$default);
            long j = str != null ? Long.parseLong(str) : 0L;
            String str2 = (String) CollectionsKt.R(1, listSplit$default);
            return new Pair(Long.valueOf(j), Integer.valueOf(str2 != null ? Integer.parseInt(str2) : 0));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Pair h() {
        String str = "";
        try {
            List listSplit$default = StringsKt__StringsKt.split$default(k().f(xxa.a.A() + "_foryou_continue_watch_card_cache", ""), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            String str2 = (String) CollectionsKt.R(0, listSplit$default);
            if (str2 != null) {
                str = str2;
            }
            String str3 = (String) CollectionsKt.R(1, listSplit$default);
            return new Pair(str, Long.valueOf(str3 != null ? Long.parseLong(str3) : 0L));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Pair i() {
        try {
            List listSplit$default = StringsKt__StringsKt.split$default(k().e("member_marketing_strategy_first_condition_" + xxa.a.A()), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            String str = (String) CollectionsKt.R(0, listSplit$default);
            if (str == null) {
                str = "";
            }
            String str2 = (String) CollectionsKt.R(1, listSplit$default);
            return new Pair(str, Integer.valueOf(str2 != null ? Integer.parseInt(str2) : 0));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int j(String str) {
        String str2;
        try {
            List listSplit$default = StringsKt__StringsKt.split$default(k().e("member_marketing_strategy_scene_trigger_count_" + xxa.a.A()), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            if (!TextUtils.equals((CharSequence) CollectionsKt.R(0, listSplit$default), str) || (str2 = (String) CollectionsKt.R(1, listSplit$default)) == null) {
                return 0;
            }
            return Integer.parseInt(str2);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static g58 k() {
        return (g58) a.getValue();
    }

    public static String l() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        str.getClass();
        return str;
    }

    public static Pair m(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() <= 0) {
                return null;
            }
            String strE = k().e("member_marketing_strategy_display_date_" + xxa.a.A());
            if (strE.length() <= 0) {
                return null;
            }
            List listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            if (!TextUtils.equals((CharSequence) CollectionsKt.R(0, listSplit$default), str)) {
                return null;
            }
            String str2 = (String) CollectionsKt.R(1, listSplit$default);
            long j = str2 != null ? Long.parseLong(str2) : 0L;
            String str3 = (String) CollectionsKt.R(2, listSplit$default);
            return new Pair(Long.valueOf(j), Integer.valueOf(str3 != null ? Integer.parseInt(str3) : 0));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String n() {
        try {
            return k().e("member_marketing_strategy_triggered_flag_" + xxa.a.A());
        } catch (Exception unused) {
            return "";
        }
    }

    public static Pair o(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() <= 0) {
                return null;
            }
            String strE = k().e("member_marketing_strategy_retain_date_" + xxa.a.A());
            if (strE.length() <= 0) {
                return null;
            }
            List listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            if (!TextUtils.equals((CharSequence) CollectionsKt.R(0, listSplit$default), str)) {
                return null;
            }
            String str2 = (String) CollectionsKt.R(1, listSplit$default);
            long j = str2 != null ? Long.parseLong(str2) : 0L;
            String str3 = (String) CollectionsKt.R(2, listSplit$default);
            return new Pair(Long.valueOf(j), Integer.valueOf(str3 != null ? Integer.parseInt(str3) : 0));
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean p(int i2) {
        return k().a("ecpm_report_record" + i2, false).booleanValue();
    }

    public static boolean q() {
        return k().a(xxa.a.A() + "#russia_has_attributed", false).booleanValue();
    }

    public static void r(double d) {
        try {
            g58 g58VarK = k();
            String str = "admob_ad_Revenue_total_cache_" + xxa.a.A();
            g58VarK.getClass();
            g58VarK.c().j(str, d);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void s(int i2, int i3) {
        try {
            String str = "comeback_strategy_scene_show_count_" + i2 + "_" + xxa.a.A();
            if (i3 != 2) {
                k().h(1, str);
                return;
            }
            k().j(str, l() + SubSlotAdStatusManager.SPLIT_S + 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void t(String str) {
        try {
            String strS = r32.s();
            if (str != null && str.length() != 0 && strS.length() != 0) {
                k().j("discover_tab_red_point_mark_".concat(strS), str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void u(String str) {
        if (str != null) {
            try {
                String str2 = xxa.a.A() + "_foryou_continue_watch_card_cache";
                k().j(str2, str + SubSlotAdStatusManager.SPLIT_S + System.currentTimeMillis());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static int v(String str, String str2) {
        String str3;
        int i2 = 0;
        if (str2 != null) {
            try {
                if (str2.length() > 0) {
                    String str4 = str + "_" + xxa.a.A();
                    List listSplit$default = StringsKt__StringsKt.split$default(k().e(str4), new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                    if (TextUtils.equals(str2, (CharSequence) CollectionsKt.R(0, listSplit$default)) && (str3 = (String) CollectionsKt.R(1, listSplit$default)) != null) {
                        i2 = Integer.parseInt(str3);
                    }
                    i2++;
                    k().j(str4, str2 + SubSlotAdStatusManager.SPLIT_S + i2);
                    return i2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return i2;
    }

    public static void w(String str) {
        str.getClass();
        try {
            String str2 = "user_preference_failed_params_" + xxa.a.A();
            if (StringsKt.V(str)) {
                k().c().t(str2);
            } else {
                k().j(str2, str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void x(int i2, String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    String str2 = "member_marketing_strategy_display_date_" + xxa.a.A();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    k().j(str2, str + SubSlotAdStatusManager.SPLIT_S + jCurrentTimeMillis + SubSlotAdStatusManager.SPLIT_S + i2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void y(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    k().j("member_marketing_strategy_triggered_flag_" + xxa.a.A(), str);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void z(int i2, String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    String str2 = "member_marketing_strategy_retain_date_" + xxa.a.A();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    k().j(str2, str + SubSlotAdStatusManager.SPLIT_S + jCurrentTimeMillis + SubSlotAdStatusManager.SPLIT_S + i2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
