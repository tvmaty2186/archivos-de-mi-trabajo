package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sw5 extends mr6 {
    public final x8c a;
    public ds5 b;
    public tw5 c;

    public sw5(x8c x8cVar) {
        this.a = x8cVar;
        if (x8cVar.a == null) {
            x8cVar.a = this;
        } else {
            j2b.h("There is already a listener registered");
            throw null;
        }
    }

    public final void b() {
        ds5 ds5Var = this.b;
        tw5 tw5Var = this.c;
        if (ds5Var == null || tw5Var == null) {
            return;
        }
        super.removeObserver(tw5Var);
        observe(ds5Var, tw5Var);
    }

    @Override // defpackage.vv5
    public final void onActive() {
        x8c x8cVar = this.a;
        x8cVar.c = true;
        x8cVar.e = false;
        x8cVar.d = false;
        x8cVar.j.drainPermits();
        x8cVar.a();
        x8cVar.f4550h = new v00(x8cVar);
        x8cVar.b();
    }

    @Override // defpackage.vv5
    public final void onInactive() {
        this.a.c = false;
    }

    @Override // defpackage.vv5
    public final void removeObserver(jc7 jc7Var) {
        super.removeObserver(jc7Var);
        this.b = null;
        this.c = null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
