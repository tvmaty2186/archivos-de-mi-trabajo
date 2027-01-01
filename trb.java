package defpackage;

import io.bidmachine.media3.common.ParserException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class trb {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(gl7 gl7Var) {
        gl7Var.getClass();
        String strH = gl7Var.h(StandardCharsets.UTF_8);
        return strH != null && strH.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        int i2 = jya.a;
        String[] strArrSplit = str.split("\\.", 2);
        long j = 0;
        for (String str2 : strArrSplit[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrSplit.length == 2) {
            String strTrim = strArrSplit[1].trim();
            if (strTrim.length() != 3) {
                zg0.p("Expected 3 decimal places, got: ".concat(strTrim));
                return 0L;
            }
            j2 += Long.parseLong(strTrim);
        }
        return j2 * 1000;
    }

    public static void d(gl7 gl7Var) {
        int i2 = gl7Var.b;
        if (a(gl7Var)) {
            return;
        }
        gl7Var.F(i2);
        throw ParserException.createForMalformedContainer("Expected WEBVTT. Got " + gl7Var.h(StandardCharsets.UTF_8), null);
    }
}
