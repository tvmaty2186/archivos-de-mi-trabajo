package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gy5 implements fw8, vj3 {
    public static final i93 e = ju1.a0(20, new s57(12));
    public final ov9 a = new ov9();
    public fw8 b;
    public boolean c;
    public boolean d;

    @Override // defpackage.fw8
    public final Class a() {
        return this.b.a();
    }

    public final synchronized void b() {
        this.a.a();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            recycle();
        }
    }

    @Override // defpackage.vj3
    public final ov9 f() {
        return this.a;
    }

    @Override // defpackage.fw8
    public final Object get() {
        return this.b.get();
    }

    @Override // defpackage.fw8
    public final int getSize() {
        return this.b.getSize();
    }

    @Override // defpackage.fw8
    public final synchronized void recycle() {
        this.a.a();
        this.d = true;
        if (!this.c) {
            this.b.recycle();
            this.b = null;
            e.d(this);
        }
    }
}
