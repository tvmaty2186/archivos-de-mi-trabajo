package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhgz {
    private final zzifx zza;
    private final String zzb;
    private final zzhgw zzc;

    private zzhgz(zzifx zzifxVar, String str, zzhgw zzhgwVar) {
        this.zza = zzifxVar;
        this.zzb = str;
        this.zzc = zzhgwVar;
    }

    public static zzhgz zza(String str, zzhgw zzhgwVar, zzifx zzifxVar) throws GeneralSecurityException {
        int i2 = zzhqq.zza;
        byte[] bArr = new byte[str.length()];
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < '!' || cCharAt > '~') {
                StringBuilder sb = new StringBuilder(String.valueOf(cCharAt).length() + 33);
                sb.append("Not a printable ASCII character: ");
                sb.append(cCharAt);
                throw new GeneralSecurityException(sb.toString());
            }
            bArr[i3] = (byte) cCharAt;
        }
        zzidx.zza(bArr);
        return new zzhgz(zzifxVar, str, zzhgwVar);
    }

    public final zzhgw zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final zzifx zzd() {
        return this.zza;
    }
}
