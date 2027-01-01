package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcrc implements zzflj {
    private final zzcqc zza;
    private Context zzb;
    private String zzc;

    public /* synthetic */ zzcrc(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzflj
    public final zzflk zza() {
        zzipn.zzc(this.zzb, Context.class);
        return new zzcrd(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzflj
    public final /* synthetic */ zzflj zzb(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzflj
    public final /* bridge */ /* synthetic */ zzflj zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}
