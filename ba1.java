package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.os.Looper;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.deeplink.a;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.deeplink.d;
import io.ktor.http.Cookie;
import io.ktor.utils.io.ByteChannel;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ba1 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ba1(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                return new ByteChannel(false);
            case 3:
                return CollectRepository.instance_delegate$lambda$0();
            case 4:
                return Unit.a;
            case 5:
                rea.g(R.string.network_exception_des);
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                rea.g(R.string.network_exception_des);
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                rea.g(R.string.network_exception_des);
                return Unit.a;
            case 10:
                return Executors.newSingleThreadExecutor(new bza("reelshort-comic-", 4));
            case 11:
                return new cg1();
            case 12:
                return new Handler(Looper.getMainLooper());
            case 13:
                return new Handler(Looper.getMainLooper());
            case 14:
                int iAvailableProcessors = Runtime.getRuntime().availableProcessors() >> 1;
                return Integer.valueOf(iAvailableProcessors > 0 ? iAvailableProcessors : 1);
            case 15:
                return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new bza("reelshort-comic-", 5));
            case 16:
                long j = r32.z().booleanValue() ? 314572800L : 1073741824L;
                File cacheDir = AppConfig.INSTANCE.getApplication().getCacheDir();
                File file = cacheDir == null ? null : new File(cacheDir, "RsComicResource");
                if (file == null) {
                    return null;
                }
                if (file.isDirectory() || file.mkdirs()) {
                    return new dw2(file, j);
                }
                return null;
            case 17:
                return Unit.a;
            case 18:
                return Cookie._childSerializers$_anonymous_();
            case 19:
                return Cookie._childSerializers$_anonymous_$0();
            case 20:
                return abc.c();
            case 21:
                j2a j2aVarB = rv.b();
                pa2 pa2Var = ow2.a;
                return abc.b(f.plus(j2aVarB, u82.b));
            case 22:
                return new HashMap();
            case 23:
                return Unit.a;
            case 24:
                return new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            case 25:
                return new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            case 26:
                return new ox(b.I);
            case 27:
                return new ij3(b.I);
            case 28:
                return new a(b.I);
            default:
                return new d(b.I);
        }
    }
}
