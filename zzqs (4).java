package com.google.ads.interactivemedia.v3.internal;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqs extends zzqu {
    private final transient zzqu zza;

    public zzqs(zzqu zzquVar) {
        this.zza = zzquVar;
    }

    private final int zzo(int i2) {
        return (this.zza.size() - 1) - i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqu, com.google.ads.interactivemedia.v3.internal.zzqp, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zzqu zzquVar = this.zza;
        zzpn.zzg(i2, zzquVar.size(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return zzquVar.get(zzo(i2));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqu, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.zza.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return zzo(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqu, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.zza.indexOf(obj);
        if (iIndexOf >= 0) {
            return zzo(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final boolean zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqu
    public final zzqu zzh() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqu, java.util.List
    /* JADX INFO: renamed from: zzi */
    public final zzqu subList(int i2, int i3) {
        zzqu zzquVar = this.zza;
        zzpn.zzi(i2, i3, zzquVar.size());
        return zzquVar.subList(zzquVar.size() - i3, zzquVar.size() - i2).zzh();
    }
}
