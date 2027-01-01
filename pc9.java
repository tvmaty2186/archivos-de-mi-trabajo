package defpackage;

import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pc9 {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final int d;
    public final int e;
    public final boolean f;
    public final VoteNextSeasonBean g;

    public pc9(String str, String str2, ArrayList arrayList, int i2, int i3, boolean z, VoteNextSeasonBean voteNextSeasonBean) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = i2;
        this.e = i3;
        this.f = z;
        this.g = voteNextSeasonBean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc9)) {
            return false;
        }
        pc9 pc9Var = (pc9) obj;
        return Intrinsics.b(this.a, pc9Var.a) && this.b.equals(pc9Var.b) && this.c.equals(pc9Var.c) && this.d == pc9Var.d && this.e == pc9Var.e && this.f == pc9Var.f && Intrinsics.b(this.g, pc9Var.g);
    }

    public final int hashCode() {
        int iA = qub.a(ij6.d(this.e, ij6.d(this.d, (this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b)) * 31, 31), 31), 31, this.f);
        VoteNextSeasonBean voteNextSeasonBean = this.g;
        return iA + (voteNextSeasonBean == null ? 0 : voteNextSeasonBean.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("CacheData(seriesId=", this.a, ", seriesName=", this.b, ", items=");
        sbO.append(this.c);
        sbO.append(", curPage=");
        sbO.append(this.d);
        sbO.append(", limit=");
        sbO.append(this.e);
        sbO.append(", isFinished=");
        sbO.append(this.f);
        sbO.append(", voteSeasonBean=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
