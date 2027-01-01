package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class o1b {
    public static final Regex a = new Regex("(0|[1-9][0-9]*)\\.(0|[1-9][0-9]*)\\.(0|[1-9][0-9]*)");

    public static int a(String str, String str2) {
        str.getClass();
        str2.getClass();
        Regex regex = a;
        if (!regex.matches(str)) {
            gha.i("Non-canonical version: ".concat(str));
            return 0;
        }
        if (!regex.matches(str2)) {
            gha.i("Non-canonical version: ".concat(str2));
            return 0;
        }
        List listD0 = StringsKt.d0(str, new char[]{'.'}, 6);
        List listD1 = StringsKt.d0(str2, new char[]{'.'}, 6);
        for (int i2 = 0; i2 < 3; i2++) {
            String str3 = (String) listD0.get(i2);
            String str4 = (String) listD1.get(i2);
            if (str3.length() != str4.length()) {
                return Intrinsics.c(str3.length(), str4.length());
            }
            int iCompareTo = str3.compareTo(str4);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }
}
