package defpackage;

import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hr7 {
    public final String a;
    public final int b;
    public final int c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SeriesCombineInfo f2952h;

    public hr7(String str, int i2, int i3, Integer num, Integer num2, String str2, String str3, SeriesCombineInfo seriesCombineInfo) {
        str.getClass();
        seriesCombineInfo.getClass();
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = num;
        this.e = num2;
        this.f = str2;
        this.g = str3;
        this.f2952h = seriesCombineInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr7)) {
            return false;
        }
        hr7 hr7Var = (hr7) obj;
        return Intrinsics.b(this.a, hr7Var.a) && this.b == hr7Var.b && this.c == hr7Var.c && Intrinsics.b(this.d, hr7Var.d) && Intrinsics.b(this.e, hr7Var.e) && Intrinsics.b(this.f, hr7Var.f) && Intrinsics.b(this.g, hr7Var.g) && Intrinsics.b(this.f2952h, hr7Var.f2952h);
    }

    public final int hashCode() {
        int iD = ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31);
        Integer num = this.d;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return this.f2952h.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbL = v10.l(this.b, "PlantGrassSeriesCombineItemModel(pageName=", this.a, ", position=", ", shelfPosition=");
        sbL.append(this.c);
        sbL.append(", hallId=");
        sbL.append(this.d);
        sbL.append(", shelfId=");
        sbL.append(this.e);
        sbL.append(", firstChannelId=");
        sbL.append(this.f);
        sbL.append(", secondChannelId=");
        sbL.append(this.g);
        sbL.append(", seriesInfo=");
        sbL.append(this.f2952h);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ hr7(String str, int i2, int i3, Integer num, SeriesCombineInfo seriesCombineInfo, int i4) {
        this(str, i2, (i4 & 4) != 0 ? 0 : i3, 0, num, "", "", seriesCombineInfo);
    }
}
