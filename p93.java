package defpackage;

import com.bumptech.glide.load.engine.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p93 implements fw8 {
    public final boolean a;
    public final boolean b;
    public final fw8 c;
    public final c d;
    public final ll5 e;
    public int f;
    public boolean g;

    public p93(fw8 fw8Var, boolean z, boolean z2, ll5 ll5Var, c cVar) {
        in7.q(fw8Var, "Argument must not be null");
        this.c = fw8Var;
        this.a = z;
        this.b = z2;
        this.e = ll5Var;
        in7.q(cVar, "Argument must not be null");
        this.d = cVar;
    }

    @Override // defpackage.fw8
    public final Class a() {
        return this.c.a();
    }

    public final synchronized void b() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    public final void c() {
        boolean z;
        synchronized (this) {
            int i2 = this.f;
            if (i2 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i3 = i2 - 1;
            this.f = i3;
            if (i3 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.d(this.e, this);
        }
    }

    @Override // defpackage.fw8
    public final Object get() {
        return this.c.get();
    }

    @Override // defpackage.fw8
    public final int getSize() {
        return this.c.getSize();
    }

    @Override // defpackage.fw8
    public final synchronized void recycle() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
