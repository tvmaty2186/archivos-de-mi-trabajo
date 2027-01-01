package androidx.profileinstaller;

import defpackage.dv9;
import defpackage.fi2;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.js1;
import defpackage.tv;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(fi2[] fi2VarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (fi2 fi2Var : fi2VarArr) {
            length += ((((fi2Var.g * 2) + 7) & (-8)) / 8) + (fi2Var.e * 2) + b(fi2Var.a, fi2Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + fi2Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, jr0.k)) {
            int length2 = fi2VarArr.length;
            while (i2 < length2) {
                fi2 fi2Var2 = fi2VarArr[i2];
                k(byteArrayOutputStream, fi2Var2, b(fi2Var2.a, fi2Var2.b, bArr));
                j(byteArrayOutputStream, fi2Var2);
                i2++;
            }
        } else {
            for (fi2 fi2Var3 : fi2VarArr) {
                k(byteArrayOutputStream, fi2Var3, b(fi2Var3.a, fi2Var3.b, bArr));
            }
            int length3 = fi2VarArr.length;
            while (i2 < length3) {
                j(byteArrayOutputStream, fi2VarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = jr0.l;
        byte[] bArr3 = jr0.m;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return dv9.l(js1.n(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iW = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iW += (int) tv.W(2, byteArrayInputStream);
            iArr[i3] = iW;
        }
        return iArr;
    }

    public static fi2[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, fi2[] fi2VarArr) throws IOException {
        byte[] bArr3 = jr0.n;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, jr0.o)) {
                j2b.h("Unsupported meta version");
                return null;
            }
            int iW = (int) tv.W(2, fileInputStream);
            byte[] bArrV = tv.V(fileInputStream, (int) tv.W(4, fileInputStream), (int) tv.W(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                j2b.h("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrV);
            try {
                fi2[] fi2VarArrF = f(byteArrayInputStream, bArr2, iW, fi2VarArr);
                byteArrayInputStream.close();
                return fi2VarArrF;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(jr0.f3419i, bArr2)) {
            j2b.h("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            j2b.h("Unsupported meta version");
            return null;
        }
        int iW2 = (int) tv.W(1, fileInputStream);
        byte[] bArrV2 = tv.V(fileInputStream, (int) tv.W(4, fileInputStream), (int) tv.W(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            j2b.h("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrV2);
        try {
            fi2[] fi2VarArrE = e(byteArrayInputStream2, iW2, fi2VarArr);
            byteArrayInputStream2.close();
            return fi2VarArrE;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static fi2[] e(ByteArrayInputStream byteArrayInputStream, int i2, fi2[] fi2VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new fi2[0];
        }
        if (i2 != fi2VarArr.length) {
            j2b.h("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iW = (int) tv.W(2, byteArrayInputStream);
            iArr[i3] = (int) tv.W(2, byteArrayInputStream);
            strArr[i3] = new String(tv.U(iW, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            fi2 fi2Var = fi2VarArr[i4];
            if (!fi2Var.b.equals(strArr[i4])) {
                j2b.h("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            fi2Var.e = i5;
            fi2Var.f2771h = c(byteArrayInputStream, i5);
        }
        return fi2VarArr;
    }

    public static fi2[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, fi2[] fi2VarArr) throws IOException {
        fi2 fi2Var;
        if (byteArrayInputStream.available() == 0) {
            return new fi2[0];
        }
        if (i2 != fi2VarArr.length) {
            j2b.h("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            tv.W(2, byteArrayInputStream);
            String str = new String(tv.U((int) tv.W(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long jW = tv.W(4, byteArrayInputStream);
            int iW = (int) tv.W(2, byteArrayInputStream);
            if (fi2VarArr.length <= 0) {
                fi2Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= fi2VarArr.length) {
                    fi2Var = null;
                    break;
                }
                if (fi2VarArr[i4].b.equals(strSubstring)) {
                    fi2Var = fi2VarArr[i4];
                    break;
                }
                i4++;
            }
            if (fi2Var == null) {
                j2b.h("Missing profile key: ".concat(str));
                return null;
            }
            fi2Var.d = jW;
            int[] iArrC = c(byteArrayInputStream, iW);
            if (Arrays.equals(bArr, jr0.m)) {
                fi2Var.e = iW;
                fi2Var.f2771h = iArrC;
            }
        }
        return fi2VarArr;
    }

    public static fi2[] g(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, jr0.j)) {
            j2b.h("Unsupported version");
            return null;
        }
        int iW = (int) tv.W(1, fileInputStream);
        byte[] bArrV = tv.V(fileInputStream, (int) tv.W(4, fileInputStream), (int) tv.W(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            j2b.h("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrV);
        try {
            fi2[] fi2VarArrH = h(byteArrayInputStream, str, iW);
            byteArrayInputStream.close();
            return fi2VarArrH;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static fi2[] h(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new fi2[0];
        }
        fi2[] fi2VarArr = new fi2[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int iW = (int) tv.W(2, byteArrayInputStream);
            int iW2 = (int) tv.W(2, byteArrayInputStream);
            fi2VarArr[i4] = new fi2(str, new String(tv.U(iW, byteArrayInputStream), StandardCharsets.UTF_8), tv.W(4, byteArrayInputStream), iW2, (int) tv.W(4, byteArrayInputStream), (int) tv.W(4, byteArrayInputStream), new int[iW2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            fi2 fi2Var = fi2VarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = fi2Var.f;
            int i7 = fi2Var.g;
            TreeMap treeMap = fi2Var.f2772i;
            int i8 = iAvailable - i6;
            int iW3 = i3;
            while (byteArrayInputStream.available() > i8) {
                iW3 += (int) tv.W(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(iW3), 1);
                int iW4 = (int) tv.W(2, byteArrayInputStream);
                while (iW4 > 0) {
                    tv.W(2, byteArrayInputStream);
                    int iW5 = (int) tv.W(1, byteArrayInputStream);
                    if (iW5 != 6 && iW5 != 7) {
                        while (iW5 > 0) {
                            tv.W(1, byteArrayInputStream);
                            int i9 = i3;
                            int i10 = i5;
                            for (int iW6 = (int) tv.W(1, byteArrayInputStream); iW6 > 0; iW6--) {
                                tv.W(2, byteArrayInputStream);
                            }
                            iW5--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    iW4--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                j2b.h("Read too much data during profile line parse");
                return null;
            }
            fi2Var.f2771h = c(byteArrayInputStream, fi2Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(tv.U((((i7 * 2) + 7) & (-8)) / 8, byteArrayInputStream));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | numValueOf.intValue()));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return fi2VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, fi2[] fi2VarArr) throws IOException {
        int length;
        byte[] bArr2 = jr0.m;
        byte[] bArr3 = jr0.l;
        byte[] bArr4 = jr0.f3419i;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = jr0.j;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA = a(fi2VarArr, bArr5);
                tv.k0(byteArrayOutputStream, fi2VarArr.length, 1);
                tv.k0(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrI = tv.i(bArrA);
                tv.k0(byteArrayOutputStream, bArrI.length, 4);
                byteArrayOutputStream.write(bArrI);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                tv.k0(byteArrayOutputStream, fi2VarArr.length, 1);
                for (fi2 fi2Var : fi2VarArr) {
                    int size = fi2Var.f2772i.size() * 4;
                    String strB = b(fi2Var.a, fi2Var.b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    tv.l0(byteArrayOutputStream, strB.getBytes(charset).length);
                    tv.l0(byteArrayOutputStream, fi2Var.f2771h.length);
                    tv.k0(byteArrayOutputStream, size, 4);
                    tv.k0(byteArrayOutputStream, fi2Var.c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = fi2Var.f2772i.keySet().iterator();
                    while (it.hasNext()) {
                        tv.l0(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        tv.l0(byteArrayOutputStream, 0);
                    }
                    for (int i3 : fi2Var.f2771h) {
                        tv.l0(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr6 = jr0.k;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrA2 = a(fi2VarArr, bArr6);
                tv.k0(byteArrayOutputStream, fi2VarArr.length, 1);
                tv.k0(byteArrayOutputStream, bArrA2.length, 4);
                byte[] bArrI2 = tv.i(bArrA2);
                tv.k0(byteArrayOutputStream, bArrI2.length, 4);
                byteArrayOutputStream.write(bArrI2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            tv.l0(byteArrayOutputStream, fi2VarArr.length);
            for (fi2 fi2Var2 : fi2VarArr) {
                String str = fi2Var2.a;
                TreeMap treeMap = fi2Var2.f2772i;
                String strB2 = b(str, fi2Var2.b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                tv.l0(byteArrayOutputStream, strB2.getBytes(charset2).length);
                tv.l0(byteArrayOutputStream, treeMap.size());
                tv.l0(byteArrayOutputStream, fi2Var2.f2771h.length);
                tv.k0(byteArrayOutputStream, fi2Var2.c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    tv.l0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : fi2Var2.f2771h) {
                    tv.l0(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            tv.l0(byteArrayOutputStream2, fi2VarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (fi2 fi2Var3 : fi2VarArr) {
                tv.k0(byteArrayOutputStream2, fi2Var3.c, 4);
                tv.k0(byteArrayOutputStream2, fi2Var3.d, 4);
                tv.k0(byteArrayOutputStream2, fi2Var3.g, 4);
                String strB3 = b(fi2Var3.a, fi2Var3.b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                tv.l0(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            b bVar = new b(FileSectionType.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(bVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            for (int i8 = 0; i8 < fi2VarArr.length; i8++) {
                try {
                    fi2 fi2Var4 = fi2VarArr[i8];
                    tv.l0(byteArrayOutputStream3, i8);
                    tv.l0(byteArrayOutputStream3, fi2Var4.e);
                    i7 = i7 + 4 + (fi2Var4.e * i5);
                    int[] iArr = fi2Var4.f2771h;
                    int length3 = iArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < length3) {
                        int i11 = iArr[i9];
                        tv.l0(byteArrayOutputStream3, i11 - i10);
                        i9++;
                        i5 = i5;
                        i10 = i11;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            b bVar2 = new b(FileSectionType.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(bVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < fi2VarArr.length) {
                try {
                    fi2 fi2Var5 = fi2VarArr[i12];
                    Iterator it3 = fi2Var5.f2772i.entrySet().iterator();
                    int iIntValue = i2;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        l(byteArrayOutputStream5, iIntValue, fi2Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            m(byteArrayOutputStream6, fi2Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            tv.l0(byteArrayOutputStream4, i12);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i13 + 6;
                            tv.k0(byteArrayOutputStream4, length4, 4);
                            tv.l0(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i13 = i14 + length4;
                            i12++;
                            i2 = 0;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            b bVar3 = new b(FileSectionType.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList.add(bVar3);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            tv.k0(byteArrayOutputStream, arrayList.size(), 4);
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                b bVar4 = (b) arrayList.get(i15);
                FileSectionType fileSectionType = bVar4.a;
                byte[] bArr7 = bVar4.b;
                tv.k0(byteArrayOutputStream, fileSectionType.getValue(), 4);
                tv.k0(byteArrayOutputStream, size2, 4);
                if (bVar4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrI3 = tv.i(bArr7);
                    arrayList2.add(bArrI3);
                    tv.k0(byteArrayOutputStream, bArrI3.length, 4);
                    tv.k0(byteArrayOutputStream, length5, 4);
                    length = bArrI3.length;
                } else {
                    arrayList2.add(bArr7);
                    tv.k0(byteArrayOutputStream, bArr7.length, 4);
                    tv.k0(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
            }
            for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i16));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, fi2 fi2Var) throws IOException {
        m(byteArrayOutputStream, fi2Var);
        int i2 = fi2Var.g;
        int[] iArr = fi2Var.f2771h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            tv.l0(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : fi2Var.f2772i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, fi2 fi2Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        tv.l0(byteArrayOutputStream, str.getBytes(charset).length);
        tv.l0(byteArrayOutputStream, fi2Var.e);
        tv.k0(byteArrayOutputStream, fi2Var.f, 4);
        tv.k0(byteArrayOutputStream, fi2Var.c, 4);
        tv.k0(byteArrayOutputStream, fi2Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, int i2, fi2 fi2Var) throws IOException {
        int i3 = fi2Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : fi2Var.f2772i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, fi2 fi2Var) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : fi2Var.f2772i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                tv.l0(byteArrayOutputStream, iIntValue - i2);
                tv.l0(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }
}
