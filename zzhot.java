package com.google.android.gms.internal.ads;

import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhot extends zzhgt {
    private final String zza;
    private final zzhgw zzb;

    public /* synthetic */ zzhot(String str, zzhgw zzhgwVar, byte[] bArr) {
        this.zza = str;
        this.zzb = zzhgwVar;
    }

    public final String toString() {
        return jl5.i("(typeUrl=", this.zza, ", outputPrefixType=", this.zzb.toString(), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzb != zzhgw.zzd;
    }
}
