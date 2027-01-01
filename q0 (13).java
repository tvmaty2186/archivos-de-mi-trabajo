package com.facebook;

import android.net.Uri;
import android.os.Bundle;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.oz;
import defpackage.yz0;
import defpackage.zg0;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public static final String j;
    public static final Pattern k;
    public static volatile String l;
    public final AccessToken a;
    public final String b;
    public JSONObject c;
    public Bundle d;
    public String e;
    public final String f;
    public n0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HttpMethod f928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f929i;

    static {
        char[] cArr = {'-', '_', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        for (int i2 = 0; i2 < iNextInt; i2++) {
            sb.append(cArr[secureRandom.nextInt(64)]);
        }
        j = sb.toString();
        k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public q0(AccessToken accessToken, String str, Bundle bundle, HttpMethod httpMethod, n0 n0Var) {
        this.a = accessToken;
        this.b = str;
        this.f = null;
        j(n0Var);
        k(httpMethod);
        if (bundle != null) {
            this.d = new Bundle(bundle);
        } else {
            this.d = new Bundle();
        }
        this.f = j0.e();
    }

    public static String f() {
        String strB = j0.b();
        String strC = j0.c();
        if (strB.length() <= 0 || strC.length() <= 0) {
            return null;
        }
        return yz0.f('|', strB, strC);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public final void a() {
        Bundle bundle = this.d;
        String strE = e();
        boolean zM = strE != null ? StringsKt.M(strE, "|", false) : false;
        if (strE == null || !kotlin.text.d.y(strE, "IG", false) || zM || !i()) {
            if ((Intrinsics.b(j0.f(), "instagram.com") ? true ^ i() : true) || zM) {
                String strE2 = e();
                if (strE2 != null) {
                    bundle.putString(AccessToken.ACCESS_TOKEN_KEY, strE2);
                }
            } else {
                bundle.putString(AccessToken.ACCESS_TOKEN_KEY, f());
            }
        } else {
            bundle.putString(AccessToken.ACCESS_TOKEN_KEY, f());
        }
        if (!bundle.containsKey(AccessToken.ACCESS_TOKEN_KEY)) {
            j0.c();
        }
        bundle.putString(ServiceProvider.NAMED_SDK, "android");
        bundle.putString("format", "json");
        j0.i(LoggingBehavior.GRAPH_API_DEBUG_INFO);
        j0.i(LoggingBehavior.GRAPH_API_DEBUG_WARNING);
    }

    public final String b(String str, boolean z) {
        if (!z && this.f928h == HttpMethod.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.d.keySet()) {
            Object obj = this.d.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (g.n(obj)) {
                builderBuildUpon.appendQueryParameter(str2, g.b(obj).toString());
            } else if (this.f928h != HttpMethod.GET) {
                zg0.p(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
                return null;
            }
        }
        String string = builderBuildUpon.toString();
        string.getClass();
        return string;
    }

    public final t0 c() throws Throwable {
        List listN = oz.N(new q0[]{this});
        listN.getClass();
        ArrayList arrayListE = g.e(new s0(listN));
        if (arrayListE.size() == 1) {
            return (t0) arrayListE.get(0);
        }
        g0.f("invalid state: expected a single response");
        return null;
    }

    public final r0 d() {
        List listN = oz.N(new q0[]{this});
        listN.getClass();
        s0 s0Var = new s0(listN);
        com.facebook.appevents.g.m(s0Var);
        r0 r0Var = new r0(s0Var);
        r0Var.executeOnExecutor(j0.d(), new Void[0]);
        return r0Var;
    }

    public final String e() {
        Bundle bundle = this.d;
        AccessToken accessToken = this.a;
        if (accessToken != null) {
            if (!bundle.containsKey(AccessToken.ACCESS_TOKEN_KEY)) {
                String token = accessToken.getToken();
                com.facebook.internal.t0.d.y(token);
                return token;
            }
        } else if (!bundle.containsKey(AccessToken.ACCESS_TOKEN_KEY)) {
            return f();
        }
        return this.d.getString(AccessToken.ACCESS_TOKEN_KEY);
    }

    public final String g() {
        String str;
        String str2;
        if (this.f928h == HttpMethod.POST && (str2 = this.b) != null && kotlin.text.d.o(str2, "/videos", false)) {
            str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{j0.f()}, 1));
        } else {
            String strF = j0.f();
            strF.getClass();
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{strF}, 1));
        }
        String strH = h(str);
        a();
        return b(strH, false);
    }

    public final String h(String str) {
        if (!(!Intrinsics.b(j0.f(), "instagram.com") ? true : !i())) {
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{j0.r}, 1));
        }
        Pattern pattern = k;
        String str2 = this.b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.b;
        if (str == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("^/?");
        sb.append(j0.b());
        sb.append("/?.*");
        return this.f929i || Pattern.matches(sb.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(n0 n0Var) {
        j0.i(LoggingBehavior.GRAPH_API_DEBUG_INFO);
        j0.i(LoggingBehavior.GRAPH_API_DEBUG_WARNING);
        this.g = n0Var;
    }

    public final void k(HttpMethod httpMethod) {
        if (httpMethod == null) {
            httpMethod = HttpMethod.GET;
        }
        this.f928h = httpMethod;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.b);
        sb.append(", graphObject: ");
        sb.append(this.c);
        sb.append(", httpMethod: ");
        sb.append(this.f928h);
        sb.append(", parameters: ");
        sb.append(this.d);
        sb.append("}");
        return sb.toString();
    }
}
