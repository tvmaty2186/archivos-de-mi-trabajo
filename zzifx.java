package com.google.android.gms.internal.ads;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.k5c;
import defpackage.l2c;
import defpackage.v10;
import defpackage.zg0;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzifx implements Iterable<Byte>, Serializable {
    public static final zzifx zza = new zzifv(zzihp.zza);
    private int zzb = 0;

    static {
        int i2 = zzifk.zza;
    }

    public static zzifw zzC() {
        return new zzifw(128);
    }

    public static int zzD(int i2, int i3, int i4) {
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

    public static /* synthetic */ boolean zzE(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i2 + i4;
        zzD(i2, i5, bArr.length);
        zzD(i3, i4 + i3, bArr2.length);
        while (i2 < i5) {
            if (bArr[i2] != bArr2[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    private static zzifx zzk(Iterator it, int i2) {
        if (i2 <= 0) {
            Locale locale = Locale.ROOT;
            zg0.p(ij6.k(i2, "length (", ") must be >= 1"));
            return null;
        }
        if (i2 == 1) {
            return (zzifx) it.next();
        }
        int i3 = i2 >>> 1;
        zzifx zzifxVarZzk = zzk(it, i3);
        zzifx zzifxVarZzk2 = zzk(it, i2 - i3);
        if (Integer.MAX_VALUE - zzifxVarZzk.zzb() >= zzifxVarZzk2.zzb()) {
            return zziiy.zzk(zzifxVarZzk, zzifxVarZzk2);
        }
        int iZzb = zzifxVarZzk.zzb();
        int iZzb2 = zzifxVarZzk2.zzb();
        zg0.p(k5c.g(iZzb, iZzb2, "ByteString would be too long: ", Marker.ANY_NON_NULL_MARKER, new StringBuilder(String.valueOf(iZzb).length() + 31 + String.valueOf(iZzb2).length())));
        return null;
    }

    public static zzifx zzt(byte[] bArr, int i2, int i3) {
        try {
            return zzu(bArr, i2, i3, false);
        } catch (zzihu e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzifx zzu(byte[] bArr, int i2, int i3, boolean z) throws zzihu {
        if (i3 == 0) {
            return zza;
        }
        zzD(i2, i2 + i3, bArr.length);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return new zzifv(bArr2);
    }

    public static zzifx zzv(byte[] bArr) {
        try {
            return zzw(bArr, false);
        } catch (zzihu e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzifx zzw(byte[] bArr, boolean z) throws zzihu {
        return bArr.length == 0 ? zza : new zzifv(bArr);
    }

    public static zzifx zzx(String str) {
        return str.isEmpty() ? zza : new zzifv(str.getBytes(StandardCharsets.UTF_8));
    }

    public static zzifx zzy(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zza : zzk(iterable.iterator(), size);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzifx)) {
            return false;
        }
        zzifx zzifxVar = (zzifx) obj;
        int iZzb = zzb();
        if (iZzb != zzifxVar.zzb()) {
            return false;
        }
        if (iZzb == 0) {
            return true;
        }
        int i2 = this.zzb;
        int i3 = zzifxVar.zzb;
        if (i2 == 0 || i3 == 0 || i2 == i3) {
            return zzj(zzifxVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzl = this.zzb;
        if (iZzl == 0) {
            int iZzb = zzb();
            iZzl = zzl(iZzb, 0, iZzb);
            if (iZzl == 0) {
                iZzl = 1;
            }
            this.zzb = iZzl;
        }
        return iZzl;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iZzb = zzb();
        if (zzb() <= 50) {
            int i2 = zzijg.zza;
            strConcat = zzijg.zza(zzA());
        } else {
            zzifx zzifxVarZzd = zzd(0, 47);
            int i3 = zzijg.zza;
            strConcat = zzijg.zza(zzifxVarZzd.zzA()).concat("...");
        }
        return dv9.l(v10.l(iZzb, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }

    public final byte[] zzA() {
        int iZzb = zzb();
        if (iZzb == 0) {
            return zzihp.zza;
        }
        byte[] bArr = new byte[iZzb];
        zze(bArr, 0, 0, iZzb);
        return bArr;
    }

    public final String zzB(Charset charset) {
        return zzs() ? "" : zzh(charset);
    }

    public abstract byte zza(int i2);

    public abstract int zzb();

    public abstract zzifx zzc(int i2, int i3);

    public abstract zzifx zzd(int i2, int i3);

    public abstract void zze(byte[] bArr, int i2, int i3, int i4);

    public abstract ByteBuffer zzf();

    public abstract void zzg(zzifo zzifoVar) throws IOException;

    public abstract String zzh(Charset charset);

    public abstract boolean zzi();

    public abstract boolean zzj(zzifx zzifxVar);

    public abstract int zzl(int i2, int i3, int i4);

    public abstract zzigb zzm();

    public abstract int zzp();

    public abstract boolean zzq();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public zzifs iterator() {
        return new zzifp(this);
    }

    public final boolean zzs() {
        return zzb() == 0;
    }

    @Deprecated
    public final void zzz(byte[] bArr, int i2, int i3, int i4) {
        zzD(0, i4, zzb());
        zzD(i3, i3 + i4, bArr.length);
        if (i4 > 0) {
            zze(bArr, 0, i3, i4);
        }
    }
}
