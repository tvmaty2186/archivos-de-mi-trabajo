package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wf7 {
    public final String a;
    public final File b;
    public final File c;

    public wf7(File file, File file2, String str) {
        str.getClass();
        this.a = str;
        this.b = file;
        this.c = file2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf7)) {
            return false;
        }
        wf7 wf7Var = (wf7) obj;
        return Intrinsics.b(this.a, wf7Var.a) && Intrinsics.b(this.b, wf7Var.b) && Intrinsics.b(this.c, wf7Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        File file = this.b;
        int iHashCode2 = (iHashCode + (file == null ? 0 : file.hashCode())) * 31;
        File file2 = this.c;
        return iHashCode2 + (file2 != null ? file2.hashCode() : 0);
    }

    public final String toString() {
        return "ReadySnapshot(version=" + this.a + ", jsonFile=" + this.b + ", audioFile=" + this.c + ")";
    }
}
