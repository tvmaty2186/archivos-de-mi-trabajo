package defpackage;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cq6 implements i12, h12 {
    public final ArrayList a;
    public final l38 b;
    public int c;
    public Priority d;
    public h12 e;
    public List f;
    public boolean g;

    public cq6(ArrayList arrayList, l38 l38Var) {
        this.b = l38Var;
        if (arrayList.isEmpty()) {
            zg0.p("Must not be empty.");
            throw null;
        }
        this.a = arrayList;
        this.c = 0;
    }

    @Override // defpackage.i12
    public final Class a() {
        return ((i12) this.a.get(0)).a();
    }

    @Override // defpackage.i12
    public final void b() {
        List list = this.f;
        if (list != null) {
            this.b.d(list);
        }
        this.f = null;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((i12) obj).b();
        }
    }

    @Override // defpackage.i12
    public final void c(Priority priority, h12 h12Var) {
        this.d = priority;
        this.e = h12Var;
        this.f = (List) this.b.e();
        ((i12) this.a.get(this.c)).c(priority, this);
        if (this.g) {
            cancel();
        }
    }

    @Override // defpackage.i12
    public final void cancel() {
        this.g = true;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((i12) obj).cancel();
        }
    }

    @Override // defpackage.i12
    public final DataSource d() {
        return ((i12) this.a.get(0)).d();
    }

    @Override // defpackage.h12
    public final void e(Object obj) {
        if (obj != null) {
            this.e.e(obj);
        } else {
            g();
        }
    }

    @Override // defpackage.h12
    public final void f(Exception exc) {
        List list = this.f;
        in7.q(list, "Argument must not be null");
        list.add(exc);
        g();
    }

    public final void g() {
        if (this.g) {
            return;
        }
        if (this.c < this.a.size() - 1) {
            this.c++;
            c(this.d, this.e);
        } else {
            in7.p(this.f);
            this.e.f(new GlideException("Fetch failed", new ArrayList(this.f)));
        }
    }
}
