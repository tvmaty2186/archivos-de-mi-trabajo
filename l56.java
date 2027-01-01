package defpackage;

import java.util.Iterator;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class l56 extends n56 implements Iterator, bl5 {
    public l56(MapBuilder mapBuilder) {
        super(mapBuilder);
    }

    public final void c(StringBuilder sb) {
        int i2 = this.b;
        MapBuilder mapBuilder = this.a;
        if (i2 >= mapBuilder.length) {
            gha.e();
            return;
        }
        int i3 = this.b;
        this.b = i3 + 1;
        this.c = i3;
        Object obj = mapBuilder.keysArray[this.c];
        if (obj == mapBuilder) {
            sb.append("(this Map)");
        } else {
            sb.append(obj);
        }
        sb.append('=');
        Object[] objArr = mapBuilder.valuesArray;
        objArr.getClass();
        Object obj2 = objArr[this.c];
        if (obj2 == mapBuilder) {
            sb.append("(this Map)");
        } else {
            sb.append(obj2);
        }
        b();
    }

    public final int e() {
        int i2 = this.b;
        MapBuilder mapBuilder = this.a;
        if (i2 >= mapBuilder.length) {
            gha.e();
            return 0;
        }
        int i3 = this.b;
        this.b = i3 + 1;
        this.c = i3;
        Object obj = mapBuilder.keysArray[this.c];
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object[] objArr = mapBuilder.valuesArray;
        objArr.getClass();
        Object obj2 = objArr[this.c];
        int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        b();
        return iHashCode2;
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
        m56 m56Var = new m56(mapBuilder, i3);
        b();
        return m56Var;
    }
}
