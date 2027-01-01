package defpackage;

import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n56 {
    public final MapBuilder a;
    public int b;
    public int c = -1;
    public int d;

    public n56(MapBuilder mapBuilder) {
        this.a = mapBuilder;
        this.d = mapBuilder.modCount;
        b();
    }

    public final void a() {
        if (this.a.modCount == this.d) {
            return;
        }
        cp.m();
    }

    public final void b() {
        while (true) {
            int i2 = this.b;
            MapBuilder mapBuilder = this.a;
            if (i2 >= mapBuilder.length) {
                return;
            }
            int[] iArr = mapBuilder.presenceArray;
            int i3 = this.b;
            if (iArr[i3] >= 0) {
                return;
            } else {
                this.b = i3 + 1;
            }
        }
    }

    public final boolean hasNext() {
        return this.b < this.a.length;
    }

    public final void remove() {
        a();
        if (this.c == -1) {
            j2b.h("Call next() before removing element from the iterator.");
            return;
        }
        MapBuilder mapBuilder = this.a;
        mapBuilder.checkIsMutable$kotlin_stdlib();
        mapBuilder.removeEntryAt(this.c);
        this.c = -1;
        this.d = mapBuilder.modCount;
    }
}
