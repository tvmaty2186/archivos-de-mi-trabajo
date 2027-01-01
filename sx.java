package defpackage;

import com.applovin.sdk.AppLovinSdkUtils;
import com.crazymaple.eventtracking.EventTrackingConfig;
import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import java.util.concurrent.Executor;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sx implements Executor {
    public final /* synthetic */ int a;

    public /* synthetic */ sx(int i2) {
        this.a = i2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                tx.z().j.k.execute(runnable);
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                break;
            case 3:
                Regex regex = EventTrackingConfig.Builder.K;
                runnable.run();
                break;
            case 4:
                runnable.run();
                break;
            case 5:
                ReactInstanceManagerInspectorTarget.mHybridData$lambda$0(runnable);
                break;
            default:
                AppLovinSdkUtils.runOnUiThread(runnable);
                break;
        }
    }

    private final void a(Runnable runnable) {
    }
}
