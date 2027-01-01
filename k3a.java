package defpackage;

import android.content.Context;
import android.net.http.HttpResponseCache;
import com.opensource.svgaplayer.SVGACache$Type;
import com.opensource.svgaplayer.c;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class k3a {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a(Context context) {
        context.getClass();
        if (a.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            try {
                HttpResponseCache.install(new File(applicationContext.getCacheDir(), HttpHost.DEFAULT_SCHEME_NAME), 134217728L);
            } catch (Exception unused) {
            }
            SVGACache$Type sVGACache$Type = q29.a;
            q29.f(applicationContext, SVGACache$Type.FILE);
            c cVar = c.d;
            cVar.getClass();
            Context applicationContext2 = applicationContext.getApplicationContext();
            cVar.a = applicationContext2;
            q29.f(applicationContext2, SVGACache$Type.DEFAULT);
        }
    }
}
