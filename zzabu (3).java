package com.google.ads.interactivemedia.v3.internal;

import defpackage.x7c;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzabu extends zzabv {
    private final byte[] zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private final int zzi;
    private int zzj;
    private int zzk;

    public /* synthetic */ zzabu(byte[] bArr, int i2, int i3, boolean z, byte[] bArr2) {
        super(null);
        this.zzk = Integer.MAX_VALUE;
        this.zze = bArr;
        this.zzf = i3 + i2;
        this.zzh = i2;
        this.zzi = i2;
    }

    private final void zzF() {
        int i2 = this.zzf + this.zzg;
        this.zzf = i2;
        int i3 = i2 - this.zzi;
        int i4 = this.zzk;
        if (i3 <= i4) {
            this.zzg = 0;
            return;
        }
        int i5 = i3 - i4;
        this.zzg = i5;
        this.zzf = i2 - i5;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final boolean zzA() throws IOException {
        return this.zzh == this.zzf;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzB() {
        return this.zzh - this.zzi;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zza() throws IOException {
        if (zzA()) {
            this.zzj = 0;
            return 0;
        }
        int iZzt = zzt();
        this.zzj = iZzt;
        if ((iZzt >>> 3) != 0) {
            return iZzt;
        }
        x7c.k("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final void zzb(int i2) throws zzadd {
        if (this.zzj == 0) {
            return;
        }
        x7c.k("Protocol message end-group tag did not match expected tag.");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final double zzc() throws IOException {
        return Double.longBitsToDouble(zzx());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final float zzd() throws IOException {
        return Float.intBitsToFloat(zzw());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final long zze() throws IOException {
        return zzu();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final long zzf() throws IOException {
        return zzu();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzg() throws IOException {
        return zzt();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final long zzh() throws IOException {
        return zzx();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzi() throws IOException {
        return zzw();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final boolean zzj() throws IOException {
        return zzu() != 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final String zzk() throws IOException {
        int iZzt = zzt();
        if (iZzt > 0) {
            int i2 = this.zzf;
            int i3 = this.zzh;
            if (iZzt <= i2 - i3) {
                String str = new String(this.zze, i3, iZzt, zzadb.zza);
                this.zzh += iZzt;
                return str;
            }
        }
        if (iZzt == 0) {
            return "";
        }
        if (iZzt < 0) {
            x7c.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final String zzl() throws IOException {
        int iZzt = zzt();
        if (iZzt > 0) {
            int i2 = this.zzf;
            int i3 = this.zzh;
            if (iZzt <= i2 - i3) {
                String strZzd = zzafh.zzd(this.zze, i3, iZzt);
                this.zzh += iZzt;
                return strZzd;
            }
        }
        if (iZzt == 0) {
            return "";
        }
        if (iZzt <= 0) {
            x7c.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final zzabt zzm() throws IOException {
        int iZzt = zzt();
        if (iZzt > 0) {
            int i2 = this.zzf;
            int i3 = this.zzh;
            if (iZzt <= i2 - i3) {
                zzabt zzabtVarZzn = zzabt.zzn(this.zze, i3, iZzt);
                this.zzh += iZzt;
                return zzabtVarZzn;
            }
        }
        if (iZzt == 0) {
            return zzabt.zzb;
        }
        if (iZzt > 0) {
            int i4 = this.zzf;
            int i5 = this.zzh;
            if (iZzt <= i4 - i5) {
                int i6 = iZzt + i5;
                this.zzh = i6;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(this.zze, i5, i6);
                zzabt zzabtVar = zzabt.zzb;
                return new zzabs(bArrCopyOfRange);
            }
        }
        if (iZzt <= 0) {
            x7c.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzn() throws IOException {
        return zzt();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzo() throws IOException {
        return zzt();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzp() throws IOException {
        return zzw();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final long zzq() throws IOException {
        return zzx();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzr() throws IOException {
        return zzabv.zzD(zzt());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final long zzs() throws IOException {
        return zzabv.zzE(zzu());
    }

    public final int zzt() throws IOException {
        int i2;
        int i3 = this.zzh;
        int i4 = this.zzf;
        if (i4 != i3) {
            byte[] bArr = this.zze;
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b >= 0) {
                this.zzh = i5;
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
                this.zzh = i6;
                return i2;
            }
        }
        return (int) zzv();
    }

    public final long zzu() throws IOException {
        long j;
        long j2;
        int i2 = this.zzh;
        int i3 = this.zzf;
        if (i3 != i2) {
            byte[] bArr = this.zze;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzh = i4;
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
                            long j3 = (-2080896) ^ i10;
                            i5 = i9;
                            j = j3;
                        } else {
                            i7 = i2 + 5;
                            long j4 = (((long) bArr[i9]) << 28) ^ ((long) i10);
                            if (j4 >= 0) {
                                j = j4 ^ 266354560;
                            } else {
                                i5 = i2 + 6;
                                long j5 = (((long) bArr[i7]) << 35) ^ j4;
                                if (j5 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    int i11 = i2 + 7;
                                    long j6 = j5 ^ (((long) bArr[i5]) << 42);
                                    if (j6 >= 0) {
                                        j = j6 ^ 4363953127296L;
                                    } else {
                                        i5 = i2 + 8;
                                        j5 = j6 ^ (((long) bArr[i11]) << 49);
                                        if (j5 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i11 = i2 + 9;
                                            long j7 = (j5 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                            if (j7 < 0) {
                                                i5 = i2 + 10;
                                                if (bArr[i11] >= 0) {
                                                    j = j7;
                                                }
                                            } else {
                                                j = j7;
                                            }
                                        }
                                    }
                                    i5 = i11;
                                }
                                j = j5 ^ j2;
                            }
                        }
                    }
                    i5 = i7;
                }
                this.zzh = i5;
                return j;
            }
        }
        return zzv();
    }

    public final long zzv() throws IOException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            int i3 = this.zzh;
            if (i3 == this.zzf) {
                x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            byte[] bArr = this.zze;
            this.zzh = i3 + 1;
            byte b = bArr[i3];
            j |= ((long) (b & 127)) << i2;
            if ((b & 128) == 0) {
                return j;
            }
        }
        x7c.k("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final int zzw() throws IOException {
        int i2 = this.zzh;
        if (this.zzf - i2 < 4) {
            x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        byte[] bArr = this.zze;
        this.zzh = i2 + 4;
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24);
    }

    public final long zzx() throws IOException {
        int i2 = this.zzh;
        if (this.zzf - i2 < 8) {
            x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        byte[] bArr = this.zze;
        this.zzh = i2 + 8;
        long j = bArr[i2];
        long j2 = (((long) bArr[i2 + 1]) & 255) << 8;
        long j3 = bArr[i2 + 2];
        long j4 = bArr[i2 + 3];
        return ((((long) bArr[i2 + 6]) & 255) << 48) | (j & 255) | j2 | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final int zzy(int i2) throws zzadd {
        if (i2 < 0) {
            x7c.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i3 = (this.zzh - this.zzi) + i2;
        if (i3 < 0) {
            x7c.k("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i4 = this.zzk;
        if (i3 > i4) {
            x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.zzk = i3;
        zzF();
        return i4;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabv
    public final void zzz(int i2) {
        this.zzk = i2;
        zzF();
    }
}
