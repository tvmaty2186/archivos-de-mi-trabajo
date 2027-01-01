package com.facebook.datasource;

import defpackage.l2a;
import defpackage.ty0;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f896i;
    public int j;
    public AtomicInteger k;
    public Throwable l;
    public Map m;
    public final /* synthetic */ j n;

    public i(j jVar) {
        this.n = jVar;
        if (this.k != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new AtomicInteger(0);
                    int size = this.n.a.size();
                    this.j = size;
                    this.f896i = size;
                    this.f895h = new ArrayList(size);
                    for (int i2 = 0; i2 < size; i2++) {
                        e eVar = (e) ((l2a) this.n.a.get(i2)).get();
                        this.f895h.add(eVar);
                        c cVar = (c) eVar;
                        cVar.k(new h(this, i2), ty0.a);
                        if (cVar.a()) {
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(i iVar, int i2, e eVar) {
        e eVarN;
        Throwable th;
        synchronized (iVar) {
            if (eVar == iVar.p()) {
                eVarN = null;
            } else {
                eVarN = eVar == iVar.o(i2) ? iVar.n(i2) : eVar;
            }
        }
        if (eVarN != null) {
            eVarN.close();
        }
        if (i2 == 0) {
            c cVar = (c) eVar;
            iVar.l = cVar.c();
            iVar.m = cVar.a;
        }
        if (iVar.k.incrementAndGet() != iVar.j || (th = iVar.l) == null) {
            return;
        }
        iVar.h(th, iVar.m);
    }

    @Override // com.facebook.datasource.c, com.facebook.datasource.e
    public final synchronized boolean a() {
        e eVarP;
        eVarP = p();
        return eVarP != null && eVarP.a();
    }

    @Override // com.facebook.datasource.c, com.facebook.datasource.e
    public final boolean close() {
        synchronized (this) {
            try {
                if (!super.close()) {
                    return false;
                }
                ArrayList arrayList = this.f895h;
                this.f895h = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    e eVar = (e) arrayList.get(i2);
                    if (eVar != null) {
                        eVar.close();
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.datasource.c, com.facebook.datasource.e
    public final synchronized Object getResult() {
        e eVarP;
        eVarP = p();
        return eVarP != null ? eVarP.getResult() : null;
    }

    public final synchronized e n(int i2) {
        e eVar;
        ArrayList arrayList = this.f895h;
        eVar = null;
        if (arrayList != null && i2 < arrayList.size()) {
            eVar = (e) this.f895h.set(i2, null);
        }
        return eVar;
    }

    public final synchronized e o(int i2) {
        ArrayList arrayList;
        arrayList = this.f895h;
        return (arrayList == null || i2 >= arrayList.size()) ? null : (e) this.f895h.get(i2);
    }

    public final synchronized e p() {
        return o(this.f896i);
    }
}
