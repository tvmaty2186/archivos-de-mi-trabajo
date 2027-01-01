package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class nz0 implements oz0 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ nz0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.oz0
    public final void a(Throwable th) {
        switch (this.a) {
            case 0:
                ((Function1) this.b).invoke(th);
                break;
            default:
                ((dx2) this.b).dispose();
                break;
        }
    }

    public final String toString() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((Function1) obj).getClass().getSimpleName() + '@' + r32.p(this) + ']';
            default:
                return "DisposeOnCancel[" + ((dx2) obj) + ']';
        }
    }
}
