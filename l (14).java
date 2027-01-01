package io.adjoe.protection.core;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l extends Exception {
    public final int a;
    public String b;

    public l(String str, @Nullable String str2, int i2) {
        super("Http Error");
        this.a = i2;
        this.b = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "HttpStatusException{code=" + this.a + ", errorBody='" + this.b + "'}'" + super.toString();
    }

    public l(String str, int i2) {
        super(str);
        this.a = i2;
    }

    public l(Throwable th) {
        super("HTTP request failed", th);
        this.a = 702;
    }
}
