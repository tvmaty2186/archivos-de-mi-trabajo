package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.newleaf.app.android.victor.util.FoldState;
import com.newleaf.app.android.victor.util.ScreenOrientation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class v69 {
    public static final v69 n = new v69(false, false, ScreenOrientation.PORTRAIT, false, 0, 0, false, FoldState.UNKNOWN, false, false, false, 0, 0);
    public final boolean a;
    public final boolean b;
    public final ScreenOrientation c;
    public final boolean d;
    public final int e;
    public final int f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FoldState f4361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4362i;
    public final boolean j;
    public final boolean k;
    public final int l;
    public final int m;

    public v69(boolean z, boolean z2, ScreenOrientation screenOrientation, boolean z3, int i2, int i3, boolean z4, FoldState foldState, boolean z5, boolean z6, boolean z7, int i4, int i5) {
        screenOrientation.getClass();
        foldState.getClass();
        this.a = z;
        this.b = z2;
        this.c = screenOrientation;
        this.d = z3;
        this.e = i2;
        this.f = i3;
        this.g = z4;
        this.f4361h = foldState;
        this.f4362i = z5;
        this.j = z6;
        this.k = z7;
        this.l = i4;
        this.m = i5;
    }

    public static v69 a(v69 v69Var, boolean z, FoldState foldState, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4) {
        boolean z5 = v69Var.a;
        boolean z6 = v69Var.b;
        ScreenOrientation screenOrientation = v69Var.c;
        boolean z7 = v69Var.d;
        int i5 = v69Var.e;
        int i6 = v69Var.f;
        boolean z8 = (i4 & 64) != 0 ? v69Var.g : z;
        FoldState foldState2 = (i4 & 128) != 0 ? v69Var.f4361h : foldState;
        boolean z9 = (i4 & 256) != 0 ? v69Var.f4362i : z2;
        boolean z10 = (i4 & 512) != 0 ? v69Var.j : z3;
        boolean z11 = (i4 & 1024) != 0 ? v69Var.k : z4;
        int i7 = (i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? v69Var.l : i2;
        int i8 = (i4 & 4096) != 0 ? v69Var.m : i3;
        v69Var.getClass();
        screenOrientation.getClass();
        foldState2.getClass();
        return new v69(z5, z6, screenOrientation, z7, i5, i6, z8, foldState2, z9, z10, z11, i7, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v69)) {
            return false;
        }
        v69 v69Var = (v69) obj;
        return this.a == v69Var.a && this.b == v69Var.b && this.c == v69Var.c && this.d == v69Var.d && this.e == v69Var.e && this.f == v69Var.f && this.g == v69Var.g && this.f4361h == v69Var.f4361h && this.f4362i == v69Var.f4362i && this.j == v69Var.j && this.k == v69Var.k && this.l == v69Var.l && this.m == v69Var.m;
    }

    public final int hashCode() {
        return Integer.hashCode(this.m) + ij6.d(this.l, qub.a(qub.a(qub.a((this.f4361h.hashCode() + qub.a(ij6.d(this.f, ij6.d(this.e, qub.a((this.c.hashCode() + qub.a(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31), 31), 31, this.g)) * 31, 31, this.f4362i), 31, this.j), 31, this.k), 31);
    }

    public final String toString() {
        String str;
        String str2;
        boolean z = this.d;
        boolean z2 = this.g;
        if (z || (z2 && this.f4362i)) {
            str = "LargeScreen";
        } else {
            str = z2 ? "Foldable" : ReactProgressBarViewManager.DEFAULT_STYLE;
        }
        if (z2) {
            str2 = ", foldState=" + this.f4361h;
        } else {
            str2 = "";
        }
        StringBuilder sbL = v10.l(this.e, "ScreenConfig(", str, ", ", "x");
        sbL.append(this.f);
        sbL.append("dp, orientation=");
        sbL.append(this.c);
        sbL.append(str2);
        sbL.append(")");
        return sbL.toString();
    }
}
