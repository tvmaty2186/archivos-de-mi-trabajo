package defpackage;

import com.facebook.appevents.ml.ModelManager$Task;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ll6 {
    public static final HashMap m = b.f(new Pair("embedding.weight", "embed.weight"), new Pair("dense1.weight", "fc1.weight"), new Pair("dense2.weight", "fc2.weight"), new Pair("dense3.weight", "fc3.weight"), new Pair("dense1.bias", "fc1.bias"), new Pair("dense2.bias", "fc2.bias"), new Pair("dense3.bias", "fc3.bias"));
    public final k36 a;
    public final k36 b;
    public final k36 c;
    public final k36 d;
    public final k36 e;
    public final k36 f;
    public final k36 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k36 f3571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k36 f3572i;
    public final k36 j;
    public final k36 k;
    public final HashMap l;

    public ll6(HashMap map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.a = (k36) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.b = bh7.S((k36) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.c = bh7.S((k36) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.d = bh7.S((k36) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.e = (k36) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.f = (k36) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.g = (k36) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.f3571h = bh7.R((k36) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.f3572i = bh7.R((k36) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.j = (k36) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.k = (k36) obj11;
        this.l = new HashMap();
        for (String str : oz.Q(new String[]{ModelManager$Task.MTML_INTEGRITY_DETECT.toKey(), ModelManager$Task.MTML_APP_EVENT_PREDICTION.toKey()})) {
            String strI = do3.i(str, ".weight");
            String strI2 = do3.i(str, ".bias");
            k36 k36Var = (k36) map.get(strI);
            k36 k36Var2 = (k36) map.get(strI2);
            if (k36Var != null) {
                this.l.put(strI, bh7.R(k36Var));
            }
            if (k36Var2 != null) {
                this.l.put(strI2, k36Var2);
            }
        }
    }

    public final k36 a(k36 k36Var, String[] strArr, String str) {
        HashMap map = this.l;
        if (!st1.a.contains(this)) {
            try {
                str.getClass();
                k36 k36VarL = bh7.l(bh7.p(strArr, this.a), this.b);
                bh7.c(k36VarL, this.e);
                bh7.J(k36VarL);
                k36 k36VarL2 = bh7.l(k36VarL, this.c);
                bh7.c(k36VarL2, this.f);
                bh7.J(k36VarL2);
                k36 k36VarY = bh7.y(k36VarL2, 2);
                k36 k36VarL3 = bh7.l(k36VarY, this.d);
                bh7.c(k36VarL3, this.g);
                bh7.J(k36VarL3);
                k36 k36VarY2 = bh7.y(k36VarL, k36VarL.a[1]);
                k36 k36VarY3 = bh7.y(k36VarY, k36VarY.a[1]);
                k36 k36VarY4 = bh7.y(k36VarL3, k36VarL3.a[1]);
                bh7.q(k36VarY2);
                bh7.q(k36VarY3);
                bh7.q(k36VarY4);
                k36 k36VarN = bh7.n(bh7.j(new k36[]{k36VarY2, k36VarY3, k36VarY4, k36Var}), this.f3571h, this.j);
                bh7.J(k36VarN);
                k36 k36VarN2 = bh7.n(k36VarN, this.f3572i, this.k);
                bh7.J(k36VarN2);
                k36 k36Var2 = (k36) map.get(str.concat(".weight"));
                k36 k36Var3 = (k36) map.get(str.concat(".bias"));
                if (k36Var2 != null && k36Var3 != null) {
                    k36 k36VarN3 = bh7.n(k36VarN2, k36Var2, k36Var3);
                    bh7.P(k36VarN3);
                    return k36VarN3;
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }
}
