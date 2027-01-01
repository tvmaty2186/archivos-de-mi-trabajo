package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class zzkr {
    @Deprecated
    public static final zzkm zza(byte[] bArr) throws GeneralSecurityException {
        try {
            zzwb zzwbVarZzf = zzwb.zzf(bArr, zzacm.zza());
            for (zzwa zzwaVar : zzwbVarZzf.zzg()) {
                if (zzwaVar.zzc().zzc() == zzvn.UNKNOWN_KEYMATERIAL || zzwaVar.zzc().zzc() == zzvn.SYMMETRIC || zzwaVar.zzc().zzc() == zzvn.ASYMMETRIC_PRIVATE) {
                    throw new GeneralSecurityException("keyset contains secret key material");
                }
            }
            return zzkm.zza(zzwbVarZzf);
        } catch (zzadi unused) {
            j2b.m("invalid keyset");
            return null;
        }
    }
}
