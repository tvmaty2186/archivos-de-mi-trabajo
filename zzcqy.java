package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqy implements zzeit {
    private final zzcqc zza;
    private Context zzb;

    public /* synthetic */ zzcqy(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeit
    public final zzeiu zza() {
        zzipn.zzc(this.zzb, Context.class);
        return new zzcqz(this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzeit
    public final /* bridge */ /* synthetic */ zzeit zzb(Context context) {
        this.zzb = context;
        return this;
    }
}
