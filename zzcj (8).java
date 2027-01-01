package com.google.ads.interactivemedia.v3.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.ads.interactivemedia.v3.internal.zzafv;
import com.google.ads.interactivemedia.v3.internal.zzafw;
import com.google.ads.interactivemedia.v3.internal.zzafx;
import com.google.ads.interactivemedia.v3.internal.zzdx;
import com.google.ads.interactivemedia.v3.internal.zzei;
import com.google.ads.interactivemedia.v3.internal.zzey;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzfe;
import com.google.ads.interactivemedia.v3.internal.zzgb;
import com.google.ads.interactivemedia.v3.internal.zzpb;
import com.google.ads.interactivemedia.v3.internal.zzpc;
import com.google.ads.interactivemedia.v3.internal.zzph;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzqu;
import com.google.ads.interactivemedia.v3.internal.zzqz;
import com.google.ads.interactivemedia.v3.internal.zzts;
import com.google.ads.interactivemedia.v3.internal.zzuj;
import com.google.ads.interactivemedia.v3.internal.zzuy;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.bxb;
import defpackage.mqb;
import defpackage.v10;
import defpackage.zg0;
import defpackage.zu5;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"SetJavaScriptEnabled", "NewApi", "ClickableViewAccessibility"})
public final class zzcj {

    @Nullable
    private zzby zzc;
    private final zzafx zze;
    private zzpl zza = zzpl.zzf();
    private final zzdx zzf = new zzdx();
    private final Set zzg = Collections.newSetFromMap(new ConcurrentHashMap());
    private boolean zzh = false;
    private final Handler zzb = new Handler(Looper.getMainLooper());

    @Nullable
    private zzey zzd = new zzey();

    private zzcj(zzafx zzafxVar) {
        this.zze = zzafxVar;
    }

