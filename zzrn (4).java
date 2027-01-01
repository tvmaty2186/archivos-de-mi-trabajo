package com.google.ads.interactivemedia.v3.internal;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzrn extends zzqu {
    final /* synthetic */ zzro zza;

    public zzrn(zzro zzroVar) {
        Objects.requireNonNull(zzroVar);
        this.zza = zzroVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i2) {
        zzro zzroVar = this.zza;
        zzpn.zzg(i2, zzroVar.zzn(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        int i3 = i2 + i2;
        Object obj = zzroVar.zzh()[i3];
        Objects.requireNonNull(obj);
        Object obj2 = zzroVar.zzh()[i3 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzn();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final boolean zzf() {
        return true;
    }
}
