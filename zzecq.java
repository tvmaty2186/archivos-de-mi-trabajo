package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzecq implements zzecf {
    private final long zza;
    private final zzeuv zzb;

    public zzecq(long j, Context context, zzecj zzecjVar, zzcoo zzcooVar, String str) {
        this.zza = j;
        zzfjv zzfjvVarZzn = zzcooVar.zzn();
        zzfjvVarZzn.zzd(context);
        zzfjvVarZzn.zzb(new com.google.android.gms.ads.internal.client.zzr());
        zzfjvVarZzn.zzc(str);
        zzeuv zzeuvVarZza = zzfjvVarZzn.zza().zza();
        this.zzb = zzeuvVarZza;
        zzeuvVarZza.zzg(new zzecp(this, zzecjVar));
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zza(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        this.zzb.zzd(zzmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzb() {
        this.zzb.zzQ(new vb7(null));
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzc() {
        this.zzb.zzb();
    }

    public final /* synthetic */ long zzd() {
        return this.zza;
    }
}
