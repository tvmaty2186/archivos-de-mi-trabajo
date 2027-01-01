package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.manager.k;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class iu9 {
    public final WebActivity a;

    public iu9(WebActivity webActivity) {
        this.a = webActivity;
    }

    @JavascriptInterface
    public final void closePage(@NotNull String str) {
        Activity activityO0;
        Context contextQ0;
        str.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(new JSONObject(str).optString("page")) && (activityO0 = in7.o0(this.a)) != null && (contextQ0 = in7.q0(activityO0)) != null) {
                if (contextQ0 instanceof Activity) {
                    Activity activity = (Activity) contextQ0;
                    if (activity.isDestroyed()) {
                        return;
                    }
                    if (activity.isFinishing()) {
                        return;
                    }
                }
                activityO0.finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    @NotNull
    public final String initUser() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ve9 ve9Var = hu9.a;
        linkedHashMap.put(AppsFlyerProperties.CHANNEL, ((String) ve9Var.b).length() > 0 ? (String) ve9Var.b : "T800301");
        linkedHashMap.put("userId", xxa.a.A());
        linkedHashMap.put("taskGroup", ((String) ve9Var.c).length() > 0 ? (String) ve9Var.c : "T800301G01");
        String country_code = k.k.r().getCountry_code();
        if (country_code == null || country_code.length() == 0) {
            Locale locale = AppConfig.INSTANCE.getApplication().getResources().getConfiguration().getLocales().get(0);
            locale.getClass();
            country_code = locale.getCountry();
            country_code.getClass();
        }
        linkedHashMap.put("countryCode", country_code);
        String strS = r32.s();
        if (strS.equals("in")) {
            strS = "id";
        }
        linkedHashMap.put(Keys.Auth.LANGUAGE, strS);
        linkedHashMap.put("extra", "");
        linkedHashMap.put("time", String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("timezone", (String) ve9Var.e);
        linkedHashMap.put("sign", e94.C(String.format("channel=%s&countryCode=%s&extra=%s&language=%s&taskGroup=%s&time=%s&timezone=%s&userId=%s%s", Arrays.copyOf(new Object[]{linkedHashMap.get(AppsFlyerProperties.CHANNEL), linkedHashMap.get("countryCode"), linkedHashMap.get("extra"), linkedHashMap.get(Keys.Auth.LANGUAGE), linkedHashMap.get("taskGroup"), linkedHashMap.get("time"), linkedHashMap.get("timezone"), linkedHashMap.get("userId"), ((String) ve9Var.d).length() > 0 ? (String) ve9Var.d : "cdd136cb2497449db82b95a6e48ff7b3"}, 9))));
        String json = qc4.a.toJson(linkedHashMap);
        json.getClass();
        return json;
    }

    @JavascriptInterface
    public final void jslog(@NotNull String str) {
        str.getClass();
    }

    @JavascriptInterface
    public final void openBrowser(@NotNull String str) {
        str.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("openUrl");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            WebActivity webActivity = this.a;
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            try {
                webActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
