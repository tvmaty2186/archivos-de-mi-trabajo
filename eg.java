package defpackage;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class eg implements a88 {
    public final /* synthetic */ int a;
    public final Object b;

    public eg(kca[] kcaVarArr) {
        this.a = 3;
        kca[] kcaVarArr2 = kcaVarArr;
        this.b = kcaVarArr2;
        int length = kcaVarArr2.length;
        if (length <= 0) {
            if (length >= 0) {
                throw new IndexOutOfBoundsException(gf8.v("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, 0, Integer.valueOf(length)));
            }
            zg0.p(dv9.h("negative size: ", length));
            throw null;
        }
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((a88) obj).b(new dg(jd0Var, 0), og0Var);
                break;
            case 1:
                jd0Var.getClass();
                og0Var.getClass();
                jd0Var.getClass();
                ((a88) obj).b(new dg(jd0Var, 2), og0Var);
                break;
            case 2:
                ((a88) obj).b(new dg(jd0Var, 3), og0Var);
                break;
            default:
                if (og0Var.a.f4322h == null) {
                    jd0Var.g(1, null);
                } else if (!c(0, jd0Var, og0Var)) {
                    jd0Var.g(1, null);
                }
                break;
        }
    }

    public boolean c(int i2, jd0 jd0Var, og0 og0Var) {
        kca[] kcaVarArr = (kca[]) this.b;
        dw8 dw8Var = og0Var.a.f4322h;
        while (true) {
            if (i2 >= kcaVarArr.length) {
                i2 = -1;
                break;
            }
            if (kcaVarArr[i2].a(dw8Var)) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            return false;
        }
        kcaVarArr[i2].b(new jca(this, jd0Var, og0Var, i2), og0Var);
        return true;
    }

    public eg(a88 a88Var) {
        this.a = 1;
        a88Var.getClass();
        this.b = a88Var;
    }

    public /* synthetic */ eg(a88 a88Var, int i2) {
        this.a = i2;
        this.b = a88Var;
    }
}
