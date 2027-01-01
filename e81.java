package defpackage;

import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e81 implements lc9, xk7 {
    public final f81 a = new f81();
    public final x44 b;

    public e81(Function1 function1) {
        this.b = function1;
    }

    @Override // defpackage.xk7
    public Object c(KClass kClass, ArrayList arrayList) {
        Object objH;
        Object obj = this.a.get(rv.H(kClass));
        obj.getClass();
        yr6 yr6Var = (yr6) obj;
        Object wk7Var = yr6Var.reference.get();
        if (wk7Var == null) {
            synchronized (yr6Var) {
                wk7Var = yr6Var.reference.get();
                if (wk7Var == null) {
                    wk7Var = new wk7();
                    yr6Var.reference = new SoftReference<>(wk7Var);
                }
            }
        }
        wk7 wk7Var2 = (wk7) wk7Var;
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(new hl5((KType) obj2));
        }
        ConcurrentHashMap concurrentHashMap = wk7Var2.a;
        Object obj3 = concurrentHashMap.get(arrayList2);
        if (obj3 == null) {
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl((KSerializer) ((Function2) this.b).invoke(kClass, arrayList));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result resultM805boximpl = Result.m805boximpl(objH);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList2, resultM805boximpl);
            obj3 = objPutIfAbsent == null ? resultM805boximpl : objPutIfAbsent;
        }
        obj3.getClass();
        return ((Result) obj3).getValue();
    }

    @Override // defpackage.lc9
    public KSerializer d(KClass kClass) {
        Object obj = this.a.get(rv.H(kClass));
        obj.getClass();
        yr6 yr6Var = (yr6) obj;
        Object ox0Var = yr6Var.reference.get();
        if (ox0Var == null) {
            synchronized (yr6Var) {
                ox0Var = yr6Var.reference.get();
                if (ox0Var == null) {
                    ox0Var = new ox0((KSerializer) ((Function1) this.b).invoke(kClass));
                    yr6Var.reference = new SoftReference<>(ox0Var);
                }
            }
        }
        return ((ox0) ox0Var).a;
    }

    public e81(Function2 function2) {
        this.b = function2;
    }
}
