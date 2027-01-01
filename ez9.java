package defpackage;

import kotlin.text.StringsKt;
import kotlin.text.h;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class ez9 extends h {
    public static String H(int i2, String str) {
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length() - i2;
        if (length < 0) {
            length = 0;
        }
        return K(length, str);
    }

    public static char I(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(StringsKt.R(charSequence));
        }
        qh1.d("Char sequence is empty.");
        return (char) 0;
    }

    public static StringBuilder J(CharSequence charSequence) {
        charSequence.getClass();
        return new StringBuilder(charSequence).reverse();
    }

    public static String K(int i2, String str) {
        str.getClass();
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        return str.substring(0, i2);
    }

    public static String L(String str) {
        int length = str.length();
        return str.substring(length - (4 > length ? length : 4));
    }
}
