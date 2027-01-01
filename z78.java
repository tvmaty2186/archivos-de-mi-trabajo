package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z78 implements y78, zr6 {
    public final CoroutineContext a;
    public final /* synthetic */ zr6 b;

    public z78(zr6 zr6Var, CoroutineContext coroutineContext) {
        this.a = coroutineContext;
        this.b = zr6Var;
    }

    @Override // defpackage.ws1
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    @Override // defpackage.av9
    public final Object getValue() {
        return this.b.getValue();
    }

    @Override // defpackage.zr6
    public final void setValue(Object obj) {
        this.b.setValue(obj);
    }
}
