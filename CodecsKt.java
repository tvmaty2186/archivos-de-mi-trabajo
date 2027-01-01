package io.ktor.http;

import defpackage.at0;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.dg9;
import defpackage.jl5;
import defpackage.lf0;
import defpackage.oz;
import defpackage.r51;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CodecsKt {
    public static final Set a;
    public static final Set b;
    public static final ArrayList c;
    public static final Set d;
    public static final ArrayList e;

    static {
        ArrayList arrayListB0 = CollectionsKt.b0(new r51('0', '9'), CollectionsKt.a0(new r51('a', 'z'), new r51('A', 'Z')));
        ArrayList arrayList = new ArrayList(dd1.o(arrayListB0, 10));
        int size = arrayListB0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListB0.get(i2);
            i2++;
            arrayList.add(Byte.valueOf((byte) ((Character) obj).charValue()));
        }
        a = CollectionsKt.t0(arrayList);
        b = CollectionsKt.t0(CollectionsKt.b0(new r51('0', '9'), CollectionsKt.a0(new r51('a', 'z'), new r51('A', 'Z'))));
        CollectionsKt.t0(CollectionsKt.b0(new r51('0', '9'), CollectionsKt.a0(new r51('a', 'f'), new r51('A', 'F'))));
        Set setQ = oz.Q(new Character[]{':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', '=', '-', '.', '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(dd1.o(setQ, 10));
        Iterator it = setQ.iterator();
        while (it.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        c = arrayList2;
        d = oz.Q(new Character[]{':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', '=', '-', '.', '_', '~'});
        dg9.e(b, oz.Q(new Character[]{'!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'}));
        List listI = cd1.i('-', '.', '_', '~');
        ArrayList arrayList3 = new ArrayList(dd1.o(listI, 10));
        Iterator it2 = listI.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        e = arrayList3;
    }

    public static final int a(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        if ('a' > c2 || c2 >= 'g') {
            return -1;
        }
        return c2 - 'W';
    }

    public static final String b(int i2, int i3, String str, boolean z) throws URLDecodeException {
        int i4 = i2;
        while (i4 < i3) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '%' || (z && cCharAt == '+')) {
                int i5 = i3 - i2;
                if (i5 > 255) {
                    i5 /= 3;
                }
                StringBuilder sb = new StringBuilder(i5);
                if (i4 > i2) {
                    sb.append((CharSequence) str, i2, i4);
                }
                byte[] bArr = null;
                while (i4 < i3) {
                    char cCharAt2 = str.charAt(i4);
                    if (z && cCharAt2 == '+') {
                        sb.append(' ');
                    } else if (cCharAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[(i3 - i4) / 3];
                        }
                        int i6 = 0;
                        while (i4 < i3 && str.charAt(i4) == '%') {
                            int i7 = i4 + 2;
                            if (i7 >= i3) {
                                StringBuilder sb2 = new StringBuilder("Incomplete trailing HEX escape: ");
                                sb2.append(str.subSequence(i4, str.length()).toString());
                                sb2.append(", in ");
                                sb2.append((Object) str);
                                throw new URLDecodeException(jl5.j(sb2, " at ", i4));
                            }
                            int i8 = i4 + 1;
                            int iA = a(str.charAt(i8));
                            int iA2 = a(str.charAt(i7));
                            if (iA == -1 || iA2 == -1) {
                                throw new URLDecodeException("Wrong HEX escape: %" + str.charAt(i8) + str.charAt(i7) + ", in " + ((Object) str) + ", at " + i4);
                            }
                            bArr[i6] = (byte) ((iA * 16) + iA2);
                            i4 += 3;
                            i6++;
                        }
                        sb.append(d.m(i6, bArr));
                    } else {
                        sb.append(cCharAt2);
                    }
                    i4++;
                }
                return sb.toString();
            }
            i4++;
        }
        return (i2 == 0 && i3 == str.length()) ? str.toString() : str.substring(i2, i3);
    }

    public static String c(String str) {
        int length = str.length();
        Charset charset = Charsets.UTF_8;
        str.getClass();
        charset.getClass();
        return b(0, length, str, false);
    }

    public static String d(int i2, int i3, int i4, String str) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        boolean z = (i4 & 4) == 0;
        Charset charset = Charsets.UTF_8;
        str.getClass();
        charset.getClass();
        return b(i2, i3, str, z);
    }

    public static final String e(String str, boolean z) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        charsetEncoderNewEncoder.getClass();
        int length = str.length();
        at0 at0Var = new at0();
        EncodingKt.b(charsetEncoderNewEncoder, at0Var, str, 0, length);
        f(at0Var, new lf0(sb, z, 2));
        return sb.toString();
    }

    public static final void f(at0 at0Var, Function1 function1) {
        while (!at0Var.exhausted()) {
            while (!at0Var.exhausted()) {
                function1.invoke(Byte.valueOf(at0Var.readByte()));
            }
        }
    }

    public static final String g(byte b2) {
        int i2 = (b2 & 255) >> 4;
        int i3 = b2 & 15;
        return new String(new char[]{'%', (char) ((i2 < 0 || i2 >= 10) ? ((char) (i2 + 65)) - '\n' : i2 + 48), (char) ((i3 < 0 || i3 >= 10) ? ((char) (i3 + 65)) - '\n' : i3 + 48)});
    }
}
