package com.google.android.gms.internal.ads;

import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhbw {
    private static final zzhbw zza = new zzhbt("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    private static final zzhbw zzb = new zzhbt("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    private static final zzhbw zzc;

    static {
        new zzhbv("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new zzhbv("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        zzc = new zzhbs("base16()", "0123456789ABCDEF");
    }

    public static zzhbw zzl() {
        return zza;
    }

    public static zzhbw zzm() {
        return zzb;
    }

    public static zzhbw zzn() {
        return zzc;
    }

    public abstract void zza(Appendable appendable, byte[] bArr, int i2, int i3) throws IOException;

    public abstract int zzb(byte[] bArr, CharSequence charSequence) throws zzhbu;

    public abstract int zzd(int i2);

    public abstract int zzf(int i2);

    public CharSequence zzg(CharSequence charSequence) {
        throw null;
    }

    public abstract zzhbw zzh();

    public abstract zzhbw zzi();

    public final String zzj(byte[] bArr, int i2, int i3) {
        zzgvz.zzn(0, i3, bArr.length);
        StringBuilder sb = new StringBuilder(zzd(i3));
        try {
            zza(sb, bArr, 0, i3);
            return sb.toString();
        } catch (IOException e) {
            zg0.o(e);
            return null;
        }
    }

    public final byte[] zzk(CharSequence charSequence) {
        try {
            CharSequence charSequenceZzg = zzg(charSequence);
            int iZzf = zzf(charSequenceZzg.length());
            byte[] bArr = new byte[iZzf];
            int iZzb = zzb(bArr, charSequenceZzg);
            if (iZzb == iZzf) {
                return bArr;
            }
            byte[] bArr2 = new byte[iZzb];
            System.arraycopy(bArr, 0, bArr2, 0, iZzb);
            return bArr2;
        } catch (zzhbu e) {
            zg0.t(e);
            return null;
        }
    }
}
