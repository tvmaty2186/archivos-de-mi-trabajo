package com.google.android.gms.internal.measurement;

import defpackage.do3;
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
public abstract class zziy implements Serializable, Iterable<Byte> {
    public static final zziy zza = new zzjf(zzkj.zzb);
    private static final zzjb zzb = new zzji();
    private int zzc = 0;

    static {
        new zzja();
    }

    public static int zza(int i2, int i3, int i4) {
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

    public static zziy zzb(byte[] bArr) {
        return new zzjf(bArr);
    }

    public static zzjd zzc(int i2) {
        return new zzjd(i2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzc;
        if (iZzb == 0) {
            int iZzb2 = zzb();
            iZzb = zzb(iZzb2, 0, iZzb2);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzc = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzix(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return dv9.l(v10.l(zzb(), "<ByteString@", hexString, " size=", " contents=\""), zzb() <= 50 ? zzmq.zza(this) : do3.i(zzmq.zza(zza(0, 47)), "..."), "\">");
    }

    public abstract byte zza(int i2);

    public abstract zziy zza(int i2, int i3);

    public abstract void zza(zziv zzivVar) throws IOException;

    public abstract byte zzb(int i2);

    public abstract int zzb();

    public abstract int zzb(int i2, int i3, int i4);

    public static /* synthetic */ int zza(byte b) {
        return b & 255;
    }

    public final int zza() {
        return this.zzc;
    }

    public static zziy zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    public static zziy zza(byte[] bArr, int i2, int i3) {
        zza(i2, i2 + i3, bArr.length);
        return new zzjf(zzb.zza(bArr, i2, i3));
    }

    public static zziy zza(String str) {
        return new zzjf(str.getBytes(zzkj.zza));
    }
}
