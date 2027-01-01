package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import defpackage.d7b;
import defpackage.ho3;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import net.premiumads.sdk.PremiumAdConstants;
import org.apache.http.HttpHost;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzcmj extends WebViewClient implements zzcnx {
    public static final /* synthetic */ int zzc = 0;

    @Nullable
    private zzeaw zzA;

    @Nullable
    private zzdcx zzB;
    private boolean zzC;
    private boolean zzD;
    private int zzE;
    private boolean zzF;

    @Nullable
    private final zzemc zzH;
    private View.OnAttachStateChangeListener zzI;
    protected final zzcly zza;

    @Nullable
    protected zzcer zzb;

    @Nullable
    private final zzbiq zzd;
    private com.google.android.gms.ads.internal.client.zza zzg;
    private com.google.android.gms.ads.internal.overlay.zzr zzh;
    private zzcnv zzi;
    private zzcnw zzj;
    private zzbpi zzk;
    private zzbpk zzl;
    private zzdmj zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private com.google.android.gms.ads.internal.overlay.zzad zzw;

    @Nullable
    private zzbzj zzx;
    private com.google.android.gms.ads.internal.zzb zzy;
    private final HashMap zze = new HashMap();
    private final Object zzf = new Object();
    private int zzp = 0;
    private String zzq = "";
    private String zzr = "";
    private zzbze zzz = null;
    private final HashSet zzG = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgU)).split(",")));

    public zzcmj(zzcly zzclyVar, @Nullable zzbiq zzbiqVar, boolean z, zzbzj zzbzjVar, @Nullable zzbze zzbzeVar, @Nullable zzemc zzemcVar) {
        this.zzd = zzbiqVar;
        this.zza = zzclyVar;
        this.zzs = z;
        this.zzx = zzbzjVar;
        this.zzH = zzemcVar;
    }

    private final void zzac(final View view, final zzcer zzcerVar, final int i2) {
        if (!zzcerVar.zzc() || i2 <= 0) {
            return;
        }
        zzcerVar.zzd(view);
        if (zzcerVar.zzc()) {
            com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzU(view, zzcerVar, i2);
                }
            }, 100L);
        }
    }

    private final void zzad() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzI;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.zza).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    @Nullable
    private static WebResourceResponse zzae() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbD)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    @Nullable
    private final WebResourceResponse zzaf(String str, Map map) throws IOException {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i2 = 0;
            while (true) {
                i2++;
                WebResourceResponse webResourceResponseZzc = null;
                if (i2 > 20) {
                    TrafficStats.clearThreadStatsTag();
                    ho3.h("Too many redirects (20)");
                    return null;
                }
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(10000);
                uRLConnectionOpenConnection.setReadTimeout(10000);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                com.google.android.gms.ads.internal.util.zzs zzsVarZzc = com.google.android.gms.ads.internal.zzt.zzc();
                zzcly zzclyVar = this.zza;
                zzsVarZzc.zzb(zzclyVar.getContext(), zzclyVar.zzs().afmaVersion, false, httpURLConnection, false, 60000);
                com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                zzlVar.zza(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                zzlVar.zzc(httpURLConnection, responseCode);
                if (responseCode < 300 || responseCode >= 400) {
                    com.google.android.gms.ads.internal.zzt.zzc();
                    com.google.android.gms.ads.internal.zzt.zzc();
                    String contentType = httpURLConnection.getContentType();
                    String strTrim = "";
                    String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
                    com.google.android.gms.ads.internal.zzt.zzc();
                    String contentType2 = httpURLConnection.getContentType();
                    if (!TextUtils.isEmpty(contentType2)) {
                        String[] strArrSplit = contentType2.split(";");
                        if (strArrSplit.length != 1) {
                            for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                                if (strArrSplit[i3].trim().startsWith("charset")) {
                                    String[] strArrSplit2 = strArrSplit[i3].trim().split("=");
                                    if (strArrSplit2.length > 1) {
                                        strTrim = strArrSplit2[1].trim();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    String str2 = strTrim;
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    HashMap map2 = new HashMap(headerFields.size());
                    for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                        if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                            map2.put(entry2.getKey(), entry2.getValue().get(0));
                        }
                    }
                    webResourceResponseZzc = com.google.android.gms.ads.internal.zzt.zzf().zzc(strTrim2, str2, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), map2, httpURLConnection.getInputStream());
                } else {
                    String headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                    if (headerField == null) {
                        throw new IOException("Missing Location header in redirect");
                    }
                    if (!headerField.startsWith("tel:")) {
                        URL url2 = new URL(url, headerField);
                        String protocol = url2.getProtocol();
                        if (protocol == null) {
                            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Protocol is null");
                            webResourceResponseZzc = zzae();
                        } else if (protocol.equals(HttpHost.DEFAULT_SCHEME_NAME) || protocol.equals("https")) {
                            StringBuilder sb = new StringBuilder(headerField.length() + 15);
                            sb.append("Redirecting to ");
                            sb.append(headerField);
                            String string = sb.toString();
                            int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzd(string);
                            httpURLConnection.disconnect();
                            url = url2;
                        } else {
                            StringBuilder sb2 = new StringBuilder(protocol.length() + 20);
                            sb2.append("Unsupported scheme: ");
                            sb2.append(protocol);
                            String string2 = sb2.toString();
                            int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi(string2);
                            webResourceResponseZzc = zzae();
                        }
                    }
                }
                TrafficStats.clearThreadStatsTag();
                return webResourceResponseZzc;
            }
        } catch (Throwable th) {
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzag, reason: merged with bridge method [inline-methods] */
    public final void zzaa(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbqs) it.next()).zza(this.zza, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzah, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzY(boolean z, long j) {
        this.zza.zzu(z, j);
    }

    private static final boolean zzai(zzcly zzclyVar) {
        return zzclyVar.zzC() != null && zzclyVar.zzC().zzb();
    }

    private static final boolean zzaj(boolean z, zzcly zzclyVar) {
        return (!z || zzclyVar.zzN().zzg() || zzclyVar.zzO().equals("interstitial_mb")) ? false : true;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
        if (zzaVar != null) {
            zzaVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            zzQ(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.zzf) {
            try {
                zzcly zzclyVar = this.zza;
                if (zzclyVar.zzX()) {
                    com.google.android.gms.ads.internal.util.zze.zza("Blank page loaded, 1...");
                    zzclyVar.zzY();
                    return;
                }
                this.zzC = true;
                zzcnw zzcnwVar = this.zzj;
                if (zzcnwVar != null) {
                    zzcnwVar.zza();
                    this.zzj = null;
                }
                zzu();
                zzcly zzclyVar2 = this.zza;
                if (zzclyVar2.zzL() != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznN)).booleanValue()) {
                        zzclyVar2.zzL().zzy(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        this.zzo = true;
        this.zzp = i2;
        this.zzq = str;
        this.zzr = str2;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzL(str, Collections.EMPTY_MAP);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriZzd = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriZzd.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriZzd.getHost())) {
            zzQ(uriZzd);
        } else {
            if (this.zzn && webView == this.zza.zzD()) {
                String scheme = uriZzd.getScheme();
                if (HttpHost.DEFAULT_SCHEME_NAME.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
                    if (zzaVar != null) {
                        zzaVar.onAdClicked();
                        zzcer zzcerVar = this.zzb;
                        if (zzcerVar != null) {
                            zzcerVar.zzb(str);
                        }
                        this.zzg = null;
                    }
                    zzdmj zzdmjVar = this.zzm;
                    if (zzdmjVar != null) {
                        zzdmjVar.zzdv();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            zzcly zzclyVar = this.zza;
            if (zzclyVar.zzD().willNotDraw()) {
                com.google.android.gms.ads.internal.util.client.zzo.zzi("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            } else {
                try {
                    zzbbo zzbboVarZzS = zzclyVar.zzS();
                    zzfmn zzfmnVarZzT = zzclyVar.zzT();
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznR)).booleanValue() || zzfmnVarZzT == null) {
                        if (zzbboVarZzS != null && zzbboVarZzS.zza(uriZzd)) {
                            uriZzd = zzbboVarZzS.zzd(uriZzd, zzclyVar.getContext(), (View) zzclyVar, zzclyVar.zzj());
                        }
                    } else if (zzbboVarZzS != null && zzbboVarZzS.zza(uriZzd)) {
                        uriZzd = zzfmnVarZzT.zza(uriZzd, zzclyVar.getContext(), (View) zzclyVar, zzclyVar.zzj());
                    }
                } catch (zzbbp unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzy;
                if (zzbVar == null || zzbVar.zzb()) {
                    com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriZzd.toString(), null, null, null, null, null, null);
                    zzcly zzclyVar2 = this.zza;
                    zzv(zzcVar, true, false, zzclyVar2 != null ? zzclyVar2.zzn() : "");
                } else {
                    zzbVar.zzc(str);
                }
            }
        }
        return true;
    }

    public final void zzA(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzbze zzbzeVar = this.zzz;
        boolean zZzd = zzbzeVar != null ? zzbzeVar.zzd() : false;
        com.google.android.gms.ads.internal.zzt.zzb();
        com.google.android.gms.ads.internal.overlay.zzn.zza(this.zza.getContext(), adOverlayInfoParcel, !zZzd, this.zzA);
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            zzcerVar.zzb(str);
        }
    }

    public final void zzB(String str, zzbqs zzbqsVar) {
        synchronized (this.zzf) {
            try {
                HashMap map = this.zze;
                List copyOnWriteArrayList = (List) map.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    map.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(zzbqsVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzC(String str, zzbqs zzbqsVar) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.remove(zzbqsVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzD(String str) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzE(String str, Predicate predicate) {
        synchronized (this.zzf) {
            try {
                List<zzbqs> list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (zzbqs zzbqsVar : list) {
                    if (predicate.apply(zzbqsVar)) {
                        arrayList.add(zzbqsVar);
                    }
                }
                list.removeAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzF() {
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            zzcerVar.zzf();
            this.zzb = null;
        }
        zzad();
        synchronized (this.zzf) {
            try {
                this.zze.clear();
                this.zzg = null;
                this.zzh = null;
                this.zzi = null;
                this.zzj = null;
                this.zzk = null;
                this.zzl = null;
                this.zzn = false;
                this.zzs = false;
                this.zzt = false;
                this.zzu = false;
                this.zzw = null;
                this.zzy = null;
                this.zzx = null;
                zzbze zzbzeVar = this.zzz;
                if (zzbzeVar != null) {
                    zzbzeVar.zzb(true);
                    this.zzz = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzG(zzcnv zzcnvVar) {
        this.zzi = zzcnvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzH(zzcnw zzcnwVar) {
        this.zzj = zzcnwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final zzeaw zzI() {
        return this.zzA;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzJ(zzdcx zzdcxVar) {
        this.zzB = zzdcxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final zzdcx zzK() {
        return this.zzB;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0204 A[Catch: all -> 0x01b0, TryCatch #7 {all -> 0x01b0, blocks: (B:66:0x0195, B:68:0x01a7, B:72:0x01b3, B:77:0x01f2, B:79:0x0204, B:80:0x020b), top: B:108:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02c1 A[Catch: Exception | NoClassDefFoundError -> 0x02ef, Exception | NoClassDefFoundError -> 0x02ef, TryCatch #2 {Exception | NoClassDefFoundError -> 0x02ef, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0021, B:8:0x0031, B:10:0x0038, B:12:0x0046, B:14:0x0065, B:16:0x007e, B:18:0x0095, B:19:0x0098, B:21:0x009b, B:24:0x00b7, B:24:0x00b7, B:26:0x00cb, B:26:0x00cb, B:29:0x00e6, B:29:0x00e6, B:73:0x01bd, B:73:0x01bd, B:82:0x023b, B:82:0x023b, B:74:0x01ea, B:74:0x01ea, B:94:0x02c1, B:94:0x02c1, B:97:0x02d5, B:97:0x02d5, B:99:0x02db, B:99:0x02db, B:101:0x02e9, B:101:0x02e9, B:83:0x0240, B:83:0x0240, B:84:0x0273, B:84:0x0273, B:81:0x020f, B:81:0x020f, B:45:0x0149, B:45:0x0149, B:28:0x00d9, B:28:0x00d9, B:85:0x0274, B:85:0x0274, B:87:0x027e, B:87:0x027e, B:89:0x0284, B:89:0x0284, B:91:0x02b7, B:91:0x02b7), top: B:107:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02db A[Catch: Exception | NoClassDefFoundError -> 0x02ef, Exception | NoClassDefFoundError -> 0x02ef, TryCatch #2 {Exception | NoClassDefFoundError -> 0x02ef, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0021, B:8:0x0031, B:10:0x0038, B:12:0x0046, B:14:0x0065, B:16:0x007e, B:18:0x0095, B:19:0x0098, B:21:0x009b, B:24:0x00b7, B:24:0x00b7, B:26:0x00cb, B:26:0x00cb, B:29:0x00e6, B:29:0x00e6, B:73:0x01bd, B:73:0x01bd, B:82:0x023b, B:82:0x023b, B:74:0x01ea, B:74:0x01ea, B:94:0x02c1, B:94:0x02c1, B:97:0x02d5, B:97:0x02d5, B:99:0x02db, B:99:0x02db, B:101:0x02e9, B:101:0x02e9, B:83:0x0240, B:83:0x0240, B:84:0x0273, B:84:0x0273, B:81:0x020f, B:81:0x020f, B:45:0x0149, B:45:0x0149, B:28:0x00d9, B:28:0x00d9, B:85:0x0274, B:85:0x0274, B:87:0x027e, B:87:0x027e, B:89:0x0284, B:89:0x0284, B:91:0x02b7, B:91:0x02b7), top: B:107:0x000e }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final WebResourceResponse zzL(String str, Map map) {
        WebResourceResponse webResourceResponse;
        int i2;
        InputStream inputStreamZzb;
        Long l;
        final boolean z;
        final boolean z2;
        final boolean z3;
        StringBuilder sb;
        try {
            Map map2 = new HashMap();
            zzcly zzclyVar = this.zza;
            if (zzclyVar.zzC() != null) {
                map2 = zzclyVar.zzC().zzaw;
            }
            String strZza = zzcff.zza(str, zzclyVar.getContext(), this.zzF, map2);
            if (!strZza.equals(str)) {
                return zzaf(strZza, map);
            }
            Parcelable.Creator<zzbic> creator = zzbic.CREATOR;
            zzbic zzbicVarZza = zzbic.zza(Uri.parse(str));
            if (zzbicVarZza != null) {
                HashMap map3 = new HashMap();
                map3.put(OSSHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, Marker.ANY_MARKER);
                map3.put(OSSHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, Marker.ANY_MARKER);
                Uri uri = Uri.parse(str);
                if (uri.getQueryParameterNames().contains("range")) {
                    List listZzg = zzgwo.zza(zzgvn.zzd('-')).zzg(uri.getQueryParameter("range"));
                    if (listZzg.size() == 2) {
                        int i3 = Integer.parseInt((String) listZzg.get(0));
                        int i4 = Integer.parseInt((String) listZzg.get(1)) + 1;
                        if (i3 > 0) {
                            zzbicVarZza.zzh = i3;
                        }
                        i2 = i4 - i3;
                    } else {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                String str2 = "X-Afma-Gcache-CachedBytes";
                webResourceResponse = null;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfz)).booleanValue()) {
                    zzbicVarZza.zzi = zzgwq.zza(zzclyVar.zzn());
                    zzbicVarZza.zzj = zzclyVar.zzp();
                    if (zzbicVarZza.zzg) {
                        l = (Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfB);
                    } else {
                        l = (Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfA);
                    }
                    try {
                        long jLongValue = l.longValue();
                        long jElapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
                        com.google.android.gms.ads.internal.zzt.zzz();
                        Future futureZza = zzbin.zza(zzclyVar.getContext(), zzbicVarZza);
                        try {
                            zzbio zzbioVar = (zzbio) futureZza.get(jLongValue, TimeUnit.MILLISECONDS);
                            try {
                                try {
                                    map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbioVar.zzc()));
                                    map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbioVar.zzd()));
                                    map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbioVar.zzf()));
                                    map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbioVar.zze()));
                                    inputStreamZzb = zzbioVar.zzb();
                                    if (i2 != -1) {
                                        try {
                                            inputStreamZzb = zzhca.zzb(inputStreamZzb, i2);
                                        } catch (InterruptedException e) {
                                            e = e;
                                            z3 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfE)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureZza.cancel(true);
                                            Thread.currentThread().interrupt();
                                            final long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmd
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.zza.zzX(z3, jElapsedRealtime2);
                                                }
                                            });
                                            sb = new StringBuilder(String.valueOf(jElapsedRealtime2).length() + 24);
                                            sb.append("Cache connection took ");
                                            sb.append(jElapsedRealtime2);
                                            sb.append("ms");
                                        } catch (ExecutionException e2) {
                                            e = e2;
                                            z2 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfE)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureZza.cancel(true);
                                            final long jElapsedRealtime3 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmc
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.zza.zzW(z2, jElapsedRealtime3);
                                                }
                                            });
                                            sb = new StringBuilder(String.valueOf(jElapsedRealtime3).length() + 24);
                                            sb.append("Cache connection took ");
                                            sb.append(jElapsedRealtime3);
                                            sb.append("ms");
                                        } catch (TimeoutException e3) {
                                            e = e3;
                                            z2 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfE)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureZza.cancel(true);
                                            final long jElapsedRealtime4 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmc
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.zza.zzW(z2, jElapsedRealtime4);
                                                }
                                            });
                                            sb = new StringBuilder(String.valueOf(jElapsedRealtime4).length() + 24);
                                            sb.append("Cache connection took ");
                                            sb.append(jElapsedRealtime4);
                                            sb.append("ms");
                                        }
                                    }
                                    final long jElapsedRealtime5 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                                    final boolean z4 = true;
                                    com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable(z4, jElapsedRealtime5) { // from class: com.google.android.gms.internal.ads.zzcmb
                                        private final /* synthetic */ long zzb;

                                        {
                                            this.zzb = jElapsedRealtime5;
                                        }

                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.zza.zzV(true, this.zzb);
                                        }
                                    });
                                    sb = new StringBuilder(String.valueOf(jElapsedRealtime5).length() + 24);
                                    sb.append("Cache connection took ");
                                    sb.append(jElapsedRealtime5);
                                    sb.append("ms");
                                } catch (Throwable th) {
                                    th = th;
                                    z = 1;
                                    final long jElapsedRealtime6 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                                    com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcme
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.zza.zzY(z, jElapsedRealtime6);
                                        }
                                    });
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(jElapsedRealtime6).length() + 24);
                                    sb2.append("Cache connection took ");
                                    sb2.append(jElapsedRealtime6);
                                    sb2.append("ms");
                                    com.google.android.gms.ads.internal.util.zze.zza(sb2.toString());
                                    throw th;
                                }
                            } catch (InterruptedException e4) {
                                e = e4;
                                inputStreamZzb = null;
                            } catch (ExecutionException e5) {
                                e = e5;
                                inputStreamZzb = null;
                                z2 = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfE)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureZza.cancel(true);
                                final long jElapsedRealtime7 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmc
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.zza.zzW(z2, jElapsedRealtime7);
                                    }
                                });
                                sb = new StringBuilder(String.valueOf(jElapsedRealtime7).length() + 24);
                                sb.append("Cache connection took ");
                                sb.append(jElapsedRealtime7);
                                sb.append("ms");
                                com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                                if (inputStreamZzb != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.zzj()) {
                                }
                            } catch (TimeoutException e6) {
                                e = e6;
                                inputStreamZzb = null;
                                z2 = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfE)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureZza.cancel(true);
                                final long jElapsedRealtime8 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmc
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.zza.zzW(z2, jElapsedRealtime8);
                                    }
                                });
                                sb = new StringBuilder(String.valueOf(jElapsedRealtime8).length() + 24);
                                sb.append("Cache connection took ");
                                sb.append(jElapsedRealtime8);
                                sb.append("ms");
                                com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                                if (inputStreamZzb != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.zzj()) {
                                }
                            }
                        } catch (InterruptedException e7) {
                            e = e7;
                            inputStreamZzb = null;
                            z3 = false;
                        } catch (ExecutionException e8) {
                            e = e8;
                            inputStreamZzb = null;
                            z2 = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfE)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureZza.cancel(true);
                            final long jElapsedRealtime9 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmc
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.zza.zzW(z2, jElapsedRealtime9);
                                }
                            });
                            sb = new StringBuilder(String.valueOf(jElapsedRealtime9).length() + 24);
                            sb.append("Cache connection took ");
                            sb.append(jElapsedRealtime9);
                            sb.append("ms");
                            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                            if (inputStreamZzb != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.zzj()) {
                            }
                        } catch (TimeoutException e9) {
                            e = e9;
                            inputStreamZzb = null;
                            z2 = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfE)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureZza.cancel(true);
                            final long jElapsedRealtime10 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmc
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.zza.zzW(z2, jElapsedRealtime10);
                                }
                            });
                            sb = new StringBuilder(String.valueOf(jElapsedRealtime10).length() + 24);
                            sb.append("Cache connection took ");
                            sb.append(jElapsedRealtime10);
                            sb.append("ms");
                            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                            if (inputStreamZzb != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.zzj()) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = 0;
                        }
                        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                    } catch (Throwable th3) {
                        th = th3;
                        z = str2;
                    }
                } else {
                    zzbhz zzbhzVarZzc = com.google.android.gms.ads.internal.zzt.zzj().zzc(zzbicVarZza);
                    if (zzbhzVarZzc == null || !zzbhzVarZzc.zza()) {
                        inputStreamZzb = null;
                    } else {
                        map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbhzVarZzc.zzd()));
                        map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbhzVarZzc.zzg()));
                        map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbhzVarZzc.zze()));
                        map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbhzVarZzc.zzf()));
                        inputStreamZzb = zzbhzVarZzc.zzb();
                        if (i2 != -1) {
                            inputStreamZzb = zzhca.zzb(inputStreamZzb, i2);
                        }
                    }
                }
                if (inputStreamZzb != null) {
                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                }
            } else {
                webResourceResponse = null;
            }
            return (com.google.android.gms.ads.internal.util.client.zzl.zzj() || !((Boolean) zzblo.zzb.zze()).booleanValue()) ? webResourceResponse : zzaf(str, map);
        } catch (Exception | NoClassDefFoundError e10) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e10, "AdWebViewClient.interceptRequest");
            return zzae();
        }
    }

    public final void zzM(boolean z) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzN() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzs = true;
            zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcly zzclyVar = this.zza.zza;
                    zzclyVar.zzah();
                    com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = zzclyVar.zzL();
                    if (zzmVarZzL != null) {
                        zzmVarZzL.zzu();
                    }
                }
            });
        }
    }

    public final void zzO(boolean z) {
        this.zzF = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzP(int i2, int i3) {
        zzbze zzbzeVar = this.zzz;
        if (zzbzeVar != null) {
            zzbzeVar.zze(i2, i3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzQ(Uri uri) {
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap map = this.zze;
        String path = uri.getPath();
        List list = (List) map.get(path);
        if (path == null || list == null) {
            com.google.android.gms.ads.internal.util.zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhU)).booleanValue() || com.google.android.gms.ads.internal.zzt.zzh().zza() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            zzcgv.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() throws Throwable {
                    int i2 = zzcmj.zzc;
                    com.google.android.gms.ads.internal.zzt.zzh().zza().zze(strSubstring);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgT)).booleanValue() && this.zzG.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgV)).intValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("Parsing gmsg query params on BG thread: ".concat(path));
                zzheh.zzs(com.google.android.gms.ads.internal.zzt.zzc().zzf(uri), new zzcma(this, list, path, uri), zzcgv.zzf);
                return;
            }
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        zzaa(com.google.android.gms.ads.internal.util.zzs.zzT(uri), list, path);
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzR(boolean z) {
        synchronized (this.zzf) {
            this.zzt = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzS(boolean z) {
        synchronized (this.zzf) {
            this.zzu = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzT(boolean z) {
        synchronized (this.zzf) {
            this.zzv = z;
        }
    }

    public final /* synthetic */ void zzU(View view, zzcer zzcerVar, int i2) {
        zzac(view, zzcerVar, i2 - 1);
    }

    public final /* synthetic */ void zzV(boolean z, long j) {
        zzY(true, j);
    }

    public final /* synthetic */ void zzZ(View view, zzcer zzcerVar, int i2) {
        zzac(view, zzcerVar, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zza(int i2, int i3, boolean z) {
        zzbzj zzbzjVar = this.zzx;
        if (zzbzjVar != null) {
            zzbzjVar.zzb(i2, i3);
        }
        zzbze zzbzeVar = this.zzz;
        if (zzbzeVar != null) {
            zzbzeVar.zzc(i2, i3, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzab(@Nullable com.google.android.gms.ads.internal.client.zza zzaVar, @Nullable zzbpi zzbpiVar, @Nullable com.google.android.gms.ads.internal.overlay.zzr zzrVar, @Nullable zzbpk zzbpkVar, @Nullable com.google.android.gms.ads.internal.overlay.zzad zzadVar, boolean z, @Nullable zzbqv zzbqvVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbzl zzbzlVar, @Nullable zzcer zzcerVar, @Nullable zzelr zzelrVar, @Nullable zzftx zzftxVar, @Nullable zzeaw zzeawVar, @Nullable zzbrp zzbrpVar, @Nullable zzdmj zzdmjVar, @Nullable zzbro zzbroVar, @Nullable zzbrh zzbrhVar, @Nullable zzbqt zzbqtVar, @Nullable zzcuo zzcuoVar, @Nullable zzebz zzebzVar, @Nullable zzddd zzdddVar, @Nullable zzdcx zzdcxVar, @Nullable zzdct zzdctVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar == null ? new com.google.android.gms.ads.internal.zzb(this.zza.getContext(), zzcerVar, null) : zzbVar;
        zzcly zzclyVar = this.zza;
        this.zzz = new zzbze(zzclyVar, zzbzlVar);
        this.zzb = zzcerVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbM)).booleanValue()) {
            zzB("/adMetadata", new zzbph(zzbpiVar));
        }
        if (zzbpkVar != null) {
            zzB("/appEvent", new zzbpj(zzbpkVar));
        }
        zzB("/backButton", zzbqr.zzj);
        zzB("/refresh", zzbqr.zzk);
        zzB("/canOpenApp", zzbqr.zzb);
        zzB("/canOpenURLs", zzbqr.zza);
        zzB("/canOpenIntents", zzbqr.zzc);
        zzB("/close", zzbqr.zzd);
        zzB("/customClose", zzbqr.zze);
        zzB("/instrument", zzbqr.zzn);
        zzB("/delayPageLoaded", zzbqr.zzp);
        zzB("/delayPageClosed", zzbqr.zzq);
        zzB("/getLocationInfo", zzbqr.zzr);
        zzB("/log", zzbqr.zzg);
        zzB("/mraid", new zzbqz(zzbVar2, this.zzz, zzbzlVar));
        zzbzj zzbzjVar = this.zzx;
        if (zzbzjVar != null) {
            zzB("/mraidLoaded", zzbzjVar);
        }
        com.google.android.gms.ads.internal.zzb zzbVar3 = zzbVar2;
        zzB("/open", new zzbrg(zzbVar3, this.zzz, zzelrVar, zzeawVar, zzcuoVar, zzdddVar, zzdctVar));
        zzB("/precache", new zzckf());
        zzB("/touch", zzbqr.zzi);
        zzB("/video", zzbqr.zzl);
        zzB("/videoMeta", zzbqr.zzm);
        if (zzelrVar == null || zzftxVar == null) {
            zzB("/click", zzbqr.zzb(zzdmjVar, zzcuoVar));
            zzB("/httpTrack", zzbqr.zzf);
        } else {
            zzB("/click", zzfmu.zza(zzelrVar, zzftxVar, zzcuoVar, zzdmjVar));
            zzB("/httpTrack", zzfmu.zzb(zzelrVar, zzftxVar));
        }
        if (com.google.android.gms.ads.internal.zzt.zzD().zzb(zzclyVar.getContext())) {
            Map map = new HashMap();
            if (zzclyVar.zzC() != null) {
                map = zzclyVar.zzC().zzaw;
            }
            zzB("/logScionEvent", new zzbqy(zzclyVar.getContext(), map));
        }
        if (zzbqvVar != null) {
            zzB("/setInterstitialProperties", new zzbqu(zzbqvVar));
        }
        if (zzbrpVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue()) {
                zzB("/inspectorNetworkExtras", zzbrpVar);
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkV)).booleanValue() && zzbroVar != null) {
            zzB("/shareSheet", zzbroVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziX)).booleanValue() && zzebzVar != null) {
            zzB("/onDeviceStorageEvent", new zzbra(zzebzVar));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzla)).booleanValue() && zzbrhVar != null) {
            zzB("/inspectorOutOfContextTest", zzbrhVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlf)).booleanValue() && zzbqtVar != null) {
            zzB("/inspectorStorage", zzbqtVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzns)).booleanValue()) {
            zzB("/bindPlayStoreOverlay", zzbqr.zzu);
            zzB("/presentPlayStoreOverlay", zzbqr.zzv);
            zzB("/expandPlayStoreOverlay", zzbqr.zzw);
            zzB("/collapsePlayStoreOverlay", zzbqr.zzx);
            zzB("/closePlayStoreOverlay", zzbqr.zzy);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzev)).booleanValue()) {
            zzB("/setPAIDPersonalizationEnabled", zzbqr.zzA);
            zzB("/resetPAID", zzbqr.zzz);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznM)).booleanValue() && zzclyVar.zzC() != null && zzclyVar.zzC().zzar) {
            zzB("/writeToLocalStorage", zzbqr.zzB);
            zzB("/clearLocalStorageKeys", zzbqr.zzC);
        }
        this.zzg = zzaVar;
        this.zzh = zzrVar;
        this.zzk = zzbpiVar;
        this.zzl = zzbpkVar;
        this.zzw = zzadVar;
        this.zzy = zzbVar3;
        this.zzm = zzdmjVar;
        this.zzA = zzeawVar;
        this.zzB = zzdcxVar;
        this.zzn = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzb(zzflq zzflqVar) {
        zzcly zzclyVar = this.zza;
        if (com.google.android.gms.ads.internal.zzt.zzD().zzb(zzclyVar.getContext())) {
            zzD("/logScionEvent");
            new HashMap();
            zzB("/logScionEvent", new zzbqy(zzclyVar.getContext(), zzflqVar.zzaw));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzc(zzcuo zzcuoVar) {
        zzD("/click");
        zzB("/click", zzbqr.zzb(this.zzm, zzcuoVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzd(zzcuo zzcuoVar, @Nullable zzelr zzelrVar, @Nullable zzftx zzftxVar) {
        zzD("/click");
        if (zzelrVar == null || zzftxVar == null) {
            zzB("/click", zzbqr.zzb(this.zzm, zzcuoVar));
        } else {
            zzB("/click", zzfmu.zza(zzelrVar, zzftxVar, zzcuoVar, this.zzm));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdU() {
        zzdmj zzdmjVar = this.zzm;
        if (zzdmjVar != null) {
            zzdmjVar.zzdU();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdv() {
        zzdmj zzdmjVar = this.zzm;
        if (zzdmjVar != null) {
            zzdmjVar.zzdv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zze(zzcuo zzcuoVar, @Nullable zzelr zzelrVar, @Nullable zzeaw zzeawVar) {
        zzD("/open");
        zzB("/open", new zzbrg(this.zzy, this.zzz, zzelrVar, zzeawVar, zzcuoVar, null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final com.google.android.gms.ads.internal.zzb zzh() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzi(@Nullable com.google.android.gms.ads.internal.zzb zzbVar) {
        this.zzy = zzbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzj(zzcer zzcerVar) {
        this.zzb = zzcerVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final boolean zzk() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzs;
        }
        return z;
    }

    public final boolean zzl() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzt;
        }
        return z;
    }

    public final boolean zzm() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzu;
        }
        return z;
    }

    public final boolean zzn() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzv;
        }
        return z;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zzo() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzp() {
        synchronized (this.zzf) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzq() {
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            zzcly zzclyVar = this.zza;
            WebView webViewZzD = zzclyVar.zzD();
            WeakHashMap weakHashMap = d7b.a;
            if (webViewZzD.isAttachedToWindow()) {
                zzac(webViewZzD, zzcerVar, 10);
                return;
            }
            zzad();
            zzclz zzclzVar = new zzclz(this, zzcerVar);
            this.zzI = zzclzVar;
            ((View) zzclyVar).addOnAttachStateChangeListener(zzclzVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzr() {
        synchronized (this.zzf) {
        }
        this.zzE++;
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzs() {
        this.zzE--;
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzt() {
        zzbiq zzbiqVar = this.zzd;
        if (zzbiqVar != null) {
            zzbiqVar.zzc(10005);
        }
        this.zzD = true;
        this.zzp = 10004;
        this.zzq = "Page loaded delay cancel.";
        zzu();
        this.zza.destroy();
    }

    public final void zzu() {
        if (this.zzi != null && ((this.zzC && this.zzE <= 0) || this.zzD || this.zzo)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue()) {
                zzcly zzclyVar = this.zza;
                if (zzclyVar.zzq() != null) {
                    zzbjy.zza(zzclyVar.zzq().zzc(), zzclyVar.zzi(), "awfllc");
                }
            }
            zzcnv zzcnvVar = this.zzi;
            boolean z = false;
            if (!this.zzD && !this.zzo) {
                z = true;
            }
            zzcnvVar.zza(z, this.zzp, this.zzq, this.zzr);
            this.zzi = null;
        }
        this.zza.zzap();
    }

    public final void zzv(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        zzcly zzclyVar = this.zza;
        boolean zZzW = zzclyVar.zzW();
        boolean z3 = false;
        boolean z4 = zzaj(zZzW, zzclyVar) || z2;
        if (z4 || !z) {
            z3 = true;
        }
        zzA(new AdOverlayInfoParcel(zzcVar, z4 ? null : this.zzg, zZzW ? null : this.zzh, this.zzw, zzclyVar.zzs(), zzclyVar, z3 ? null : this.zzm, str));
    }

    public final void zzw(String str, String str2, int i2) {
        zzemc zzemcVar = this.zzH;
        zzcly zzclyVar = this.zza;
        zzA(new AdOverlayInfoParcel(zzclyVar, zzclyVar.zzs(), str, str2, 14, zzemcVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.android.gms.internal.ads.zzbzy] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final void zzx(boolean z, int i2, boolean z2) {
        com.google.android.gms.ads.internal.client.zza zzaVar;
        zzdmj zzdmjVar;
        zzcly zzclyVar = this.zza;
        boolean zZzaj = zzaj(zzclyVar.zzW(), zzclyVar);
        boolean z3 = true;
        if (!zZzaj && z2) {
            z3 = false;
        }
        if (zZzaj) {
            zzaVar = null;
            zzdmjVar = null;
        } else {
            zzaVar = this.zzg;
            zzdmjVar = null;
        }
        zzdmj zzdmjVar2 = zzdmjVar;
        zzA(new AdOverlayInfoParcel(zzaVar, this.zzh, this.zzw, zzclyVar, z, i2, zzclyVar.zzs(), z3 ? zzdmjVar2 : this.zzm, zzai(zzclyVar) ? this.zzH : zzdmjVar2));
    }

    public final void zzy(boolean z, int i2, String str, boolean z2, boolean z3) {
        zzcly zzclyVar = this.zza;
        boolean zZzW = zzclyVar.zzW();
        boolean zZzaj = zzaj(zZzW, zzclyVar);
        boolean z4 = true;
        if (!zZzaj && z2) {
            z4 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zZzaj ? null : this.zzg;
        zzcmi zzcmiVar = zZzW ? null : new zzcmi(zzclyVar, this.zzh);
        zzbpi zzbpiVar = this.zzk;
        zzemc zzemcVar = null;
        zzbpk zzbpkVar = this.zzl;
        boolean z5 = z4;
        zzcmi zzcmiVar2 = zzcmiVar;
        com.google.android.gms.ads.internal.overlay.zzad zzadVar = this.zzw;
        VersionInfoParcel versionInfoParcelZzs = zzclyVar.zzs();
        zzdmj zzdmjVar = z5 ? null : this.zzm;
        if (zzai(zzclyVar)) {
            zzemcVar = this.zzH;
        }
        zzA(new AdOverlayInfoParcel(zzaVar, zzcmiVar2, zzbpiVar, zzbpkVar, zzadVar, zzclyVar, z, i2, str, versionInfoParcelZzs, zzdmjVar, zzemcVar, z3));
    }

    public final void zzz(boolean z, int i2, String str, String str2, boolean z2) {
        zzcly zzclyVar = this.zza;
        boolean zZzW = zzclyVar.zzW();
        boolean zZzaj = zzaj(zZzW, zzclyVar);
        boolean z3 = true;
        if (!zZzaj && z2) {
            z3 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zZzaj ? null : this.zzg;
        zzcmi zzcmiVar = zZzW ? null : new zzcmi(zzclyVar, this.zzh);
        zzbpi zzbpiVar = this.zzk;
        zzemc zzemcVar = null;
        zzbpk zzbpkVar = this.zzl;
        boolean z4 = z3;
        zzcmi zzcmiVar2 = zzcmiVar;
        com.google.android.gms.ads.internal.overlay.zzad zzadVar = this.zzw;
        VersionInfoParcel versionInfoParcelZzs = zzclyVar.zzs();
        zzdmj zzdmjVar = z4 ? null : this.zzm;
        if (zzai(zzclyVar)) {
            zzemcVar = this.zzH;
        }
        zzA(new AdOverlayInfoParcel(zzaVar, zzcmiVar2, zzbpiVar, zzbpkVar, zzadVar, zzclyVar, z, i2, str, str2, versionInfoParcelZzs, zzdmjVar, zzemcVar));
    }
}
