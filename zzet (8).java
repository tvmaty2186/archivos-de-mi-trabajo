package com.google.ads.interactivemedia.v3.internal;

import android.os.Build;
import android.util.Base64;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.impl.JavaScriptMessage;
import com.google.ads.interactivemedia.v3.impl.data.InstrumentationData;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzet {
    private final com.google.ads.interactivemedia.v3.impl.zzbz zzb;
    private final zzfa zzc;
    private final Queue zza = new ConcurrentLinkedQueue();
    private int zzd = 1;

    public zzet(com.google.ads.interactivemedia.v3.impl.zzbz zzbzVar, zzfa zzfaVar) {
        this.zzb = zzbzVar;
        this.zzc = zzfaVar;
    }

    public static String zza() {
        zzafo zzafoVarZza = zzafp.zza();
        zzafoVarZza.zzc(Build.MODEL);
        zzafoVarZza.zzb(Build.MANUFACTURER);
        zzafoVarZza.zza(Build.VERSION.RELEASE);
        return Base64.encodeToString(((zzafp) zzafoVarZza.zzal()).zzaq(), 0);
    }

    public static zzafw zzd(long j, long j2) {
        zzafv zzafvVarZza = zzafw.zza();
        zzafvVarZza.zza(j);
        zzafvVarZza.zzb(j2);
        return (zzafw) zzafvVarZza.zzal();
    }

    private final void zzj(InstrumentationData instrumentationData) {
        JavaScriptMessage javaScriptMessage = new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsLoader, JavaScriptMessage.MsgType.nativeInstrumentation, Marker.ANY_MARKER, instrumentationData, null);
        int i2 = this.zzd;
        int i3 = i2 - 1;
        if (i2 == 0) {
            throw null;
        }
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            this.zzb.zzj(javaScriptMessage);
        } else {
            Queue queue = this.zza;
            if (queue.size() > 6) {
                this.zzd = 3;
            } else {
                queue.add(javaScriptMessage);
            }
        }
    }

    public final zzafx zzb() {
        return this.zzc.zza();
    }

    public final zzafx zzc(String str) {
        return this.zzc.zzc(str);
    }

    public final void zze(String str) {
        zzfa zzfaVar = this.zzc;
        zzpl zzplVarZzd = zzfaVar.zzd(str);
        if (zzplVarZzd.zza()) {
            zzafu zzafuVar = (zzafu) zzplVarZzd.zzb();
            zzj(InstrumentationData.createForLatencyMeasurement(System.currentTimeMillis(), InstrumentationData.Component.LATENCY_MEASUREMENT_TRACKER, InstrumentationData.Method.FLUSH_LATENCY_MEASUREMENT, Base64.encodeToString(zzafuVar.zzaq(), 0)));
            zzfaVar.zzf(str);
        }
    }

    public final void zzf() {
        this.zzc.zze();
    }

    public final void zzg(AdErrorEvent adErrorEvent) {
        zzj(InstrumentationData.create(System.currentTimeMillis(), adErrorEvent, zza()));
    }

    public final void zzh(InstrumentationData.Component component, InstrumentationData.Method method, Throwable th) {
        zzj(InstrumentationData.create(System.currentTimeMillis(), component, method, th, zza()));
    }

    public final void zzi(boolean z) {
        if (!z) {
            this.zzd = 3;
            this.zza.clear();
            return;
        }
        this.zzd = 2;
        Queue queue = this.zza;
        for (JavaScriptMessage javaScriptMessage = (JavaScriptMessage) queue.poll(); javaScriptMessage != null; javaScriptMessage = (JavaScriptMessage) queue.poll()) {
            this.zzb.zzj(javaScriptMessage);
        }
    }
}
