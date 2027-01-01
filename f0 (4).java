package kotlinx.coroutines.flow;

import defpackage.a01;
import defpackage.a3;
import defpackage.abc;
import defpackage.as6;
import defpackage.b3;
import defpackage.cy5;
import defpackage.dv9;
import defpackage.e94;
import defpackage.ev9;
import defpackage.g54;
import defpackage.gr3;
import defpackage.px8;
import defpackage.r32;
import defpackage.ra2;
import defpackage.zz0;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends a3 implements as6, a01, g54 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long g = cy5.a.objectFieldOffset(f0.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int e;

    public f0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.g54
    public final gr3 a(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return (((i2 < 0 || i2 >= 2) && i2 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? e94.u(this, coroutineContext, i2, bufferOverflow) : this;
    }

    @Override // defpackage.a3
    public final b3 c() {
        return new ev9();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ba A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:37:0x00b2, B:39:0x00ba, B:42:0x00c1, B:43:0x00c5, B:45:0x00c8, B:56:0x00ed, B:59:0x00fd, B:47:0x00ce, B:51:0x00d5, B:36:0x00a3, B:29:0x0087, B:31:0x008b), top: B:67:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8 A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:37:0x00b2, B:39:0x00ba, B:42:0x00c1, B:43:0x00c5, B:45:0x00c8, B:56:0x00ed, B:59:0x00fd, B:47:0x00ce, B:51:0x00d5, B:36:0x00a3, B:29:0x0087, B:31:0x008b), top: B:67:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #2 {all -> 0x009e, blocks: (B:37:0x00b2, B:39:0x00ba, B:42:0x00c1, B:43:0x00c5, B:45:0x00c8, B:56:0x00ed, B:59:0x00fd, B:47:0x00ce, B:51:0x00d5, B:36:0x00a3, B:29:0x0087, B:31:0x008b), top: B:67:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ev9] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ev9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ev9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [b3] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4, types: [a3] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00fc -> B:37:0x00b2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x010d -> B:37:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.gr3
    public final java.lang.Object collect(defpackage.ir3 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.f0.collect(ir3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.wr6
    public final void d() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.wr6
    public final boolean e(Object obj) {
        j(obj);
        return true;
    }

    @Override // defpackage.wr6, defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        j(obj);
        return Unit.a;
    }

    @Override // defpackage.a3
    public final b3[] f() {
        return new ev9[2];
    }

    @Override // defpackage.cv9
    public final Object getValue() {
        ra2 ra2Var = r32.f4007i;
        f.getClass();
        Object objectVolatile = cy5.a.getObjectVolatile(this, g);
        if (objectVolatile == ra2Var) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean i(Object obj, Object obj2) {
        ra2 ra2Var = r32.f4007i;
        if (obj == null) {
            obj = ra2Var;
        }
        if (obj2 == null) {
            obj2 = ra2Var;
        }
        return k(obj, obj2);
    }

    public final void j(Object obj) {
        if (obj == null) {
            obj = r32.f4007i;
        }
        k(null, obj);
    }

    public final boolean k(Object obj, Object obj2) {
        int i2;
        b3[] b3VarArr;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !Intrinsics.b(obj3, obj)) {
                return false;
            }
            if (Intrinsics.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i3 = this.e;
            if ((i3 & 1) != 0) {
                this.e = i3 + 2;
                return true;
            }
            int i4 = i3 + 1;
            this.e = i4;
            b3[] b3VarArr2 = this.a;
            Unit unit = Unit.a;
            while (true) {
                ev9[] ev9VarArr = (ev9[]) b3VarArr2;
                if (ev9VarArr != null) {
                    for (ev9 ev9Var : ev9VarArr) {
                        if (ev9Var != null) {
                            AtomicReference atomicReference = ev9Var.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == abc.f46h) {
                                    break;
                                }
                                if (obj4 != abc.g) {
                                    if (dv9.D(atomicReference, obj4)) {
                                        px8 px8Var = Result.Companion;
                                        ((zz0) obj4).resumeWith(Result.m806constructorimpl(Unit.a));
                                        break;
                                    }
                                } else {
                                    if (dv9.C(atomicReference, obj4)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i2 = this.e;
                    if (i2 == i4) {
                        this.e = i4 + 1;
                        return true;
                    }
                    b3VarArr = this.a;
                    Unit unit2 = Unit.a;
                }
                b3VarArr2 = b3VarArr;
                i4 = i2;
            }
        }
    }
}
