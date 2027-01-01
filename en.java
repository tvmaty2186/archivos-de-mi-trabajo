package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class en {
    public static final j72 a = j72.v("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final j72 b = j72.v(CampaignEx.JSON_KEY_AD_K);

    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    public static dn a(c cVar, v16 v16Var) {
        wm wmVar;
        xm xmVarN;
        List list;
        xm xmVar;
        xm xmVar2;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z = cVar.Z() == JsonReader$Token.BEGIN_OBJECT;
        if (z) {
            cVar.h();
        }
        xm xmVar3 = null;
        xm xmVarN2 = null;
        ym ymVarA = null;
        fn fnVarB = null;
        wm wmVar2 = null;
        xm xmVarN3 = null;
        wm wmVarP = null;
        xm xmVarN4 = null;
        xm xmVarN5 = null;
        while (cVar.p()) {
            switch (cVar.g0(a)) {
                case 0:
                    cVar.h();
                    while (cVar.p()) {
                        if (cVar.g0(b) != 0) {
                            cVar.h0();
                            cVar.m0();
                        } else {
                            ymVarA = zm.a(cVar, v16Var);
                        }
                    }
                    cVar.m();
                    xmVarN2 = xmVarN2;
                    break;
                case 1:
                    fnVarB = zm.b(cVar, v16Var);
                    break;
                case 2:
                    wmVar2 = new wm(km5.a(cVar, v16Var, 1.0f, v57.e, false), 4);
                    xmVarN2 = xmVarN2;
                    break;
                case 3:
                    v16Var.a("Lottie doesn't support 3D layers.");
                    xmVarN = ju1.N(cVar, v16Var, false);
                    list = (List) xmVarN.b;
                    if (list.isEmpty()) {
                        xmVar = xmVarN;
                        xmVar2 = xmVarN2;
                        list.add(new hm5(v16Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(v16Var.m)));
                    } else {
                        xmVar = xmVarN;
                        xmVar2 = xmVarN2;
                        if (((hm5) list.get(0)).b == null) {
                            list.set(0, new hm5(v16Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(v16Var.m)));
                        }
                    }
                    xmVarN2 = xmVar2;
                    xmVar3 = xmVar;
                    break;
                case 4:
                    xmVarN = ju1.N(cVar, v16Var, false);
                    list = (List) xmVarN.b;
                    if (list.isEmpty()) {
                        xmVar = xmVarN;
                        xmVar2 = xmVarN2;
                        list.add(new hm5(v16Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(v16Var.m)));
                    } else {
                        xmVar = xmVarN;
                        xmVar2 = xmVarN2;
                        if (((hm5) list.get(0)).b == null) {
                            list.set(0, new hm5(v16Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(v16Var.m)));
                        }
                    }
                    xmVarN2 = xmVar2;
                    xmVar3 = xmVar;
                    break;
                case 5:
                    wmVarP = ju1.P(cVar, v16Var);
                    break;
                case 6:
                    xmVarN4 = ju1.N(cVar, v16Var, false);
                    break;
                case 7:
                    xmVarN5 = ju1.N(cVar, v16Var, false);
                    break;
                case 8:
                    xmVarN3 = ju1.N(cVar, v16Var, false);
                    break;
                case 9:
                    xmVarN2 = ju1.N(cVar, v16Var, false);
                    break;
                default:
                    cVar.h0();
                    cVar.m0();
                    break;
            }
        }
        xm xmVar4 = xmVarN2;
        if (z) {
            cVar.m();
        }
        ym ymVar = (ymVarA == null || (ymVarA.k() && ((PointF) ((hm5) ymVarA.a.get(0)).b).equals(0.0f, 0.0f))) ? null : ymVarA;
        if (fnVarB == null || (!(fnVarB instanceof bn) && fnVarB.k() && ((PointF) ((hm5) fnVarB.i().get(0)).b).equals(0.0f, 0.0f))) {
            fnVarB = null;
        }
        xm xmVar5 = (xmVar3 == null || (xmVar3.k() && ((Float) ((hm5) ((List) xmVar3.b).get(0)).b).floatValue() == 0.0f)) ? null : xmVar3;
        if (wmVar2 == null) {
            wmVar = null;
        } else {
            if (wmVar2.k()) {
                c69 c69Var = (c69) ((hm5) ((List) wmVar2.b).get(0)).b;
                if (c69Var.a == 1.0f && c69Var.b == 1.0f) {
                    wmVar = null;
                }
            }
            wmVar = wmVar2;
        }
        return new dn(ymVar, fnVarB, wmVar, xmVar5, wmVarP, xmVarN4, xmVarN5, (xmVarN3 == null || (xmVarN3.k() && ((Float) ((hm5) ((List) xmVarN3.b).get(0)).b).floatValue() == 0.0f)) ? null : xmVarN3, (xmVar4 == null || (xmVar4.k() && ((Float) ((hm5) ((List) xmVar4.b).get(0)).b).floatValue() == 0.0f)) ? null : xmVar4);
    }
}
