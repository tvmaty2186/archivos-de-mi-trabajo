package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.strategy.admob.AdMobStrategy;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.backup.AdBackupPlayActivity;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import io.ktor.util.date.DateJvmKt;
import java.util.LinkedHashSet;
import java.util.TimeZone;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ q(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        switch (i2) {
            case 0:
                byte[] bytes = "jlcVUHH9XgmYlfsK".getBytes(Charsets.UTF_8);
                bytes.getClass();
                return new SecretKeySpec(bytes, "AES");
            case 1:
                byte[] bytes2 = "fOEZ9V4a3VaniWAa".getBytes(Charsets.UTF_8);
                bytes2.getClass();
                return new IvParameterSpec(bytes2);
            case 2:
                return Long.valueOf(SystemClock.elapsedRealtimeNanos());
            case 3:
                TimeZone timeZone = DateJvmKt.a;
                return Long.valueOf(System.currentTimeMillis());
            case 4:
                return Integer.valueOf(z69.a(5.0f));
            case 5:
                return Integer.valueOf(z69.a(12.0f));
            case 6:
                int i3 = AdBackupPlayActivity.J;
                return new ei1(Controller.AD_BACKUP);
            case 7:
                LinkedHashSet linkedHashSet = f.a;
                f.o();
                return Unit.a;
            case 8:
                String strO = ji1.w(AppConfig.INSTANCE.getApplication()) ? ji1.o(R.string.common_load_fail_data_error) : ji1.o(R.string.common_load_fail_network_error);
                rv.C("AdJoeOfferWallManager", "AdJoe show error toast, text=" + strO);
                rea.j(strO);
                lt8.a.c1("main_scene", (3 & 2) != 0 ? "earn_rewards" : "discover", strO + "###adjoe_task");
                return Unit.a;
            case 9:
                return new Handler(Looper.getMainLooper());
            case 10:
                return AdMobStrategy.admobPreloadManager_delegate$lambda$0();
            case 11:
                return AdSdkCore.adServiceConfigManager_delegate$lambda$0();
            case 12:
                return AdSdkCore.adRequestManager_delegate$lambda$0();
            case 13:
                return AdSdkCore.notifyWithTool_delegate$lambda$0();
            case 14:
                return Unit.a;
            case 15:
                return new g();
            case 16:
                return xxa.a.g0() ? "ca-app-pub-8061354412279216/6633495290" : "ca-app-pub-8061354412279216/5384240224";
            case 17:
                return xxa.a.g0() ? "ca-app-pub-8061354412279216/1915768506" : "ca-app-pub-8061354412279216/9710498046";
            case 18:
                return new ny8("ca-app-pub-8061354412279216/5597126472", "ca-app-pub-8061354412279216/8435613628", 1);
            case 19:
                return new ny8("ca-app-pub-8061354412279216/8575810938", "ca-app-pub-8061354412279216/8352103473", 0);
            case 20:
                return new rs9();
            case 21:
                return new c55("ca-app-pub-8061354412279216/7086003661");
            case 22:
                return new c55("ca-app-pub-8061354412279216/6974323027");
            case 23:
                return new ei1(Controller.COMMON_FORWARD);
            case 24:
                return (n3b) fy8.j.e().create(n3b.class);
            case 25:
                return (gi1) fy8.j.e().create(gi1.class);
            case 26:
                return (if8) fy8.j.e().create(if8.class);
            case 27:
                return Unit.a;
            case 28:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zo(3));
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                scheduledThreadPoolExecutor.setKeepAliveTime(30L, timeUnit);
                scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
                return scheduledThreadPoolExecutor;
            default:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new zo(2));
                scheduledThreadPoolExecutor2.setRemoveOnCancelPolicy(true);
                scheduledThreadPoolExecutor2.setKeepAliveTime(30L, timeUnit);
                scheduledThreadPoolExecutor2.allowCoreThreadTimeOut(true);
                return scheduledThreadPoolExecutor2;
        }
    }
}
