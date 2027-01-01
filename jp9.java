package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jp9 extends lv9 {
    public dp7 c;
    public int d;

    public jp9(dp7 dp7Var) {
        this.c = dp7Var;
    }

    @Override // defpackage.lv9
    public final void a(lv9 lv9Var) {
        lv9Var.getClass();
        jp9 jp9Var = (jp9) lv9Var;
        synchronized (hw6.d) {
            this.c = jp9Var.c;
            this.d = jp9Var.d;
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.lv9
    public final lv9 b() {
        return new jp9(this.c);
    }
}
