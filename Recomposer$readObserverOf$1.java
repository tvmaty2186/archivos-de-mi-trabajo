package androidx.compose.runtime;

import defpackage.am1;
import defpackage.or1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "value", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Recomposer$readObserverOf$1 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ or1 $composition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$readObserverOf$1(or1 or1Var) {
        super(1);
        this.$composition = or1Var;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m57invoke(@NotNull Object obj) {
        ((am1) this.$composition).u(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m57invoke(obj);
        return Unit.a;
    }
}
