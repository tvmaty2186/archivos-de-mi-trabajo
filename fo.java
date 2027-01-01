package defpackage;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fo implements av9 {
    public final ah6 a;
    public final ParcelableSnapshotMutableState b;
    public lo c;
    public long d;
    public long e;
    public boolean f;

    public fo(ah6 ah6Var, Object obj, lo loVar, long j, long j2, boolean z) {
        ah6Var.getClass();
        this.a = ah6Var;
        this.b = e.f(obj, ck6.e);
        this.c = loVar != null ? sa2.j(loVar) : sa2.K((lo) ((Function1) ah6Var.b).invoke(obj));
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    @Override // defpackage.av9
    public final Object getValue() {
        return this.b.getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(this.b.getValue());
        sb.append(", velocity=");
        sb.append(((Function1) this.a.c).invoke(this.c));
        sb.append(", isRunning=");
        sb.append(this.f);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.d);
        sb.append(", finishedTimeNanos=");
        return js1.j(sb, this.e, ')');
    }
}
