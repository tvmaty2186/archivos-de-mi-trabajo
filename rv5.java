package defpackage;

import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rv5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rv5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.a) {
            case 0:
                synchronized (((vv5) this.b).mDataLock) {
                    obj = ((vv5) this.b).mPendingData;
                    ((vv5) this.b).mPendingData = vv5.NOT_SET;
                    break;
                }
                ((vv5) this.b).setValue(obj);
                return;
            case 1:
                long jUptimeMillis = SystemClock.uptimeMillis();
                os osVar = (os) this.b;
                long j = 250 - (jUptimeMillis - osVar.l);
                if (j > 0 && osVar.f3842h > 0) {
                    osVar.c.postDelayed(this, j);
                    return;
                } else {
                    osVar.k = false;
                    osVar.d(null);
                    return;
                }
            case 2:
                du duVar = (du) this.b;
                if ((duVar.Z & 1) != 0) {
                    duVar.x(0);
                }
                if ((duVar.Z & 4096) != 0) {
                    duVar.x(108);
                }
                duVar.Y = false;
                duVar.Z = 0;
                return;
            case 3:
                ((Fragment) this.b).startPostponedEnterTransition();
                return;
            case 4:
                ((w) this.b).z(true);
                return;
            default:
                if (((q46) this.b).m && ((q46) this.b).q) {
                    ((q46) this.b).h();
                    if (Intrinsics.b(((q46) this.b).n, "unavailable")) {
                        return;
                    }
                    ((q46) this.b).a.postDelayed(this, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                    return;
                }
                return;
        }
    }
}
