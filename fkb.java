package defpackage;

import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.common.vote.VoteRetentionScene;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fkb {
    public final VoteRetentionScene a;
    public final Boolean b;
    public final Integer c;
    public final Integer d;
    public final ActivityInfo e;

    public fkb(VoteRetentionScene voteRetentionScene, Boolean bool, Integer num, Integer num2, ActivityInfo activityInfo) {
        voteRetentionScene.getClass();
        this.a = voteRetentionScene;
        this.b = bool;
        this.c = num;
        this.d = num2;
        this.e = activityInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fkb)) {
            return false;
        }
        fkb fkbVar = (fkb) obj;
        return this.a == fkbVar.a && Intrinsics.b(this.b, fkbVar.b) && Intrinsics.b(this.c, fkbVar.c) && this.d.equals(fkbVar.d) && Intrinsics.b(this.e, fkbVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        ActivityInfo activityInfo = this.e;
        return iHashCode3 + (activityInfo != null ? activityInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoteRetentionSnapshot(scene=");
        sb.append(this.a);
        sb.append(", expired=");
        sb.append(this.b);
        sb.append(", voteLeft=");
        k5c.u(sb, this.c, ", voteTaskLeft=", this.d, ", taskWebInfo=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
