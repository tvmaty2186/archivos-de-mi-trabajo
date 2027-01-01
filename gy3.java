package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gy3 implements hv8 {
    public final ArrayList a;

    public gy3(Set set) {
        if (set == null) {
            this.a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.a = arrayList;
        CollectionsKt.N(set, arrayList);
    }

    @Override // defpackage.d88
    public final void a(og0 og0Var, String str) {
        og0Var.getClass();
        str.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).a(og0Var, str);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // defpackage.d88
    public final void b(og0 og0Var, String str, Throwable th, Map map) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).b(og0Var, str, th, map);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // defpackage.d88
    public final void c(og0 og0Var, String str, Map map) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).c(og0Var, str, map);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.d88
    public final void d(og0 og0Var, String str, boolean z) {
        og0Var.getClass();
        str.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).d(og0Var, str, z);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.hv8
    public final void e(og0 og0Var) {
        og0Var.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).e(og0Var);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    @Override // defpackage.d88
    public final void f(og0 og0Var) {
        og0Var.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).f(og0Var);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }

    @Override // defpackage.d88
    public final void g(og0 og0Var, String str) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).g(og0Var, str);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // defpackage.hv8
    public final void h(og0 og0Var, Throwable th) {
        og0Var.getClass();
        th.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).h(og0Var, th);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // defpackage.d88
    public final boolean i(og0 og0Var, String str) {
        og0Var.getClass();
        str.getClass();
        ArrayList arrayList = this.a;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (((hv8) obj).i(og0Var, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.hv8
    public final void j(eg9 eg9Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).j(eg9Var);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // defpackage.hv8
    public final void k(og0 og0Var) {
        og0Var.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((hv8) obj).k(og0Var);
            } catch (Exception e) {
                xi3.g("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e);
            }
        }
    }
}
