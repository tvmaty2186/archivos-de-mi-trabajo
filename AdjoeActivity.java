package io.adjoe.sdk.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.c0;
import defpackage.cb;
import defpackage.d7b;
import defpackage.de;
import defpackage.hb;
import defpackage.hg;
import defpackage.js1;
import defpackage.k5c;
import defpackage.kd4;
import defpackage.ktb;
import defpackage.pq1;
import defpackage.qub;
import defpackage.r6b;
import defpackage.we;
import defpackage.wy4;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d6;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.g9;
import io.adjoe.core.net.ge;
import io.adjoe.core.net.h7;
import io.adjoe.core.net.k9;
import io.adjoe.core.net.md;
import io.adjoe.core.net.n7;
import io.adjoe.core.net.u4;
import io.adjoe.core.net.v;
import io.adjoe.core.net.w;
import io.adjoe.core.net.yf;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.R;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.WeakHashMap;
import kotlin.Unit;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class AdjoeActivity extends FragmentActivity {
    public static final LogTag s = f7.m;
    public static final ByteArrayInputStream t;
    public static final Map u;
    public static final WebResourceResponse v;
    public WebView b;
    public PlaytimeParams c;
    public boolean d;
    public int e;
    public RelativeLayout f;
    public ProgressBar g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f3095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f3096i;
    public io.adjoe.core.net.f j;
    public cf m;
    public z4 n;
    public ValueCallback o;
    public String p;
    public HashMap q;
    public String r;
    public final Timer a = new Timer();
    public boolean k = false;
    public boolean l = false;

    static {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("".getBytes());
        t = byteArrayInputStream;
        u = Collections.EMPTY_MAP;
        v = a("text/plain", 204, "No content", k5c.m(OSSHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, Marker.ANY_MARKER, OSSHeaders.ACCESS_CONTROL_ALLOW_HEADERS, Marker.ANY_MARKER), byteArrayInputStream);
    }

    public static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            URI uri = new URI(str);
            return uri.isAbsolute() && !uri.isOpaque() && uri.getScheme().equals("https") && uri.getHost() != null && uri.getHost().equals("adjoeofferwallbundle.androidplatform.net") && !uri.getPath().contains("..");
        } catch (Exception e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("validateRequestURL: Could not validate webview URL");
            logError.withError(e);
            logError.withTag(s);
            logError.log();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01cb  */
    public final String a(Context context) throws PlaytimeException {
        String string;
        String str = this.r;
        if (str != null) {
            return a(Uri.parse(str).buildUpon().build());
        }
        if (d()) {
            return a(Uri.parse((String) this.m.a(CampaignEx.JSON_KEY_AD_AL, String.class, "")));
        }
        PlaytimeParams playtimeParams = this.c;
        int i2 = this.e;
        boolean z = this.d;
        try {
            string = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            string = "Adjoe";
        }
        String str2 = (String) this.m.a("c", String.class, null);
        String str3 = (String) this.m.a("h", String.class, null);
        String str4 = (String) this.m.a("bb", String.class, null);
        String str5 = (String) this.m.a("bc", String.class, null);
        if (str2 == null || str3 == null) {
            throw new PlaytimeException("Encountered device error while loading offerwall.");
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://adjoeofferwallbundle.androidplatform.net").buildUpon();
        Playtime playtime = Playtime.INSTANCE;
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("adjoe-sdk-version", String.valueOf(40502200)).appendQueryParameter("adjoe-sdk-pre-release-version", String.valueOf(0)).appendQueryParameter("adjoe-sdk-version-name", "4.5.2").appendQueryParameter("adjoe-android-api-level", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("adjoe-api-key", str3).appendQueryParameter("adjoe-device-id", str2).appendQueryParameter("adjoe-device-id-hash", o.c(str2)).appendQueryParameter("adjoe-base-url", "https://prod.adjoe.zone/v1").appendQueryParameter("adjoe-app-id", context.getPackageName()).appendQueryParameter("adjoe-app-name", string).appendQueryParameter("adjoe-app-version", String.valueOf(o.k(context))).appendQueryParameter("adjoe-build", "release").appendQueryParameter("adjoe-bundle-version", String.valueOf(((Integer) ((cf) z3.Z.getValue()).a("n", Integer.class, 0)).intValue()));
        String str6 = playtimeParams.uaNetwork;
        if (str6 == null) {
            str6 = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("adjoe-subid1", str6);
        String str7 = playtimeParams.uaChannel;
        if (str7 == null) {
            str7 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("adjoe-subid2", str7);
        String str8 = playtimeParams.uaNetwork;
        if (str8 == null) {
            str8 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("adjoe-ua-network", str8);
        String str9 = playtimeParams.uaChannel;
        if (str9 == null) {
            str9 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("adjoe-ua-channel", str9);
        String str10 = playtimeParams.uaSubPublisherCleartext;
        if (str10 == null) {
            str10 = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("adjoe-ua-sub-publisher-cleartext", str10);
        String str11 = playtimeParams.uaSubPublisherEncrypted;
        if (str11 == null) {
            str11 = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("adjoe-ua-sub-publisher-encrypted", str11);
        String str12 = playtimeParams.placement;
        if (str12 == null) {
            str12 = "";
        }
        Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("adjoe-placement", str12);
        String str13 = playtimeParams.promotionTag;
        Uri.Builder builderAppendQueryParameter9 = builderAppendQueryParameter8.appendQueryParameter("adjoe-promotion-tag", str13 != null ? str13 : "").appendQueryParameter("adjoe-device-type", o.e(context)).appendQueryParameter("adjoe-device-name", Build.DEVICE).appendQueryParameter("adjoe-test-group", String.valueOf(o.b(str2))).appendQueryParameter("adjoe-suppress-campaign-cutoff", String.valueOf(z)).appendQueryParameter("adjoe-jump-location", String.valueOf(i2)).appendQueryParameter("adjoe-user-uuid", (String) this.m.a("f", String.class, null));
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
        return a(builderAppendQueryParameter9.appendQueryParameter("adjoe-user-lang", language).appendQueryParameter("adjoe-external-user-id", (String) this.m.a("g", String.class, null)).appendQueryParameter("adjoe-tos-accepted", String.valueOf(this.m.a("i", Boolean.class, Boolean.FALSE))).appendQueryParameter("adjoe-gender", str4).appendQueryParameter("adjoe-day-of-birth", str5).appendQueryParameter("adjoe-target-sdk-version", String.valueOf(o.o(context))).appendQueryParameter("adjoe-session-id", (String) this.m.a("aj", String.class, null)).appendQueryParameter("adjoe-sdk-wrapper", ge.a()).appendQueryParameter("adjoe-device-marketing-name", Build.BRAND + " " + Build.MODEL).build());
    }

    public final void b(Context context) {
        if (d() && !o.p(context)) {
            c();
            this.b.loadDataWithBaseURL(null, b(), "text/html", C.UTF8_NAME, null);
            return;
        }
        try {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("loadUrl");
            logTrace.withTag(s);
            logTrace.log();
            if (!((Boolean) this.m.a("ba", Boolean.class, Boolean.FALSE)).booleanValue()) {
                this.b.loadUrl(a(context));
                return;
            }
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            WebView webView = this.b;
            if (webView != null) {
                webView.setVisibility(8);
            }
            IntentFilter intentFilter = new IntentFilter("io.adjoe.sdk.DOWNLOAD_PROGRESS");
            io.adjoe.core.net.f fVar = new io.adjoe.core.net.f(this);
            this.j = fVar;
            pq1.registerReceiver(context, fVar, intentFilter, 4);
        } catch (PlaytimeException e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Exception while loading bundle");
            logError.withError(e);
            logError.withTag(s);
            logError.log();
        }
    }

    public final boolean d() {
        return ((Boolean) this.m.a("config_UseHostedBundle", Boolean.class, Boolean.FALSE)).booleanValue() && !((String) this.m.a(CampaignEx.JSON_KEY_AD_AL, String.class, "")).isEmpty();
    }

    public final void e() {
        try {
            String originalUrl = this.b.getOriginalUrl();
            if (originalUrl == null || originalUrl.isEmpty()) {
                return;
            }
            if (!originalUrl.startsWith("data:text/html")) {
                this.b.loadUrl(originalUrl);
            } else {
                j();
                c(getApplicationContext());
            }
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception in refreshPage");
            logWarn.withError(th);
            logWarn.withTag(s);
            logWarn.log();
        }
    }

    public final void f() {
        runOnUiThread(new defpackage.z4(this, 4));
    }

    public final void g() {
        try {
            if (this.f3096i == null) {
                this.f3096i = new v();
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Register package install receiver");
            logDebug.withTag(s);
            logDebug.log();
            pq1.registerReceiver(getApplicationContext(), this.f3096i, intentFilter, 2);
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception in registerBroadcastReceivers");
            logWarn.withError(e);
            logWarn.withTag(s);
            logWarn.log();
        }
    }

    public final void h() {
        int color;
        this.c = w.a();
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("adjoe params is not null");
        logTrace.withTag(s);
        logTrace.log();
        this.d = getIntent().getBooleanExtra("suppress-campaign-cutoff", false);
        this.e = getIntent().getIntExtra("adjoe-location", 0);
        setContentView(R.layout.adjoe_sdk_activity);
        View viewFindViewById = findViewById(R.id.main);
        de deVar = new de(19);
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(viewFindViewById, deVar);
        try {
            color = Color.parseColor(((String) this.m.a("config_bundle_highlight_color", String.class, "#DC9F08")).trim().toLowerCase(Locale.ROOT).replace("0x", SubSlotAdStatusManager.SPLIT_S));
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("couldn't parse bundle_highlight_color");
            logWarn.withData("hexColour", null);
            logWarn.withError(e);
            logWarn.withTag(s);
            logWarn.log();
            color = -16776961;
        }
        this.b = (WebView) findViewById(R.id.webView);
        this.f = (RelativeLayout) findViewById(R.id.adjoe_webview_spinner_container);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.adjoe_webview_spinner);
        this.g = progressBar;
        Drawable drawableMutate = progressBar.getIndeterminateDrawable().mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawableMutate.setColorFilter(color, mode);
        this.g.getProgressDrawable().mutate().setColorFilter(color, mode);
        i();
        this.f3095h = (FrameLayout) findViewById(R.id.playtime_webview_container);
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Launched AdjoeActivity for the offerwall.");
        logInfo.withTag(s);
        logInfo.log();
    }

    public final void i() {
        Context applicationContext = getApplicationContext();
        boolean zBooleanValue = ((Boolean) this.m.a("ba", Boolean.class, Boolean.FALSE)).booleanValue();
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.b, true);
        this.b.getSettings().setAllowContentAccess(false);
        this.b.getSettings().setAllowFileAccess(false);
        this.b.getSettings().setJavaScriptEnabled(true);
        this.b.getSettings().setDomStorageEnabled(true);
        this.b.getSettings().setDatabaseEnabled(true);
        this.b.setWebViewClient(new io.adjoe.core.net.a(this, applicationContext));
        this.b.setWebChromeClient(new io.adjoe.core.net.b(this));
        this.b.addJavascriptInterface(new io.adjoe.core.net.n(this, applicationContext), "Adjoe");
        if (zBooleanValue) {
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            WebView webView = this.b;
            if (webView != null) {
                webView.setVisibility(8);
            }
            IntentFilter intentFilter = new IntentFilter("io.adjoe.sdk.DOWNLOAD_PROGRESS");
            io.adjoe.core.net.f fVar = new io.adjoe.core.net.f(this);
            this.j = fVar;
            pq1.registerReceiver(applicationContext, fVar, intentFilter, 4);
        } else {
            try {
                c(applicationContext);
            } catch (Exception e) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Exception while loading bundle");
                logError.withError(e);
                logError.withTag(s);
                logError.log();
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Device error while loading offerwall");
                logInfo.withTag(s);
                logInfo.log();
                finish();
            }
        }
        String userAgentString = this.b.getSettings().getUserAgentString();
        this.m.a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, userAgentString);
        if (this.m.a("AJDOE_BROWSER_USER_AGENT", String.class, null) == null) {
            this.m.a("AJDOE_BROWSER_USER_AGENT", userAgentString);
        }
    }

    public final void j() {
        if (this.f.getVisibility() != 0) {
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            this.g.setIndeterminate(true);
            WebView webView = this.b;
            if (webView != null) {
                webView.setVisibility(4);
            }
            FrameLayout frameLayout = this.f3095h;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
        }
    }

    public final void k() {
        try {
            if (this.j != null) {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Unregister download progress receiver");
                logDebug.withTag(s);
                logDebug.log();
                getApplicationContext().unregisterReceiver(this.j);
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception in unregisterDownloadReceiver");
            logWarn.withError(e);
            logWarn.withTag(s);
            logWarn.log();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 1) {
            if (this.o == null) {
                return;
            }
            Uri data = (intent == null || i3 != -1) ? null : intent.getData();
            Uri[] uriArr = {data};
            if (data == null) {
                uriArr = null;
            }
            this.o.onReceiveValue(uriArr);
            this.o = null;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        WebView webView = this.b;
        if (webView == null || !webView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.b.goBack();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        getApplicationContext();
        super.onCreate(bundle);
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Launching AdjoeActivity for the offerwall.");
        logInfo.withTag(s);
        logInfo.log();
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            this.n = (z4) z3.G.getValue();
            this.m = (cf) z3.Z.getValue();
            this.p = getIntent().getStringExtra("bundle_path");
            if (Build.VERSION.SDK_INT >= 33) {
                this.q = (HashMap) getIntent().getSerializableExtra("bundle_query_map", HashMap.class);
            } else {
                this.q = (HashMap) getIntent().getSerializableExtra("bundle_query_map");
            }
            this.r = getIntent().getStringExtra("webview_url");
            if (this.p == null) {
                this.p = "";
            }
            if (this.q == null) {
                this.q = new HashMap();
            }
            char c = ((Integer) this.m.a("m", Integer.class, 0)).intValue() == 1 ? (char) 2 : (char) 1;
            int iIntValue = ((Integer) this.m.a("config_ForceOrientation", Integer.class, 0)).intValue();
            this.k = c == 2;
            if (iIntValue == 1) {
                setRequestedOrientation(1);
            } else if (iIntValue == 2) {
                setRequestedOrientation(0);
            }
            h();
            a();
        } catch (Exception e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Exception while launching AdjoeActivity for the offerwall.");
            logError.withError(e);
            logError.withTag(s);
            logError.log();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        try {
            if (this.f3096i != null) {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Unregister package install receiver");
                logDebug.withTag(s);
                logDebug.log();
                getApplicationContext().unregisterReceiver(this.f3096i);
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception in unregisterPackageInstallerReceiver");
            logWarn.withError(e);
            logWarn.withTag(s);
            logWarn.log();
        }
        k();
        b("document.onAndroidDestroy && document.onAndroidDestroy();");
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Offerwall closed.");
        logInfo.withTag(s);
        logInfo.log();
        if (this.l || Playtime.getCatalogListener() == null) {
            return;
        }
        this.l = true;
        Playtime.getCatalogListener().onCatalogClosed("offerwall");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        b("document.onAndroidPause && document.onAndroidPause();");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (i2 == 111) {
            g9.a(new we(this, 2, strArr, iArr));
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        b("document.onAndroidRestart && document.onAndroidRestart();");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            g();
            String stringExtra = getIntent().getStringExtra("source");
            if (stringExtra != null && stringExtra.equals("usage_screen")) {
                this.n.a(getApplicationContext(), new c9("usage_permission_activity_resumed", d9.USER));
            }
            b("document.onAndroidResume && document.onAndroidResume();");
            this.n.a(getApplicationContext(), new c9("adjoe_activity_shown", d9.PUBLISHER));
        } catch (Exception e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Exception in onResume");
            logError.withError(e);
            logError.withTag(s);
            logError.log();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        b("document.onAndroidStart && document.onAndroidStart();");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.a.cancel();
        b("document.onAndroidStop && document.onAndroidStop();");
    }

    public static void c(WeakReference weakReference, Context context) {
        try {
            k9.a(z3.b().a, InitType.IMPLICIT, new c0(4, weakReference, context), new cb(6));
        } catch (Exception e) {
            kd4.k(e);
        }
    }

    public final void c() {
        if (this.f.getVisibility() != 8) {
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.g.setIndeterminate(false);
            WebView webView = this.b;
            if (webView != null) {
                webView.setVisibility(0);
            }
            FrameLayout frameLayout = this.f3095h;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        }
    }

    public final void c(Context context) {
        WeakReference weakReference = new WeakReference(this);
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Loading the offerwall.");
        logInfo.withTag(s);
        logInfo.log();
        j();
        if (!d6.a) {
            b(context);
        } else {
            g9.a().execute(new hg(weakReference, context, 1));
        }
    }

    public final void b(String str) {
        if (str == null || this.b == null) {
            return;
        }
        this.b.evaluateJavascript(js1.o("try {", str, "} catch (err) {}").toString(), null);
    }

    public static Unit b(WeakReference weakReference, Context context) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("init in AdjoeActivity was successful");
        logTrace.withTag(s);
        logTrace.log();
        ((JoExecutorScope) g9.a.getValue()).ui.execute(new hg(weakReference, context, 0));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String b() {
        try {
            InputStream inputStreamOpen = getAssets().open("no_internet.html");
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                    String string = sb.toString();
                    bufferedReader.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    return string;
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                throw th4;
            }
        } catch (IOException e) {
            e.printStackTrace();
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Error loading no_internet.html");
            logTrace.withTag(s);
            logTrace.log();
            return "<!DOCTYPE html><html><head><style>body { font-family: Arial, sans-serif; text-align: center; padding: 50px; }h1 { color: #333; }p { color: #666; }</style></head><body><h1>No Internet Connection</h1><p>Please check your network settings and try again.</p></body></html>";
        }
    }

    public static Unit a(Exception exc) {
        JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Error on sending options");
        logError.withTag(s);
        logError.log();
        return null;
    }

    public static WebResourceResponse a(String str, int i2, String str2, Map map, InputStream inputStream) {
        return new WebResourceResponse(str, "utf-8", i2, str2, map, inputStream);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r1.equals("/v1/support/sdk") != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.webkit.WebResourceResponse a(java.lang.String r5) {
        /*
            boolean r0 = io.adjoe.core.net.Cif.a(r5)
            if (r0 == 0) goto L9
            android.webkit.WebResourceResponse r5 = io.adjoe.sdk.internal.AdjoeActivity.v
            return r5
        L9:
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L7d
            java.lang.String r0 = r5.getHost()     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = r5.getPath()     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = r5.getScheme()     // Catch: java.lang.Exception -> L7d
            java.lang.String[] r2 = new java.lang.String[]{r0, r1, r5}     // Catch: java.lang.Exception -> L7d
            boolean r2 = io.adjoe.core.net.Cif.a(r2)     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L26
            android.webkit.WebResourceResponse r5 = io.adjoe.sdk.internal.AdjoeActivity.v     // Catch: java.lang.Exception -> L7d
            return r5
        L26:
            java.util.Locale r2 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L7d
            java.lang.String r2 = r0.toLowerCase(r2)     // Catch: java.lang.Exception -> L7d
            java.lang.String r3 = "adjoe.zone"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L7d
            r3 = 0
            if (r2 != 0) goto L36
            return r3
        L36:
            java.lang.String r2 = "https://prod.adjoe.zone/"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7d
            r4.<init>()     // Catch: java.lang.Exception -> L7d
            r4.append(r5)     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = "://"
            r4.append(r5)     // Catch: java.lang.Exception -> L7d
            r4.append(r0)     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Exception -> L7d
            boolean r5 = r2.equals(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L63
            java.lang.String r5 = "/v1/user/"
            boolean r5 = r1.startsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L63
            java.lang.String r5 = "event"
            boolean r5 = r1.endsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L63
            return r3
        L63:
            java.lang.String r5 = "/legal/"
            boolean r5 = r1.startsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 != 0) goto L7c
            java.lang.String r5 = "/revoke-consent"
            boolean r5 = r1.endsWith(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L74
            goto L7c
        L74:
            java.lang.String r5 = "/v1/support/sdk"
            boolean r5 = r1.equals(r5)     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L9b
        L7c:
            return r3
        L7d:
            r5 = move-exception
            kotlin.Lazy r0 = io.adjoe.core.net.e7.a
            java.lang.Object r0 = r0.getValue()
            io.adjoe.logger.JoeLogger r0 = (io.adjoe.logger.JoeLogger) r0
            java.lang.String r1 = "Exception in handling WebView Request."
            io.adjoe.logger.JoeLogger$Log r0 = r0.error(r1)
            r0.withError(r5)
            io.adjoe.logger.LogTag r5 = io.adjoe.sdk.internal.AdjoeActivity.s
            io.adjoe.logger.LogTag[] r5 = new io.adjoe.logger.LogTag[]{r5}
            r0.withTag(r5)
            r0.log()
        L9b:
            android.webkit.WebResourceResponse r5 = io.adjoe.sdk.internal.AdjoeActivity.v
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AdjoeActivity.a(java.lang.String):android.webkit.WebResourceResponse");
    }

    public final void a() {
        if (Build.VERSION.SDK_INT < 33 || pq1.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") == 0 || ((Boolean) this.m.a("config_DisableNotificationPermissionRequest", Boolean.class, Boolean.FALSE)).booleanValue()) {
            return;
        }
        c9 c9Var = new c9("notification_permission_shown", d9.USER);
        z4 z4Var = this.n;
        z4Var.getClass();
        z4Var.a(this, c9Var, null);
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 111);
    }

    public final Unit a(String[] strArr, int[] iArr) {
        c9 c9Var;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            int i3 = iArr[i2];
            if ("android.permission.POST_NOTIFICATIONS".equals(str)) {
                if (i3 == 0) {
                    c9Var = new c9("notification_permission_accepted", d9.USER);
                } else {
                    c9Var = new c9("notification_permission_rejected", d9.USER);
                }
                z4 z4Var = this.n;
                z4Var.getClass();
                z4Var.a(this, c9Var, null);
            }
        }
        return null;
    }

    public static /* synthetic */ void a(WeakReference weakReference, Context context) {
        AdjoeActivity adjoeActivity = (AdjoeActivity) weakReference.get();
        if (adjoeActivity == null || adjoeActivity.isDestroyed()) {
            return;
        }
        adjoeActivity.b(context);
    }

    public final String a(Uri uri) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String[] strArrSplit = this.p.split("/");
        for (String str : this.q.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) this.q.get(str));
        }
        for (String str2 : strArrSplit) {
            builderBuildUpon.appendPath(str2);
        }
        if (!d() && this.p.isEmpty()) {
            builderBuildUpon.appendPath("index.html");
        }
        return builderBuildUpon.toString();
    }

    public final void a(md mdVar, String str) {
        try {
            if (h7.a == null) {
                h7.a = new h7(getApplicationContext());
            }
            WeakReference weakReference = h7.b;
            if (weakReference == null || weakReference.get() == null || h7.b.isEnqueued()) {
                h7.b = new WeakReference(this);
            }
            h7 h7Var = h7.a;
            String str2 = mdVar.a;
            h7Var.getClass();
            h7.a(str2, str);
            if (mdVar.c.booleanValue()) {
                if (!yf.a(this, mdVar.b)) {
                    HashMap map = new HashMap();
                    map.put("ClickAppId", str);
                    c9 c9Var = new c9("campaign_s2s_click_open_browser_failed", d9.USER, new HashMap(), map, null);
                    z4 z4Var = this.n;
                    z4Var.getClass();
                    z4Var.a(this, c9Var, null);
                }
            } else {
                ((n7) z3.X.getValue()).a(mdVar.d, mdVar.b, new hb(1, this, str));
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception in handleS2sClickResponse");
            logWarn.withError(e);
            logWarn.withTag(s);
            logWarn.log();
        }
        runOnUiThread(new io.adjoe.core.net.d(this, str));
    }

    public final void a(String str, String str2, String str3, Exception exc) {
        try {
            u4 u4Var = new u4("s2s_tracking");
            u4Var.e = "Error executing Tracking link from offerwall";
            str.getClass();
            u4Var.b.put("s2sClickUrl", str);
            str2.getClass();
            u4Var.b.put("creativeSetUUID", str2);
            u4Var.f = exc;
            u4Var.a();
            yf.b(this, "market://details?id=".concat(str3));
            runOnUiThread(new io.adjoe.core.net.d(this, str3));
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception in handleS2sClickError");
            logWarn.withError(e);
            logWarn.withTag(s);
            logWarn.log();
        }
    }

    public static ktb a(View view, ktb ktbVar) {
        wy4 wy4VarF = ktbVar.a.f(7);
        view.setPadding(wy4VarF.a, wy4VarF.b, wy4VarF.c, wy4VarF.d);
        return ktbVar;
    }

    public final Unit a(String str, Boolean bool) {
        if (!bool.booleanValue()) {
            c9 c9Var = new c9("campaign_s2s_click", d9.USER, new HashMap(), qub.l("ClickAppId", str), null);
            z4 z4Var = this.n;
            z4Var.getClass();
            z4Var.a(this, c9Var, null);
        }
        return Unit.a;
    }
}
