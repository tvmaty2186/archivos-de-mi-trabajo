package io.adjoe.core.net;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x5 extends Exception {
    public final int a;
    public final String b;

    public x5(String str, int i2, int i3) {
        super("Http Error");
        this.a = i2;
        this.b = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "HttpStatusException{code=" + this.a + ", errorBody='" + this.b + "'}'" + super.toString();
    }

    public x5(String str, int i2) {
        super(str);
        this.a = i2;
    }

    public x5(q8 q8Var) {
        super(q8Var);
        this.a = -998;
    }

    public x5(String str, Exception exc, int i2) {
        super(str, exc);
        this.a = i2;
    }
}
