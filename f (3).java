package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static <R> R fold(@NotNull CoroutineContext.Element element, R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        function2.getClass();
        return (R) function2.invoke(r, element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Element element, @NotNull g gVar) {
        gVar.getClass();
        if (Intrinsics.b(element.getKey(), gVar)) {
            return element;
        }
        return null;
    }

    @NotNull
    public static CoroutineContext minusKey(@NotNull CoroutineContext.Element element, @NotNull g gVar) {
        gVar.getClass();
        return Intrinsics.b(element.getKey(), gVar) ? EmptyCoroutineContext.INSTANCE : element;
    }

    @NotNull
    public static CoroutineContext plus(@NotNull CoroutineContext.Element element, @NotNull CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        return e.plus(element, coroutineContext);
    }
}
