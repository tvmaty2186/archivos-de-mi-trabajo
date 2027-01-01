package defpackage;

import com.crazymaple.apm.runtime.b;
import com.crazymaple.apm.runtime.internal.a;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb1 {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static final void a() {
        synchronized (fi4.f) {
            zb7 zb7Var = fi4.g;
            if (zb7Var == null) {
                return;
            }
            int i2 = 27;
            kr.a().execute(new oi5(i2, new l25(zb7Var, 15), "startup-complete"));
        }
    }

    public static final void b(tr trVar) {
        String strA;
        synchronized (wr.a) {
            try {
                List listI = cd1.i(new Pair((String) trVar.a, 128), new Pair((String) trVar.b, 256), new Pair((String) trVar.c, 256), new Pair((String) trVar.d, 256), new Pair((String) trVar.e, 16));
                if (!(listI instanceof Collection) || !listI.isEmpty()) {
                    Iterator it = listI.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Pair pair = (Pair) it.next();
                        String str = (String) pair.component1();
                        int iIntValue = ((Number) pair.component2()).intValue();
                        if (str != null) {
                            if (str.length() <= iIntValue) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= str.length()) {
                                        byte[] bytes = str.getBytes(Charsets.UTF_8);
                                        bytes.getClass();
                                        if (bytes.length <= iIntValue) {
                                            break;
                                        }
                                    } else if (!Character.isISOControl(str.charAt(i2))) {
                                        i2++;
                                    }
                                }
                            }
                            return;
                        }
                    }
                }
                vr vrVar = wr.b;
                String str2 = (String) trVar.a;
                if (str2 == null) {
                    str2 = wr.b.b;
                }
                String str3 = str2;
                String str4 = (String) trVar.b;
                if (str4 == null) {
                    str4 = wr.b.c;
                }
                String str5 = str4;
                String str6 = (String) trVar.c;
                if (str6 == null) {
                    str6 = wr.b.d;
                }
                String str7 = str6;
                String str8 = (String) trVar.d;
                if (str8 == null) {
                    str8 = wr.b.e;
                }
                String str9 = str8;
                String str10 = (String) trVar.e;
                if (str10 == null) {
                    str10 = wr.b.f;
                }
                String str11 = str10;
                String str12 = (String) trVar.f;
                if (str12 != null) {
                    wr wrVar = wr.a;
                    strA = wr.a(str12, "");
                } else {
                    strA = wr.b.g;
                }
                vr vrVarA = vr.a(vrVar, null, str3, str5, str7, str9, str11, strA, 1);
                if (vrVarA.equals(wr.b)) {
                    return;
                }
                wr.b = vrVarA;
                for (Function0 function0 : wr.c) {
                    try {
                        px8 px8Var = Result.Companion;
                        function0.invoke();
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void c(String str) {
        wr wrVar = wr.a;
        xo xoVar = new xo(2);
        synchronized (wrVar) {
            if (str == null) {
                str = "";
            }
            try {
                if (str.length() <= 256) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= str.length()) {
                            byte[] bytes = str.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            if (bytes.length > 256) {
                                break;
                            }
                            vr vrVar = (vr) xoVar.invoke(wr.b, str);
                            if (vrVar.equals(wr.b)) {
                                return;
                            }
                            wr.b = vrVar;
                            for (Function0 function0 : wr.c) {
                                try {
                                    px8 px8Var = Result.Companion;
                                    function0.invoke();
                                    Result.m806constructorimpl(Unit.a);
                                } catch (Throwable th) {
                                    px8 px8Var2 = Result.Companion;
                                    Result.m806constructorimpl(new Result.Failure(th));
                                }
                            }
                            return;
                        }
                        if (Character.isISOControl(str.charAt(i2))) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final lk6 d(String str, ub1 ub1Var) {
        pq pqVar;
        ll4 ll4Var = ll4.c;
        zb7 zb7Var = fi4.g;
        a aVar = zb7Var != null ? zb7Var.a : null;
        ClientAPMConfig clientAPMConfig = aVar != null ? aVar.r : null;
        if (clientAPMConfig != null && clientAPMConfig.getEnabled() && clientAPMConfig.getStabilityConfig().getAnrEnabled()) {
            Map map = (Map) ub1Var.invoke();
            zb7 zb7Var2 = fi4.g;
            a aVar2 = zb7Var2 != null ? zb7Var2.a : null;
            if (aVar2 != null && aVar2.q.c && (pqVar = aVar2.m) != null) {
                return new b(map, new js(aVar2, (com.crazymaple.apm.runtime.capability.a) pqVar.b, str));
            }
        }
        return ll4Var;
    }
}
