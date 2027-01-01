package com.moloco.sdk.internal.publisher.nativead.ui;

import androidx.compose.foundation.layout.m;
import defpackage.al1;
import defpackage.hw6;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.compose.runtime.internal.a b;

    public /* synthetic */ g(androidx.compose.runtime.internal.a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        int i3 = 0;
        androidx.compose.runtime.internal.a aVar = this.b;
        switch (i2) {
            case 0:
                al1 al1Var = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                    if (dVar.x()) {
                        dVar.J();
                    } else {
                        androidx.compose.foundation.layout.f fVar = m.b;
                        zl6.a.w(fVar);
                        aVar.invoke(fVar, al1Var, 6);
                    }
                } else {
                    androidx.compose.foundation.layout.f fVar2 = m.b;
                    zl6.a.w(fVar2);
                    aVar.invoke(fVar2, al1Var, 6);
                }
                break;
            case 1:
                al1 al1Var2 = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar2.x()) {
                        dVar2.J();
                    } else {
                        androidx.compose.material.a.b(null, null, null, hw6.S(al1Var2, -964093233, new g(aVar, i3)), al1Var2, 3072, 7);
                    }
                } else {
                    androidx.compose.material.a.b(null, null, null, hw6.S(al1Var2, -964093233, new g(aVar, i3)), al1Var2, 3072, 7);
                }
                break;
            default:
                al1 al1Var3 = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var3;
                    if (dVar3.x()) {
                        dVar3.J();
                    } else {
                        aVar.invoke(al1Var3, 0);
                    }
                } else {
                    aVar.invoke(al1Var3, 0);
                }
                break;
        }
        return Unit.a;
    }
}
