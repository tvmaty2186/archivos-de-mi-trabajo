package androidx.datastore.core;

import defpackage.aa4;
import defpackage.aj1;
import defpackage.ewa;
import defpackage.fi4;
import defpackage.gr3;
import defpackage.h22;
import defpackage.hra;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.n02;
import defpackage.nd3;
import defpackage.p05;
import defpackage.rn3;
import defpackage.rv;
import defpackage.vw9;
import defpackage.ws1;
import defpackage.wu9;
import defpackage.x39;
import defpackage.xi6;
import defpackage.yt9;
import defpackage.zs1;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements h22 {
    public final h a;
    public final zs1 b;
    public final ws1 c;
    public final x39 d;
    public final kotlinx.coroutines.sync.a e;
    public int f;
    public yt9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final aa4 f212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f213i;
    public final Lazy j;
    public final Lazy k;
    public final l l;

    public f(h hVar, List list, zs1 zs1Var, ws1 ws1Var) {
        list.getClass();
        this.a = hVar;
        this.b = zs1Var;
        this.c = ws1Var;
        this.d = new x39(new DataStoreImpl$data$1(this, null));
        this.e = rv.a();
        this.f212h = new aa4(13);
        this.f213i = new d(this, list);
        this.j = kotlin.a.b(new Function0<vw9>() { // from class: androidx.datastore.core.DataStoreImpl$storageConnectionDelegate$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final vw9 invoke() throws IOException {
                h hVar2 = this.this$0.a;
                final File canonicalFile = ((File) hVar2.c.invoke()).getCanonicalFile();
                synchronized (h.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = h.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new i(canonicalFile, hVar2.a, (p05) hVar2.b.invoke(canonicalFile), new Function0<Unit>() { // from class: androidx.datastore.core.FileStorage$createConnection$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m159invoke() {
                        Object obj = h.e;
                        File file = canonicalFile;
                        synchronized (obj) {
                            h.d.remove(file.getAbsolutePath());
                            Unit unit = Unit.a;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m159invoke();
                        return Unit.a;
                    }
                });
            }
        });
        this.k = kotlin.a.b(new Function0<p05>() { // from class: androidx.datastore.core.DataStoreImpl$coordinator$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final p05 invoke() {
                return ((i) ((vw9) this.this$0.j.getValue())).c;
            }
        });
        this.l = new l(ws1Var, new Function1<Throwable, Unit>() { // from class: androidx.datastore.core.DataStoreImpl$writeActor$1
            {
                super(1);
            }

            public final void invoke(@Nullable Throwable th) {
                if (th != null) {
                    this.this$0.f212h.q(new rn3(th));
                }
                if (this.this$0.j.isInitialized()) {
                    ((i) ((vw9) this.this$0.j.getValue())).close();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }
        }, new Function2<xi6, Throwable, Unit>() { // from class: androidx.datastore.core.DataStoreImpl$writeActor$2
            public final void invoke(@NotNull xi6 xi6Var, @Nullable Throwable th) {
                xi6Var.getClass();
                aj1 aj1Var = xi6Var.b;
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                aj1Var.x0(th);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((xi6) obj, (Throwable) obj2);
                return Unit.a;
            }
        }, new DataStoreImpl$writeActor$3(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(f fVar, ContinuationImpl continuationImpl) {
        DataStoreImpl$decrementCollector$1 dataStoreImpl$decrementCollector$1;
        Mutex mutex;
        fVar.getClass();
        if (continuationImpl instanceof DataStoreImpl$decrementCollector$1) {
            dataStoreImpl$decrementCollector$1 = (DataStoreImpl$decrementCollector$1) continuationImpl;
            int i2 = dataStoreImpl$decrementCollector$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$decrementCollector$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$decrementCollector$1 = new DataStoreImpl$decrementCollector$1(fVar, continuationImpl);
            }
        } else {
            dataStoreImpl$decrementCollector$1 = new DataStoreImpl$decrementCollector$1(fVar, continuationImpl);
        }
        Object obj = dataStoreImpl$decrementCollector$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dataStoreImpl$decrementCollector$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutex = fVar.e;
            dataStoreImpl$decrementCollector$1.L$0 = fVar;
            dataStoreImpl$decrementCollector$1.L$1 = mutex;
            dataStoreImpl$decrementCollector$1.label = 1;
            if (mutex.a(dataStoreImpl$decrementCollector$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) dataStoreImpl$decrementCollector$1.L$1;
            f fVar2 = (f) dataStoreImpl$decrementCollector$1.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            fVar = fVar2;
        }
        try {
            int i4 = fVar.f - 1;
            fVar.f = i4;
            if (i4 == 0) {
                yt9 yt9Var = fVar.g;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                fVar.g = null;
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c2, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [androidx.datastore.core.f] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(androidx.datastore.core.f r9, defpackage.xi6 r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.f.c(androidx.datastore.core.f, xi6, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(f fVar, ContinuationImpl continuationImpl) {
        DataStoreImpl$incrementCollector$1 dataStoreImpl$incrementCollector$1;
        Mutex mutex;
        fVar.getClass();
        if (continuationImpl instanceof DataStoreImpl$incrementCollector$1) {
            dataStoreImpl$incrementCollector$1 = (DataStoreImpl$incrementCollector$1) continuationImpl;
            int i2 = dataStoreImpl$incrementCollector$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$incrementCollector$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$incrementCollector$1 = new DataStoreImpl$incrementCollector$1(fVar, continuationImpl);
            }
        } else {
            dataStoreImpl$incrementCollector$1 = new DataStoreImpl$incrementCollector$1(fVar, continuationImpl);
        }
        Object obj = dataStoreImpl$incrementCollector$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dataStoreImpl$incrementCollector$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutex = fVar.e;
            dataStoreImpl$incrementCollector$1.L$0 = fVar;
            dataStoreImpl$incrementCollector$1.L$1 = mutex;
            dataStoreImpl$incrementCollector$1.label = 1;
            if (mutex.a(dataStoreImpl$incrementCollector$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) dataStoreImpl$incrementCollector$1.L$1;
            f fVar2 = (f) dataStoreImpl$incrementCollector$1.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            fVar = fVar2;
        }
        try {
            int i4 = fVar.f + 1;
            fVar.f = i4;
            if (i4 == 1) {
                fVar.g = ki1.C(fVar.c, null, null, new DataStoreImpl$incrementCollector$2$1(fVar, null), 3);
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(f fVar, boolean z, Continuation continuation) {
        DataStoreImpl$readDataAndUpdateCache$1 dataStoreImpl$readDataAndUpdateCache$1;
        f fVar2;
        wu9 wu9Var;
        f fVar3;
        Pair pair;
        wu9 wu9Var2;
        fVar.getClass();
        if (continuation instanceof DataStoreImpl$readDataAndUpdateCache$1) {
            dataStoreImpl$readDataAndUpdateCache$1 = (DataStoreImpl$readDataAndUpdateCache$1) continuation;
            int i2 = dataStoreImpl$readDataAndUpdateCache$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataAndUpdateCache$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$readDataAndUpdateCache$1 = new DataStoreImpl$readDataAndUpdateCache$1(fVar, continuation);
            }
        } else {
            dataStoreImpl$readDataAndUpdateCache$1 = new DataStoreImpl$readDataAndUpdateCache$1(fVar, continuation);
        }
        Object objC = dataStoreImpl$readDataAndUpdateCache$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dataStoreImpl$readDataAndUpdateCache$1.label;
        if (i3 == 0) {
            kotlin.b.b(objC);
            wu9 wu9VarF = fVar.f212h.f();
            if (wu9VarF instanceof hra) {
                j2b.h("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                return null;
            }
            p05 p05VarG = fVar.g();
            dataStoreImpl$readDataAndUpdateCache$1.L$0 = fVar;
            dataStoreImpl$readDataAndUpdateCache$1.L$1 = wu9VarF;
            dataStoreImpl$readDataAndUpdateCache$1.Z$0 = z;
            dataStoreImpl$readDataAndUpdateCache$1.label = 1;
            Integer numA = ((m) p05VarG).a();
            if (numA != coroutine_suspended) {
                fVar2 = fVar;
                wu9Var = wu9VarF;
                objC = numA;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                fVar3 = (f) dataStoreImpl$readDataAndUpdateCache$1.L$0;
                kotlin.b.b(objC);
                pair = (Pair) objC;
                wu9Var2 = (wu9) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    fVar3.f212h.q(wu9Var2);
                }
                return wu9Var2;
            }
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar3 = (f) dataStoreImpl$readDataAndUpdateCache$1.L$0;
            kotlin.b.b(objC);
            pair = (Pair) objC;
            wu9Var2 = (wu9) pair.component1();
            if (((Boolean) pair.component2()).booleanValue()) {
                fVar3.f212h.q(wu9Var2);
            }
            return wu9Var2;
        }
        z = dataStoreImpl$readDataAndUpdateCache$1.Z$0;
        wu9Var = (wu9) dataStoreImpl$readDataAndUpdateCache$1.L$1;
        fVar2 = (f) dataStoreImpl$readDataAndUpdateCache$1.L$0;
        kotlin.b.b(objC);
        int iIntValue = ((Number) objC).intValue();
        boolean z2 = wu9Var instanceof n02;
        int i4 = z2 ? wu9Var.a : -1;
        if (z2 && iIntValue == i4) {
            return wu9Var;
        }
        if (z) {
            p05 p05VarG2 = fVar2.g();
            DataStoreImpl$readDataAndUpdateCache$3 dataStoreImpl$readDataAndUpdateCache$3 = new DataStoreImpl$readDataAndUpdateCache$3(fVar2, null);
            dataStoreImpl$readDataAndUpdateCache$1.L$0 = fVar2;
            dataStoreImpl$readDataAndUpdateCache$1.L$1 = null;
            dataStoreImpl$readDataAndUpdateCache$1.label = 2;
            objC = ((m) p05VarG2).b(dataStoreImpl$readDataAndUpdateCache$3, dataStoreImpl$readDataAndUpdateCache$1);
            if (objC != coroutine_suspended) {
                fVar3 = fVar2;
                pair = (Pair) objC;
                wu9Var2 = (wu9) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    fVar3.f212h.q(wu9Var2);
                }
                return wu9Var2;
            }
        } else {
            p05 p05VarG3 = fVar2.g();
            DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(fVar2, i4, null);
            dataStoreImpl$readDataAndUpdateCache$1.L$0 = fVar2;
            dataStoreImpl$readDataAndUpdateCache$1.L$1 = null;
            dataStoreImpl$readDataAndUpdateCache$1.label = 3;
            objC = ((m) p05VarG3).c(dataStoreImpl$readDataAndUpdateCache$4, dataStoreImpl$readDataAndUpdateCache$1);
            if (objC != coroutine_suspended) {
                fVar3 = fVar2;
                pair = (Pair) objC;
                wu9Var2 = (wu9) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    fVar3.f212h.q(wu9Var2);
                }
                return wu9Var2;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a4 A[Catch: CorruptionException -> 0x0064, TryCatch #1 {CorruptionException -> 0x0064, blocks: (B:19:0x005f, B:54:0x0109, B:24:0x006d, B:51:0x00e9, B:32:0x008a, B:40:0x00a4, B:42:0x00aa, B:36:0x0093, B:48:0x00d4), top: B:79:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:61:0x0134, B:63:0x0146, B:64:0x014e), top: B:78:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x014e A[Catch: all -> 0x0174, TRY_LEAVE, TryCatch #0 {all -> 0x0174, blocks: (B:61:0x0134, B:63:0x0146, B:64:0x014e), top: B:78:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object f(f fVar, boolean z, ContinuationImpl continuationImpl) throws CorruptionException {
        DataStoreImpl$readDataOrHandleCorruption$1 dataStoreImpl$readDataOrHandleCorruption$1;
        Ref$ObjectRef ref$ObjectRef;
        CorruptionException corruptionException;
        T t;
        f fVar2;
        boolean z2;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$IntRef ref$IntRef;
        CorruptionException corruptionException2;
        DataStoreImpl$readDataOrHandleCorruption$3 dataStoreImpl$readDataOrHandleCorruption$3;
        Object objB;
        Ref$IntRef ref$IntRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Integer numA;
        Object objI;
        Object obj;
        int iHashCode;
        Integer numA2;
        f fVar3;
        int i2;
        Object obj2;
        Object obj3;
        Object obj4;
        Object objC;
        Object obj5;
        fVar.getClass();
        if (continuationImpl instanceof DataStoreImpl$readDataOrHandleCorruption$1) {
            dataStoreImpl$readDataOrHandleCorruption$1 = (DataStoreImpl$readDataOrHandleCorruption$1) continuationImpl;
            int i3 = dataStoreImpl$readDataOrHandleCorruption$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataOrHandleCorruption$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$readDataOrHandleCorruption$1 = new DataStoreImpl$readDataOrHandleCorruption$1(fVar, continuationImpl);
            }
        } else {
            dataStoreImpl$readDataOrHandleCorruption$1 = new DataStoreImpl$readDataOrHandleCorruption$1(fVar, continuationImpl);
        }
        Object obj6 = dataStoreImpl$readDataOrHandleCorruption$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        try {
            switch (dataStoreImpl$readDataOrHandleCorruption$1.label) {
                case 0:
                    kotlin.b.b(obj6);
                    if (z) {
                        dataStoreImpl$readDataOrHandleCorruption$1.L$0 = fVar;
                        dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.label = 1;
                        objI = fVar.i(dataStoreImpl$readDataOrHandleCorruption$1);
                        if (objI == coroutine_suspended) {
                            obj = objI;
                        } else {
                            if (obj != null) {
                                iHashCode = obj.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            p05 p05VarG = fVar.g();
                            dataStoreImpl$readDataOrHandleCorruption$1.L$0 = fVar;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$1 = obj;
                            dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.I$0 = iHashCode;
                            dataStoreImpl$readDataOrHandleCorruption$1.label = 2;
                            numA2 = ((m) p05VarG).a();
                            if (numA2 != coroutine_suspended) {
                                fVar3 = fVar;
                                i2 = iHashCode;
                                obj2 = obj;
                                obj3 = numA2;
                                return new n02(obj2, i2, ((Number) obj3).intValue());
                            }
                        }
                    } else {
                        p05 p05VarG2 = fVar.g();
                        dataStoreImpl$readDataOrHandleCorruption$1.L$0 = fVar;
                        dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.label = 3;
                        numA = ((m) p05VarG2).a();
                        if (numA != coroutine_suspended) {
                            obj4 = numA;
                            int iIntValue = ((Number) obj4).intValue();
                            p05 p05VarG3 = fVar.g();
                            DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$2 = new DataStoreImpl$readDataOrHandleCorruption$2(fVar, iIntValue, null);
                            dataStoreImpl$readDataOrHandleCorruption$1.L$0 = fVar;
                            dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.label = 4;
                            objC = ((m) p05VarG3).c(dataStoreImpl$readDataOrHandleCorruption$2, dataStoreImpl$readDataOrHandleCorruption$1);
                            obj5 = objC;
                            if (objC == coroutine_suspended) {
                            }
                            return (n02) obj5;
                        }
                        obj4 = numA;
                    }
                    return coroutine_suspended;
                case 1:
                    z = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                    fVar = (f) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                    kotlin.b.b(obj6);
                    obj = obj6;
                    if (obj != null) {
                        iHashCode = obj.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    p05 p05VarG4 = fVar.g();
                    dataStoreImpl$readDataOrHandleCorruption$1.L$0 = fVar;
                    dataStoreImpl$readDataOrHandleCorruption$1.L$1 = obj;
                    dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                    dataStoreImpl$readDataOrHandleCorruption$1.I$0 = iHashCode;
                    dataStoreImpl$readDataOrHandleCorruption$1.label = 2;
                    numA2 = ((m) p05VarG4).a();
                    if (numA2 != coroutine_suspended) {
                        fVar3 = fVar;
                        i2 = iHashCode;
                        obj2 = obj;
                        obj3 = numA2;
                        return new n02(obj2, i2, ((Number) obj3).intValue());
                    }
                    return coroutine_suspended;
                case 2:
                    i2 = dataStoreImpl$readDataOrHandleCorruption$1.I$0;
                    z = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                    Object obj7 = dataStoreImpl$readDataOrHandleCorruption$1.L$1;
                    fVar3 = (f) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                    try {
                        kotlin.b.b(obj6);
                        obj2 = obj7;
                        obj3 = obj6;
                        return new n02(obj2, i2, ((Number) obj3).intValue());
                    } catch (CorruptionException e) {
                        e = e;
                        fVar = fVar3;
                        ref$ObjectRef = new Ref$ObjectRef();
                        zs1 zs1Var = fVar.b;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$0 = fVar;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$1 = e;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$ObjectRef;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$3 = ref$ObjectRef;
                        dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.label = 5;
                        Object objD = zs1Var.d(e);
                        if (objD != coroutine_suspended) {
                            corruptionException = e;
                            t = objD;
                            fVar2 = fVar;
                            z2 = z;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef2.element = t;
                            ref$IntRef = new Ref$IntRef();
                            try {
                                dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(ref$ObjectRef, fVar2, ref$IntRef, null);
                                dataStoreImpl$readDataOrHandleCorruption$1.L$0 = corruptionException;
                                dataStoreImpl$readDataOrHandleCorruption$1.L$1 = ref$ObjectRef;
                                dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$IntRef;
                                dataStoreImpl$readDataOrHandleCorruption$1.L$3 = null;
                                dataStoreImpl$readDataOrHandleCorruption$1.label = 6;
                                if (z2) {
                                    fVar2.getClass();
                                    objB = dataStoreImpl$readDataOrHandleCorruption$3.invoke((Object) dataStoreImpl$readDataOrHandleCorruption$1);
                                } else {
                                    objB = ((m) fVar2.g()).b(new DataStoreImpl$doWithWriteFileLock$3(dataStoreImpl$readDataOrHandleCorruption$3, null), dataStoreImpl$readDataOrHandleCorruption$1);
                                }
                                if (objB != coroutine_suspended) {
                                    ref$IntRef2 = ref$IntRef;
                                    ref$ObjectRef3 = ref$ObjectRef;
                                    T t2 = ref$ObjectRef3.element;
                                    coroutine_suspended = new n02(t2, t2 != 0 ? t2.hashCode() : 0, ref$IntRef2.element);
                                }
                            } catch (Throwable th) {
                                th = th;
                                corruptionException2 = corruptionException;
                                nd3.a(corruptionException2, th);
                                throw corruptionException2;
                            }
                        }
                        return coroutine_suspended;
                    }
                case 3:
                    z = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                    fVar = (f) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                    kotlin.b.b(obj6);
                    obj4 = obj6;
                    obj4 = numA;
                    int iIntValue2 = ((Number) obj4).intValue();
                    p05 p05VarG5 = fVar.g();
                    DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$4 = new DataStoreImpl$readDataOrHandleCorruption$2(fVar, iIntValue2, null);
                    dataStoreImpl$readDataOrHandleCorruption$1.L$0 = fVar;
                    dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                    dataStoreImpl$readDataOrHandleCorruption$1.label = 4;
                    objC = ((m) p05VarG5).c(dataStoreImpl$readDataOrHandleCorruption$4, dataStoreImpl$readDataOrHandleCorruption$1);
                    obj5 = objC;
                    if (objC == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (n02) obj5;
                case 4:
                    boolean z3 = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                    kotlin.b.b(obj6);
                    obj5 = obj6;
                    return (n02) obj5;
                case 5:
                    z2 = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                    ref$ObjectRef2 = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.L$3;
                    ref$ObjectRef = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.L$2;
                    corruptionException = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.L$1;
                    fVar2 = (f) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                    kotlin.b.b(obj6);
                    t = obj6;
                    ref$ObjectRef2.element = t;
                    ref$IntRef = new Ref$IntRef();
                    dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(ref$ObjectRef, fVar2, ref$IntRef, null);
                    dataStoreImpl$readDataOrHandleCorruption$1.L$0 = corruptionException;
                    dataStoreImpl$readDataOrHandleCorruption$1.L$1 = ref$ObjectRef;
                    dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$IntRef;
                    dataStoreImpl$readDataOrHandleCorruption$1.L$3 = null;
                    dataStoreImpl$readDataOrHandleCorruption$1.label = 6;
                    if (z2) {
                        fVar2.getClass();
                        objB = dataStoreImpl$readDataOrHandleCorruption$3.invoke((Object) dataStoreImpl$readDataOrHandleCorruption$1);
                    } else {
                        objB = ((m) fVar2.g()).b(new DataStoreImpl$doWithWriteFileLock$3(dataStoreImpl$readDataOrHandleCorruption$3, null), dataStoreImpl$readDataOrHandleCorruption$1);
                    }
                    if (objB != coroutine_suspended) {
                        ref$IntRef2 = ref$IntRef;
                        ref$ObjectRef3 = ref$ObjectRef;
                        T t3 = ref$ObjectRef3.element;
                        coroutine_suspended = new n02(t3, t3 != 0 ? t3.hashCode() : 0, ref$IntRef2.element);
                    }
                    return coroutine_suspended;
                case 6:
                    ref$IntRef2 = (Ref$IntRef) dataStoreImpl$readDataOrHandleCorruption$1.L$2;
                    ref$ObjectRef3 = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.L$1;
                    corruptionException2 = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                    try {
                        kotlin.b.b(obj6);
                        T t4 = ref$ObjectRef3.element;
                        coroutine_suspended = new n02(t4, t4 != 0 ? t4.hashCode() : 0, ref$IntRef2.element);
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        nd3.a(corruptionException2, th);
                        throw corruptionException2;
                    }
                default:
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CorruptionException e2) {
            e = e2;
        }
    }

    @Override // defpackage.h22
    public final Object a(Function2 function2, Continuation continuation) {
        ewa ewaVar = (ewa) continuation.getContext().get(fi4.f2774i);
        if (ewaVar != null) {
            ewaVar.a(this);
        }
        return ki1.S(new ewa(ewaVar, this), new DataStoreImpl$updateData$2(this, function2, null), continuation);
    }

    public final p05 g() {
        return (p05) this.k.getValue();
    }

    @Override // defpackage.h22
    public final gr3 getData() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r2.b(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = (androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = new androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            int r6 = r0.I$0
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.f r0 = (androidx.datastore.core.f) r0
            kotlin.b.b(r7)     // Catch: java.lang.Throwable -> L32
            goto L6c
        L32:
            r7 = move-exception
            goto L74
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L3b:
            java.lang.Object r6 = r0.L$0
            androidx.datastore.core.f r6 = (androidx.datastore.core.f) r6
            kotlin.b.b(r7)
            goto L57
        L43:
            kotlin.b.b(r7)
            p05 r7 = r6.g()
            r0.L$0 = r6
            r0.label = r4
            androidx.datastore.core.m r7 = (androidx.datastore.core.m) r7
            java.lang.Integer r7 = r7.a()
            if (r7 != r1) goto L57
            goto L6b
        L57:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            androidx.datastore.core.d r2 = r6.f213i     // Catch: java.lang.Throwable -> L6f
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L6f
            r0.I$0 = r7     // Catch: java.lang.Throwable -> L6f
            r0.label = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r2.b(r0)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6f:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L74:
            aa4 r0 = r0.f212h
            jm8 r1 = new jm8
            r1.<init>(r7, r6)
            r0.q(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.f.h(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object i(ContinuationImpl continuationImpl) {
        return ((i) ((vw9) this.j.getValue())).a(new StorageConnectionKt$readData$2(null), continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Object obj, boolean z, ContinuationImpl continuationImpl) {
        DataStoreImpl$writeData$1 dataStoreImpl$writeData$1;
        Ref$IntRef ref$IntRef;
        if (continuationImpl instanceof DataStoreImpl$writeData$1) {
            dataStoreImpl$writeData$1 = (DataStoreImpl$writeData$1) continuationImpl;
            int i2 = dataStoreImpl$writeData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$writeData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, continuationImpl);
            }
        } else {
            dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, continuationImpl);
        }
        Object obj2 = dataStoreImpl$writeData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dataStoreImpl$writeData$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            vw9 vw9Var = (vw9) this.j.getValue();
            DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(ref$IntRef2, this, obj, z, null);
            dataStoreImpl$writeData$1.L$0 = ref$IntRef2;
            dataStoreImpl$writeData$1.label = 1;
            if (((i) vw9Var).b(dataStoreImpl$writeData$2, dataStoreImpl$writeData$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$IntRef = ref$IntRef2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$IntRef = (Ref$IntRef) dataStoreImpl$writeData$1.L$0;
            kotlin.b.b(obj2);
        }
        return Boxing.boxInt(ref$IntRef.element);
    }
}
