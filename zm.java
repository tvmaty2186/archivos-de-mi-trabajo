package defpackage;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zm {
    public static final j72 a = j72.v(CampaignEx.JSON_KEY_AD_K, "x", "y");

    public static ym a(c cVar, v16 v16Var) {
        ArrayList arrayList = new ArrayList();
        if (cVar.Z() == JsonReader$Token.BEGIN_ARRAY) {
            cVar.d();
            while (cVar.p()) {
                c cVar2 = cVar;
                v16 v16Var2 = v16Var;
                arrayList.add(new am7(v16Var2, jm5.b(cVar2, v16Var2, tya.c(), ol4.c, cVar.Z() == JsonReader$Token.BEGIN_OBJECT, false)));
                cVar = cVar2;
                v16Var = v16Var2;
            }
            cVar.k();
            km5.b(arrayList);
        } else {
            arrayList.add(new hm5(uk5.b(cVar, tya.c())));
        }
        return new ym(arrayList);
    }

    public static fn b(c cVar, v16 v16Var) {
        cVar.h();
        ym ymVarA = null;
        xm xmVarN = null;
        boolean z = false;
        xm xmVarN2 = null;
        while (cVar.Z() != JsonReader$Token.END_OBJECT) {
            int iG0 = cVar.g0(a);
            if (iG0 == 0) {
                ymVarA = a(cVar, v16Var);
            } else if (iG0 != 1) {
                if (iG0 != 2) {
                    cVar.h0();
                    cVar.m0();
                } else if (cVar.Z() == JsonReader$Token.STRING) {
                    cVar.m0();
                    z = true;
                } else {
                    xmVarN = ju1.N(cVar, v16Var, true);
                }
            } else if (cVar.Z() == JsonReader$Token.STRING) {
                cVar.m0();
                z = true;
            } else {
                xmVarN2 = ju1.N(cVar, v16Var, true);
            }
        }
        cVar.m();
        if (z) {
            v16Var.a("Lottie doesn't support expressions.");
        }
        return ymVarA != null ? ymVarA : new bn(xmVarN2, xmVarN);
    }
}
