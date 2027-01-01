package defpackage;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ip9 extends lv9 {
    public a c;
    public int d;
    public int e;

    public ip9(a aVar) {
        this.c = aVar;
    }

    @Override // defpackage.lv9
    public final void a(lv9 lv9Var) {
        synchronized (te6.d) {
            lv9Var.getClass();
            this.c = ((ip9) lv9Var).c;
            this.d = ((ip9) lv9Var).d;
            this.e = ((ip9) lv9Var).e;
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.lv9
    public final lv9 b() {
        return new ip9(this.c);
    }
}
