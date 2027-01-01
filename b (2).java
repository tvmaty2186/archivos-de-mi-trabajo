package java8.util.concurrent;

import defpackage.lva;
import defpackage.mi3;
import defpackage.ui3;
import defpackage.wi3;
import java.util.concurrent.RejectedExecutionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public static final Unsafe k;
    public static final long l;
    public static final int m;
    public static final int n;
    public volatile int a;
    public int b;
    public int c;
    public int d;
    public volatile int e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FJTask[] f3385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f3386i;
    public final wi3 j;
    public int g = 4096;
    public volatile int f = 4096;

    static {
        Unsafe unsafe = lva.a;
        k = unsafe;
        try {
            l = unsafe.objectFieldOffset(b.class.getDeclaredField("a"));
            m = unsafe.arrayBaseOffset(FJTask[].class);
            int iArrayIndexScale = unsafe.arrayIndexScale(FJTask[].class);
            if (((iArrayIndexScale - 1) & iArrayIndexScale) != 0) {
                throw new ExceptionInInitializerError("array index scale not a power of two");
            }
            n = 31 - Integer.numberOfLeadingZeros(iArrayIndexScale);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public b(c cVar, wi3 wi3Var) {
        this.f3386i = cVar;
        this.j = wi3Var;
    }

    public final void a() {
        int i2;
        FJTask[] fJTaskArr = this.f3385h;
        int length = fJTaskArr != null ? fJTaskArr.length : 0;
        int i3 = length > 0 ? length << 1 : 8192;
        if (i3 < 8192 || i3 > 67108864) {
            throw new RejectedExecutionException("Queue capacity exceeded");
        }
        FJTask[] fJTaskArr2 = new FJTask[i3];
        this.f3385h = fJTaskArr2;
        if (fJTaskArr == null || (i2 = length - 1) <= 0) {
            return;
        }
        int i4 = this.g;
        int i5 = this.f;
        if (i4 - i5 > 0) {
            int i6 = i3 - 1;
            do {
                long j = (((long) (i5 & i2)) << n) + ((long) m);
                Unsafe unsafe = k;
                FJTask fJTask = (FJTask) unsafe.getObjectVolatile(fJTaskArr, j);
                if (fJTask != null && mi3.a(unsafe, fJTaskArr, j, fJTask)) {
                    fJTaskArr2[i5 & i6] = fJTask;
                }
                i5++;
            } while (i5 != i4);
            ui3.b();
        }
    }

    public final void b(int i2) {
        int i3;
        int length;
        do {
            int i4 = 0;
            while (true) {
                int i5 = this.f;
                int i6 = this.g;
                FJTask[] fJTaskArr = this.f3385h;
                if (fJTaskArr == null || (i3 = i5 - i6) >= 0 || (length = fJTaskArr.length) <= 0) {
                    return;
                }
                int i7 = i5 + 1;
                FJTask fJTask = (FJTask) c.m((((long) (i5 & (length - 1))) << n) + ((long) m), fJTaskArr);
                if (fJTask != null) {
                    this.f = i7;
                    fJTask.doExec();
                    if (i2 != 0 && (i4 = i4 + 1) == i2) {
                        return;
                    }
                }
            }
        } while (i3 != -1);
    }

    public final void c(int i2) {
        int length;
        while (true) {
            int i3 = this.f;
            int i4 = this.g;
            FJTask[] fJTaskArr = this.f3385h;
            if (fJTaskArr == null || i3 == i4 || (length = fJTaskArr.length) <= 0) {
                return;
            }
            int i5 = i4 - 1;
            FJTask fJTask = (FJTask) c.m((((long) ((length - 1) & i5)) << n) + ((long) m), fJTaskArr);
            if (fJTask == null) {
                return;
            }
            this.g = i5;
            ui3.b();
            fJTask.doExec();
            if (i2 != 0 && (i2 = i2 - 1) == 0) {
                return;
            }
        }
    }

    public final FJTask d() {
        int i2;
        int length;
        while (true) {
            int i3 = this.f;
            int i4 = this.g;
            FJTask[] fJTaskArr = this.f3385h;
            if (fJTaskArr == null || (i2 = i3 - i4) >= 0 || (length = fJTaskArr.length) <= 0) {
                return null;
            }
            long j = (((long) ((length - 1) & i3)) << n) + ((long) m);
            Unsafe unsafe = k;
            FJTask fJTask = (FJTask) unsafe.getObjectVolatile(fJTaskArr, j);
            int i5 = i3 + 1;
            if (i3 == this.f) {
                if (fJTask != null) {
                    if (mi3.a(unsafe, fJTaskArr, j, fJTask)) {
                        this.f = i5;
                        return fJTask;
                    }
                } else if (i2 == -1) {
                    return null;
                }
            }
        }
    }

    public final void e(FJTask fJTask) {
        int length;
        int i2 = this.g;
        FJTask[] fJTaskArr = this.f3385h;
        if (fJTaskArr == null || (length = fJTaskArr.length) <= 0) {
            return;
        }
        long j = (((long) ((length - 1) & i2)) << n) + ((long) m);
        c cVar = this.f3386i;
        this.g = i2 + 1;
        k.putOrderedObject(fJTaskArr, j, fJTask);
        int i3 = this.f - i2;
        if (i3 == 0) {
            ui3.a();
            cVar.Z();
        } else if (i3 + length == 1) {
            a();
        }
    }

    public final boolean f() {
        return k.compareAndSwapInt(this, l, 0, 1);
    }

    public final void g(FJTask fJTask) {
        FJTask[] fJTaskArr;
        int length;
        int i2 = this.f;
        int i3 = this.g;
        if (i2 - i3 >= 0 || (fJTaskArr = this.f3385h) == null || (length = fJTaskArr.length) <= 0) {
            return;
        }
        int i4 = length - 1;
        int i5 = i3 - 1;
        int i6 = i5;
        while (true) {
            long j = ((i6 & i4) << n) + m;
            Unsafe unsafe = k;
            FJTask fJTask2 = (FJTask) unsafe.getObject(fJTaskArr, j);
            if (fJTask2 == null) {
                return;
            }
            if (fJTask2 == fJTask) {
                if (mi3.a(unsafe, fJTaskArr, j, fJTask2)) {
                    this.g = i5;
                    while (i6 != i5) {
                        int i7 = i6 + 1;
                        int i8 = n;
                        int i9 = m;
                        long j2 = ((i7 & i4) << i8) + i9;
                        Unsafe unsafe2 = k;
                        FJTask fJTask3 = (FJTask) unsafe2.getObject(fJTaskArr, j2);
                        unsafe2.putObjectVolatile(fJTaskArr, j2, (Object) null);
                        unsafe2.putOrderedObject(fJTaskArr, ((i6 & i4) << i8) + i9, fJTask3);
                        i6 = i7;
                    }
                    ui3.b();
                    fJTask2.doExec();
                    return;
                }
                return;
            }
            i6--;
        }
    }

    public final boolean h(FJTask fJTask) {
        int length;
        int i2 = this.g;
        int i3 = i2 - 1;
        FJTask[] fJTaskArr = this.f3385h;
        if (fJTaskArr != null && (length = fJTaskArr.length) > 0) {
            boolean z = true;
            long j = (((long) ((length - 1) & i3)) << n) + ((long) m);
            Unsafe unsafe = k;
            if (((FJTask) unsafe.getObject(fJTaskArr, j)) == fJTask) {
                long j2 = l;
                if (unsafe.compareAndSwapInt(this, j2, 0, 1)) {
                    if (this.g == i2 && this.f3385h == fJTaskArr && mi3.a(unsafe, fJTaskArr, j, fJTask)) {
                        this.g = i3;
                    } else {
                        z = false;
                    }
                    unsafe.putOrderedInt(this, j2, 0);
                    return z;
                }
            }
        }
        return false;
    }
}
