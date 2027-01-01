package com.google.ads.interactivemedia.v3.impl;

import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdPeriodInfo;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.customui.CustomUi;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import defpackage.yz0;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzk implements AdEvent {
    private final AdEvent.AdEventType zza;

    @Nullable
    private final Ad zzb;
    private final Map zzc;

    @Nullable
    private final AdProgressInfo zzd;

    @Nullable
    private final AdPeriodInfo zze;
    private final zzpl zzf;

    public zzk(AdEvent.AdEventType adEventType, @Nullable Ad ad, Map map, @Nullable AdProgressInfo adProgressInfo, @Nullable AdPeriodInfo adPeriodInfo, @Nullable CustomUi customUi) {
        this.zza = adEventType;
        this.zzb = ad;
        this.zzc = map;
        this.zzd = adProgressInfo;
        this.zze = adPeriodInfo;
        this.zzf = zzpl.zzh(customUi);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzk)) {
            return false;
        }
        zzk zzkVar = (zzk) obj;
        return this.zza == zzkVar.zza && Objects.equals(this.zzb, zzkVar.zzb) && Objects.equals(this.zzc, zzkVar.zzc) && Objects.equals(this.zzd, zzkVar.zzd) && Objects.equals(this.zze, zzkVar.zze) && Objects.equals(this.zzf, zzkVar.zzf);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    public final Ad getAd() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    public final Map<String, String> getAdData() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    @Nullable
    public final AdPeriodInfo getAdPeriodInfo() {
        return this.zze;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    @Nullable
    public final AdProgressInfo getAdProgressInfo() {
        return this.zzd;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    @Nullable
    public final CustomUi getCustomUi() {
        return (CustomUi) this.zzf.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    public final AdEvent.AdEventType getType() {
        return this.zza;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        String str = String.format("AdEvent[type=%s, ad=%s, adProgressInfo=%s, customUi=%s", this.zza, this.zzb, this.zzd, this.zzf.zzd());
        Map map = this.zzc;
        String strH = "]";
        if (map != null) {
            StringBuilder sb = new StringBuilder("{");
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                sb.append((String) entry.getKey());
                sb.append(": ");
                sb.append((String) entry.getValue());
                if (it.hasNext()) {
                    sb.append(", ");
                }
            }
            sb.append("}");
            strH = yz0.h(", adData=", sb.toString(), "]");
        }
        return str.concat(strH);
    }
}
