package com.google.common.hash;

import defpackage.fz9;
import defpackage.x7c;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class Striped64 extends Number {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    volatile transient long base;
    volatile transient int busy;
    volatile transient e[] cells;
    static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    static {
        try {
            Unsafe unsafeD = d();
            a = unsafeD;
            b = unsafeD.objectFieldOffset(Striped64.class.getDeclaredField("base"));
            c = unsafeD.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    public static Unsafe d() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                x7c.o("Could not initialize intrinsics", e.getCause());
                return null;
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new fz9());
        }
    }

    public final boolean casBase(long j, long j2) {
        return a.compareAndSwapLong(this, b, j, j2);
    }

    public final boolean casBusy() {
        return a.compareAndSwapInt(this, c, 0, 1);
    }

    public abstract long fn(long j, long j2);

    public final void internalReset(long j) {
        e[] eVarArr = this.cells;
        this.base = j;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                if (eVar != null) {
                    eVar.a = j;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    public final void retryUpdate(long j, int[] iArr, boolean z) {
        int iNextInt;
        int[] iArr2;
        boolean z2;
        int length;
        boolean z3;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            threadHashCode.set(iArr2);
            iNextInt = rng.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        boolean z4 = false;
        int i2 = iNextInt;
        boolean z5 = z;
        while (true) {
            e[] eVarArr = this.cells;
            if (eVarArr != null && (length = eVarArr.length) > 0) {
                e eVar = eVarArr[(length - 1) & i2];
                if (eVar == null) {
                    if (this.busy == 0) {
                        e eVar2 = new e(j);
                        if (this.busy == 0 && casBusy()) {
                            try {
                                e[] eVarArr2 = this.cells;
                                if (eVarArr2 == null || (length2 = eVarArr2.length) <= 0) {
                                    z3 = false;
                                } else {
                                    int i3 = (length2 - 1) & i2;
                                    if (eVarArr2[i3] == null) {
                                        eVarArr2[i3] = eVar2;
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                }
                                this.busy = 0;
                                if (z3) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.busy = 0;
                                throw th;
                            }
                        }
                    }
                    z4 = false;
                    int i4 = i2 ^ (i2 << 13);
                    int i5 = i4 ^ (i4 >>> 17);
                    i2 = i5 ^ (i5 << 5);
                    iArr2[0] = i2;
                } else {
                    if (z5) {
                        long j2 = eVar.a;
                        if (eVar.a(j2, fn(j2, j))) {
                            return;
                        }
                        if (length >= NCPU || this.cells != eVarArr) {
                            z4 = false;
                        } else if (!z4) {
                            z4 = true;
                        } else if (this.busy == 0 && casBusy()) {
                            try {
                                if (this.cells == eVarArr) {
                                    e[] eVarArr3 = new e[length << 1];
                                    for (int i6 = 0; i6 < length; i6++) {
                                        eVarArr3[i6] = eVarArr[i6];
                                    }
                                    this.cells = eVarArr3;
                                }
                                this.busy = 0;
                                z4 = false;
                            } catch (Throwable th2) {
                                this.busy = 0;
                                throw th2;
                            }
                        }
                    } else {
                        z5 = true;
                    }
                    int i7 = i2 ^ (i2 << 13);
                    int i8 = i7 ^ (i7 >>> 17);
                    i2 = i8 ^ (i8 << 5);
                    iArr2[0] = i2;
                }
            } else if (this.busy == 0 && this.cells == eVarArr && casBusy()) {
                try {
                    if (this.cells == eVarArr) {
                        e[] eVarArr4 = new e[2];
                        eVarArr4[i2 & 1] = new e(j);
                        this.cells = eVarArr4;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.busy = 0;
                    if (z2) {
                        return;
                    }
                } catch (Throwable th3) {
                    this.busy = 0;
                    throw th3;
                }
            } else {
                long j3 = this.base;
                if (casBase(j3, fn(j3, j))) {
                    return;
                }
            }
        }
    }
}
