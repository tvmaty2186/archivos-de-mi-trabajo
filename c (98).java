package androidx.compose.material.ripple;

import defpackage.bl4;
import defpackage.cl4;
import defpackage.e35;
import defpackage.e68;
import defpackage.f68;
import defpackage.fv9;
import defpackage.g68;
import defpackage.ir3;
import defpackage.iz8;
import defpackage.jz8;
import defpackage.k53;
import defpackage.ki1;
import defpackage.kz8;
import defpackage.ot3;
import defpackage.pt3;
import defpackage.qla;
import defpackage.ws1;
import defpackage.zr6;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements ir3 {
    public final /* synthetic */ jz8 a;
    public final /* synthetic */ ws1 b;

    public c(jz8 jz8Var, ws1 ws1Var) {
        this.a = jz8Var;
        this.b = ws1Var;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        float f;
        e35 e35Var = (e35) obj;
        boolean z = e35Var instanceof f68;
        ws1 ws1Var = this.b;
        jz8 jz8Var = this.a;
        if (z) {
            jz8Var.e((f68) e35Var, ws1Var);
        } else if (e35Var instanceof g68) {
            jz8Var.g(((g68) e35Var).a);
        } else if (e35Var instanceof e68) {
            jz8Var.g(((e68) e35Var).a);
        } else {
            jz8Var.getClass();
            e35Var.getClass();
            ws1Var.getClass();
            fv9 fv9Var = jz8Var.a;
            zr6 zr6Var = fv9Var.b;
            ArrayList arrayList = fv9Var.d;
            boolean z2 = e35Var instanceof bl4;
            if (z2) {
                arrayList.add(e35Var);
            } else if (e35Var instanceof cl4) {
                arrayList.remove(((cl4) e35Var).a);
            } else if (e35Var instanceof ot3) {
                arrayList.add(e35Var);
            } else if (e35Var instanceof pt3) {
                arrayList.remove(((pt3) e35Var).a);
            }
            e35 e35Var2 = (e35) CollectionsKt.W(arrayList);
            if (!Intrinsics.b(fv9Var.e, e35Var2)) {
                if (e35Var2 != null) {
                    if (z2) {
                        f = ((iz8) zr6Var.getValue()).c;
                    } else {
                        f = e35Var instanceof ot3 ? ((iz8) zr6Var.getValue()).b : 0.0f;
                    }
                    qla qlaVar = kz8.a;
                    if (!(e35Var2 instanceof bl4) && (e35Var2 instanceof ot3)) {
                        qlaVar = new qla(45, k53.b, 0);
                    }
                    ki1.C(ws1Var, null, null, new StateLayer$handleInteraction$1(fv9Var, f, qlaVar, null), 3);
                } else {
                    ki1.C(ws1Var, null, null, new StateLayer$handleInteraction$2(fv9Var, kz8.a, null), 3);
                }
                fv9Var.e = e35Var2;
            }
        }
        return Unit.a;
    }
}
