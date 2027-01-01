package defpackage;

import com.newleaf.app.android.victor.common.PlayExitScene;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qs7 {
    public final String a;
    public final long b;
    public final PlayExitScene c;
    public final Integer d;
    public final boolean e;

    public qs7(String str, long j, PlayExitScene playExitScene, Integer num, boolean z) {
        this.a = str;
        this.b = j;
        this.c = playExitScene;
        this.d = num;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs7)) {
            return false;
        }
        qs7 qs7Var = (qs7) obj;
        return Intrinsics.b(this.a, qs7Var.a) && this.b == qs7Var.b && this.c == qs7Var.c && this.d.equals(qs7Var.d) && this.e == qs7Var.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iC = y02.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        PlayExitScene playExitScene = this.c;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((iC + (playExitScene != null ? playExitScene.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "PlayExitData(bookId=" + this.a + ", exitPlayerTimestamp=" + this.b + ", exitScene=" + this.c + ", bookType=" + this.d + ", needRefreshHall=" + this.e + ")";
    }
}
