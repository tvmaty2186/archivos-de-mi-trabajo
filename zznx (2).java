package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zznx {
    private final String zza;

    public zznx(String str) {
        this.zza = str;
    }

    private final byte[] zzf(byte[] bArr, byte[] bArr2, int i2) throws GeneralSecurityException {
        Mac mac = (Mac) zzxz.zzb.zza(this.zza);
        if (i2 > mac.getMacLength() * 255) {
            j2b.m("size too large");
            return null;
        }
        byte[] bArr3 = new byte[i2];
        mac.init(new SecretKeySpec(bArr, this.zza));
        byte[] bArrDoFinal = new byte[0];
        int i3 = 1;
        int i4 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i3);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i5 = i4 + length;
            if (i5 >= i2) {
                System.arraycopy(bArrDoFinal, 0, bArr3, i4, i2 - i4);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, i4, length);
            i3++;
            i4 = i5;
        }
    }

    private final byte[] zzg(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Mac mac = (Mac) zzxz.zzb.zza(this.zza);
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], this.zza));
        } else {
            mac.init(new SecretKeySpec(bArr2, this.zza));
        }
        return mac.doFinal(bArr);
    }

    public final int zza() throws GeneralSecurityException {
        return Mac.getInstance(this.zza).getMacLength();
    }

    public final byte[] zzb(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, String str2, byte[] bArr4, int i2) throws GeneralSecurityException {
        return zzf(zzg(zzol.zze("eae_prk", bArr2, bArr4), null), zzol.zzf("shared_secret", bArr3, bArr4, i2), i2);
    }

    public final byte[] zzc() throws GeneralSecurityException {
        String str = this.zza;
        int iHashCode = str.hashCode();
        if (iHashCode != 984523022) {
            if (iHashCode != 984524074) {
                if (iHashCode == 984525777 && str.equals("HmacSha512")) {
                    return zzol.zzh;
                }
            } else if (str.equals("HmacSha384")) {
                return zzol.zzg;
            }
        } else if (str.equals("HmacSha256")) {
            return zzol.zzf;
        }
        j2b.m("Could not determine HPKE KDF ID");
        return null;
    }

    public final byte[] zzd(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, int i2) throws GeneralSecurityException {
        return zzf(bArr, zzol.zzf(str, bArr2, bArr3, i2), i2);
    }

    public final byte[] zze(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) throws GeneralSecurityException {
        return zzg(zzol.zze(str, bArr2, bArr3), bArr);
    }
}
