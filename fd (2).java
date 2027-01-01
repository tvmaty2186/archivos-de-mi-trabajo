package io.adjoe.core.net;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fd {
    public final int a;
    public final String b;
    public final x5 c;

    public fd(int i2, String str, x5 x5Var) {
        this.a = i2;
        this.b = str;
        this.c = x5Var;
    }

    public final boolean a() {
        int i2 = this.a;
        return i2 >= 200 && i2 < 300;
    }

    public final String toString() {
        return "Result{code=" + this.a + ", response='" + this.b + "', errorResponse=" + this.c + ", headers=null}";
    }
}
