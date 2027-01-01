package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class zq {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final File f;

    public zq(String str, String str2, long j, String str3, String str4, File file) {
        ij6.w(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = file;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final long d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq)) {
            return false;
        }
        zq zqVar = (zq) obj;
        return Intrinsics.b(this.a, zqVar.a) && Intrinsics.b(this.b, zqVar.b) && this.c == zqVar.c && Intrinsics.b(this.d, zqVar.d) && Intrinsics.b(this.e, zqVar.e) && this.f.equals(zqVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + y02.d(y02.d(y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "ApmCrashEvidence(incidentId=" + this.a + ", launchId=" + this.b + ", occurredAtMs=" + this.c + ", kind=" + this.d + ", source=" + this.e + ", file=" + this.f + ')';
    }
}
