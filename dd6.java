package defpackage;

import java.io.File;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class dd6 {
    public final File a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final Date g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Date f2618h;

    public dd6(File file, String str, long j, long j2, long j3, long j4, Date date, Date date2) {
        this.a = file;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = date;
        this.f2618h = date2;
    }

    public static dd6 a(dd6 dd6Var, String str, long j, long j2, long j3, Date date, int i2) {
        File file = dd6Var.a;
        if ((i2 & 2) != 0) {
            str = dd6Var.b;
        }
        String str2 = str;
        long j4 = dd6Var.c;
        long j5 = (i2 & 8) != 0 ? dd6Var.d : j;
        long j6 = (i2 & 16) != 0 ? dd6Var.e : j2;
        long j7 = (i2 & 32) != 0 ? dd6Var.f : j3;
        Date date2 = (i2 & 64) != 0 ? dd6Var.g : date;
        Date date3 = dd6Var.f2618h;
        file.getClass();
        str2.getClass();
        return new dd6(file, str2, j4, j5, j6, j7, date2, date3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd6)) {
            return false;
        }
        dd6 dd6Var = (dd6) obj;
        return Intrinsics.b(this.a, dd6Var.a) && Intrinsics.b(this.b, dd6Var.b) && this.c == dd6Var.c && this.d == dd6Var.d && d33.e(this.e, dd6Var.e) && d33.e(this.f, dd6Var.f) && this.g.equals(dd6Var.g) && this.f2618h.equals(dd6Var.f2618h);
    }

    public final int hashCode() {
        int iC = y02.c(y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        c33 c33Var = d33.b;
        return this.f2618h.hashCode() + ((this.g.hashCode() + y02.c(y02.c(iC, 31, this.e), 31, this.f)) * 31);
    }

    public final String toString() {
        return "MediaFileMetadata(file=" + this.a + ", mimeType=" + this.b + ", sizeBytes=" + this.c + ", usageFrequency=" + this.d + ", pingTime=" + ((Object) d33.l(this.e)) + ", downloadTime=" + ((Object) d33.l(this.f)) + ", lastUsedTime=" + this.g + ", createdAt=" + this.f2618h + ')';
    }
}
