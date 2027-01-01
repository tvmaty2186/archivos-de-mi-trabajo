package androidx.compose.ui.input.pointer;

import androidx.compose.ui.platform.h;
import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.bm6;
import defpackage.hya;
import defpackage.j7b;
import defpackage.u44;
import defpackage.v18;
import defpackage.xe2;
import defpackage.zk1;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final v18 a;

    static {
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        a = new v18(emptyList, null);
    }

    public static final bm6 a(bm6 bm6Var, final Object obj, final Boolean bool, final Function2 function2) {
        bm6Var.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt$pointerInput$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(1175567217);
                xe2 xe2Var = (xe2) dVar.j(h.e);
                j7b j7bVar = (j7b) dVar.j(h.o);
                dVar.O(1157296644);
                boolean zE = dVar.e(xe2Var);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new c(j7bVar, xe2Var);
                    dVar.V(objF);
                }
                dVar.p(false);
                c cVar = (c) objF;
                hya.d(cVar, obj, bool, new SuspendingPointerInputFilterKt$pointerInput$4$2$1(cVar, function2, null), dVar);
                dVar.p(false);
                return cVar;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                return invoke((bm6) obj2, (al1) obj3, ((Number) obj4).intValue());
            }
        });
    }

    public static final bm6 b(bm6 bm6Var, final Object obj, final Function2 function2) {
        bm6Var.getClass();
        function2.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt$pointerInput$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-906157935);
                xe2 xe2Var = (xe2) dVar.j(h.e);
                j7b j7bVar = (j7b) dVar.j(h.o);
                dVar.O(1157296644);
                boolean zE = dVar.e(xe2Var);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new c(j7bVar, xe2Var);
                    dVar.V(objF);
                }
                dVar.p(false);
                c cVar = (c) objF;
                hya.e(cVar, obj, new SuspendingPointerInputFilterKt$pointerInput$2$2$1(cVar, function2, null), dVar);
                dVar.p(false);
                return cVar;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                return invoke((bm6) obj2, (al1) obj3, ((Number) obj4).intValue());
            }
        });
    }
}
