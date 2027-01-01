package java8.util.concurrent;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.d6a;
import defpackage.dv9;
import defpackage.e6a;
import defpackage.ij6;
import defpackage.jj1;
import defpackage.jl5;
import defpackage.jm;
import defpackage.lva;
import defpackage.m53;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.oi3;
import defpackage.qi3;
import defpackage.ri3;
import defpackage.si3;
import defpackage.ti3;
import defpackage.wi3;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.Permission;
import java.security.Permissions;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c extends AbstractExecutorService implements AutoCloseable {
    public static final qi3 k;
    public static final RuntimePermission l;
    public static final c m;
    public static final int n;
    public static final int o;
    public static final Unsafe p;
    public static final long q;
    public static final long r;
    public static final int s;
    public static final int t;
    public volatile long a;
    public volatile long b;
    public final long c;
    public int d;
    public final int e;
    public volatile int f;
    public b[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ri3 f3388i;
    public final Thread.UncaughtExceptionHandler j;

    static {
        Unsafe unsafe = lva.a;
        p = unsafe;
        try {
            q = unsafe.objectFieldOffset(c.class.getDeclaredField("a"));
            r = unsafe.objectFieldOffset(c.class.getDeclaredField("f"));
            s = unsafe.arrayBaseOffset(FJTask[].class);
            int iArrayIndexScale = unsafe.arrayIndexScale(FJTask[].class);
            if (((iArrayIndexScale - 1) & iArrayIndexScale) != 0) {
                throw new ExceptionInInitializerError("array index scale not a power of two");
            }
            t = 31 - Integer.numberOfLeadingZeros(iArrayIndexScale);
            int i2 = 256;
            try {
                String property = System.getProperty("java.util.concurrent.ForkJoinPool.common.maximumSpares");
                if (property != null) {
                    i2 = Integer.parseInt(property);
                }
            } catch (Exception unused) {
            }
            o = i2;
            k = new qi3();
            l = new RuntimePermission("modifyThread");
            c cVar = (c) AccessController.doPrivileged(new oi3(0));
            m = cVar;
            n = Math.max(cVar.f & 65535, 1);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public c() {
        ri3 si3Var;
        int iAvailableProcessors = -1;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = null;
        try {
            String property = System.getProperty("java.util.concurrent.ForkJoinPool.common.parallelism");
            iAvailableProcessors = property != null ? Integer.parseInt(property) : -1;
            String property2 = System.getProperty("java.util.concurrent.ForkJoinPool.common.threadFactory");
            si3Var = (ri3) (property2 == null ? null : ClassLoader.getSystemClassLoader().loadClass(property2).getConstructor(null).newInstance(null));
            try {
                String property3 = System.getProperty("java.util.concurrent.ForkJoinPool.common.exceptionHandler");
                uncaughtExceptionHandler = (Thread.UncaughtExceptionHandler) (property3 == null ? null : ClassLoader.getSystemClassLoader().loadClass(property3).getConstructor(null).newInstance(null));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            si3Var = null;
        }
        si3Var = si3Var == null ? System.getSecurityManager() == null ? k : new si3() : si3Var;
        if (iAvailableProcessors < 0 && (iAvailableProcessors = Runtime.getRuntime().availableProcessors() - 1) <= 0) {
            iAvailableProcessors = 1;
        }
        iAvailableProcessors = iAvailableProcessors > 32767 ? 32767 : iAvailableProcessors;
        long j = -iAvailableProcessors;
        long j2 = ((j << 48) & (-281474976710656L)) | ((j << 32) & 281470681743360L);
        int i2 = ((1 - iAvailableProcessors) & 65535) | (o << 16);
        int i3 = iAvailableProcessors > 1 ? iAvailableProcessors - 1 : 1;
        int i4 = i3 | (i3 >>> 1);
        int i5 = i4 | (i4 >>> 2);
        int i6 = i5 | (i5 >>> 4);
        int i7 = i6 | (i6 >>> 8);
        this.f3387h = "FJPool.commonPool-worker-";
        this.g = new b[((i7 | (i7 >>> 16)) + 1) << 1];
        this.f3388i = si3Var;
        this.j = uncaughtExceptionHandler;
        this.c = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        this.e = i2;
        this.f = iAvailableProcessors;
        this.a = j2;
    }

    public static AccessControlContext b(Permission... permissionArr) {
        Permissions permissions = new Permissions();
        for (Permission permission : permissionArr) {
            permissions.add(permission);
        }
        return new AccessControlContext(new ProtectionDomain[]{new ProtectionDomain(null, permissions)});
    }

    public static void k(c cVar, long j, long j2) {
        while (true) {
            Unsafe unsafe = p;
            long longVolatile = unsafe.getLongVolatile(cVar, j);
            c cVar2 = cVar;
            long j3 = j;
            if (unsafe.compareAndSwapLong(cVar2, j3, longVolatile, longVolatile + j2)) {
                return;
            }
            cVar = cVar2;
            j = j3;
        }
    }

    public static Object m(long j, Object obj) {
        Unsafe unsafe;
        Object objectVolatile;
        do {
            unsafe = p;
            objectVolatile = unsafe.getObjectVolatile(obj, j);
        } while (!ni3.a(unsafe, obj, j, objectVolatile));
        return objectVolatile;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public static void n(Executor executor, ti3 ti3Var) {
        int i2;
        b bVar;
        b[] bVarArr;
        int length;
        int i3;
        int length2;
        if (!(executor instanceof c)) {
            return;
        }
        c cVar = (c) executor;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof wi3) {
            wi3 wi3Var = (wi3) threadCurrentThread;
            if (wi3Var.a == cVar) {
                bVar = wi3Var.b;
            } else {
                i2 = ((d6a) e6a.g.get()).a;
                if (i2 != 0 || (bVarArr = cVar.g) == null || (length = bVarArr.length) <= 0) {
                    bVar = null;
                } else {
                    bVar = bVarArr[i2 & (length - 1) & 126];
                }
            }
        } else {
            i2 = ((d6a) e6a.g.get()).a;
            if (i2 != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
        }
        if (bVar == null) {
            return;
        }
        while (true) {
            int i4 = bVar.f;
            int i5 = bVar.g;
            FJTask[] fJTaskArr = bVar.f3385h;
            if (fJTaskArr == null || (i3 = i4 - i5) >= 0 || (length2 = fJTaskArr.length) <= 0) {
                return;
            }
            long j = (((long) ((length2 - 1) & i4)) << t) + ((long) s);
            Unsafe unsafe = p;
            FJTask fJTask = (FJTask) unsafe.getObjectVolatile(fJTaskArr, j);
            if (ti3Var.isReleasable()) {
                return;
            }
            int i6 = i4 + 1;
            if (i4 == bVar.f) {
                if (fJTask == null) {
                    if (i3 == -1) {
                        return;
                    }
                } else {
                    if (!(fJTask instanceof jj1)) {
                        return;
                    }
                    if (mi3.a(unsafe, fJTaskArr, j, fJTask)) {
                        bVar.f = i6;
                        fJTask.doExec();
                    }
                }
            }
        }
    }

    public static void r(ti3 ti3Var) {
        wi3 wi3Var;
        c cVar;
        b bVar;
        long j = q;
        Thread threadCurrentThread = Thread.currentThread();
        if (!(threadCurrentThread instanceof wi3) || (cVar = (wi3Var = (wi3) threadCurrentThread).a) == null || (bVar = wi3Var.b) == null) {
            while (!ti3Var.isReleasable() && !ti3Var.block()) {
            }
            return;
        }
        while (!ti3Var.isReleasable()) {
            int iG0 = cVar.g0(bVar);
            if (iG0 != 0) {
                do {
                    long j2 = 0;
                    try {
                        if (ti3Var.isReleasable()) {
                            break;
                        }
                    } finally {
                        k(cVar, j, iG0 > 0 ? 281474976710656L : 0L);
                    }
                } while (!ti3Var.block());
                return;
            }
        }
    }

    public final b U(wi3 wi3Var) {
        int i2;
        int length;
        wi3Var.setDaemon(true);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.j;
        if (uncaughtExceptionHandler != null) {
            wi3Var.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        b bVar = new b(this, wi3Var);
        int i3 = this.f & 65536;
        String str = this.f3387h;
        if (str == null) {
            return bVar;
        }
        synchronized (str) {
            try {
                b[] bVarArr = this.g;
                int i4 = this.d - 1640531527;
                this.d = i4;
                i2 = 0;
                if (bVarArr != null && (length = bVarArr.length) > 1) {
                    int i5 = length - 1;
                    int i6 = i4 & i5;
                    int i7 = ((i4 << 1) | 1) & i5;
                    int i8 = length >>> 1;
                    while (true) {
                        b bVar2 = bVarArr[i7];
                        if (bVar2 == null || bVar2.a == 1073741824) {
                            break;
                            break;
                        }
                        i8--;
                        if (i8 == 0) {
                            i7 = length | 1;
                            break;
                        }
                        i7 = (i7 + 2) & i5;
                    }
                    int i9 = i3 | i7 | (i4 & 1073610752);
                    bVar.d = i9;
                    bVar.a = i9;
                    if (i7 < length) {
                        bVarArr[i7] = bVar;
                    } else {
                        int i10 = length << 1;
                        b[] bVarArr2 = new b[i10];
                        bVarArr2[i7] = bVar;
                        int i11 = i10 - 1;
                        while (i2 < length) {
                            b bVar3 = bVarArr[i2];
                            if (bVar3 != null) {
                                bVarArr2[bVar3.d & i11 & 126] = bVar3;
                            }
                            int i12 = i2 + 1;
                            if (i12 >= length) {
                                break;
                            }
                            bVarArr2[i12] = bVarArr[i12];
                            i2 += 2;
                        }
                        this.g = bVarArr2;
                    }
                    i2 = i6;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        wi3Var.setName(str.concat(Integer.toString(i2)));
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x00b4 A[EDGE_INSN: B:99:0x00b4->B:48:0x00b4 BREAK  A[LOOP:1: B:9:0x001c->B:46:0x00aa], SYNTHETIC] */
    public final void Y(b bVar) {
        b bVar2;
        int i2;
        boolean z;
        long j;
        int i3;
        b bVar3;
        FJTask[] fJTaskArr;
        int length;
        c cVar = this;
        b bVar4 = bVar;
        bVar4.a();
        int iC = bVar4.d ^ e6a.c();
        if (iC == 0) {
            iC = 1;
        }
        int i4 = 0;
        while (true) {
            b[] bVarArr = cVar.g;
            if (bVarArr == null) {
                return;
            }
            int length2 = bVarArr.length;
            int i5 = length2 - 1;
            int i6 = iC;
            int i7 = length2;
            boolean z2 = false;
            while (true) {
                if (i7 <= 0) {
                    bVar2 = bVar4;
                    i2 = 65536;
                    break;
                }
                int i8 = i6 & i5;
                if (i8 < 0 || i8 >= length2 || (bVar3 = bVarArr[i8]) == null) {
                    i3 = i7;
                    bVar2 = bVar4;
                    i2 = 65536;
                    if (z2) {
                        break;
                    } else {
                        i6++;
                    }
                } else {
                    int i9 = bVar3.f;
                    if (i9 - bVar3.g >= 0 || (fJTaskArr = bVar3.f3385h) == null || (length = fJTaskArr.length) <= 0) {
                        i3 = i7;
                        bVar2 = bVar4;
                        i2 = 65536;
                        if (z2) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i10 = bVar3.d;
                        long j2 = (((long) ((length - 1) & i9)) << t) + ((long) s);
                        Unsafe unsafe = p;
                        FJTask fJTask = (FJTask) unsafe.getObjectVolatile(fJTaskArr, j2);
                        if (fJTask != null) {
                            int i11 = i9 + 1;
                            i3 = i7;
                            if (i9 == bVar3.f && mi3.a(unsafe, fJTaskArr, j2, fJTask)) {
                                bVar3.f = i11;
                                if (i11 - bVar3.g < 0 && i10 != i4) {
                                    cVar.Z();
                                }
                                bVar2 = bVar;
                                bVar2.e = i10;
                                fJTask.doExec();
                                if ((bVar2.d & 65536) != 0) {
                                    bVar2.b(1024);
                                } else {
                                    bVar2.c(1024);
                                }
                                wi3 wi3Var = bVar2.j;
                                bVar2.c++;
                                bVar2.e = 0;
                                if (wi3Var != null) {
                                    wi3Var.a();
                                }
                                i4 = i10;
                            } else {
                                bVar2 = bVar;
                            }
                        } else {
                            bVar2 = bVar;
                            i3 = i7;
                        }
                        z2 = true;
                    }
                }
                i7 = i3 - 1;
                bVar4 = bVar2;
            }
            if (z2) {
                int i12 = (i6 << 13) ^ i6;
                int i13 = i12 ^ (i12 >>> 17);
                iC = i13 ^ (i13 << 5);
            } else {
                int i14 = bVar2.a;
                if (i14 >= 0) {
                    int i15 = (i14 + i2) | Integer.MIN_VALUE;
                    bVar2.a = i15;
                    do {
                        j = cVar.a;
                        bVar2.b = (int) j;
                    } while (!p.compareAndSwapLong(cVar, q, j, (((long) i15) & 4294967295L) | ((j - 281474976710656L) & (-4294967296L))));
                } else {
                    int i16 = bVar2.b;
                    bVar2.e = -1073741824;
                    int i17 = 0;
                    while (bVar2.a < 0) {
                        int i18 = cVar.f;
                        if (i18 < 0) {
                            return;
                        }
                        long j3 = cVar.a;
                        int i19 = (65535 & i18) + ((int) (j3 >> 48));
                        if (i19 > 0 || (i18 & 262144) == 0) {
                            z = false;
                        } else {
                            z = false;
                            if (cVar.m0(false, false)) {
                                return;
                            }
                        }
                        int i20 = i17 + 1;
                        if ((i20 & 1) == 0) {
                            Thread.interrupted();
                        } else {
                            if (i19 > 0 || i16 == 0 || i14 != ((int) j3)) {
                                LockSupport.park(this);
                            } else {
                                long jCurrentTimeMillis = System.currentTimeMillis() + cVar.c;
                                LockSupport.parkUntil(cVar, jCurrentTimeMillis);
                                if (cVar.a == j3 && jCurrentTimeMillis - System.currentTimeMillis() <= 20) {
                                    if (p.compareAndSwapLong(cVar, q, j3, (((long) i16) & 4294967295L) | ((j3 - 4294967296L) & (-4294967296L)))) {
                                        bVar2.a = 1073741824;
                                        return;
                                    }
                                }
                            }
                            cVar = this;
                            i17 = i20;
                        }
                        cVar = this;
                        i17 = i20;
                    }
                    bVar2.e = 0;
                }
                iC = i6;
                i4 = 0;
            }
            bVar4 = bVar2;
        }
    }

    public final void Z() {
        int i2;
        b bVar;
        c cVar;
        while (true) {
            long j = this.a;
            if (j >= 0) {
                return;
            }
            int i3 = (int) j;
            if (i3 == 0) {
                if ((140737488355328L & j) != 0) {
                    this.d0(j);
                    return;
                }
                return;
            }
            b[] bVarArr = this.g;
            if (bVarArr == null || bVarArr.length <= (i2 = 65535 & i3) || (bVar = bVarArr[i2]) == null) {
                return;
            }
            int i4 = i3 & Integer.MAX_VALUE;
            int i5 = bVar.a;
            long j2 = (((long) bVar.b) & 4294967295L) | ((281474976710656L + j) & (-4294967296L));
            wi3 wi3Var = bVar.j;
            if (i3 == i5) {
                cVar = this;
                if (p.compareAndSwapLong(cVar, q, j, j2)) {
                    bVar.a = i4;
                    if (bVar.e < 0) {
                        LockSupport.unpark(wi3Var);
                        return;
                    }
                    return;
                }
            } else {
                cVar = this;
            }
            this = cVar;
        }
    }

    public final int a(b bVar, FJTask fJTask, long j) {
        long j2;
        b bVar2;
        FJTask[] fJTaskArr;
        int length;
        if (bVar == null) {
            return 0;
        }
        bVar.g(fJTask);
        int i2 = bVar.e;
        int i3 = bVar.d;
        int i4 = fJTask.status;
        while (i4 >= 0) {
            boolean z = true;
            int iC = e6a.c() | 1;
            b[] bVarArr = this.g;
            if (bVarArr == null) {
                z = false;
                break;
            }
            int length2 = bVarArr.length;
            int i5 = length2 - 1;
            int i6 = -length2;
            while (true) {
                if (i6 >= length2) {
                    z = false;
                    break;
                }
                int i7 = (iC + i6) & i5;
                if (i7 >= 0 && i7 < length2 && (bVar2 = bVarArr[i7]) != null && bVar2.e == i3) {
                    int i8 = bVar2.f;
                    if (i8 - bVar2.g < 0 && (fJTaskArr = bVar2.f3385h) != null && (length = fJTaskArr.length) > 0) {
                        int i9 = bVar2.d;
                        long j3 = (((long) ((length - 1) & i8)) << t) + ((long) s);
                        Unsafe unsafe = p;
                        FJTask fJTask2 = (FJTask) unsafe.getObjectVolatile(fJTaskArr, j3);
                        if (fJTask2 == null) {
                            break;
                        }
                        int i10 = i8 + 1;
                        if (i8 != bVar2.f || i3 != bVar2.e || !mi3.a(unsafe, fJTaskArr, j3, fJTask2)) {
                            break;
                            break;
                            break;
                        }
                        bVar2.f = i10;
                        bVar.e = i9;
                        fJTask2.doExec();
                        bVar.e = i2;
                        break;
                    }
                }
                i6 += 2;
            }
            int i11 = fJTask.status;
            if (i11 >= 0) {
                if (!z) {
                    if (j == 0) {
                        j2 = 0;
                    } else {
                        long jNanoTime = j - System.nanoTime();
                        if (jNanoTime > 0) {
                            j2 = jNanoTime / 1000000;
                            if (j2 <= 0) {
                                j2 = 1;
                            }
                        }
                    }
                    int iG0 = g0(bVar);
                    if (iG0 != 0) {
                        fJTask.internalWait(j2);
                        k(this, q, iG0 > 0 ? 281474976710656L : 0L);
                    }
                    i11 = fJTask.status;
                }
                i4 = i11;
            }
            return i11;
        }
        return i4;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        if (Thread.interrupted()) {
            m53.f();
            return false;
        }
        if (this == m) {
            long nanos = timeUnit.toNanos(j);
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread instanceof wi3) {
                wi3 wi3Var = (wi3) threadCurrentThread;
                if (wi3Var.a == this) {
                    p(wi3Var.b);
                    return false;
                }
            }
            long jNanoTime = System.nanoTime();
            loop0: while (true) {
                FJTask fJTaskS = s();
                if (fJTaskS != null) {
                    fJTaskS.doExec();
                } else {
                    while (true) {
                        long j2 = this.a;
                        int i2 = this.f;
                        int i3 = 65535 & i2;
                        int i4 = ((short) (j2 >>> 32)) + i3;
                        int i5 = i3 + ((int) (j2 >> 48));
                        if ((i2 & (-2146959360)) != 0) {
                            break loop0;
                        }
                        if (i5 > 0) {
                            break;
                        }
                        b[] bVarArr = this.g;
                        if (bVarArr != null) {
                            int i6 = 1;
                            while (true) {
                                if (i6 >= bVarArr.length) {
                                    break;
                                }
                                b bVar = bVarArr[i6];
                                if (bVar != null) {
                                    if ((bVar.e & 1073741824) == 0) {
                                        break;
                                    }
                                    i4--;
                                }
                                i6 += 2;
                            }
                        }
                        if (i4 == 0 && this.a == j2) {
                            break loop0;
                        }
                    }
                    if (System.nanoTime() - jNanoTime > nanos) {
                        break;
                    }
                    Thread.yield();
                }
            }
        } else {
            long nanos2 = timeUnit.toNanos(j);
            if (isTerminated()) {
                return true;
            }
            if (nanos2 > 0) {
                long jNanoTime2 = System.nanoTime() + nanos2;
                synchronized (this) {
                    while (true) {
                        try {
                            if (isTerminated()) {
                                return true;
                            }
                            if (nanos2 <= 0) {
                                return false;
                            }
                            long j3 = nanos2 / 1000000;
                            if (j3 <= 0) {
                                j3 = 1;
                            }
                            wait(j3);
                            nanos2 = jNanoTime2 - System.nanoTime();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final boolean d() {
        wi3 wi3VarA;
        ri3 ri3Var = this.f3388i;
        Throwable th = null;
        if (ri3Var != null) {
            try {
                wi3VarA = ri3Var.a(this);
                if (wi3VarA != null) {
                    try {
                        wi3VarA.start();
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                wi3VarA = null;
            }
        } else {
            wi3VarA = null;
        }
        h(wi3VarA, th);
        return false;
    }

    public final void d0(long j) {
        c cVar;
        long j2 = j;
        while (true) {
            long j3 = ((281474976710656L + j2) & (-281474976710656L)) | ((4294967296L + j2) & 281470681743360L);
            if (this.a == j2) {
                cVar = this;
                if (p.compareAndSwapLong(cVar, q, j2, j3)) {
                    cVar.d();
                    return;
                }
            } else {
                cVar = this;
            }
            j2 = cVar.a;
            if ((140737488355328L & j2) == 0 || ((int) j2) != 0) {
                return;
            } else {
                this = cVar;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        i(runnable instanceof FJTask ? (FJTask) runnable : new FJTask.RunnableExecuteAction(runnable));
    }

    public final int g0(b bVar) {
        int length;
        Thread.State state;
        long j = this.a;
        b[] bVarArr = this.g;
        short s2 = (short) (j >>> 32);
        if (s2 >= 0) {
            if (bVarArr != null && (length = bVarArr.length) > 0 && bVar != null) {
                int i2 = (int) j;
                if (i2 == 0) {
                    if (((int) (j >> 48)) - ((short) (this.e & 65535)) <= 0) {
                        int i3 = this.f & 65535;
                        int i4 = i3 + s2;
                        int i5 = i4;
                        int i6 = 1;
                        int i7 = 0;
                        while (true) {
                            if (i6 >= length) {
                                if (i5 == 0 && this.a == j) {
                                    if (i4 < 32767 && s2 < (this.e >>> 16)) {
                                        break;
                                    }
                                    if (i7 >= i3) {
                                        throw new RejectedExecutionException("Thread limit exceeded replacing blocked worker");
                                    }
                                    Thread.yield();
                                    return 0;
                                }
                            } else {
                                b bVar2 = bVarArr[i6];
                                if (bVar2 != null) {
                                    if (bVar2.e != 0) {
                                        i5--;
                                        wi3 wi3Var = bVar2.j;
                                        if (wi3Var != null && ((state = wi3Var.getState()) == Thread.State.BLOCKED || state == Thread.State.WAITING)) {
                                            i7++;
                                        }
                                    }
                                }
                                i6 += 2;
                            }
                        }
                    } else {
                        return p.compareAndSwapLong(this, q, j, (281474976710655L & j) | ((-281474976710656L) & (j - 281474976710656L))) ? 1 : 0;
                    }
                } else {
                    b bVar3 = bVarArr[i2 & (length - 1)];
                    int i8 = bVar.a;
                    long j2 = (-4294967296L) & (i8 < 0 ? 281474976710656L + j : j);
                    int i9 = i2 & Integer.MAX_VALUE;
                    if (bVar3 != null) {
                        int i10 = bVar3.a;
                        wi3 wi3Var2 = bVar3.j;
                        long j3 = j2 | (((long) bVar3.b) & 4294967295L);
                        if (i10 == i2 && p.compareAndSwapLong(this, q, j, j3)) {
                            bVar3.a = i9;
                            if (bVar3.e < 0) {
                                LockSupport.unpark(wi3Var2);
                            }
                            return i8 < 0 ? -1 : 1;
                        }
                    }
                    return 0;
                }
            }
            return 0;
        }
        return (p.compareAndSwapLong(this, q, j, ((-281470681743361L) & j) | ((4294967296L + j) & 281470681743360L)) && d()) ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0046 A[LOOP:0: B:29:0x0046->B:49:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c A[LOOP:1: B:32:0x006c->B:34:0x0072, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:34:0x0072 A[LOOP:1: B:32:0x006c->B:34:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0076 A[EDGE_INSN: B:50:0x0076->B:35:0x0076 BREAK  A[LOOP:1: B:32:0x006c->B:34:0x0072], SYNTHETIC] */
    public final void h(wi3 wi3Var, Throwable th) {
        b bVar;
        int i2;
        FJTask fJTaskD;
        Unsafe unsafe;
        long j;
        long j2;
        if (wi3Var != null) {
            b bVar2 = wi3Var.b;
            if (bVar2 != null) {
                String str = this.f3387h;
                long j3 = ((long) bVar2.c) & 4294967295L;
                int i3 = bVar2.d & 65535;
                if (str != null) {
                    synchronized (str) {
                        try {
                            b[] bVarArr = this.g;
                            if (bVarArr != null && bVarArr.length > i3 && bVarArr[i3] == bVar2) {
                                bVarArr[i3] = null;
                            }
                            this.b += j3;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                i2 = bVar2.a;
                bVar = bVar2;
            } else {
                bVar = bVar2;
            }
            if (i2 != 1073741824) {
                do {
                    unsafe = p;
                    j = q;
                    j2 = this.a;
                } while (!unsafe.compareAndSwapLong(this, j, j2, ((j2 - 281474976710656L) & (-281474976710656L)) | ((j2 - 4294967296L) & 281470681743360L) | (j2 & 4294967295L)));
            }
            if (bVar != null) {
                while (true) {
                    fJTaskD = bVar.d();
                    if (fJTaskD != null) {
                        break;
                    } else {
                        FJTask.cancelIgnoringExceptions(fJTaskD);
                    }
                }
            }
            if (!m0(false, false) && bVar != null && bVar.f3385h != null) {
                Z();
            }
            if (th == null) {
                FJTask.helpExpungeStaleExceptions();
            } else {
                FJTask.rethrow(th);
            }
        }
        bVar = null;
        i2 = 0;
        if (i2 != 1073741824) {
            do {
                unsafe = p;
                j = q;
                j2 = this.a;
            } while (!unsafe.compareAndSwapLong(this, j, j2, ((j2 - 281474976710656L) & (-281474976710656L)) | ((j2 - 4294967296L) & 281470681743360L) | (j2 & 4294967295L)));
        }
        if (bVar != null) {
            while (true) {
                fJTaskD = bVar.d();
                if (fJTaskD != null) {
                    break;
                    break;
                }
                FJTask.cancelIgnoringExceptions(fJTaskD);
            }
        }
        if (!m0(false, false)) {
            Z();
        }
        if (th == null) {
            FJTask.helpExpungeStaleExceptions();
        } else {
            FJTask.rethrow(th);
        }
    }

    public final boolean h0(FJTask fJTask) {
        int length;
        b bVar;
        int i2 = ((d6a) e6a.g.get()).a;
        b[] bVarArr = this.g;
        return bVarArr != null && (length = bVarArr.length) > 0 && (bVar = bVarArr[(i2 & (length - 1)) & 126]) != null && bVar.h(fJTask);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    public final void i(FJTask fJTask) {
        int length;
        boolean z;
        boolean z2;
        int length2;
        int length3;
        int length4;
        b bVar;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof wi3) {
            wi3 wi3Var = (wi3) threadCurrentThread;
            if (wi3Var.a == this && (bVar = wi3Var.b) != null) {
                bVar.e(fJTask);
                return;
            }
        }
        jm jmVar = e6a.g;
        int i2 = ((d6a) jmVar.get()).a;
        if (i2 == 0) {
            int iAddAndGet = e6a.f2661h.addAndGet(-1640531527);
            if (iAddAndGet == 0) {
                iAddAndGet = 1;
            }
            ((d6a) jmVar.get()).a = iAddAndGet;
            i2 = ((d6a) jmVar.get()).a;
        }
        while (true) {
            int i3 = this.f;
            b[] bVarArr = this.g;
            if ((i3 & 262144) != 0 || bVarArr == null || (length = bVarArr.length) <= 0) {
                break;
            }
            b bVar2 = bVarArr[(length - 1) & i2 & 126];
            if (bVar2 == null) {
                String str = this.f3387h;
                int i4 = (i2 | 1073741824) & (-65538);
                b bVar3 = new b(this, null);
                bVar3.d = i4;
                bVar3.e = 1073741824;
                bVar3.a = 1;
                if (str != null) {
                    synchronized (str) {
                        try {
                            b[] bVarArr2 = this.g;
                            if (bVarArr2 == null || (length4 = bVarArr2.length) <= 0) {
                                z = false;
                            } else {
                                int i5 = i4 & (length4 - 1) & 126;
                                if (bVarArr2[i5] == null) {
                                    bVarArr2[i5] = bVar3;
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                            z2 = z;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    z = false;
                    z2 = false;
                }
                bVar2 = bVar3;
            } else if (bVar2.f()) {
                int i6 = bVar2.f;
                int i7 = bVar2.g;
                FJTask[] fJTaskArr = bVar2.f3385h;
                if (fJTaskArr == null || (length2 = fJTaskArr.length) <= 0) {
                    z2 = true;
                } else {
                    int i8 = length2 - 1;
                    int i9 = i6 - i7;
                    if (i8 + i9 > 0) {
                        fJTaskArr[i8 & i7] = fJTask;
                        bVar2.g = i7 + 1;
                        bVar2.a = 0;
                        if (i9 < 0 && bVar2.f - i7 < -1) {
                            return;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = true;
                    }
                }
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            if (z) {
                if (z2) {
                    try {
                        bVar2.a();
                        int i10 = bVar2.g;
                        FJTask[] fJTaskArr2 = bVar2.f3385h;
                        if (fJTaskArr2 != null && (length3 = fJTaskArr2.length) > 0) {
                            fJTaskArr2[(length3 - 1) & i10] = fJTask;
                            bVar2.g = i10 + 1;
                        }
                        bVar2.a = 0;
                    } catch (Throwable th2) {
                        bVar2.a = 0;
                        throw th2;
                    }
                }
                Z();
                return;
            }
            int i11 = (i2 << 13) ^ i2;
            int i12 = i11 ^ (i11 >>> 17);
            i2 = (i12 << 5) ^ i12;
            ((d6a) e6a.g.get()).a = i2;
        }
        throw new RejectedExecutionException();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                FJTask.AdaptedCallable adaptedCallable = new FJTask.AdaptedCallable((Callable) it.next());
                arrayList.add(adaptedCallable);
                i(adaptedCallable);
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((FJTask) arrayList.get(i2)).quietlyJoin();
            }
            return arrayList;
        } catch (Throwable th) {
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((Future) arrayList.get(i3)).cancel(false);
            }
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return (this.f & 262144) != 0;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return (this.f & 524288) != 0;
    }

    public final boolean m0(boolean z, boolean z2) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j;
        boolean z3;
        boolean z4;
        int i8;
        c cVar = this;
        while (true) {
            int i9 = cVar.f;
            if ((i9 & 262144) != 0) {
                while (true) {
                    int i10 = cVar.f;
                    int i11 = Integer.MIN_VALUE;
                    int i12 = 65535;
                    long j2 = 0;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        while (true) {
                            int i13 = 524288;
                            if ((cVar.f & 524288) != 0) {
                                break;
                            }
                            long j3 = 0;
                            while (true) {
                                long j4 = cVar.a;
                                b[] bVarArr = cVar.g;
                                if (bVarArr != null) {
                                    int i14 = 0;
                                    while (i14 < bVarArr.length) {
                                        b bVar = bVarArr[i14];
                                        if (bVar != null) {
                                            wi3 wi3Var = bVar.j;
                                            while (true) {
                                                FJTask fJTaskD = bVar.d();
                                                if (fJTaskD == null) {
                                                    break;
                                                }
                                                FJTask.cancelIgnoringExceptions(fJTaskD);
                                            }
                                            if (wi3Var != null) {
                                                try {
                                                    wi3Var.interrupt();
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            j4 = (((long) bVar.a) << 32) + ((long) bVar.f) + j4;
                                        }
                                        i14++;
                                        i13 = i13;
                                        j3 = j3;
                                    }
                                }
                                i2 = i13;
                                long j5 = j3;
                                i3 = cVar.f;
                                i4 = i3 & i2;
                                if (i4 != 0) {
                                    break;
                                }
                                if (cVar.g != bVarArr) {
                                    j3 = j5;
                                } else {
                                    if (j5 == j4) {
                                        break;
                                    }
                                    j3 = j4;
                                }
                                i13 = i2;
                            }
                            if (i4 != 0 || (i3 & 65535) + ((short) (cVar.a >>> 32)) > 0) {
                                break;
                            }
                            if (p.compareAndSwapInt(cVar, r, i3, i3 | i2)) {
                                synchronized (this) {
                                    notifyAll();
                                }
                                break;
                            }
                            cVar = this;
                        }
                        return true;
                    }
                    if (z) {
                        i5 = Integer.MIN_VALUE;
                        i6 = i10;
                    } else {
                        while (true) {
                            long j6 = cVar.a;
                            b[] bVarArr2 = cVar.g;
                            if ((i10 & i12) + ((int) (j6 >> 48)) > 0) {
                                i5 = i11;
                                i7 = i12;
                                j = j2;
                                z4 = true;
                                z3 = false;
                            } else if (bVarArr2 != null) {
                                int i15 = 0;
                                while (true) {
                                    if (i15 < bVarArr2.length) {
                                        b bVar2 = bVarArr2[i15];
                                        if (bVar2 != null) {
                                            int i16 = bVar2.e;
                                            int i17 = bVar2.a;
                                            i5 = i11;
                                            int i18 = bVar2.d;
                                            z3 = false;
                                            int i19 = bVar2.f;
                                            if (i19 != bVar2.g || ((i18 & 1) == 1 && (i16 >= 0 || i17 >= 0))) {
                                                i7 = i12;
                                                j = j2;
                                                z4 = true;
                                            } else {
                                                j6 = (((long) i16) << 48) + (((long) i17) << 32) + (((long) i19) << 16) + ((long) i18) + j6;
                                            }
                                        } else {
                                            i5 = i11;
                                        }
                                        i15++;
                                        i11 = i5;
                                        i12 = i12;
                                        j2 = j2;
                                    } else {
                                        i5 = i11;
                                        i7 = i12;
                                        j = j2;
                                        z3 = false;
                                        z4 = false;
                                    }
                                }
                            } else {
                                i5 = i11;
                                i7 = i12;
                                j = j2;
                                z3 = false;
                                z4 = false;
                            }
                            i8 = cVar.f;
                            if ((i8 & i5) != 0) {
                                break;
                            }
                            if (z4) {
                                return z3;
                            }
                            if (cVar.g != bVarArr2) {
                                j2 = j;
                            } else {
                                if (j == j6) {
                                    break;
                                }
                                j2 = j6;
                            }
                            i10 = i8;
                            i12 = i7;
                            i11 = i5;
                        }
                        i6 = i8;
                    }
                    if ((i6 & i5) == 0) {
                        p.compareAndSwapInt(cVar, r, i6, i6 | i5);
                    }
                }
            } else {
                if (!z2 || cVar == m) {
                    return false;
                }
                p.compareAndSwapInt(cVar, r, i9, 262144 | i9);
            }
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new FJTask.AdaptedRunnable(runnable, obj);
    }

    public final void p(b bVar) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        b bVar2;
        FJTask[] fJTaskArr;
        int i4 = bVar.e;
        int i5 = bVar.d & 65536;
        byte b = -1;
        int i6 = i4;
        byte b2 = -1;
        while (true) {
            if (i5 != 0) {
                bVar.b(0);
            } else {
                bVar.c(0);
            }
            if (b2 == b && bVar.a >= 0) {
                b2 = 1;
            }
            int iC = e6a.c();
            b[] bVarArr = this.g;
            long j = 281474976710656L;
            if (bVarArr != null) {
                int length = bVarArr.length;
                int i7 = length - 1;
                int i8 = length;
                z2 = true;
                while (true) {
                    if (i8 <= 0) {
                        i2 = 1073741824;
                        z = true;
                        break;
                    }
                    int i9 = (iC - i8) & i7;
                    if (i9 >= 0 && i9 < length && (bVar2 = bVarArr[i9]) != null) {
                        int i10 = bVar2.f;
                        if (i10 - bVar2.g < 0 && (fJTaskArr = bVar2.f3385h) != null) {
                            i2 = 1073741824;
                            int length2 = fJTaskArr.length;
                            if (length2 > 0) {
                                if (b2 == 0) {
                                    k(this, q, j);
                                    b2 = 1;
                                }
                                long j2 = (((long) ((length2 - 1) & i10)) << t) + ((long) s);
                                Unsafe unsafe = p;
                                FJTask fJTask = (FJTask) unsafe.getObjectVolatile(fJTaskArr, j2);
                                if (fJTask != null) {
                                    int i11 = i10 + 1;
                                    if (i10 == bVar2.f && mi3.a(unsafe, fJTaskArr, j2, fJTask)) {
                                        bVar2.f = i11;
                                        bVar.e = bVar2.d;
                                        fJTask.doExec();
                                        bVar.e = i4;
                                        i6 = i4;
                                    }
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                        } else {
                            i2 = 1073741824;
                        }
                        if ((bVar2.e & i2) == 0) {
                            z2 = false;
                        }
                    }
                    i8--;
                    j = 281474976710656L;
                }
            } else {
                i2 = 1073741824;
                z = true;
                z2 = true;
            }
            if (z2) {
                break;
            }
            if (z) {
                int i12 = i2;
                if (i6 != i12) {
                    bVar.e = i12;
                    i3 = i12;
                } else {
                    i3 = i6;
                }
                if (b2 == 1) {
                    k(this, q, -281474976710656L);
                    i6 = i3;
                    b2 = 0;
                } else {
                    i6 = i3;
                }
            }
            b = -1;
        }
        if (b2 == 0) {
            k(this, q, 281474976710656L);
        }
        bVar.e = i4;
    }

    public final FJTask s() {
        b[] bVarArr;
        int length;
        b bVar;
        int i2;
        FJTask[] fJTaskArr;
        int length2;
        while ((this.f & Integer.MIN_VALUE) == 0 && (bVarArr = this.g) != null && (length = bVarArr.length) > 0) {
            int i3 = length - 1;
            int iC = e6a.c();
            int i4 = iC >>> 16;
            int i5 = iC & i3;
            int i6 = i4 | 1;
            int i7 = i5;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                bVar = bVarArr[i7];
                if (bVar != null) {
                    i2 = bVar.f;
                    i8 += i2;
                    if (i2 - bVar.g < 0 && (fJTaskArr = bVar.f3385h) != null && (length2 = fJTaskArr.length) > 0) {
                        break;
                    }
                }
                i7 = (i7 + i6) & i3;
                if (i7 == i5) {
                    if (i9 == i8) {
                        return null;
                    }
                    i9 = i8;
                    i8 = 0;
                }
            }
            long j = (((long) ((length2 - 1) & i2)) << t) + ((long) s);
            Unsafe unsafe = p;
            FJTask fJTask = (FJTask) unsafe.getObjectVolatile(fJTaskArr, j);
            if (fJTask != null) {
                int i10 = i2 + 1;
                if (i2 == bVar.f && mi3.a(unsafe, fJTaskArr, j, fJTask)) {
                    bVar.f = i10;
                    return fJTask;
                }
            }
        }
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(l);
        }
        m0(false, true);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(l);
        }
        m0(true, true);
        return Collections.EMPTY_LIST;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        runnable.getClass();
        FJTask adaptedRunnableAction = runnable instanceof FJTask ? (FJTask) runnable : new FJTask.AdaptedRunnableAction(runnable);
        i(adaptedRunnableAction);
        return adaptedRunnableAction;
    }

    public final String toString() {
        int i2;
        String str;
        Thread.State state;
        long j = this.b;
        b[] bVarArr = this.g;
        long j2 = 0;
        long j3 = 0;
        if (bVarArr != null) {
            i2 = 0;
            for (int i3 = 0; i3 < bVarArr.length; i3++) {
                b bVar = bVarArr[i3];
                if (bVar != null) {
                    int i4 = bVar.f - bVar.g;
                    int i5 = i4 >= 0 ? 0 : -i4;
                    if ((i3 & 1) == 0) {
                        j3 += (long) i5;
                    } else {
                        j2 += (long) i5;
                        j += ((long) bVar.c) & 4294967295L;
                        wi3 wi3Var = bVar.j;
                        if (wi3Var != null && (state = wi3Var.getState()) != Thread.State.BLOCKED && state != Thread.State.WAITING && state != Thread.State.TIMED_WAITING) {
                            i2++;
                        }
                    }
                }
            }
        } else {
            i2 = 0;
        }
        int i6 = this.f;
        int i7 = 65535 & i6;
        long j4 = this.a;
        int i8 = ((short) (j4 >>> 32)) + i7;
        int i9 = ((int) (j4 >> 48)) + i7;
        int i10 = i9 >= 0 ? i9 : 0;
        if ((524288 & i6) != 0) {
            str = "Terminated";
        } else if ((Integer.MIN_VALUE & i6) != 0) {
            str = "Terminating";
        } else {
            str = (i6 & 262144) != 0 ? "Shutting down" : "Running";
        }
        StringBuilder sb = new StringBuilder();
        dv9.x(sb, super.toString(), "[", str, ", parallelism = ");
        dv9.r(i7, i8, ", size = ", ", active = ", sb);
        dv9.r(i10, i2, ", running = ", ", steals = ", sb);
        sb.append(j);
        ij6.y(sb, j2, ", tasks = ", ", submissions = ");
        return jl5.g(j3, "]", sb);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new FJTask.AdaptedCallable(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        FJTask.AdaptedCallable adaptedCallable = new FJTask.AdaptedCallable(callable);
        i(adaptedCallable);
        return adaptedCallable;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        FJTask.AdaptedRunnable adaptedRunnable = new FJTask.AdaptedRunnable(runnable, obj);
        i(adaptedRunnable);
        return adaptedRunnable;
    }
}
