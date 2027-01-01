package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class vw5 extends xab {
    public static final uw5 d = new uw5();
    public final gr9 b = new gr9();
    public boolean c = false;

    @Override // defpackage.xab
    public final void d() {
        gr9 gr9Var = this.b;
        int iE = gr9Var.e();
        for (int i2 = 0; i2 < iE; i2++) {
            sw5 sw5Var = (sw5) gr9Var.f(i2);
            x8c x8cVar = sw5Var.a;
            x8cVar.a();
            x8cVar.d = true;
            tw5 tw5Var = sw5Var.c;
            if (tw5Var != null) {
                sw5Var.removeObserver(tw5Var);
            }
            sw5 sw5Var2 = x8cVar.a;
            if (sw5Var2 == null) {
                j2b.h("No listener register");
                return;
            }
            if (sw5Var2 != sw5Var) {
                zg0.p("Attempting to unregister the wrong listener");
                return;
            }
            x8cVar.a = null;
            if (tw5Var != null) {
                boolean z = tw5Var.b;
            }
            x8cVar.e = true;
            x8cVar.c = false;
            x8cVar.d = false;
            x8cVar.f = false;
        }
        int i3 = gr9Var.d;
        Object[] objArr = gr9Var.c;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        gr9Var.d = 0;
        gr9Var.a = false;
    }
}
