package com.google.ads.interactivemedia.v3.impl;

import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdPeriodInfo;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.impl.data.AdImpl;
import com.google.ads.interactivemedia.v3.internal.zzagf;
import com.google.ads.interactivemedia.v3.internal.zzagj;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbc {
    public final AdEvent.AdEventType zza;

    @Nullable
    public final AdImpl zzb;

    @Nullable
    public Map zzc;
    public List zzd = new ArrayList();
    public zzpl zze;

    @Nullable
    AdProgressInfo zzf;

    @Nullable
    AdPeriodInfo zzg;
    public double zzh;

    public zzbc(AdEvent.AdEventType adEventType, @Nullable AdImpl adImpl, @Nullable zzbp zzbpVar) {
        this.zze = zzpl.zzf();
        this.zza = adEventType;
        this.zzb = adImpl;
        this.zze = zzpl.zzh(zzbpVar);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        return zzagf.zzc(this, obj, false, null, false, new String[0]);
    }

    public final int hashCode() {
        return zzagj.zzb(this, new String[0]);
    }
}
