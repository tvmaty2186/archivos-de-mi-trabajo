package com.facebook.datasource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements g {
    @Override // com.facebook.datasource.g
    public final void b(e eVar) {
        try {
            d(eVar);
        } finally {
            eVar.close();
        }
    }

    @Override // com.facebook.datasource.g
    public final void c(e eVar) {
        c cVar = (c) eVar;
        boolean zF = cVar.f();
        try {
            e(cVar);
        } finally {
            if (zF) {
                cVar.close();
            }
        }
    }

    public abstract void d(e eVar);

    public abstract void e(c cVar);

    @Override // com.facebook.datasource.g
    public void a(e eVar) {
    }
}
