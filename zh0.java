package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class zh0 {
    public static final BitSet a;
    public static final BitSet b;

    static {
        int[] iArr = {61, 59, 44};
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < 3; i2++) {
            bitSet.set(iArr[i2]);
        }
        a = bitSet;
        int[] iArr2 = {59, 44};
        BitSet bitSet2 = new BitSet();
        for (int i3 = 0; i3 < 2; i3++) {
            bitSet2.set(iArr2[i3]);
        }
        b = bitSet2;
    }

    public static wh4[] a(CharArrayBuffer charArrayBuffer, n3 n3Var) {
        su6[] su6VarArr;
        yk7.G(charArrayBuffer, "Char array buffer");
        ArrayList arrayList = new ArrayList();
        while (!n3Var.a()) {
            BasicNameValuePair basicNameValuePairB = b(charArrayBuffer, n3Var);
            if (n3Var.a() || charArrayBuffer.charAt(n3Var.d - 1) == ',') {
                su6VarArr = null;
            } else {
                int i2 = n3Var.d;
                int i3 = n3Var.c;
                int i4 = i2;
                while (i2 < i3 && s62.A(charArrayBuffer.charAt(i2))) {
                    i4++;
                    i2++;
                }
                n3Var.b(i4);
                ArrayList arrayList2 = new ArrayList();
                while (!n3Var.a()) {
                    arrayList2.add(b(charArrayBuffer, n3Var));
                    if (charArrayBuffer.charAt(n3Var.d - 1) == ',') {
                        break;
                    }
                }
                su6VarArr = (su6[]) arrayList2.toArray(new su6[arrayList2.size()]);
            }
            yh0 yh0Var = new yh0(basicNameValuePairB.getName(), basicNameValuePairB.getValue(), su6VarArr);
            if (!yh0Var.a.isEmpty() || yh0Var.b != null) {
                arrayList.add(yh0Var);
            }
        }
        return (wh4[]) arrayList.toArray(new wh4[arrayList.size()]);
    }

    public static BasicNameValuePair b(CharArrayBuffer charArrayBuffer, n3 n3Var) {
        char cCharAt;
        BitSet bitSet;
        BitSet bitSet2;
        yk7.G(charArrayBuffer, "Char array buffer");
        int i2 = n3Var.c;
        StringBuilder sb = new StringBuilder();
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (!n3Var.a()) {
                    char cCharAt2 = charArrayBuffer.charAt(n3Var.d);
                    bitSet2 = a;
                    if (bitSet2 != null && bitSet2.get(cCharAt2)) {
                        break loop0;
                    }
                    if (s62.A(cCharAt2)) {
                        int i3 = n3Var.d;
                        int i4 = i3;
                        while (i3 < i2 && s62.A(charArrayBuffer.charAt(i3))) {
                            i4++;
                            i3++;
                        }
                        n3Var.b(i4);
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
            if (z && sb.length() > 0) {
                sb.append(' ');
            }
            int i5 = n3Var.d;
            int i6 = i5;
            while (i5 < i2) {
                char cCharAt3 = charArrayBuffer.charAt(i5);
                if ((bitSet2 != null && bitSet2.get(cCharAt3)) || s62.A(cCharAt3)) {
                    break;
                }
                i6++;
                sb.append(cCharAt3);
                i5++;
            }
            n3Var.b(i6);
        }
        String string = sb.toString();
        if (n3Var.a()) {
            return new BasicNameValuePair(string, null);
        }
        char cCharAt4 = charArrayBuffer.charAt(n3Var.d);
        n3Var.b(n3Var.d + 1);
        if (cCharAt4 != '=') {
            return new BasicNameValuePair(string, null);
        }
        StringBuilder sb2 = new StringBuilder();
        loop2: while (true) {
            boolean z2 = false;
            while (true) {
                if (!n3Var.a()) {
                    cCharAt = charArrayBuffer.charAt(n3Var.d);
                    bitSet = b;
                    if (bitSet != null && bitSet.get(cCharAt)) {
                        break loop2;
                    }
                    if (s62.A(cCharAt)) {
                        int i7 = n3Var.d;
                        int i8 = i7;
                        while (i7 < i2 && s62.A(charArrayBuffer.charAt(i7))) {
                            i8++;
                            i7++;
                        }
                        n3Var.b(i8);
                        z2 = true;
                    }
                } else {
                    break loop2;
                }
            }
            if (cCharAt == '\"') {
                if (z2 && sb2.length() > 0) {
                    sb2.append(' ');
                }
                if (!n3Var.a()) {
                    int i9 = n3Var.d;
                    if (charArrayBuffer.charAt(i9) == '\"') {
                        int i10 = i9 + 1;
                        boolean z3 = false;
                        int i11 = i10;
                        while (i10 < i2) {
                            char cCharAt5 = charArrayBuffer.charAt(i10);
                            if (z3) {
                                if (cCharAt5 != '\"' && cCharAt5 != '\\') {
                                    sb2.append('\\');
                                }
                                sb2.append(cCharAt5);
                                z3 = false;
                            } else {
                                if (cCharAt5 == '\"') {
                                    i11++;
                                    break;
                                }
                                if (cCharAt5 == '\\') {
                                    z3 = true;
                                } else if (cCharAt5 != '\r' && cCharAt5 != '\n') {
                                    sb2.append(cCharAt5);
                                }
                            }
                            i10++;
                            i11++;
                        }
                        n3Var.b(i11);
                    }
                }
            } else {
                if (z2 && sb2.length() > 0) {
                    sb2.append(' ');
                }
                int i12 = n3Var.d;
                int i13 = i12;
                while (i12 < i2) {
                    char cCharAt6 = charArrayBuffer.charAt(i12);
                    if ((bitSet != null && bitSet.get(cCharAt6)) || s62.A(cCharAt6) || cCharAt6 == '\"') {
                        break;
                    }
                    i13++;
                    sb2.append(cCharAt6);
                    i12++;
                }
                n3Var.b(i13);
            }
        }
        String string2 = sb2.toString();
        if (!n3Var.a()) {
            n3Var.b(n3Var.d + 1);
        }
        return new BasicNameValuePair(string, string2);
    }
}
