package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class maa {
    public final so a;
    public final xaa b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final xe2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutDirection f3629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final tu3 f3630i;
    public final long j;

    public maa(so soVar, xaa xaaVar, List list, int i2, boolean z, int i3, xe2 xe2Var, LayoutDirection layoutDirection, tu3 tu3Var, long j) {
        this.a = soVar;
        this.b = xaaVar;
        this.c = list;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = xe2Var;
        this.f3629h = layoutDirection;
        this.f3630i = tu3Var;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof maa) {
            maa maaVar = (maa) obj;
            if (Intrinsics.b(this.a, maaVar.a) && Intrinsics.b(this.b, maaVar.b) && Intrinsics.b(this.c, maaVar.c) && this.d == maaVar.d && this.e == maaVar.e && this.f == maaVar.f && Intrinsics.b(this.g, maaVar.g) && this.f3629h == maaVar.f3629h && Intrinsics.b(this.f3630i, maaVar.f3630i) && this.j == maaVar.j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.f3630i.hashCode() + ((this.f3629h.hashCode() + ((this.g.hashCode() + ij6.d(this.f, qub.a((dv9.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", placeholders=");
        sb.append(this.c);
        sb.append(", maxLines=");
        sb.append(this.d);
        sb.append(", softWrap=");
        sb.append(this.e);
        sb.append(", overflow=");
        int i2 = this.f;
        if (i2 == 1) {
            str = "Clip";
        } else if (i2 == 2) {
            str = "Ellipsis";
        } else {
            str = i2 == 3 ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.g);
        sb.append(", layoutDirection=");
        sb.append(this.f3629h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f3630i);
        sb.append(", constraints=");
        sb.append((Object) po1.h(this.j));
        sb.append(')');
        return sb.toString();
    }
}
