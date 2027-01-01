package defpackage;

import androidx.compose.animation.core.e;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hl implements ax2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hl(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ax2
    public final void dispose() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((ex2) obj).a.invoke();
                break;
            case 1:
                ((rl7) obj).i0();
                break;
            case 2:
                ((gb0) obj).e();
                break;
            case 3:
                e eVar = (e) obj;
                eVar.f.setValue(Long.MIN_VALUE);
                Object value = eVar.c.getValue();
                ee6 ee6Var = eVar.a;
                ((ParcelableSnapshotMutableState) ee6Var.b).setValue(value);
                eVar.e.setValue(0L);
                ((ParcelableSnapshotMutableState) ee6Var.c).setValue(Boolean.FALSE);
                break;
            default:
                ((xl1) obj).dispose();
                break;
        }
    }
}
