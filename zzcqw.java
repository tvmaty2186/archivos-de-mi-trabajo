package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqw implements zzfjv {
    private final zzcqc zza;
    private Context zzb;
    private String zzc;
    private com.google.android.gms.ads.internal.client.zzr zzd;

    public /* synthetic */ zzcqw(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfjv
    public final zzfjw zza() {
        zzipn.zzc(this.zzb, Context.class);
        zzipn.zzc(this.zzc, String.class);
        zzipn.zzc(this.zzd, com.google.android.gms.ads.internal.client.zzr.class);
        return new zzcqx(this.zza, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzfjv
    public final /* bridge */ /* synthetic */ zzfjv zzb(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        zzrVar.getClass();
        this.zzd = zzrVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfjv
    public final /* bridge */ /* synthetic */ zzfjv zzc(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfjv
    public final /* bridge */ /* synthetic */ zzfjv zzd(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}
