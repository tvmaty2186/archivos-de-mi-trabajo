package androidx.compose.ui.layout;

import defpackage.xk1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 176)
public final class LayoutKt$Layout$$inlined$ReusableComposeNode$1 extends Lambda implements Function0<xk1> {
    final /* synthetic */ Function0 $factory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$Layout$$inlined$ReusableComposeNode$1(Function0 function0) {
        super(0);
        this.$factory = function0;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, xk1] */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final xk1 invoke() {
        return this.$factory.invoke();
    }
}
