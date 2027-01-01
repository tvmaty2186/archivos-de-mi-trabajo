package defpackage;

import com.facebook.datasource.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cb1 extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final eg9 f422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u45 f423i;
    public final /* synthetic */ int j;

    public cb1(a88 a88Var, eg9 eg9Var, u45 u45Var, int i2) {
        this.j = i2;
        a88Var.getClass();
        this.f422h = eg9Var;
        this.f423i = u45Var;
        w34.y();
        this.a = eg9Var.f;
        w34.y();
        u45Var.j(eg9Var);
        w34.y();
        a88Var.b(new m2(this, 0), eg9Var);
    }

    @Override // com.facebook.datasource.c
    public void b(Object obj) {
        switch (this.j) {
            case 0:
                u62.p((u62) obj);
                break;
        }
    }

    @Override // com.facebook.datasource.c, com.facebook.datasource.e
    public final boolean close() {
        if (!super.close()) {
            return false;
        }
        if (f()) {
            return true;
        }
        u45 u45Var = this.f423i;
        eg9 eg9Var = this.f422h;
        u45Var.e(eg9Var);
        eg9Var.e();
        return true;
    }

    @Override // com.facebook.datasource.c, com.facebook.datasource.e
    public Object getResult() {
        switch (this.j) {
            case 0:
                return u62.n((u62) super.getResult());
            default:
                return super.getResult();
        }
    }

    public final void m(Object obj, int i2, og0 og0Var) {
        og0Var.getClass();
        boolean zA = jd0.a(i2);
        if (j(obj, zA, og0Var.f) && zA) {
            this.f423i.k(this.f422h);
        }
    }
}
