package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ny implements Iterator {
    public boolean a;
    public int b;
    public final /* synthetic */ ty c;

    public ny(ty tyVar) {
        this.c = tyVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.c.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.b;
        ty tyVar = this.c;
        if (i2 == tyVar.a) {
            gha.e();
            return null;
        }
        this.b = i2 + 1;
        this.a = false;
        return new my(tyVar, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.b - 1;
        if (this.a || i2 < 0) {
            gx8.c();
            return;
        }
        this.c.d(i2 << 1);
        this.b--;
        this.a = true;
    }
}
