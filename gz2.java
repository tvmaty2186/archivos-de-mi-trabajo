package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gz2 {
    public final String a;
    public final File b;
    public final String c;
    public final int d;
    public final Object e;

    public gz2(String str, File file, String str2, int i2, Object obj) {
        str.getClass();
        file.getClass();
        this.a = str;
        this.b = file;
        this.c = str2;
        this.d = i2;
        this.e = obj;
    }

    public static gz2 a(gz2 gz2Var, int i2) {
        String str = gz2Var.a;
        File file = gz2Var.b;
        String str2 = gz2Var.c;
        Object obj = gz2Var.e;
        gz2Var.getClass();
        str.getClass();
        file.getClass();
        return new gz2(str, file, str2, i2, obj);
    }

    public final String b() {
        return js1.i(this.a, "|", c().getAbsolutePath());
    }

    public final File c() {
        return new File(this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz2)) {
            return false;
        }
        gz2 gz2Var = (gz2) obj;
        return Intrinsics.b(this.a, gz2Var.a) && Intrinsics.b(this.b, gz2Var.b) && this.c.equals(gz2Var.c) && this.d == gz2Var.d && Intrinsics.b(this.e, gz2Var.e);
    }

    public final int hashCode() {
        int iD = ij6.d(this.d, y02.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31);
        Object obj = this.e;
        return iD + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadRequest(url=");
        sb.append(this.a);
        sb.append(", destDir=");
        sb.append(this.b);
        sb.append(", fileName=");
        yz0.l(this.d, this.c, ", priority=", ", tag=", sb);
        return v10.f(this.e, ")", sb);
    }
}
