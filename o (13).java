package io.adjoe.protection;

import android.util.Base64;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class o {
    private String a;
    private String b;
    private long c;

    public o(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final String a() throws NoSuchAlgorithmException {
        Locale locale = Locale.ENGLISH;
        return Base64.encodeToString(h.a(this.a + this.b + this.c), 10);
    }

    public final long b() {
        return this.c;
    }
}
