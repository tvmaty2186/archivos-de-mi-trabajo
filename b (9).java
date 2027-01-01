package kotlin.coroutines;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements g {
    public final Function1 a;
    public final g b;

    public b(@NotNull g gVar, @NotNull Function1<? super CoroutineContext.Element, Object> function1) {
        gVar.getClass();
        function1.getClass();
        this.a = function1;
        this.b = gVar instanceof b ? ((b) gVar).b : gVar;
    }

    public final boolean isSubKey$kotlin_stdlib(@NotNull g gVar) {
        gVar.getClass();
        return gVar == this || this.b == gVar;
    }

    @Nullable
    public final Object tryCast$kotlin_stdlib(@NotNull CoroutineContext.Element element) {
        element.getClass();
        return (CoroutineContext.Element) this.a.invoke(element);
    }
}
