package defpackage;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class hq {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public hq(String str, String str2, String str3, String str4) {
        qub.D(str, str2, Build.VERSION.RELEASE);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hq)) {
            return false;
        }
        hq hqVar = (hq) obj;
        if (!Intrinsics.b(this.a, hqVar.a) || !Intrinsics.b(this.b, hqVar.b)) {
            return false;
        }
        String str = Build.VERSION.RELEASE;
        return Intrinsics.b(str, str) && this.c.equals(hqVar.c) && this.d.equals(hqVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.d(y02.d((((this.b.hashCode() + (this.a.hashCode() * 31)) * 31) + 45748921) * 31, 31, Build.VERSION.RELEASE), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApmClientMetadata(channelId=");
        sb.append(this.a);
        sb.append(", clientVersion=");
        sb.append(this.b);
        sb.append(", sdkVersion=0.2.3, deviceVersion=");
        sb.append(Build.VERSION.RELEASE);
        sb.append(", deviceId=");
        sb.append(this.c);
        sb.append(", language=");
        return ij6.i(')', this.d, sb);
    }
}
