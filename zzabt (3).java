package com.google.ads.interactivemedia.v3.internal;

import defpackage.a23;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.l2c;
import defpackage.v10;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzabt implements Iterable, Serializable {
    public static final zzabt zzb = new zzabs(zzadb.zzb);
    private int zza = 0;

    static {
        int i2 = zzabi.zza;
    }

    private static zzabt zzd(Iterator it, int i2) {
        if (i2 <= 0) {
            zg0.p(ij6.k(i2, "length (", ") must be >= 1"));
            return null;
        }
        if (i2 == 1) {
            return (zzabt) it.next();
        }
        int i3 = i2 >>> 1;
        zzabt zzabtVarZzd = zzd(it, i3);
        zzabt zzabtVarZzd2 = zzd(it, i2 - i3);
        if (Integer.MAX_VALUE - zzabtVarZzd.zzc() >= zzabtVarZzd2.zzc()) {
            return zzael.zzd(zzabtVarZzd, zzabtVarZzd2);
        }
        int iZzc = zzabtVarZzd.zzc();
        int iZzc2 = zzabtVarZzd2.zzc();
        zg0.p(k5c.g(iZzc, iZzc2, "ByteString would be too long: ", Marker.ANY_NON_NULL_MARKER, new StringBuilder(String.valueOf(iZzc).length() + 31 + String.valueOf(iZzc2).length())));
        return null;
    }

    public static zzabt zzn(byte[] bArr, int i2, int i3) {
        zzt(i2, i2 + i3, bArr.length);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return new zzabs(bArr2);
    }

    public static zzabt zzo(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = inputStream.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    break;
                }
                i2 += i3;
            }
            zzabt zzabtVarZzn = i2 == 0 ? null : zzn(bArr, 0, i2);
            if (zzabtVarZzn == null) {
                break;
            }
            arrayList.add(zzabtVarZzn);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? zzb : zzd(arrayList.iterator(), size);
    }

    public static void zzs(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                a23.h(jl5.j(new StringBuilder(String.valueOf(i2).length() + 11), "Index < 0: ", i2));
            } else {
                a23.h(k5c.g(i2, i3, "Index > length: ", ", ", new StringBuilder(String.valueOf(i2).length() + 18 + String.valueOf(i3).length())));
            }
        }
    }

    public static int zzt(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            l2c.i(v10.i(new StringBuilder(String.valueOf(i2).length() + 21), "Beginning index: ", i2, " < 0"));
            return 0;
        }
        if (i3 < i2) {
            l2c.i(k5c.g(i2, i3, "Beginning index larger than ending index: ", ", ", new StringBuilder(String.valueOf(i2).length() + 44 + String.valueOf(i3).length())));
            return 0;
        }
        l2c.i(k5c.g(i3, i4, "End index: ", " >= ", new StringBuilder(String.valueOf(i3).length() + 15 + String.valueOf(i4).length())));
        return 0;
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzk = this.zza;
        if (iZzk == 0) {
            int iZzc = zzc();
            iZzk = zzk(iZzc, 0, iZzc);
            if (iZzk == 0) {
                iZzk = 1;
            }
            this.zza = iZzk;
        }
        return iZzk;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return dv9.l(v10.l(zzc(), "<ByteString@", hexString, " size=", " contents=\""), zzc() <= 50 ? zzaev.zza(this) : zzaev.zza(zzi(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i2);

    public abstract byte zzb(int i2);

    public abstract int zzc();

    public abstract void zze(byte[] bArr, int i2, int i3, int i4);

    public abstract int zzf();

    public abstract boolean zzg();

    public abstract zzabt zzi(int i2, int i3);

    public abstract void zzj(zzabm zzabmVar) throws IOException;

    public abstract int zzk(int i2, int i3, int i4);

    public abstract zzabv zzl();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public zzabq iterator() {
        return new zzabn(this);
    }

    @Deprecated
    public final void zzp(byte[] bArr, int i2, int i3, int i4) {
        zzt(0, i4, zzc());
        zzt(i3, i3 + i4, bArr.length);
        if (i4 > 0) {
            zze(bArr, 0, i3, i4);
        }
    }

    public final byte[] zzq() {
        int iZzc = zzc();
        if (iZzc == 0) {
            return zzadb.zzb;
        }
        byte[] bArr = new byte[iZzc];
        zze(bArr, 0, 0, iZzc);
        return bArr;
    }

    public final int zzr() {
        return this.zza;
    }
}
