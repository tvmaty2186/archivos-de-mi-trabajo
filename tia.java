package defpackage;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tia {
    public static final tia c = new tia(EmptyList.INSTANCE);
    public final int[] a;
    public final List b;

    public tia(EmptyList emptyList) {
        emptyList.getClass();
        this.a = new int[]{0};
        this.b = emptyList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tia.class != obj.getClass()) {
            return false;
        }
        tia tiaVar = (tia) obj;
        return Arrays.equals(this.a, tiaVar.a) && Intrinsics.b(this.b, tiaVar.b);
    }

    public final int hashCode() {
        return dv9.a(Arrays.hashCode(this.a) * 31, 961, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformablePage(originalPageOffsets=");
        sb.append(Arrays.toString(this.a));
        sb.append(", data=");
        return dv9.m(sb, this.b, ", hintOriginalPageOffset=0, hintOriginalIndices=null)");
    }
}
