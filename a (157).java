package androidx.datastore.core;

import defpackage.j2b;
import defpackage.m55;
import defpackage.nd3;
import defpackage.yx4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006f->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x008c -> B:25:0x006f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008f -> B:25:0x006f). Please report as a decompilation issue!!! */
    public static final Object a(a aVar, List list, yx4 yx4Var, ContinuationImpl continuationImpl) throws Throwable {
        DataMigrationInitializer$Companion$runMigrations$1 dataMigrationInitializer$Companion$runMigrations$1;
        List list2;
        Iterator it;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        Function1 function1;
        aVar.getClass();
        if (continuationImpl instanceof DataMigrationInitializer$Companion$runMigrations$1) {
            dataMigrationInitializer$Companion$runMigrations$1 = (DataMigrationInitializer$Companion$runMigrations$1) continuationImpl;
            int i2 = dataMigrationInitializer$Companion$runMigrations$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataMigrationInitializer$Companion$runMigrations$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(aVar, continuationImpl);
            }
        } else {
            dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(aVar, continuationImpl);
        }
        Object obj = dataMigrationInitializer$Companion$runMigrations$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dataMigrationInitializer$Companion$runMigrations$1.label;
        if (i3 != 0) {
            if (i3 == 1) {
                list2 = (List) dataMigrationInitializer$Companion$runMigrations$1.L$0;
                kotlin.b.b(obj);
            } else {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = (Iterator) dataMigrationInitializer$Companion$runMigrations$1.L$1;
                ref$ObjectRef = (Ref$ObjectRef) dataMigrationInitializer$Companion$runMigrations$1.L$0;
                try {
                    kotlin.b.b(obj);
                } catch (Throwable th2) {
                    T t = ref$ObjectRef.element;
                    if (t == 0) {
                        ref$ObjectRef.element = th2;
                    } else {
                        nd3.a((Throwable) t, th2);
                    }
                }
            }
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                dataMigrationInitializer$Companion$runMigrations$1.L$0 = ref$ObjectRef;
                dataMigrationInitializer$Companion$runMigrations$1.L$1 = it;
                dataMigrationInitializer$Companion$runMigrations$1.label = 2;
                if (function1.invoke(dataMigrationInitializer$Companion$runMigrations$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            th = (Throwable) ref$ObjectRef.element;
            if (th == null) {
                return Unit.a;
            }
            throw th;
        }
        kotlin.b.b(obj);
        ArrayList arrayList = new ArrayList();
        DataMigrationInitializer$Companion$runMigrations$2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(list, arrayList, null);
        dataMigrationInitializer$Companion$runMigrations$1.L$0 = arrayList;
        dataMigrationInitializer$Companion$runMigrations$1.label = 1;
        if (((c) yx4Var).a(dataMigrationInitializer$Companion$runMigrations$2, dataMigrationInitializer$Companion$runMigrations$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        list2 = arrayList;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        it = list2.iterator();
        ref$ObjectRef = ref$ObjectRef2;
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            dataMigrationInitializer$Companion$runMigrations$1.L$0 = ref$ObjectRef;
            dataMigrationInitializer$Companion$runMigrations$1.L$1 = it;
            dataMigrationInitializer$Companion$runMigrations$1.label = 2;
            if (function1.invoke(dataMigrationInitializer$Companion$runMigrations$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        th = (Throwable) ref$ObjectRef.element;
        if (th == null) {
            return Unit.a;
        }
        throw th;
    }
}
