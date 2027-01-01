package defpackage;

import android.media.metrics.MediaMetricsManager;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.crazymaple.eventtracking.EventTrackingLogger;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import io.bidmachine.media3.exoplayer.ExoTimeoutException;
import java.io.FileNotFoundException;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m53 implements aja, EventTrackingLogger, sk1, ju0, q44, lv5, mv5, jv5, kv5, Continuation {
    public final /* synthetic */ int a;

    public /* synthetic */ m53(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ MediaMetricsManager e(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ void f() throws InterruptedException {
        throw new InterruptedException();
    }

    public static /* synthetic */ void h(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new SecurityException(str);
    }

    public static /* synthetic */ void j(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void k(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new RuntimeException(sb.toString());
    }

    @Override // defpackage.lv5
    public void a(Object obj, yp3 yp3Var) {
        ((ou7) obj).q(new mu7(yp3Var));
    }

    @Override // defpackage.aja
    public Object apply(Object obj) {
        switch (this.a) {
            case 2:
                ef9 ef9Var = (ef9) obj;
                String strC = ff9.b.c(ef9Var);
                strC.getClass();
                ef9Var.a.name();
                byte[] bytes = strC.getBytes(Charsets.UTF_8);
                bytes.getClass();
                return bytes;
            case 9:
                return new q52((h5a) obj);
            default:
                return new r52((g5a) obj);
        }
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        return ExoPlaybackException.a(bundle);
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        switch (this.a) {
            case 4:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 5:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 6:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                pp5 pp5Var = ExecutorsRegistrar.a;
                return UiExecutor.INSTANCE;
        }
    }

    @Override // defpackage.mv5
    public void g(Object obj, zp3 zp3Var) {
        ((pu7) obj).r(new lu7(zp3Var));
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        switch (this.a) {
            case 13:
                ((ou7) obj).y(io.bidmachine.media3.exoplayer.ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
                break;
            case 14:
                ((pu7) obj).t(ExoPlaybackException.createForUnexpected(new com.google.android.exoplayer2.ExoTimeoutException(1), 1003));
                break;
            case 15:
                ((pu7) obj).onSeekProcessed();
                break;
            case 16:
            case 17:
            default:
                ((pu7) obj).onRenderedFirstFrame();
                break;
            case 18:
                ((ou7) obj).onRenderedFirstFrame();
                break;
        }
    }

    @Override // com.crazymaple.eventtracking.EventTrackingLogger
    public void log(String str, Throwable th) {
        str.getClass();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        int i2;
        switch (this.a) {
            case 21:
                i2 = TTAdConstant.DEEPLINK_UNAVAILABLE_CODE;
                break;
            default:
                i2 = -1;
                break;
        }
        return Integer.valueOf(i2);
    }

    public /* synthetic */ m53(Object obj, int i2) {
        this.a = i2;
    }
}
