package io.adjoe.core.net;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class p5 {
    public static final boolean a(Throwable th, Class cls) {
        cls.getClass();
        if (th != null) {
            return cls.isInstance(th) || a(th.getCause(), cls);
        }
        return false;
    }
}
