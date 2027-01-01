package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.bxb;
import defpackage.dv9;
import defpackage.js1;
import defpackage.mqb;
import defpackage.v10;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
final class zzcnc extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, zzcly {
    public static final /* synthetic */ int zza = 0;
    private final String zzA;
    private zzcnf zzB;
    private boolean zzC;
    private boolean zzD;
    private zzbmt zzE;
    private zzbmq zzF;
    private zzbhe zzG;
    private int zzH;
    private int zzI;
    private zzbkd zzJ;
    private final zzbkd zzK;
    private zzbkd zzL;
    private final zzbke zzM;
    private int zzN;
    private com.google.android.gms.ads.internal.overlay.zzm zzO;
    private boolean zzP;
    private final com.google.android.gms.ads.internal.util.zzci zzQ;
    private int zzR;
    private int zzS;
    private int zzT;
    private int zzU;
    private int zzV;
    private Map zzW;
    private final WindowManager zzX;
    private final zzbiq zzY;
    private boolean zzZ;
    private final AtomicBoolean zzaa;
    private final zzcob zzb;
    private final zzbbo zzc;
    private final zzfmn zzd;
    private final zzbky zze;
    private final VersionInfoParcel zzf;
    private com.google.android.gms.ads.internal.zzn zzg;
    private final com.google.android.gms.ads.internal.zza zzh;
    private final DisplayMetrics zzi;
    private final float zzj;
    private zzflq zzk;
    private zzflt zzl;
    private boolean zzm;
    private boolean zzn;
    private zzcmj zzo;
    private com.google.android.gms.ads.internal.overlay.zzm zzp;
    private zzemy zzq;
    private zzemw zzr;
    private zzcoj zzs;
    private final String zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private Boolean zzy;
    private boolean zzz;

    public zzcnc(zzcob zzcobVar, zzcoj zzcojVar, String str, boolean z, boolean z2, zzbbo zzbboVar, zzbky zzbkyVar, VersionInfoParcel versionInfoParcel, zzbkg zzbkgVar, com.google.android.gms.ads.internal.zzn zznVar, com.google.android.gms.ads.internal.zza zzaVar, zzbiq zzbiqVar, zzflq zzflqVar, zzflt zzfltVar, zzfmn zzfmnVar) {
        zzflt zzfltVar2;
        super(zzcobVar);
        this.zzm = false;
        this.zzn = false;
        this.zzz = true;
        this.zzA = "";
        this.zzR = -1;
        this.zzS = -1;
        this.zzT = -1;
        this.zzU = -1;
        this.zzV = -1;
        this.zzaa = new AtomicBoolean(false);
        this.zzb = zzcobVar;
        this.zzs = zzcojVar;
        this.zzt = str;
        this.zzw = z;
        this.zzc = zzbboVar;
        this.zzd = zzfmnVar;
        this.zze = zzbkyVar;
        this.zzf = versionInfoParcel;
        this.zzg = zznVar;
        this.zzh = zzaVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.zzX = windowManager;
        com.google.android.gms.ads.internal.zzt.zzc();
        DisplayMetrics displayMetricsZzv = com.google.android.gms.ads.internal.util.zzs.zzv(windowManager);
        this.zzi = displayMetricsZzv;
        this.zzj = displayMetricsZzv.density;
        this.zzY = zzbiqVar;
        this.zzk = zzflqVar;
        this.zzl = zzfltVar;
        this.zzQ = new com.google.android.gms.ads.internal.util.zzci(zzcobVar.zzb(), this, this, null);
        this.zzZ = false;
        setBackgroundColor(0);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznw)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to enable Javascript.", e);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznv)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpl)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        settings.setUserAgentString(com.google.android.gms.ads.internal.zzt.zzc().zze(zzcobVar, versionInfoParcel.afmaVersion));
        com.google.android.gms.ads.internal.zzt.zzc();
        com.google.android.gms.ads.internal.util.zzs.zzp(getContext(), settings);
        setDownloadListener(this);
        zzbc();
        addJavascriptInterface(new zzcnk(this, new zzcnj() { // from class: com.google.android.gms.internal.ads.zzcni
            @Override // com.google.android.gms.internal.ads.zzcnj
            public final /* synthetic */ void zza(Uri uri) {
                zzcmj zzcmjVarZzaS = ((zzcnc) this).zzaS();
                if (zzcmjVarZzaS != null) {
                    zzcmjVarZzaS.zzQ(uri);
                } else {
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                }
            }
        }), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        zzbh();
        zzbke zzbkeVar = new zzbke(new zzbkg(true, "make_wv", this.zzt));
        this.zzM = zzbkeVar;
        zzbkeVar.zzc().zza(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() && (zzfltVar2 = this.zzl) != null && zzfltVar2.zzb != null) {
            zzbkeVar.zzc().zzd("gqi", this.zzl.zzb);
        }
        zzbkeVar.zzc();
        zzbkd zzbkdVarZzf = zzbkg.zzf();
        this.zzK = zzbkdVarZzf;
        zzbkeVar.zza("native:view_create", zzbkdVarZzf);
        this.zzL = null;
        this.zzJ = null;
        com.google.android.gms.ads.internal.util.zzce.zza().zzb(zzcobVar);
        com.google.android.gms.ads.internal.zzt.zzh().zzk();
    }

