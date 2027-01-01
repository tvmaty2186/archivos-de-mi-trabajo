package com.newleaf.app.android.victor.vip.v2;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.SubscribeVipInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.vip.VipInfo;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import defpackage.dd1;
import defpackage.e94;
import defpackage.g58;
import defpackage.lf0;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.oz;
import defpackage.qc4;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final LinkedHashMap A;
    public int n;
    public VipMainInfoResp t;
    public final b0 u;
    public final b0 v;
    public List w;
    public SubscriptionCouponInfo x;
    public SubscriptionCouponInfo y;
    public SubscribeVipInfo z;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2426h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2427i = new mr6();
    public String j = "";
    public String k = "";
    public String l = "";
    public Integer m = 0;
    public String o = "";
    public int p = -1;
    public String q = "profile";
    public boolean r = xxa.a.p0();
    public int s = -1;

    public a() {
        b0 b0VarD = e94.d(1, 0, null, 6);
        this.u = b0VarD;
        this.v = b0VarD;
        this.w = EmptyList.INSTANCE;
        this.A = new LinkedHashMap();
    }

    public static void l(a aVar, String str, Integer num, String str2, Integer num2, String str3, String str4, int i2) {
        String str5;
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        UserInfoDetail user_info3;
        Account account3;
        Account account4;
        Account account5;
        if ((i2 & 2) != 0) {
            num = -1;
        }
        if ((i2 & 4) != 0) {
            str2 = "-1";
        }
        if ((i2 & 8) != 0) {
            num2 = -1;
        }
        Integer numValueOf = null;
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            str4 = "";
        }
        aVar.getClass();
        str4.getClass();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_action", str);
            linkedHashMap.put("_app_sku", num);
            linkedHashMap.put("_channel_sku", str2);
            linkedHashMap.put("price", num2);
            switch (aVar.n) {
                case 107:
                    str5 = "clarity_panel";
                    break;
                case 108:
                    str5 = "in_stream_ad";
                    break;
                case 109:
                    str5 = "push_landing";
                    break;
                case 110:
                default:
                    str5 = aVar.q;
                    break;
                case 111:
                    str5 = "unlock_panel";
                    break;
                case 112:
                    str5 = "library_main";
                    break;
            }
            linkedHashMap.put("appEntry", str5);
            l lVar = xxa.a;
            linkedHashMap.put("sub_type", Integer.valueOf(lVar.x()));
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("trace_id", str3);
            VipMainInfoResp vipMainInfoResp = aVar.t;
            if (vipMainInfoResp != null && (account5 = vipMainInfoResp.getAccount()) != null) {
                linkedHashMap.put("is_auto_renewal", Integer.valueOf(account5.is_vip_renew()));
            }
            linkedHashMap.put("get_sub_type", lVar.u());
            int I = lVar.I();
            int iJ = lVar.J();
            int iP = lVar.p();
            int otpSource = 0;
            int i3 = 1;
            if (I != 1) {
                i3 = 2;
                if ((I != 2 || iP != 0) && (iJ != 0 || iP != 2)) {
                    i3 = 0;
                }
            }
            linkedHashMap.put("sub_status", Integer.valueOf(i3));
            if (oz.Q(new String[]{"unlimited_reading_click", "novel_vip_activity_popopup", "nover_vip_activity_ok", "nover_vip_activity_close"}).contains(str)) {
                linkedHashMap.put("tab_name", 0);
                VipMainInfoResp vipMainInfoResp2 = aVar.t;
                linkedHashMap.put("is_auto_renewal", Integer.valueOf((vipMainInfoResp2 == null || (account4 = vipMainInfoResp2.getAccount()) == null) ? 0 : account4.is_vip_renew()));
                linkedHashMap.put("discount_info", aVar.k());
            } else if (str4.length() > 0) {
                linkedHashMap.put("discount_info", str4);
            }
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null && (user_info3 = userInfoB.getUser_info()) != null && (account3 = user_info3.getAccount()) != null) {
                numValueOf = Integer.valueOf(account3.getSub_paused_status());
            }
            linkedHashMap.put("pause_status", numValueOf);
            UserInfo userInfoB2 = lVar.B();
            linkedHashMap.put("opt_type", Integer.valueOf((userInfoB2 == null || (user_info2 = userInfoB2.getUser_info()) == null || (account2 = user_info2.getAccount()) == null) ? 0 : account2.getOtpVipType()));
            UserInfo userInfoB3 = lVar.B();
            if (userInfoB3 != null && (user_info = userInfoB3.getUser_info()) != null && (account = user_info.getAccount()) != null) {
                otpSource = account.getOtpSource();
            }
            linkedHashMap.put("opt_source", Integer.valueOf(otpSource));
            lt8.a.I("m_custom_event", "my_vip_page_click", linkedHashMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void j(boolean z) {
        if (z) {
            this.b.setValue(1);
        }
        p pVar = p.a;
        h("api/video/store/getMyVip", new lf0(z, this, 25), new VipMainViewModelV2$getMyVipInfo$2(1 ^ (p.r() ? 1 : 0), this, null));
    }

    public final String k() {
        VipInfo vip_module;
        VipMainInfoResp vipMainInfoResp = this.t;
        List<VipSkuDetail> vip_list = (vipMainInfoResp == null || (vip_module = vipMainInfoResp.getVip_module()) == null) ? null : vip_module.getVip_list();
        if (vip_list == null) {
            vip_list = EmptyList.INSTANCE;
        }
        List<VipSkuDetail> list = vip_list;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        for (VipSkuDetail vipSkuDetail : list) {
            arrayList.add(b.h(new Pair("gid", Integer.valueOf(vipSkuDetail.getGid())), new Pair("product_id", vipSkuDetail.getProduct_id()), new Pair("has_discount", Integer.valueOf(vipSkuDetail.getHasDiscount())), new Pair("discount_off", Integer.valueOf(vipSkuDetail.getRealRate())), new Pair("mark", vipSkuDetail.getMark()), new Pair("promotionText", vipSkuDetail.getPromotionText())));
        }
        String json = qc4.a.toJson(b.h(new Pair("has_discount", Integer.valueOf(vipMainInfoResp != null ? vipMainInfoResp.getHasDiscount() : 0)), new Pair("vip_list", arrayList)));
        json.getClass();
        return json;
    }

    public final boolean m() {
        l lVar = xxa.a;
        String string = lVar.A().toString();
        LinkedHashMap linkedHashMap = this.A;
        Object objValueOf = linkedHashMap.get(string);
        if (objValueOf == null) {
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            boolean z = !g58Var.a(lVar.A() + "_novel_vip_benefit_seen_43", false).booleanValue();
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var2.g(lVar.A() + "_novel_vip_benefit_seen_43", true);
            objValueOf = Boolean.valueOf(z);
            linkedHashMap.put(string, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }
}
