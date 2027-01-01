package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class e86 extends ny3 {
    public static final Object e = new Object();
    public final Object c;
    public final Object d;

    public e86(lda ldaVar, Object obj, Object obj2) {
        super(ldaVar);
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.ny3, defpackage.lda
    public final int b(Object obj) {
        Object obj2;
        if (e == obj && (obj2 = this.d) != null) {
            obj = obj2;
        }
        return this.b.b(obj);
    }

    @Override // defpackage.ny3, defpackage.lda
    public final gda f(int i2, gda gdaVar, boolean z) {
        this.b.f(i2, gdaVar, z);
        if (Objects.equals(gdaVar.b, this.d) && z) {
            gdaVar.b = e;
        }
        return gdaVar;
    }

    @Override // defpackage.ny3, defpackage.lda
    public final Object l(int i2) {
        Object objL = this.b.l(i2);
        return Objects.equals(objL, this.d) ? e : objL;
    }

    @Override // defpackage.ny3, defpackage.lda
    public final ida m(int i2, ida idaVar, long j) {
        this.b.m(i2, idaVar, j);
        if (Objects.equals(idaVar.a, this.c)) {
            idaVar.a = ida.p;
        }
        return idaVar;
    }
}
