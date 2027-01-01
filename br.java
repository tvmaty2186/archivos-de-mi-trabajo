package defpackage;

import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class br {
    public static final Regex c = new Regex("[0-9a-f]{16}");
    public static final Regex d = new Regex("[A-Za-z0-9_-]{43}");
    public final String a;
    public final String b;

    public br(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        if (!c.matches(str)) {
            zg0.p("APM Key ID must be 16 lowercase hexadecimal characters");
            throw null;
        }
        if (d.matches(str2)) {
            return;
        }
        zg0.p("APM Secret must be 43 unpadded Base64URL characters");
        throw null;
    }
}
