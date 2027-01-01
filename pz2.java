package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pz2 extends zr4 implements Comparable {
    public final int b;
    public final String c;
    public final Uri d;
    public vr0 e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3920i;
    public final int j;
    public final Integer k;
    public final boolean l;
    public final boolean m;
    public final int n;
    public volatile ry2 o;
    public final AtomicLong p = new AtomicLong();
    public final boolean q;
    public final lz2 r;
    public final File s;
    public final File t;
    public File u;
    public String v;

    public pz2(String str, Uri uri, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, String str2, boolean z2, Boolean bool, Integer num) {
        int iA;
        this.c = str;
        this.d = uri;
        this.f = i2;
        this.g = i3;
        this.f3919h = i4;
        this.f3920i = i5;
        this.j = i6;
        this.m = z;
        this.n = i7;
        this.l = z2;
        this.k = num;
        int i8 = 0;
        if (uri.getScheme().equals("file")) {
            File file = new File(uri.getPath());
            if (bool != null) {
                if (bool.booleanValue()) {
                    if (file.exists() && file.isFile()) {
                        l2c.h(file.getPath(), "If you want filename from response please make sure you provide path is directory ");
                        throw null;
                    }
                    str2 = jx6.z(str2) ? str2 : null;
                    this.t = file;
                } else {
                    if (file.exists() && file.isDirectory() && jx6.z(str2)) {
                        l2c.h(file.getPath(), "If you don't want filename from response please make sure you have already provided valid filename or not directory path ");
                        throw null;
                    }
                    if (jx6.z(str2)) {
                        str2 = file.getName();
                        File parentFile = file.getParentFile();
                        this.t = parentFile == null ? new File("/") : parentFile;
                    } else {
                        this.t = file;
                    }
                }
            } else if (file.exists() && file.isDirectory()) {
                bool = Boolean.TRUE;
                this.t = file;
            } else {
                bool = Boolean.FALSE;
                if (file.exists()) {
                    if (!jx6.z(str2) && !file.getName().equals(str2)) {
                        zg0.p("Uri already provided filename!");
                        throw null;
                    }
                    str2 = file.getName();
                    File parentFile2 = file.getParentFile();
                    this.t = parentFile2 == null ? new File("/") : parentFile2;
                } else if (jx6.z(str2)) {
                    str2 = file.getName();
                    File parentFile3 = file.getParentFile();
                    this.t = parentFile3 == null ? new File("/") : parentFile3;
                } else {
                    this.t = file;
                }
            }
            this.q = bool.booleanValue();
        } else {
            this.q = false;
            this.t = new File(uri.getPath());
        }
        if (jx6.z(str2)) {
            this.r = new lz2();
            this.s = this.t;
        } else {
            this.r = new lz2(str2);
            File file2 = new File(this.t, str2);
            this.u = file2;
            this.s = file2;
        }
        zr0 zr0Var = fd7.c().c;
        synchronized (zr0Var) {
            Integer num2 = (Integer) ((HashMap) zr0Var.c.b).get(str + uri + this.r.a);
            Integer num3 = num2 != null ? num2 : null;
            if (num3 == null) {
                int size = zr0Var.a.size();
                int i9 = 0;
                while (true) {
                    if (i9 < size) {
                        vr0 vr0Var = (vr0) zr0Var.a.valueAt(i9);
                        if (vr0Var != null && vr0Var.f(this)) {
                            iA = vr0Var.a;
                            break;
                        }
                        i9++;
                    } else {
                        int size2 = zr0Var.d.size();
                        while (true) {
                            if (i8 >= size2) {
                                iA = zr0Var.a();
                                zr0Var.d.put(iA, new oz2(iA, this));
                                b72 b72Var = zr0Var.c;
                                b72Var.getClass();
                                String str3 = this.c + this.d + this.r.a;
                                ((HashMap) b72Var.b).put(str3, Integer.valueOf(iA));
                                ((SparseArray) b72Var.c).put(iA, str3);
                                break;
                            }
                            zr4 zr4Var = (zr4) zr0Var.d.valueAt(i8);
                            if (zr4Var != null && zr4Var.a(this)) {
                                iA = zr4Var.d();
                                break;
                            }
                            i8++;
                        }
                    }
                }
            } else {
                iA = num3.intValue();
            }
        }
        this.b = iA;
    }

    @Override // defpackage.zr4
    public final String b() {
        return this.r.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((pz2) obj).f - this.f;
    }

    @Override // defpackage.zr4
    public final int d() {
        return this.b;
    }

    @Override // defpackage.zr4
    public final File e() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz2)) {
            return false;
        }
        pz2 pz2Var = (pz2) obj;
        if (pz2Var.b == this.b) {
            return true;
        }
        return a(pz2Var);
    }

    @Override // defpackage.zr4
    public final File f() {
        return this.s;
    }

    @Override // defpackage.zr4
    public final String g() {
        return this.c;
    }

    public final void h(qy2 qy2Var) {
        this.o = qy2Var;
        ny2 ny2Var = fd7.c().a;
        ny2Var.f3766h.incrementAndGet();
        synchronized (ny2Var) {
            Objects.toString(this);
            if (!ny2Var.f(this)) {
                if (!(ny2Var.g(this, ny2Var.b) || ny2Var.g(this, ny2Var.c) || ny2Var.g(this, ny2Var.d))) {
                    int size = ny2Var.b.size();
                    ny2Var.b(this);
                    if (size != ny2Var.b.size()) {
                        Collections.sort(ny2Var.b);
                    }
                }
            }
        }
        ny2Var.f3766h.decrementAndGet();
    }

    public final int hashCode() {
        return (this.c + this.s.toString() + this.r.a).hashCode();
    }

    public final File i() {
        String str = this.r.a;
        if (str == null) {
            return null;
        }
        if (this.u == null) {
            this.u = new File(this.t, str);
        }
        return this.u;
    }

    public final vr0 j() {
        if (this.e == null) {
            zr0 zr0Var = fd7.c().c;
            this.e = (vr0) zr0Var.a.get(this.b);
        }
        return this.e;
    }

    public final String toString() {
        return super.toString() + "@" + this.b + "@" + this.c + "@" + this.t.toString() + "/" + this.r.a;
    }
}
