package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzkm {
    private final zzwb zza;
    private final zzrb zzb = zzrb.zza;

    private zzkm(zzwb zzwbVar) {
        this.zza = zzwbVar;
    }

    public static final zzkm zza(zzwb zzwbVar) throws GeneralSecurityException {
        if (zzwbVar != null && zzwbVar.zza() > 0) {
            return new zzkm(zzwbVar);
        }
        j2b.m("empty keyset");
        return null;
    }

    public static final zzkm zzb(zzkn zzknVar) throws GeneralSecurityException, IOException {
        try {
            zzwb zzwbVarZzb = zzknVar.zzb();
            for (zzwa zzwaVar : zzwbVarZzb.zzg()) {
                if (zzwaVar.zzc().zzc() == zzvn.UNKNOWN_KEYMATERIAL || zzwaVar.zzc().zzc() == zzvn.SYMMETRIC || zzwaVar.zzc().zzc() == zzvn.ASYMMETRIC_PRIVATE) {
                    throw new GeneralSecurityException("keyset contains key material of type " + zzwaVar.zzc().zzc().name() + " for type url " + zzwaVar.zzc().zzg());
                }
            }
            return zza(zzwbVarZzb);
        } catch (zzadi unused) {
            j2b.m("invalid keyset");
            return null;
        }
    }

    public final String toString() {
        return zzlh.zza(this.zza).toString();
    }

    public final Object zzc(Class cls) throws GeneralSecurityException {
        Class clsZze = zzlf.zze(cls);
        if (clsZze == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        zzlh.zzb(this.zza);
        zzku zzkuVar = new zzku(clsZze, null);
        zzkuVar.zzc(this.zzb);
        for (zzwa zzwaVar : this.zza.zzg()) {
            if (zzwaVar.zzi() == 3) {
                Object objZzf = zzlf.zzf(zzwaVar.zzc(), clsZze);
                if (zzwaVar.zza() == this.zza.zzc()) {
                    zzkuVar.zza(objZzf, zzwaVar);
                } else {
                    zzkuVar.zzb(objZzf, zzwaVar);
                }
            }
        }
        return zzlf.zzj(zzkuVar.zzd(), cls);
    }
}
