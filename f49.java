package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f49 implements Executor {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ f49(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((Executor) obj).execute(new e49(runnable, 0));
                break;
            default:
                ((vub) obj).c.post(runnable);
                break;
        }
    }
}
