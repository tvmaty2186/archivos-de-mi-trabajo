package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class px3 {
    public static final double a = Math.log(10.0d);
    public static final /* synthetic */ int b = 0;

    public static void a(Appendable appendable, int i2, int i3) {
        int iLog;
        if (i2 < 0) {
            appendable.append('-');
            if (i2 == Integer.MIN_VALUE) {
                while (i3 > 10) {
                    appendable.append('0');
                    i3--;
                }
                appendable.append("2147483648");
                return;
            }
            i2 = -i2;
        }
        if (i2 < 10) {
            while (i3 > 1) {
                appendable.append('0');
                i3--;
            }
            appendable.append((char) (i2 + 48));
            return;
        }
        if (i2 < 100) {
            while (i3 > 2) {
                appendable.append('0');
                i3--;
            }
            int i4 = ((i2 + 1) * 13421772) >> 27;
            appendable.append((char) (i4 + 48));
            appendable.append((char) (((i2 - (i4 << 3)) - (i4 << 1)) + 48));
            return;
        }
        if (i2 < 1000) {
            iLog = 3;
        } else {
            iLog = i2 < 10000 ? 4 : ((int) (Math.log(i2) / a)) + 1;
        }
        while (i3 > iLog) {
            appendable.append('0');
            i3--;
        }
        appendable.append(Integer.toString(i2));
    }

    public static void b(Appendable appendable, int i2) throws IOException {
        if (i2 < 0) {
            appendable.append('-');
            if (i2 == Integer.MIN_VALUE) {
                appendable.append("2147483648");
                return;
            }
            i2 = -i2;
        }
        if (i2 < 10) {
            appendable.append((char) (i2 + 48));
        } else {
            if (i2 >= 100) {
                appendable.append(Integer.toString(i2));
                return;
            }
            int i3 = ((i2 + 1) * 13421772) >> 27;
            appendable.append((char) (i3 + 48));
            appendable.append((char) (((i2 - (i3 << 3)) - (i3 << 1)) + 48));
        }
    }

    public static int c(long j) {
        int iLog;
        if (j < 0) {
            if (j == Long.MIN_VALUE) {
                return 20;
            }
            iLog = c(-j);
        } else {
            if (j < 10) {
                return 1;
            }
            if (j < 100) {
                return 2;
            }
            if (j < 1000) {
                return 3;
            }
            if (j < 10000) {
                return 4;
            }
            iLog = (int) (Math.log(j) / a);
        }
        return iLog + 1;
    }

    public static String d(int i2, String str) {
        String strConcat = str.length() <= i2 + 35 ? str : str.substring(0, i2 + 32).concat("...");
        if (i2 <= 0) {
            return ij6.h('\"', "Invalid format: \"", strConcat);
        }
        if (i2 >= str.length()) {
            return yz0.h("Invalid format: \"", strConcat, "\" is too short");
        }
        StringBuilder sbO = js1.o("Invalid format: \"", strConcat, "\" is malformed at \"");
        sbO.append(strConcat.substring(i2));
        sbO.append('\"');
        return sbO.toString();
    }

    public static int e(CharSequence charSequence, int i2) {
        int iCharAt = charSequence.charAt(i2) - '0';
        return (charSequence.charAt(i2 + 1) + ((iCharAt << 3) + (iCharAt << 1))) - 48;
    }
}
