package com.newleaf.app.android.victor.manager;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.VipEntryBannerInfo;
import com.newleaf.app.android.victor.bean.VipEntryInfoResp;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallCheckDialogBean;
import defpackage.qc4;
import defpackage.tka;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o {
    public static final Lazy a = kotlin.a.b(new tka(27));
    public static VipEntryInfoResp b;
    public static boolean c;
    public static boolean d;

    public static void a(JsonObject jsonObject) {
        VipEntryBannerInfo vipBanner;
        VipEntryBannerInfo vipBanner2;
        VipEntryBannerInfo vipBanner3;
        VipSkuDetail good;
        VipSkuDetail good2;
        if (jsonObject == null) {
            return;
        }
        try {
            JsonObject asJsonObject = jsonObject.getAsJsonObject(HallCheckDialogBean.TYPE_VIP_ENTRY_BANNER);
            String string = asJsonObject != null ? asJsonObject.toString() : null;
            if (string == null || string.length() <= 0) {
                return;
            }
            VipEntryInfoResp vipEntryInfoResp = (VipEntryInfoResp) qc4.a.fromJson(string, VipEntryInfoResp.class);
            VipEntryInfoResp vipEntryInfoResp2 = b;
            int realRate = 0;
            int realRate2 = (vipEntryInfoResp2 == null || (good2 = vipEntryInfoResp2.getGood()) == null) ? 0 : good2.getRealRate();
            if (vipEntryInfoResp != null && (good = vipEntryInfoResp.getGood()) != null) {
                realRate = good.getRealRate();
            }
            VipEntryInfoResp vipEntryInfoResp3 = b;
            if (TextUtils.equals(vipEntryInfoResp3 != null ? vipEntryInfoResp3.getMark() : null, vipEntryInfoResp.getMark())) {
                VipEntryInfoResp vipEntryInfoResp4 = b;
                String mark = (vipEntryInfoResp4 == null || (vipBanner3 = vipEntryInfoResp4.getVipBanner()) == null) ? null : vipBanner3.getMark();
                VipEntryBannerInfo vipBanner4 = vipEntryInfoResp.getVipBanner();
                if (TextUtils.equals(mark, vipBanner4 != null ? vipBanner4.getMark() : null)) {
                    VipEntryInfoResp vipEntryInfoResp5 = b;
                    String title = (vipEntryInfoResp5 == null || (vipBanner2 = vipEntryInfoResp5.getVipBanner()) == null) ? null : vipBanner2.getTitle();
                    VipEntryBannerInfo vipBanner5 = vipEntryInfoResp.getVipBanner();
                    if (TextUtils.equals(title, vipBanner5 != null ? vipBanner5.getTitle() : null)) {
                        VipEntryInfoResp vipEntryInfoResp6 = b;
                        String subtitle = (vipEntryInfoResp6 == null || (vipBanner = vipEntryInfoResp6.getVipBanner()) == null) ? null : vipBanner.getSubtitle();
                        VipEntryBannerInfo vipBanner6 = vipEntryInfoResp.getVipBanner();
                        if (TextUtils.equals(subtitle, vipBanner6 != null ? vipBanner6.getSubtitle() : null) && realRate2 == realRate) {
                            return;
                        }
                    }
                }
            }
            b = vipEntryInfoResp;
            LiveEventBus.get(EventBusConfigKt.EVENT_VIP_ENTRY_STATUS_CHANGE).post(Boolean.TRUE);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x0010, B:13:0x0018, B:16:0x0020), top: B:20:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    public static String b(String str, VipSkuDetail vipSkuDetail) {
        int realRate;
        if (vipSkuDetail == null) {
            try {
                VipEntryInfoResp vipEntryInfoResp = b;
                vipSkuDetail = vipEntryInfoResp != null ? vipEntryInfoResp.getGood() : null;
                if (vipSkuDetail != null) {
                    realRate = vipSkuDetail.getRealRate();
                } else {
                    realRate = 0;
                }
                if (str != null && str.length() > 0 && realRate > 0) {
                    return kotlin.text.d.u(str, "-rateN-", String.valueOf(realRate), false);
                }
            } catch (Exception unused) {
            }
        } else {
            if (vipSkuDetail != null) {
                realRate = vipSkuDetail.getRealRate();
            } else {
                realRate = 0;
            }
            if (str != null) {
                return kotlin.text.d.u(str, "-rateN-", String.valueOf(realRate), false);
            }
        }
        return null;
    }

    public static String c() {
        VipSkuDetail good;
        try {
            VipEntryInfoResp vipEntryInfoResp = b;
            int realRate = (vipEntryInfoResp == null || (good = vipEntryInfoResp.getGood()) == null) ? 0 : good.getRealRate();
            VipEntryInfoResp vipEntryInfoResp2 = b;
            String mark = vipEntryInfoResp2 != null ? vipEntryInfoResp2.getMark() : null;
            if (mark == null || mark.length() <= 0 || realRate <= 0) {
                return null;
            }
            return kotlin.text.d.u(mark, "-rateN-", String.valueOf(realRate), false);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d() {
        VipSkuDetail good;
        VipEntryInfoResp vipEntryInfoResp = b;
        if (vipEntryInfoResp == null || (good = vipEntryInfoResp.getGood()) == null) {
            return null;
        }
        return String.valueOf(good.getRealRate());
    }

    public static void e() {
        if (d) {
            return;
        }
        d = true;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/hall/getVipBanner", new VipEntryHelper$getVipEntryInfo$1(null), new VipEntryHelper$getVipEntryInfo$2(null));
    }

    public static void f() {
        c = false;
        b = null;
    }
}
