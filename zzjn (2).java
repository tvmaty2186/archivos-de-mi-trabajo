package com.google.android.gms.internal.measurement;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.yz0;
import defpackage.zg0;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzjn extends zziv {
    private static final Logger zzb = Logger.getLogger(zzjn.class.getName());
    private static final boolean zzc = zzmz.zzc();
    zzjp zza;

    public static int zzb(int i2, zziy zziyVar) {
        return zza(3, zziyVar) + zzf(2, i2) + (zzg(8) << 1);
    }

    public static int zzc(int i2, int i3) {
        return zze(i3) + zzg(i2 << 3);
    }

    public static int zzd(int i2, long j) {
        return zze(zzi(j)) + zzg(i2 << 3);
    }

    public static int zze(int i2, int i3) {
        return zzg(zzl(i3)) + zzg(i2 << 3);
    }

    public static int zzf(int i2, int i3) {
        return zzg(i3) + zzg(i2 << 3);
    }

    public static int zzg(int i2) {
        return yz0.a(i2, 9, 352) >>> 6;
    }

    private static long zzi(long j) {
        return (j >> 63) ^ (j << 1);
    }

    private static int zzl(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b) throws IOException;

    public final void zza(String str, zznd zzndVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzndVar);
        byte[] bytes = str.getBytes(zzkj.zza);
        try {
            zzk(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new zza(e);
        }
    }

    public abstract void zzb(int i2, zzlm zzlmVar) throws IOException;

    public abstract void zzb(int i2, String str) throws IOException;

    public abstract void zzb(int i2, boolean z) throws IOException;

    public abstract void zzb(zziy zziyVar) throws IOException;

    public abstract void zzb(String str) throws IOException;

    public abstract void zzb(byte[] bArr, int i2, int i3) throws IOException;

    public abstract void zzc(int i2, zziy zziyVar) throws IOException;

    public abstract void zzc(int i2, zzlm zzlmVar, zzme zzmeVar) throws IOException;

    public abstract void zzc(zzlm zzlmVar) throws IOException;

    public abstract void zzd(int i2, zziy zziyVar) throws IOException;

    public abstract void zzf(int i2, long j) throws IOException;

    public abstract void zzf(long j) throws IOException;

    public abstract void zzg(int i2, int i3) throws IOException;

    public abstract void zzh(int i2) throws IOException;

    public abstract void zzh(int i2, int i3) throws IOException;

    public abstract void zzh(int i2, long j) throws IOException;

    public abstract void zzh(long j) throws IOException;

    public abstract void zzi(int i2) throws IOException;

    public final void zzj(int i2) throws IOException {
        zzk(zzl(i2));
    }

    public abstract void zzj(int i2, int i3) throws IOException;

    public abstract void zzk(int i2) throws IOException;

    public abstract void zzk(int i2, int i3) throws IOException;

    private zzjn() {
    }

    public final void zzi(int i2, int i3) throws IOException {
        zzk(i2, zzl(i3));
    }

    public final void zzg(int i2, long j) throws IOException {
        zzh(i2, zzi(j));
    }

    public static int zzf(int i2) {
        return zzg(i2 << 3);
    }

    public final void zzg(long j) throws IOException {
        zzh(zzi(j));
    }

    public static int zzc(long j) {
        return 8;
    }

    public static int zzc(int i2) {
        return zze(i2);
    }

    public static int zzc(int i2, long j) {
        return zzg(i2 << 3) + 8;
    }

    public static int zzd(int i2, int i3) {
        return zzg(i2 << 3) + 4;
    }

    public static int zze(long j) {
        return yz0.b(9, 640, j) >>> 6;
    }

    public static int zzd(int i2) {
        return 4;
    }

    public static int zze(int i2) {
        return zzg(zzl(i2));
    }

    public static int zzd(long j) {
        return zze(zzi(j));
    }

    public static int zze(int i2, long j) {
        return zze(j) + zzg(i2 << 3);
    }

    public static int zzb(int i2, int i3) {
        return zzg(i2 << 3) + 4;
    }

    public static int zzb(int i2, long j) {
        return zze(j) + zzg(i2 << 3);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zzb extends zzjn {
        private final byte[] zzb;
        private final int zzc;
        private int zzd;

        public zzb(byte[] bArr, int i2, int i3) {
            super();
            if (bArr == null) {
                j2b.o("buffer");
                throw null;
            }
            if (((bArr.length - i3) | i3) < 0) {
                Locale locale = Locale.US;
                zg0.p(jl5.e(bArr.length, i3, "Array range is invalid. Buffer.length=", ", offset=0, length="));
                throw null;
            }
            this.zzb = bArr;
            this.zzd = 0;
            this.zzc = i3;
        }

        private final void zzc(byte[] bArr, int i2, int i3) throws IOException {
            try {
                System.arraycopy(bArr, i2, this.zzb, this.zzd, i3);
                this.zzd += i3;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(this.zzd, this.zzc, i3, (Throwable) e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zza(byte b) throws IOException {
            int i2 = this.zzd;
            try {
                int i3 = i2 + 1;
                try {
                    this.zzb[i2] = b;
                    this.zzd = i3;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i2 = i3;
                    throw new zza(i2, this.zzc, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(String str) throws IOException {
            int i2 = this.zzd;
            try {
                int iZzg = zzjn.zzg(str.length() * 3);
                int iZzg2 = zzjn.zzg(str.length());
                if (iZzg2 != iZzg) {
                    zzk(zzna.zza(str));
                    this.zzd = zzna.zza(str, this.zzb, this.zzd, zza());
                    return;
                }
                int i3 = i2 + iZzg2;
                this.zzd = i3;
                int iZza = zzna.zza(str, this.zzb, i3, zza());
                this.zzd = i2;
                zzk((iZza - i2) - iZzg2);
                this.zzd = iZza;
            } catch (zznd e) {
                this.zzd = i2;
                zza(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zza(e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzd(int i2, zziy zziyVar) throws IOException {
            zzj(1, 3);
            zzk(2, i2);
            zzc(3, zziyVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzf(long j) throws IOException {
            int i2 = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i2] = (byte) j;
                bArr[i2 + 1] = (byte) (j >> 8);
                bArr[i2 + 2] = (byte) (j >> 16);
                bArr[i2 + 3] = (byte) (j >> 24);
                bArr[i2 + 4] = (byte) (j >> 32);
                bArr[i2 + 5] = (byte) (j >> 40);
                bArr[i2 + 6] = (byte) (j >> 48);
                bArr[i2 + 7] = (byte) (j >> 56);
                this.zzd = i2 + 8;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(i2, this.zzc, 8, (Throwable) e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzg(int i2, int i3) throws IOException {
            zzj(i2, 5);
            zzh(i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(long j) throws IOException {
            byte[] bArr;
            int i2;
            byte[] bArr2;
            int i3 = this.zzd;
            if (!zzjn.zzc || zza() < 10) {
                while (true) {
                    long j2 = j & (-128);
                    bArr = this.zzb;
                    if (j2 == 0) {
                        break;
                    }
                    i2 = i3 + 1;
                    try {
                        bArr[i3] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i3 = i2;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(i2, this.zzc, 1, (Throwable) e);
                    }
                    throw new zza(i2, this.zzc, 1, (Throwable) e);
                }
                i2 = i3 + 1;
                bArr[i3] = (byte) j;
            } else {
                while (true) {
                    long j3 = j & (-128);
                    bArr2 = this.zzb;
                    if (j3 == 0) {
                        break;
                    }
                    zzmz.zza(bArr2, i3, (byte) (((int) j) | 128));
                    j >>>= 7;
                    i3++;
                }
                i2 = i3 + 1;
                zzmz.zza(bArr2, i3, (byte) j);
            }
            this.zzd = i2;
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzi(int i2) throws IOException {
            if (i2 >= 0) {
                zzk(i2);
            } else {
                zzh(i2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzj(int i2, int i3) throws IOException {
            zzk((i2 << 3) | i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzk(int i2) throws IOException {
            int i3;
            int i4 = this.zzd;
            while (true) {
                int i5 = i2 & (-128);
                byte[] bArr = this.zzb;
                if (i5 == 0) {
                    i3 = i4 + 1;
                    bArr[i4] = (byte) i2;
                    this.zzd = i3;
                    return;
                } else {
                    i3 = i4 + 1;
                    try {
                        bArr[i4] = (byte) (i2 | 128);
                        i2 >>>= 7;
                        i4 = i3;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(i3, this.zzc, 1, (Throwable) e);
                    }
                }
                throw new zza(i3, this.zzc, 1, (Throwable) e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final int zza() {
            return this.zzc - this.zzd;
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzc(int i2, zziy zziyVar) throws IOException {
            zzj(i2, 2);
            zzb(zziyVar);
        }

        @Override // com.google.android.gms.internal.measurement.zziv
        public final void zza(byte[] bArr, int i2, int i3) throws IOException {
            zzc(bArr, i2, i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzc(int i2, zzlm zzlmVar, zzme zzmeVar) throws IOException {
            zzj(i2, 2);
            zzk(((zzio) zzlmVar).zza(zzmeVar));
            zzmeVar.zza(zzlmVar, this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzc(zzlm zzlmVar) throws IOException {
            zzk(zzlmVar.zzcf());
            zzlmVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzk(int i2, int i3) throws IOException {
            zzj(i2, 0);
            zzk(i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(byte[] bArr, int i2, int i3) throws IOException {
            zzk(i3);
            zzc(bArr, 0, i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(zziy zziyVar) throws IOException {
            zzk(zziyVar.zzb());
            zziyVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(int i2, zzlm zzlmVar) throws IOException {
            zzj(1, 3);
            zzk(2, i2);
            zzj(3, 2);
            zzc(zzlmVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzf(int i2, long j) throws IOException {
            zzj(i2, 1);
            zzf(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(int i2, int i3) throws IOException {
            zzj(i2, 0);
            zzi(i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(int i2, long j) throws IOException {
            zzj(i2, 0);
            zzh(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(int i2, String str) throws IOException {
            zzj(i2, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(int i2) throws IOException {
            int i3 = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i3] = (byte) i2;
                bArr[i3 + 1] = (byte) (i2 >> 8);
                bArr[i3 + 2] = (byte) (i2 >> 16);
                bArr[i3 + 3] = i2 >> 24;
                this.zzd = i3 + 4;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(i3, this.zzc, 4, (Throwable) e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(int i2, boolean z) throws IOException {
            zzj(i2, 0);
            zza(z ? (byte) 1 : (byte) 0);
        }
    }

    public static int zzb(long j) {
        return zze(j);
    }

    public static int zzb(int i2, zzku zzkuVar) {
        int iZzg = zzg(i2 << 3);
        int iZza = zzkuVar.zza();
        return zzg(iZza) + iZza + iZzg;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zza extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        private zza(long j, long j2, int i2, Throwable th) {
            Locale locale = Locale.US;
            StringBuilder sbR = ij6.r(j, "Pos: ", ", limit: ");
            sbR.append(j2);
            sbR.append(", len: ");
            sbR.append(i2);
            this(sbR.toString(), th);
        }

        public zza(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        private zza(String str, Throwable th) {
            super(jl5.h("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public zza(int i2, int i3, int i4, Throwable th) {
            this(i2, i3, i4, th);
        }

        public zza() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public static int zzb(int i2, zzlm zzlmVar, zzme zzmeVar) {
        return zza(zzlmVar, zzmeVar) + zzg(i2 << 3);
    }

    public static int zzb(zzlm zzlmVar) {
        int iZzcf = zzlmVar.zzcf();
        return zzg(iZzcf) + iZzcf;
    }

    public static int zzb(int i2) {
        return 4;
    }

    public static zzjn zzb(byte[] bArr) {
        return new zzb(bArr, 0, bArr.length);
    }

    public final void zzb() {
        if (zza() == 0) {
            return;
        }
        j2b.h("Did not write as much data as expected.");
    }

    public final void zzb(boolean z) throws IOException {
        zza(z ? (byte) 1 : (byte) 0);
    }

    public static int zza(double d) {
        return 8;
    }

    public final void zzb(int i2, double d) throws IOException {
        zzf(i2, Double.doubleToRawLongBits(d));
    }

    public static int zza(float f) {
        return 4;
    }

    public final void zzb(double d) throws IOException {
        zzf(Double.doubleToRawLongBits(d));
    }

    public static int zza(long j) {
        return 8;
    }

    public final void zzb(int i2, float f) throws IOException {
        zzg(i2, Float.floatToRawIntBits(f));
    }

    public static int zza(boolean z) {
        return 1;
    }

    public final void zzb(float f) throws IOException {
        zzh(Float.floatToRawIntBits(f));
    }

    public static int zza(int i2, boolean z) {
        return zzg(i2 << 3) + 1;
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzg(length) + length;
    }

    public static int zza(int i2, zziy zziyVar) {
        int iZzg = zzg(i2 << 3);
        int iZzb = zziyVar.zzb();
        return zzg(iZzb) + iZzb + iZzg;
    }

    public static int zza(zziy zziyVar) {
        int iZzb = zziyVar.zzb();
        return zzg(iZzb) + iZzb;
    }

    public static int zza(int i2, double d) {
        return zzg(i2 << 3) + 8;
    }

    public static int zza(int i2, int i3) {
        return zze(i3) + zzg(i2 << 3);
    }

    public static int zza(int i2) {
        return zze(i2);
    }

    public static int zza(int i2, long j) {
        return zzg(i2 << 3) + 8;
    }

    public static int zza(int i2, float f) {
        return zzg(i2 << 3) + 4;
    }

    @Deprecated
    public static int zza(int i2, zzlm zzlmVar, zzme zzmeVar) {
        return ((zzio) zzlmVar).zza(zzmeVar) + (zzg(i2 << 3) << 1);
    }

    @Deprecated
    public static int zza(zzlm zzlmVar) {
        return zzlmVar.zzcf();
    }

    public static int zza(int i2, zzku zzkuVar) {
        return zzb(3, zzkuVar) + zzf(2, i2) + (zzg(8) << 1);
    }

    public static int zza(zzku zzkuVar) {
        int iZza = zzkuVar.zza();
        return zzg(iZza) + iZza;
    }

    public static int zza(int i2, zzlm zzlmVar) {
        return zzb(zzlmVar) + zzg(24) + zzf(2, i2) + (zzg(8) << 1);
    }

    public static int zza(zzlm zzlmVar, zzme zzmeVar) {
        int iZza = ((zzio) zzlmVar).zza(zzmeVar);
        return zzg(iZza) + iZza;
    }

    public static int zza(int i2, String str) {
        return zza(str) + zzg(i2 << 3);
    }

    public static int zza(String str) {
        int length;
        try {
            length = zzna.zza(str);
        } catch (zznd unused) {
            length = str.getBytes(zzkj.zza).length;
        }
        return zzg(length) + length;
    }
}
