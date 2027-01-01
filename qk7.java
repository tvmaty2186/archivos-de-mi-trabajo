package defpackage;

import androidx.compose.ui.text.platform.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qk7 {
    public final a a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public qk7(a aVar, int i2, int i3, int i4, int i5, float f, float f2) {
        this.a = aVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = f;
        this.g = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qk7) {
            qk7 qk7Var = (qk7) obj;
            if (this.a == qk7Var.a && this.b == qk7Var.b && this.c == qk7Var.c && this.d == qk7Var.d && this.e == qk7Var.e && Float.valueOf(this.f).equals(Float.valueOf(qk7Var.f)) && Float.valueOf(this.g).equals(Float.valueOf(qk7Var.g))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + js1.a(this.f, ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        sb.append(this.c);
        sb.append(", startLineIndex=");
        sb.append(this.d);
        sb.append(", endLineIndex=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", bottom=");
        return ij6.p(sb, this.g, ')');
    }
}
