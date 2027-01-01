package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dv3 implements ap1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv3(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ap1
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ev3 ev3Var = (ev3) obj;
                if (ev3Var == null) {
                    ev3Var = new ev3(-3);
                }
                ((j8c) this.b).x(ev3Var);
                return;
            default:
                ev3 ev3Var2 = (ev3) obj;
                synchronized (fv3.c) {
                    try {
                        hl9 hl9Var = fv3.d;
                        ArrayList arrayList = (ArrayList) hl9Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        hl9Var.remove((String) this.b);
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((ap1) arrayList.get(i2)).accept(ev3Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
