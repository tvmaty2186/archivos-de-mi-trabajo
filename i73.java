package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i73 extends f6c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xj f2997h;

    public i73(xj xjVar) {
        this.f2997h = xjVar;
    }

    @Override // defpackage.f6c
    public final void F(Throwable th) {
        ((m73) this.f2997h.a).d(th);
    }

    @Override // defpackage.f6c
    public final void G(ve9 ve9Var) {
        xj xjVar = this.f2997h;
        xjVar.c = ve9Var;
        ve9 ve9Var2 = (ve9) xjVar.c;
        m73 m73Var = (m73) xjVar.a;
        xjVar.b = new mna(ve9Var2, m73Var.g, m73Var.f3621i, Build.VERSION.SDK_INT >= 34 ? s73.a() : qhc.C());
        m73 m73Var2 = (m73) xjVar.a;
        ArrayList arrayList = new ArrayList();
        m73Var2.a.writeLock().lock();
        try {
            m73Var2.c = 1;
            arrayList.addAll(m73Var2.b);
            m73Var2.b.clear();
            m73Var2.a.writeLock().unlock();
            m73Var2.d.post(new sy0(arrayList, m73Var2.c, (Throwable) null));
        } catch (Throwable th) {
            m73Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
