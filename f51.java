package defpackage;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class f51 {
    public static final wn7 a = new wn7("-_.*", true);
    public static final wn7 b;
    public static final wn7 c;
    public static final wn7 d;

    static {
        new wn7("-_.*", false);
        b = new wn7("-_.!~*'()@:$&,;=+", false);
        new wn7("-_.!~*'()@:$&,;=+/?", false);
        c = new wn7("-_.!~*'():$&,;=", false);
        d = new wn7("-_.!~*'()@:$,;/?:", false);
    }

    public static String a(String str) {
        try {
            return URLDecoder.decode(str, StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException e) {
            kd4.k(e);
            return null;
        }
    }
}
