package com.facebook.datasource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements g {
    public final int a;
    public final /* synthetic */ i b;

    public h(i iVar, int i2) {
        this.b = iVar;
        this.a = i2;
    }

    @Override // com.facebook.datasource.g
    public final void a(e eVar) {
        if (this.a == 0) {
            this.b.i(((c) eVar).d());
        }
    }

    @Override // com.facebook.datasource.g
    public final void b(e eVar) {
        i.m(this.b, this.a, eVar);
    }

    @Override // com.facebook.datasource.g
    public final void c(e eVar) {
        Throwable th;
        int i2;
        if (!eVar.a()) {
            if (((c) eVar).f()) {
                i.m(this.b, this.a, eVar);
                return;
            }
            return;
        }
        i iVar = this.b;
        int i3 = this.a;
        c cVar = (c) eVar;
        boolean zF = cVar.f();
        synchronized (iVar) {
            try {
                int i4 = iVar.f896i;
                if (cVar == iVar.o(i3) && i3 != iVar.f896i) {
                    if (iVar.p() == null || (zF && i3 < iVar.f896i)) {
                        iVar.f896i = i3;
                        i2 = i3;
                    } else {
                        i2 = i4;
                    }
                    while (i4 > i2) {
                        e eVarN = iVar.n(i4);
                        if (eVarN != null) {
                            eVarN.close();
                        }
                        i4--;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (cVar == iVar.p()) {
            iVar.j(null, i3 == 0 && cVar.f(), cVar.a);
        }
        if (iVar.k.incrementAndGet() != iVar.j || (th = iVar.l) == null) {
            return;
        }
        iVar.h(th, iVar.m);
    }
}
