package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import io.bidmachine.UserAgentManager;
import io.bidmachine.rendering.a;
import io.bidmachine.rendering.utils.NetworkRequest$Method;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class uwa {
    public static final e1b a;
    public static final yyb b;
    public static final d2c c;
    public static final List d;

    static {
        e1b e1bVar = new e1b();
        a = e1bVar;
        ph6 ph6Var = new ph6(3);
        yyb yybVar = new yyb(ph6Var, e1bVar);
        b = yybVar;
        d2c d2cVar = new d2c(ph6Var, new v57(18));
        c = d2cVar;
        d = cd1.i(yybVar, d2cVar, new yyb());
    }

    public static final void a(Context context, Uri uri, ud3 ud3Var) {
        context.getClass();
        for (x0c x0cVar : d) {
            if (x0cVar.a(uri)) {
                x0cVar.a(context, uri, ud3Var);
                return;
            }
        }
        e1b e1bVar = a;
        e1bVar.getClass();
        if (Intrinsics.b(uri.getScheme(), HttpHost.DEFAULT_SCHEME_NAME) || Intrinsics.b(uri.getScheme(), "https")) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((ExecutorService) e1bVar.b).execute(new q4c(e1bVar, applicationContext, uri, ud3Var, 3));
        } else if (uri.getScheme() != null) {
            yna ynaVar = fra.a;
            fra.b(c94.u(context, uri.toString()), ud3Var);
        } else {
            mq5.b("IntentLauncher", "launch - Invalid uri: %s", true, uri);
            yna ynaVar2 = fra.a;
            fra.b(t78.d, ud3Var);
        }
    }

    public static final void b(Context context, String str, w39 w39Var) {
        context.getClass();
        str.getClass();
        a(context, f94.E(str), w39Var);
    }

    public static final void c(String str) {
        String strT0 = in7.t0(str);
        if (strT0 == null || strT0.length() == 0) {
            return;
        }
        NetworkRequest$Method networkRequest$Method = NetworkRequest$Method.Get;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        g5c g5cVar = a.b;
        String userAgent = g5cVar != null ? UserAgentManager.getUserAgent((Context) g5cVar.a) : null;
        if (!TextUtils.isEmpty(userAgent)) {
            map.put("User-Agent", userAgent);
        }
        h07 h07Var = new h07(strT0, networkRequest$Method, map, map2, null, null);
        x07 x07Var = h07.f2900i;
        h8a h8aVar = h07Var.g;
        g07 g07Var = h07Var.f2901h;
        if (h8aVar != null && g07Var != null) {
            ((dh0) h8aVar).c(g07Var, true);
        }
        h07Var.f2901h = null;
        h07Var.g = x07Var;
        g07 g07Var2 = new g07(h07Var);
        h07Var.f2901h = g07Var2;
        try {
            x07Var.execute(g07Var2);
        } catch (Throwable th) {
            h07Var.b(new eb3(th));
        }
    }
}
