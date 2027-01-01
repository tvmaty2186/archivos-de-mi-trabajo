package defpackage;

import java.util.ArrayList;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yh4 {
    public final ArrayList a = new ArrayList(20);

    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        abc.p(str);
        abc.s(str2, str);
        c(str, str2);
    }

    public final void b(String str) {
        str.getClass();
        int iS = StringsKt.S(str, ':', 1, 4);
        if (iS != -1) {
            c(str.substring(0, iS), str.substring(iS + 1));
        } else if (str.charAt(0) == ':') {
            c("", str.substring(1));
        } else {
            c("", str);
        }
    }

    public final void c(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(StringsKt.x0(str2).toString());
    }

    public final void d(String str, String str2) {
        str.getClass();
        if (str.length() <= 0) {
            zg0.p("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                gha.i(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
        c(str, str2);
    }

    public final zh4 e() {
        return new zh4((String[]) this.a.toArray(new String[0]));
    }

    public final String f(String str) {
        str.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 2;
        int iT = ki1.t(size, 0, -2);
        if (iT > size) {
            return null;
        }
        while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
            if (size == iT) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    public final void g(String str) {
        str.getClass();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i2))) {
                arrayList.remove(i2);
                arrayList.remove(i2);
                i2 -= 2;
            }
            i2 += 2;
        }
    }
}
