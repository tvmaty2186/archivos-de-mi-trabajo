package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class un7 {
    public static final Pattern b = Pattern.compile("-----BEGIN ([A-Z ]+)-----");
    public static final Pattern c = Pattern.compile("-----END ([A-Z ]+)-----");
    public BufferedReader a;

    public final ph6 a() throws IOException {
        StringBuilder sb = null;
        String str = null;
        while (true) {
            String line = this.a.readLine();
            if (line == null) {
                mq5.k(str == null, "missing end tag (%s)", str);
                return null;
            }
            if (sb == null) {
                Matcher matcher = b.matcher(line);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    if (strGroup.equals("PRIVATE KEY")) {
                        sb = new StringBuilder();
                        str = strGroup;
                    }
                }
            } else {
                Matcher matcher2 = c.matcher(line);
                if (matcher2.matches()) {
                    String strGroup2 = matcher2.group(1);
                    mq5.k(strGroup2.equals(str), "end tag (%s) doesn't match begin tag (%s)", strGroup2, str);
                    return new ph6(str, d12.q(sb.toString()));
                }
                sb.append(line);
            }
        }
    }
}
