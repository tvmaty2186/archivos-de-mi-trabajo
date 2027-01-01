package defpackage;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dna {
    public final uu3 a;
    public final pv3 b;
    public final int c;
    public final int d;
    public final Object e;

    public dna(uu3 uu3Var, pv3 pv3Var, int i2, int i3, Object obj) {
        this.a = uu3Var;
        this.b = pv3Var;
        this.c = i2;
        this.d = i3;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dna)) {
            return false;
        }
        dna dnaVar = (dna) obj;
        return Intrinsics.b(this.a, dnaVar.a) && Intrinsics.b(this.b, dnaVar.b) && this.c == dnaVar.c && this.d == dnaVar.d && Intrinsics.b(this.e, dnaVar.e);
    }

    public final int hashCode() {
        uu3 uu3Var = this.a;
        int iD = ij6.d(this.d, ij6.d(this.c, (((uu3Var == null ? 0 : uu3Var.hashCode()) * 31) + this.b.a) * 31, 31), 31);
        Object obj = this.e;
        return iD + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        String str2 = "Invalid";
        int i2 = this.c;
        if (i2 == 0) {
            str = ReactProgressBarViewManager.DEFAULT_STYLE;
        } else {
            str = i2 == 1 ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        int i3 = this.d;
        if (i3 == 0) {
            str2 = "None";
        } else if (i3 == 1) {
            str2 = "All";
        } else if (i3 == 2) {
            str2 = "Weight";
        } else if (i3 == 3) {
            str2 = "Style";
        }
        sb.append((Object) str2);
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }
}
