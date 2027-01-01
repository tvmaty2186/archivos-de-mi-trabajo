package io.adjoe.core.net;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d1 extends RuntimeException {
    public final int a;

    public d1(String str, int i2) {
        super(str);
        this.a = i2;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return "statusCode:" + this.a + ", message: " + getMessage();
    }

    public d1(int i2, String str, Throwable th) {
        super(str, th);
        this.a = i2;
    }

    public d1(int i2, Exception exc) {
        super(exc);
        this.a = i2;
    }
}
