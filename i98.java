package defpackage;

import com.aliyun.sls.android.core.SLSAndroid;
import com.applovin.impl.u7;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.runtime.ReactHostImpl;
import com.mbridge.msdk.config.component.common.util.d;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyPluginAPI;
import com.tiktok.appevents.TTAppEventStorage;
import com.tiktok.appevents.TTCrashHandler;
import io.bidmachine.SessionManager;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i98 implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ i98(int i2) {
        this.a = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ep epVar = xj6.n;
                if (epVar != null) {
                    epVar.a();
                }
                xj6.n = null;
                break;
            case 1:
                AtomicInteger atomicInteger = ReactHostImpl.z;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
                break;
            case 2:
                SLSAndroid.stop();
                break;
            case 3:
                ps6 ps6Var = os6.a;
                if (ps6Var.c("PlayingDetailActivity") == null && ps6Var.c("EpisodePlayerActivity") == null && ps6Var.c("InteractPlayerActivity") == null) {
                    qc9.a.b();
                    break;
                }
                break;
            case 4:
                if (!st1.a.contains(f2a.class)) {
                    try {
                        AtomicBoolean atomicBoolean = f2a.b;
                        if (!atomicBoolean.get()) {
                            atomicBoolean.set(true);
                            f2a.a.b();
                        }
                    } catch (Throwable th) {
                        st1.a(f2a.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 5:
                TTAppEventStorage.persist(null);
                break;
            case 6:
                TTCrashHandler.initCrashReporter();
                break;
            case 7:
                TTCrashHandler.persistToFile();
                break;
            case 8:
                TapjoyLog.a();
                break;
            case 9:
                TapjoyPluginAPI.a();
                break;
            case 10:
                e16 e16Var = e16.a;
                e16.e();
                break;
            case 11:
                d.b();
                break;
            case 12:
                try {
                    SessionManager.get().resume();
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 13:
                try {
                    SessionManager.get().pause();
                } catch (Throwable unused2) {
                    return;
                }
                break;
            default:
                u7.c();
                break;
        }
    }
}
