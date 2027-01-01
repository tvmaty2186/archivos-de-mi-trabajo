package com.google.android.gms.internal.ads;

import defpackage.ij6;
import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhqi {
    public static zzidx zza(zzhgw zzhgwVar, Integer num) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            if (num == null) {
                return zzhpo.zza;
            }
            j2b.m("RAW output prefix type cannot have an id requirement");
            return null;
        }
        if (num == null) {
            String string = zzhgwVar.toString();
            throw new GeneralSecurityException(ij6.q(new StringBuilder(string.length() + 40), "idRequirement must be non-null for ", string, " type"));
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhpo.zzb(num.intValue());
        }
        if (zzhgwVar == zzhgw.zzc || zzhgwVar == zzhgw.zze) {
            return zzhpo.zza(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    public static int zzb(zzhgv zzhgvVar) throws GeneralSecurityException {
        if (zzhgvVar.equals(zzhgv.zza)) {
            return 2;
        }
        if (zzhgvVar == zzhgv.zzb) {
            return 3;
        }
        if (zzhgvVar == zzhgv.zzc) {
            return 4;
        }
        if (zzhgvVar == zzhgv.zzd) {
            return 5;
        }
        if (zzhgvVar == zzhgv.zze) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(zzhgvVar.toString()));
    }

    public static zzhgv zzc(int i2) throws GeneralSecurityException {
        int i3 = i2 - 2;
        if (i3 == 0) {
            return zzhgv.zza;
        }
        if (i3 == 1) {
            return zzhgv.zzb;
        }
        if (i3 == 2) {
            return zzhgv.zzc;
        }
        if (i3 == 3) {
            return zzhgv.zzd;
        }
        if (i3 == 4) {
            return zzhgv.zze;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(Integer.toString(i3)));
    }

    public static zzhgw zzd(int i2) throws GeneralSecurityException {
        int i3 = i2 - 2;
        if (i3 == 0) {
            return zzhgw.zza;
        }
        if (i3 == 1) {
            return zzhgw.zzb;
        }
        if (i3 == 2) {
            return zzhgw.zzc;
        }
        if (i3 == 3) {
            return zzhgw.zzd;
        }
        if (i3 == 4) {
            return zzhgw.zze;
        }
        if (i3 == 5) {
            return zzhgw.zzf;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(Integer.toString(i3)));
    }

    public static int zze(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar.equals(zzhgw.zza)) {
            return 2;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return 3;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return 4;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return 5;
        }
        if (zzhgwVar == zzhgw.zze) {
            return 6;
        }
        if (zzhgwVar == zzhgw.zzf) {
            return 7;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
