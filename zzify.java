package com.google.android.gms.internal.ads;

import defpackage.x7c;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzify extends zzigb {
    private final byte[] zzf;
    private final int zzg;
    private int zzh;
    private int zzi;
    private final int zzj;
    private int zzk;
    private int zzl;

    public /* synthetic */ zzify(byte[] bArr, int i2, int i3, boolean z, byte[] bArr2) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        this.zzf = bArr;
        int i4 = i3 + i2;
        this.zzg = i4;
        this.zzh = i4;
        this.zzi = i2;
        this.zzj = i2;
    }

    private final void zzO(int i2) {
        this.zzl = i2;
        int i3 = this.zzg;
        if (i2 > i3) {
            i2 = i3;
        }
        this.zzh = i2;
    }

    public final long zzA() throws IOException {
        int i2 = this.zzi;
        if (this.zzh - i2 < 8) {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        byte[] bArr = this.zzf;
        this.zzi = i2 + 8;
        long j = bArr[i2];
        long j2 = (((long) bArr[i2 + 1]) & 255) << 8;
        long j3 = bArr[i2 + 2];
        long j4 = bArr[i2 + 3];
        return ((((long) bArr[i2 + 6]) & 255) << 48) | (j & 255) | j2 | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzB(int i2) throws zzihu {
        if (i2 < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i3 = this.zzi;
        int i4 = i3 + i2;
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
            if (i2 > Integer.MAX_VALUE - (i3 - this.zzj)) {
                x7c.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
                return 0;
            }
        }
        int i5 = this.zzl;
        if (i4 <= i5) {
            zzO(i4);
            return i5;
        }
        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final void zzC(int i2) {
        zzO(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzD() {
        int i2 = this.zzl;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzE() throws IOException {
        return this.zzi == this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzF() {
        return this.zzi - this.zzj;
    }

    public final byte zzG() throws IOException {
        int i2 = this.zzi;
        if (i2 == this.zzh) {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return (byte) 0;
        }
        byte[] bArr = this.zzf;
        this.zzi = i2 + 1;
        return bArr[i2];
    }

    public final void zzH(int i2) throws IOException {
        if (i2 >= 0) {
            int i3 = this.zzh;
            int i4 = this.zzi;
            if (i2 <= i3 - i4) {
                this.zzi = i4 + i2;
                return;
            }
        }
        if (i2 < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zza() throws IOException {
        if (zzE()) {
            this.zzk = 0;
            return 0;
        }
        int iZzu = zzu();
        this.zzk = iZzu;
        if ((iZzu >>> 3) != 0) {
            return iZzu;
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
            if (this.zzh - this.zzi < 10) {
                while (i4 < 10) {
                    if (zzG() < 0) {
                        i4++;
                    }
                }
                x7c.v("CodedInputStream encountered a malformed varint.");
                return false;
            }
            while (i4 < 10) {
                byte[] bArr = this.zzf;
                int i5 = this.zzi;
                this.zzi = i5 + 1;
                if (bArr[i5] < 0) {
                    i4++;
                }
            }
            x7c.v("CodedInputStream encountered a malformed varint.");
            return false;
            return true;
        }
        if (i3 == 1) {
            zzH(8);
            return true;
        }
        if (i3 == 2) {
            zzH(zzu());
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
            zzH(4);
            return true;
        }
        x7c.q();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final double zzd() throws IOException {
        return Double.longBitsToDouble(zzA());
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final float zze() throws IOException {
        return Float.intBitsToFloat(zzz());
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzf() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzg() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzh() throws IOException {
        return zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzi() throws IOException {
        return zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzj() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzk() throws IOException {
        return zzy() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final String zzl() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            int i2 = this.zzh;
            int i3 = this.zzi;
            if (iZzu <= i2 - i3) {
                String str = new String(this.zzf, i3, iZzu, StandardCharsets.UTF_8);
                this.zzi += iZzu;
                return str;
            }
        }
        if (iZzu == 0) {
            return "";
        }
        if (iZzu < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final String zzm() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            int i2 = this.zzh;
            int i3 = this.zzi;
            if (iZzu <= i2 - i3) {
                String strZze = zzijw.zze(this.zzf, i3, iZzu);
                this.zzi += iZzu;
                return strZze;
            }
        }
        if (iZzu == 0) {
            return "";
        }
        if (iZzu <= 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final zzifx zzn() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            int i2 = this.zzh;
            int i3 = this.zzi;
            if (iZzu <= i2 - i3) {
                zzifx zzifxVarZzu = zzifx.zzu(this.zzf, i3, iZzu, false);
                this.zzi += iZzu;
                return zzifxVarZzu;
            }
        }
        if (iZzu == 0) {
            return zzifx.zza;
        }
        if (iZzu > 0) {
            int i4 = this.zzh;
            int i5 = this.zzi;
            if (iZzu <= i4 - i5) {
                int i6 = iZzu + i5;
                this.zzi = i6;
                return zzifx.zzw(Arrays.copyOfRange(this.zzf, i5, i6), false);
            }
        }
        if (iZzu <= 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzo() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzp() throws IOException {
        return zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzq() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzr() throws IOException {
        return zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzs() throws IOException {
        int iZzu = zzu();
        return (-(iZzu & 1)) ^ (iZzu >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzt() throws IOException {
        long jZzy = zzy();
        return (-(jZzy & 1)) ^ (jZzy >>> 1);
    }

    public abstract int zzu() throws IOException;

    public abstract int zzv() throws IOException;

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzw() throws IOException {
        return zzv();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[PHI: r5
      0x0072: PHI (r5v5 int) = (r5v4 int), (r5v9 int), (r5v11 int) binds: [B:17:0x0045, B:21:0x0051, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    public final int zzx() throws IOException {
        try {
            int i2 = this.zzi;
            byte[] bArr = this.zzf;
            int i3 = i2 + 1;
            int i4 = bArr[i2];
            if (i4 < 0) {
                int i5 = i2 + 2;
                int i6 = (bArr[i3] << 7) ^ i4;
                if (i6 < 0) {
                    i4 = (i6 == true ? 1 : 0) ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (i6 == true ? 1 : 0) ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        int i9 = i8 ^ 16256;
                        i3 = i7;
                        i4 = i9;
                    } else {
                        i5 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i4 = i10 ^ (-2080896);
                        } else {
                            int i11 = i2 + 5;
                            int i12 = bArr[i5];
                            int i13 = (i10 ^ (i12 << 28)) ^ 266354560;
                            if (i12 < 0) {
                                i5 = i2 + 6;
                                if (bArr[i11] < 0) {
                                    i11 = i2 + 7;
                                    if (bArr[i5] < 0) {
                                        i5 = i2 + 8;
                                        if (bArr[i11] < 0) {
                                            i11 = i2 + 9;
                                            if (bArr[i5] < 0) {
                                                int i14 = i2 + 10;
                                                if (bArr[i11] < 0) {
                                                    throw new zzihu("CodedInputStream encountered a malformed varint.");
                                                }
                                                i4 = i13;
                                                i3 = i14;
                                            } else {
                                                int i15 = i11;
                                                i4 = i13;
                                                i3 = i15;
                                            }
                                        }
                                    } else {
                                        int i16 = i11;
                                        i4 = i13;
                                        i3 = i16;
                                    }
                                }
                                i4 = i13;
                            } else {
                                int i17 = i11;
                                i4 = i13;
                                i3 = i17;
                            }
                        }
                    }
                }
                i3 = i5;
            }
            this.zzi = i3;
            if (i3 <= this.zzh) {
                return i4;
            }
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (zzihu e) {
            if (this.zzi <= this.zzh) {
                throw e;
            }
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        } catch (IndexOutOfBoundsException unused) {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
    }

    public final long zzy() throws IOException {
        long j;
        long j2;
        long j3;
        int i2 = this.zzi;
        int i3 = this.zzh;
        if (i3 != i2) {
            byte[] bArr = this.zzf;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzi = i4;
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
                            j = (-2080896) ^ i10;
                            i5 = i9;
                        } else {
                            i7 = i2 + 5;
                            long j4 = (((long) bArr[i9]) << 28) ^ ((long) i10);
                            if (j4 >= 0) {
                                j = j4 ^ 266354560;
                            } else {
                                i5 = i2 + 6;
                                long j5 = (((long) bArr[i7]) << 35) ^ j4;
                                if (j5 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i11 = i2 + 7;
                                    long j6 = j5 ^ (((long) bArr[i5]) << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i5 = i2 + 8;
                                        j5 = j6 ^ (((long) bArr[i11]) << 49);
                                        if (j5 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i11 = i2 + 9;
                                            j6 = j5 ^ (((long) bArr[i5]) << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                i5 = i2 + 10;
                                                long j7 = j6 ^ (((long) bArr[i11]) << 63);
                                                if (j7 >= 0) {
                                                    j = (-9151873028817141888L) ^ j7;
                                                }
                                            }
                                        }
                                    }
                                    j = j6 ^ j2;
                                    i5 = i11;
                                }
                                j = j3 ^ j5;
                            }
                        }
                    }
                    i5 = i7;
                }
                this.zzi = i5;
                return j;
            }
        }
        long j8 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            byte bZzG = zzG();
            j8 |= ((long) (bZzG & 127)) << i12;
            if ((bZzG & 128) == 0) {
                return j8;
            }
        }
        x7c.v("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final int zzz() throws IOException {
        int i2 = this.zzi;
        if (this.zzh - i2 < 4) {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        byte[] bArr = this.zzf;
        this.zzi = i2 + 4;
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24);
    }
}
