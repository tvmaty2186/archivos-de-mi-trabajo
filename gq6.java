package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.SparseArray;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gq6 {
    public static final ThreadPoolExecutor y = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ce3(1, "OkDownload file io"));
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vr0 f2884i;
    public final pz2 j;
    public final zr0 k;
    public final boolean l;
    public final boolean m;
    public volatile Future n;
    public volatile Thread o;
    public final fq6 q;
    public String r;
    public IOException s;
    public final ArrayList t;
    public ArrayList u;
    public final SparseArray a = new SparseArray();
    public final SparseArray b = new SparseArray();
    public final AtomicLong c = new AtomicLong();
    public final AtomicLong d = new AtomicLong();
    public boolean e = false;
    public final SparseArray p = new SparseArray();
    public final hm9 v = new hm9(6);
    public final hm9 w = new hm9(6);
    public volatile boolean x = true;

    public gq6(pz2 pz2Var, vr0 vr0Var, zr0 zr0Var) {
        this.j = pz2Var;
        this.f = pz2Var.f3919h;
        this.g = pz2Var.f3920i;
        this.f2883h = pz2Var.j;
        this.f2884i = vr0Var;
        this.k = zr0Var;
        fd7.c().g.getClass();
        this.l = true;
        fd7.c().e.getClass();
        fd7.c().g.getClass();
        this.m = true;
        this.t = new ArrayList();
        this.q = new fq6(this, 0);
        File fileI = pz2Var.i();
        if (fileI != null) {
            this.r = fileI.getAbsolutePath();
        }
    }

    public final synchronized void a(int i2) {
        qz2 qz2Var = (qz2) this.a.get(i2);
        if (qz2Var != null) {
            qz2Var.c.close();
            qz2Var.d.close();
            qz2Var.b.close();
            this.a.remove(i2);
            int i3 = this.j.b;
        }
    }

    public final void b(int i2) {
        this.t.add(Integer.valueOf(i2));
        try {
            IOException iOException = this.s;
            if (iOException != null) {
                throw iOException;
            }
            if (this.n != null && !this.n.isDone()) {
                AtomicLong atomicLong = (AtomicLong) this.b.get(i2);
                if (atomicLong != null && atomicLong.get() > 0) {
                    e(this.v);
                    c(i2, this.v.b);
                }
            } else if (this.n == null) {
                int i3 = this.j.b;
            } else {
                this.n.isDone();
                int i4 = this.j.b;
            }
            a(i2);
        } catch (Throwable th) {
            a(i2);
            throw th;
        }
    }

    public final void c(int i2, boolean z) {
        if (this.n == null || this.n.isDone()) {
            return;
        }
        if (!z) {
            this.p.put(i2, Thread.currentThread());
        }
        if (this.o != null) {
            LockSupport.unpark(this.o);
        } else {
            while (this.o == null) {
                LockSupport.parkNanos(25000000L);
            }
            LockSupport.unpark(this.o);
        }
        if (!z) {
            LockSupport.park();
            return;
        }
        LockSupport.unpark(this.o);
        try {
            this.n.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public final void d() throws IOException {
        int size;
        long j;
        synchronized (this.b) {
            size = this.b.size();
        }
        SparseArray sparseArray = new SparseArray(size);
        int i2 = 0;
        while (true) {
            j = 0;
            if (i2 >= size) {
                break;
            }
            try {
                int iKeyAt = this.a.keyAt(i2);
                long j2 = ((AtomicLong) this.b.get(iKeyAt)).get();
                if (j2 > 0) {
                    sparseArray.put(iKeyAt, Long.valueOf(j2));
                    qz2 qz2Var = (qz2) this.a.get(iKeyAt);
                    qz2Var.c.flush();
                    qz2Var.b.getFileDescriptor().sync();
                }
                i2++;
            } catch (IOException e) {
                e.toString();
                return;
            }
        }
        int size2 = sparseArray.size();
        for (int i3 = 0; i3 < size2; i3++) {
            int iKeyAt2 = sparseArray.keyAt(i3);
            long jLongValue = ((Long) sparseArray.valueAt(i3)).longValue();
            zr0 zr0Var = this.k;
            vr0 vr0Var = this.f2884i;
            vr0 vr0Var2 = (vr0) zr0Var.a.get(vr0Var.a);
            if (vr0Var != vr0Var2) {
                ho3.h("Info not on store!");
                return;
            }
            vr0Var2.b(iKeyAt2).c.addAndGet(jLongValue);
            j += jLongValue;
            ((AtomicLong) this.b.get(iKeyAt2)).addAndGet(-jLongValue);
            int i4 = this.j.b;
            this.f2884i.b(iKeyAt2).c.get();
        }
        this.c.addAndGet(-j);
        this.d.set(SystemClock.uptimeMillis());
    }

    public final void e(hm9 hm9Var) {
        ArrayList arrayList = (ArrayList) hm9Var.d;
        ArrayList arrayList2 = (ArrayList) hm9Var.c;
        arrayList.clear();
        ArrayList arrayList3 = this.t;
        int size = new HashSet((List) arrayList3.clone()).size();
        int size2 = this.u.size();
        pz2 pz2Var = this.j;
        if (size != size2) {
            int i2 = pz2Var.b;
            this.u.size();
            hm9Var.b = false;
        } else {
            int i3 = pz2Var.b;
            this.u.size();
            hm9Var.b = true;
        }
        SparseArray sparseArrayClone = this.a.clone();
        int size3 = sparseArrayClone.size();
        for (int i4 = 0; i4 < size3; i4++) {
            int iKeyAt = sparseArrayClone.keyAt(i4);
            if (arrayList3.contains(Integer.valueOf(iKeyAt)) && !arrayList2.contains(Integer.valueOf(iKeyAt))) {
                arrayList2.add(Integer.valueOf(iKeyAt));
                ((ArrayList) hm9Var.d).add(Integer.valueOf(iKeyAt));
            }
        }
    }

    public final synchronized qz2 f(int i2) {
        qz2 qz2Var;
        Uri uriFromFile;
        try {
            qz2Var = (qz2) this.a.get(i2);
            if (qz2Var == null) {
                boolean zEquals = this.j.d.getScheme().equals("file");
                pz2 pz2Var = this.j;
                if (zEquals) {
                    File fileI = pz2Var.i();
                    if (fileI == null) {
                        throw new FileNotFoundException("Filename is not ready!");
                    }
                    File file = this.j.t;
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("Create parent folder failed!");
                    }
                    if (fileI.createNewFile()) {
                        fileI.getName();
                    }
                    uriFromFile = Uri.fromFile(fileI);
                } else {
                    uriFromFile = pz2Var.d;
                }
                k05 k05Var = fd7.c().g;
                Context context = fd7.c().f2761h;
                int i3 = this.f;
                k05Var.getClass();
                qz2 qz2Var2 = new qz2(context, uriFromFile, i3);
                if (this.l) {
                    co0 co0VarB = this.f2884i.b(i2);
                    long j = co0VarB.c.get() + co0VarB.a;
                    if (j > 0) {
                        qz2Var2.a.position(j);
                        int i4 = this.j.b;
                    }
                }
                if (this.x) {
                    this.k.c(this.j.b);
                }
                if (!this.f2884i.f4408i && this.x && this.m) {
                    long jD = this.f2884i.d();
                    if (zEquals) {
                        File fileI2 = this.j.i();
                        long length = jD - fileI2.length();
                        if (length > 0) {
                            long availableBytes = new StatFs(fileI2.getAbsolutePath()).getAvailableBytes();
                            if (availableBytes < length) {
                                throw new PreAllocateException(length, availableBytes);
                            }
                            qz2Var2.a(jD);
                        }
                    } else {
                        qz2Var2.a(jD);
                    }
                }
                synchronized (this.b) {
                    this.a.put(i2, qz2Var2);
                    this.b.put(i2, new AtomicLong());
                }
                this.x = false;
                qz2Var = qz2Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return qz2Var;
    }

    public final void g() throws IOException {
        int i2;
        int i3;
        int i4 = this.j.b;
        this.o = Thread.currentThread();
        long jUptimeMillis = this.f2883h;
        d();
        while (true) {
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(jUptimeMillis));
            e(this.w);
            hm9 hm9Var = this.w;
            if (hm9Var.b || ((ArrayList) hm9Var.d).size() > 0) {
                hm9 hm9Var2 = this.w;
                boolean z = hm9Var2.b;
                Objects.toString((ArrayList) hm9Var2.d);
                if (this.c.get() > 0) {
                    d();
                }
                ArrayList arrayList = (ArrayList) this.w.d;
                int size = arrayList.size();
                i2 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    Integer num = (Integer) obj;
                    Thread thread = (Thread) this.p.get(num.intValue());
                    this.p.remove(num.intValue());
                    if (thread != null) {
                        LockSupport.unpark(thread);
                    }
                }
                if (this.w.b) {
                    break;
                }
            } else {
                if (this.c.get() < this.g) {
                    i3 = this.f2883h;
                } else {
                    jUptimeMillis = ((long) this.f2883h) - (SystemClock.uptimeMillis() - this.d.get());
                    if (jUptimeMillis <= 0) {
                        d();
                        i3 = this.f2883h;
                    }
                }
                jUptimeMillis = i3;
            }
        }
        int size2 = this.p.size();
        while (true) {
            SparseArray sparseArray = this.p;
            if (i2 >= size2) {
                sparseArray.clear();
                int i6 = this.j.b;
                return;
            } else {
                Thread thread2 = (Thread) sparseArray.valueAt(i2);
                if (thread2 != null) {
                    LockSupport.unpark(thread2);
                }
                i2++;
            }
        }
    }
}
