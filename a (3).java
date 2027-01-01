package coil;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.StatFs;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import defpackage.ah6;
import defpackage.al5;
import defpackage.fm3;
import defpackage.h9c;
import defpackage.i;
import defpackage.jd7;
import defpackage.jg8;
import defpackage.kn8;
import defpackage.kv2;
import defpackage.ln8;
import defpackage.m10;
import defpackage.nl4;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pq1;
import defpackage.rg6;
import defpackage.tk1;
import defpackage.u82;
import defpackage.ul7;
import defpackage.us4;
import defpackage.vm3;
import defpackage.yy5;
import java.io.File;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final b a(Context context) {
        final us4 us4Var = new us4(context);
        Lazy lazyB = kotlin.a.b(new Function0<rg6>() { // from class: coil.ImageLoader$Builder$build$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final rg6 invoke() {
                int i2;
                int largeMemoryClass;
                Context context2 = us4Var.a;
                Bitmap.Config[] configArr = i.a;
                double d = 0.2d;
                try {
                    Object systemService = pq1.getSystemService(context2, ActivityManager.class);
                    systemService.getClass();
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d = 0.15d;
                    }
                } catch (Exception unused) {
                }
                m10 m10Var = new m10(14);
                if (d > 0.0d) {
                    Bitmap.Config[] configArr2 = i.a;
                    try {
                        Object systemService2 = pq1.getSystemService(context2, ActivityManager.class);
                        systemService2.getClass();
                        ActivityManager activityManager = (ActivityManager) systemService2;
                        largeMemoryClass = (context2.getApplicationInfo().flags & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    } catch (Exception unused2) {
                        largeMemoryClass = 256;
                    }
                    i2 = (int) (d * ((double) largeMemoryClass) * 1024.0d * 1024.0d);
                } else {
                    i2 = 0;
                }
                return new ln8(i2 > 0 ? new ah6(i2, m10Var) : new h9c(m10Var, 21), m10Var);
            }
        });
        Lazy lazyB2 = kotlin.a.b(new Function0<kv2>() { // from class: coil.ImageLoader$Builder$build$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final kv2 invoke() {
                kn8 kn8Var;
                yy5 yy5Var = yy5.d;
                Context context2 = us4Var.a;
                synchronized (yy5Var) {
                    kn8Var = yy5.e;
                    if (kn8Var == null) {
                        al5 al5Var = fm3.a;
                        pa2 pa2Var = ow2.a;
                        u82 u82Var = u82.b;
                        Bitmap.Config[] configArr = i.a;
                        File cacheDir = context2.getCacheDir();
                        cacheDir.mkdirs();
                        File fileP = vm3.p(cacheDir, "image_cache");
                        String str = ul7.b;
                        ul7 ul7VarY = nl4.y(fileP);
                        long jE = 10485760;
                        try {
                            StatFs statFs = new StatFs(ul7VarY.toFile().getAbsolutePath());
                            jE = jg8.e((long) (0.02d * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), 10485760L, 262144000L);
                        } catch (Exception unused) {
                        }
                        kn8 kn8Var2 = new kn8(jE, u82Var, al5Var, ul7VarY);
                        yy5.e = kn8Var2;
                        kn8Var = kn8Var2;
                    }
                }
                return kn8Var;
            }
        });
        Lazy lazyB3 = kotlin.a.b(new Function0<jd7>() { // from class: coil.ImageLoader$Builder$build$3
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final jd7 invoke() {
                return new jd7();
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        return new b(us4Var.a, us4Var.b, lazyB, lazyB2, lazyB3, new tk1(emptyList, emptyList, emptyList, emptyList, emptyList), us4Var.c);
    }
}
