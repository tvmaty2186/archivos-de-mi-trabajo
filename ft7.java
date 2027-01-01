package defpackage;

import com.newleaf.app.android.victor.player.statistics.StatisticsBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ft7 extends gt7 {
    public final StatisticsBean a;
    public final long b;

    public ft7(StatisticsBean statisticsBean, long j) {
        this.a = statisticsBean;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft7)) {
            return false;
        }
        ft7 ft7Var = (ft7) obj;
        return this.a.equals(ft7Var.a) && this.b == ft7Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(bean=" + this.a + ", receivedAt=" + this.b + ")";
    }
}
