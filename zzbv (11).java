package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.ads.interactivemedia.v3.impl.data.WebViewInitData;
import com.google.ads.interactivemedia.v3.internal.zzafx;
import com.google.ads.interactivemedia.v3.internal.zzdx;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzuj;
import com.google.ads.interactivemedia.v3.internal.zzux;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.zu5;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbv implements zzby, zzbz {

    @Nullable
    final TestingConfiguration zza;
    private final zzcj zzc;
    private final Map zzb = new HashMap();
    private final Queue zzd = new ConcurrentLinkedQueue();
    private final zzuj zze = zzuj.zze();
    private boolean zzf = false;

    public zzbv(zzcj zzcjVar, Context context, @Nullable TestingConfiguration testingConfiguration) {
        this.zza = testingConfiguration;
        this.zzc = zzcjVar;
        zzcjVar.zzf(this);
    }

    public static zzbv zza(Context context, @Nullable TestingConfiguration testingConfiguration, JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent, zzafx zzafxVar, ExecutorService executorService) {
        final zzbv zzbvVar = new zzbv(zzcj.zza(context, javaScriptNativeBridgeUriComponent, zzafxVar, executorService), context, testingConfiguration);
        zzbvVar.zzg(Marker.ANY_MARKER, JavaScriptMessage.MsgChannel.webViewLoaded, new zzby() { // from class: com.google.ads.interactivemedia.v3.impl.zzbu
            @Override // com.google.ads.interactivemedia.v3.impl.zzby
            public final /* synthetic */ void zzd(JavaScriptMessage javaScriptMessage) {
                this.zza.zzk(javaScriptMessage);
            }
        });
        return zzbvVar;
    }

    private final void zzl() {
        if (this.zzf) {
            Queue queue = this.zzd;
            for (JavaScriptMessage javaScriptMessage = (JavaScriptMessage) queue.poll(); javaScriptMessage != null; javaScriptMessage = (JavaScriptMessage) queue.poll()) {
                this.zzc.zze(javaScriptMessage);
            }
        }
    }

    public final zu5 zzb() {
        return this.zze;
    }

    public final zzdx zzc() {
        return this.zzc.zzc();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzby
    public final void zzd(JavaScriptMessage javaScriptMessage) {
        zzby zzbyVar;
        String strZzd = javaScriptMessage.zzd();
        JavaScriptMessage.MsgType msgTypeZzb = javaScriptMessage.zzb();
        String strName = javaScriptMessage.zza().name();
        String strName2 = msgTypeZzb.name();
        StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 23 + String.valueOf(strName2).length() + 1);
        dv9.x(sb, "Received js message: ", strName, " [", strName2);
        sb.append("]");
        zzfc.zza(sb.toString());
        Map map = this.zzb;
        if (!map.containsKey(strZzd) || (zzbyVar = (zzby) ((Map) map.get(strZzd)).get(javaScriptMessage.zza())) == null) {
            return;
        }
        zzbyVar.zzd(javaScriptMessage);
    }

    public final zu5 zze(Map map) {
        String strZzd = new zzux().zzd(map);
        return this.zzc.zzd(ij6.q(new StringBuilder(strZzd.length() + 46), "google.ima.NativeBridge.calculateIdlessState(", strZzd, ")"));
    }

    public final void zzf(zzci zzciVar) {
        this.zzc.zzi(zzciVar);
    }

    public final void zzg(String str, JavaScriptMessage.MsgChannel msgChannel, zzby zzbyVar) {
        Map map = this.zzb;
        if (!map.containsKey(str)) {
            map.put(str, new HashMap());
        }
        ((Map) map.get(str)).put(msgChannel, zzbyVar);
    }

    public final void zzh(String str) {
        this.zzb.remove(str);
    }

    public final void zzi() {
        this.zzc.zzh();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzbz
    public final void zzj(JavaScriptMessage javaScriptMessage) {
        String strName = javaScriptMessage.zza().name();
        String strName2 = javaScriptMessage.zzb().name();
        StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 22 + String.valueOf(strName2).length() + 1);
        dv9.x(sb, "Sending js message: ", strName, " [", strName2);
        sb.append("]");
        zzfc.zza(sb.toString());
        this.zzd.add(javaScriptMessage);
        zzl();
    }

    public final /* synthetic */ void zzk(JavaScriptMessage javaScriptMessage) {
        WebViewInitData.JavaScriptNativeBridgeInitData javaScriptNativeBridgeInitData = (WebViewInitData.JavaScriptNativeBridgeInitData) javaScriptMessage.zzc();
        zzcj zzcjVar = this.zzc;
        if (!zzcjVar.zzb().zza()) {
            this.zze.zzb(new IllegalStateException("Webview is not present during initialization."));
            return;
        }
        zzcg zzcgVar = (zzcg) zzcjVar.zzb().zzb();
        zzg(Marker.ANY_MARKER, JavaScriptMessage.MsgChannel.omid, zzcgVar.zzb());
        this.zzf = true;
        this.zze.zza(new WebViewInitData(javaScriptNativeBridgeInitData, zzcgVar.zza(), zzcgVar.zzb()));
        zzl();
    }
}
