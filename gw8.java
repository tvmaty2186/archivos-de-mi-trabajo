package defpackage;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gw8 implements k12, h12 {
    public final b a;
    public final v32 b;
    public int c;
    public int d = -1;
    public ll5 e;
    public List f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile pl6 f2893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f2894i;
    public hw8 j;

    public gw8(v32 v32Var, b bVar) {
        this.b = v32Var;
        this.a = bVar;
    }

    @Override // defpackage.k12
    public final boolean a() {
        List list;
        boolean z;
        List list2;
        boolean z2;
        ArrayList arrayListD;
        ArrayList arrayListA = this.b.a();
        if (arrayListA.isEmpty()) {
            return false;
        }
        v32 v32Var = this.b;
        kr8 kr8VarA = v32Var.c.a();
        Class<?> cls = v32Var.d.getClass();
        Class cls2 = v32Var.g;
        Class cls3 = v32Var.k;
        ah6 ah6Var = kr8VarA.f3520h;
        up6 up6Var = (up6) ((AtomicReference) ah6Var.b).getAndSet(null);
        if (up6Var == null) {
            up6Var = new up6(cls, cls2, cls3);
        } else {
            up6Var.a = cls;
            up6Var.b = cls2;
            up6Var.c = cls3;
        }
        synchronized (((uy) ah6Var.c)) {
            list = (List) ((uy) ah6Var.c).get(up6Var);
        }
        ((AtomicReference) ah6Var.b).set(up6Var);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            ee6 ee6Var = kr8VarA.a;
            synchronized (ee6Var) {
                arrayListD = ((ve9) ee6Var.b).D(cls);
            }
            int size = arrayListD.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListD.get(i2);
                i2++;
                ArrayList arrayListS = kr8VarA.c.s((Class) obj, cls2);
                int size2 = arrayListS.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayListS.get(i3);
                    i3++;
                    Class cls4 = (Class) obj2;
                    if (!kr8VarA.f.h(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            z = false;
            ah6 ah6Var2 = kr8VarA.f3520h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (((uy) ah6Var2.c)) {
                ((uy) ah6Var2.c).put(new up6(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList;
        } else {
            z = false;
            list2 = list;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.b.k)) {
                return z;
            }
            StringBuilder sb = new StringBuilder("Failed to find any load path from ");
            sb.append(this.b.d.getClass());
            kd4.j(sb, " to ", this.b.k);
            return z;
        }
        while (true) {
            List list3 = this.f;
            if (list3 != null && this.g < list3.size()) {
                this.f2893h = null;
                boolean z3 = z;
                while (!z3 && this.g < this.f.size()) {
                    List list4 = this.f;
                    int i4 = this.g;
                    this.g = i4 + 1;
                    ql6 ql6Var = (ql6) list4.get(i4);
                    File file = this.f2894i;
                    v32 v32Var2 = this.b;
                    this.f2893h = ql6Var.a(file, v32Var2.e, v32Var2.f, v32Var2.f4343i);
                    if (this.f2893h != null && this.b.c(this.f2893h.c.a()) != null) {
                        this.f2893h.c.c(this.b.o, this);
                        z3 = true;
                    }
                }
                return z3;
            }
            int i5 = this.d + 1;
            this.d = i5;
            if (i5 >= list2.size()) {
                int i6 = this.c + 1;
                this.c = i6;
                if (i6 >= arrayListA.size()) {
                    return z;
                }
                this.d = z ? 1 : 0;
            }
            ll5 ll5Var = (ll5) arrayListA.get(this.c);
            Class cls5 = (Class) list2.get(this.d);
            via viaVarE = this.b.e(cls5);
            v32 v32Var3 = this.b;
            this.j = new hw8(v32Var3.c.a, ll5Var, v32Var3.n, v32Var3.e, v32Var3.f, viaVarE, cls5, v32Var3.f4343i);
            File fileA = v32Var3.f4342h.a().a(this.j);
            this.f2894i = fileA;
            if (fileA != null) {
                this.e = ll5Var;
                this.f = this.b.c.a().f(fileA);
                z2 = false;
                this.g = 0;
            } else {
                z2 = false;
            }
            z = z2;
        }
    }

    @Override // defpackage.k12
    public final void cancel() {
        pl6 pl6Var = this.f2893h;
        if (pl6Var != null) {
            pl6Var.c.cancel();
        }
    }

    @Override // defpackage.h12
    public final void e(Object obj) {
        this.a.d(this.e, obj, this.f2893h.c, DataSource.RESOURCE_DISK_CACHE, this.j);
    }

    @Override // defpackage.h12
    public final void f(Exception exc) {
        this.a.e(this.j, exc, this.f2893h.c, DataSource.RESOURCE_DISK_CACHE);
    }
}
