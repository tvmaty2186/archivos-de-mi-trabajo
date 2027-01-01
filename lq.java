package defpackage;

import com.crazymaple.apm.runtime.incident.a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lq implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cn5 b;

    public /* synthetic */ lq(cn5 cn5Var, int i2) {
        this.a = i2;
        this.b = cn5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objH;
        Object objH2;
        Object objH3;
        Object objH4;
        switch (this.a) {
            case 0:
                cn5 cn5Var = this.b;
                String str = (String) obj;
                str.getClass();
                ((a) cn5Var.r.getValue()).a(str);
                return Unit.a;
            case 1:
                cn5 cn5Var2 = this.b;
                en5 en5Var = (en5) obj;
                en5Var.getClass();
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(os.r.x(cn5Var2.a.a).b.a);
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = "";
                }
                String str2 = (String) objH;
                try {
                    objH2 = Result.m806constructorimpl((fr) cn5Var2.a.b.a.e.invoke());
                    break;
                } catch (Throwable th2) {
                    px8 px8Var3 = Result.Companion;
                    objH2 = y02.h(th2);
                }
                if (Result.m809exceptionOrNullimpl(objH2) != null) {
                    try {
                        objH3 = Result.m806constructorimpl((fr) cn5Var2.a.b.a.j.invoke());
                    } catch (Throwable th3) {
                        px8 px8Var4 = Result.Companion;
                        objH3 = y02.h(th3);
                    }
                    if (Result.m812isFailureimpl(objH3)) {
                        objH3 = null;
                    }
                    objH2 = (fr) objH3;
                    if (objH2 == null) {
                        return Unit.a;
                    }
                    break;
                }
                fr frVar = (fr) objH2;
                String str3 = frVar.m;
                if (StringsKt.V(str3)) {
                    try {
                        objH4 = Result.m806constructorimpl(cn5Var2.a.g.invoke());
                    } catch (Throwable th4) {
                        px8 px8Var5 = Result.Companion;
                        objH4 = y02.h(th4);
                    }
                    str3 = (String) (Result.m812isFailureimpl(objH4) ? "" : objH4);
                    break;
                }
                cn5Var2.i(new ts2(cn5Var2, en5Var, str3, frVar, str2, 3));
                return Unit.a;
            case 2:
                cn5 cn5Var3 = this.b;
                String str4 = (String) obj;
                str4.getClass();
                cn5Var3.i(new r55(3, cn5Var3, str4));
                return Unit.a;
            case 3:
                cn5 cn5Var4 = this.b;
                cn5Var4.i(new r55(4, cn5Var4, (Long) obj));
                return Unit.a;
            case 4:
                cn5 cn5Var5 = this.b;
                String str5 = (String) obj;
                str5.getClass();
                vq vqVar = cn5Var5.a;
                if (vqVar.c.e.c) {
                    vqVar.f4405i.getClass();
                    v46.a().u = str5;
                }
                return Unit.a;
            case 5:
                cn5 cn5Var6 = this.b;
                long jLongValue = ((Long) obj).longValue();
                Long l = cn5Var6.m;
                return (l != null && l.longValue() == jLongValue) ? new JSONArray(cn5Var6.l.toString()) : new JSONArray();
            case 6:
                cn5 cn5Var7 = this.b;
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                cn5Var7.d.invoke(jSONObject);
                return Unit.a;
            default:
                cn5 cn5Var8 = this.b;
                cn5Var8.i(new an5(cn5Var8, ((Long) obj).longValue()));
                return Unit.a;
        }
    }
}
