package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.applovin.impl.c3;
import com.applovin.impl.m5;
import com.bykv.vk.openvk.preload.geckox.b.b;
import com.mbridge.msdk.config.component.common.metrics.a;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.f;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Lazy;
import kotlin.text.StringsKt;
import kotlinx.serialization.UnknownFieldException;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j2b implements AliPlayerGlobalSettings.OnGetUrlHashCallback, hi3, f, d54 {
    public final /* synthetic */ int a;

    public /* synthetic */ j2b(int i2) {
        this.a = i2;
    }

    public static /* synthetic */ void c() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void d(int i2) {
        throw new UnknownFieldException(i2);
    }

    public static /* synthetic */ void e(int i2, String str) throws ParserException {
        throw new ParserException(str + i2);
    }

    public static /* synthetic */ void f(int i2, StringBuilder sb) {
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void g(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, long j, Object obj2, Throwable th) {
        throw new b(str + obj + ((Object) ", pkg id:") + j + ((Object) ", caused by:") + obj2, th);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3) throws IOException {
        throw new IOException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3, Throwable th) throws IOException {
        throw new IOException(str + obj + obj2 + obj3, th);
    }

    public static /* synthetic */ void l(Object obj, String str) throws SSLPeerUnverifiedException {
        throw new SSLPeerUnverifiedException(str + obj);
    }

    public static /* synthetic */ void m(String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str);
    }

    public static /* synthetic */ void n(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void o(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new NumberFormatException(str + obj);
    }

    @Override // com.mbridge.msdk.tracker.f
    public boolean a(e eVar) {
        return a.a(eVar);
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        m5 m5Var = (m5) obj;
        switch (this.a) {
            case 19:
                return com.applovin.impl.sdk.ad.b.n(m5Var);
            case 20:
                return com.applovin.impl.sdk.ad.b.h(m5Var);
            case 21:
                return com.applovin.impl.sdk.ad.b.l(m5Var);
            case 22:
            case 23:
            case 24:
            default:
                return c3.e(m5Var);
            case 25:
                return c3.f(m5Var);
            case 26:
                return c3.g(m5Var);
            case 27:
                return c3.b(m5Var);
            case 28:
                return c3.d(m5Var);
        }
    }

    @Override // defpackage.hi3
    public bi3[] createExtractors() {
        return new bi3[]{new fmb()};
    }

    @Override // com.aliyun.player.AliPlayerGlobalSettings.OnGetUrlHashCallback
    public String getUrlHashCallback(String str) {
        AtomicBoolean atomicBoolean = VictorApplication.b;
        Lazy lazy = gx.a;
        str.getClass();
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (!TextUtils.equals(scheme, HttpHost.DEFAULT_SCHEME_NAME) && !TextUtils.equals(scheme, "https")) {
                return e94.C(str);
            }
            String host = uri.getHost();
            if (!TextUtils.isEmpty(host)) {
                host.getClass();
                int iT = StringsKt.T(str, host, 0, false, 6) + host.length();
                int length = str.length();
                if (length > iT) {
                    return e94.C(str.substring(iT, length));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return e94.C(str);
    }
}
