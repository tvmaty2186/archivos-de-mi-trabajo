package defpackage;

import java.util.List;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zf4 extends lu0 {
    public final List p;
    public final List q;

    public zf4(List list, List list2) {
        this.p = list;
        this.q = list2;
    }

    @Override // defpackage.lu0
    public final Object E(int i2, int i3) {
        Object objH;
        Object obj = this.p.get(i2);
        Object obj2 = this.q.get(i3);
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(hya.o(obj, obj2));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        kf4 kf4Var = kf4.b;
        if (Result.m812isFailureimpl(objH)) {
            objH = kf4Var;
        }
        return (kf4) objH;
    }

    @Override // defpackage.lu0
    public final int G() {
        return this.q.size();
    }

    @Override // defpackage.lu0
    public final int H() {
        return this.p.size();
    }

    @Override // defpackage.lu0
    public final boolean f(int i2, int i3) {
        return hya.j(this.p.get(i2), this.q.get(i3));
    }

    @Override // defpackage.lu0
    public final boolean g(int i2, int i3) {
        return hya.p(this.p.get(i2)).equals(hya.p(this.q.get(i3)));
    }
}
