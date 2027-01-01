package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pcc implements Executor {
    public static final /* synthetic */ pcc b = new pcc(0);
    public final /* synthetic */ int a;

    public /* synthetic */ pcc(int i2) {
        this.a = i2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                break;
            case 1:
                new Handler(Looper.getMainLooper()).post(runnable);
                break;
            case 2:
                runnable.getClass();
                new Thread(runnable).start();
                break;
            case 3:
                hya.I().post(runnable);
                break;
            case 4:
                runnable.run();
                break;
            case 5:
                runnable.getClass();
                runnable.run();
                break;
            case 6:
                runnable.getClass();
                UiThreadUtil.runOnUiThread(runnable);
                break;
            default:
                runnable.getClass();
                if (!UiThreadUtil.isOnUiThread()) {
                    UiThreadUtil.runOnUiThread(runnable);
                } else {
                    runnable.run();
                }
                break;
        }
    }
}
