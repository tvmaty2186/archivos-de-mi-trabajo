package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import com.newleaf.app.android.victor.launch.StartupExtensionException;
import com.newleaf.app.android.victor.launch.StartupState;
import h.e;
import h.f;
import h.g;
import h.k;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class dx {
    public static volatile dx q;
    public volatile boolean e;
    public volatile boolean f;
    public final Context l;
    public final Object m;
    public final Object n;
    public volatile Mutex o;
    public static volatile py5 p = new py5(1, w3a.n, o00.j);
    public static final Object r = new Object();
    public final Function1 a = new cb(20);
    public final wt8 b = new wt8(1);
    public final AtomicReference c = new AtomicReference();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final tu9 g = new tu9();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final py5 f2646h = new py5(19);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f2647i = new ConcurrentHashMap();
    public final CopyOnWriteArraySet j = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet k = new CopyOnWriteArraySet();

    public dx(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.l = applicationContext;
        this.m = new Object();
        this.n = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(dx dxVar, String str, Class cls, f fVar, ContinuationImpl continuationImpl) {
        k kVar;
        int iIdentityHashCode;
        int i2;
        Throwable th;
        String str2;
        dxVar.getClass();
        if (continuationImpl instanceof k) {
            kVar = (k) continuationImpl;
            int i3 = kVar.f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kVar.f = i3 - Integer.MIN_VALUE;
            } else {
                kVar = new k(dxVar, continuationImpl);
            }
        } else {
            kVar = new k(dxVar, continuationImpl);
        }
        Object obj = kVar.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = kVar.f;
        if (i4 != 0) {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = kVar.c;
            iIdentityHashCode = kVar.b;
            str2 = kVar.a;
            try {
                b.b(obj);
                if (i2 != 0) {
                    Trace.endAsyncSection(str2, iIdentityHashCode);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (i2 != 0) {
                    Trace.endAsyncSection(str2, iIdentityHashCode);
                }
                throw th;
            }
        }
        b.b(obj);
        iIdentityHashCode = System.identityHashCode(cls);
        int i5 = Build.VERSION.SDK_INT >= 29 ? 1 : 0;
        if (i5 != 0) {
            Trace.beginAsyncSection(str, iIdentityHashCode);
        }
        try {
            kVar.a = str;
            kVar.b = iIdentityHashCode;
            kVar.c = i5;
            kVar.f = 1;
            Object objInvoke = fVar.invoke(kVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i5;
            obj = objInvoke;
            str2 = str;
            if (i2 != 0) {
                Trace.endAsyncSection(str2, iIdentityHashCode);
            }
            return obj;
        } catch (Throwable th3) {
            i2 = i5;
            th = th3;
            str2 = str;
            if (i2 != 0) {
                Trace.endAsyncSection(str2, iIdentityHashCode);
            }
            throw th;
        }
    }

    public final Object a(Class cls, HashSet hashSet) {
        boolean z;
        Trace.beginSection("Startup::".concat(cls.getSimpleName()));
        try {
            if (hashSet.contains(cls)) {
                throw new IllegalArgumentException(("Cannot initialize " + cls.getName() + ". Cycle detected.").toString());
            }
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = true;
            ConcurrentHashMap concurrentHashMap = this.f2647i;
            Object objCreate = concurrentHashMap.get(cls);
            if (objCreate == null) {
                if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
                    throw new StartupExtensionException("Cannot initialize " + cls.getName() + ": expected a concrete class but got an abstract class or interface.");
                }
                hashSet.add(cls);
                try {
                    Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    objNewInstance.getClass();
                    uu9 uu9Var = (uu9) objNewInstance;
                    ref$BooleanRef.element = true;
                    List listDependencies = uu9Var.dependencies();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listDependencies) {
                        if (!this.f2647i.containsKey((Class) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        a((Class) obj2, hashSet);
                    }
                    fi4 fi4Var = pu9.a;
                    pu9.a.q("Initializing " + cls.getName());
                    long jNanoTime = System.nanoTime();
                    try {
                        objCreate = uu9Var.create(this.l);
                        z = true;
                        try {
                            pu9.a.q("Initialized " + cls.getName());
                            this.f2646h.E(new qu9(cls.getSimpleName(), (System.nanoTime() - jNanoTime) / 1000000, false, true, false));
                            hashSet.remove(cls);
                            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objCreate);
                            if (objPutIfAbsent != null) {
                                objCreate = objPutIfAbsent;
                            }
                        } catch (Throwable th) {
                            th = th;
                            this.f2646h.E(new qu9(cls.getSimpleName(), (System.nanoTime() - jNanoTime) / 1000000, false, z, false));
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = false;
                    }
                } catch (Throwable th3) {
                    try {
                        throw new StartupExtensionException(th3);
                    } catch (Throwable th4) {
                        hashSet.remove(cls);
                        throw th4;
                    }
                }
            }
            if (!ref$BooleanRef.element) {
                this.f2647i.remove(cls);
            }
            Trace.endSection();
            return objCreate;
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0270  */
    /* JADX WARN: Code duplicated, block: B:133:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[LOOP:0: B:122:0x0104->B:135:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x010a A[Catch: all -> 0x0128, CancellationException -> 0x012b, TryCatch #14 {CancellationException -> 0x012b, all -> 0x0128, blocks: (B:49:0x0104, B:51:0x010a, B:58:0x012e, B:59:0x013d, B:61:0x0143, B:63:0x0150, B:64:0x0154, B:66:0x015b, B:67:0x0167), top: B:122:0x0104 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0143 A[Catch: all -> 0x0128, CancellationException -> 0x012b, TryCatch #14 {CancellationException -> 0x012b, all -> 0x0128, blocks: (B:49:0x0104, B:51:0x010a, B:58:0x012e, B:59:0x013d, B:61:0x0143, B:63:0x0150, B:64:0x0154, B:66:0x015b, B:67:0x0167), top: B:122:0x0104 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x015b A[Catch: all -> 0x0128, CancellationException -> 0x012b, LOOP:2: B:65:0x0159->B:66:0x015b, LOOP_END, TryCatch #14 {CancellationException -> 0x012b, all -> 0x0128, blocks: (B:49:0x0104, B:51:0x010a, B:58:0x012e, B:59:0x013d, B:61:0x0143, B:63:0x0150, B:64:0x0154, B:66:0x015b, B:67:0x0167), top: B:122:0x0104 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    public final Object b(Class cls, Set set, ContinuationImpl continuationImpl) throws StartupExtensionException {
        e eVar;
        ?? r2;
        Ref$BooleanRef ref$BooleanRef;
        ou9 ou9Var;
        long j;
        dx dxVar;
        Iterator it;
        Ref$BooleanRef ref$BooleanRef2;
        Set set2;
        Class cls2;
        ConcurrentMap concurrentMap;
        ConcurrentHashMap concurrentHashMap;
        ArrayList arrayList;
        int size;
        int i2;
        long jNanoTime;
        dx dxVar2;
        Class cls3;
        long j2;
        boolean z;
        Object objS;
        Set set3;
        Ref$BooleanRef ref$BooleanRef3;
        ?? r3;
        ConcurrentMap concurrentMap2;
        Class cls4;
        boolean z2;
        Class cls5;
        dx dxVar3;
        ?? r14;
        Class cls6;
        dx dxVar4;
        Object objPutIfAbsent;
        ?? r15;
        dx dxVar5 = this;
        Class cls7 = cls;
        Set set4 = set;
        if (continuationImpl instanceof e) {
            eVar = (e) continuationImpl;
            int i3 = eVar.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.k = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(dxVar5, continuationImpl);
            }
        } else {
            eVar = new e(dxVar5, continuationImpl);
        }
        ?? r4 = eVar.f2899i;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = eVar.k;
        boolean z3 = true;
        try {
            try {
                if (i4 == 0) {
                    b.b(r4);
                    if (set4.contains(cls7)) {
                        gx8.l("Cannot initialize ", cls7.getName(), ". Cycle detected.");
                        return null;
                    }
                    ref$BooleanRef = new Ref$BooleanRef();
                    ref$BooleanRef.element = true;
                    ConcurrentHashMap concurrentHashMap2 = dxVar5.f2647i;
                    Object obj = concurrentHashMap2.get(cls7);
                    if (obj == null) {
                        if (cls7.isInterface() || Modifier.isAbstract(cls7.getModifiers())) {
                            dxVar4 = dxVar5;
                            cls6 = cls7;
                            r14 = obj;
                            dxVar4 = dxVar5;
                            cls6 = cls7;
                            r14 = obj;
                            throw new StartupExtensionException("Cannot initialize " + cls7.getName() + ": expected a concrete class but got an abstract class or interface.");
                        }
                        dxVar4 = dxVar5;
                        cls6 = cls7;
                        r14 = obj;
                        set4.add(cls7);
                        try {
                            Object objNewInstance = cls7.getDeclaredConstructor(null).newInstance(null);
                            ((ou9) objNewInstance).getClass();
                            ou9Var = (ou9) objNewInstance;
                            ou9Var.getClass();
                            ref$BooleanRef.element = ou9Var.d();
                            EmptyList emptyListDependencies = ou9Var.dependencies();
                            ConcurrentHashMap concurrentHashMap3 = dxVar5.f2647i;
                            j = 1000000;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : emptyListDependencies) {
                                if (!concurrentHashMap3.containsKey((Class) obj2)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            dxVar = dxVar5;
                            it = arrayList2.iterator();
                            ref$BooleanRef2 = ref$BooleanRef;
                            set2 = set4;
                            cls2 = cls7;
                            concurrentMap = concurrentHashMap2;
                            while (it.hasNext()) {
                                cls4 = (Class) it.next();
                                eVar.a = dxVar;
                                eVar.b = cls2;
                                eVar.c = set2;
                                eVar.d = ref$BooleanRef2;
                                eVar.e = concurrentMap;
                                eVar.f = ou9Var;
                                eVar.g = it;
                                eVar.k = 1;
                                if (dxVar.b(cls4, set2, eVar) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            List listB = ou9Var.b();
                            concurrentHashMap = dxVar.f2647i;
                            arrayList = new ArrayList();
                            for (Object obj3 : listB) {
                                if (!concurrentHashMap.containsKey((Class) obj3)) {
                                    arrayList.add(obj3);
                                }
                            }
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj4 = arrayList.get(i2);
                                i2++;
                                dxVar.g((Class) obj4);
                            }
                            fi4 fi4Var = pu9.a;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Initializing ");
                            sb.append(cls2.getName());
                            fi4 fi4Var2 = pu9.a;
                            jNanoTime = System.nanoTime();
                            u82 u82VarA = ou9Var.a();
                            g gVar = new g(dxVar, cls2, ou9Var, null);
                            eVar.a = dxVar;
                            eVar.b = cls2;
                            eVar.c = set2;
                            eVar.d = ref$BooleanRef2;
                            eVar.e = concurrentMap;
                            eVar.f = null;
                            eVar.g = null;
                            eVar.f2898h = jNanoTime;
                            eVar.k = 2;
                            objS = ki1.S(u82VarA, gVar, eVar);
                            if (objS != coroutine_suspended) {
                                set3 = set2;
                                ref$BooleanRef3 = ref$BooleanRef2;
                                r3 = objS;
                                concurrentMap2 = concurrentMap;
                                dxVar = dxVar;
                                cls2 = cls2;
                                fi4 fi4Var3 = pu9.a;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Initialized ");
                                sb2.append(cls2.getName());
                                fi4 fi4Var4 = pu9.a;
                                dxVar.f2646h.E(new qu9(cls2.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, true, false));
                                set3.remove(cls2);
                                objPutIfAbsent = concurrentMap2.putIfAbsent(cls2, r3);
                                if (objPutIfAbsent == null) {
                                    r15 = r3;
                                } else {
                                    r15 = objPutIfAbsent;
                                }
                                dxVar4 = dxVar;
                                cls6 = cls2;
                                ref$BooleanRef = ref$BooleanRef3;
                                r14 = r15;
                            }
                            return coroutine_suspended;
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            r2 = cls7;
                            fi4 fi4Var5 = pu9.a;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Error initializing ");
                            sb3.append(r2.getName());
                            sb3.append(": ");
                            sb3.append(th.getMessage());
                            fi4 fi4Var6 = pu9.a;
                            throw new StartupExtensionException(th);
                        }
                    }
                    dxVar4 = dxVar5;
                    cls6 = cls7;
                    r14 = obj;
                    if (!ref$BooleanRef.element) {
                        dxVar4.f2647i.remove(cls6);
                    }
                    return r14;
                }
                if (i4 != 1) {
                    if (i4 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = eVar.f2898h;
                    ConcurrentMap concurrentMap3 = eVar.e;
                    ref$BooleanRef3 = eVar.d;
                    Set set5 = eVar.c;
                    cls3 = eVar.b;
                    dxVar2 = eVar.a;
                    try {
                        b.b(r4);
                        jNanoTime = j2;
                        dxVar = dxVar2;
                        cls2 = cls3;
                        j = 1000000;
                        concurrentMap2 = concurrentMap3;
                        r3 = r4;
                        set3 = set5;
                        try {
                            fi4 fi4Var7 = pu9.a;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("Initialized ");
                            sb4.append(cls2.getName());
                            fi4 fi4Var8 = pu9.a;
                            dxVar.f2646h.E(new qu9(cls2.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, true, false));
                            set3.remove(cls2);
                            objPutIfAbsent = concurrentMap2.putIfAbsent(cls2, r3);
                            if (objPutIfAbsent == null) {
                                r15 = r3;
                            } else {
                                r15 = objPutIfAbsent;
                            }
                            dxVar4 = dxVar;
                            cls6 = cls2;
                            ref$BooleanRef = ref$BooleanRef3;
                            r14 = r15;
                            dxVar4 = dxVar5;
                            cls6 = cls7;
                            r14 = obj;
                            if (!ref$BooleanRef.element) {
                                dxVar4.f2647i.remove(cls6);
                            }
                            return r14;
                        } catch (CancellationException e2) {
                            e = e2;
                            dxVar2 = dxVar;
                            cls3 = cls2;
                            z = true;
                            j2 = jNanoTime;
                            try {
                                throw e;
                            } catch (Throwable th2) {
                                th = th2;
                                jNanoTime = j2;
                                dxVar3 = dxVar2;
                                cls5 = cls3;
                                z2 = z3;
                                z3 = z;
                                dxVar3.f2646h.E(new qu9(cls5.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, z3, z2));
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z2 = false;
                            dxVar3 = dxVar;
                            cls5 = cls2;
                            dxVar3.f2646h.E(new qu9(cls5.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, z3, z2));
                            throw th;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        z = false;
                        j = 1000000;
                        dxVar2 = dxVar2;
                        cls3 = cls3;
                        throw e;
                    } catch (Throwable th4) {
                        th = th4;
                        z = false;
                        z3 = false;
                        j = 1000000;
                        jNanoTime = j2;
                        dxVar3 = dxVar2;
                        cls5 = cls3;
                        z2 = z3;
                        z3 = z;
                        dxVar3.f2646h.E(new qu9(cls5.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, z3, z2));
                        throw th;
                    }
                }
                it = eVar.g;
                ou9 ou9Var2 = eVar.f;
                ConcurrentMap concurrentMap4 = eVar.e;
                Ref$BooleanRef ref$BooleanRef4 = eVar.d;
                Set set6 = eVar.c;
                Class cls8 = eVar.b;
                dx dxVar6 = eVar.a;
                try {
                    b.b(r4);
                    ref$BooleanRef2 = ref$BooleanRef4;
                    set2 = set6;
                    j = 1000000;
                    ou9Var = ou9Var2;
                    concurrentMap = concurrentMap4;
                    cls2 = cls8;
                    dxVar = dxVar6;
                    try {
                        while (it.hasNext()) {
                            try {
                                cls4 = (Class) it.next();
                                eVar.a = dxVar;
                                eVar.b = cls2;
                                eVar.c = set2;
                                eVar.d = ref$BooleanRef2;
                                eVar.e = concurrentMap;
                                eVar.f = ou9Var;
                                eVar.g = it;
                                eVar.k = 1;
                                if (dxVar.b(cls4, set2, eVar) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } catch (CancellationException e4) {
                                throw e4;
                            } catch (Throwable th5) {
                                th = th5;
                                r2 = cls2;
                                fi4 fi4Var9 = pu9.a;
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("Error initializing ");
                                sb5.append(r2.getName());
                                sb5.append(": ");
                                sb5.append(th.getMessage());
                                fi4 fi4Var10 = pu9.a;
                                throw new StartupExtensionException(th);
                            }
                        }
                        g gVar2 = new g(dxVar, cls2, ou9Var, null);
                        eVar.a = dxVar;
                        eVar.b = cls2;
                        eVar.c = set2;
                        eVar.d = ref$BooleanRef2;
                        eVar.e = concurrentMap;
                        eVar.f = null;
                        eVar.g = null;
                        eVar.f2898h = jNanoTime;
                        eVar.k = 2;
                        objS = ki1.S(u82VarA, gVar2, eVar);
                        if (objS != coroutine_suspended) {
                            set3 = set2;
                            ref$BooleanRef3 = ref$BooleanRef2;
                            r3 = objS;
                            concurrentMap2 = concurrentMap;
                            dxVar = dxVar;
                            cls2 = cls2;
                            fi4 fi4Var11 = pu9.a;
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append("Initialized ");
                            sb6.append(cls2.getName());
                            fi4 fi4Var12 = pu9.a;
                            dxVar.f2646h.E(new qu9(cls2.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, true, false));
                            set3.remove(cls2);
                            objPutIfAbsent = concurrentMap2.putIfAbsent(cls2, r3);
                            if (objPutIfAbsent == null) {
                                r15 = r3;
                            } else {
                                r15 = objPutIfAbsent;
                            }
                            dxVar4 = dxVar;
                            cls6 = cls2;
                            ref$BooleanRef = ref$BooleanRef3;
                            r14 = r15;
                            dxVar4 = dxVar5;
                            cls6 = cls7;
                            r14 = obj;
                            if (!ref$BooleanRef.element) {
                                dxVar4.f2647i.remove(cls6);
                            }
                            return r14;
                        }
                        return coroutine_suspended;
                    } catch (CancellationException e5) {
                        e = e5;
                        dxVar2 = dxVar;
                        cls3 = cls2;
                        j2 = jNanoTime;
                        z = false;
                        throw e;
                    } catch (Throwable th6) {
                        th = th6;
                        z3 = false;
                        z2 = false;
                        dxVar3 = dxVar;
                        cls5 = cls2;
                        dxVar3.f2646h.E(new qu9(cls5.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, z3, z2));
                        throw th;
                    }
                    List listB2 = ou9Var.b();
                    concurrentHashMap = dxVar.f2647i;
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (!concurrentHashMap.containsKey((Class) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj5 = arrayList.get(i2);
                        i2++;
                        dxVar.g((Class) obj5);
                    }
                    fi4 fi4Var13 = pu9.a;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("Initializing ");
                    sb7.append(cls2.getName());
                    fi4 fi4Var14 = pu9.a;
                    jNanoTime = System.nanoTime();
                    u82 u82VarA2 = ou9Var.a();
                } catch (CancellationException e6) {
                    throw e6;
                } catch (Throwable th7) {
                    th = th7;
                    r2 = cls8;
                    fi4 fi4Var15 = pu9.a;
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("Error initializing ");
                    sb8.append(r2.getName());
                    sb8.append(": ");
                    sb8.append(th.getMessage());
                    fi4 fi4Var16 = pu9.a;
                    throw new StartupExtensionException(th);
                }
                dxVar3.f2646h.E(new qu9(cls5.getSimpleName(), (System.nanoTime() - jNanoTime) / j, true, z3, z2));
                throw th;
            } catch (Throwable th8) {
                r4.remove(set4);
                throw th8;
            }
        } catch (CancellationException e7) {
            throw e7;
        } catch (Throwable th9) {
            th = th9;
            r2 = set4;
        }
    }

    public final void c(Bundle bundle) throws StartupExtensionException {
        Iterable iterableD;
        CopyOnWriteArraySet copyOnWriteArraySet = this.k;
        Set<String> setKeySet = bundle.keySet();
        setKeySet.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (Intrinsics.b(bundle.getString((String) obj), "async-initializer")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            Class<?> cls = null;
            if (i2 >= size) {
                break;
            }
            Object obj2 = arrayList.get(i2);
            i2++;
            String str = (String) obj2;
            try {
                Class<?> cls2 = Class.forName(str, false, this.l.getClassLoader());
                if (!ou9.class.isAssignableFrom(cls2)) {
                    cls2 = null;
                }
                if (cls2 != null) {
                    fi4 fi4Var = pu9.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Discovered ");
                    sb.append(str);
                    fi4 fi4Var2 = pu9.a;
                    cls = cls2;
                }
                if (cls != null) {
                    arrayList2.add(cls);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupExtensionException(e);
            }
        }
        copyOnWriteArraySet.addAll(arrayList2);
        l8c l8cVar = (l8c) p.c;
        if (l8cVar instanceof o00) {
            iterableD = this.k;
        } else {
            if (!(l8cVar instanceof p00)) {
                l2c.g();
                return;
            }
            CopyOnWriteArraySet<Class> copyOnWriteArraySet2 = this.k;
            copyOnWriteArraySet2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Class cls3 : copyOnWriteArraySet2) {
                if (linkedHashMap.get(cls3) == null) {
                    linkedHashMap.put(cls3, 0);
                }
                if (linkedHashMap2.get(cls3) == null) {
                    linkedHashMap2.put(cls3, new ArrayList());
                }
                ou9 ou9Var = (ou9) cls3.getDeclaredConstructor(null).newInstance(null);
                ou9Var.getClass();
                EmptyList emptyListDependencies = ou9Var.dependencies();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : emptyListDependencies) {
                    if (copyOnWriteArraySet2.contains((Class) obj3)) {
                        arrayList3.add(obj3);
                    }
                }
                int size2 = arrayList3.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList3.get(i3);
                    i3++;
                    Class cls4 = (Class) obj4;
                    linkedHashSet.add(cls4);
                    Object arrayList4 = linkedHashMap2.get(cls4);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap2.put(cls4, arrayList4);
                    }
                    ((List) arrayList4).add(cls3);
                    Integer num = (Integer) linkedHashMap.get(cls3);
                    linkedHashMap.put(cls3, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    if (linkedHashMap.get(cls4) == null) {
                        linkedHashMap.put(cls4, 0);
                    }
                }
            }
            iy iyVar = new iy();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Number) entry.getValue()).intValue() == 0) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap3.keySet().iterator();
            while (it.hasNext()) {
                iyVar.addLast((Class) it.next());
            }
            ArrayList arrayList5 = new ArrayList();
            while (!iyVar.isEmpty()) {
                Class cls5 = (Class) iyVar.removeFirst();
                arrayList5.add(cls5);
                List<Class> list = (List) linkedHashMap2.get(cls5);
                if (list != null) {
                    for (Class cls6 : list) {
                        Integer num2 = (Integer) linkedHashMap.get(cls6);
                        int iIntValue = (num2 != null ? num2.intValue() : 1) - 1;
                        linkedHashMap.put(cls6, Integer.valueOf(iIntValue));
                        if (iIntValue == 0) {
                            iyVar.addLast(cls6);
                        }
                    }
                }
            }
            if (arrayList5.size() != copyOnWriteArraySet2.size()) {
                throw new StartupExtensionException(ij6.h(']', "Cycle detected in async initializers: [", CollectionsKt.U(dg9.d(copyOnWriteArraySet2, CollectionsKt.t0(arrayList5)), ", ", null, null, new cb(22), 30)));
            }
            iterableD = dg9.d(copyOnWriteArraySet2, linkedHashSet);
        }
        List listQ0 = CollectionsKt.q0(iterableD);
        listQ0.getClass();
        List listQ1 = CollectionsKt.q0(listQ0);
        this.e = true;
        this.f = !listQ1.isEmpty();
        if (this.f) {
            this.g.a(StartupState.IN_PROGRESS);
        }
        try {
            this.a.invoke(new ae(18, this, listQ1));
        } catch (Throwable th) {
            this.g.a(StartupState.ERROR);
            wt8 wt8Var = this.b;
            wt8Var.getClass();
            wt8Var.b(null, th);
            throw th;
        }
    }

    public final void e(Bundle bundle) throws StartupExtensionException {
        List listQ0;
        CopyOnWriteArraySet copyOnWriteArraySet = this.j;
        Set<String> setKeySet = bundle.keySet();
        setKeySet.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (Intrinsics.b(bundle.getString((String) obj), "sync-initializer")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            Class<?> cls = null;
            if (i2 >= size) {
                break;
            }
            Object obj2 = arrayList.get(i2);
            i2++;
            String str = (String) obj2;
            try {
                Class<?> cls2 = Class.forName(str, false, this.l.getClassLoader());
                if (!uu9.class.isAssignableFrom(cls2)) {
                    cls2 = null;
                }
                if (cls2 != null) {
                    fi4 fi4Var = pu9.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Discovered ");
                    sb.append(str);
                    fi4 fi4Var2 = pu9.a;
                    cls = cls2;
                }
                if (cls != null) {
                    arrayList2.add(cls);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupExtensionException(e);
            }
        }
        copyOnWriteArraySet.addAll(arrayList2);
        r32 r32Var = (r32) p.b;
        if (r32Var instanceof w3a) {
            listQ0 = CollectionsKt.q0(this.j);
        } else {
            if (!(r32Var instanceof x3a)) {
                l2c.g();
                return;
            }
            CopyOnWriteArraySet<Class> copyOnWriteArraySet2 = this.j;
            copyOnWriteArraySet2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Class cls3 : copyOnWriteArraySet2) {
                if (linkedHashMap.get(cls3) == null) {
                    linkedHashMap.put(cls3, 0);
                }
                if (linkedHashMap2.get(cls3) == null) {
                    linkedHashMap2.put(cls3, new ArrayList());
                }
                uu9 uu9Var = (uu9) cls3.getDeclaredConstructor(null).newInstance(null);
                uu9Var.getClass();
                List listDependencies = uu9Var.dependencies();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listDependencies) {
                    if (copyOnWriteArraySet2.contains((Class) obj3)) {
                        arrayList3.add(obj3);
                    }
                }
                int size2 = arrayList3.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList3.get(i3);
                    i3++;
                    Class cls4 = (Class) obj4;
                    Object arrayList4 = linkedHashMap2.get(cls4);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap2.put(cls4, arrayList4);
                    }
                    ((List) arrayList4).add(cls3);
                    Integer num = (Integer) linkedHashMap.get(cls3);
                    linkedHashMap.put(cls3, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    if (linkedHashMap.get(cls4) == null) {
                        linkedHashMap.put(cls4, 0);
                    }
                }
            }
            iy iyVar = new iy();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Number) entry.getValue()).intValue() == 0) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap3.keySet().iterator();
            while (it.hasNext()) {
                iyVar.addLast((Class) it.next());
            }
            ArrayList arrayList5 = new ArrayList();
            while (!iyVar.isEmpty()) {
                Class cls5 = (Class) iyVar.removeFirst();
                arrayList5.add(cls5);
                List<Class> list = (List) linkedHashMap2.get(cls5);
                if (list != null) {
                    for (Class cls6 : list) {
                        Integer num2 = (Integer) linkedHashMap.get(cls6);
                        int iIntValue = (num2 != null ? num2.intValue() : 1) - 1;
                        linkedHashMap.put(cls6, Integer.valueOf(iIntValue));
                        if (iIntValue == 0) {
                            iyVar.addLast(cls6);
                        }
                    }
                }
            }
            if (arrayList5.size() != copyOnWriteArraySet2.size()) {
                throw new StartupExtensionException(ij6.h(']', "Cycle detected in sync initializers: [", CollectionsKt.U(dg9.d(copyOnWriteArraySet2, CollectionsKt.t0(arrayList5)), ", ", null, null, new cb(21), 30)));
            }
            listQ0 = arrayList5;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = listQ0.iterator();
        while (it2.hasNext()) {
            a((Class) it2.next(), linkedHashSet);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:47:0x009b, B:49:0x00a3), top: B:58:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6, types: [dx] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [dx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [dx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.Class r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof h.h
            if (r0 == 0) goto L13
            r0 = r9
            h.h r0 = (h.h) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            h.h r0 = new h.h
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.d
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L54
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L38
            java.lang.Object r7 = r0.a
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            kotlin.b.b(r9)     // Catch: java.lang.Throwable -> L35
            goto Lb7
        L35:
            r8 = move-exception
            goto Lbb
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r6
        L3e:
            kotlinx.coroutines.sync.Mutex r7 = r0.c
            java.lang.Class r8 = r0.b
            java.lang.Object r2 = r0.a
            dx r2 = (defpackage.dx) r2
            kotlin.b.b(r9)
            goto L9b
        L4a:
            java.lang.Class r8 = r0.b
            java.lang.Object r7 = r0.a
            dx r7 = (defpackage.dx) r7
            kotlin.b.b(r9)
            goto L6a
        L54:
            kotlin.b.b(r9)
            boolean r9 = r7.e
            if (r9 == 0) goto L6a
            wt8 r9 = r7.b
            r0.a = r7
            r0.b = r8
            r0.f = r5
            java.lang.Object r9 = r9.d(r0)
            if (r9 != r1) goto L6a
            goto Lb6
        L6a:
            java.util.concurrent.ConcurrentHashMap r9 = r7.f2647i
            java.lang.Object r9 = r9.get(r8)
            if (r9 == 0) goto L73
            return r9
        L73:
            kotlinx.coroutines.sync.Mutex r9 = r7.o
            if (r9 == 0) goto L78
            goto L8a
        L78:
            java.lang.Object r9 = r7.n
            monitor-enter(r9)
            kotlinx.coroutines.sync.Mutex r2 = r7.o     // Catch: java.lang.Throwable -> L86
            if (r2 != 0) goto L88
            kotlinx.coroutines.sync.a r2 = defpackage.rv.a()     // Catch: java.lang.Throwable -> L86
            r7.o = r2     // Catch: java.lang.Throwable -> L86
            goto L88
        L86:
            r7 = move-exception
            goto Lbf
        L88:
            monitor-exit(r9)
            r9 = r2
        L8a:
            r0.a = r7
            r0.b = r8
            r0.c = r9
            r0.f = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L99
            goto Lb6
        L99:
            r2 = r7
            r7 = r9
        L9b:
            java.util.concurrent.ConcurrentHashMap r9 = r2.f2647i     // Catch: java.lang.Throwable -> L35
            java.lang.Object r9 = r9.get(r8)     // Catch: java.lang.Throwable -> L35
            if (r9 != 0) goto Lb7
            java.util.HashSet r9 = new java.util.HashSet     // Catch: java.lang.Throwable -> L35
            r9.<init>()     // Catch: java.lang.Throwable -> L35
            r0.a = r7     // Catch: java.lang.Throwable -> L35
            r0.b = r6     // Catch: java.lang.Throwable -> L35
            r0.c = r6     // Catch: java.lang.Throwable -> L35
            r0.f = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r9 = r2.b(r8, r9, r0)     // Catch: java.lang.Throwable -> L35
            if (r9 != r1) goto Lb7
        Lb6:
            return r1
        Lb7:
            r7.b(r6)
            return r9
        Lbb:
            r7.b(r6)
            throw r8
        Lbf:
            monitor-exit(r9)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx.f(java.lang.Class, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void g(Class cls) {
        cls.getClass();
        synchronized (this.m) {
            try {
                if (this.f2647i.get(cls) == null) {
                    a(cls, new HashSet());
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