    public static zzcj zza(final Context context, JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent, final zzafx zzafxVar, ExecutorService executorService) {
        zzcj zzcjVar = new zzcj(zzafxVar);
        zzgb zzgbVar = new zzgb(Looper.myLooper());
        zu5 zu5VarZza = zzei.zza(context, executorService);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final zzuj zzujVarZze = zzuj.zze();
        zu5VarZza.addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzcc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzuj zzujVar = zzujVarZze;
                try {
                    WebView webView = new WebView(context);
                    long j = jCurrentTimeMillis;
                    zzafx zzafxVar2 = zzafxVar;
                    zzafv zzafvVarZza = zzafw.zza();
                    zzafvVarZza.zza(j);
                    zzafvVarZza.zzb(System.currentTimeMillis());
                    zzafxVar2.zze((zzafw) zzafvVarZza.zzal());
                    zzujVar.zza(webView);
                } catch (Throwable th) {
                    zzfc.zzc("WebView creation failed", th);
                    zzujVar.zzb(th);
                }
            }
        }, zzgbVar);
        zzts.zzi(zzujVarZze, new zzbw(zzcjVar, context, javaScriptNativeBridgeUriComponent), zzgbVar);
        return zzcjVar;
    }

    private final void zzp(String str, @Nullable ValueCallback valueCallback, @Nullable ValueCallback valueCallback2) {
        if (!this.zza.zza()) {
            zzfc.zzb("WebView not available at evaluateJavascript");
            return;
        }
        WebView webViewZza = ((zzcg) this.zza.zzb()).zza();
        try {
            webViewZza.evaluateJavascript(str, valueCallback);
        } catch (IllegalStateException unused) {
            webViewZza.loadUrl(str);
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(null);
            }
        }
    }

    public final zzpl zzb() {
        return this.zza;
    }

    public final zzdx zzc() {
        return this.zzf;
    }

    public final zu5 zzd(final String str) {
        final zzuj zzujVarZze = zzuj.zze();
        this.zzb.post(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzcf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzj(str, zzujVarZze);
            }
        });
        return zzujVarZze;
    }

    public final void zze(final JavaScriptMessage javaScriptMessage) {
        this.zzb.post(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzca
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzk(javaScriptMessage);
            }
        });
    }

    public final void zzf(zzby zzbyVar) {
        this.zzc = zzbyVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public final void zzg(String str, String str2) {
        JavaScriptMessage javaScriptMessageZza;
        zzey zzeyVar = this.zzd;
        if (zzeyVar == null) {
            zzfc.zzb("Received JS Message after JavaScriptWebView destroyed");
            return;
        }
        try {
            int iHashCode = str2.hashCode();
            if (iHashCode != 48) {
                if (iHashCode == 52 && str2.equals("4")) {
                    javaScriptMessageZza = zzeyVar.zzb(str);
                } else {
                    javaScriptMessageZza = null;
                }
            } else if (str2.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                javaScriptMessageZza = zzeyVar.zza(str);
            } else {
                javaScriptMessageZza = null;
            }
            String strValueOf = String.valueOf(javaScriptMessageZza);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("Received Javascript msg: ");
            sb.append(strValueOf);
            zzfc.zza(sb.toString());
            zzby zzbyVar = this.zzc;
            if (zzbyVar == null) {
                zzfc.zzb("Received JS Message without a listener.");
            } else {
                zzbyVar.zzd(javaScriptMessageZza);
            }
        } catch (IllegalArgumentException unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 104);
            sb2.append("Invalid internal message. Make sure the Google IMA SDK library is up to date. Message: ");
            sb2.append(str);
            sb2.append(", Message Type: ");
            sb2.append(str2);
            zzfc.zzb(sb2.toString());
        } catch (Exception e) {
            zzfc.zzc(v10.j(new StringBuilder(String.valueOf(str).length() + 75), "Invalid internal message. Message could not be be parsed: ", str, ", Message Type: ", str2), e);
        }
    }

    public final void zzh() {
        this.zzb.post(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzcb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzl();
            }
        });
    }

    public final void zzi(zzci zzciVar) {
        this.zzg.add(zzciVar);
        if (this.zzh) {
            zzciVar.zza();
        }
    }

    public final /* synthetic */ void zzj(String str, final zzuj zzujVar) {
        zzp(str, new ValueCallback() { // from class: com.google.ads.interactivemedia.v3.impl.zzcd
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Object obj) {
                zzujVar.zza(zzpl.zzg((String) obj));
            }
        }, new ValueCallback() { // from class: com.google.ads.interactivemedia.v3.impl.zzce
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Object obj) {
                zzujVar.zza(zzpl.zzf());
            }
        });
    }

    public final /* synthetic */ void zzk(JavaScriptMessage javaScriptMessage) {
        zzey zzeyVar;
        if (!this.zza.zza() || (zzeyVar = this.zzd) == null) {
            zzfc.zzb("Attempted to send bridge message after cleanup: ".concat(javaScriptMessage.toString()));
            return;
        }
        String strZzc = zzeyVar.zzc(javaScriptMessage);
        String string = javaScriptMessage.toString();
        StringBuilder sb = new StringBuilder(string.length() + 31 + String.valueOf(strZzc).length());
        sb.append("Sending Javascript msg: ");
        sb.append(string);
        sb.append("; URL: ");
        sb.append(strZzc);
        zzfc.zza(sb.toString());
        zzp(strZzc, null, null);
    }

    public final /* synthetic */ void zzl() {
        if (this.zza.zza()) {
            ((zzcg) this.zza.zzb()).zza().destroy();
            this.zza = zzpl.zzf();
        }
        this.zzc = null;
        this.zzd = null;
        this.zzg.clear();
    }

    public final /* synthetic */ void zzm(Context context, WebView webView, JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent) {
        String str;
        webView.setBackgroundColor(0);
        webView.getSettings().setMixedContentMode(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setOnTouchListener(this.zzf);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(webView, true);
        if (bxb.F("WEB_MESSAGE_LISTENER")) {
            try {
                Uri uriBaseUri = javaScriptNativeBridgeUriComponent.baseUri();
                String str2 = uriBaseUri.getScheme() + "://" + uriBaseUri.getHost();
                if (uriBaseUri.getPort() != -1) {
                    str2 = str2 + ":" + uriBaseUri.getPort();
                }
                mqb.b(webView, "androidWebViewCompatSender", zzqz.zzj(str2), new zzbx(this));
                str = "4";
            } catch (Throwable th) {
                zzfc.zzc("Failed to add web message listener to the WebView, falling back to use AFMA.", th);
                str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
        } else {
            str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        webView.setWebViewClient(new zzch(this, this.zze));
        zzfe zzfeVarZza = zzfe.zza(context, webView);
        Uri.Builder builderAppendQueryParameter = javaScriptNativeBridgeUriComponent.baseUri().buildUpon().appendQueryParameter("sdk_version", "a.3.38.0").appendQueryParameter("hl", javaScriptNativeBridgeUriComponent.language()).appendQueryParameter("omv", "1.5.2-google_20241009").appendQueryParameter(MBridgeConstans.DYNAMIC_VIEW_WX_APP, javaScriptNativeBridgeUriComponent.packageName());
        builderAppendQueryParameter.appendQueryParameter("mt", str);
        if (javaScriptNativeBridgeUriComponent.testingConfiguration().zza()) {
            TestingConfiguration testingConfiguration = (TestingConfiguration) javaScriptNativeBridgeUriComponent.testingConfiguration().zzb();
            zzuy zzuyVar = new zzuy();
            zzuyVar.zzb(new zzpc());
            zzuyVar.zze(new zzpb());
            builderAppendQueryParameter.appendQueryParameter(TestingConfiguration.PARAMETER_KEY, zzuyVar.zzd().zzd(testingConfiguration));
            zzqu<Integer> zzquVarForceExperimentIds = testingConfiguration.forceExperimentIds();
            if (zzquVarForceExperimentIds != null && !zzquVarForceExperimentIds.isEmpty()) {
                Iterator<Integer> it = zzquVarForceExperimentIds.iterator();
                StringBuilder sb = new StringBuilder();
                try {
                    zzph.zzb(sb, it, ",");
                    builderAppendQueryParameter.encodedFragment("deid=".concat(sb.toString()));
                } catch (IOException e) {
                    zg0.o(e);
                    return;
                }
            }
        }
        webView.loadUrl(builderAppendQueryParameter.build().toString());
        this.zza = zzpl.zzg(new zzay(webView, zzfeVarZza));
    }

    public final /* synthetic */ void zzn() {
        this.zzh = true;
        zzqu zzquVarZzk = zzqu.zzk(this.zzg);
        int size = zzquVarZzk.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zzci) zzquVarZzk.get(i2)).zza();
        }
    }

    public final /* synthetic */ void zzo(String str) {
        zzqu zzquVarZzk = zzqu.zzk(this.zzg);
        int size = zzquVarZzk.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zzci) zzquVarZzk.get(i2)).zzb(str);
        }
    }
}
