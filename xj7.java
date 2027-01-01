package defpackage;

import android.graphics.drawable.Drawable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xj7 {
    public final Object a;
    public final Object b;

    public xj7(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static xj7 a(CharSequence charSequence, Drawable drawable) {
        return new xj7(charSequence, drawable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xj7)) {
            return false;
        }
        xj7 xj7Var = (xj7) obj;
        return Objects.equals(xj7Var.a, this.a) && Objects.equals(xj7Var.b, this.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pair{");
        sb.append(this.a);
        sb.append(" ");
        return v10.f(this.b, "}", sb);
    }
}
