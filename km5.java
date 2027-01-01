package defpackage;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class km5 {
    public static final j72 a = j72.v(CampaignEx.JSON_KEY_AD_K);

    public static ArrayList a(a aVar, v16 v16Var, float f, nza nzaVar, boolean z) {
        a aVar2;
        v16 v16Var2;
        float f2;
        nza nzaVar2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (aVar.Z() == JsonReader$Token.STRING) {
            v16Var.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        aVar.h();
        while (aVar.p()) {
            if (aVar.g0(a) != 0) {
                aVar.m0();
            } else if (aVar.Z() == JsonReader$Token.BEGIN_ARRAY) {
                aVar.d();
                if (aVar.Z() == JsonReader$Token.NUMBER) {
                    a aVar3 = aVar;
                    v16 v16Var3 = v16Var;
                    float f3 = f;
                    nza nzaVar3 = nzaVar;
                    boolean z3 = z;
                    hm5 hm5VarB = jm5.b(aVar3, v16Var3, f3, nzaVar3, false, z3);
                    aVar2 = aVar3;
                    v16Var2 = v16Var3;
                    f2 = f3;
                    nzaVar2 = nzaVar3;
                    z2 = z3;
                    arrayList.add(hm5VarB);
                } else {
                    aVar2 = aVar;
                    v16Var2 = v16Var;
                    f2 = f;
                    nzaVar2 = nzaVar;
                    z2 = z;
                    while (aVar2.p()) {
                        arrayList.add(jm5.b(aVar2, v16Var2, f2, nzaVar2, true, z2));
                    }
                }
                aVar2.k();
                aVar = aVar2;
                v16Var = v16Var2;
                f = f2;
                nzaVar = nzaVar2;
                z = z2;
            } else {
                a aVar4 = aVar;
                arrayList.add(jm5.b(aVar4, v16Var, f, nzaVar, false, z));
                aVar = aVar4;
            }
        }
        aVar.m();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i2;
        Object obj;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            i2 = size - 1;
            if (i3 >= i2) {
                break;
            }
            hm5 hm5Var = (hm5) arrayList.get(i3);
            i3++;
            hm5 hm5Var2 = (hm5) arrayList.get(i3);
            hm5Var.f2942h = Float.valueOf(hm5Var2.g);
            if (hm5Var.c == null && (obj = hm5Var2.b) != null) {
                hm5Var.c = obj;
                if (hm5Var instanceof am7) {
                    ((am7) hm5Var).d();
                }
            }
        }
        hm5 hm5Var3 = (hm5) arrayList.get(i2);
        if ((hm5Var3.b == null || hm5Var3.c == null) && arrayList.size() > 1) {
            arrayList.remove(hm5Var3);
        }
    }
}
