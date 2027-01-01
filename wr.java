package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wr {
    public static final wr a = new wr();
    public static volatile vr b = new vr(null, null, null, null, null, null, null);
    public static final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    public static String a(String str, String str2) {
        str2.getClass();
        if (str == null) {
            str = "";
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            char cCharAt = str.charAt(!z ? i2 : length);
            boolean z2 = CharsKt.b(cCharAt) || cCharAt == 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        String string = str.subSequence(i2, length + 1).toString();
        int length2 = string.length();
        if (1 > length2 || length2 >= 65) {
            string = null;
            break;
        }
        for (int i3 = 0; i3 < string.length(); i3++) {
            char cCharAt2 = string.charAt(i3);
            if (('A' > cCharAt2 || cCharAt2 >= '[') && (('a' > cCharAt2 || cCharAt2 >= '{') && !(('0' <= cCharAt2 && cCharAt2 < ':') || cCharAt2 == '.' || cCharAt2 == '_' || cCharAt2 == '-'))) {
                string = null;
                break;
            }
        }
        return string == null ? str2 : string;
    }
}
