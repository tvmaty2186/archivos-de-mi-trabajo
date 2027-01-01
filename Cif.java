package io.adjoe.core.net;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.nio.charset.Charset;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.adjoe.core.net.if, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Cif {
    public static final Charset a = Charset.forName(C.UTF8_NAME);
    public static final Pattern b = Pattern.compile("(?:[A-Za-z][A-Za-z\\d_]*\\.)+[A-Za-z][A-Za-z\\d_]*$");
    public static final Pattern c = Pattern.compile("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");
    public static final LogTag d = f7.a;

    public static String a() {
        return "r".toUpperCase() + "elease";
    }

    public static boolean b(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return b.matcher(str).matches();
    }

    public static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return c.matcher(str).matches();
    }

    public static boolean d(String str) {
        if (str == null || str.length() < 36) {
            return true;
        }
        try {
            return UUID.fromString(str).equals(new UUID(0L, 0L));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Couldn't format GAID/uuid"), new LogTag[]{d}, e);
            return false;
        }
    }

    public static boolean a(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean a(String... strArr) {
        for (String str : strArr) {
            if (a(str)) {
                return true;
            }
        }
        return false;
    }
}
