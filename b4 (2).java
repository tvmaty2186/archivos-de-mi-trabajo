package io.adjoe.core.net;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.AccessToken;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.do3;
import defpackage.jl5;
import defpackage.k5c;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b4 {
    public final c1 a;
    public final x1 b;
    public final ng c;
    public final cf d;

    public b4(c1 c1Var, x1 x1Var, ng ngVar, cf cfVar) {
        c1Var.getClass();
        x1Var.getClass();
        ngVar.getClass();
        cfVar.getClass();
        this.a = c1Var;
        this.b = x1Var;
        this.c = ngVar;
        this.d = cfVar;
    }

    public final void a(Activity activity, String str, HashMap map, String str2, boolean z) throws PlaytimeException {
        int i2 = 0;
        if (z) {
            StringBuilder sb = new StringBuilder();
            Set<String> setKeySet = map.keySet();
            setKeySet.getClass();
            for (String str3 : setKeySet) {
                StringBuilder sbM = do3.m(str3, '=');
                sbM.append((String) map.get(str3));
                sb.append(sbM.toString());
                i2++;
                if (i2 != map.size()) {
                    sb.append("&");
                }
            }
            Uri uri = Uri.parse(str2 + str + '?' + sb.toString());
            uri.getClass();
            activity.startActivity(new Intent("android.intent.action.VIEW", uri));
            return;
        }
        Context contextX = io.adjoe.sdk.internal.o.x(activity);
        if (contextX == null) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot deeplink because the context is null.");
            logInfo.withTag(f7.t);
            logInfo.log();
            throw PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable();
        }
        cf cfVar = this.d;
        cfVar.getClass();
        boolean z2 = cfVar.a.get("ba", false);
        cf cfVar2 = this.d;
        cfVar2.getClass();
        boolean z3 = cfVar2.a.get("config_UseHostedBundle", false);
        if (!new File((contextX.getFilesDir().getAbsolutePath() + "/adjoe/ow").concat("/index.html")).exists() && !z2 && !z3) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot deeplink because the bundle is not available.");
            logInfo2.withTag(f7.t);
            logInfo2.log();
            throw PlaytimeException.Errors.BUNDLE_NOT_AVAILABLE.m669getThrowable();
        }
        try {
            LogTag logTag = m1.a;
            l1.a(contextX);
            this.a.a = this.d.b();
            Intent intent = new Intent(contextX, (Class<?>) AdjoeActivity.class);
            intent.putExtra("bundle_path", str);
            intent.putExtra("bundle_query_map", map);
            if (str2 != null) {
                intent.putExtra("webview_url", str2);
            }
            activity.startActivity(intent);
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Error creating deeplink intent");
            LogTag logTag2 = f7.t;
            logWarn.withTag(logTag2);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo3 = ((JoeLogger) lazy.getValue()).info("Could not create deeplink Intent.");
            logInfo3.withTag(logTag2);
            logInfo3.log();
            throw new PlaytimeException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0056  */
    public final void b(Activity activity, PlaytimeCampaign playtimeCampaign) throws PlaytimeException {
        String str;
        activity.getClass();
        cf cfVar = this.d;
        cfVar.getClass();
        String str2 = cfVar.a.get("f", "");
        cf cfVar2 = this.d;
        cfVar2.getClass();
        String str3 = cfVar2.a.get("g", "");
        cf cfVar3 = this.d;
        cfVar3.getClass();
        String str4 = cfVar3.a.get("h", "");
        cf cfVar4 = this.d;
        cfVar4.getClass();
        String str5 = cfVar4.a.get("c", "");
        cf cfVar5 = this.d;
        cfVar5.getClass();
        String str6 = cfVar5.a.get("aj", "");
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        String language = Locale.getDefault().getLanguage();
        if (language != null) {
            switch (language) {
                case "de":
                case "en":
                case "es":
                case "fr":
                case "in":
                case "it":
                case "ja":
                case "ko":
                case "pl":
                case "pt":
                case "tr":
                    break;
                default:
                    language = "en";
                    break;
            }
        } else {
            language = "en";
        }
        HashMap mapM = k5c.m("SDKHash", str4, Keys.Auth.LANGUAGE, language);
        mapM.put("userUUID", str2);
        mapM.put(AccessToken.USER_ID_KEY, str3);
        mapM.put("gaid", str5);
        mapM.put("platform", "android");
        mapM.put("session_id", str6);
        if (playtimeCampaign != null && (str = playtimeCampaign.appID) != null) {
            mapM.put(MBridgeConstans.APP_ID, str);
        }
        a(activity, "legal/cb/index.html", mapM, "https://prod.adjoe.zone/", !this.b.a.get("config_EnableInAppWebViewChatbot", false));
    }

    public final void a(Activity activity, PlaytimeCampaign playtimeCampaign) throws PlaytimeException {
        activity.getClass();
        playtimeCampaign.getClass();
        String str = playtimeCampaign.appID;
        HashMap map = new HashMap();
        boolean zA = this.c.a(str);
        map.put("use_deep_link", "true");
        map.put("integration-type", "studio-deeplink");
        if (zA) {
            map.put("view_sent", "true");
        }
        String str2 = playtimeCampaign.installedAt;
        String str3 = playtimeCampaign.appID;
        if (str2 == null) {
            a(activity, jl5.h("details/campaign/", str3), map, null, false);
        } else {
            a(activity, jl5.h("details/installed-campaign/", str3), map, null, false);
        }
    }

    public final void a(Activity activity) throws PlaytimeException {
        activity.getClass();
        HashMap map = new HashMap();
        map.put("use_deep_link", "true");
        map.put("to_my_campaigns", "true");
        map.put("integration-type", "studio-deeplink");
        a(activity, "offerwall", map, null, false);
    }
}
