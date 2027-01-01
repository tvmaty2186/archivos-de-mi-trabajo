package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class crb {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final gl7 a = new gl7();
    public final StringBuilder b = new StringBuilder();

    public static String a(gl7 gl7Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i2 = gl7Var.b;
        int i3 = gl7Var.c;
        while (i2 < i3 && !z) {
            char c2 = (char) gl7Var.a[i2];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i2++;
                sb.append(c2);
            }
        }
        gl7Var.G(i2 - gl7Var.b);
        return sb.toString();
    }

    public static String b(gl7 gl7Var, StringBuilder sb) {
        c(gl7Var);
        if (gl7Var.a() == 0) {
            return null;
        }
        String strA = a(gl7Var, sb);
        if (!"".equals(strA)) {
            return strA;
        }
        return "" + ((char) gl7Var.t());
    }

    public static void c(gl7 gl7Var) {
        while (true) {
            boolean z = true;
            while (true) {
                if (gl7Var.a() <= 0 || !z) {
                    return;
                }
                int i2 = gl7Var.b;
                byte[] bArr = gl7Var.a;
                byte b = bArr[i2];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    gl7Var.G(1);
                    break;
                }
                int i3 = gl7Var.c;
                int i4 = i2 + 2;
                if (i4 <= i3) {
                    int i5 = i2 + 1;
                    if (b == 47 && bArr[i5] == 42) {
                        while (true) {
                            int i6 = i4 + 1;
                            if (i6 >= i3) {
                                break;
                            }
                            if (((char) bArr[i4]) == '*' && ((char) bArr[i6]) == '/') {
                                i4 += 2;
                                i3 = i4;
                            } else {
                                i4 = i6;
                            }
                        }
                        gl7Var.G(i3 - gl7Var.b);
                        break;
                    }
                }
                z = false;
            }
        }
    }
}
