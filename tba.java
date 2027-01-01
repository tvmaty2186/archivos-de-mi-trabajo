package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tba {
    public static final ra2 a = new ra2("NO_THREAD_ELEMENTS");
    public static final lm4 b = new lm4(13);
    public static final lm4 c = new lm4(14);
    public static final lm4 d = new lm4(15);

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof cca) {
            ((cca) obj).a(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, c);
        objFold.getClass();
        ((wba) ((sba) objFold)).a(obj);
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, b);
        objFold.getClass();
        return objFold;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return a;
        }
        return obj instanceof Integer ? coroutineContext.fold(new cca(((Number) obj).intValue(), coroutineContext), d) : ((wba) ((sba) obj)).b();
    }
}
