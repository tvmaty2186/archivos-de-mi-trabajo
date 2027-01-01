package defpackage;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a12 implements k12, h12 {
    public final List a;
    public final v32 b;
    public final j12 c;
    public int d = -1;
    public ll5 e;
    public List f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile pl6 f16h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f17i;

    public a12(List list, v32 v32Var, j12 j12Var) {
        this.a = list;
        this.b = v32Var;
        this.c = j12Var;
    }

    @Override // defpackage.k12
    public final boolean a() {
        while (true) {
            List list = this.f;
            boolean z = false;
            if (list != null && this.g < list.size()) {
                this.f16h = null;
                while (!z && this.g < this.f.size()) {
                    List list2 = this.f;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    ql6 ql6Var = (ql6) list2.get(i2);
                    File file = this.f17i;
                    v32 v32Var = this.b;
                    this.f16h = ql6Var.a(file, v32Var.e, v32Var.f, v32Var.f4343i);
                    if (this.f16h != null && this.b.c(this.f16h.c.a()) != null) {
                        this.f16h.c.c(this.b.o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i3 = this.d + 1;
            this.d = i3;
            if (i3 >= this.a.size()) {
                return false;
            }
            ll5 ll5Var = (ll5) this.a.get(this.d);
            v32 v32Var2 = this.b;
            File fileA = v32Var2.f4342h.a().a(new b12(ll5Var, v32Var2.n));
            this.f17i = fileA;
            if (fileA != null) {
                this.e = ll5Var;
                this.f = this.b.c.a().f(fileA);
                this.g = 0;
            }
        }
    }

    @Override // defpackage.k12
    public final void cancel() {
        pl6 pl6Var = this.f16h;
        if (pl6Var != null) {
            pl6Var.c.cancel();
        }
    }

    @Override // defpackage.h12
    public final void e(Object obj) {
        this.c.d(this.e, obj, this.f16h.c, DataSource.DATA_DISK_CACHE, this.e);
    }

    @Override // defpackage.h12
    public final void f(Exception exc) {
        this.c.e(this.e, exc, this.f16h.c, DataSource.DATA_DISK_CACHE);
    }
}
