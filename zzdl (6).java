package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.CuePoint;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamManager;
import com.google.ads.interactivemedia.v3.impl.data.AdImpl;
import com.google.ads.interactivemedia.v3.internal.zzeu;
import com.google.ads.interactivemedia.v3.internal.zzqw;
import com.google.ads.interactivemedia.v3.internal.zzub;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzdl extends zzbg implements StreamManager {
    private final String zza;
    private List zzb;

    public zzdl(String str, zzbv zzbvVar, zzeu zzeuVar, StreamDisplayContainer streamDisplayContainer, zzdo zzdoVar, @Nullable zzh zzhVar, zzcu zzcuVar, zzbq zzbqVar, zzub zzubVar, Context context, String str2, boolean z) {
        super(str, zzbvVar, zzeuVar, zzdoVar, streamDisplayContainer, zzhVar, zzcuVar, zzbqVar, zzubVar, context, z);
        this.zzb = new ArrayList();
        this.zza = str2;
        zzdoVar.zzk();
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final long getContentTimeMsForStreamTimeMs(long j) {
        long endTimeMs = j;
        for (CuePoint cuePoint : this.zzb) {
            if (cuePoint.getStartTimeMs() > cuePoint.getEndTimeMs()) {
                return 0L;
            }
            if (j >= cuePoint.getEndTimeMs()) {
                endTimeMs -= cuePoint.getEndTimeMs() - cuePoint.getStartTimeMs();
            } else if (j < cuePoint.getEndTimeMs() && j > cuePoint.getStartTimeMs()) {
                endTimeMs -= j - cuePoint.getStartTimeMs();
            }
        }
        return endTimeMs;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final List<CuePoint> getCuePoints() {
        return Collections.unmodifiableList(this.zzb);
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final CuePoint getPreviousCuePointForStreamTimeMs(long j) {
        CuePoint cuePoint = null;
        for (CuePoint cuePoint2 : this.zzb) {
            if (cuePoint2.getStartTimeMs() < j) {
                cuePoint = cuePoint2;
            }
        }
        return cuePoint;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final String getStreamId() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final long getStreamTimeMsForContentTimeMs(long j) {
        long endTimeMs = j;
        long startTimeMs = 0;
        long endTimeMs2 = 0;
        for (CuePoint cuePoint : this.zzb) {
            if (cuePoint.getStartTimeMs() > cuePoint.getEndTimeMs()) {
                return 0L;
            }
            startTimeMs += cuePoint.getStartTimeMs() - endTimeMs2;
            if (startTimeMs > j) {
                break;
            }
            endTimeMs += cuePoint.getEndTimeMs() - cuePoint.getStartTimeMs();
            endTimeMs2 = cuePoint.getEndTimeMs();
        }
        return endTimeMs;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final void loadThirdPartyStream(String str, List<? extends Map<String, String>> list) {
        zzqw zzqwVar = new zzqw();
        zzqwVar.zza("streamUrl", str);
        zzqwVar.zza("subtitles", list);
        zzj(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.loadStreamMetadata, zzqwVar.zzc());
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final void replaceAdTagParameters(Map<String, String> map) {
        if (map == null) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("adTagParameters", map);
        zzj(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.replaceAdTagParameters, map2);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzbg
    public final void zzc(zzbc zzbcVar) {
        zzdo zzdoVar = (zzdo) zzh();
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
        int iOrdinal = zzbcVar.zza.ordinal();
        if (iOrdinal == 3) {
            zzd().zzb();
        } else if (iOrdinal == 4) {
            this.zzb = zzbcVar.zzd;
        } else if (iOrdinal == 15) {
            double d = zzbcVar.zzh;
            StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 30);
            sb.append("Seek time when ad is skipped: ");
            sb.append(d);
            Log.i("IMASDK", sb.toString());
            zzdoVar.zzj(Math.round(zzbcVar.zzh * 1000.0d));
        } else if (iOrdinal != 16) {
            switch (iOrdinal) {
                case 24:
                    zzdoVar.zzf();
                    break;
                case 25:
                    zzdoVar.zzg();
                    zzd().zzb();
                    break;
                case 26:
                    zzdoVar.zzh();
                    break;
                case 27:
                    zzdoVar.zzi();
                    break;
            }
        } else {
            AdImpl adImpl = zzbcVar.zzb;
            if (adImpl != null && adImpl.isLinear() && !zze()) {
                zzd().zza();
            }
        }
        super.zzc(zzbcVar);
    }
}
