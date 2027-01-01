package com.google.android.gms.internal.play_billing;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.v10;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzev implements Iterable, Serializable {
    public static final zzev zza = new zzet(zzga.zzb);
    private int zzb = 0;

    static {
        int i2 = zzei.zza;
    }

    public static int zzj(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            l2c.i(ij6.k(i2, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i3 < i2) {
            l2c.i(jl5.e(i2, i3, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        l2c.i(jl5.e(i3, i4, "End index: ", " >= "));
        return 0;
    }

    public static zzev zzk(byte[] bArr, int i2, int i3) {
        try {
            zzj(i2, i2 + i3, bArr.length);
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            return new zzet(bArr2);
        } catch (zzgc e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzl(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i2 + i4;
        zzj(i2, i5, bArr.length);
        zzj(i3, i4 + i3, bArr2.length);
        while (i2 < i5) {
            if (bArr[i2] != bArr2[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzev)) {
            return false;
        }
        zzev zzevVar = (zzev) obj;
        int iZze = zze();
        if (iZze != zzevVar.zze()) {
            return false;
        }
        if (iZze == 0) {
            return true;
        }
        int i2 = this.zzb;
        int i3 = zzevVar.zzb;
        if (i2 == 0 || i3 == 0 || i2 == i3) {
            return zzh(zzevVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzd = this.zzb;
        if (iZzd == 0) {
            int iZze = zze();
            iZzd = zzd(iZze, 0, iZze);
            if (iZzd == 0) {
                iZzd = 1;
            }
            this.zzb = iZzd;
        }
        return iZzd;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzen(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return dv9.l(v10.l(zze(), "<ByteString@", hexString, " size=", " contents=\""), zze() <= 50 ? zzhz.zza(this) : zzhz.zza(zzf(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i2);

    public abstract byte zzb(int i2);

    public abstract int zzd(int i2, int i3, int i4);

    public abstract int zze();

    public abstract zzev zzf(int i2, int i3);

    public abstract void zzg(zzem zzemVar) throws IOException;

    public abstract boolean zzh(zzev zzevVar);
}
