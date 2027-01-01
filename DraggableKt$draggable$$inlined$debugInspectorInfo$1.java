package androidx.compose.foundation.gestures;

import defpackage.dz4;
import defpackage.j2b;
import defpackage.kr6;
import defpackage.u44;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldz4;", "", "invoke", "(Ldz4;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class DraggableKt$draggable$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<dz4, Unit> {
    final /* synthetic */ Function1 $canDrag$inlined;
    final /* synthetic */ boolean $enabled$inlined;
    final /* synthetic */ kr6 $interactionSource$inlined;
    final /* synthetic */ u44 $onDragStarted$inlined;
    final /* synthetic */ u44 $onDragStopped$inlined;
    final /* synthetic */ Orientation $orientation$inlined;
    final /* synthetic */ boolean $reverseDirection$inlined;
    final /* synthetic */ Function0 $startDragImmediately$inlined;
    final /* synthetic */ Function2 $stateFactory$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableKt$draggable$$inlined$debugInspectorInfo$1(Function1 function1, Orientation orientation, boolean z, boolean z2, kr6 kr6Var, Function0 function0, u44 u44Var, u44 u44Var2, Function2 function2) {
        super(1);
        this.$canDrag$inlined = function1;
        this.$orientation$inlined = orientation;
        this.$enabled$inlined = z;
        this.$reverseDirection$inlined = z2;
        this.$interactionSource$inlined = kr6Var;
        this.$startDragImmediately$inlined = function0;
        this.$onDragStarted$inlined = u44Var;
        this.$onDragStopped$inlined = u44Var2;
        this.$stateFactory$inlined = function2;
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
