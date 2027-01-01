package com.facebook;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Base64;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.internal.GamingAction;
import com.facebook.internal.g1;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.st1;
import defpackage.u82;
import defpackage.yz0;
import defpackage.zy9;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class q implements o0, AdViewParentApi, InstallReferrerStateListener, com.facebook.login.u, com.facebook.login.n0 {
    public Object a;

    public q(String str, Bundle bundle) {
        Uri uriA;
        bundle = bundle == null ? new Bundle() : bundle;
        GamingAction[] gamingActionArrValues = GamingAction.values();
        ArrayList arrayList = new ArrayList(gamingActionArrValues.length);
        for (GamingAction gamingAction : gamingActionArrValues) {
            arrayList.add(gamingAction.getRawValue());
        }
        if (arrayList.contains(str)) {
            j0 j0Var = j0.a;
            uriA = g1.a(bundle, String.format("%s", Arrays.copyOf(new Object[]{"fb.gg"}, 1)), "/dialog/".concat(str));
        } else {
            uriA = g1.a(bundle, com.facebook.appevents.g.f(), j0.e() + "/dialog/" + str);
        }
        this.a = uriA;
    }

    @Override // com.facebook.o0
    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((ArrayList) this.a).add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, C.UTF8_NAME)}, 2)));
    }

    public String b(String str) {
        str.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.e eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.e) this.a;
        String strB = eVar.b("mraid.js");
        String strB2 = eVar.b("mraid-bridge.js");
        byte[] bytes = zy9.c(kotlin.text.d.u("\n        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> \n        <style> body { margin:0; padding:0; overflow:hidden; } </style>\n        ".concat(str), "<script src=\"mraid.js\"></script>", yz0.h("<script>", strB, "</script>"), false)).getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(bytes, 1);
        strEncodeToString.getClass();
        return zy9.c("\n            <script>" + strB2 + "</script>\n            <iframe id=\"adFrame\"\n                style=\"width:100vw; height:100vh; border:none;\"\n                src=\"data:text/html;base64," + strEncodeToString + "\"\n                sandbox=\"allow-scripts allow-same-origin\"\n            >\n            </iframe>\n        ");
    }

    @Override // com.facebook.login.n0
    public Activity c() {
        return (Activity) this.a;
    }

    @Override // com.facebook.ads.internal.api.AdViewParentApi
    public void onConfigurationChanged(Configuration configuration) {
        super/*android.view.View*/.onConfigurationChanged(configuration);
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i2) {
        InstallReferrerClient installReferrerClient = (InstallReferrerClient) this.a;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (i2 == 0) {
                try {
                    ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                    installReferrer.getClass();
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null && (StringsKt.M(installReferrer2, "fb", false) || StringsKt.M(installReferrer2, AccessToken.DEFAULT_GRAPH_DOMAIN, false))) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = com.facebook.appevents.k.c;
                        j0.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("install_referrer", installReferrer2).apply();
                    }
                    j0.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                } catch (RemoteException | Exception unused) {
                    return;
                }
            } else if (i2 == 2) {
                j0.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
            }
            installReferrerClient.endConnection();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // com.facebook.login.n0
    public void startActivityForResult(Intent intent, int i2) {
        ((Activity) this.a).startActivityForResult(intent, i2);
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
    }

    public q(l lVar) {
        this.a = new AtomicLong(0L);
    }

    public q(int i2) {
        switch (i2) {
            case 9:
                this.a = new Regex("^[a-z][a-z0-9]*(\\.[a-z][a-z0-9]*)+$");
                break;
            case 10:
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                u82Var.getClass();
                this.a = u82Var;
                break;
            default:
                SharedPreferences sharedPreferences = j0.a().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
                sharedPreferences.getClass();
                sharedPreferences.getClass();
                this.a = sharedPreferences;
                break;
        }
    }

    public /* synthetic */ q(Object obj) {
        this.a = obj;
    }
}
