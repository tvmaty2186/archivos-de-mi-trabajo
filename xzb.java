package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xzb implements i1c {
    public static final Object c = new Object();
    public volatile zzb a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static xzb b(zzb zzbVar) {
        if (zzbVar instanceof xzb) {
            return (xzb) zzbVar;
        }
        xzb xzbVar = new xzb();
        xzbVar.b = c;
        xzbVar.a = zzbVar;
        return xzbVar;
    }

    @Override // defpackage.i1c
    public final Object a() {
        Object objA;
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.b;
                if (objA == obj2) {
                    objA = this.a.a();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.b = objA;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objA;
    }
}
