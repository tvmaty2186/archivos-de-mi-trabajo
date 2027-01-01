package defpackage;

import com.newleaf.app.android.victor.VictorApplication;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o2b implements ap1 {
    @Override // defpackage.ap1
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        AtomicBoolean atomicBoolean = VictorApplication.b;
        th.getClass();
        rv.C("VictorApplication", "WorkManager init error :" + th);
    }
}
