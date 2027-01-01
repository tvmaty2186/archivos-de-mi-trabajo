package kotlin.coroutines;

import defpackage.dr1;
import defpackage.xo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    @NotNull
    public static CoroutineContext plus(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2) {
        coroutineContext2.getClass();
        return coroutineContext2 == EmptyCoroutineContext.INSTANCE ? coroutineContext : (CoroutineContext) coroutineContext2.fold(coroutineContext, new xo(15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CoroutineContext plus$lambda$0(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        coroutineContext.getClass();
        element.getClass();
        CoroutineContext coroutineContextMinusKey = coroutineContext.minusKey(element.getKey());
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (coroutineContextMinusKey == emptyCoroutineContext) {
            return element;
        }
        dr1 dr1Var = d.o9;
        d dVar = (d) coroutineContextMinusKey.get(dr1Var);
        if (dVar == null) {
            return new CombinedContext(coroutineContextMinusKey, element);
        }
        CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(dr1Var);
        return coroutineContextMinusKey2 == emptyCoroutineContext ? new CombinedContext(element, dVar) : new CombinedContext(new CombinedContext(coroutineContextMinusKey2, element), dVar);
    }
}
