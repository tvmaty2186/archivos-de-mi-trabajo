package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fx3 implements Comparable {
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    public fx3(int i2, int i3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i2;
        this.b = i3;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fx3 fx3Var = (fx3) obj;
        fx3Var.getClass();
        int i2 = this.a - fx3Var.a;
        return i2 == 0 ? this.b - fx3Var.b : i2;
    }
}
