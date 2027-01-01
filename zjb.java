package defpackage;

import com.newleaf.app.android.victor.bean.ActivityInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zjb extends yk7 {
    public final ActivityInfo q;
    public final int r;

    public zjb(ActivityInfo activityInfo, int i2) {
        this.q = activityInfo;
        this.r = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zjb)) {
            return false;
        }
        zjb zjbVar = (zjb) obj;
        return this.q.equals(zjbVar.q) && this.r == zjbVar.r;
    }

    public final int hashCode() {
        return Integer.hashCode(this.r) + (this.q.hashCode() * 31);
    }

    public final String toString() {
        return "ShowVoteTasks(taskWebInfo=" + this.q + ", voteTaskLeft=" + this.r + ")";
    }
}
