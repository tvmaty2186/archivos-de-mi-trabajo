package defpackage;

import java.util.Iterator;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class p56 extends n56 implements Iterator, bl5 {
    public p56(MapBuilder mapBuilder) {
        super(mapBuilder);
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        int i2 = this.b;
        MapBuilder mapBuilder = this.a;
        if (i2 >= mapBuilder.length) {
            gha.e();
            return null;
        }
        int i3 = this.b;
        this.b = i3 + 1;
        this.c = i3;
        Object[] objArr = mapBuilder.valuesArray;
        objArr.getClass();
        Object obj = objArr[this.c];
        b();
        return obj;
    }
}
