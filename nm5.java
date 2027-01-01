package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nm5 {
    public final float a;
    public final List b;
    public final int c;
    public final int d;

    public nm5(float f, ArrayList arrayList, int i2, int i3) {
        this.a = f;
        this.b = Collections.unmodifiableList(arrayList);
        this.c = i2;
        this.d = i3;
    }

    public final mm5 a() {
        return (mm5) this.b.get(this.c);
    }

    public final mm5 b() {
        return (mm5) this.b.get(0);
    }

    public final mm5 c() {
        return (mm5) this.b.get(this.d);
    }

    public final mm5 d() {
        return (mm5) v10.c(1, this.b);
    }
}
