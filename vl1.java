package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vl1 implements pb9 {
    public final pb9 a;
    public final ImmutableList b;

    public vl1(pb9 pb9Var, List list) {
        this.a = pb9Var;
        this.b = ImmutableList.copyOf((Collection) list);
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        return this.a.getBufferedPositionUs();
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        return this.a.getNextLoadPositionUs();
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        return this.a.i(zw5Var);
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }
}
