package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cca {
    public final CoroutineContext a;
    public final Object[] b;
    public final sba[] c;
    public int d;

    public cca(int i2, CoroutineContext coroutineContext) {
        this.a = coroutineContext;
        this.b = new Object[i2];
        this.c = new sba[i2];
    }

    public final void a(CoroutineContext coroutineContext) {
        sba[] sbaVarArr = this.c;
        int length = sbaVarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            sba sbaVar = sbaVarArr[length];
            sbaVar.getClass();
            ((wba) sbaVar).a(this.b[length]);
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }
}
