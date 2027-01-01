package defpackage;

import android.os.SystemClock;
import com.facebook.g0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class oj4 extends fh0 {
    public int g;

    @Override // defpackage.fg3
    public final int getSelectedIndex() {
        return this.g;
    }

    @Override // defpackage.fg3
    public final Object getSelectionData() {
        return null;
    }

    @Override // defpackage.fg3
    public final int getSelectionReason() {
        return 0;
    }

    @Override // defpackage.fg3
    public final void h(long j, long j2, long j3, List list, lb6[] lb6VarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (d(this.g, jElapsedRealtime)) {
            for (int i2 = this.b - 1; i2 >= 0; i2--) {
                if (!d(i2, jElapsedRealtime)) {
                    this.g = i2;
                    return;
                }
            }
            g0.e();
        }
    }
}
