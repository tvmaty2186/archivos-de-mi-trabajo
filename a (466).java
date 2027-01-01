package com.facebook.datasource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ g b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ c d;

    public a(c cVar, boolean z, g gVar, boolean z2) {
        this.d = cVar;
        this.a = z;
        this.b = gVar;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.a;
        g gVar = this.b;
        c cVar = this.d;
        if (z) {
            gVar.b(cVar);
        } else if (this.c) {
            gVar.getClass();
        } else {
            gVar.c(cVar);
        }
    }
}
