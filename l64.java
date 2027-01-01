package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l64 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i2 = jya.a;
            int i3 = Integer.parseInt(strGroup, 16);
            int i4 = Integer.parseInt(matcher.group(2), 16);
            if (i3 <= 0 && i4 <= 0) {
                return false;
            }
            this.a = i3;
            this.b = i4;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(uj6 uj6Var) {
        int i2 = 0;
        while (true) {
            tj6[] tj6VarArr = uj6Var.a;
            if (i2 >= tj6VarArr.length) {
                return;
            }
            tj6 tj6Var = tj6VarArr[i2];
            if (tj6Var instanceof ph1) {
                ph1 ph1Var = (ph1) tj6Var;
                if ("iTunSMPB".equals(ph1Var.c) && a(ph1Var.d)) {
                    return;
                }
            } else if (tj6Var instanceof m45) {
                m45 m45Var = (m45) tj6Var;
                if ("com.apple.iTunes".equals(m45Var.b) && "iTunSMPB".equals(m45Var.c) && a(m45Var.d)) {
                    return;
                }
            } else {
                continue;
            }
            i2++;
        }
    }
}
