package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.BaseRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.api.signals.SecureSignals;
import com.google.ads.interactivemedia.v3.impl.data.GsonAdsRequest;
import com.google.ads.interactivemedia.v3.impl.data.IdentifierInfo;
import com.google.ads.interactivemedia.v3.impl.data.InstrumentationData;
import com.google.ads.interactivemedia.v3.impl.data.MarketAppInfo;
import com.google.ads.interactivemedia.v3.impl.data.SecureSignalsData;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.ads.interactivemedia.v3.impl.data.VideoEnvironmentData;
import com.google.ads.interactivemedia.v3.impl.data.WebViewInitData;
import com.google.ads.interactivemedia.v3.internal.zzafv;
import com.google.ads.interactivemedia.v3.internal.zzafw;
import com.google.ads.interactivemedia.v3.internal.zzafx;
import com.google.ads.interactivemedia.v3.internal.zzdy;
import com.google.ads.interactivemedia.v3.internal.zzef;
import com.google.ads.interactivemedia.v3.internal.zzeg;
import com.google.ads.interactivemedia.v3.internal.zzep;
import com.google.ads.interactivemedia.v3.internal.zzet;
import com.google.ads.interactivemedia.v3.internal.zzev;
import com.google.ads.interactivemedia.v3.internal.zzfa;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzfe;
import com.google.ads.interactivemedia.v3.internal.zzfg;
import com.google.ads.interactivemedia.v3.internal.zzfw;
import com.google.ads.interactivemedia.v3.internal.zzfx;
import com.google.ads.interactivemedia.v3.internal.zzga;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzpn;
import com.google.ads.interactivemedia.v3.internal.zzps;
import com.google.ads.interactivemedia.v3.internal.zzqu;
import com.google.ads.interactivemedia.v3.internal.zzts;
import com.google.ads.interactivemedia.v3.internal.zzub;
import com.google.ads.interactivemedia.v3.internal.zzuh;
import com.google.ads.interactivemedia.v3.internal.zzuj;
import defpackage.do3;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzan implements AdsLoader {
    final zzet zza;
    private final Context zzb;
    private final zzuj zzc;
    private final zzbv zzd;
    private final zzbq zze;
    private zzcu zzi;
    private final zzbt zzj;
    private final BaseDisplayContainer zzk;
    private final zzfg zzl;
    private final zzfw zzm;
    private final zzga zzn;
    private final zzfx zzo;
    private final zzub zzp;
    private final TestingConfiguration zzq;
    private final zzep zzr;
    private zzeg zzs;
    private final List zzf = Collections.synchronizedList(new ArrayList(1));
    private final Map zzg = new HashMap();
    private final Map zzh = new HashMap();
    private zzpl zzt = zzpl.zzf();

    public zzan(zzbv zzbvVar, Context context, ImaSdkSettings imaSdkSettings, BaseDisplayContainer baseDisplayContainer, zzfa zzfaVar, ExecutorService executorService) {
        this.zzd = zzbvVar;
        this.zzb = context;
        this.zzj = imaSdkSettings == null ? new zzbt() : (zzbt) imaSdkSettings;
        this.zzk = baseDisplayContainer;
        zzub zzubVarZzb = zzuh.zzb(executorService);
        this.zzp = zzubVarZzb;
        TestingConfiguration testingConfig = imaSdkSettings.getTestingConfig();
        this.zzq = testingConfig;
        zzet zzetVar = new zzet(zzbvVar, zzfaVar);
        this.zza = zzetVar;
        this.zze = new zzbq(zzetVar);
        this.zzr = new zzep(context, zzubVarZzb, zzetVar, imaSdkSettings, testingConfig, zzbvVar.zzb());
        baseDisplayContainer.claim();
        this.zzl = new zzfg(context, zzubVarZzb, zzetVar, testingConfig);
        this.zzm = new zzfw(context, zzubVarZzb, zzetVar);
        zzga zzgaVarZza = zzga.zza(context, zzubVarZzb, testingConfig, zzetVar);
        this.zzn = zzgaVarZza;
        this.zzo = new zzfx(zzbvVar, zzgaVarZza, baseDisplayContainer.getAdContainer(), zzbvVar.zzc());
        this.zzc = zzuj.zze();
        zzbvVar.zzf(new zzv(this));
    }

    public static zzan zza(zzev zzevVar, Context context, ImaSdkSettings imaSdkSettings, BaseDisplayContainer baseDisplayContainer, zzfa zzfaVar) {
        final zzan zzanVar = new zzan(zzevVar.zzc(), context, imaSdkSettings, baseDisplayContainer, zzfaVar, zzevVar.zze());
        zzevVar.zzc().zzb().addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzaj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzan.zzg(this.zza);
            }
        }, zzevVar.zze());
        return zzanVar;
    }

    public static Object zze(Future future) {
        if (future != null) {
            try {
                return zzts.zzj(future);
            } catch (Exception e) {
                zzfc.zzc("Error during initialization", e);
            } catch (Throwable th) {
                zzfc.zzc("Error during initialization", new Exception(th));
                return null;
            }
        }
        return null;
    }

    public static Object zzf(Future future, Object obj) {
        return zzpl.zzh(zze(future)).zzc(obj);
    }

    public static /* synthetic */ void zzg(zzan zzanVar) {
        List<String> list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            WebViewInitData webViewInitData = (WebViewInitData) zzanVar.zzd.zzb().get();
            WebViewInitData.JavaScriptNativeBridgeInitData javaScriptNativeBridgeInitData = webViewInitData.initData;
            Boolean bool = javaScriptNativeBridgeInitData.enableInstrumentation;
            if (bool != null) {
                zzanVar.zza.zzi(bool.booleanValue());
            }
            Integer num = javaScriptNativeBridgeInitData.espAdapterTimeoutMs;
            if (num != null && (list = javaScriptNativeBridgeInitData.espAdapters) != null) {
                zzfw zzfwVar = zzanVar.zzm;
                zzfwVar.zza(list, num);
                zzfwVar.zzb();
            }
            zzanVar.zzl.zza(javaScriptNativeBridgeInitData.platformSignalCollectorTimeoutMs);
            zzbv zzbvVar = zzanVar.zzd;
            Context context = zzanVar.zzb;
            zzub zzubVar = zzanVar.zzp;
            zzef zzefVarZza = zzef.zza(javaScriptNativeBridgeInitData);
            zzet zzetVar = zzanVar.zza;
            zzeg zzegVar = new zzeg(zzbvVar, context, zzubVar, zzefVarZza, zzetVar);
            zzanVar.zzs = zzegVar;
            zzegVar.zza();
            com.google.ads.interactivemedia.omid.library.adsession.zzj zzjVarZzb = webViewInitData.omidInitializer.zzb();
            BaseDisplayContainer baseDisplayContainer = zzanVar.zzk;
            ViewGroup adContainer = baseDisplayContainer.getAdContainer();
            zzba zzbaVar = (zzba) baseDisplayContainer;
            Set setZzb = zzbaVar.zzb();
            Boolean bool2 = webViewInitData.initData.enableOmidJsManagedSessions;
            zzcu zzcuVarZzc = (bool2 == null || !bool2.booleanValue() || zzjVarZzb == null) ? zzcl.zzc(zzbvVar, webViewInitData.webView, webViewInitData.omidInitializer, adContainer, setZzb) : zzck.zzc(zzjVarZzb, adContainer, setZzb);
            zzbaVar.zzc(zzcuVarZzc);
            zzanVar.zzi = zzcuVarZzc;
            zzetVar.zzb().zzb(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            zzanVar.zzc.zza(new zzav(webViewInitData, new zzaa(zzanVar, webViewInitData.webView)));
        } catch (InterruptedException | ExecutionException e) {
            zzanVar.zzc.zzb(e);
            zzanVar.zze.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "core component initialization failed")));
        }
    }

    private final String zzv() {
        TestingConfiguration testingConfiguration = this.zzq;
        if (testingConfiguration == null || !testingConfiguration.ignoreStrictModeFalsePositives()) {
            return UUID.randomUUID().toString();
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
        String string = UUID.randomUUID().toString();
        StrictMode.setThreadPolicy(threadPolicy);
        return string;
    }

    private final String zzw() {
        return do3.j("android", Build.VERSION.RELEASE, ":3.38.0:", this.zzb.getPackageName());
    }

    private final VideoEnvironmentData zzx() {
        NetworkCapabilities networkCapabilities;
        Integer numValueOf;
        Map<String, String> featureFlags;
        boolean z;
        Context context = this.zzb;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                numValueOf = Integer.valueOf(networkCapabilities.getLinkDownstreamBandwidthKbps());
            }
            featureFlags = this.zzj.getFeatureFlags();
            z = false;
            if (featureFlags != null && featureFlags.get("NATIVE_UI") != null) {
                z = true;
            }
            if (numValueOf == null || z) {
                return VideoEnvironmentData.create(numValueOf, z);
            }
            return null;
        }
        zzfc.zzb("Host application doesn't have ACCESS_NETWORK_STATE permission");
        numValueOf = null;
        featureFlags = this.zzj.getFeatureFlags();
        z = false;
        if (featureFlags != null) {
            z = true;
        }
        if (numValueOf == null) {
        }
        return VideoEnvironmentData.create(numValueOf, z);
    }

    private final MarketAppInfo zzy() {
        ActivityInfo activityInfo;
        PackageManager packageManager = this.zzb.getPackageManager();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.ads.interactivemedia.v3")), 65536);
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(activityInfo.packageName, 0);
            if (packageInfo != null) {
                return MarketAppInfo.create(packageInfo.versionCode, activityInfo.packageName);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static final boolean zzz(zzfe zzfeVar) {
        return zzfeVar.zzb() != null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zze.zza(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final void addAdsLoadedListener(AdsLoader.AdsLoadedListener adsLoadedListener) {
        this.zzf.add(adsLoadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final void contentComplete() {
        this.zzd.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsLoader, JavaScriptMessage.MsgType.contentComplete, Marker.ANY_MARKER, null, null));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final /* synthetic */ ImaSdkSettings getSettings() {
        return this.zzj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final void release() {
        this.zzk.destroy();
        this.zzd.zzi();
        this.zzg.clear();
        this.zzf.clear();
        this.zze.zzc();
        this.zzh.clear();
        this.zza.zzf();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zze.zzb(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final void removeAdsLoadedListener(AdsLoader.AdsLoadedListener adsLoadedListener) {
        this.zzf.remove(adsLoadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final void requestAds(AdsRequest adsRequest) {
        zzpn.zzf(adsRequest, "AdsRequest cannot be null");
        boolean z = true;
        if (zzps.zzb(adsRequest.getAdTagUrl()) && zzps.zzb(adsRequest.getAdsResponse())) {
            z = false;
        }
        zzpn.zzb(z, "Either ad tag url or ads response must non-null and non empty");
        zzpn.zzb(this.zzk instanceof AdDisplayContainer, "AdsLoader must be constructed with AdDisplayContainer");
        if (this.zzt.zza()) {
            this.zze.zzd((AdErrorEvent) this.zzt.zzb());
            return;
        }
        String strZzv = zzv();
        long jCurrentTimeMillis = System.currentTimeMillis();
        adsRequest.zzb(jCurrentTimeMillis);
        zzts.zzi(this.zzc, new zzw(this, adsRequest, strZzv), this.zzp);
        this.zza.zzc(strZzv).zzd(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public final String requestStream(StreamRequest streamRequest) {
        zzpn.zzf(streamRequest, "StreamRequest cannot be null");
        zzpn.zzb(this.zzk instanceof StreamDisplayContainer, "AdsLoader must be constructed with StreamDisplayContainer");
        if (this.zzt.zza()) {
            this.zze.zzd((AdErrorEvent) this.zzt.zzb());
            return "";
        }
        String strZzv = zzv();
        long jCurrentTimeMillis = System.currentTimeMillis();
        streamRequest.zzb(jCurrentTimeMillis);
        zzts.zzi(this.zzc, new zzx(this, streamRequest, strZzv), this.zzp);
        this.zza.zzc(strZzv).zzd(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
        return strZzv;
    }

    public final zu5 zzb(final BaseRequest baseRequest, final WebViewInitData.JavaScriptNativeBridgeInitData javaScriptNativeBridgeInitData, String str) {
        zzet zzetVar = this.zza;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final zzafx zzafxVarZzc = zzetVar.zzc(str);
        final zu5 zu5VarZza = this.zzr.zza(baseRequest, this.zzs, str);
        Runnable runnable = new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzab
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzafxVarZzc.zzi(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            }
        };
        zzub zzubVar = this.zzp;
        zu5VarZza.addListener(runnable, zzubVar);
        final zu5 zu5VarSubmit = zzubVar.submit(new Callable() { // from class: com.google.ads.interactivemedia.v3.impl.zzac
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzh(javaScriptNativeBridgeInitData);
            }
        });
        zu5VarSubmit.addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzad
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzafxVarZzc.zzh(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            }
        }, zzubVar);
        final zzfw zzfwVar = this.zzm;
        Objects.requireNonNull(zzfwVar);
        final zu5 zu5VarSubmit2 = zzubVar.submit(new Callable() { // from class: com.google.ads.interactivemedia.v3.impl.zzam
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzfwVar.zzc();
            }
        });
        zu5VarSubmit2.addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzae
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzafxVarZzc.zzg(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            }
        }, zzubVar);
        final zu5 zu5VarZzb = this.zzl.zzb();
        zu5VarZzb.addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzaf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzafxVarZzc.zzj(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            }
        }, zzubVar);
        return zzts.zzh(zu5VarZza, zu5VarSubmit, zu5VarSubmit2, zu5VarZzb).zza(new Callable() { // from class: com.google.ads.interactivemedia.v3.impl.zzag
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                SecureSignals secureSignals = baseRequest.getSecureSignals();
                List list = (List) zzan.zzf(zu5VarSubmit2, new ArrayList());
                if (secureSignals != null) {
                    list.add(SecureSignalsData.createBy1stPartyData(secureSignals));
                }
                zu5 zu5Var = zu5VarZzb;
                zu5 zu5Var2 = zu5VarSubmit;
                zu5 zu5Var3 = zu5VarZza;
                zzafxVarZzc.zzf(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
                return new zzaw((zzpl) zzan.zzf(zu5Var3, zzpl.zzf()), (String) zzan.zze(zu5Var2), zzqu.zzk(list), (zzpl) zzan.zzf(zu5Var, zzpl.zzf()));
            }
        }, zzubVar);
    }

    public final void zzc(final AdsRequest adsRequest, final String str, final AdDisplayContainer adDisplayContainer, zzak zzakVar) {
        this.zzg.put(str, adsRequest);
        JavaScriptMessage.MsgChannel msgChannel = JavaScriptMessage.MsgChannel.adsLoader;
        zzaa zzaaVarZzb = zzakVar.zzb();
        zzbv zzbvVar = this.zzd;
        zzbvVar.zzg(str, msgChannel, zzaaVarZzb);
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.gestureSignal, this.zzo);
        final WebViewInitData webViewInitDataZza = zzakVar.zza();
        final zu5 zu5VarZzb = zzb(adsRequest, webViewInitDataZza.initData, str);
        zu5VarZzb.addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzah
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzi(zu5VarZzb, adDisplayContainer, adsRequest, webViewInitDataZza, str);
            }
        }, this.zzp);
    }

    public final String zzd(final StreamRequest streamRequest, final String str, final StreamDisplayContainer streamDisplayContainer, zzak zzakVar) {
        this.zzh.put(str, streamRequest);
        JavaScriptMessage.MsgChannel msgChannel = JavaScriptMessage.MsgChannel.adsLoader;
        zzaa zzaaVarZzb = zzakVar.zzb();
        zzbv zzbvVar = this.zzd;
        zzbvVar.zzg(str, msgChannel, zzaaVarZzb);
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.gestureSignal, this.zzo);
        final WebViewInitData webViewInitDataZza = zzakVar.zza();
        final zu5 zu5VarZzb = zzb(streamRequest, webViewInitDataZza.initData, str);
        zu5VarZzb.addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzai
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzj(zu5VarZzb, streamDisplayContainer, streamRequest, webViewInitDataZza, str);
            }
        }, this.zzp);
        return str;
    }

    public final /* synthetic */ String zzh(WebViewInitData.JavaScriptNativeBridgeInitData javaScriptNativeBridgeInitData) {
        return this.zzn.zzb(javaScriptNativeBridgeInitData.msParameterTimeoutMs);
    }

    public final /* synthetic */ void zzi(zu5 zu5Var, AdDisplayContainer adDisplayContainer, AdsRequest adsRequest, WebViewInitData webViewInitData, String str) {
        try {
            zzal zzalVar = (zzal) zzts.zzj(zu5Var);
            zzpl zzplVarZza = zzalVar.zza();
            String strZzb = zzalVar.zzb();
            zzqu zzquVarZzc = zzalVar.zzc();
            zzpl zzplVarZzd = zzalVar.zzd();
            zzeg zzegVar = this.zzs;
            zzegVar.getClass();
            Map mapZzc = zzegVar.zzc();
            String strZzw = zzw();
            Map map = (Map) zzplVarZzd.zzd();
            VideoEnvironmentData videoEnvironmentDataZzx = zzx();
            zzbt zzbtVar = this.zzj;
            MarketAppInfo marketAppInfoZzy = zzy();
            Context context = this.zzb;
            TestingConfiguration testingConfiguration = this.zzq;
            GsonAdsRequest gsonAdsRequestCreate = GsonAdsRequest.create(adsRequest, strZzw, mapZzc, zzquVarZzc, map, "android:0", videoEnvironmentDataZzx, zzbtVar, marketAppInfoZzy, zzdy.zza(context, testingConfiguration), zzdy.zzb(context, testingConfiguration), strZzb, (IdentifierInfo) zzplVarZza.zzd(), adDisplayContainer, zzz(webViewInitData.omidInitializer), context.getResources().getDisplayMetrics().density);
            boolean z = false;
            if (zzplVarZza.zza() && ((IdentifierInfo) zzplVarZza.zzb()).isLimitedAdTracking()) {
                z = true;
            }
            zzpl zzplVarZzh = zzpl.zzh(webViewInitData.initData.enableGks);
            zzbv zzbvVar = this.zzd;
            zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.nativeXhr, new zzct(context, zzplVarZzh, z, zzbvVar, this.zzp));
            zzbvVar.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsLoader, JavaScriptMessage.MsgType.requestAds, str, gsonAdsRequestCreate, null));
            zzafv zzafvVarZza = zzafw.zza();
            zzafvVarZza.zzb(System.currentTimeMillis());
            if (adsRequest.zzc().zza()) {
                zzafvVarZza.zza(((Long) adsRequest.zzc().zzb()).longValue());
            }
            this.zza.zzc(str).zzm(zzafvVarZza);
        } catch (ExecutionException e) {
            zzfc.zzc("The SDK failed to gather the necessary information for the request", e);
            this.zze.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "The SDK failed to gather the necessary information for the request."), new Object()));
            this.zza.zzh(InstrumentationData.Component.ADS_LOADER, InstrumentationData.Method.COLLECT_SIGNALS, e);
        }
    }

    public final /* synthetic */ void zzj(zu5 zu5Var, StreamDisplayContainer streamDisplayContainer, StreamRequest streamRequest, WebViewInitData webViewInitData, String str) {
        try {
            zzal zzalVar = (zzal) zzts.zzj(zu5Var);
            zzpl zzplVarZza = zzalVar.zza();
            String strZzb = zzalVar.zzb();
            zzqu zzquVarZzc = zzalVar.zzc();
            zzpl zzplVarZzd = zzalVar.zzd();
            zzeg zzegVar = this.zzs;
            zzegVar.getClass();
            Map mapZzc = zzegVar.zzc();
            String strZzw = zzw();
            Map map = (Map) zzplVarZzd.zzd();
            VideoEnvironmentData videoEnvironmentDataZzx = zzx();
            zzbt zzbtVar = this.zzj;
            MarketAppInfo marketAppInfoZzy = zzy();
            Context context = this.zzb;
            TestingConfiguration testingConfiguration = this.zzq;
            GsonAdsRequest gsonAdsRequestCreateFromStreamRequest = GsonAdsRequest.createFromStreamRequest(streamRequest, strZzw, mapZzc, zzquVarZzc, map, "android:0", videoEnvironmentDataZzx, zzbtVar, marketAppInfoZzy, zzdy.zza(context, testingConfiguration), zzdy.zzb(context, testingConfiguration), strZzb, (IdentifierInfo) zzplVarZza.zzd(), streamDisplayContainer, zzz(webViewInitData.omidInitializer), context.getResources().getDisplayMetrics().density);
            boolean z = false;
            if (zzplVarZza.zza() && ((IdentifierInfo) zzplVarZza.zzb()).isLimitedAdTracking()) {
                z = true;
            }
            zzpl zzplVarZzh = zzpl.zzh(webViewInitData.initData.enableGks);
            zzbv zzbvVar = this.zzd;
            zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.nativeXhr, new zzct(context, zzplVarZzh, z, zzbvVar, this.zzp));
            zzbvVar.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsLoader, JavaScriptMessage.MsgType.requestStream, str, gsonAdsRequestCreateFromStreamRequest, null));
            zzafv zzafvVarZza = zzafw.zza();
            zzafvVarZza.zzb(System.currentTimeMillis());
            if (streamRequest.zzc().zza()) {
                zzafvVarZza.zza(((Long) streamRequest.zzc().zzb()).longValue());
            }
            this.zza.zzc(str).zzm(zzafvVarZza);
        } catch (ExecutionException e) {
            zzfc.zzc("The SDK failed to gather the necessary information for the request", e);
            this.zze.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "The SDK failed to gather the necessary information for the request."), new Object()));
            this.zza.zzh(InstrumentationData.Component.ADS_LOADER, InstrumentationData.Method.COLLECT_SIGNALS, e);
        }
    }

    public final /* synthetic */ void zzk(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        Iterator it = this.zzf.iterator();
        while (it.hasNext()) {
            ((AdsLoader.AdsLoadedListener) it.next()).onAdsManagerLoaded(adsManagerLoadedEvent);
        }
    }

    public final /* synthetic */ Context zzl() {
        return this.zzb;
    }

    public final /* synthetic */ zzbv zzm() {
        return this.zzd;
    }

    public final /* synthetic */ zzbq zzn() {
        return this.zze;
    }

    public final /* synthetic */ Map zzo() {
        return this.zzg;
    }

    public final /* synthetic */ Map zzp() {
        return this.zzh;
    }

    public final /* synthetic */ zzcu zzq() {
        return this.zzi;
    }

    public final /* synthetic */ BaseDisplayContainer zzr() {
        return this.zzk;
    }

    public final /* synthetic */ zzub zzs() {
        return this.zzp;
    }

    public final /* synthetic */ zzpl zzt() {
        return this.zzt;
    }

    public final /* synthetic */ void zzu(zzpl zzplVar) {
        this.zzt = zzplVar;
    }
}
