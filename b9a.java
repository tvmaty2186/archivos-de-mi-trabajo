package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b9a extends lu0 {
    public final /* synthetic */ yzb p;
    public final /* synthetic */ d9a q;

    public b9a(d9a d9aVar, yzb yzbVar) {
        this.q = d9aVar;
        this.p = yzbVar;
    }

    @Override // defpackage.lu0
    public final void f0(int i2) {
        this.q.m = true;
        this.p.y(i2);
    }

    @Override // defpackage.lu0
    public final void g0(Typeface typeface) {
        d9a d9aVar = this.q;
        Typeface typefaceCreate = Typeface.create(typeface, d9aVar.c);
        d9aVar.n = typefaceCreate;
        d9aVar.m = true;
        this.p.z(typefaceCreate, false);
    }
}
