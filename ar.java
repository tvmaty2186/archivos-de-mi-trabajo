package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ar {
    public final String a;
    public final String b;
    public final String c;

    public ar(String str, String str2, String str3) {
        qub.D(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar)) {
            return false;
        }
        ar arVar = (ar) obj;
        return Intrinsics.b(this.a, arVar.a) && Intrinsics.b(this.b, arVar.b) && Intrinsics.b(this.c, arVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApmCrashSession(appId=");
        sb.append(this.a);
        sb.append(", launchId=");
        sb.append(this.b);
        sb.append(", appVersion=");
        return ij6.i(')', this.c, sb);
    }
}
