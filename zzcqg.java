package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqg implements zzfgr {
    private final zzcqc zza;
    private Context zzb;
    private String zzc;

    public /* synthetic */ zzcqg(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfgr
    public final zzfgs zza() {
        zzipn.zzc(this.zzb, Context.class);
        zzipn.zzc(this.zzc, String.class);
        return new zzcqh(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzfgr
    public final /* bridge */ /* synthetic */ zzfgr zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfgr
    public final /* bridge */ /* synthetic */ zzfgr zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}
