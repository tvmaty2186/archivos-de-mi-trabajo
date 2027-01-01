package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqh extends zzpa {
    public zzqh() {
        super(zzrm.class, new zzqf(zzkq.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzm(zzrs zzrsVar) throws GeneralSecurityException {
        if (zzrsVar.zza() < 10) {
            j2b.m("tag size too short");
        } else {
            if (zzrsVar.zza() <= 16) {
                return;
            }
            j2b.m("tag size too long");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzn(int i2) throws GeneralSecurityException {
        if (i2 == 32) {
            return;
        }
        j2b.m("AesCmacKey size wrong, must be 32 bytes");
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final zzoz zza() {
        return new zzqg(this, zzrp.class);
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final zzvn zzb() {
        return zzvn.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final /* synthetic */ zzaef zzc(zzaby zzabyVar) throws zzadi {
        return zzrm.zze(zzabyVar, zzacm.zza());
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final /* bridge */ /* synthetic */ void zze(zzaef zzaefVar) throws GeneralSecurityException {
        zzrm zzrmVar = (zzrm) zzaefVar;
        zzys.zzb(zzrmVar.zza(), 0);
        zzn(zzrmVar.zzg().zzd());
        zzm(zzrmVar.zzf());
    }
}
