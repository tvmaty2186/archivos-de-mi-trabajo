package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a42 extends pg0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a42(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.pg0
    public final void a() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                break;
            case 1:
                ((AtomicBoolean) obj).set(true);
                break;
            case 2:
                ((fx5) obj).a();
                break;
            case 3:
                ((hx5) obj).a();
                break;
            case 4:
                ((mx5) obj).a();
                break;
            case 5:
                ((hx5) obj).a();
                break;
            default:
                d48 d48Var = (d48) obj;
                if (d48Var.n()) {
                    d48Var.b.c();
                }
                break;
        }
    }

    @Override // defpackage.pg0
    public void b() {
        switch (this.a) {
            case 0:
                b42 b42Var = (b42) this.b;
                if (b42Var.c.f()) {
                    b42Var.f312h.c();
                }
                break;
        }
    }

    private final void e() {
    }
}
