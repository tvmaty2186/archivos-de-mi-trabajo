package defpackage;

import kotlin.Unit;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qc3 extends sc3 {
    public final zz0 c;
    public final /* synthetic */ uc3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc3(uc3 uc3Var, long j, zz0 zz0Var) {
        super(j);
        this.d = uc3Var;
        this.c = zz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws DispatchException {
        this.c.H(this.d, Unit.a);
    }

    @Override // defpackage.sc3
    public final String toString() {
        return super.toString() + this.c;
    }
}
