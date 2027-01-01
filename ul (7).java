package com.bytedance.sdk.openadsdk.tn;

import defpackage.js1;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ul {
    private static final int[] zb = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    static final Charset ycx = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tn.ul$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ycx;

        static {
            int[] iArr = new int[xkz.values().length];
            ycx = iArr;
            try {
                iArr[xkz.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[xkz.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[xkz.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[xkz.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        private final byte[] ycx;
        private final byte[] zb;

        public ycx(byte[] bArr, byte[] bArr2) {
            this.ycx = bArr;
            this.zb = bArr2;
        }

        public byte[] ycx() {
            return this.ycx;
        }

        public byte[] zb() {
            return this.zb;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0140  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public static syc ycx(String str, fby fbyVar, Map<lt, ?> map) throws htf {
        boolean z;
        boolean z2;
        uh uhVarYcx;
        uh uhVarZb;
        com.bytedance.sdk.openadsdk.tn.ycx ycxVar;
        dj djVarYcx;
        int iYcx;
        boolean z3 = false;
        if (map != null) {
            lt ltVar = lt.GS1_FORMAT;
            if (map.containsKey(ltVar) && Boolean.parseBoolean(map.get(ltVar).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (map != null) {
            lt ltVar2 = lt.QR_COMPACT;
            if (map.containsKey(ltVar2) && Boolean.parseBoolean(map.get(ltVar2).toString())) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        Charset charsetForName = ycx;
        if (map != null && map.containsKey(lt.CHARACTER_SET)) {
            z3 = true;
        }
        if (z3) {
            try {
                charsetForName = Charset.forName(map.get(lt.CHARACTER_SET).toString());
            } catch (UnsupportedCharsetException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5ew==", "XuAumge5", 86);
            }
        }
        if (z2) {
            xkz xkzVar = xkz.NUMERIC;
            if (charsetForName.equals(ycx)) {
                charsetForName = null;
            }
            ry.zb zbVarYcx = ry.ycx(str, null, charsetForName, z, fbyVar);
            ycxVar = new com.bytedance.sdk.openadsdk.tn.ycx();
            zbVarYcx.ycx(ycxVar);
            uhVarZb = zbVarYcx.zb();
        } else {
            xkz xkzVarYcx = ycx(str, charsetForName);
            com.bytedance.sdk.openadsdk.tn.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.tn.ycx();
            xkz xkzVar2 = xkz.BYTE;
            if (xkzVarYcx == xkzVar2 && z3 && (djVarYcx = dj.ycx(charsetForName)) != null) {
                ycx(djVarYcx, ycxVar2);
            }
            if (z) {
                ycx(xkz.FNC1_FIRST_POSITION, ycxVar2);
            }
            ycx(xkzVarYcx, ycxVar2);
            com.bytedance.sdk.openadsdk.tn.ycx ycxVar3 = new com.bytedance.sdk.openadsdk.tn.ycx();
            ycx(str, xkzVarYcx, ycxVar3, charsetForName);
            if (map != null) {
                lt ltVar3 = lt.QR_VERSION;
                if (map.containsKey(ltVar3)) {
                    uhVarYcx = uh.ycx(Integer.parseInt(map.get(ltVar3).toString()));
                    if (!ycx(ycx(xkzVarYcx, ycxVar2, ycxVar3, uhVarYcx), uhVarYcx, fbyVar)) {
                        throw new htf("Data too big for requested version");
                    }
                } else {
                    uhVarYcx = ycx(fbyVar, xkzVarYcx, ycxVar2, ycxVar3);
                }
            } else {
                uhVarYcx = ycx(fbyVar, xkzVarYcx, ycxVar2, ycxVar3);
            }
            com.bytedance.sdk.openadsdk.tn.ycx ycxVar4 = new com.bytedance.sdk.openadsdk.tn.ycx();
            ycxVar4.ycx(ycxVar2);
            ycx(xkzVarYcx == xkzVar2 ? ycxVar3.zb() : str.length(), uhVarYcx, xkzVarYcx, ycxVar4);
            ycxVar4.ycx(ycxVar3);
            uhVarZb = uhVarYcx;
            ycxVar = ycxVar4;
        }
        uh.zb zbVarYcx2 = uhVarZb.ycx(fbyVar);
        int iZb = uhVarZb.zb() - zbVarYcx2.sya();
        ycx(iZb, ycxVar);
        com.bytedance.sdk.openadsdk.tn.ycx ycxVarYcx = ycx(ycxVar, uhVarZb.zb(), iZb, zbVarYcx2.zb());
        syc sycVar = new syc();
        int iSya = uhVarZb.sya();
        sya syaVar = new sya(iSya, iSya);
        if (map != null) {
            lt ltVar4 = lt.QR_MASK_PATTERN;
            if (map.containsKey(ltVar4)) {
                iYcx = Integer.parseInt(map.get(ltVar4).toString());
                if (!syc.ycx(iYcx)) {
                    iYcx = -1;
                }
            } else {
                iYcx = -1;
            }
        } else {
            iYcx = -1;
        }
        if (iYcx == -1) {
            iYcx = ycx(ycxVarYcx, fbyVar, uhVarZb, syaVar);
        }
        ok.ycx(ycxVarYcx, fbyVar, uhVarZb, iYcx, syaVar);
        sycVar.ycx(syaVar);
        return sycVar;
    }

    public static void zb(CharSequence charSequence, com.bytedance.sdk.openadsdk.tn.ycx ycxVar) throws htf {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            int iYcx = ycx(charSequence.charAt(i2));
            if (iYcx == -1) {
                throw new htf();
            }
            int i3 = i2 + 1;
            if (i3 < length) {
                int iYcx2 = ycx(charSequence.charAt(i3));
                if (iYcx2 == -1) {
                    throw new htf();
                }
                ycxVar.ycx((iYcx * 45) + iYcx2, 11);
                i2 += 2;
            } else {
                ycxVar.ycx(iYcx, 6);
                i2 = i3;
            }
        }
    }

    private static int ycx(sya syaVar) {
        return ea.ycx(syaVar) + ea.zb(syaVar) + ea.sya(syaVar) + ea.dj(syaVar);
    }

    private static uh ycx(fby fbyVar, xkz xkzVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar2) throws htf {
        return ycx(ycx(xkzVar, ycxVar, ycxVar2, ycx(ycx(xkzVar, ycxVar, ycxVar2, uh.ycx(1)), fbyVar)), fbyVar);
    }

    private static int ycx(xkz xkzVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar2, uh uhVar) {
        return ycxVar2.ycx() + xkzVar.ycx(uhVar) + ycxVar.ycx();
    }

    public static int ycx(int i2) {
        int[] iArr = zb;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    private static xkz ycx(String str, Charset charset) {
        Charset charset2 = pmi.ycx;
        if (charset2 != null && charset2.equals(charset) && ycx(str)) {
            return xkz.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (ycx(cCharAt) == -1) {
                    return xkz.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return xkz.ALPHANUMERIC;
        }
        if (z2) {
            return xkz.NUMERIC;
        }
        return xkz.BYTE;
    }

    public static boolean ycx(String str) {
        byte[] bytes = str.getBytes(pmi.ycx);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2 += 2) {
            int i3 = bytes[i2] & 255;
            if ((i3 < 129 || i3 > 159) && (i3 < 224 || i3 > 235)) {
                return false;
            }
        }
        return true;
    }

    private static int ycx(com.bytedance.sdk.openadsdk.tn.ycx ycxVar, fby fbyVar, uh uhVar, sya syaVar) throws htf {
        int i2 = Integer.MAX_VALUE;
        int i3 = -1;
        for (int i4 = 0; i4 < 8; i4++) {
            ok.ycx(ycxVar, fbyVar, uhVar, i4, syaVar);
            int iYcx = ycx(syaVar);
            if (iYcx < i2) {
                i3 = i4;
                i2 = iYcx;
            }
        }
        return i3;
    }

    private static uh ycx(int i2, fby fbyVar) throws htf {
        for (int i3 = 1; i3 <= 40; i3++) {
            uh uhVarYcx = uh.ycx(i3);
            if (ycx(i2, uhVarYcx, fbyVar)) {
                return uhVarYcx;
            }
        }
        throw new htf("Data too big");
    }

    public static boolean ycx(int i2, uh uhVar, fby fbyVar) {
        return uhVar.zb() - uhVar.ycx(fbyVar).sya() >= (i2 + 7) / 8;
    }

    public static void ycx(int i2, com.bytedance.sdk.openadsdk.tn.ycx ycxVar) throws htf {
        int i3 = i2 * 8;
        if (ycxVar.ycx() <= i3) {
            for (int i4 = 0; i4 < 4 && ycxVar.ycx() < i3; i4++) {
                ycxVar.ycx(false);
            }
            int iYcx = ycxVar.ycx() & 7;
            if (iYcx > 0) {
                while (iYcx < 8) {
                    ycxVar.ycx(false);
                    iYcx++;
                }
            }
            int iZb = i2 - ycxVar.zb();
            for (int i5 = 0; i5 < iZb; i5++) {
                ycxVar.ycx((i5 & 1) == 0 ? 236 : 17, 8);
            }
            if (ycxVar.ycx() != i3) {
                throw new htf("Bits size does not equal capacity");
            }
            return;
        }
        throw new htf("data bits cannot fit in the QR Code" + ycxVar.ycx() + " > " + i3);
    }

    public static void ycx(int i2, int i3, int i4, int i5, int[] iArr, int[] iArr2) throws htf {
        if (i5 < i4) {
            int i6 = i2 % i4;
            int i7 = i4 - i6;
            int i8 = i2 / i4;
            int i9 = i8 + 1;
            int i10 = i3 / i4;
            int i11 = i10 + 1;
            int i12 = i8 - i10;
            int i13 = i9 - i11;
            if (i12 != i13) {
                throw new htf("EC bytes mismatch");
            }
            if (i4 != i7 + i6) {
                throw new htf("RS blocks mismatch");
            }
            if (i2 != ((i11 + i13) * i6) + ((i10 + i12) * i7)) {
                throw new htf("Total bytes mismatch");
            }
            if (i5 < i7) {
                iArr[0] = i10;
                iArr2[0] = i12;
                return;
            } else {
                iArr[0] = i11;
                iArr2[0] = i13;
                return;
            }
        }
        throw new htf("Block ID too large");
    }

    public static com.bytedance.sdk.openadsdk.tn.ycx ycx(com.bytedance.sdk.openadsdk.tn.ycx ycxVar, int i2, int i3, int i4) throws htf {
        if (ycxVar.zb() == i3) {
            ArrayList arrayList = new ArrayList(i4);
            int i5 = 0;
            int i6 = 0;
            int iMax = 0;
            int iMax2 = 0;
            while (i5 < i4) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                int i7 = i2;
                int i8 = i3;
                int i9 = i4;
                ycx(i7, i8, i9, i5, iArr, iArr2);
                int i10 = iArr[0];
                byte[] bArr = new byte[i10];
                ycxVar.ycx(i6 * 8, bArr, 0, i10);
                byte[] bArrYcx = ycx(bArr, iArr2[0]);
                arrayList.add(new ycx(bArr, bArrYcx));
                iMax = Math.max(iMax, i10);
                iMax2 = Math.max(iMax2, bArrYcx.length);
                i6 += iArr[0];
                i5++;
                i2 = i7;
                i3 = i8;
                i4 = i9;
            }
            int i11 = i2;
            if (i3 == i6) {
                com.bytedance.sdk.openadsdk.tn.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.tn.ycx();
                for (int i12 = 0; i12 < iMax; i12++) {
                    int size = arrayList.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Object obj = arrayList.get(i13);
                        i13++;
                        byte[] bArrYcx2 = ((ycx) obj).ycx();
                        if (i12 < bArrYcx2.length) {
                            ycxVar2.ycx(bArrYcx2[i12], 8);
                        }
                    }
                }
                for (int i14 = 0; i14 < iMax2; i14++) {
                    int size2 = arrayList.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        Object obj2 = arrayList.get(i15);
                        i15++;
                        byte[] bArrZb = ((ycx) obj2).zb();
                        if (i14 < bArrZb.length) {
                            ycxVar2.ycx(bArrZb[i14], 8);
                        }
                    }
                }
                if (i11 == ycxVar2.zb()) {
                    return ycxVar2;
                }
                StringBuilder sbM = js1.m(i11, "Interleaving error: ", " and ");
                sbM.append(ycxVar2.zb());
                sbM.append(" differ.");
                throw new htf(sbM.toString());
            }
            throw new htf("Data bytes does not match offset");
        }
        throw new htf("Number of bits and data bytes does not match");
    }

    public static byte[] ycx(byte[] bArr, int i2) {
        int length = bArr.length;
        int[] iArr = new int[length + i2];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = bArr[i3] & 255;
        }
        new wie(jw.ycx).ycx(iArr, i2);
        byte[] bArr2 = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr2[i4] = (byte) iArr[length + i4];
        }
        return bArr2;
    }

    public static void ycx(xkz xkzVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar) {
        ycxVar.ycx(xkzVar.ycx(), 4);
    }

    public static void ycx(int i2, uh uhVar, xkz xkzVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar) throws htf {
        int iYcx = xkzVar.ycx(uhVar);
        int i3 = 1 << iYcx;
        if (i2 < i3) {
            ycxVar.ycx(i2, iYcx);
            return;
        }
        throw new htf(i2 + " is bigger than " + (i3 - 1));
    }

    public static void ycx(String str, xkz xkzVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar, Charset charset) throws htf {
        int i2 = AnonymousClass1.ycx[xkzVar.ordinal()];
        if (i2 == 1) {
            ycx((CharSequence) str, ycxVar);
            return;
        }
        if (i2 == 2) {
            zb(str, ycxVar);
        } else if (i2 == 3) {
            ycx(str, ycxVar, charset);
        } else {
            if (i2 == 4) {
                ycx(str, ycxVar);
                return;
            }
            throw new htf("Invalid mode: ".concat(String.valueOf(xkzVar)));
        }
    }

    public static void ycx(CharSequence charSequence, com.bytedance.sdk.openadsdk.tn.ycx ycxVar) {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            int iCharAt = charSequence.charAt(i2) - '0';
            int i3 = i2 + 2;
            if (i3 < length) {
                ycxVar.ycx(((charSequence.charAt(i2 + 1) - '0') * 10) + (iCharAt * 100) + (charSequence.charAt(i3) - '0'), 10);
                i2 += 3;
            } else {
                i2++;
                if (i2 < length) {
                    ycxVar.ycx((iCharAt * 10) + (charSequence.charAt(i2) - '0'), 7);
                    i2 = i3;
                } else {
                    ycxVar.ycx(iCharAt, 4);
                }
            }
        }
    }

    public static void ycx(String str, com.bytedance.sdk.openadsdk.tn.ycx ycxVar, Charset charset) {
        for (byte b : str.getBytes(charset)) {
            ycxVar.ycx(b, 8);
        }
    }

    public static void ycx(String str, com.bytedance.sdk.openadsdk.tn.ycx ycxVar) throws htf {
        int i2;
        Charset charset = pmi.ycx;
        if (charset != null) {
            byte[] bytes = str.getBytes(charset);
            if (bytes.length % 2 == 0) {
                int length = bytes.length - 1;
                for (int i3 = 0; i3 < length; i3 += 2) {
                    int i4 = ((bytes[i3] & 255) << 8) | (bytes[i3 + 1] & 255);
                    int i5 = 33088;
                    if (i4 >= 33088 && i4 <= 40956) {
                        i2 = i4 - i5;
                    } else if (i4 < 57408 || i4 > 60351) {
                        i2 = -1;
                    } else {
                        i5 = 49472;
                        i2 = i4 - i5;
                    }
                    if (i2 != -1) {
                        ycxVar.ycx(((i2 >> 8) * 192) + (i2 & 255), 13);
                    } else {
                        throw new htf("Invalid byte sequence");
                    }
                }
                return;
            }
            throw new htf("Kanji byte size not even");
        }
        throw new htf("SJIS Charset not supported on this platform");
    }

    private static void ycx(dj djVar, com.bytedance.sdk.openadsdk.tn.ycx ycxVar) {
        ycxVar.ycx(xkz.ECI.ycx(), 4);
        ycxVar.ycx(djVar.ycx(), 8);
    }
}
