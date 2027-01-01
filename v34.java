package defpackage;

import android.content.Context;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.react.bridge.ReactContext;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v34 {
    public static it4 a(ReactContext reactContext) {
        reactContext.getClass();
        HashSet hashSet = new HashSet();
        x5a x5aVar = new x5a();
        new LinkedHashMap();
        new LinkedHashMap();
        hashSet.add(x5aVar);
        id7 id7Var = new id7();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        id7Var.a(0L, timeUnit);
        id7Var.d(0L, timeUnit);
        id7Var.f(0L, timeUnit);
        id7Var.j = new lh8();
        jd7 jd7Var = new jd7(id7Var);
        wr1 wr1Var = jd7Var.j;
        wr1Var.getClass();
        ((lh8) ((xr1) wr1Var)).a = new h9c(new yx3());
        Context applicationContext = reactContext.getApplicationContext();
        applicationContext.getClass();
        it4 it4Var = new it4(applicationContext);
        it4Var.c = new md7(jd7Var);
        it4Var.c = new yj8(jd7Var);
        DownsampleMode downsampleMode = DownsampleMode.AUTO;
        downsampleMode.getClass();
        it4Var.b = downsampleMode;
        it4Var.d = hashSet;
        kt4 kt4Var = it4Var.g;
        kt4Var.getClass();
        kt4Var.c = true;
        Unit unit = Unit.a;
        return it4Var;
    }
}
