package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcqn {
    private zzcoq zza;
    private zzcrk zzb;
    private zzfqz zzc;
    private zzcry zzd;
    private zzfnm zze;

    public /* synthetic */ zzcqn(byte[] bArr) {
    }

    public final zzcqn zza(zzcoq zzcoqVar) {
        this.zza = zzcoqVar;
        return this;
    }

    public final zzcqn zzb(zzcrk zzcrkVar) {
        this.zzb = zzcrkVar;
        return this;
    }

    public final zzcoo zzc() {
        zzipn.zzc(this.zza, zzcoq.class);
        zzipn.zzc(this.zzb, zzcrk.class);
        if (this.zzc == null) {
            this.zzc = new zzfqz();
        }
        if (this.zzd == null) {
            this.zzd = new zzcry();
        }
        if (this.zze == null) {
            this.zze = new zzfnm();
        }
        return new zzcqc(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    private zzcqn() {
        throw null;
    }
}
