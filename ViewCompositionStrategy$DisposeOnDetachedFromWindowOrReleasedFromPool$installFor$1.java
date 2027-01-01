package androidx.compose.ui.platform;

import defpackage.g7b;
import defpackage.j38;
import defpackage.jx6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ g7b $listener;
    final /* synthetic */ j38 $poolingContainerListener;
    final /* synthetic */ AbstractComposeView $view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(AbstractComposeView abstractComposeView, g7b g7bVar, j38 j38Var) {
        super(0);
        this.$view = abstractComposeView;
        this.$listener = g7bVar;
        this.$poolingContainerListener = j38Var;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m99invoke() {
        this.$view.removeOnAttachStateChangeListener(this.$listener);
        AbstractComposeView abstractComposeView = this.$view;
        j38 j38Var = this.$poolingContainerListener;
        abstractComposeView.getClass();
        j38Var.getClass();
        jx6.q(abstractComposeView).a.remove(j38Var);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m99invoke();
        return Unit.a;
    }
}
