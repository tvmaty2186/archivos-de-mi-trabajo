package defpackage;

import com.newleaf.app.android.victor.bean.JumpValue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yk5 {
    public final int a;
    public final String b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JumpValue f4639h;

    public yk5(int i2, String str, boolean z, String str2, String str3, String str4, Integer num, JumpValue jumpValue, int i3) {
        str = (i3 & 2) != 0 ? null : str;
        z = (i3 & 16) != 0 ? false : z;
        str2 = (i3 & 32) != 0 ? null : str2;
        str3 = (i3 & 128) != 0 ? null : str3;
        str4 = (i3 & 256) != 0 ? null : str4;
        num = (i3 & 512) != 0 ? null : num;
        jumpValue = (i3 & 1024) != 0 ? null : jumpValue;
        this.a = i2;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = num;
        this.f4639h = jumpValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk5)) {
            return false;
        }
        yk5 yk5Var = (yk5) obj;
        return this.a == yk5Var.a && Intrinsics.b(this.b, yk5Var.b) && this.c == yk5Var.c && Intrinsics.b(this.d, yk5Var.d) && Intrinsics.b(this.e, yk5Var.e) && Intrinsics.b(this.f, yk5Var.f) && Intrinsics.b(this.g, yk5Var.g) && Intrinsics.b(this.f4639h, yk5Var.f4639h);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iA = qub.a((iHashCode + (str == null ? 0 : str.hashCode())) * 29791, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iA + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        JumpValue jumpValue = this.f4639h;
        return iHashCode5 + (jumpValue != null ? jumpValue.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = dv9.n(this.a, "JumpPosData(jumpPos=", ", url=", this.b, ", version=null, h5Id=null, hasEmailSend=");
        sbN.append(this.c);
        sbN.append(", email=");
        sbN.append(this.d);
        sbN.append(", title=null, whatsappPhone=");
        dv9.x(sbN, this.e, ", whatsappMsg=", this.f, ", condition=");
        sbN.append(this.g);
        sbN.append(", jumpValue=");
        sbN.append(this.f4639h);
        sbN.append(")");
        return sbN.toString();
    }
}
