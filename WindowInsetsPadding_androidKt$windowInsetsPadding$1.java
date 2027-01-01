package androidx.compose.foundation.layout;

import defpackage.al1;
import defpackage.bm6;
import defpackage.psb;
import defpackage.ptb;
import defpackage.u44;
import defpackage.zk1;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbm6;", "invoke", "(Lbm6;Lal1;I)Lbm6;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class WindowInsetsPadding_androidKt$windowInsetsPadding$1 extends Lambda implements u44 {
    final /* synthetic */ Function1<ptb, psb> $insetsCalculation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WindowInsetsPadding_androidKt$windowInsetsPadding$1(Function1<? super ptb, ? extends psb> function1) {
        super(3);
        this.$insetsCalculation = function1;
    }

    @NotNull
    public final bm6 invoke(@NotNull bm6 bm6Var, @Nullable al1 al1Var, int i2) {
        bm6Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(359872873);
        WeakHashMap weakHashMap = ptb.v;
        ptb ptbVarC = p.c(dVar);
        Function1<ptb, psb> function1 = this.$insetsCalculation;
        dVar.O(1157296644);
        boolean zE = dVar.e(ptbVarC);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new g((psb) function1.invoke(ptbVarC));
            dVar.V(objF);
        }
        dVar.p(false);
        g gVar = (g) objF;
        dVar.p(false);
        return gVar;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
    }
}
