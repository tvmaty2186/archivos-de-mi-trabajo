package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static <R> R fold(@NotNull d dVar, R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        function2.getClass();
        return (R) f.fold(dVar, r, function2);
    }

    @Nullable
    public static <E extends CoroutineContext.Element> E get(@NotNull d dVar, @NotNull g gVar) {
        E e;
        gVar.getClass();
        if (!(gVar instanceof b)) {
            if (d.o9 != gVar) {
                return null;
            }
            dVar.getClass();
            return dVar;
        }
        b bVar = (b) gVar;
        if (!bVar.isSubKey$kotlin_stdlib(dVar.getKey()) || (e = (E) bVar.tryCast$kotlin_stdlib(dVar)) == null) {
            return null;
        }
        return e;
    }

    @NotNull
    public static CoroutineContext minusKey(@NotNull d dVar, @NotNull g gVar) {
        gVar.getClass();
        if (!(gVar instanceof b)) {
            return d.o9 == gVar ? EmptyCoroutineContext.INSTANCE : dVar;
        }
        b bVar = (b) gVar;
        return (!bVar.isSubKey$kotlin_stdlib(dVar.getKey()) || bVar.tryCast$kotlin_stdlib(dVar) == null) ? dVar : EmptyCoroutineContext.INSTANCE;
    }

    @NotNull
    public static CoroutineContext plus(@NotNull d dVar, @NotNull CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        return f.plus(dVar, coroutineContext);
    }

    public static void releaseInterceptedContinuation(@NotNull d dVar, @NotNull Continuation<?> continuation) {
        continuation.getClass();
    }
}
