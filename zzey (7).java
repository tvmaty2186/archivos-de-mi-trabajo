package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.shadow.okio.Utf8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.l2c;
import defpackage.zg0;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzey {
    public static final /* synthetic */ int zza = 0;
    private static final char[] zzb = {'\r', '\n'};
    private static final char[] zzc = {'\n'};
    private static final zzgzl zzd = zzgzl.zzm(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    private static final AtomicReference zze = new AtomicReference();
    private byte[] zzf;
    private int zzg;
    private int zzh;

    public zzey(int i2) {
        this.zzf = new byte[i2];
        this.zzh = i2;
    }

    private final char zzS(ByteOrder byteOrder, int i2) {
        byte b;
        byte b2;
        zzW(2, zzeu.zza);
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.zzf;
        if (byteOrder == byteOrder2) {
            int i3 = this.zzg + i2;
            b = bArr[i3];
            b2 = bArr[i3 + 1];
        } else {
            int i4 = this.zzg + i2;
            b = bArr[i4 + 1];
            b2 = bArr[i4];
        }
        return (char) ((b2 & 255) | (b << 8));
    }

    private final char zzT(Charset charset, char[] cArr) {
        int iZzU;
        if (zzd() >= zzV(charset) && (iZzU = zzU(charset)) != 0) {
            int i2 = iZzU >>> 8;
            if (!Character.isSupplementaryCodePoint(i2)) {
                long j = i2;
                char c = (char) j;
                zzgvz.zze(((long) c) == j, "Out of range: %s", j);
                for (char c2 : cArr) {
                    if (c2 == c) {
                        this.zzg = zzhcr.zza(iZzU & 255) + this.zzg;
                        return c;
                    }
                }
            }
        }
        return (char) 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    private final int zzU(Charset charset) {
        int codePoint;
        int i2;
        zzgvz.zzf(zzd.contains(charset), "Unsupported charset: %s", charset);
        if (zzd() < zzV(charset)) {
            int i3 = this.zzg;
            int i4 = this.zzh;
            l2c.i(k5c.g(i3, i4, "position=", ", limit=", new StringBuilder(String.valueOf(i3).length() + 17 + String.valueOf(i4).length())));
            return 0;
        }
        int i5 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b = this.zzf[this.zzg];
            if ((b & 128) == 0) {
                codePoint = b & 255;
                return (codePoint << 8) | i5;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b2 = this.zzf[this.zzg];
            if ((b2 & 128) == 0) {
                i2 = 1;
            } else if ((b2 & 224) == 192 && zzd() >= 2 && zzX(this.zzf[this.zzg + 1])) {
                i2 = 2;
            } else if ((this.zzf[this.zzg] & 240) == 224 && zzd() >= 3) {
                byte[] bArr = this.zzf;
                int i6 = this.zzg;
                if (zzX(bArr[i6 + 1]) && zzX(bArr[i6 + 2])) {
                    i2 = 3;
                } else if ((this.zzf[this.zzg] & 248) == 240) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if ((this.zzf[this.zzg] & 248) == 240 || zzd() < 4) {
                i2 = 0;
            } else {
                byte[] bArr2 = this.zzf;
                int i7 = this.zzg;
                if (zzX(bArr2[i7 + 1]) && zzX(bArr2[i7 + 2]) && zzX(bArr2[i7 + 3])) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
            }
            if (i2 == 1) {
                codePoint = this.zzf[this.zzg] & 255;
            } else if (i2 == 2) {
                byte[] bArr3 = this.zzf;
                int i8 = this.zzg;
                codePoint = zzY(0, 0, bArr3[i8], bArr3[i8 + 1]);
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        byte[] bArr4 = this.zzf;
                        int i9 = this.zzg;
                        codePoint = zzY(bArr4[i9], bArr4[i9 + 1], bArr4[i9 + 2], bArr4[i9 + 3]);
                    }
                    return 0;
                }
                byte[] bArr5 = this.zzf;
                int i10 = this.zzg;
                codePoint = zzY(0, bArr5[i10] & 15, bArr5[i10 + 1], bArr5[i10 + 2]);
            }
            i5 = i2;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cZzS = zzS(byteOrder, 0);
            if (!Character.isHighSurrogate(cZzS) || zzd() < 4) {
                codePoint = cZzS;
                i5 = 2;
            } else {
                codePoint = Character.toCodePoint(cZzS, zzS(byteOrder, 2));
                i5 = 4;
            }
        }
        return (codePoint << 8) | i5;
    }

    private static int zzV(Charset charset) {
        zzgvz.zzf(zzd.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    private final void zzW(int i2, zzgvq zzgvqVar) {
        Boolean bool = (Boolean) zze.get();
        if (!(bool != null ? bool.booleanValue() : zzev.zza) || zzd() >= i2) {
            return;
        }
        int iZzd = zzd();
        throw ((RuntimeException) zzgvqVar.apply(k5c.g(i2, iZzd, "bytesNeeded= ", ", bytesLeft=", new StringBuilder(String.valueOf(i2).length() + 25 + String.valueOf(iZzd).length()))));
    }

    private static boolean zzX(byte b) {
        return (b & 192) == 128;
    }

    private static int zzY(int i2, int i3, int i4, int i5) {
        return ((zzhcv.zza(((i2 & 7) << 2) | ((i3 & 48) >> 4)) & 255) << 16) | ((zzhcv.zza(((i3 & 15) << 4) | ((i4 & 60) >> 2)) & 255) << 8) | (zzhcv.zza(((i4 & 3) << 6) | (i5 & 63)) & 255);
    }

    public final long zzA() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        long j = bArr[i2];
        int i4 = i2 + 2;
        this.zzg = i4;
        long j2 = bArr[i3];
        int i5 = i2 + 3;
        this.zzg = i5;
        long j3 = bArr[i4];
        this.zzg = i2 + 4;
        return ((((long) bArr[i5]) & 255) << 24) | (255 & j) | ((j2 & 255) << 8) | ((j3 & 255) << 16);
    }

    public final int zzB() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.zzg = i5;
        int i6 = bArr[i3] & 255;
        int i7 = i2 + 3;
        this.zzg = i7;
        int i8 = bArr[i5] & 255;
        this.zzg = i2 + 4;
        return (bArr[i7] & 255) | (i4 << 24) | (i6 << 16) | (i8 << 8);
    }

    public final int zzC() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.zzg = i5;
        int i6 = bArr[i3] & 255;
        int i7 = i2 + 3;
        this.zzg = i7;
        int i8 = bArr[i5] & 255;
        this.zzg = i2 + 4;
        return ((bArr[i7] & 255) << 24) | (i6 << 8) | i4 | (i8 << 16);
    }

    public final long zzD() {
        zzW(8, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        long j = bArr[i2];
        int i4 = i2 + 2;
        this.zzg = i4;
        long j2 = bArr[i3];
        int i5 = i2 + 3;
        this.zzg = i5;
        long j3 = bArr[i4];
        int i6 = i2 + 4;
        this.zzg = i6;
        long j4 = bArr[i5];
        int i7 = i2 + 5;
        this.zzg = i7;
        long j5 = bArr[i6];
        int i8 = i2 + 6;
        this.zzg = i8;
        long j6 = bArr[i7];
        int i9 = i2 + 7;
        this.zzg = i9;
        long j7 = bArr[i8];
        this.zzg = i2 + 8;
        return ((j7 & 255) << 8) | ((j & 255) << 56) | ((j2 & 255) << 48) | ((j3 & 255) << 40) | ((j4 & 255) << 32) | ((j5 & 255) << 24) | ((j6 & 255) << 16) | (((long) bArr[i9]) & 255);
    }

    public final long zzE() {
        zzW(8, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        long j = bArr[i2];
        int i4 = i2 + 2;
        this.zzg = i4;
        long j2 = bArr[i3];
        int i5 = i2 + 3;
        this.zzg = i5;
        long j3 = bArr[i4];
        int i6 = i2 + 4;
        this.zzg = i6;
        long j4 = bArr[i5];
        int i7 = i2 + 5;
        this.zzg = i7;
        long j5 = bArr[i6];
        int i8 = i2 + 6;
        this.zzg = i8;
        long j6 = bArr[i7];
        int i9 = i2 + 7;
        this.zzg = i9;
        long j7 = bArr[i8];
        this.zzg = i2 + 8;
        return ((j7 & 255) << 48) | (j & 255) | ((j2 & 255) << 8) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((j6 & 255) << 40) | ((((long) bArr[i9]) & 255) << 56);
    }

    public final int zzF() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        this.zzg = i2 + 2;
        int i5 = bArr[i3] & 255;
        this.zzg = i2 + 4;
        return (i4 << 8) | i5;
    }

    public final int zzG() {
        return zzs() | (zzs() << 21) | (zzs() << 14) | (zzs() << 7);
    }

    public final int zzH() {
        int iZzB = zzB();
        if (iZzB >= 0) {
            return iZzB;
        }
        j2b.h(jl5.j(new StringBuilder(String.valueOf(iZzB).length() + 18), "Top bit not zero: ", iZzB));
        return 0;
    }

    public final int zzI() {
        int iZzC = zzC();
        if (iZzC >= 0) {
            return iZzC;
        }
        j2b.h(jl5.j(new StringBuilder(String.valueOf(iZzC).length() + 18), "Top bit not zero: ", iZzC));
        return 0;
    }

    public final long zzJ() {
        long jZzD = zzD();
        if (jZzD >= 0) {
            return jZzD;
        }
        j2b.h(k5c.i(jZzD, "Top bit not zero: ", new StringBuilder(String.valueOf(jZzD).length() + 18)));
        return 0L;
    }

    public final String zzK(int i2, Charset charset) {
        zzW(i2, zzex.zza);
        byte[] bArr = this.zzf;
        int i3 = this.zzg;
        String str = new String(bArr, i3, i2, charset);
        this.zzg = i3 + i2;
        return str;
    }

    public final String zzL(int i2) {
        zzW(i2, zzew.zza);
        if (i2 == 0) {
            return "";
        }
        int i3 = this.zzg;
        int i4 = (i3 + i2) - 1;
        String strZzk = zzfq.zzk(this.zzf, i3, (i4 >= this.zzh || this.zzf[i4] != 0) ? i2 : i2 - 1);
        this.zzg += i2;
        return strZzk;
    }

    @Nullable
    public final String zzM(char c) {
        if (zzd() == 0) {
            return null;
        }
        int i2 = this.zzg;
        while (i2 < this.zzh && this.zzf[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.zzf;
        int i3 = this.zzg;
        String strZzk = zzfq.zzk(bArr, i3, i2 - i3);
        this.zzg = i2;
        if (i2 < this.zzh) {
            this.zzg = i2 + 1;
        }
        return strZzk;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3 A[SYNTHETIC] */
    @Nullable
    public final String zzN(Charset charset) {
        byte[] bArr;
        zzgvz.zzf(zzd.contains(charset), "Unsupported charset: %s", charset);
        if (zzd() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            zzR();
        }
        int i2 = 1;
        if (!charset.equals(StandardCharsets.UTF_8) && !charset.equals(charset2)) {
            i2 = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                zg0.p("Unsupported charset: ".concat(String.valueOf(charset)));
                return null;
            }
        }
        int i3 = this.zzg;
        while (true) {
            int i4 = this.zzh;
            if (i3 >= i4 - (i2 - 1)) {
                i3 = i4;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && zzfq.zzl(this.zzf[i3])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.zzf;
                if (bArr2[i3] == 0 && zzfq.zzl(bArr2[i3 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.zzf;
                    if (bArr[i3 + 1] == 0 && zzfq.zzl(bArr[i3])) {
                        break;
                    }
                }
                i3 += i2;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.zzf;
                    if (bArr[i3 + 1] == 0) {
                        continue;
                    }
                }
                i3 += i2;
            }
        }
        String strZzK = zzK(i3 - this.zzg, charset);
        if (this.zzg != this.zzh && zzT(charset, zzb) == '\r') {
            zzT(charset, zzc);
        }
        return strZzK;
    }

    public final long zzO() {
        int i2;
        zzeu zzeuVar = zzeu.zza;
        zzW(1, zzeuVar);
        long j = this.zzf[this.zzg];
        int i3 = 7;
        while (true) {
            i2 = 0;
            if (i3 < 0) {
                break;
            }
            int i4 = 1 << i3;
            if ((((long) i4) & j) == 0) {
                if (i3 >= 6) {
                    if (i3 != 7) {
                        break;
                    }
                    i2 = 1;
                    break;
                }
                j &= (long) (i4 - 1);
                i2 = 7 - i3;
                break;
            }
            i3--;
        }
        if (i2 == 0) {
            throw new NumberFormatException(k5c.i(j, "Invalid UTF-8 sequence first byte: ", new StringBuilder(String.valueOf(j).length() + 35)));
        }
        zzW(i2, zzeuVar);
        for (int i5 = 1; i5 < i2; i5++) {
            byte b = this.zzf[this.zzg + i5];
            if ((b & 192) != 128) {
                throw new NumberFormatException(k5c.i(j, "Invalid UTF-8 sequence continuation byte: ", new StringBuilder(String.valueOf(j).length() + 42)));
            }
            j = (j << 6) | ((long) (b & Utf8.REPLACEMENT_BYTE));
        }
        this.zzg += i2;
        return j;
    }

    public final long zzP() {
        long j = 0;
        for (int i2 = 0; i2 < 9; i2++) {
            if (this.zzg == this.zzh) {
                j2b.h("Attempting to read a byte over the limit.");
                return 0L;
            }
            long jZzs = zzs();
            j |= (127 & jZzs) << (i2 * 7);
            if ((jZzs & 128) == 0) {
                return j;
            }
        }
        return j;
    }

    public final void zzQ() {
        while ((zzs() & 128) != 0) {
        }
    }

    @Nullable
    public final Charset zzR() {
        if (zzd() >= 3) {
            byte[] bArr = this.zzf;
            int i2 = this.zzg;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.zzg = i2 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (zzd() < 2) {
            return null;
        }
        byte[] bArr2 = this.zzf;
        int i3 = this.zzg;
        byte b = bArr2[i3];
        if (b == -2) {
            if (bArr2[i3 + 1] != -1) {
                return null;
            }
            this.zzg = i3 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b != -1 || bArr2[i3 + 1] != -2) {
            return null;
        }
        this.zzg = i3 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void zza(int i2) {
        byte[] bArr = this.zzf;
        if (bArr.length < i2) {
            bArr = new byte[i2];
        }
        zzb(bArr, i2);
    }

    public final void zzb(byte[] bArr, int i2) {
        this.zzf = bArr;
        this.zzh = i2;
        this.zzg = 0;
    }

    public final void zzc(int i2) {
        byte[] bArr = this.zzf;
        if (i2 > bArr.length) {
            this.zzf = Arrays.copyOf(bArr, i2);
        }
    }

    public final int zzd() {
        return Math.max(this.zzh - this.zzg, 0);
    }

    public final int zze() {
        return this.zzh;
    }

    public final void zzf(int i2) {
        boolean z = false;
        if (i2 >= 0 && i2 <= this.zzf.length) {
            z = true;
        }
        zzgvz.zza(z);
        this.zzh = i2;
    }

    public final int zzg() {
        return this.zzg;
    }

    public final void zzh(int i2) {
        boolean z = false;
        if (i2 >= 0 && i2 <= this.zzh) {
            z = true;
        }
        zzgvz.zza(z);
        this.zzg = i2;
    }

    public final byte[] zzi() {
        return this.zzf;
    }

    public final int zzj() {
        return this.zzf.length;
    }

    public final void zzk(int i2) {
        zzh(this.zzg + i2);
    }

    public final void zzl(zzet zzetVar, int i2) {
        zzm(zzetVar.zza, 0, i2);
        zzetVar.zzf(0);
    }

    public final void zzm(byte[] bArr, int i2, int i3) {
        zzW(i3, zzeu.zza);
        System.arraycopy(this.zzf, this.zzg, bArr, i2, i3);
        this.zzg += i3;
    }

    public final int zzn() {
        zzW(1, zzeu.zza);
        return this.zzf[this.zzg] & 255;
    }

    public final char zzo() {
        return zzS(ByteOrder.BIG_ENDIAN, 0);
    }

    public final int zzp(Charset charset) {
        int iZzU = zzU(charset);
        if (iZzU != 0) {
            return zzhcr.zza(iZzU >>> 8);
        }
        return 1114112;
    }

    public final int zzq() {
        if (zzd() >= 3) {
            int iZzx = zzx();
            this.zzg -= 3;
            return iZzx;
        }
        int i2 = this.zzg;
        int i3 = this.zzh;
        l2c.i(k5c.g(i2, i3, "position=", ", limit=", new StringBuilder(String.valueOf(i2).length() + 17 + String.valueOf(i3).length())));
        return 0;
    }

    public final int zzr() {
        if (zzd() >= 4) {
            int iZzB = zzB();
            this.zzg -= 4;
            return iZzB;
        }
        int i2 = this.zzg;
        int i3 = this.zzh;
        l2c.i(k5c.g(i2, i3, "position=", ", limit=", new StringBuilder(String.valueOf(i2).length() + 17 + String.valueOf(i3).length())));
        return 0;
    }

    public final int zzs() {
        zzW(1, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        this.zzg = i2 + 1;
        return bArr[i2] & 255;
    }

    public final int zzt() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        this.zzg = i2 + 2;
        return (bArr[i3] & 255) | (i4 << 8);
    }

    public final int zzu() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        this.zzg = i2 + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public final short zzv() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        this.zzg = i2 + 2;
        return (short) ((bArr[i3] & 255) | (i4 << 8));
    }

    public final short zzw() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        this.zzg = i2 + 2;
        return (short) (((bArr[i3] & 255) << 8) | i4);
    }

    public final int zzx() {
        zzW(3, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.zzg = i5;
        int i6 = bArr[i3] & 255;
        this.zzg = i2 + 3;
        return (bArr[i5] & 255) | (i4 << 16) | (i6 << 8);
    }

    public final int zzy() {
        zzW(3, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.zzg = i5;
        int i6 = bArr[i3] & 255;
        this.zzg = i2 + 3;
        return (bArr[i5] & 255) | ((i4 << 24) >> 8) | (i6 << 8);
    }

    public final long zzz() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        this.zzg = i3;
        long j = bArr[i2];
        int i4 = i2 + 2;
        this.zzg = i4;
        long j2 = bArr[i3];
        int i5 = i2 + 3;
        this.zzg = i5;
        long j3 = bArr[i4];
        this.zzg = i2 + 4;
        return (((long) bArr[i5]) & 255) | ((j & 255) << 24) | ((j2 & 255) << 16) | ((j3 & 255) << 8);
    }

    public zzey() {
        this.zzf = zzfq.zzb;
    }

    public zzey(byte[] bArr, int i2) {
        this.zzf = bArr;
        this.zzh = i2;
    }

    public zzey(byte[] bArr) {
        this.zzf = bArr;
        this.zzh = bArr.length;
    }
}
