package defpackage;

import android.os.SystemClock;
import com.newleaf.app.android.victor.player.statistics.StatisticsBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ts7 {
    public final String a;
    public final String b;
    public final StatisticsBean c;
    public final long d;
    public final long e;

    public ts7(String str, String str2, StatisticsBean statisticsBean, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = statisticsBean;
        this.d = j;
        this.e = jElapsedRealtime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ts7)) {
            return false;
        }
        ts7 ts7Var = (ts7) obj;
        return Intrinsics.b(this.a, ts7Var.a) && Intrinsics.b(this.b, ts7Var.b) && Intrinsics.b(this.c, ts7Var.c) && this.d == ts7Var.d && this.e == ts7Var.e;
    }

    public final int hashCode() {
        int iD = y02.d(this.a.hashCode() * 31, 31, this.b);
        StatisticsBean statisticsBean = this.c;
        return Long.hashCode(this.e) + y02.c((iD + (statisticsBean == null ? 0 : statisticsBean.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("PlayStatisticsDetail(bookId=", this.a, ", userId=", this.b, ", bean=");
        sbO.append(this.c);
        sbO.append(", requestStartedAt=");
        sbO.append(this.d);
        return do3.l(sbO, this.e, ", receivedAt=", ")");
    }
}
