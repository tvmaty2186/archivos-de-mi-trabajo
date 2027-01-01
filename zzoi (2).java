package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzoi extends zzpr {
    public zzoi() {
        super(zzvg.class, zzvj.class, new zzog(zzjx.class));
    }

    public static /* bridge */ /* synthetic */ zzoy zzg(int i2, int i3, int i4, int i5) {
        zzvc zzvcVarZza = zzvd.zza();
        zzvcVarZza.zzc(i2);
        zzvcVarZza.zzb(i3);
        zzvcVarZza.zza(i4);
        zzvd zzvdVar = (zzvd) zzvcVarZza.zzan();
        zzuz zzuzVarZza = zzva.zza();
        zzuzVarZza.zza(zzvdVar);
        return new zzoy((zzva) zzuzVarZza.zzan(), i5);
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final zzoz zza() {
        return new zzoh(this, zzva.class);
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final zzvn zzb() {
        return zzvn.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final /* synthetic */ zzaef zzc(zzaby zzabyVar) throws zzadi {
        return zzvg.zze(zzabyVar, zzacm.zza());
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.HpkePrivateKey";
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final /* bridge */ /* synthetic */ void zze(zzaef zzaefVar) throws GeneralSecurityException {
        zzvg zzvgVar = (zzvg) zzaefVar;
        if (zzvgVar.zzg().zzs()) {
            j2b.m("Private key is empty.");
        } else if (!zzvgVar.zzk()) {
            j2b.m("Missing public key.");
        } else {
            zzys.zzb(zzvgVar.zza(), 0);
            zzol.zza(zzvgVar.zzf().zzc());
        }
    }
}
