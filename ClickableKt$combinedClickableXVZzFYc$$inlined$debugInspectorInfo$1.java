package androidx.compose.foundation;

import defpackage.dz4;
import defpackage.gx4;
import defpackage.j2b;
import defpackage.kr6;
import defpackage.mz8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$debugInspectorInfo$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldz4;", "", "invoke", "(Ldz4;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class ClickableKt$combinedClickableXVZzFYc$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<dz4, Unit> {
    final /* synthetic */ boolean $enabled$inlined;
    final /* synthetic */ gx4 $indication$inlined;
    final /* synthetic */ kr6 $interactionSource$inlined;
    final /* synthetic */ Function0 $onClick$inlined;
    final /* synthetic */ String $onClickLabel$inlined;
    final /* synthetic */ Function0 $onDoubleClick$inlined;
    final /* synthetic */ Function0 $onLongClick$inlined;
    final /* synthetic */ String $onLongClickLabel$inlined;
    final /* synthetic */ mz8 $role$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$combinedClickableXVZzFYc$$inlined$debugInspectorInfo$1(boolean z, String str, mz8 mz8Var, Function0 function0, Function0 function1, Function0 function2, String str2, gx4 gx4Var, kr6 kr6Var) {
        super(1);
        this.$enabled$inlined = z;
        this.$onClickLabel$inlined = str;
        this.$role$inlined = mz8Var;
        this.$onClick$inlined = function0;
        this.$onDoubleClick$inlined = function1;
        this.$onLongClick$inlined = function2;
        this.$onLongClickLabel$inlined = str2;
        this.$indication$inlined = gx4Var;
        this.$interactionSource$inlined = kr6Var;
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
