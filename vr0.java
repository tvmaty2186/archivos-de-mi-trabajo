package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vr0 {
    public final int a;
    public final String b;
    public String c;
    public final File d;
    public File e;
    public final lz2 f;
    public final ArrayList g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4408i;

    public vr0(int i2, String str, File file, String str2) {
        this.a = i2;
        this.b = str;
        this.d = file;
        if (jx6.z(str2)) {
            this.f = new lz2();
            this.f4407h = true;
        } else {
            this.f = new lz2(str2);
            this.f4407h = false;
            this.e = new File(file, str2);
        }
    }

    public final vr0 a() {
        vr0 vr0Var = new vr0(this.a, this.b, this.d, this.f.a, this.f4407h);
        vr0Var.f4408i = this.f4408i;
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            co0 co0Var = (co0) obj;
            vr0Var.g.add(new co0(co0Var.a, co0Var.b, co0Var.c.get()));
        }
        return vr0Var;
    }

    public final co0 b(int i2) {
        return (co0) this.g.get(i2);
    }

    public final File c() {
        String str = this.f.a;
        if (str == null) {
            return null;
        }
        if (this.e == null) {
            this.e = new File(this.d, str);
        }
        return this.e;
    }

    public final long d() {
        if (this.f4408i) {
            return e();
        }
        Object[] array = this.g.toArray();
        long j = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof co0) {
                    j += ((co0) obj).b;
                }
            }
        }
        return j;
    }

    public final long e() {
        Object[] array = this.g.toArray();
        long j = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof co0) {
                    j = ((co0) obj).c.get() + j;
                }
            }
        }
        return j;
    }

    public final boolean f(pz2 pz2Var) {
        if (!this.d.equals(pz2Var.t) || !this.b.equals(pz2Var.c)) {
            return false;
        }
        String str = pz2Var.r.a;
        if (str != null && str.equals(this.f.a)) {
            return true;
        }
        if (this.f4407h && pz2Var.q) {
            return str == null || str.equals(this.f.a);
        }
        return false;
    }

    public final String toString() {
        return "id[" + this.a + "] url[" + this.b + "] etag[" + this.c + "] taskOnlyProvidedParentPath[" + this.f4407h + "] parent path[" + this.d + "] filename[" + this.f.a + "] block(s):" + this.g.toString();
    }

    public vr0(int i2, String str, File file, String str2, boolean z) {
        this.a = i2;
        this.b = str;
        this.d = file;
        if (jx6.z(str2)) {
            this.f = new lz2();
        } else {
            this.f = new lz2(str2);
        }
        this.f4407h = z;
    }
}
