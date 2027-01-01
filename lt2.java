package defpackage;

import com.newleaf.app.android.victor.hall.bean.TagBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lt2 {
    public final TagBean a;
    public final int b;
    public final int c;
    public final int d;

    public lt2(TagBean tagBean, int i2, int i3, int i4) {
        tagBean.getClass();
        this.a = tagBean;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lt2)) {
            return false;
        }
        lt2 lt2Var = (lt2) obj;
        return Intrinsics.b(this.a, lt2Var.a) && this.b == lt2Var.b && this.c == lt2Var.c && this.d == lt2Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ItemData(tagBean=");
        sb.append(this.a);
        sb.append(", shelfId=");
        sb.append(this.b);
        sb.append(", shelfPosition=");
        return js1.h(this.c, this.d, ", index=", ")", sb);
    }
}
