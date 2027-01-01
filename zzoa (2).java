package com.google.android.gms.internal.pal;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzoa implements zzjx {
    private final zzoe zza;
    private final zzoc zzb;
    private final zzny zzc;
    private final zznx zzd;

    private zzoa(zzoe zzoeVar, zzoc zzocVar, zznx zznxVar, zzny zznyVar, int i2, byte[] bArr) {
        this.zza = zzoeVar;
        this.zzb = zzocVar;
        this.zzd = zznxVar;
        this.zzc = zznyVar;
    }

    public static zzoa zza(zzvg zzvgVar) throws GeneralSecurityException {
        zzoe zzoeVarZza;
        if (!zzvgVar.zzk()) {
            zg0.p("HpkePrivateKey is missing public_key field.");
            return null;
        }
        if (!zzvgVar.zzf().zzl()) {
            zg0.p("HpkePrivateKey.public_key is missing params field.");
            return null;
        }
        if (zzvgVar.zzg().zzs()) {
            zg0.p("HpkePrivateKey.private_key is empty.");
            return null;
        }
        zzvd zzvdVarZzc = zzvgVar.zzf().zzc();
        zzoc zzocVarZzb = zzof.zzb(zzvdVarZzc);
        zznx zznxVarZzc = zzof.zzc(zzvdVarZzc);
        zzny zznyVarZza = zzof.zza(zzvdVarZzc);
        int iZzg = zzvdVarZzc.zzg();
        int i2 = 1;
        if (iZzg - 2 != 1) {
            zg0.p("Unable to determine KEM-encoding length for ".concat(zzux.zza(iZzg)));
            return null;
        }
        int iZzg2 = zzvgVar.zzf().zzc().zzg() - 2;
        if (iZzg2 == 1) {
            zzoeVarZza = zzop.zza(zzvgVar.zzg().zzt());
        } else {
            if (iZzg2 != 2 && iZzg2 != 3 && iZzg2 != 4) {
                j2b.m("Unrecognized HPKE KEM identifier");
                return null;
            }
            byte[] bArrZzt = zzvgVar.zzg().zzt();
            byte[] bArrZzt2 = zzvgVar.zzf().zzh().zzt();
            int iZzg3 = zzvgVar.zzf().zzc().zzg() - 2;
            if (iZzg3 != 2) {
                if (iZzg3 == 3) {
                    i2 = 2;
                } else {
                    if (iZzg3 != 4) {
                        j2b.m("Unrecognized NIST HPKE KEM identifier");
                        return null;
                    }
                    i2 = 3;
                }
            }
            zzoeVarZza = zzon.zza(bArrZzt, bArrZzt2, i2);
        }
        return new zzoa(zzoeVarZza, zzocVarZzb, zznxVarZzc, zznyVarZza, 32, null);
    }
}
