package androidx.fragment.app;

import defpackage.bw1;
import defpackage.cw1;
import defpackage.fbb;
import defpackage.fh4;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxab;", "VM", "Lcw1;", "invoke", "()Lcw1;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class FragmentViewModelLazyKt$viewModels$7 extends Lambda implements Function0<cw1> {
    final /* synthetic */ Function0<cw1> $extrasProducer;
    final /* synthetic */ Lazy $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FragmentViewModelLazyKt$viewModels$7(Function0<? extends cw1> function0, Lazy lazy) {
        super(0);
        this.$extrasProducer = function0;
        this.$owner$delegate = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final cw1 invoke() {
        cw1 cw1Var;
        Function0<cw1> function0 = this.$extrasProducer;
        if (function0 != null && (cw1Var = (cw1) function0.invoke()) != null) {
            return cw1Var;
        }
        fbb fbbVar = (fbb) this.$owner$delegate.getValue();
        fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
        return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
    }
}
