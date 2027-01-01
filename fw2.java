package defpackage;

import android.os.StatFs;
import android.os.SystemClock;
import com.facebook.binaryresource.a;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.cache.common.CacheEventListener$EvictionReason;
import com.facebook.common.statfs.StatFsHelper$StorageType;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class fw2 {
    public final long a;
    public final long b;
    public long c;
    public final HashSet d;
    public long e;
    public final vu9 f;
    public final e43 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bs8 f2804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p57 f2805i;
    public final iw0 j;
    public final ib9 k;
    public final Object l = new Object();

    public fw2(e43 e43Var, bs8 bs8Var, mr0 mr0Var, q57 q57Var, p57 p57Var, ExecutorService executorService) {
        vu9 vu9Var;
        this.a = mr0Var.a;
        long j = mr0Var.b;
        this.b = j;
        this.c = j;
        synchronized (vu9.class) {
            try {
                if (vu9.f4422h == null) {
                    vu9.f4422h = new vu9();
                }
                vu9Var = vu9.f4422h;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f = vu9Var;
        this.g = e43Var;
        this.f2804h = bs8Var;
        this.e = -1L;
        this.f2805i = p57Var;
        iw0 iw0Var = new iw0();
        iw0Var.a = false;
        iw0Var.b = -1L;
        iw0Var.c = -1L;
        this.j = iw0Var;
        this.k = ib9.e;
        this.d = new HashSet();
        new CountDownLatch(0);
    }

    public final void a(long j) throws IOException {
        e43 e43Var = this.g;
        try {
            ArrayList arrayListC = c(e43Var.f());
            iw0 iw0Var = this.j;
            long jA = iw0Var.a() - j;
            int size = arrayListC.size();
            int i2 = 0;
            int i3 = 0;
            long j2 = 0;
            while (i3 < size) {
                Object obj = arrayListC.get(i3);
                i3++;
                k72 k72Var = (k72) obj;
                if (j2 > jA) {
                    break;
                }
                long jE = e43Var.e(k72Var);
                this.d.remove(k72Var.a);
                if (jE > 0) {
                    i2++;
                    j2 += jE;
                    gz6.J().N();
                }
            }
            iw0Var.b(-j2, -i2);
            e43Var.b();
        } catch (IOException e) {
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            e.getMessage();
            this.f2805i.getClass();
            throw e;
        }
    }

    public final a b(jl9 jl9Var) {
        a aVarA;
        gz6 gz6VarJ = gz6.J();
        try {
            try {
                synchronized (this.l) {
                    try {
                        ArrayList arrayListE = hya.E(jl9Var);
                        String str = null;
                        aVarA = null;
                        for (int i2 = 0; i2 < arrayListE.size() && (aVarA = this.g.a((str = (String) arrayListE.get(i2)), jl9Var)) == null; i2++) {
                        }
                        if (aVarA == null) {
                            this.d.remove(str);
                        } else {
                            str.getClass();
                            this.d.add(str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                gz6VarJ.N();
                return aVarA;
            } catch (Throwable th2) {
                gz6VarJ.N();
                throw th2;
            }
        } catch (IOException unused) {
            p57 p57Var = this.f2805i;
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            p57Var.getClass();
            gz6VarJ.N();
            return null;
        }
    }

    public final ArrayList c(Collection collection) {
        this.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() + 7200000;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            k72 k72Var = (k72) it.next();
            if (k72Var.a() > jCurrentTimeMillis) {
                arrayList.add(k72Var);
            } else {
                arrayList2.add(k72Var);
            }
        }
        this.f2804h.getClass();
        Collections.sort(arrayList2, new se7(11));
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean d(jl9 jl9Var) {
        synchronized (this.l) {
            if (e(jl9Var)) {
                return true;
            }
            try {
                ArrayList arrayListE = hya.E(jl9Var);
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayListE.size()) {
                        return false;
                    }
                    String str = (String) arrayListE.get(i2);
                    if (this.g.d(str, jl9Var)) {
                        this.d.add(str);
                        return true;
                    }
                    i2++;
                }
            } catch (IOException unused) {
                return false;
            }
        }
    }

    public final boolean e(jl9 jl9Var) {
        synchronized (this.l) {
            try {
                ArrayList arrayListE = hya.E(jl9Var);
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayListE.size()) {
                        return false;
                    }
                    if (this.d.contains((String) arrayListE.get(i2))) {
                        return true;
                    }
                    i2++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(px0 px0Var, j jVar) {
        String strJ0;
        a aVarA;
        gz6 gz6VarJ = gz6.J();
        synchronized (this.l) {
            px0Var.getClass();
            try {
                if (px0Var instanceof tp6) {
                    Object obj = ((tp6) px0Var).a.get(0);
                    obj.getClass();
                    strJ0 = hya.j0((px0) obj);
                } else {
                    strJ0 = hya.j0(px0Var);
                }
                try {
                } catch (Throwable th) {
                    gz6VarJ.N();
                    throw th;
                }
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            com.facebook.cache.disk.a aVarH = h(strJ0, px0Var);
            try {
                aVarH.b(jVar);
                synchronized (this.l) {
                    aVarA = aVarH.a();
                    this.d.add(strJ0);
                    this.j.b(aVarA.a.length(), 1L);
                }
                aVarA.a.length();
                this.j.a();
                File file = aVarH.b;
                if (!(!file.exists() || file.delete())) {
                    xi3.d(fw2.class, "Failed to delete temp file");
                }
                gz6VarJ.N();
            } catch (Throwable th2) {
                File file2 = aVarH.b;
                if (!(!file2.exists() || file2.delete())) {
                    xi3.d(fw2.class, "Failed to delete temp file");
                }
                throw th2;
            }
        } catch (IOException e2) {
            xi3.e(fw2.class, "Failed inserting a file into the cache", e2);
            throw e2;
        }
    }

    public final boolean g() {
        boolean z;
        boolean z2;
        long j;
        this.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        iw0 iw0Var = this.j;
        synchronized (iw0Var) {
            z = iw0Var.a;
        }
        boolean z3 = false;
        long jMax = -1;
        if (z) {
            long j2 = this.e;
            if (j2 != -1 && jCurrentTimeMillis - j2 <= 1800000) {
                return false;
            }
        }
        this.k.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j3 = 7200000 + jCurrentTimeMillis2;
        try {
            Iterator it = this.g.f().iterator();
            boolean z4 = false;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                z2 = z3;
                if (!it.hasNext()) {
                    break;
                }
                try {
                    k72 k72Var = (k72) it.next();
                    i2++;
                    if (k72Var.c < 0) {
                        k72Var.c = k72Var.b.a.length();
                    }
                    j4 += k72Var.c;
                    if (k72Var.a() > j3) {
                        if (k72Var.c < 0) {
                            k72Var.c = k72Var.b.a.length();
                        }
                        jMax = Math.max(k72Var.a() - jCurrentTimeMillis2, jMax);
                        z4 = true;
                    }
                    z3 = z2;
                } catch (IOException e) {
                    e = e;
                }
                e = e;
                p57 p57Var = this.f2805i;
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                e.getMessage();
                p57Var.getClass();
                return z2;
            }
            if (z4) {
                p57 p57Var2 = this.f2805i;
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                p57Var2.getClass();
            }
            iw0 iw0Var2 = this.j;
            synchronized (iw0Var2) {
                j = iw0Var2.c;
            }
            long j5 = i2;
            if (j != j5 || this.j.a() != j4) {
                iw0 iw0Var3 = this.j;
                synchronized (iw0Var3) {
                    iw0Var3.c = j5;
                    iw0Var3.b = j4;
                    iw0Var3.a = true;
                }
            }
            this.e = jCurrentTimeMillis2;
            return true;
        } catch (IOException e2) {
            e = e2;
            z2 = z3;
        }
    }

    public final com.facebook.cache.disk.a h(String str, px0 px0Var) {
        synchronized (this.l) {
            boolean zG = g();
            i();
            long jA = this.j.a();
            if (jA > this.c && !zG) {
                iw0 iw0Var = this.j;
                synchronized (iw0Var) {
                    iw0Var.a = false;
                    iw0Var.c = -1L;
                    iw0Var.b = -1L;
                }
                g();
            }
            long j = this.c;
            if (jA > j) {
                CacheEventListener$EvictionReason cacheEventListener$EvictionReason = CacheEventListener$EvictionReason.CACHE_FULL;
                a((j * 9) / 10);
            }
        }
        return this.g.c(px0Var, str);
    }

    public final void i() {
        long availableBlocksLong;
        StatFsHelper$StorageType statFsHelper$StorageType = this.g.isExternal() ? StatFsHelper$StorageType.EXTERNAL : StatFsHelper$StorageType.INTERNAL;
        vu9 vu9Var = this.f;
        long jA = this.b - this.j.a();
        vu9Var.a();
        vu9Var.a();
        ReentrantLock reentrantLock = vu9Var.f;
        if (reentrantLock.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - vu9Var.e > 120000) {
                    vu9Var.a = vu9.b(vu9Var.a, vu9Var.b);
                    vu9Var.c = vu9.b(vu9Var.c, vu9Var.d);
                    vu9Var.e = SystemClock.uptimeMillis();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        StatFs statFs = statFsHelper$StorageType == StatFsHelper$StorageType.INTERNAL ? vu9Var.a : vu9Var.c;
        if (statFs != null) {
            availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } else {
            availableBlocksLong = 0;
        }
        if (availableBlocksLong <= 0 || availableBlocksLong < jA) {
            this.c = this.a;
        } else {
            this.c = this.b;
        }
    }
}
