package com.google.android.gms.internal.ads;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhax extends zzgzb {
    final /* synthetic */ zzhay zza;

    public zzhax(zzhay zzhayVar) {
        Objects.requireNonNull(zzhayVar);
        this.zza = zzhayVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i2) {
        zzhay zzhayVar = this.zza;
        zzgvz.zzl(i2, zzhayVar.zzx(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        int i3 = i2 + i2;
        Object obj = zzhayVar.zzw()[i3];
        Objects.requireNonNull(obj);
        Object obj2 = zzhayVar.zzw()[i3 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final boolean zzf() {
        return true;
    }
}
