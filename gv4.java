package defpackage;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gv4 extends i1 {
    public final a a;
    public final int b;
    public final int c;

    public gv4(a aVar, int i2, int i3) {
        this.a = aVar;
        this.b = i2;
        f94.l(i2, i3, aVar.size());
        this.c = i3 - i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        f94.j(i2, this.c);
        return this.a.get(this.b + i2);
    }

    @Override // defpackage.j0
    public final int getSize() {
        return this.c;
    }

    @Override // defpackage.i1, java.util.List
    public final List subList(int i2, int i3) {
        f94.l(i2, i3, this.c);
        int i4 = this.b;
        return new gv4(this.a, i2 + i4, i4 + i3);
    }
}
