package defpackage;

import androidx.compose.ui.focus.b;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.focus.g;
import androidx.compose.ui.node.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vt3 implements dm6 {
    public final /* synthetic */ int a;

    public /* synthetic */ vt3(int i2) {
        this.a = i2;
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        switch (this.a) {
            case 0:
                return f.a;
            case 1:
                return b.a;
            case 2:
                return g.a;
            default:
                return e.U;
        }
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            default:
                throw new IllegalStateException("Sentinel ModifierLocal shouldn't be read");
        }
    }
}
