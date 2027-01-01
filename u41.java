package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u41 extends ca9 {
    public final a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f4257h;

    public u41(long j, u41 u41Var, a aVar, int i2) {
        super(j, u41Var, i2);
        this.g = aVar;
        this.f4257h = new AtomicReferenceArray(ft0.b * 2);
    }

    @Override // defpackage.ca9
    public final int j() {
        return ft0.b;
    }

    @Override // defpackage.ca9
    public final void k(int i2, CoroutineContext coroutineContext) {
        a aVar;
        int i3 = ft0.b;
        boolean z = i2 >= i3;
        if (z) {
            i2 -= i3;
        }
        this.f4257h.get(i2 * 2);
        while (true) {
            Object objO = o(i2);
            boolean z2 = objO instanceof elb;
            aVar = this.g;
            if (z2 || (objO instanceof flb)) {
                if (n(i2, objO, z ? ft0.j : ft0.k)) {
                    q(i2, null);
                    p(i2, !z);
                    if (z) {
                        aVar.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objO == ft0.j || objO == ft0.k) {
                    break;
                }
                if (objO != ft0.g && objO != ft0.f) {
                    if (objO == ft0.f2797i || objO == ft0.d || objO == ft0.l) {
                        return;
                    }
                    o52.g(objO, "unexpected state: ");
                    return;
                }
            }
        }
        q(i2, null);
        if (z) {
            aVar.getClass();
        }
    }

    public final boolean n(int i2, Object obj, Object obj2) {
        return yz0.v(this.f4257h, (i2 * 2) + 1, obj, obj2);
    }

    public final Object o(int i2) {
        return this.f4257h.get((i2 * 2) + 1);
    }

    public final void p(int i2, boolean z) {
        if (z) {
            a aVar = this.g;
            aVar.getClass();
            aVar.R((this.e * ((long) ft0.b)) + ((long) i2));
        }
        l();
    }

    public final void q(int i2, Object obj) {
        this.f4257h.set(i2 * 2, obj);
    }

    public final void r(int i2, Object obj) {
        this.f4257h.set((i2 * 2) + 1, obj);
    }
}
