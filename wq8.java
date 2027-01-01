package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.reflect.KClass;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class wq8 {
    public static final xq8 a;
    public static final KClass[] b;

    static {
        xq8 xq8Var = null;
        try {
            xq8Var = (xq8) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (xq8Var == null) {
            xq8Var = new xq8();
        }
        a = xq8Var;
        b = new KClass[0];
    }

    public static c81 a(Class cls) {
        a.getClass();
        return new c81(cls);
    }

    public static ema b(ema emaVar) {
        a.getClass();
        return new ema(emaVar.getClassifier(), emaVar.getArguments(), emaVar.c(), emaVar.b() | 2);
    }

    public static ema c(Class cls) {
        c81 c81VarA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        return new ema(c81VarA, list, false);
    }

    public static ema d(Class cls, KTypeProjection kTypeProjection) {
        c81 c81VarA = a(cls);
        List listSingletonList = Collections.singletonList(kTypeProjection);
        a.getClass();
        return new ema(c81VarA, listSingletonList, false);
    }

    public static ema e(Class cls, KTypeProjection... kTypeProjectionArr) {
        c81 c81VarA = a(cls);
        List listN = oz.N(kTypeProjectionArr);
        a.getClass();
        return new ema(c81VarA, listN, false);
    }

    public static ema f(KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        c81 c81VarA = a(Map.class);
        List listAsList = Arrays.asList(kTypeProjection, kTypeProjection2);
        a.getClass();
        return new ema(c81VarA, listAsList, false);
    }
}
