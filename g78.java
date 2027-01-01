package defpackage;

import android.graphics.Bitmap;
import io.bidmachine.rendering.model.PrivacySheetParams$ActionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class g78 {
    public final PrivacySheetParams$ActionType a;
    public final String b;
    public final String c;
    public final Bitmap d;

    public g78(PrivacySheetParams$ActionType privacySheetParams$ActionType, String str, String str2, Bitmap bitmap) {
        str.getClass();
        str2.getClass();
        this.a = privacySheetParams$ActionType;
        this.b = str;
        this.c = str2;
        this.d = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g78)) {
            return false;
        }
        g78 g78Var = (g78) obj;
        return this.a == g78Var.a && Intrinsics.b(this.b, g78Var.b) && Intrinsics.b(this.c, g78Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Action(type=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", data=");
        return ij6.i(')', this.c, sb);
    }
}
