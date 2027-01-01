package androidx.datastore.core;

import defpackage.aa4;
import defpackage.j2b;
import defpackage.m55;
import defpackage.p05;
import defpackage.rv;
import defpackage.x39;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements p05 {
    public final kotlinx.coroutines.sync.a a = rv.a();
    public final aa4 b = new aa4(4);
    public final x39 c = new x39(new SingleProcessCoordinator$updateNotifications$1(null));

    public m(String str) {
    }

    public final Integer a() {
        return Boxing.boxInt(((AtomicInteger) this.b.b).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.datastore.core.m] */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.jvm.functions.Function1 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.datastore.core.SingleProcessCoordinator$lock$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.datastore.core.SingleProcessCoordinator$lock$1 r0 = (androidx.datastore.core.SingleProcessCoordinator$lock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.SingleProcessCoordinator$lock$1 r0 = new androidx.datastore.core.SingleProcessCoordinator$lock$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L39
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            kotlin.b.b(r8)     // Catch: java.lang.Throwable -> L31
            goto L64
        L31:
            r7 = move-exception
            goto L68
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r5
        L39:
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.b.b(r8)
            goto L57
        L45:
            kotlin.b.b(r8)
            r0.L$0 = r7
            kotlinx.coroutines.sync.a r6 = r6.a
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r8 = r6.a(r0)
            if (r8 != r1) goto L57
            goto L63
        L57:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L31
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L31
            if (r8 != r1) goto L64
        L63:
            return r1
        L64:
            r6.b(r5)
            return r8
        L68:
            r6.b(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.m.b(kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function2 function2, ContinuationImpl continuationImpl) {
        SingleProcessCoordinator$tryLock$1 singleProcessCoordinator$tryLock$1;
        Mutex mutex;
        boolean z;
        Throwable th;
        if (continuationImpl instanceof SingleProcessCoordinator$tryLock$1) {
            singleProcessCoordinator$tryLock$1 = (SingleProcessCoordinator$tryLock$1) continuationImpl;
            int i2 = singleProcessCoordinator$tryLock$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessCoordinator$tryLock$1.label = i2 - Integer.MIN_VALUE;
            } else {
                singleProcessCoordinator$tryLock$1 = new SingleProcessCoordinator$tryLock$1(this, continuationImpl);
            }
        } else {
            singleProcessCoordinator$tryLock$1 = new SingleProcessCoordinator$tryLock$1(this, continuationImpl);
        }
        Object obj = singleProcessCoordinator$tryLock$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = singleProcessCoordinator$tryLock$1.label;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = singleProcessCoordinator$tryLock$1.Z$0;
            mutex = (Mutex) singleProcessCoordinator$tryLock$1.L$0;
            try {
                kotlin.b.b(obj);
                if (z) {
                    mutex.b(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    mutex.b(null);
                }
                throw th;
            }
        }
        kotlin.b.b(obj);
        kotlinx.coroutines.sync.a aVar = this.a;
        boolean zH = aVar.h();
        try {
            Object objBoxBoolean = Boxing.boxBoolean(zH);
            singleProcessCoordinator$tryLock$1.L$0 = aVar;
            singleProcessCoordinator$tryLock$1.Z$0 = zH;
            singleProcessCoordinator$tryLock$1.label = 1;
            Object objInvoke = function2.invoke(objBoxBoolean, singleProcessCoordinator$tryLock$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = aVar;
            z = zH;
            obj = objInvoke;
            if (z) {
                mutex.b(null);
            }
            return obj;
        } catch (Throwable th3) {
            mutex = aVar;
            z = zH;
            th = th3;
            if (z) {
                mutex.b(null);
            }
            throw th;
        }
    }
}
