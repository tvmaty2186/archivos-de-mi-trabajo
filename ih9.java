package defpackage;

import com.airbnb.lottie.b;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ih9 implements up1 {
    public final String a;
    public final List b;
    public final boolean c;

    public ih9(String str, List list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        return new lp1(bVar, ue0Var, this, v16Var);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
