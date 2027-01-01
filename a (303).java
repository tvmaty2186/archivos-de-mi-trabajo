package com.moloco.sdk.internal.publisher.nativead.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.bm6;
import defpackage.in7;
import defpackage.kd1;
import defpackage.u44;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2;
        int i3 = this.a;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (i3) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                al1 al1Var = (al1) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.d) al1Var).f(zBooleanValue) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18) {
                    androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                    if (dVar.x()) {
                        dVar.J();
                    } else {
                        if (zBooleanValue) {
                            i2 = R.drawable.moloco_twotone_pause_24;
                        } else {
                            i2 = R.drawable.moloco_twotone_play_arrow_24;
                        }
                        c0.l(in7.B0(al1Var, i2), (Function0) obj5, null, false, (String) obj4, kd1.d, 0L, 0L, null, 0L, al1Var, 196608, 972);
                    }
                } else {
                    if (zBooleanValue) {
                        i2 = R.drawable.moloco_twotone_pause_24;
                    } else {
                        i2 = R.drawable.moloco_twotone_play_arrow_24;
                    }
                    c0.l(in7.B0(al1Var, i2), (Function0) obj5, null, false, (String) obj4, kd1.d, 0L, 0L, null, 0L, al1Var, 196608, 972);
                }
                break;
            default:
                bm6 bm6Var = (bm6) obj;
                al1 al1Var2 = (al1) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                bm6Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.d) al1Var2).e(bm6Var) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18) {
                    androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar2.x()) {
                        dVar2.J();
                    } else {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.l(((bm6) obj5).w(bm6Var), (Function1) obj4, al1Var2, 0);
                    }
                } else {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.l(((bm6) obj5).w(bm6Var), (Function1) obj4, al1Var2, 0);
                }
                break;
        }
        return Unit.a;
    }
}
