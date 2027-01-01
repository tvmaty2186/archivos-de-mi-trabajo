package com.bytedance.sdk.openadsdk.thx.ycx.ycx;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.lud;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.yzp;
import com.bytedance.sdk.openadsdk.dj.xkz;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static boolean ycx(Context context, String str, tn tnVar, int i2, Map<String, Object> map, boolean z) {
        String strYcx = oby.ycx(tnVar);
        lud.ycx(tnVar, strYcx, 1, null);
        Intent intentYcx = ycx(context, str, tnVar);
        if (TextUtils.isEmpty(str) || intentYcx == null) {
            lud.ycx(tnVar, strYcx, -2, tnVar.sjd().dj());
            return false;
        }
        boolean zDj = oby.dj(context);
        Map<String, Object> map2 = map == null ? new HashMap() : map;
        if (tnVar != null && tnVar.mm() == 0) {
            map2.put("auto_click", Boolean.valueOf(!tnVar.htf()));
        }
        map2.put("can_query_install", Integer.valueOf(zDj ? 1 : 0));
        map2.put("url", str);
        if (zDj) {
            oby.zb zbVarYcx = oby.ycx(context, intentYcx);
            if (zbVarYcx.zb <= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("intent", intentYcx.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "f+sohS+1Z8y1Xt5Rnz+lPw==", "XvYolie5bNesQ9lW", 75);
                }
                lud.ycx(tnVar, strYcx, -3, jSONObject);
                return false;
            }
            try {
                ycx(context, tnVar, map2);
                map2.put("matched_count", Integer.valueOf(zbVarYcx.zb));
                ComponentName componentName = zbVarYcx.ycx;
                if (componentName != null) {
                    intentYcx.setComponent(componentName);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "f+sohS+1Z8y1Xt5Rnz+lPw==", "XvYolie5bNesQ9lW", 66);
                htf.sya("DeepLinkUtils", th.getMessage());
            }
        }
        try {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, strYcx, "open_url_app", map2);
            context.startActivity(intentYcx);
            xkz.ycx().ycx(map2).ycx(tnVar, strYcx);
            com.bytedance.sdk.openadsdk.dj.sya.ycx("dp_start_act_success", tnVar, strYcx, map2);
            return true;
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "f+sohS+1Z8y1Xt5Rnz+lPw==", "XvYolie5bNesQ9lW", 91);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("exception", th2.getMessage());
                jSONObject2.put("intent", intentYcx.toString());
                jSONObject2.put("can_query_install", zDj ? 1 : 0);
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "f+sohS+1Z8y1Xt5Rnz+lPw==", "XvYolie5bNesQ9lW", 97);
            }
            lud.ycx(tnVar, strYcx, -4, jSONObject2);
            if (zDj) {
                yzp.ycx(context, tnVar.kh(), tnVar, i2, strYcx, z);
            }
            return false;
        }
    }

    private static Intent ycx(Context context, String str, tn tnVar) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (tnVar != null && tnVar.oi() != null && !TextUtils.isEmpty(tnVar.oi().dj())) {
                intent.setPackage(tnVar.oi().dj());
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "f+sohS+1Z8y1Xt5Rnz+lPw==", "XOsjkBG9fcKpRMNYggU=", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
            htf.sya("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void ycx(Context context, tn tnVar, Map<String, Object> map) {
        if (tnVar != null && tnVar.mm() == 0) {
            map.put("auto_click", Boolean.valueOf(!tnVar.htf()));
        }
        map.put("can_query_install", Integer.valueOf(oby.dj(context) ? 1 : 0));
    }
}
