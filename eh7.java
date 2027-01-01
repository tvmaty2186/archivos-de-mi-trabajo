package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class eh7 {
    public static final kl4 e = new kl4(14);
    public final Object a;
    public final dh7 b;
    public final String c;
    public volatile byte[] d;

    public eh7(String str, Object obj, dh7 dh7Var) {
        if (TextUtils.isEmpty(str)) {
            zg0.p("Must not be null or empty");
            throw null;
        }
        this.c = str;
        this.a = obj;
        this.b = dh7Var;
    }

    public static eh7 a(Object obj, String str) {
        return new eh7(str, obj, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eh7) {
            return this.c.equals(((eh7) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return dv9.l(new StringBuilder("Option{key='"), this.c, "'}");
    }
}
