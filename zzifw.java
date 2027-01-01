package com.google.android.gms.internal.ads;

import defpackage.k5c;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzifw extends OutputStream {
    private static final byte[] zza = new byte[0];
    private int zzd;
    private int zzf;
    private final int zzb = 128;
    private final ArrayList zzc = new ArrayList();
    private byte[] zze = new byte[128];

    public zzifw(int i2) {
    }

    private final void zzc(int i2) {
        this.zzc.add(new zzifv(this.zze));
        int length = this.zzd + this.zze.length;
        this.zzd = length;
        this.zze = new byte[Math.max(this.zzb, Math.max(i2, length >>> 1))];
        this.zzf = 0;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        return k5c.h(zzb(), "<ByteString.Output@", Integer.toHexString(System.identityHashCode(this)), " size=", ">");
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = this.zze;
        int length = bArr2.length;
        int i4 = this.zzf;
        int i5 = length - i4;
        if (i3 <= i5) {
            System.arraycopy(bArr, i2, bArr2, i4, i3);
            this.zzf += i3;
            return;
        }
        System.arraycopy(bArr, i2, bArr2, i4, i5);
        int i6 = i3 - i5;
        zzc(i6);
        System.arraycopy(bArr, i2 + i5, this.zze, 0, i6);
        this.zzf = i6;
    }

    public final synchronized zzifx zza() {
        try {
            int i2 = this.zzf;
            byte[] bArr = this.zze;
            if (i2 >= bArr.length) {
                this.zzc.add(new zzifv(this.zze));
                this.zze = zza;
            } else if (i2 > 0) {
                this.zzc.add(new zzifv(Arrays.copyOf(bArr, i2)));
            }
            this.zzd += this.zzf;
            this.zzf = 0;
        } catch (Throwable th) {
            throw th;
        }
        return zzifx.zzy(this.zzc);
    }

    public final synchronized int zzb() {
        return this.zzd + this.zzf;
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i2) {
        try {
            if (this.zzf == this.zze.length) {
                zzc(1);
            }
            byte[] bArr = this.zze;
            int i3 = this.zzf;
            this.zzf = i3 + 1;
            bArr[i3] = (byte) i2;
        } catch (Throwable th) {
            throw th;
        }
    }
}
