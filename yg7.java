package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yg7 {
    public final int a;
    public final int b;

    public /* synthetic */ yg7(int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public abstract void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar);

    public String b(int i2) {
        return ij6.o("IntParameter(", i2, ')');
    }

    public String c(int i2) {
        return ij6.o("ObjectParameter(", i2, ')');
    }

    public final String toString() {
        String simpleName = wq8.a(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public yg7(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }
}
