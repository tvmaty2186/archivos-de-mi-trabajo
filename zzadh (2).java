package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzadh {
    final /* synthetic */ zzadi zza;
    private zzv zzb;

    public /* synthetic */ zzadh(zzadi zzadiVar, byte[] bArr) {
        Objects.requireNonNull(zzadiVar);
        this.zza = zzadiVar;
    }

    public final void zza(final zzbv zzbvVar) {
        zzt zztVar = new zzt();
        zztVar.zzv(zzbvVar.zzb);
        zztVar.zzw(zzbvVar.zzc);
        zztVar.zzo("video/raw");
        this.zzb = zztVar.zzQ();
        this.zza.zzC().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzadg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zza.zzB().zzd(zzbvVar);
            }
        });
    }

    public final void zzb(long j, long j2, boolean z) {
        if (z) {
            zzadi zzadiVar = this.zza;
            if (zzadiVar.zzA() != null) {
                zzadiVar.zzC().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzade
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zza.zzB().zzb();
                    }
                });
            }
        }
        zzv zzvVarZzQ = this.zzb;
        if (zzvVarZzQ == null) {
            zzvVarZzQ = new zzt().zzQ();
        }
        zzadi zzadiVar2 = this.zza;
        zzadiVar2.zzD().zzcT(j2, j, zzvVarZzQ, null);
        ((zzafi) zzadiVar2.zzz().remove()).zza(j);
    }
}
