package androidx.room.coroutines;

import defpackage.ab9;
import defpackage.bb9;
import defpackage.g29;
import defpackage.j2b;
import defpackage.kn1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.pc0;
import defpackage.zg0;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public final int a;
    public final Function0 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final kn1[] f;
    public final ab9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pc0 f263h;

    public e(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
        this.f = new kn1[i2];
        int i3 = bb9.a;
        this.g = new ab9(i2);
        pc0 pc0Var = new pc0();
        if (i2 < 1) {
            zg0.p("capacity must be >= 1");
            throw null;
        }
        if (i2 > 1073741824) {
            zg0.p("capacity must be <= 2^30");
            throw null;
        }
        i2 = Integer.bitCount(i2) != 1 ? Integer.highestOneBit(i2 - 1) << 1 : i2;
        pc0Var.c = i2 - 1;
        pc0Var.d = new Object[i2];
        this.f263h = pc0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(ContinuationImpl continuationImpl) {
        Pool$acquire$1 pool$acquire$1;
        pc0 pc0Var = this.f263h;
        if (continuationImpl instanceof Pool$acquire$1) {
            pool$acquire$1 = (Pool$acquire$1) continuationImpl;
            int i2 = pool$acquire$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pool$acquire$1.label = i2 - Integer.MIN_VALUE;
            } else {
                pool$acquire$1 = new Pool$acquire$1(this, continuationImpl);
            }
        } else {
            pool$acquire$1 = new Pool$acquire$1(this, continuationImpl);
        }
        Object obj = pool$acquire$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = pool$acquire$1.label;
        ab9 ab9Var = this.g;
        if (i3 == 0) {
            kotlin.b.b(obj);
            pool$acquire$1.label = 1;
            if (ab9Var.c(pool$acquire$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    l8c.x(21, "Connection pool is closed");
                    throw null;
                }
                if (pc0Var.a == pc0Var.b && this.d < this.a) {
                    kn1 kn1Var = new kn1((g29) this.b.invoke());
                    kn1[] kn1VarArr = this.f;
                    int i4 = this.d;
                    this.d = i4 + 1;
                    kn1VarArr[i4] = kn1Var;
                    pc0Var.b(kn1Var);
                }
                int i5 = pc0Var.a;
                if (i5 == pc0Var.b) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                Object[] objArr = (Object[]) pc0Var.d;
                Object obj2 = objArr[i5];
                objArr[i5] = null;
                pc0Var.a = (i5 + 1) & pc0Var.c;
                kn1 kn1Var2 = (kn1) obj2;
                reentrantLock.unlock();
                return kn1Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            ab9Var.e();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:29:0x006f, B:31:0x0073, B:35:0x007b, B:39:0x0082), top: B:46:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:29:0x006f, B:31:0x0073, B:35:0x007b, B:39:0x0082), top: B:46:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:29:0x006f, B:31:0x0073, B:35:0x007b, B:39:0x0082), top: B:46:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005c -> B:24:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r9, defpackage.hn1 r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof androidx.room.coroutines.Pool$acquireWithTimeout$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = (androidx.room.coroutines.Pool$acquireWithTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = new androidx.room.coroutines.Pool$acquireWithTimeout$1
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L36
            long r9 = r0.J$0
            java.lang.Object r11 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.b.b(r12)     // Catch: java.lang.Throwable -> L34
            goto L5e
        L34:
            r12 = move-exception
            goto L6a
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r4
        L3c:
            kotlin.b.b(r12)
        L3f:
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            androidx.room.coroutines.Pool$acquireWithTimeout$2 r2 = new androidx.room.coroutines.Pool$acquireWithTimeout$2     // Catch: java.lang.Throwable -> L68
            r2.<init>(r12, r8, r4)     // Catch: java.lang.Throwable -> L68
            r0.L$0 = r11     // Catch: java.lang.Throwable -> L68
            r0.L$1 = r12     // Catch: java.lang.Throwable -> L68
            r0.J$0 = r9     // Catch: java.lang.Throwable -> L68
            r0.label = r3     // Catch: java.lang.Throwable -> L68
            long r5 = defpackage.l8c.y(r9)     // Catch: java.lang.Throwable -> L68
            java.lang.Object r2 = kotlinx.coroutines.c.j(r5, r2, r0)     // Catch: java.lang.Throwable -> L68
            if (r2 != r1) goto L5c
            return r1
        L5c:
            r2 = r11
            r11 = r12
        L5e:
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r4
            goto L6f
        L63:
            r7 = r2
            r2 = r11
            r11 = r12
            r12 = r7
            goto L6a
        L68:
            r2 = move-exception
            goto L63
        L6a:
            r7 = r12
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r7
        L6f:
            boolean r5 = r0 instanceof kotlinx.coroutines.TimeoutCancellationException     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L79
            r11.invoke()     // Catch: java.lang.Throwable -> L77
            goto L80
        L77:
            r9 = move-exception
            goto L83
        L79:
            if (r0 != 0) goto L82
            T r12 = r12.element     // Catch: java.lang.Throwable -> L77
            if (r12 == 0) goto L80
            return r12
        L80:
            r0 = r2
            goto L3f
        L82:
            throw r0     // Catch: java.lang.Throwable -> L77
        L83:
            T r10 = r12.element
            kn1 r10 = (defpackage.kn1) r10
            if (r10 == 0) goto L8c
            r8.e(r10)
        L8c:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.e.b(long, hn1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (kn1 kn1Var : this.f) {
                if (kn1Var != null) {
                    kn1Var.close();
                }
            }
            Unit unit = Unit.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(StringBuilder sb) {
        pc0 pc0Var = this.f263h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            ListBuilder listBuilderA = kotlin.collections.a.a();
            int i2 = (pc0Var.b - pc0Var.a) & pc0Var.c;
            for (int i3 = 0; i3 < i2; i3++) {
                if (i3 >= 0) {
                    int i4 = pc0Var.b;
                    int i5 = pc0Var.a;
                    int i6 = pc0Var.c;
                    if (i3 < ((i4 - i5) & i6)) {
                        Object obj = ((Object[]) pc0Var.d)[(i5 + i3) & i6];
                        obj.getClass();
                        listBuilderA.add(obj);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            List listBuild = listBuilderA.build();
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            ab9 ab9Var = this.g;
            ab9Var.getClass();
            sb2.append(Math.max(kotlinx.coroutines.sync.b.g.get(ab9Var), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + listBuild.size() + ")[" + CollectionsKt.U(listBuild, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            kn1[] kn1VarArr = this.f;
            int length = kn1VarArr.length;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                kn1 kn1Var = kn1VarArr[i8];
                i7++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i7);
                sb3.append("] - ");
                sb3.append(kn1Var != null ? kn1Var.a.toString() : null);
                sb.append(sb3.toString());
                sb.append('\n');
                if (kn1Var != null) {
                    kn1Var.c(sb);
                }
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(kn1 kn1Var) {
        kn1Var.getClass();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.f263h.b(kn1Var);
            Unit unit = Unit.a;
            reentrantLock.unlock();
            this.g.e();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
