package androidx.datastore.preferences.protobuf;

import defpackage.aa4;
import defpackage.gj6;
import defpackage.gy;
import defpackage.lh3;
import defpackage.oh3;
import defpackage.p69;
import defpackage.s64;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p69 {
    public final gj6 a;
    public final w b;
    public final oh3 c;

    public q(w wVar, oh3 oh3Var, gj6 gj6Var) {
        this.b = wVar;
        oh3Var.getClass();
        this.c = oh3Var;
        this.a = gj6Var;
    }

    public static q k(w wVar, oh3 oh3Var, gj6 gj6Var) {
        return new q(wVar, oh3Var, gj6Var);
    }

    @Override // defpackage.p69
    public final void a(Object obj, Object obj2) {
        v.k(this.b, obj, obj2);
    }

    @Override // defpackage.p69
    public final void b(Object obj) {
        ((y) this.b).getClass();
        x xVar = ((n) obj).unknownFields;
        if (xVar.e) {
            xVar.e = false;
        }
        this.c.getClass();
        yz0.o(obj);
        throw null;
    }

    @Override // defpackage.p69
    public final n c() {
        gj6 gj6Var = this.a;
        if (gj6Var instanceof n) {
            return ((n) gj6Var).h();
        }
        n nVar = (n) gj6Var;
        nVar.getClass();
        return ((s64) nVar.b(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER)).b();
    }

    @Override // defpackage.p69
    public final boolean d(Object obj) {
        this.c.getClass();
        yz0.o(obj);
        throw null;
    }

    @Override // defpackage.p69
    public final void e(Object obj, aa4 aa4Var) {
        this.c.getClass();
        yz0.o(obj);
        throw null;
    }

    @Override // defpackage.p69
    public final boolean f(n nVar, n nVar2) {
        y yVar = (y) this.b;
        yVar.getClass();
        x xVar = nVar.unknownFields;
        yVar.getClass();
        return xVar.equals(nVar2.unknownFields);
    }

    @Override // defpackage.p69
    public final void g(Object obj, byte[] bArr, int i2, int i3, gy gyVar) {
        n nVar = (n) obj;
        if (nVar.unknownFields == x.f) {
            nVar.unknownFields = x.c();
        }
        throw yz0.d(obj);
    }

    @Override // defpackage.p69
    public final void h(Object obj, i iVar, lh3 lh3Var) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.p69
    public final int i(n nVar) {
        ((y) this.b).getClass();
        x xVar = nVar.unknownFields;
        int i2 = xVar.d;
        if (i2 != -1) {
            return i2;
        }
        int iC = 0;
        for (int i3 = 0; i3 < xVar.a; i3++) {
            int i4 = xVar.b[i3] >>> 3;
            iC += l.c(3, (ByteString) xVar.c[i3]) + l.h(i4) + l.g(2) + (l.g(1) * 2);
        }
        xVar.d = iC;
        return iC;
    }

    @Override // defpackage.p69
    public final int j(n nVar) {
        ((y) this.b).getClass();
        return nVar.unknownFields.hashCode();
    }
}
