package androidx.paging;

import defpackage.aj1;
import defpackage.d12;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.w44;
import defpackage.zi1;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public final w44 a;
    public final aj1 b = new aj1();
    public final kotlinx.coroutines.sync.a c = rv.a();
    public final zi1[] d;
    public final Object[] e;

    public d(w44 w44Var) {
        this.a = w44Var;
        zi1[] zi1VarArr = new zi1[2];
        for (int i2 = 0; i2 < 2; i2++) {
            zi1VarArr[i2] = new aj1();
        }
        this.d = zi1VarArr;
        Object[] objArr = new Object[2];
        for (int i3 = 0; i3 < 2; i3++) {
            objArr[i3] = d12.b;
        }
        this.e = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a7 A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:32:0x00a0, B:34:0x00a7, B:41:0x00b6, B:43:0x00bc, B:46:0x00c2, B:48:0x00c7, B:52:0x00d1, B:50:0x00cc, B:51:0x00cf, B:37:0x00ad), top: B:62:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad A[Catch: all -> 0x00b0, LOOP:0: B:33:0x00a5->B:37:0x00ad, LOOP_END, TryCatch #0 {all -> 0x00b0, blocks: (B:32:0x00a0, B:34:0x00a7, B:41:0x00b6, B:43:0x00bc, B:46:0x00c2, B:48:0x00c7, B:52:0x00d1, B:50:0x00cc, B:51:0x00cf, B:37:0x00ad), top: B:62:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:32:0x00a0, B:34:0x00a7, B:41:0x00b6, B:43:0x00bc, B:46:0x00c2, B:48:0x00c7, B:52:0x00d1, B:50:0x00cc, B:51:0x00cf, B:37:0x00ad), top: B:62:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2 A[Catch: all -> 0x00b0, LOOP:1: B:42:0x00ba->B:46:0x00c2, LOOP_END, TryCatch #0 {all -> 0x00b0, blocks: (B:32:0x00a0, B:34:0x00a7, B:41:0x00b6, B:43:0x00bc, B:46:0x00c2, B:48:0x00c7, B:52:0x00d1, B:50:0x00cc, B:51:0x00cf, B:37:0x00ad), top: B:62:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7 A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:32:0x00a0, B:34:0x00a7, B:41:0x00b6, B:43:0x00bc, B:46:0x00c2, B:48:0x00c7, B:52:0x00d1, B:50:0x00cc, B:51:0x00cf, B:37:0x00ad), top: B:62:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:32:0x00a0, B:34:0x00a7, B:41:0x00b6, B:43:0x00bc, B:46:0x00c2, B:48:0x00c7, B:52:0x00d1, B:50:0x00cc, B:51:0x00cf, B:37:0x00ad), top: B:62:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:32:0x00a0, B:34:0x00a7, B:41:0x00b6, B:43:0x00bc, B:46:0x00c2, B:48:0x00c7, B:52:0x00d1, B:50:0x00cc, B:51:0x00cf, B:37:0x00ad), top: B:62:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(int i2, Object obj, ContinuationImpl continuationImpl) throws Throwable {
        UnbatchedFlowCombiner$onNext$1 unbatchedFlowCombiner$onNext$1;
        d dVar;
        int i3;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Object[] objArr;
        int length;
        int i4;
        boolean z;
        int length2;
        int i5;
        CombineSource combineSource;
        w44 w44Var;
        Object obj2;
        Object obj3;
        d dVar2;
        Object obj4 = d12.b;
        if (continuationImpl instanceof UnbatchedFlowCombiner$onNext$1) {
            unbatchedFlowCombiner$onNext$1 = (UnbatchedFlowCombiner$onNext$1) continuationImpl;
            int i6 = unbatchedFlowCombiner$onNext$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                unbatchedFlowCombiner$onNext$1.label = i6 - Integer.MIN_VALUE;
            } else {
                unbatchedFlowCombiner$onNext$1 = new UnbatchedFlowCombiner$onNext$1(this, continuationImpl);
            }
        } else {
            unbatchedFlowCombiner$onNext$1 = new UnbatchedFlowCombiner$onNext$1(this, continuationImpl);
        }
        Object obj5 = unbatchedFlowCombiner$onNext$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i7 = unbatchedFlowCombiner$onNext$1.label;
        if (i7 == 0) {
            kotlin.b.b(obj5);
            Object[] objArr2 = this.d;
            if (((kotlinx.coroutines.d) objArr2[i2]).g0()) {
                unbatchedFlowCombiner$onNext$1.L$0 = this;
                unbatchedFlowCombiner$onNext$1.L$1 = obj;
                unbatchedFlowCombiner$onNext$1.I$0 = i2;
                unbatchedFlowCombiner$onNext$1.label = 1;
                if (this.b.m(unbatchedFlowCombiner$onNext$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            ((aj1) objArr2[i2]).e0(Unit.a);
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) unbatchedFlowCombiner$onNext$1.L$1;
                    dVar2 = (d) unbatchedFlowCombiner$onNext$1.L$0;
                    try {
                        kotlin.b.b(obj5);
                        dVar2.b.e0(Unit.a);
                        Unit unit = Unit.a;
                        mutex2.b(null);
                        return Unit.a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.b(null);
                        throw th;
                    }
                }
                i3 = unbatchedFlowCombiner$onNext$1.I$0;
                mutex = (Mutex) unbatchedFlowCombiner$onNext$1.L$2;
                obj = unbatchedFlowCombiner$onNext$1.L$1;
                dVar = (d) unbatchedFlowCombiner$onNext$1.L$0;
                kotlin.b.b(obj5);
                try {
                    objArr = dVar.e;
                    length = objArr.length;
                    i4 = 0;
                    while (true) {
                        if (i4 < length) {
                            z = false;
                            break;
                        }
                        if (objArr[i4] == obj4) {
                            z = true;
                            break;
                        }
                        i4++;
                    }
                    objArr[i3] = obj;
                    length2 = objArr.length;
                    i5 = 0;
                    while (true) {
                        if (i5 < length2) {
                            if (z) {
                                combineSource = CombineSource.INITIAL;
                            } else if (i3 == 0) {
                                combineSource = CombineSource.RECEIVER;
                            } else {
                                combineSource = CombineSource.OTHER;
                            }
                            w44Var = dVar.a;
                            obj2 = objArr[0];
                            obj3 = objArr[1];
                            unbatchedFlowCombiner$onNext$1.L$0 = dVar;
                            unbatchedFlowCombiner$onNext$1.L$1 = mutex;
                            unbatchedFlowCombiner$onNext$1.L$2 = null;
                            unbatchedFlowCombiner$onNext$1.label = 3;
                            if (w44Var.invoke(obj2, obj3, combineSource, unbatchedFlowCombiner$onNext$1) != coroutine_suspended) {
                                mutex2 = mutex;
                                dVar2 = dVar;
                                dVar2.b.e0(Unit.a);
                                break;
                            }
                            return coroutine_suspended;
                        }
                        if (objArr[i5] == obj4) {
                            mutex2 = mutex;
                            break;
                        }
                        i5++;
                    }
                    Unit unit2 = Unit.a;
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th3) {
                    Mutex mutex3 = mutex;
                    th = th3;
                    mutex2 = mutex3;
                    mutex2.b(null);
                    throw th;
                }
            }
            i2 = unbatchedFlowCombiner$onNext$1.I$0;
            obj = unbatchedFlowCombiner$onNext$1.L$1;
            this = (d) unbatchedFlowCombiner$onNext$1.L$0;
            kotlin.b.b(obj5);
        }
        kotlinx.coroutines.sync.a aVar = this.c;
        unbatchedFlowCombiner$onNext$1.L$0 = this;
        unbatchedFlowCombiner$onNext$1.L$1 = obj;
        unbatchedFlowCombiner$onNext$1.L$2 = aVar;
        unbatchedFlowCombiner$onNext$1.I$0 = i2;
        unbatchedFlowCombiner$onNext$1.label = 2;
        if (aVar.a(unbatchedFlowCombiner$onNext$1) != coroutine_suspended) {
            dVar = this;
            i3 = i2;
            mutex = aVar;
            objArr = dVar.e;
            length = objArr.length;
            i4 = 0;
            while (true) {
                if (i4 < length) {
                    z = false;
                    break;
                }
                if (objArr[i4] == obj4) {
                    z = true;
                    break;
                }
                i4++;
            }
            objArr[i3] = obj;
            length2 = objArr.length;
            i5 = 0;
            while (true) {
                if (i5 < length2) {
                    if (z) {
                        combineSource = CombineSource.INITIAL;
                    } else if (i3 == 0) {
                        combineSource = CombineSource.RECEIVER;
                    } else {
                        combineSource = CombineSource.OTHER;
                    }
                    w44Var = dVar.a;
                    obj2 = objArr[0];
                    obj3 = objArr[1];
                    unbatchedFlowCombiner$onNext$1.L$0 = dVar;
                    unbatchedFlowCombiner$onNext$1.L$1 = mutex;
                    unbatchedFlowCombiner$onNext$1.L$2 = null;
                    unbatchedFlowCombiner$onNext$1.label = 3;
                    if (w44Var.invoke(obj2, obj3, combineSource, unbatchedFlowCombiner$onNext$1) != coroutine_suspended) {
                        mutex2 = mutex;
                        dVar2 = dVar;
                        dVar2.b.e0(Unit.a);
                        break;
                    }
                } else {
                    if (objArr[i5] == obj4) {
                        mutex2 = mutex;
                        break;
                    }
                    i5++;
                }
            }
            Unit unit3 = Unit.a;
            mutex2.b(null);
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
