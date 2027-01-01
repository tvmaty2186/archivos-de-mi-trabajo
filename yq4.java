package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yq4 {
    public static final yq4 c = new yq4(1, "No internet connection");
    public final int a;
    public final String b;

    public yq4(int i2, String str) {
        this.a = i2;
        this.b = str;
    }

    public static yq4 a(String str) {
        return new yq4(0, str);
    }

    public static yq4 b(String str, Throwable th) {
        try {
            StringBuilder sb = new StringBuilder(str);
            sb.append(" - ");
            sb.append(th.getClass().getName());
            String message = th.getMessage();
            if (!TextUtils.isEmpty(message)) {
                sb.append(": ");
                sb.append(message);
            }
            return a(sb.toString());
        } catch (Throwable unused) {
            return a(str);
        }
    }

    public final String toString() {
        return jl5.f(this.a, "(", ") ", this.b);
    }
}
