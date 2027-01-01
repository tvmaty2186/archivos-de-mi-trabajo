package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhhh {
    public static zzhgn zza(String str, zzhfz zzhfzVar) throws GeneralSecurityException {
        String str2;
        try {
            try {
                zzhvp zzhvpVarZzd = zzhvp.zzd(zzhgb.zza(str).zzb().zzaN(), zzigm.zzb());
                for (zzhvo zzhvoVar : zzhvpVarZzd.zzb()) {
                    if (zzhvoVar.zza().zzi() == 2 || zzhvoVar.zza().zzi() == 3 || zzhvoVar.zza().zzi() == 4) {
                        int iZzi = zzhvoVar.zza().zzi();
                        if (iZzi == 2) {
                            str2 = "UNKNOWN_KEYMATERIAL";
                        } else if (iZzi == 3) {
                            str2 = "SYMMETRIC";
                        } else if (iZzi == 4) {
                            str2 = "ASYMMETRIC_PRIVATE";
                        } else if (iZzi != 5) {
                            str2 = iZzi != 6 ? "UNRECOGNIZED" : "REMOTE";
                        } else {
                            str2 = "ASYMMETRIC_PUBLIC";
                        }
                        throw new GeneralSecurityException("keyset contains key material of type " + str2 + " for type url " + zzhvoVar.zza().zza());
                    }
                }
                return zzhgn.zza(zzhvpVarZzd, zzhfzVar);
            } catch (zzihu unused) {
                throw new GeneralSecurityException("invalid keyset");
            }
        } catch (IOException unused2) {
            j2b.m("Parse keyset failed");
            return null;
        }
    }
}
