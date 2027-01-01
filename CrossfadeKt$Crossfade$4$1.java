package androidx.compose.animation;

import androidx.compose.ui.platform.h;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.ah6;
import defpackage.al1;
import defpackage.bm6;
import defpackage.bo3;
import defpackage.d94;
import defpackage.hy8;
import defpackage.jja;
import defpackage.jna;
import defpackage.la6;
import defpackage.lja;
import defpackage.mk3;
import defpackage.oq3;
import defpackage.pb4;
import defpackage.sm9;
import defpackage.u44;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.yz0;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
final class CrossfadeKt$Crossfade$4$1 extends Lambda implements Function2<al1, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ bo3 $animationSpec;
    final /* synthetic */ u44 $content;
    final /* synthetic */ Object $stateForContent;
    final /* synthetic */ androidx.compose.animation.core.e $this_Crossfade;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$4$1(androidx.compose.animation.core.e eVar, int i2, bo3 bo3Var, Object obj, u44 u44Var) {
        super(2);
        this.$this_Crossfade = eVar;
        this.$$dirty = i2;
        this.$animationSpec = bo3Var;
        this.$stateForContent = obj;
        this.$content = u44Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void invoke(@Nullable al1 al1Var, int i2) {
        if ((i2 & 11) == 2) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
                return;
            }
        }
        androidx.compose.animation.core.e eVar = this.$this_Crossfade;
        final bo3 bo3Var = this.$animationSpec;
        u44 u44Var = new u44() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1$alpha$2
            {
                super(3);
            }

            @NotNull
            public final bo3 invoke(@NotNull jja jjaVar, @Nullable al1 al1Var2, int i3) {
                jjaVar.getClass();
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                dVar2.O(438406499);
                bo3 bo3Var2 = bo3Var;
                dVar2.p(false);
                return bo3Var2;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((jja) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        };
        Object obj = this.$stateForContent;
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.O(-1338768149);
        oq3 oq3Var = oq3.a;
        ah6 ah6Var = androidx.compose.animation.core.f.a;
        oq3Var.getClass();
        ah6 ah6Var2 = androidx.compose.animation.core.f.a;
        dVar2.O(-142660079);
        Object objB = eVar.b();
        dVar2.O(-438678252);
        float f = Intrinsics.b(objB, obj) ? 1.0f : 0.0f;
        dVar2.p(false);
        Float fValueOf = Float.valueOf(f);
        Object value = eVar.c.getValue();
        dVar2.O(-438678252);
        float f2 = Intrinsics.b(value, obj) ? 1.0f : 0.0f;
        dVar2.p(false);
        final lja ljaVarD = androidx.compose.animation.core.d.d(eVar, fValueOf, Float.valueOf(f2), (bo3) u44Var.invoke(eVar.c(), dVar2, 0), ah6Var2, "FloatAnimation", dVar2);
        dVar2.p(false);
        dVar2.p(false);
        dVar2.O(1157296644);
        boolean zE = dVar2.e(ljaVarD);
        Object objF = dVar2.F();
        if (zE || objF == zk1.a) {
            objF = new Function1<pb4, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1$1$1
                {
                    super(1);
                }

                public final void invoke(@NotNull pb4 pb4Var) {
                    pb4Var.getClass();
                    ((hy8) pb4Var).c = ((Number) ljaVarD.getValue()).floatValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((pb4) obj2);
                    return Unit.a;
                }
            };
            dVar2.V(objF);
        }
        dVar2.p(false);
        bm6 bm6VarE = jna.E(zl6.a, (Function1) objF);
        u44 u44Var2 = this.$content;
        Object obj2 = this.$stateForContent;
        int i3 = this.$$dirty;
        dVar2.O(-1990474327);
        la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
        dVar2.O(1376089335);
        xe2 xe2Var = (xe2) dVar2.j(h.e);
        LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(h.k);
        xk1.Y8.getClass();
        Function0 function0 = androidx.compose.ui.node.a.b;
        androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarE);
        dVar2.Q();
        if (dVar2.O) {
            dVar2.k(function0);
        } else {
            dVar2.Y();
        }
        dVar2.x = false;
        d94.O(dVar2, la6VarC, androidx.compose.ui.node.a.e);
        d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
        d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
        dVar2.o();
        aVarA.invoke(new sm9(dVar2), dVar2, 0);
        dVar2.O(2058660585);
        dVar2.O(-1253629305);
        dVar2.O(-222715758);
        u44Var2.invoke(obj2, dVar2, Integer.valueOf((i3 >> 9) & 112));
        dVar2.p(false);
        yz0.m(dVar2, false, false, true, false);
        dVar2.p(false);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((al1) obj, ((Number) obj2).intValue());
        return Unit.a;
    }
}
