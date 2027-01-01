package com.google.ads.interactivemedia.v3.internal;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqt extends zzqu {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzqu zzc;

    public zzqt(zzqu zzquVar, int i2, int i3) {
        Objects.requireNonNull(zzquVar);
        this.zzc = zzquVar;
        this.zza = i2;
        this.zzb = i3;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zzpn.zzg(i2, this.zzb, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.zzc.get(i2 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqu, java.util.List
    /* JADX INFO: renamed from: zzi */
    public final zzqu subList(int i2, int i3) {
        zzpn.zzi(i2, i3, this.zzb);
        int i4 = this.zza;
        return this.zzc.subList(i2 + i4, i3 + i4);
    }
}
