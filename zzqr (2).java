package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqr extends zzpa {
    public zzqr() {
        super(zzup.class, new zzqp(zzkq.class));
    }

    public static final void zzh(zzup zzupVar) throws GeneralSecurityException {
        zzys.zzb(zzupVar.zza(), 0);
        if (zzupVar.zzh().zzd() >= 16) {
            zzn(zzupVar.zzg());
        } else {
            j2b.m("key too short");
        }
    }

    public static /* bridge */ /* synthetic */ zzoy zzm(int i2, int i3, int i4, int i5) {
        zzur zzurVarZzc = zzus.zzc();
        zzuu zzuuVarZzc = zzuv.zzc();
        zzuuVarZzc.zzb(i4);
        zzuuVarZzc.zza(i3);
        zzurVarZzc.zzb((zzuv) zzuuVarZzc.zzan());
        zzurVarZzc.zza(i2);
        return new zzoy((zzus) zzurVarZzc.zzan(), i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzn(zzuv zzuvVar) throws GeneralSecurityException {
        if (zzuvVar.zza() < 10) {
            j2b.m("tag size too small");
            return;
        }
        int iZzg = zzuvVar.zzg() - 2;
        if (iZzg == 1) {
            if (zzuvVar.zza() <= 20) {
                return;
            }
            j2b.m("tag size too big");
            return;
        }
        if (iZzg == 2) {
            if (zzuvVar.zza() <= 48) {
                return;
            }
            j2b.m("tag size too big");
            return;
        }
        if (iZzg == 3) {
            if (zzuvVar.zza() <= 32) {
                return;
            }
            j2b.m("tag size too big");
        } else if (iZzg == 4) {
            if (zzuvVar.zza() <= 64) {
                return;
            }
            j2b.m("tag size too big");
        } else if (iZzg != 5) {
            j2b.m("unknown hash type");
        } else {
            if (zzuvVar.zza() <= 28) {
                return;
            }
            j2b.m("tag size too big");
        }
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final zzoz zza() {
        return new zzqq(this, zzus.class);
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final zzvn zzb() {
        return zzvn.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final /* synthetic */ zzaef zzc(zzaby zzabyVar) throws zzadi {
        return zzup.zzf(zzabyVar, zzacm.zza());
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final /* bridge */ /* synthetic */ void zze(zzaef zzaefVar) throws GeneralSecurityException {
        zzh((zzup) zzaefVar);
    }

    @Override // com.google.android.gms.internal.pal.zzpa
    public final int zzf() {
        return 2;
    }
}
