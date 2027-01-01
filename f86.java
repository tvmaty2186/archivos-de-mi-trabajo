package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f86 extends oy3 {
    public static final Object e = new Object();
    public final Object c;
    public final Object d;

    public f86(kda kdaVar, Object obj, Object obj2) {
        super(kdaVar);
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.oy3, defpackage.kda
    public final int b(Object obj) {
        Object obj2;
        if (e == obj && (obj2 = this.d) != null) {
            obj = obj2;
        }
        return this.b.b(obj);
    }

    @Override // defpackage.oy3, defpackage.kda
    public final hda f(int i2, hda hdaVar, boolean z) {
        this.b.f(i2, hdaVar, z);
        if (iya.a(hdaVar.b, this.d) && z) {
            hdaVar.b = e;
        }
        return hdaVar;
    }

    @Override // defpackage.oy3, defpackage.kda
    public final Object l(int i2) {
        Object objL = this.b.l(i2);
        return iya.a(objL, this.d) ? e : objL;
    }

    @Override // defpackage.oy3, defpackage.kda
    public final jda m(int i2, jda jdaVar, long j) {
        this.b.m(i2, jdaVar, j);
        if (iya.a(jdaVar.a, this.c)) {
            jdaVar.a = jda.q;
        }
        return jdaVar;
    }
}
