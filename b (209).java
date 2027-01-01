package com.moloco.sdk.internal.publisher.nativead.ui;

import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.bm6;
import defpackage.hw6;
import defpackage.jx6;
import defpackage.mk3;
import defpackage.pr0;
import defpackage.y44;
import defpackage.yk7;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements y44 {
    public static final b a = new b();

    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    @Override // defpackage.y44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i2;
        String strG;
        androidx.compose.runtime.d dVar;
        boolean zE;
        Object objF;
        pr0 pr0Var = (pr0) obj;
        Boolean bool = (Boolean) obj2;
        boolean zBooleanValue = bool.booleanValue();
        Function0 function0 = (Function0) obj3;
        al1 al1Var = (al1) obj4;
        int iIntValue = ((Number) obj5).intValue();
        pr0Var.getClass();
        function0.getClass();
        if ((iIntValue & 6) == 0) {
            i2 = (((androidx.compose.runtime.d) al1Var).e(pr0Var) ? 4 : 2) | iIntValue;
        } else {
            i2 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).f(zBooleanValue) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function0) ? 256 : 128;
        }
        if ((i2 & 1171) == 1170) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                strG = jx6.G(al1Var, R.string.moloco_playback_control_parent_content_description);
                String strG2 = jx6.G(al1Var, R.string.moloco_playback_control_icon_content_description);
                bm6 bm6VarQ = yk7.Q(pr0.a(zl6.a, mk3.o), 4.0f);
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(277456883);
                zE = dVar.e(strG);
                objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new com.moloco.sdk.acm.db.b(strG, 1);
                    dVar.V(objF);
                }
                dVar.p(false);
                androidx.compose.animation.b.d(bool, androidx.compose.ui.semantics.b.b(bm6VarQ, false, (Function1) objF), null, hw6.S(dVar, 1776469658, new a(0, function0, strG2)), dVar, ((i2 >> 3) & 14) | 3072, 4);
            }
        } else {
            strG = jx6.G(al1Var, R.string.moloco_playback_control_parent_content_description);
            String strG3 = jx6.G(al1Var, R.string.moloco_playback_control_icon_content_description);
            bm6 bm6VarQ2 = yk7.Q(pr0.a(zl6.a, mk3.o), 4.0f);
            dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(277456883);
            zE = dVar.e(strG);
            objF = dVar.F();
            if (zE) {
                objF = new com.moloco.sdk.acm.db.b(strG, 1);
                dVar.V(objF);
            } else {
                objF = new com.moloco.sdk.acm.db.b(strG, 1);
                dVar.V(objF);
            }
            dVar.p(false);
            androidx.compose.animation.b.d(bool, androidx.compose.ui.semantics.b.b(bm6VarQ2, false, (Function1) objF), null, hw6.S(dVar, 1776469658, new a(0, function0, strG3)), dVar, ((i2 >> 3) & 14) | 3072, 4);
        }
        return Unit.a;
    }
}
