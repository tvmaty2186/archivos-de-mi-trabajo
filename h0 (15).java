package com.moloco.sdk.internal;

import defpackage.al1;
import defpackage.bm6;
import defpackage.u44;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ h0(String str, String str2, long j, long j2, Function0 function0, int i2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = function0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                bm6 bm6Var = (bm6) obj;
                al1 al1Var = (al1) obj2;
                int iIntValue = ((Number) obj3).intValue();
                bm6Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.d) al1Var).e(bm6Var) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18) {
                    androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                    if (dVar.x()) {
                        dVar.J();
                    } else {
                        k0.a(bm6Var, this.b, this.c, this.d, this.e, this.f, al1Var, iIntValue & 14);
                    }
                } else {
                    k0.a(bm6Var, this.b, this.c, this.d, this.e, this.f, al1Var, iIntValue & 14);
                }
                break;
            default:
                bm6 bm6Var2 = (bm6) obj;
                al1 al1Var2 = (al1) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                bm6Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.d) al1Var2).e(bm6Var2) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18) {
                    androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar2.x()) {
                        dVar2.J();
                    } else {
                        k0.a(bm6Var2, this.b, this.c, this.d, this.e, this.f, al1Var2, iIntValue2 & 14);
                    }
                } else {
                    k0.a(bm6Var2, this.b, this.c, this.d, this.e, this.f, al1Var2, iIntValue2 & 14);
                }
                break;
        }
        return Unit.a;
    }
}
