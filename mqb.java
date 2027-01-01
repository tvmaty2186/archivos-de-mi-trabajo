package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.WeakHashMap;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mqb {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse(Marker.ANY_MARKER);
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set) {
        if (!pqb.f3902h.b()) {
            throw pqb.a();
        }
        uqb uqbVarD = d(webView);
    }

    public static void b(WebView webView, String str, Set set, lqb lqbVar) {
        if (!pqb.g.b()) {
            throw pqb.a();
        }
        uqb uqbVarD = d(webView);
        int i2 = 0;
        uqbVarD.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new ir0(new opb(lqbVar, i2), i2));
    }

    public static PackageInfo c() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static uqb d(WebView webView) {
        if (!pqb.l.b() || !a) {
            return new uqb(tqb.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        uqb uqbVar = (uqb) weakHashMap.get(webView);
        if (uqbVar != null) {
            return uqbVar;
        }
        uqb uqbVar2 = new uqb(tqb.a.createWebView(webView));
        weakHashMap.put(webView, uqbVar2);
        return uqbVar2;
    }

    public static String e() {
        if (pqb.f3903i.b()) {
            return tqb.a.getStatics().getVariationsHeader();
        }
        throw pqb.a();
    }

    public static WebViewClient f(WebView webView) {
        np npVar = pqb.e;
        if (npVar.a()) {
            return x20.y(webView);
        }
        if (!npVar.b()) {
            throw pqb.a();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Looper looperE = fi.e(webView);
            if (looperE != Looper.myLooper()) {
                StringBuilder sb = new StringBuilder("A WebView method was called on thread '");
                sb.append(Thread.currentThread().getName());
                sb.append("'. All WebView methods must be called on the same thread. (Expected Looper ");
                sb.append(looperE);
                sb.append(" called on ");
                sb.append(Looper.myLooper());
                Looper mainLooper = Looper.getMainLooper();
                sb.append(", FYI main Looper is ");
                sb.append(mainLooper);
                sb.append(")");
                throw new RuntimeException(sb.toString());
            }
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("checkThread", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(webView, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                kd4.k(e);
                return null;
            }
        }
        return d(webView).a.getWebViewClient();
    }

    public static void g(WebView webView, String str) {
        if (!pqb.g.b()) {
            throw pqb.a();
        }
        d(webView).a.removeWebMessageListener(str);
    }

    public static void h(WebView webView, boolean z) {
        if (!pqb.k.b()) {
            throw pqb.a();
        }
        d(webView).a.setAudioMuted(z);
    }
}
