package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wk5 {
    public final Integer a;
    public final String b;
    public final boolean c;
    public boolean d;

    public wk5(Integer num, String str, boolean z) {
        this.a = num;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk5)) {
            return false;
        }
        wk5 wk5Var = (wk5) obj;
        return Intrinsics.b(this.a, wk5Var.a) && Intrinsics.b(this.b, wk5Var.b) && this.c == wk5Var.c;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChannelJumpInfo(channelId=");
        sb.append(this.a);
        sb.append(", channelId2=");
        sb.append(this.b);
        sb.append(", refreshFromServer=");
        return js1.l(sb, this.c, ")");
    }
}
