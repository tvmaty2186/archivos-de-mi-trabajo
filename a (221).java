package androidx.compose.runtime.saveable;

import defpackage.al1;
import defpackage.c59;
import defpackage.ck6;
import defpackage.ee6;
import defpackage.hya;
import defpackage.rl7;
import defpackage.t59;
import defpackage.zk1;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final String a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final Object b(Object[] objArr, ee6 ee6Var, Function0 function0, al1 al1Var, int i2, int i3) {
        Object[] objArr2;
        final Object obj;
        Object objC;
        if ((i3 & 2) != 0) {
            ee6Var = d.a;
            ee6Var.getClass();
        }
        final ee6 ee6Var2 = ee6Var;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        final String string = Integer.toString(dVar.P, CharsKt.checkRadix(36));
        string.getClass();
        final c59 c59Var = (c59) dVar.j(c.a);
        Object objF = dVar.F();
        ck6 ck6Var = zk1.a;
        if (objF == ck6Var) {
            Object objInvoke = (c59Var == null || (objC = c59Var.c(string)) == null) ? null : ((Function1) ee6Var2.c).invoke(objC);
            if (objInvoke == null) {
                objInvoke = function0.invoke();
            }
            objArr2 = objArr;
            b bVar = new b(ee6Var2, c59Var, string, objInvoke, objArr2);
            dVar.V(bVar);
            objF = bVar;
        } else {
            objArr2 = objArr;
        }
        final b bVar2 = (b) objF;
        Object objInvoke2 = Arrays.equals(objArr2, bVar2.e) ? bVar2.d : null;
        if (objInvoke2 == null) {
            objInvoke2 = function0.invoke();
        }
        boolean zG = dVar.g(bVar2) | (((i2 & 112) ^ 48) > 32 && dVar.g(ee6Var2)) | dVar.g(c59Var) | dVar.e(string) | dVar.g(objInvoke2) | dVar.g(objArr2);
        Object objF2 = dVar.F();
        if (zG || objF2 == ck6Var) {
            final Object[] objArr3 = objArr2;
            obj = objInvoke2;
            Function0<Unit> function1 = new Function0<Unit>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m65invoke() {
                    boolean z;
                    b bVar3 = bVar2;
                    t59 t59Var = ee6Var2;
                    c59 c59Var2 = c59Var;
                    String str = string;
                    Object obj2 = obj;
                    Object[] objArr4 = objArr3;
                    boolean z2 = true;
                    if (bVar3.b != c59Var2) {
                        bVar3.b = c59Var2;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Intrinsics.b(bVar3.c, str)) {
                        z2 = z;
                    } else {
                        bVar3.c = str;
                    }
                    bVar3.a = t59Var;
                    bVar3.d = obj2;
                    bVar3.e = objArr4;
                    rl7 rl7Var = bVar3.f;
                    if (rl7Var == null || !z2) {
                        return;
                    }
                    rl7Var.i0();
                    bVar3.f = null;
                    bVar3.b();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m65invoke();
                    return Unit.a;
                }
            };
            dVar.V(function1);
            objF2 = function1;
        } else {
            obj = objInvoke2;
        }
        hya.f((Function0) objF2, dVar);
        return obj;
    }
}
