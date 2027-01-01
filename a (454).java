package com.newleaf.app.android.victor.ad.backup;

import android.app.Activity;
import android.content.Intent;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.util.c;
import defpackage.lt8;
import defpackage.os6;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final ArrayList a = new ArrayList();
    public static boolean b;

    public static void a(String str) {
        Object obj;
        if (str == null || str.length() == 0) {
            return;
        }
        ArrayList arrayList = a;
        int size = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i2);
                i2++;
            }
        } while (!Intrinsics.b(((AdBackupBean) obj).getAd_id(), str));
        AdBackupBean adBackupBean = (AdBackupBean) obj;
        if (adBackupBean != null) {
            arrayList.remove(adBackupBean);
            String book_id = adBackupBean.getBook_id();
            String ad_id = adBackupBean.getAd_id();
            String strValueOf = String.valueOf(adBackupBean.getType());
            if ((book_id != null && book_id.length() != 0) || (ad_id != null && ad_id.length() != 0)) {
                Lazy lazy = c.a;
                c.c(null, "api/video/advert/incentiveFillExposure", new AdBackupManage$exposureAdBackup$1(null), new AdBackupManage$exposureAdBackup$2(book_id, ad_id, strValueOf, null));
            }
        }
        if (arrayList.isEmpty()) {
            b();
        }
    }

    public static void b() {
        if (a.isEmpty()) {
            com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "request", null, null, null, null, null, null, null, null, null, null, null, "pocket", null, 0, null, null, null, null, null, null, null, null, null, null, null, 67104766);
            if (b) {
                return;
            }
            b = true;
            Lazy lazy = c.a;
            c.c(null, "api/video/advert/incentiveFill", new AdBackupManage$getNetConfig$1(null), new AdBackupManage$getNetConfig$2(null));
        }
    }

    public static boolean c() {
        return (a.isEmpty() || os6.a.d() == null) ? false : true;
    }

    public static void d(AdReportInfo adReportInfo, AdBackupBean adBackupBean) {
        int i2 = AdBackupPlayActivity.J;
        Activity activityD = os6.a.d();
        activityD.getClass();
        Intent intent = new Intent(activityD, (Class<?>) AdBackupPlayActivity.class);
        intent.putExtra("report_info", adReportInfo);
        intent.putExtra("extra_param_content_ad", adBackupBean);
        activityD.startActivity(intent);
    }
}
