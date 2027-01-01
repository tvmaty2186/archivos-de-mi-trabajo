package defpackage;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class iy2 implements Comparable, Runnable {
    public static final ThreadPoolExecutor j = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ce3(1, "OkDownload Block"));
    public final String a;
    public final pz2 b;
    public final boolean c;
    public final ArrayList d;
    public volatile hy2 e;
    public volatile boolean f;
    public volatile boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Thread f3333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zr0 f3334i;

    public iy2(pz2 pz2Var, boolean z, zr0 zr0Var) {
        ArrayList arrayList = new ArrayList();
        this.a = "download call: " + pz2Var.b;
        this.b = pz2Var;
        this.c = z;
        this.d = arrayList;
        this.f3334i = zr0Var;
    }

    public final void a(vr0 vr0Var, yr0 yr0Var, ResumeFailedCause resumeFailedCause) {
        ArrayList arrayList = vr0Var.g;
        long j2 = yr0Var.d;
        boolean z = yr0Var.a;
        fd7.c().f.getClass();
        fd7.c().g.getClass();
        pz2 pz2Var = this.b;
        int iIntValue = 1;
        if (z) {
            fd7.c().f.getClass();
            Integer num = pz2Var.k;
            if (num != null) {
                iIntValue = num.intValue();
            } else if (j2 >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                if (j2 < 5242880) {
                    iIntValue = 2;
                } else if (j2 < 52428800) {
                    iIntValue = 3;
                } else {
                    iIntValue = j2 < 104857600 ? 4 : 5;
                }
            }
        }
        arrayList.clear();
        long j3 = iIntValue;
        long j4 = j2 / j3;
        long j5 = 0;
        int i2 = 0;
        long j6 = 0;
        while (i2 < iIntValue) {
            j5 += j6;
            j6 = i2 == 0 ? (j2 % j3) + j4 : j4;
            arrayList.add(new co0(j5, j6));
            i2++;
        }
        ((ny0) fd7.c().b.a).g(pz2Var, vr0Var, resumeFailedCause);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((iy2) obj).b.f - this.b.f;
    }

    public final boolean d() {
        synchronized (this) {
            try {
                if (this.f) {
                    return false;
                }
                if (this.g) {
                    return false;
                }
                int i2 = 1;
                this.f = true;
                SystemClock.uptimeMillis();
                ny2 ny2Var = fd7.c().a;
                synchronized (ny2Var) {
                    int i3 = this.b.b;
                    if (this.c) {
                        ny2Var.f.incrementAndGet();
                    }
                }
                hy2 hy2Var = this.e;
                if (hy2Var != null) {
                    hy2Var.d = true;
                }
                Object[] array = this.d.toArray();
                if (array != null && array.length != 0) {
                    for (Object obj : array) {
                        if (obj instanceof jy2) {
                            jy2 jy2Var = (jy2) obj;
                            if (!jy2Var.o.get() && jy2Var.l != null) {
                                jy2Var.l.interrupt();
                            }
                        }
                    }
                } else if (this.f3333h != null) {
                    int i4 = this.b.b;
                    this.f3333h.interrupt();
                }
                if (hy2Var != null) {
                    gq6 gq6VarB = hy2Var.b();
                    gq6VarB.getClass();
                    gq6.y.execute(new fq6(gq6VarB, i2));
                }
                int i5 = this.b.b;
                SystemClock.uptimeMillis();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02df A[LOOP:0: B:3:0x0025->B:149:0x02df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x004d A[EDGE_INSN: B:217:0x004d->B:6:0x004d BREAK  A[LOOP:0: B:3:0x0025->B:149:0x02df], SYNTHETIC] */
    public final void e() {
        EndCause endCause;
        IOException iOException;
        AtomicInteger atomicInteger;
        boolean z;
        int i2;
        SparseArray sparseArrayClone;
        vr0 vr0Var;
        String str;
        this.f3333h = Thread.currentThread();
        fd7 fd7VarC = fd7.c();
        iy4 iy4Var = fd7VarC.e;
        zr0 zr0Var = this.f3334i;
        pz2 pz2Var = this.b;
        int i3 = pz2Var.b;
        zr0Var.getClass();
        ((ny0) fd7.c().b.a).h(pz2Var);
        int i4 = 0;
        while (true) {
            if (this.b.c.length() <= 0) {
                this.e = new gy2(new IOException("unexpected url: " + this.b.c));
                break;
            }
            if (this.f) {
                break;
            }
            try {
                vr0 vr0VarB = (vr0) this.f3334i.a.get(this.b.b);
                if (vr0VarB == null) {
                    vr0VarB = this.f3334i.b(this.b);
                }
                vr0 vr0Var2 = vr0VarB;
                this.b.e = vr0Var2;
                if (this.f) {
                    break;
                }
                iy4 iy4Var2 = fd7.c().e;
                pz2 pz2Var2 = this.b;
                zr0 zr0Var2 = this.f3334i;
                iy4Var2.getClass();
                hy2 hy2Var = new hy2(new gq6(pz2Var2, vr0Var2, zr0Var2));
                this.e = hy2Var;
                yr0 yr0Var = new yr0(this.b, vr0Var2);
                try {
                    yr0Var.a();
                    pz2 pz2Var3 = this.b;
                    hy2Var.a = pz2Var3.v;
                    b72 b72Var = (b72) iy4Var.a;
                    String absolutePath = pz2Var3.i().getAbsolutePath();
                    synchronized (((HashMap) b72Var.b)) {
                        atomicInteger = (AtomicInteger) ((HashMap) b72Var.b).get(absolutePath);
                    }
                    if (atomicInteger != null && atomicInteger.get() > 0) {
                        synchronized (((HashMap) b72Var.c)) {
                            ((HashMap) b72Var.c).put(absolutePath, Thread.currentThread());
                        }
                        while (atomicInteger.get() > 0) {
                            LockSupport.park(100000000L);
                        }
                    }
                    mz2 mz2Var = fd7.c().f;
                    pz2 pz2Var4 = this.b;
                    long j2 = yr0Var.d;
                    mz2Var.getClass();
                    if (pz2Var4.q) {
                        zr0 zr0Var3 = fd7.c().c;
                        synchronized (zr0Var3) {
                            sparseArrayClone = zr0Var3.a.clone();
                        }
                        int size = sparseArrayClone.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size) {
                                vr0Var = null;
                                break;
                            }
                            vr0Var = (vr0) sparseArrayClone.valueAt(i5);
                            if (vr0Var != vr0Var2 && vr0Var.f(pz2Var4)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        if (vr0Var != null) {
                            zr0Var3.d(vr0Var.a);
                            long jE = vr0Var.e();
                            fd7.c().f.getClass();
                            if (jE > 10240 && (((str = vr0Var.c) == null || str.equals(vr0Var2.c)) && vr0Var.d() == j2 && vr0Var.c() != null && vr0Var.c().exists())) {
                                ArrayList arrayList = vr0Var2.g;
                                arrayList.clear();
                                arrayList.addAll(vr0Var.g);
                                vr0Var2.toString();
                            }
                        }
                    }
                    try {
                        if (yr0Var.b) {
                            xr0 xr0Var = new xr0(this.b, vr0Var2, yr0Var.d);
                            xr0Var.a();
                            if (xr0Var.a) {
                                int i6 = this.b.b;
                                xr0Var.toString();
                                File fileI = this.b.i();
                                if (fileI != null && fileI.exists() && !fileI.delete()) {
                                    throw new IOException("Delete file failed!");
                                }
                                a(vr0Var2, yr0Var, xr0Var.b());
                            } else {
                                ((ny0) fd7VarC.b.a).d(this.b, vr0Var2);
                            }
                        } else {
                            int i7 = this.b.b;
                            yr0Var.toString();
                            File fileI2 = this.b.i();
                            if (fileI2 != null && fileI2.exists() && !fileI2.delete()) {
                                throw new IOException("Delete file failed!");
                            }
                            ResumeFailedCause resumeFailedCause = yr0Var.c;
                            if (resumeFailedCause == null) {
                                throw new IllegalStateException("No cause find with resumable: " + yr0Var.b);
                            }
                            a(vr0Var2, yr0Var, resumeFailedCause);
                        }
                        int size2 = vr0Var2.g.size();
                        ArrayList arrayList2 = new ArrayList(vr0Var2.g.size());
                        ArrayList arrayList3 = new ArrayList();
                        int i8 = 0;
                        while (i8 < size2) {
                            co0 co0VarB = vr0Var2.b(i8);
                            iy4 iy4Var3 = iy4Var;
                            int i9 = size2;
                            if (co0VarB.c.get() == co0VarB.b) {
                                i2 = i4;
                            } else {
                                AtomicLong atomicLong = co0VarB.c;
                                if (atomicLong.get() < 0) {
                                    i2 = i4;
                                } else {
                                    i2 = i4;
                                    if (atomicLong.get() > co0VarB.b) {
                                    }
                                    jy2 jy2Var = new jy2(i8, this.b, vr0Var2, hy2Var, this.f3334i);
                                    arrayList2.add(jy2Var);
                                    arrayList3.add(Integer.valueOf(jy2Var.a));
                                }
                                co0VarB.toString();
                                atomicLong.set(0L);
                                jy2 jy2Var2 = new jy2(i8, this.b, vr0Var2, hy2Var, this.f3334i);
                                arrayList2.add(jy2Var2);
                                arrayList3.add(Integer.valueOf(jy2Var2.a));
                            }
                            i8++;
                            iy4Var = iy4Var3;
                            size2 = i9;
                            i4 = i2;
                        }
                        iy4 iy4Var4 = iy4Var;
                        int i10 = i4;
                        if (!this.f) {
                            hy2Var.b().u = arrayList3;
                            ArrayList arrayList4 = this.d;
                            ArrayList arrayList5 = new ArrayList(arrayList2.size());
                            try {
                                int size3 = arrayList2.size();
                                int i11 = 0;
                                while (i11 < size3) {
                                    Object obj = arrayList2.get(i11);
                                    i11++;
                                    arrayList5.add(j.submit((jy2) obj));
                                }
                                arrayList4.addAll(arrayList2);
                                int size4 = arrayList5.size();
                                int i12 = 0;
                                while (i12 < size4) {
                                    Object obj2 = arrayList5.get(i12);
                                    i12++;
                                    Future future = (Future) obj2;
                                    if (!future.isDone()) {
                                        try {
                                            future.get();
                                        } catch (CancellationException | ExecutionException unused) {
                                        }
                                    }
                                }
                                arrayList4.removeAll(arrayList2);
                            } catch (Throwable th) {
                                try {
                                    int size5 = arrayList5.size();
                                    int i13 = 0;
                                    while (i13 < size5) {
                                        Object obj3 = arrayList5.get(i13);
                                        i13++;
                                        ((Future) obj3).cancel(true);
                                    }
                                    throw th;
                                } catch (Throwable th2) {
                                    arrayList4.removeAll(arrayList2);
                                    throw th2;
                                }
                            }
                        }
                        if (this.f) {
                            break;
                        }
                        if (hy2Var.c) {
                            i4 = i10 + 1;
                            if (i10 < 1) {
                                this.f3334i.d(this.b.b);
                                z = true;
                            }
                            if (!z) {
                                break;
                            } else {
                                iy4Var = iy4Var4;
                            }
                        } else {
                            i4 = i10;
                        }
                        z = false;
                        if (!z) {
                            break;
                            break;
                        }
                        iy4Var = iy4Var4;
                    } catch (IOException e) {
                        hy2Var.f = true;
                        hy2Var.f2971i = e;
                    }
                } catch (IOException e2) {
                    hy2Var.a(e2);
                }
            } catch (IOException e3) {
                this.e = new gy2(e3);
            }
        }
        this.g = true;
        this.d.clear();
        hy2 hy2Var2 = this.e;
        if (this.f || hy2Var2 == null) {
            return;
        }
        if (hy2Var2.e || hy2Var2.f || hy2Var2.c) {
            endCause = EndCause.ERROR;
            iOException = hy2Var2.f2971i;
        } else {
            if (hy2Var2.g) {
                endCause = EndCause.FILE_BUSY;
            } else if (hy2Var2.f2970h) {
                endCause = EndCause.PRE_ALLOCATE_FAILED;
                iOException = hy2Var2.f2971i;
            } else {
                endCause = EndCause.COMPLETED;
            }
            iOException = null;
        }
        g(hy2Var2, endCause, iOException);
    }

    public final void f() {
        ArrayList arrayList;
        ny2 ny2Var = fd7.c().a;
        synchronized (ny2Var) {
            try {
                boolean z = this.c;
                if (ny2Var.e.contains(this)) {
                    arrayList = ny2Var.e;
                } else {
                    arrayList = z ? ny2Var.c : ny2Var.d;
                }
                if (!arrayList.remove(this)) {
                    throw new AssertionError("Call wasn't in-flight!");
                }
                if (z && this.f) {
                    ny2Var.f.decrementAndGet();
                }
                if (z) {
                    ny2Var.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = this.b.b;
    }

    public final void g(hy2 hy2Var, EndCause endCause, IOException iOException) {
        if (endCause == EndCause.CANCELED) {
            throw new IllegalAccessError("can't recognize cancelled on here");
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                this.g = true;
                zr0 zr0Var = this.f3334i;
                int i2 = this.b.b;
                zr0Var.getClass();
                EndCause endCause2 = EndCause.COMPLETED;
                if (endCause == endCause2) {
                    zr0Var.d(i2);
                }
                if (endCause == endCause2) {
                    zr0 zr0Var2 = this.f3334i;
                    int i3 = this.b.b;
                    synchronized (zr0Var2.f) {
                        zr0Var2.f.remove(Integer.valueOf(i3));
                    }
                    iy4 iy4Var = fd7.c().e;
                    hy2Var.b();
                    iy4Var.getClass();
                }
                ((ny0) fd7.c().b.a).c(this.b, endCause, iOException);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            try {
                e();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } finally {
            Thread.currentThread().setName(name);
            f();
        }
    }
}
