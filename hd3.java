package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hd3 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ eb0 c;

    public /* synthetic */ hd3(int i2, eb0 eb0Var, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = eb0Var;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        eb0 eb0Var = this.c;
        int i3 = this.b;
        switch (i2) {
            case 0:
                return "Sending error event to server - " + i3 + ", error - " + eb0Var;
            default:
                int i4 = eb0Var.a;
                String str = eb0Var.b;
                StringBuilder sbM = jl5.m(i3, i4, "Dispatching error event to server - (", "-", ") - ");
                sbM.append(str);
                return sbM.toString();
        }
    }
}
