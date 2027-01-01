package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity;
import defpackage.xy1;
import defpackage.yy1;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dv {
    public static boolean ycx(Context context, String str, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str2, boolean z) {
        if (!(context instanceof Activity)) {
            Activity activityZb = com.bytedance.sdk.openadsdk.core.dy.ycx().lud().zb();
            if (activityZb != null && ycx(activityZb)) {
                context = activityZb;
            }
        } else if (!ycx((Activity) context)) {
            context = null;
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        }
        if (context == null) {
            return false;
        }
        oby.ycx(tnVar);
        if (!com.bytedance.sdk.component.utils.pmi.ycx(str)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(zb(str2, 5, tnVar));
            return false;
        }
        String strZb = com.bytedance.sdk.openadsdk.core.model.tn.zb(context, tnVar);
        if (TextUtils.isEmpty(strZb)) {
            return zb(context, str, tnVar, str2, z);
        }
        try {
            xy1 xy1Var = new xy1();
            xy1Var.a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", false);
            xy1Var.b(2);
            try {
                yy1 yy1VarA = xy1Var.a();
                if (!(context instanceof Activity)) {
                    yy1VarA.a.addFlags(268435456);
                }
                com.bytedance.sdk.openadsdk.core.ycx.ycx.ycx(context, strZb, yy1VarA, Uri.parse(str));
                if (context instanceof TTBaseActivity) {
                    ((TTBaseActivity) context).sya(true);
                }
                com.bytedance.sdk.openadsdk.dy.ycx.zb zbVarZb = zb(str2, 100, tnVar);
                zbVarZb.ycx(true);
                zbVarZb.zb(8);
                com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVarZb);
                return true;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "dP4omzaoYMuT", "VP4omyK4RcaOTudcixSCMXn8IoIQuXs=", 104);
                String message = th.getMessage();
                com.bytedance.sdk.component.utils.htf.sya("OpenUtils", message);
                com.bytedance.sdk.openadsdk.dy.ycx.zb zbVarZb2 = zb(str2, 13, tnVar);
                zbVarZb2.sya(message);
                com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVarZb2);
                zb(context, str, tnVar, str2, true);
                return true;
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "dP4omzaoYMuT", "VP4omyK4RcaOTudcixSCMXn8IoIQuXs=", 115);
            String message2 = th2.getMessage();
            com.bytedance.sdk.component.utils.htf.sya("OpenUtils", message2);
            com.bytedance.sdk.openadsdk.dy.ycx.zb zbVarZb3 = zb(str2, 12, tnVar);
            zbVarZb3.sya(message2);
            com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVarZb3);
            return zb(context, str, tnVar, str2, z);
        }
    }

    private static boolean zb(Context context, String str, final com.bytedance.sdk.openadsdk.core.model.tn tnVar, final String str2, boolean z) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return com.bytedance.sdk.component.utils.zb.ycx(context, intent, new com.bytedance.sdk.component.utils.zb.InterfaceC0077zb() { // from class: com.bytedance.sdk.openadsdk.utils.dv.1
                @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
                public void ycx(Throwable th) {
                    String message = th.getMessage();
                    com.bytedance.sdk.openadsdk.dy.ycx.zb zbVarZb = dv.zb(str2, 7, tnVar);
                    zbVarZb.sya(message);
                    zbVarZb.zb(2);
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVarZb);
                }

                @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
                public void ycx() {
                    com.bytedance.sdk.openadsdk.dy.ycx.zb zbVarZb = dv.zb(str2, 100, tnVar);
                    zbVarZb.ycx(true);
                    zbVarZb.zb(2);
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVarZb);
                }
            }, z);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "dP4omzaoYMuT", "UfsghSypfeWSRcBOiQM=", 136);
            String message = th.getMessage();
            com.bytedance.sdk.openadsdk.dy.ycx.zb zbVarZb = zb(str2, 6, tnVar);
            zbVarZb.sya(message);
            zbVarZb.zb(2);
            com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVarZb);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.dy.ycx.zb zb(String str, int i2, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        com.bytedance.sdk.openadsdk.dy.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.dy.ycx.zb();
        zbVar.ycx(str);
        zbVar.ycx(tnVar);
        zbVar.zb(oby.ycx(tnVar));
        zbVar.ycx(i2);
        zbVar.ycx(false);
        zbVar.zb(tnVar.liq());
        return zbVar;
    }

    public static boolean ycx(Context context, String str, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str2) {
        if (context instanceof Activity) {
            if (!ycx((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityZb = com.bytedance.sdk.openadsdk.core.dy.ycx().lud().zb();
            if (activityZb != null && ycx(activityZb)) {
                context = activityZb;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        }
        Context context2 = context;
        if (context2 == null || !ycx(str)) {
            return false;
        }
        new Intent("android.intent.action.VIEW").setData(Uri.parse(str));
        HashMap map = new HashMap();
        map.put("deeplink_url", str);
        map.put("jsb_deeplink", 1);
        return com.bytedance.sdk.openadsdk.thx.ycx.ycx.ycx.ycx(context2, str, tnVar, oby.zb(tnVar), map, true);
    }

    public static boolean ycx(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean ycx(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }
}
