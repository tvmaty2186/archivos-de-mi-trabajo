package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xba {
    public static final ThreadLocal a = new ThreadLocal();

    public static pc3 a() {
        ThreadLocal threadLocal = a;
        pc3 pc3Var = (pc3) threadLocal.get();
        if (pc3Var != null) {
            return pc3Var;
        }
        go0 go0Var = new go0(Thread.currentThread());
        threadLocal.set(go0Var);
        return go0Var;
    }
}
