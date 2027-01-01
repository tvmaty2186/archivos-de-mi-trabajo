package defpackage;

import com.crazymaple.eventtracking.TrackingCallback;
import com.crazymaple.im.tracking.CmImEventTrackingDatabase;
import com.crazymaple.im.tracking.e;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hb1 implements TrackingCallback {
    public final /* synthetic */ CmImEventTrackingDatabase a;
    public final /* synthetic */ Function0 b;

    public hb1(CmImEventTrackingDatabase cmImEventTrackingDatabase, Function0 function0) {
        this.a = cmImEventTrackingDatabase;
        this.b = function0;
    }

    @Override // com.crazymaple.eventtracking.TrackingCallback
    public final void onFailure(Throwable th) {
        th.getClass();
        e eVar = e.a;
        e.c(this.a, this.b);
    }

    @Override // com.crazymaple.eventtracking.TrackingCallback
    public final void onSuccess() {
        e eVar = e.a;
        e.c(this.a, this.b);
    }
}
