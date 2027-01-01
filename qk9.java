package defpackage;

import io.bidmachine.rendering.model.SideType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qk9 {
    public final SideType a;
    public final String b;

    public qk9(SideType sideType, String str) {
        sideType.getClass();
        str.getClass();
        this.a = sideType;
        Locale locale = Locale.ENGLISH;
        this.b = yz0.j(locale, str, locale);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!qk9.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        qk9 qk9Var = (qk9) obj;
        return this.a == qk9Var.a && Intrinsics.b(this.b, qk9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
