package androidx.compose.ui.draw;

import defpackage.dz4;
import defpackage.j2b;
import defpackage.kj;
import defpackage.od1;
import defpackage.xp1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldz4;", "", "invoke", "(Ldz4;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class PainterModifierKt$paint$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<dz4, Unit> {
    final /* synthetic */ kj $alignment$inlined;
    final /* synthetic */ float $alpha$inlined;
    final /* synthetic */ od1 $colorFilter$inlined;
    final /* synthetic */ xp1 $contentScale$inlined;
    final /* synthetic */ androidx.compose.ui.graphics.painter.a $painter$inlined;
    final /* synthetic */ boolean $sizeToIntrinsics$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PainterModifierKt$paint$$inlined$debugInspectorInfo$1(androidx.compose.ui.graphics.painter.a aVar, boolean z, kj kjVar, xp1 xp1Var, float f, od1 od1Var) {
        super(1);
        this.$painter$inlined = aVar;
        this.$sizeToIntrinsics$inlined = z;
        this.$alignment$inlined = kjVar;
        this.$contentScale$inlined = xp1Var;
        this.$alpha$inlined = f;
        this.$colorFilter$inlined = od1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        if (obj == null) {
            invoke((dz4) null);
            return Unit.a;
        }
        j2b.c();
        return null;
    }

    public final void invoke(@NotNull dz4 dz4Var) {
        throw null;
    }
}
