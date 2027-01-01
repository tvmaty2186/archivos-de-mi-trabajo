package com.crazymaple.apm.stability;

import defpackage.c35;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.ez9;
import defpackage.jg8;
import defpackage.kn5;
import defpackage.lm4;
import defpackage.lz;
import defpackage.nq;
import defpackage.oz;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean a(Ref$ObjectRef ref$ObjectRef, nq nqVar, LinkedHashMap linkedHashMap, Function0 function0, long j) {
        T t;
        if (!((Boolean) nqVar.invoke()).booleanValue()) {
            t = "window_ended";
        } else if (linkedHashMap.size() >= 32) {
            t = "thread_limit";
        } else {
            if (((Number) function0.invoke()).longValue() < j) {
                return true;
            }
            t = "time_budget";
        }
        ref$ObjectRef.element = t;
        return false;
    }

    public static final boolean b(HashSet hashSet, Function1 function1, nq nqVar, Ref$ObjectRef ref$ObjectRef, LinkedHashMap linkedHashMap, Function0 function0, long j, Thread thread) {
        if (!hashSet.add(Long.valueOf(thread.getId()))) {
            return true;
        }
        if (!a(ref$ObjectRef, nqVar, linkedHashMap, function0, j)) {
            return false;
        }
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) function1.invoke(thread);
        if (!((Boolean) nqVar.invoke()).booleanValue()) {
            ref$ObjectRef.element = "window_ended";
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(thread.getId());
        sb.append(':');
        String name = thread.getName();
        name.getClass();
        sb.append(ez9.K(64, name));
        String string = sb.toString();
        List listK = oz.K(32, stackTraceElementArr);
        ArrayList arrayList = new ArrayList(dd1.o(listK, 10));
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            String string2 = ((StackTraceElement) it.next()).toString();
            string2.getClass();
            arrayList.add(ez9.K(96, string2));
        }
        linkedHashMap.put(string, arrayList);
        return true;
    }

    public static final boolean c(Thread[] threadArr, Function2 function2, Ref$ObjectRef ref$ObjectRef, nq nqVar, LinkedHashMap linkedHashMap, Function0 function0, long j, HashSet hashSet, Function1 function1, ThreadGroup threadGroup) {
        Ref$ObjectRef ref$ObjectRef2;
        if (a(ref$ObjectRef, nqVar, linkedHashMap, function0, j)) {
            lz.m(0, threadArr.length, null, threadArr);
            int iD = jg8.d(((Number) function2.invoke(threadGroup, threadArr)).intValue(), 0, threadArr.length);
            if (iD == threadArr.length) {
                ref$ObjectRef2 = ref$ObjectRef;
                ref$ObjectRef2.element = "enumeration_limit";
            } else {
                ref$ObjectRef2 = ref$ObjectRef;
            }
            Iterator it = cd1.i(Boolean.FALSE, Boolean.TRUE).iterator();
            while (it.hasNext()) {
                boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                int i2 = 0;
                while (i2 < iD) {
                    Thread thread = threadArr[i2];
                    if (thread == null || thread.isDaemon() != zBooleanValue || b(hashSet, function1, nqVar, ref$ObjectRef2, linkedHashMap, function0, j, thread)) {
                        i2++;
                        ref$ObjectRef2 = ref$ObjectRef;
                    }
                }
                ref$ObjectRef2 = ref$ObjectRef;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kn5 d(Thread thread, nq nqVar) {
        LagThreadSnapshot$capture$1 lagThreadSnapshot$capture$1 = LagThreadSnapshot$capture$1.INSTANCE;
        lm4 lm4Var = new lm4(3);
        c35 c35Var = new c35(4);
        thread.getClass();
        lagThreadSnapshot$capture$1.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet();
        long jLongValue = 50 + ((Number) lagThreadSnapshot$capture$1.invoke()).longValue();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "bounded_snapshot";
        if (!b(hashSet, c35Var, nqVar, ref$ObjectRef, linkedHashMap, lagThreadSnapshot$capture$1, jLongValue, thread)) {
            return new kn5((String) ref$ObjectRef.element, linkedHashMap);
        }
        ThreadGroup threadGroup = thread.getThreadGroup();
        if (threadGroup == null) {
            return new kn5("group_unavailable", linkedHashMap);
        }
        Thread[] threadArr = new Thread[128];
        if (!c(threadArr, lm4Var, ref$ObjectRef, nqVar, linkedHashMap, lagThreadSnapshot$capture$1, jLongValue, hashSet, c35Var, threadGroup)) {
            return new kn5((String) ref$ObjectRef.element, linkedHashMap);
        }
        while (true) {
            ThreadGroup parent = threadGroup.getParent();
            if (parent == null) {
                break;
            }
            threadGroup = parent;
        }
        if (threadGroup != threadGroup) {
            c(threadArr, lm4Var, ref$ObjectRef, nqVar, linkedHashMap, lagThreadSnapshot$capture$1, jLongValue, hashSet, c35Var, threadGroup);
        }
        return new kn5((String) ref$ObjectRef.element, linkedHashMap);
    }
}
