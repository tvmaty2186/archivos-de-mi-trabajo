package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ft0 {
    public static final u41 a = new u41(-1, null, null, 0);
    public static final int b = xz8.P(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = xz8.P(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final ra2 d = new ra2("BUFFERED");
    public static final ra2 e = new ra2("SHOULD_BUFFER");
    public static final ra2 f = new ra2("S_RESUMING_BY_RCV");
    public static final ra2 g = new ra2("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ra2 f2796h = new ra2("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ra2 f2797i = new ra2("DONE_RCV");
    public static final ra2 j = new ra2("INTERRUPTED_SEND");
    public static final ra2 k = new ra2("INTERRUPTED_RCV");
    public static final ra2 l = new ra2("CHANNEL_CLOSED");
    public static final ra2 m = new ra2("SUSPEND");
    public static final ra2 n = new ra2("SUSPEND_NO_WAITER");
    public static final ra2 o = new ra2("FAILED");
    public static final ra2 p = new ra2("NO_RECEIVE_RESULT");
    public static final ra2 q = new ra2("CLOSE_HANDLER_CLOSED");
    public static final ra2 r = new ra2("CLOSE_HANDLER_INVOKED");
    public static final ra2 s = new ra2("NO_CLOSE_CAUSE");

    public static final boolean a(xz0 xz0Var, Object obj, u44 u44Var) {
        ra2 ra2VarU = xz0Var.u(obj, u44Var);
        if (ra2VarU == null) {
            return false;
        }
        xz0Var.q(ra2VarU);
        return true;
    }
}