    private final synchronized void zzaZ(String str) {
        final String str2 = AndroidWebViewClient.BLANK_PAGE;
        try {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable(str2) { // from class: com.google.android.gms.internal.ads.zzcmy
                private final /* synthetic */ String zzb = AndroidWebViewClient.BLANK_PAGE;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzaW(this.zzb);
                }
            });
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "AdWebViewImpl.loadUrlUnsafe");
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not call loadUrl in destroy(). ", th);
        }
    }

    private final synchronized void zzba() {
        Boolean boolZzc = com.google.android.gms.ads.internal.zzt.zzh().zzc();
        this.zzy = boolZzc;
        if (boolZzc == null) {
            try {
                evaluateJavascript("(function(){})()", null);
                zzaQ(Boolean.TRUE);
            } catch (IllegalStateException unused) {
                zzaQ(Boolean.FALSE);
            }
        }
    }

    private final void zzbb() {
        zzbjy.zza(this.zzM.zzc(), this.zzK, "aeh2");
    }

    private final synchronized void zzbc() {
        zzflq zzflqVar = this.zzk;
        if (zzflqVar != null && zzflqVar.zzam) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Disabling hardware acceleration on an overlay.");
            zzbd();
            return;
        }
        if (!this.zzw && !this.zzs.zzg()) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Enabling hardware acceleration on an AdView.");
            zzbe();
            return;
        }
        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Enabling hardware acceleration on an overlay.");
        zzbe();
    }

    private final synchronized void zzbd() {
        try {
            if (!this.zzx) {
                setLayerType(1, null);
            }
            this.zzx = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzbe() {
        try {
            if (this.zzx) {
                setLayerType(0, null);
            }
            this.zzx = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzbf() {
        if (this.zzP) {
            return;
        }
        this.zzP = true;
        com.google.android.gms.ads.internal.zzt.zzh().zzl();
    }

    private final synchronized void zzbg() {
        try {
            Map map = this.zzW;
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((zzcke) it.next()).release();
                }
            }
            this.zzW = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void zzbh() {
        zzbke zzbkeVar = this.zzM;
        if (zzbkeVar == null) {
            return;
        }
        zzbkg zzbkgVarZzc = zzbkeVar.zzc();
        zzbjw zzbjwVarZza = com.google.android.gms.ads.internal.zzt.zzh().zza();
        if (zzbjwVarZza != null) {
            zzbjwVarZza.zzb(zzbkgVarZzc);
        }
    }

    private final void zzbi(boolean z) {
        HashMap map = new HashMap();
        map.put("isVisible", true != z ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
        zze("onAdVisibilityChanged", map);
    }

    private final void zzbj() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqy)).booleanValue() && this.zzaa.compareAndSet(false, true)) {
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqz)).longValue();
            if (jLongValue > 0) {
                com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new zzcnb(this), jLongValue);
            } else {
                zzI();
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void destroy() {
        try {
            zzbh();
            this.zzQ.zzc();
            com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
            if (zzmVar != null) {
                zzmVar.zza();
                this.zzp.zzp();
                this.zzp = null;
            }
            this.zzq = null;
            this.zzr = null;
            this.zzo.zzF();
            this.zzG = null;
            this.zzg = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.zzv) {
                return;
            }
            com.google.android.gms.ads.internal.zzt.zzB().zza(this);
            zzbg();
            this.zzv = true;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmA)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("Destroying the WebView immediately...");
                zzY();
                return;
            }
            Activity activityZzb = this.zzb.zzb();
            if (activityZzb != null && activityZzb.isDestroyed()) {
                com.google.android.gms.ads.internal.util.zze.zza("Destroying the WebView immediately...");
                zzY();
            } else {
                com.google.android.gms.ads.internal.util.zze.zza("Initiating WebView self destruct sequence in 3...");
                com.google.android.gms.ads.internal.util.zze.zza("Loading blank page in WebView, 2...");
                zzaZ(AndroidWebViewClient.BLANK_PAGE);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(final String str, final ValueCallback valueCallback) {
        if (zzX()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmB)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            zzcgv.zzf.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcna
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzaU(str, valueCallback);
                }
            });
        }
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.zzv) {
                        this.zzo.zzF();
                        com.google.android.gms.ads.internal.zzt.zzB().zza(this);
                        zzbg();
                        zzbf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            super.finalize();
        } catch (Throwable th2) {
            super.finalize();
            throw th2;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!zzX()) {
            super.loadData(str, str2, str3);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!zzX()) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void loadUrl(final String str) {
        if (zzX()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzaV(str);
                }
            });
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "AdWebViewImpl.loadUrl");
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not call loadUrl. ", th);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            if (!zzX()) {
                this.zzQ.zzd();
            }
            if (this.zzZ) {
                onResume();
                this.zzZ = false;
            }
            boolean z = this.zzC;
            zzcmj zzcmjVar = this.zzo;
            if (zzcmjVar != null && zzcmjVar.zzl()) {
                if (!this.zzD) {
                    this.zzo.zzo();
                    this.zzo.zzp();
                    this.zzD = true;
                }
                zzaM();
                z = true;
            }
            zzbi(z);
            if (z) {
                zzbj();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        zzcmj zzcmjVar;
        synchronized (this) {
            try {
                if (!zzX()) {
                    this.zzQ.zze();
                }
                super.onDetachedFromWindow();
                if (this.zzD && (zzcmjVar = this.zzo) != null && zzcmjVar.zzl() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    this.zzo.zzo();
                    this.zzo.zzp();
                    this.zzD = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzbi(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmS)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            com.google.android.gms.ads.internal.zzt.zzc();
            com.google.android.gms.ads.internal.util.zzs.zzY(getContext(), intent);
        } catch (ActivityNotFoundException e) {
            String strJ = v10.j(new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length()), "Couldn't find an Activity to view url/mimetype: ", str, " / ", str4);
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd(strJ);
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (zzX()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > 0.0f && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < 0.0f && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zZzaM = zzaM();
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = zzL();
        if (zzmVarZzL == null || !zZzaM) {
            return;
        }
        zzmVarZzL.zzB();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0083 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:10:0x0010, B:12:0x0016, B:14:0x001a, B:17:0x0024, B:19:0x002c, B:22:0x0031, B:24:0x0039, B:26:0x004b, B:29:0x0050, B:31:0x0057, B:35:0x0061, B:38:0x0066, B:41:0x0077, B:49:0x008f, B:43:0x007e, B:46:0x0083, B:52:0x009c, B:54:0x00a4, B:56:0x00b6, B:59:0x00bb, B:61:0x00d7, B:63:0x00df, B:62:0x00db, B:66:0x00e4, B:68:0x00ec, B:71:0x00f7, B:80:0x011b, B:82:0x0122, B:86:0x0129, B:88:0x013b, B:90:0x0149, B:94:0x0156, B:97:0x015b, B:99:0x01d0, B:100:0x01d3, B:102:0x01da, B:107:0x01e7, B:109:0x01ed, B:110:0x01f0, B:112:0x01f4, B:113:0x01fd, B:116:0x0208), top: B:121:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final synchronized void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if (zzX()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.zzw && !this.zzs.zzh()) {
            if (this.zzs.zzj()) {
                super.onMeasure(i2, i3);
                return;
            }
            if (this.zzs.zzi()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeY)).booleanValue()) {
                    super.onMeasure(i2, i3);
                    return;
                }
                zzcnf zzcnfVarZzh = zzh();
                float fZzm = zzcnfVarZzh != null ? zzcnfVarZzh.zzm() : 0.0f;
                if (fZzm == 0.0f) {
                    super.onMeasure(i2, i3);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                int size2 = View.MeasureSpec.getSize(i3);
                float f = size2 * fZzm;
                int i8 = (int) (size / fZzm);
                if (size2 != 0) {
                    i4 = (int) f;
                    if (size == 0) {
                        i7 = size;
                    } else if (i4 != 0) {
                        i8 = (int) (i4 / fZzm);
                        i5 = size2;
                        i6 = i4;
                        i7 = i6;
                    }
                    i5 = size2;
                    i6 = i4;
                } else if (i8 != 0) {
                    i6 = (int) (i8 * fZzm);
                    i7 = size;
                    i5 = i8;
                } else {
                    size2 = 0;
                    i4 = (int) f;
                    if (size == 0) {
                        i7 = size;
                    } else if (i4 != 0) {
                        i8 = (int) (i4 / fZzm);
                        i5 = size2;
                        i6 = i4;
                        i7 = i6;
                    }
                    i5 = size2;
                    i6 = i4;
                }
                setMeasuredDimension(Math.min(i6, i7), Math.min(i8, i5));
                return;
            }
            if (this.zzs.zzf()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfh)).booleanValue()) {
                    super.onMeasure(i2, i3);
                    return;
                }
                zzab("/contentHeight", new zzcmv(this));
                zzaP("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f2 = this.zzi.density;
                int size3 = View.MeasureSpec.getSize(i2);
                int i9 = this.zzI;
                setMeasuredDimension(size3, i9 != -1 ? (int) (i9 * f2) : View.MeasureSpec.getSize(i3));
                return;
            }
            if (this.zzs.zzg()) {
                DisplayMetrics displayMetrics = this.zzi;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i2);
            int size4 = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            int size5 = View.MeasureSpec.getSize(i3);
            int i10 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
            int i11 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
            zzcoj zzcojVar = this.zzs;
            boolean z = zzcojVar.zzb > i10 || zzcojVar.zza > i11;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgK)).booleanValue()) {
                zzcoj zzcojVar2 = this.zzs;
                float f3 = zzcojVar2.zzb;
                float f4 = this.zzj;
                z &= f3 / f4 <= ((float) i10) / f4 && ((float) zzcojVar2.zza) / f4 <= ((float) i11) / f4;
            }
            if (!z) {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.zzn) {
                    this.zzY.zzc(10002);
                    this.zzn = true;
                }
                zzcoj zzcojVar3 = this.zzs;
                setMeasuredDimension(zzcojVar3.zzb, zzcojVar3.zza);
                return;
            }
            zzcoj zzcojVar4 = this.zzs;
            float f5 = zzcojVar4.zzb;
            float f6 = this.zzj;
            int i12 = (int) (f5 / f6);
            int i13 = (int) (zzcojVar4.zza / f6);
            int i14 = (int) (size4 / f6);
            int i15 = (int) (size5 / f6);
            StringBuilder sb = new StringBuilder(String.valueOf(i12).length() + 36 + String.valueOf(i13).length() + 18 + String.valueOf(i14).length() + 1 + String.valueOf(i15).length() + 4);
            sb.append("Not enough space to show ad. Needs ");
            sb.append(i12);
            sb.append("x");
            sb.append(i13);
            sb.append(" dp, but only has ");
            sb.append(i14);
            sb.append("x");
            sb.append(i15);
            sb.append(" dp.");
            String string = sb.toString();
            int i16 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(string);
            if (getVisibility() != 8) {
                setVisibility(4);
            }
            setMeasuredDimension(0, 0);
            if (this.zzm) {
                return;
            }
            this.zzY.zzc(10001);
            this.zzm = true;
            return;
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final void onPause() {
        if (zzX()) {
            return;
        }
        try {
            super.onPause();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzow)).booleanValue() && bxb.F("MUTE_AUDIO")) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Muting webview");
                mqb.h(this, true);
            }
        } catch (Exception e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Could not pause webview.", e);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoz)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewImpl.onPause");
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final void onResume() {
        if (zzX()) {
            return;
        }
        try {
            super.onResume();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzow)).booleanValue() && bxb.F("MUTE_AUDIO")) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Unmuting webview");
                mqb.h(this, false);
            }
        } catch (Exception e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Could not resume webview.", e);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoz)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewImpl.onResume");
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeG)).booleanValue() && this.zzo.zzm();
        if ((!this.zzo.zzl() || this.zzo.zzn()) && !z) {
            zzbbo zzbboVar = this.zzc;
            if (zzbboVar != null) {
                zzbboVar.zzc(motionEvent);
            }
            zzbky zzbkyVar = this.zze;
            if (zzbkyVar != null) {
                zzbkyVar.zza(motionEvent);
            }
        } else {
            synchronized (this) {
                try {
                    zzbmt zzbmtVar = this.zzE;
                    if (zzbmtVar != null) {
                        zzbmtVar.zzb(motionEvent);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (zzX()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof zzcmj) {
            this.zzo = (zzcmj) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (zzX()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Could not stop loading webview.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzclp
    public final zzflq zzC() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final List zzF() {
        return new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzG() {
        zzbb();
        HashMap map = new HashMap(1);
        map.put("version", this.zzf.afmaVersion);
        zze("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzH(int i2) {
        if (i2 == 0) {
            zzbke zzbkeVar = this.zzM;
            zzbjy.zza(zzbkeVar.zzc(), this.zzK, "aebb2");
        }
        zzbb();
        zzbke zzbkeVar2 = this.zzM;
        zzbkeVar2.zzc();
        zzbkeVar2.zzc().zzd("close_type", String.valueOf(i2));
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i2));
        map.put("version", this.zzf.afmaVersion);
        zze("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzI() {
        if (this.zzJ == null) {
            zzbke zzbkeVar = this.zzM;
            zzbjy.zza(zzbkeVar.zzc(), this.zzK, "aes2");
            zzbkeVar.zzc();
            zzbkd zzbkdVarZzf = zzbkg.zzf();
            this.zzJ = zzbkdVarZzf;
            zzbkeVar.zza("native:view_show", zzbkdVarZzf);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.zzf.afmaVersion);
        zze("onshow", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzJ() {
        HashMap map = new HashMap(3);
        map.put("app_muted", String.valueOf(com.google.android.gms.ads.internal.zzt.zzi().zzd()));
        map.put("app_volume", String.valueOf(com.google.android.gms.ads.internal.zzt.zzi().zzb()));
        map.put("device_volume", String.valueOf(com.google.android.gms.ads.internal.util.zzaa.zze(getContext())));
        zze("volume", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final Context zzK() {
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm zzL() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm zzM() {
        return this.zzO;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnr
    public final synchronized zzcoj zzN() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized String zzO() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final /* synthetic */ zzcnx zzP() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final WebViewClient zzQ() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzR() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcns
    public final zzbbo zzS() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final zzfmn zzT() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzemy zzU() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzemw zzV() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzW() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzX() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzY() {
        com.google.android.gms.ads.internal.util.zze.zza("Destroying WebView!");
        zzbf();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcmw(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzZ() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zza(String str) {
        zzaP(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final boolean zzaA(final boolean z, final int i2) {
        destroy();
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzcmz
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                int i3 = zzcnc.zza;
                zzbiw.zzbl.zza zzaVarZzq = zzbiw.zzbl.zzq();
                boolean zZzb = zzaVarZzq.zzb();
                boolean z2 = z;
                if (zZzb != z2) {
                    zzaVarZzq.zzc(z2);
                }
                zzaVarZzq.zzg(i2);
                zzaVar.zzal(zzaVarZzq.zzbu());
            }
        };
        zzbiq zzbiqVar = this.zzY;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(10003);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final boolean zzaB() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcng
    public final zzflt zzaC() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzaD(zzflq zzflqVar, zzflt zzfltVar) {
        this.zzk = zzflqVar;
        this.zzl = zzfltVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaE(boolean z, int i2) {
        if (z) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
        if (zzmVar != null) {
            zzmVar.zzt(z, i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final zu5 zzaF() {
        zzbky zzbkyVar = this.zze;
        return zzbkyVar == null ? zzheh.zza(null) : zzbkyVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzaG(boolean z) {
        this.zzZ = true;
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaH(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        this.zzo.zzv(zzcVar, z, z2, str);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaI(boolean z, int i2, boolean z2) {
        this.zzo.zzx(z, i2, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaJ(boolean z, int i2, String str, boolean z2, boolean z3) {
        this.zzo.zzy(z, i2, str, z2, z3);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaK(boolean z, int i2, String str, String str2, boolean z2) {
        this.zzo.zzz(z, i2, str, str2, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaL(String str, String str2, int i2) {
        this.zzo.zzw(str, str2, 14);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r10.zzV != r9) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzaM() {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.zzcmj r0 = r10.zzo
            boolean r0 = r0.zzk()
            r1 = 0
            if (r0 != 0) goto L13
            com.google.android.gms.internal.ads.zzcmj r0 = r10.zzo
            boolean r0 = r0.zzl()
            if (r0 != 0) goto L13
            goto L88
        L13:
            com.google.android.gms.ads.internal.client.zzay.zza()
            android.util.DisplayMetrics r0 = r10.zzi
            int r2 = r0.widthPixels
            int r4 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r2)
            com.google.android.gms.ads.internal.client.zzay.zza()
            int r2 = r0.heightPixels
            int r5 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r2)
            com.google.android.gms.internal.ads.zzcob r2 = r10.zzb
            android.app.Activity r2 = r2.zzb()
            r3 = 1
            if (r2 == 0) goto L52
            android.view.Window r6 = r2.getWindow()
            if (r6 != 0) goto L37
            goto L52
        L37:
            com.google.android.gms.ads.internal.zzt.zzc()
            int[] r2 = com.google.android.gms.ads.internal.util.zzs.zzV(r2)
            com.google.android.gms.ads.internal.client.zzay.zza()
            r6 = r2[r1]
            int r6 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r6)
            com.google.android.gms.ads.internal.client.zzay.zza()
            r2 = r2[r3]
            int r2 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r2)
            r7 = r2
            goto L54
        L52:
            r6 = r4
            r7 = r5
        L54:
            com.google.android.gms.ads.internal.zzt.zzc()
            android.view.WindowManager r2 = r10.zzX
            android.view.Display r2 = r2.getDefaultDisplay()
            int r9 = r2.getRotation()
            int r2 = r10.zzS
            if (r2 != r4) goto L89
            int r2 = r10.zzR
            if (r2 != r5) goto L89
            int r2 = r10.zzT
            if (r2 != r6) goto L89
            int r2 = r10.zzU
            if (r2 != r7) goto L89
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzaM
            com.google.android.gms.internal.ads.zzbjp r8 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r8.zzd(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L88
            int r2 = r10.zzV
            if (r2 == r9) goto L88
            goto L89
        L88:
            return r1
        L89:
            int r2 = r10.zzS
            if (r2 != r4) goto La7
            int r2 = r10.zzR
            if (r2 != r5) goto La7
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzaM
            com.google.android.gms.internal.ads.zzbjp r8 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r8.zzd(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto La8
            int r2 = r10.zzV
            if (r2 == r9) goto La8
        La7:
            r1 = r3
        La8:
            r10.zzS = r4
            r10.zzR = r5
            r10.zzT = r6
            r10.zzU = r7
            r10.zzV = r9
            com.google.android.gms.internal.ads.zzbzk r3 = new com.google.android.gms.internal.ads.zzbzk
            java.lang.String r2 = ""
            r3.<init>(r10, r2)
            float r8 = r0.density
            r3.zzl(r4, r5, r6, r7, r8, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcnc.zzaM():boolean");
    }

    public final synchronized void zzaN(String str) {
        if (!zzX()) {
            loadUrl(str);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final synchronized void zzaO(String str, ValueCallback valueCallback) {
        if (!zzX()) {
            evaluateJavascript(str, null);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final void zzaP(String str) {
        if (zzaR() == null) {
            zzba();
        }
        if (zzaR().booleanValue()) {
            zzaO(str, null);
        } else {
            zzaN("javascript:".concat(str));
        }
    }

    public final void zzaQ(Boolean bool) {
        synchronized (this) {
            this.zzy = bool;
        }
        com.google.android.gms.ads.internal.zzt.zzh().zzb(bool);
    }

    public final synchronized Boolean zzaR() {
        return this.zzy;
    }

    public final zzcmj zzaS() {
        return this.zzo;
    }

    public final /* synthetic */ void zzaU(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    public final /* synthetic */ void zzaV(String str) {
        super.loadUrl(str);
    }

    public final /* synthetic */ void zzaW(String str) {
        super.loadUrl(AndroidWebViewClient.BLANK_PAGE);
    }

    public final /* synthetic */ int zzaX() {
        return this.zzI;
    }

    public final /* synthetic */ void zzaY(int i2) {
        this.zzI = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzaa() {
        return this.zzH > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzab(String str, zzbqs zzbqsVar) {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzB(str, zzbqsVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzac(String str, zzbqs zzbqsVar) {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzC(str, zzbqsVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzad(String str, Predicate predicate) {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzE(str, predicate);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzae(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zzp = zzmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaf(zzcoj zzcojVar) {
        this.zzs = zzcojVar;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzag(boolean z) {
        try {
            boolean z2 = this.zzw;
            this.zzw = z;
            zzbc();
            if (z != z2) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaK)).booleanValue()) {
                    if (!this.zzs.zzg()) {
                    }
                }
                new zzbzk(this, "").zzk(true != z ? BuildConfig.FLAVOR : "expanded");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzah() {
        this.zzQ.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzai(Context context) {
        zzcob zzcobVar = this.zzb;
        zzcobVar.setBaseContext(context);
        this.zzQ.zza(zzcobVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaj(boolean z) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
        if (zzmVar != null) {
            zzmVar.zzs(this.zzo.zzk(), z);
        } else {
            this.zzu = z;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzak(zzemy zzemyVar) {
        this.zzq = zzemyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzal(zzemw zzemwVar) {
        this.zzr = zzemwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzam(int i2) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
        if (zzmVar != null) {
            zzmVar.zzv(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzan(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zzO = zzmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzao(boolean z) {
        this.zzz = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzap() {
        if (this.zzL == null) {
            zzbke zzbkeVar = this.zzM;
            zzbkeVar.zzc();
            zzbkd zzbkdVarZzf = zzbkg.zzf();
            this.zzL = zzbkdVarZzf;
            zzbkeVar.zza("native:view_load", zzbkdVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaq(zzbmt zzbmtVar) {
        this.zzE = zzbmtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzbmt zzar() {
        return this.zzE;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzas(boolean z) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar;
        int i2 = this.zzH + (true != z ? -1 : 1);
        this.zzH = i2;
        if (i2 > 0 || (zzmVar = this.zzp) == null) {
            return;
        }
        zzmVar.zzE();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzat() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzau(String str, String str2, String str3) throws Throwable {
        Throwable th;
        String str4;
        try {
            try {
                if (zzX()) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
                    return;
                }
                String str5 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaJ);
                JSONObject jSONObject = new JSONObject();
                try {
                    try {
                        jSONObject.put("version", str5);
                        jSONObject.put(ServiceProvider.NAMED_SDK, "Google Mobile Ads");
                        jSONObject.put("sdkVersion", "12.4.51-000");
                        str4 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (JSONException e) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Unable to build MRAID_ENV", e);
                    str4 = null;
                }
                super.loadDataWithBaseURL(str, zzcnq.zza(str2, str4), "text/html", C.UTF8_NAME, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzav() {
        com.google.android.gms.ads.internal.util.zze.zza("Cannot add text view to inner AdWebView");
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzaw(boolean z) {
        this.zzo.zzO(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzax(zzbmq zzbmqVar) {
        this.zzF = zzbmqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzay(zzbhe zzbheVar) {
        this.zzG = zzbheVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzbhe zzaz() {
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zzb(String str, JSONObject jSONObject) {
        zzc(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zzc(String str, String str2) {
        zzaP(v10.j(new StringBuilder(js1.d(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzd(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        StringBuilder sbO = dv9.o("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String string = sbO.toString();
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Dispatching AFMA event: ".concat(string));
        zzaP(sbO.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdU() {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzdU();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final void zzdk(zzbfq zzbfqVar) {
        boolean z;
        synchronized (this) {
            z = zzbfqVar.zzj;
            this.zzC = z;
        }
        zzbi(z);
        if (z) {
            zzbj();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzn
    public final synchronized void zzdl() {
        com.google.android.gms.ads.internal.zzn zznVar = this.zzg;
        if (zznVar != null) {
            zznVar.zzdl();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzn
    public final synchronized void zzdm() {
        com.google.android.gms.ads.internal.zzn zznVar = this.zzg;
        if (zznVar != null) {
            zznVar.zzdm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final zzcig zzdn() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzdo(boolean z) {
        this.zzo.zzM(false);
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdv() {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzdv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zze(String str, Map map) {
        try {
            zzd(str, com.google.android.gms.ads.internal.client.zzay.zza().zzm(map));
        } catch (JSONException unused) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final synchronized zzcnf zzh() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final zzbkd zzi() {
        return this.zzK;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnl, com.google.android.gms.internal.ads.zzcir
    public final Activity zzj() {
        return this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final com.google.android.gms.ads.internal.zza zzk() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzl() {
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = zzL();
        if (zzmVarZzL != null) {
            zzmVarZzL.zzD();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized String zzm() {
        return this.zzA;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized String zzn() {
        zzflt zzfltVar = this.zzl;
        if (zzfltVar == null) {
            return null;
        }
        return zzfltVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzo(int i2) {
        this.zzN = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized int zzp() {
        return this.zzN;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final zzbke zzq() {
        return this.zzM;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized zzcke zzr(String str) {
        Map map = this.zzW;
        if (map == null) {
            return null;
        }
        return (zzcke) map.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnt, com.google.android.gms.internal.ads.zzcir
    public final VersionInfoParcel zzs() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzt(String str, zzcke zzckeVar) {
        try {
            if (this.zzW == null) {
                this.zzW = new HashMap();
            }
            this.zzW.put(str, zzckeVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzu(boolean z, long j) {
        HashMap map = new HashMap(2);
        map.put("success", true != z ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
        map.put("duration", Long.toString(j));
        zze("onCacheAccessComplete", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzw(zzcnf zzcnfVar) {
        if (this.zzB == null) {
            this.zzB = zzcnfVar;
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Attempt to create multiple AdWebViewVideoControllers.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final int zzx() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final int zzy() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzz() {
        zzbmq zzbmqVar = this.zzF;
        if (zzbmqVar != null) {
            zzbmqVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final WebView zzD() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnu
    public final View zzE() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzA(int i2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzB(int i2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzv(int i2) {
    }
}
