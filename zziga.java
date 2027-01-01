package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.qub;
import defpackage.v10;
import defpackage.x7c;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziga extends zzigb {
    private final InputStream zzf;
    private final byte[] zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    public /* synthetic */ zziga(InputStream inputStream, int i2, byte[] bArr) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        this.zzf = inputStream;
        this.zzg = new byte[4096];
        this.zzh = 0;
        this.zzj = 0;
        this.zzl = 0;
    }

    private final void zzG() {
        int i2 = this.zzh + this.zzi;
        this.zzh = i2;
        int i3 = this.zzl + i2;
        int i4 = this.zzm;
        if (i3 <= i4) {
            this.zzi = 0;
            return;
        }
        int i5 = i3 - i4;
        this.zzi = i5;
        this.zzh = i2 - i5;
    }

    private final void zzH(int i2) throws IOException {
        if (zzO(i2)) {
            return;
        }
        if (i2 > (Integer.MAX_VALUE - this.zzl) - this.zzj) {
            x7c.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final boolean zzO(int i2) throws IOException {
        int i3 = this.zzj;
        int i4 = i3 + i2;
        int i5 = this.zzh;
        if (i4 <= i5) {
            j2b.h(v10.i(new StringBuilder(String.valueOf(i2).length() + 66), "refillBuffer() called when ", i2, " bytes were already available in buffer"));
            return false;
        }
        int i6 = this.zzl;
        int i7 = i6 + i3;
        if (zzS(i7, i2, Integer.MAX_VALUE) || zzS(i7, i2, this.zzm)) {
            return false;
        }
        if (i3 > 0) {
            if (i5 > i3) {
                byte[] bArr = this.zzg;
                System.arraycopy(bArr, i3, bArr, 0, i5 - i3);
            }
            i6 = this.zzl + i3;
            this.zzl = i6;
            i5 = this.zzh - i3;
            this.zzh = i5;
            this.zzj = 0;
        }
        try {
            int i8 = this.zzf.read(this.zzg, i5, Math.min(4096 - i5, (Integer.MAX_VALUE - i6) - i5));
            if (i8 == 0 || i8 < -1 || i8 > 4096) {
                String strValueOf = String.valueOf(this.zzf.getClass());
                j2b.h(qub.e(i8, strValueOf, "#read(byte[]) returned invalid result: ", "\nThe InputStream implementation is buggy.", new StringBuilder(String.valueOf(i8).length() + strValueOf.length() + 39 + 41)));
                return false;
            }
            if (i8 <= 0) {
                return false;
            }
            this.zzh += i8;
            zzG();
            return this.zzh >= i2 || zzO(i2);
        } catch (zzihu e) {
            e.zza();
            throw e;
        }
    }

    private final byte[] zzP(int i2, boolean z) throws IOException {
        byte[] bArrZzQ = zzQ(i2);
        if (bArrZzQ != null) {
            return bArrZzQ;
        }
        int i3 = this.zzj;
        int i4 = this.zzh;
        int i5 = i4 - i3;
        this.zzl += i4;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzR = zzR(i2 - i5);
        byte[] bArr = new byte[i2];
        System.arraycopy(this.zzg, i3, bArr, 0, i5);
        for (byte[] bArr2 : listZzR) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i5, length);
            i5 += length;
        }
        return bArr;
    }

    private final byte[] zzQ(int i2) throws IOException {
        if (i2 == 0) {
            return zzihp.zza;
        }
        int i3 = this.zzl;
        int i4 = this.zzj;
        int i5 = i3 + i4;
        if (zzS(i5, i2, Integer.MAX_VALUE)) {
            x7c.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i6 = this.zzm;
        if (zzS(i5, i2, i6)) {
            if (i6 >= i5) {
                zzA(i6 - i5);
            }
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i7 = this.zzh - i4;
        int i8 = i2 - i7;
        if (i8 >= 4096) {
            try {
                if (i8 > this.zzf.available()) {
                    return null;
                }
            } catch (zzihu e) {
                e.zza();
                throw e;
            }
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.zzg, this.zzj, bArr, 0, i7);
        this.zzl += this.zzh;
        this.zzj = 0;
        this.zzh = 0;
        while (i7 < i2) {
            try {
                int i9 = this.zzf.read(bArr, i7, i2 - i7);
                if (i9 == -1) {
                    x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.zzl += i9;
                i7 += i9;
            } catch (zzihu e2) {
                e2.zza();
                throw e2;
            }
        }
        return bArr;
    }

    private final List zzR(int i2) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i2 > 0) {
            int iMin = Math.min(i2, 4096);
            byte[] bArr = new byte[iMin];
            int i3 = 0;
            while (i3 < iMin) {
                try {
                    int i4 = this.zzf.read(bArr, i3, iMin - i3);
                    if (i4 == -1) {
                        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.zzl += i4;
                    i3 += i4;
                } catch (zzihu e) {
                    e.zza();
                    throw e;
                }
            }
            i2 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private static boolean zzS(int i2, int i3, int i4) {
        return i4 < i2 || i3 > i4 - i2;
    }

    public final void zzA(int i2) throws IOException {
        int i3 = this.zzh;
        int i4 = this.zzj;
        int i5 = i3 - i4;
        if (i2 <= i5 && i2 >= 0) {
            this.zzj = i4 + i2;
            return;
        }
        if (i2 < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i6 = this.zzl + i4;
        if (zzS(i6, i2, Integer.MAX_VALUE)) {
            x7c.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return;
        }
        int i7 = this.zzm;
        if (zzS(i6, i2, i7)) {
            if (i7 >= i6) {
                zzA(i7 - i6);
            }
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.zzl = i6;
        this.zzh = 0;
        this.zzj = 0;
        while (i5 < i2) {
            try {
                long j = i2 - i5;
                try {
                    long jSkip = this.zzf.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        String strValueOf = String.valueOf(this.zzf.getClass());
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb.append(strValueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(jSkip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i5 += (int) jSkip;
                    }
                } catch (zzihu e) {
                    e.zza();
                    throw e;
                }
            } catch (Throwable th) {
                this.zzl += i5;
                zzG();
                throw th;
            }
        }
        this.zzl += i5;
        zzG();
        if (i5 >= i2) {
            return;
        }
        int i8 = this.zzh;
        int i9 = i8 - this.zzj;
        this.zzj = i8;
        zzH(1);
        while (true) {
            int i10 = i2 - i9;
            int i11 = this.zzh;
            if (i10 <= i11) {
                this.zzj = i10;
                return;
            } else {
                i9 += i11;
                this.zzj = i11;
                zzH(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzB(int i2) throws zzihu {
        if (i2 < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i3 = this.zzl + this.zzj;
        if (i2 > Integer.MAX_VALUE - i3) {
            x7c.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i4 = this.zzm;
        if (zzS(i3, i2, i4)) {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.zzm = i3 + i2;
        zzG();
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final void zzC(int i2) {
        this.zzm = i2;
        zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzD() {
        int i2 = this.zzm;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - (this.zzl + this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzE() throws IOException {
        return this.zzj == this.zzh && !zzO(1);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzF() {
        return this.zzl + this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zza() throws IOException {
        if (zzE()) {
            this.zzk = 0;
            return 0;
        }
        int iZzw = zzw();
        this.zzk = iZzw;
        if ((iZzw >>> 3) != 0) {
            return iZzw;
        }
        x7c.v("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final void zzb(int i2) throws zzihu {
        if (this.zzk == i2) {
            return;
        }
        x7c.v("Protocol message end-group tag did not match expected tag.");
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzc(int i2) throws IOException {
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 == 0) {
            if (this.zzh - this.zzj < 10) {
                while (i4 < 10) {
                    if (zzz() < 0) {
                        i4++;
                    }
                }
                x7c.v("CodedInputStream encountered a malformed varint.");
                return false;
            }
            while (i4 < 10) {
                byte[] bArr = this.zzg;
                int i5 = this.zzj;
                this.zzj = i5 + 1;
                if (bArr[i5] < 0) {
                    i4++;
                }
            }
            x7c.v("CodedInputStream encountered a malformed varint.");
            return false;
            return true;
        }
        if (i3 == 1) {
            zzA(8);
            return true;
        }
        if (i3 == 2) {
            zzA(zzw());
            return true;
        }
        if (i3 == 3) {
            zzM();
            zzb(((i2 >>> 3) << 3) | 4);
            return true;
        }
        if (i3 == 4) {
            zzL();
            return false;
        }
        if (i3 == 5) {
            zzA(4);
            return true;
        }
        x7c.q();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final double zzd() throws IOException {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final float zze() throws IOException {
        return Float.intBitsToFloat(zzx());
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzf() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzg() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzh() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzi() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzj() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzk() throws IOException {
        return zzu() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final String zzl() throws IOException {
        int iZzw = zzw();
        if (iZzw > 0) {
            int i2 = this.zzh;
            int i3 = this.zzj;
            if (iZzw <= i2 - i3) {
                String str = new String(this.zzg, i3, iZzw, StandardCharsets.UTF_8);
                this.zzj += iZzw;
                return str;
            }
        }
        if (iZzw == 0) {
            return "";
        }
        if (iZzw < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (iZzw > this.zzh) {
            return new String(zzP(iZzw, false), StandardCharsets.UTF_8);
        }
        zzH(iZzw);
        String str2 = new String(this.zzg, this.zzj, iZzw, StandardCharsets.UTF_8);
        this.zzj += iZzw;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final String zzm() throws IOException {
        byte[] bArrZzP;
        int iZzw = zzw();
        int i2 = this.zzj;
        int i3 = this.zzh;
        if (iZzw <= i3 - i2 && iZzw > 0) {
            bArrZzP = this.zzg;
            this.zzj = i2 + iZzw;
        } else {
            if (iZzw == 0) {
                return "";
            }
            if (iZzw < 0) {
                x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i2 = 0;
            if (iZzw <= i3) {
                zzH(iZzw);
                bArrZzP = this.zzg;
                this.zzj = iZzw;
            } else {
                bArrZzP = zzP(iZzw, false);
            }
        }
        return zzijw.zze(bArrZzP, i2, iZzw);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final zzifx zzn() throws IOException {
        int iZzw = zzw();
        int i2 = this.zzh;
        int i3 = this.zzj;
        if (iZzw <= i2 - i3 && iZzw > 0) {
            zzifx zzifxVarZzu = zzifx.zzu(this.zzg, i3, iZzw, false);
            this.zzj += iZzw;
            return zzifxVarZzu;
        }
        if (iZzw == 0) {
            return zzifx.zza;
        }
        if (iZzw < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrZzQ = zzQ(iZzw);
        if (bArrZzQ != null) {
            return zzifx.zzu(bArrZzQ, 0, bArrZzQ.length, false);
        }
        int i4 = this.zzj;
        int i5 = this.zzh;
        int i6 = i5 - i4;
        this.zzl += i5;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzR = zzR(iZzw - i6);
        byte[] bArr = new byte[iZzw];
        System.arraycopy(this.zzg, i4, bArr, 0, i6);
        for (byte[] bArr2 : listZzR) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i6, length);
            i6 += length;
        }
        return zzifx.zzv(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzo() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzp() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzq() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzr() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzs() throws IOException {
        int iZzw = zzw();
        return (-(iZzw & 1)) ^ (iZzw >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzt() throws IOException {
        long jZzu = zzu();
        return (-(jZzu & 1)) ^ (jZzu >>> 1);
    }

    public final long zzu() throws IOException {
        long j;
        long j2;
        long j3;
        int i2 = this.zzj;
        int i3 = this.zzh;
        if (i3 != i2) {
            byte[] bArr = this.zzg;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzj = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    j = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            long j4 = (-2080896) ^ i10;
                            i5 = i9;
                            j = j4;
                        } else {
                            i7 = i2 + 5;
                            long j5 = (((long) bArr[i9]) << 28) ^ ((long) i10);
                            if (j5 >= 0) {
                                j = j5 ^ 266354560;
                            } else {
                                i5 = i2 + 6;
                                long j6 = (((long) bArr[i7]) << 35) ^ j5;
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i11 = i2 + 7;
                                    long j7 = j6 ^ (((long) bArr[i5]) << 42);
                                    if (j7 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i5 = i2 + 8;
                                        j6 = j7 ^ (((long) bArr[i11]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i11 = i2 + 9;
                                            j7 = j6 ^ (((long) bArr[i5]) << 56);
                                            if (j7 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                i5 = i2 + 10;
                                                long j8 = j7 ^ (((long) bArr[i11]) << 63);
                                                if (j8 >= 0) {
                                                    j = j8 ^ (-9151873028817141888L);
                                                }
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i5 = i11;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    i5 = i7;
                }
                this.zzj = i5;
                return j;
            }
        }
        return zzv();
    }

    public final long zzv() throws IOException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte bZzz = zzz();
            j |= ((long) (bZzz & 127)) << i2;
            if ((bZzz & 128) == 0) {
                return j;
            }
        }
        x7c.v("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzw() throws IOException {
        int i2;
        int i3 = this.zzj;
        int i4 = this.zzh;
        if (i4 != i3) {
            byte[] bArr = this.zzg;
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b >= 0) {
                this.zzj = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 < 0) {
                    i2 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i2 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i2 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b2 = bArr[i10];
                            int i12 = (i11 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i2 = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i12;
                            }
                            i2 = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.zzj = i6;
                return i2;
            }
        }
        return (int) zzv();
    }

    public final int zzx() throws IOException {
        int i2 = this.zzj;
        if (this.zzh - i2 < 4) {
            zzH(4);
            i2 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i2 + 4;
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24);
    }

    public final long zzy() throws IOException {
        int i2 = this.zzj;
        if (this.zzh - i2 < 8) {
            zzH(8);
            i2 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i2 + 8;
        long j = bArr[i2];
        long j2 = (((long) bArr[i2 + 1]) & 255) << 8;
        long j3 = bArr[i2 + 2];
        long j4 = bArr[i2 + 3];
        return ((((long) bArr[i2 + 6]) & 255) << 48) | (j & 255) | j2 | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public final byte zzz() throws IOException {
        if (this.zzj == this.zzh) {
            zzH(1);
        }
        byte[] bArr = this.zzg;
        int i2 = this.zzj;
        this.zzj = i2 + 1;
        return bArr[i2];
    }
}
