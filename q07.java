package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q07 {
    public volatile p07 a;
    public boolean b;

    public final n07 a(boolean z, ib ibVar, ib ibVar2) throws Exception {
        Exception exc;
        n07 n07Var;
        p07 p07Var;
        p07 p07Var2 = this.a;
        n07 n07Var2 = p07Var2 != null ? p07Var2.a : null;
        if (n07Var2 != null) {
            return n07Var2;
        }
        if (!z) {
            return (n07) ibVar2.invoke();
        }
        if (!this.b) {
            this.b = true;
            try {
                p07Var = new p07((n07) ibVar.invoke(), null);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                p07Var = new p07(null, e2);
            }
            this.a = p07Var;
        }
        p07 p07Var3 = this.a;
        if (p07Var3 != null && (n07Var = p07Var3.a) != null) {
            return n07Var;
        }
        if (p07Var3 == null || (exc = p07Var3.b) == null) {
            throw new IllegalStateException("网络状态初始化尚未完成");
        }
        throw exc;
    }
}
