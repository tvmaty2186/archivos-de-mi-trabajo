package io.bidmachine.analytics.internal.t;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g {
    private final int a;
    private final StringBuffer b;
    private Long c;

    public g(int i2, int i3) {
        this.a = i3;
        this.b = new StringBuffer(i2);
    }

    public final void a(String str) throws IOException {
        if (str.length() + this.b.length() < this.a) {
            this.b.append((CharSequence) str).append('\n');
            this.c = Long.valueOf(System.currentTimeMillis());
        }
    }

    public String toString() {
        return this.b.toString();
    }

    public final Long a() {
        return this.c;
    }
}
