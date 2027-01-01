package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class if9 {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final e12 e;
    public final String f;
    public final String g;

    public if9(String str, String str2, int i2, long j, e12 e12Var, String str3, String str4) {
        ij6.w(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
        this.e = e12Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if9)) {
            return false;
        }
        if9 if9Var = (if9) obj;
        return Intrinsics.b(this.a, if9Var.a) && Intrinsics.b(this.b, if9Var.b) && this.c == if9Var.c && this.d == if9Var.d && this.e.equals(if9Var.e) && Intrinsics.b(this.f, if9Var.f) && Intrinsics.b(this.g, if9Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + y02.d((this.e.hashCode() + y02.c(ij6.d(this.c, y02.d(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", eventTimestampUs=");
        sb.append(this.d);
        sb.append(", dataCollectionStatus=");
        sb.append(this.e);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f);
        sb.append(", firebaseAuthenticationToken=");
        return ij6.i(')', this.g, sb);
    }
}
