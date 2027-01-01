package com.google.android.gms.internal.ads;

import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzigb {
    public static final /* synthetic */ int zze = 0;
    private static volatile int zzf = 100;
    int zza;
    int zzb;
    final int zzc = zzf;
    Object zzd;

    private zzigb() {
    }

    public static zzigb zzI(InputStream inputStream, int i2) {
        return inputStream == null ? zzJ(zzihp.zza, 0, 0, false) : new zziga(inputStream, 4096, null);
    }

    public static zzigb zzJ(byte[] bArr, int i2, int i3, boolean z) {
        zzifz zzifzVar = new zzifz(bArr, i2, i3, z, null);
        try {
            zzifzVar.zzB(i3);
            return zzifzVar;
        } catch (zzihu e) {
            zg0.t(e);
            return null;
        }
    }

    public static int zzN(int i2, InputStream inputStream) throws IOException {
        if ((i2 & 128) == 0) {
            return i2;
        }
        int i3 = i2 & 127;
        int i4 = 7;
        while (i4 < 32) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            i3 |= (i5 & 127) << i4;
            if ((i5 & 128) == 0) {
                return i3;
            }
            i4 += 7;
        }
        while (i4 < 64) {
            int i6 = inputStream.read();
            if (i6 == -1) {
                x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if ((i6 & 128) == 0) {
                return i3;
            }
            i4 += 7;
        }
        x7c.v("CodedInputStream encountered a malformed varint.");
        return 0;
    }

    public abstract int zzB(int i2) throws zzihu;

    public abstract void zzC(int i2);

    public abstract int zzD();

    public abstract boolean zzE() throws IOException;

    public abstract int zzF();

    public final void zzK() throws zzihu {
        if (this.zza + this.zzb < this.zzc) {
            return;
        }
        x7c.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void zzL() throws zzihu {
        if (this.zzb == 0) {
            zzb(0);
        }
    }

    public final void zzM() throws IOException {
        boolean zZzc;
        do {
            int iZza = zza();
            if (iZza == 0) {
                return;
            }
            zzK();
            this.zzb++;
            zZzc = zzc(iZza);
            this.zzb--;
        } while (zZzc);
    }

    public abstract int zza() throws IOException;

    public abstract void zzb(int i2) throws zzihu;

    public abstract boolean zzc(int i2) throws IOException;

    public abstract double zzd() throws IOException;

    public abstract float zze() throws IOException;

    public abstract long zzf() throws IOException;

    public abstract long zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract long zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract boolean zzk() throws IOException;

    public abstract String zzl() throws IOException;

    public abstract String zzm() throws IOException;

    public abstract zzifx zzn() throws IOException;

    public abstract int zzo() throws IOException;

    public abstract int zzp() throws IOException;

    public abstract int zzq() throws IOException;

    public abstract long zzr() throws IOException;

    public abstract int zzs() throws IOException;

    public abstract long zzt() throws IOException;

    public abstract int zzw() throws IOException;

    public /* synthetic */ zzigb(byte[] bArr) {
    }
}
