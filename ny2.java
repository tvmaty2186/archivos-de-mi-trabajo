package defpackage;

import com.liulishuo.okdownload.StatusUtil$Status;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ny2 {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final AtomicInteger f;
    public volatile ThreadPoolExecutor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f3766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public zr0 f3767i;

    public ny2() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.a = 5;
        this.f = new AtomicInteger();
        this.f3766h = new AtomicInteger();
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = arrayList4;
    }

    public final void a(pz2 pz2Var) {
        this.f3766h.incrementAndGet();
        synchronized (this) {
            pz2Var.getClass();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                c(pz2Var, arrayList, arrayList2);
                e(arrayList, arrayList2);
                if (arrayList.size() <= 0) {
                    arrayList2.size();
                }
            } catch (Throwable th) {
                e(arrayList, arrayList2);
                throw th;
            }
        }
        this.f3766h.decrementAndGet();
        i();
    }

    public final synchronized void b(pz2 pz2Var) {
        try {
            iy2 iy2Var = new iy2(pz2Var, true, this.f3767i);
            if (this.c.size() - this.f.get() < this.a) {
                this.c.add(iy2Var);
                ((ThreadPoolExecutor) d()).execute(iy2Var);
            } else {
                this.b.add(iy2Var);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(zr4 zr4Var, ArrayList arrayList, ArrayList arrayList2) {
        try {
            Iterator it = this.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    iy2 iy2Var = (iy2) it.next();
                    pz2 pz2Var = iy2Var.b;
                    if (pz2Var != zr4Var && pz2Var.b != zr4Var.d()) {
                    }
                    if (!iy2Var.f && !iy2Var.g) {
                        it.remove();
                        arrayList.add(iy2Var);
                        return;
                    }
                    return;
                }
                ArrayList arrayList3 = this.c;
                int size = arrayList3.size();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        Object obj = arrayList3.get(i3);
                        i3++;
                        iy2 iy2Var2 = (iy2) obj;
                        pz2 pz2Var2 = iy2Var2.b;
                        if (pz2Var2 == zr4Var || pz2Var2.b == zr4Var.d()) {
                            arrayList.add(iy2Var2);
                            arrayList2.add(iy2Var2);
                            return;
                        }
                    } else {
                        ArrayList arrayList4 = this.d;
                        int size2 = arrayList4.size();
                        while (true) {
                            if (i2 >= size2) {
                                return;
                            }
                            Object obj2 = arrayList4.get(i2);
                            i2++;
                            iy2 iy2Var3 = (iy2) obj2;
                            pz2 pz2Var3 = iy2Var3.b;
                            if (pz2Var3 == zr4Var || pz2Var3.b == zr4Var.d()) {
                                arrayList.add(iy2Var3);
                                arrayList2.add(iy2Var3);
                                return;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ExecutorService d() {
        try {
            if (this.g == null) {
                this.g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ce3(1, "OkDownload Download"));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.g;
    }

    public final synchronized void e(ArrayList arrayList, ArrayList arrayList2) {
        try {
            arrayList2.size();
            int i2 = 0;
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    iy2 iy2Var = (iy2) obj;
                    if (!iy2Var.d()) {
                        arrayList.remove(iy2Var);
                    }
                }
            }
            arrayList.size();
            if (!arrayList.isEmpty()) {
                if (arrayList.size() <= 1) {
                    ((ny0) fd7.c().b.a).c(((iy2) arrayList.get(0)).b, EndCause.CANCELED, null);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList.size();
                    while (i2 < size2) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        arrayList3.add(((iy2) obj2).b);
                    }
                    fd7.c().b.X(arrayList3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean f(pz2 pz2Var) {
        StatusUtil$Status statusUtil$Status;
        if (!pz2Var.l) {
            return false;
        }
        vr0 vr0Var = (vr0) fd7.c().c.a.get(pz2Var.b);
        String str = pz2Var.r.a;
        File fileI = pz2Var.i();
        long length = 0;
        if (vr0Var == null) {
            statusUtil$Status = StatusUtil$Status.UNKNOWN;
        } else if (!vr0Var.f4408i && vr0Var.d() <= 0) {
            statusUtil$Status = StatusUtil$Status.UNKNOWN;
        } else if (fileI != null && fileI.equals(vr0Var.c()) && fileI.exists() && vr0Var.e() == vr0Var.d()) {
            statusUtil$Status = StatusUtil$Status.COMPLETED;
        } else if (str == null && vr0Var.c() != null && vr0Var.c().exists()) {
            statusUtil$Status = StatusUtil$Status.IDLE;
        } else {
            statusUtil$Status = (fileI != null && fileI.equals(vr0Var.c()) && fileI.exists()) ? StatusUtil$Status.IDLE : StatusUtil$Status.UNKNOWN;
        }
        if (statusUtil$Status != StatusUtil$Status.COMPLETED) {
            return false;
        }
        if (pz2Var.r.a == null) {
            fd7.c().f.getClass();
            String str2 = (String) fd7.c().c.b.get(pz2Var.c);
            if (str2 == null) {
                return false;
            }
            pz2Var.r.a = str2;
        }
        mz2 mz2Var = fd7.c().f;
        zr0 zr0Var = this.f3767i;
        mz2Var.getClass();
        zr0Var.getClass();
        vr0 vr0Var2 = new vr0(pz2Var.b, pz2Var.c, pz2Var.t, pz2Var.r.a);
        if (pz2Var.d.getScheme().equals("content")) {
            length = jx6.u(pz2Var.d);
        } else {
            File fileI2 = pz2Var.i();
            if (fileI2 == null) {
                pz2Var.toString();
            } else {
                length = fileI2.length();
            }
        }
        long j = length;
        vr0Var2.g.add(new co0(0L, j, j));
        pz2Var.e = vr0Var2;
        ((ny0) fd7.c().b.a).c(pz2Var, EndCause.COMPLETED, null);
        return true;
    }

    public final boolean g(pz2 pz2Var, ArrayList arrayList) {
        pz pzVar = fd7.c().b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iy2 iy2Var = (iy2) it.next();
            if (!iy2Var.f) {
                if (iy2Var.b.equals(pz2Var)) {
                    if (!iy2Var.g) {
                        ((ny0) pzVar.a).c(pz2Var, EndCause.SAME_TASK_BUSY, null);
                        return true;
                    }
                    this.e.add(iy2Var);
                    it.remove();
                    return false;
                }
                File fileI = iy2Var.b.i();
                File fileI2 = pz2Var.i();
                if (fileI != null && fileI2 != null && fileI.equals(fileI2)) {
                    ((ny0) pzVar.a).c(pz2Var, EndCause.FILE_BUSY, null);
                    return true;
                }
            }
        }
        return false;
    }

    public final synchronized boolean h(pz2 pz2Var) {
        pz2 pz2Var2;
        File fileI;
        pz2 pz2Var3;
        File fileI2;
        int i2 = pz2Var.b;
        File fileI3 = pz2Var.i();
        if (fileI3 == null) {
            return false;
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                iy2 iy2Var = (iy2) obj;
                if (!iy2Var.f && (pz2Var3 = iy2Var.b) != pz2Var && (fileI2 = pz2Var3.i()) != null && fileI3.equals(fileI2)) {
                    return true;
                }
            } else {
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        return false;
                    }
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    iy2 iy2Var2 = (iy2) obj2;
                    if (!iy2Var2.f && (pz2Var2 = iy2Var2.b) != pz2Var && (fileI = pz2Var2.i()) != null && fileI3.equals(fileI)) {
                        return true;
                    }
                }
            }
        }
    }

    public final synchronized void i() {
        try {
            if (this.f3766h.get() > 0) {
                return;
            }
            if (this.c.size() - this.f.get() >= this.a) {
                return;
            }
            if (this.b.isEmpty()) {
                return;
            }
            Iterator it = this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    return;
                }
                iy2 iy2Var = (iy2) it.next();
                it.remove();
                pz2 pz2Var = iy2Var.b;
                if (h(pz2Var)) {
                    ((ny0) fd7.c().b.a).c(pz2Var, EndCause.FILE_BUSY, null);
                } else {
                    this.c.add(iy2Var);
                    ((ThreadPoolExecutor) d()).execute(iy2Var);
                    if (this.c.size() - this.f.get() >= this.a) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
