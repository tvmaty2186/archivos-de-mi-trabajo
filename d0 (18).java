package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import defpackage.abc;
import defpackage.gn8;
import defpackage.gqb;
import defpackage.hqb;
import defpackage.iqb;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.px8;
import defpackage.ul;
import defpackage.xj7;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.zip.GZIPInputStream;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.f0;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends WebViewClientCompat {
    public final com.facebook.q a;
    public final iqb b;
    public final f0 c;
    public final f0 d;
    public final f0 e;
    public final gn8 f;

    public d0(Context context, com.facebook.q qVar) {
        context.getClass();
        this.a = qVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xj7("/", new gqb(context.getApplicationContext())));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xj7 xj7Var = (xj7) obj;
            arrayList2.add(new hqb((String) xj7Var.a, (gqb) xj7Var.b));
        }
        this.b = new iqb(arrayList2, 0);
        f0 f0VarD = abc.d(Boolean.FALSE);
        this.c = f0VarD;
        this.d = f0VarD;
        f0 f0VarD2 = abc.d(null);
        this.e = f0VarD2;
        this.f = new gn8(f0VarD2);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        Boolean bool = Boolean.TRUE;
        f0 f0Var = this.c;
        f0Var.getClass();
        f0Var.k(null, bool);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        Boolean bool = Boolean.FALSE;
        f0 f0Var = this.c;
        f0Var.getClass();
        f0Var.k(null, bool);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        this.e.j(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidWebViewClient", jl5.h("onReceivedError ", str), null, false, 12, null);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.e.j(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidWebViewClient", "onRenderProcessGone", null, false, 12, null);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        webResourceRequest.getClass();
        Uri url = webResourceRequest.getUrl();
        if (url == null || (string = url.toString()) == null) {
            string = "";
        }
        Uri uri = Uri.parse(kotlin.text.d.u(string, "mraid.js", "com.moloco.sdk.xenoss.sdkdevkit.mraid.js", true));
        uri.getClass();
        ArrayList arrayList = (ArrayList) this.b.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            hqb hqbVar = (hqb) obj;
            hqbVar.getClass();
            String str = hqbVar.b;
            gqb gqbVar = (!uri.getScheme().equals(HttpHost.DEFAULT_SCHEME_NAME) && (uri.getScheme().equals(HttpHost.DEFAULT_SCHEME_NAME) || uri.getScheme().equals("https")) && uri.getAuthority().equals(hqbVar.a) && uri.getPath().startsWith(str)) ? hqbVar.c : null;
            if (gqbVar != null) {
                String strReplaceFirst = uri.getPath().replaceFirst(str, "");
                try {
                    ul ulVar = gqbVar.a;
                    String strSubstring = (strReplaceFirst.length() <= 1 || strReplaceFirst.charAt(0) != '/') ? strReplaceFirst : strReplaceFirst.substring(1);
                    InputStream inputStreamOpen = ulVar.a.getAssets().open(strSubstring, 2);
                    if (strSubstring.endsWith(".svgz")) {
                        inputStreamOpen = new GZIPInputStream(inputStreamOpen);
                    }
                    return new WebResourceResponse(ul.a(strReplaceFirst), null, inputStreamOpen);
                } catch (IOException e) {
                    Log.e("WebViewAssetLoader", "Error opening asset path: " + strReplaceFirst, e);
                    return new WebResourceResponse(null, null, null);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Object objH;
        Object sVar;
        n0 m0Var;
        Object objH2;
        Uri uri;
        String str2;
        Object objH3;
        String str3;
        Boolean boolV0;
        if (str == null) {
            return false;
        }
        com.facebook.q qVar = this.a;
        qVar.getClass();
        i iVar = (i) qVar.a;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Uri.parse(str));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Uri uri2 = (Uri) objH;
        if (uri2 == null) {
            m0Var = new l0(new q(false, "Invalid url: ".concat(str)));
        } else if (Intrinsics.b(uri2.getScheme(), CampaignEx.JSON_KEY_MRAID)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str4 : uri2.getQueryParameterNames()) {
                linkedHashMap.put(str4, TextUtils.join(",", uri2.getQueryParameters(str4)));
            }
            String host = uri2.getHost();
            if (host != null) {
                switch (host.hashCode()) {
                    case -1289167206:
                        if (host.equals("expand")) {
                            String str5 = (String) linkedHashMap.get("url");
                            if (str5 == null) {
                                uri = null;
                            } else {
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    objH2 = Result.m806constructorimpl(Uri.parse(str5));
                                } catch (Throwable th2) {
                                    px8 px8Var4 = Result.Companion;
                                    objH2 = y02.h(th2);
                                }
                                if (Result.m812isFailureimpl(objH2)) {
                                    objH2 = null;
                                }
                                uri = (Uri) objH2;
                            }
                            sVar = new s(uri);
                        } else {
                            sVar = null;
                        }
                        break;
                    case -934437708:
                        host.equals("resize");
                        sVar = null;
                        break;
                    case 3417674:
                        if (host.equals("open") && (str2 = (String) linkedHashMap.get("url")) != null) {
                            try {
                                px8 px8Var5 = Result.Companion;
                                Uri uri3 = Uri.parse(str2);
                                uri3.getClass();
                                objH3 = Result.m806constructorimpl(new u(uri3));
                            } catch (Throwable th3) {
                                px8 px8Var6 = Result.Companion;
                                objH3 = y02.h(th3);
                            }
                            if (Result.m812isFailureimpl(objH3)) {
                                objH3 = null;
                            }
                            sVar = (u) objH3;
                        } else {
                            sVar = null;
                        }
                        break;
                    case 94756344:
                        if (host.equals("close")) {
                            sVar = o.b;
                        } else {
                            sVar = null;
                        }
                        break;
                    case 133423073:
                        if (!host.equals("setOrientationProperties") || (str3 = (String) linkedHashMap.get("allowOrientationChange")) == null || (boolV0 = StringsKt.v0(str3)) == null) {
                            sVar = null;
                        } else {
                            boolean zBooleanValue = boolV0.booleanValue();
                            y yVar = p.a;
                            String str6 = (String) linkedHashMap.get("forceOrientation");
                            yVar.getClass();
                            p pVarA = y.a(str6);
                            if (pVarA == null) {
                                sVar = null;
                            } else {
                                sVar = new w(zBooleanValue, pVarA);
                            }
                        }
                        break;
                    default:
                        sVar = null;
                        break;
                }
            } else {
                sVar = null;
            }
            m0Var = sVar != null ? new m0(sVar) : new l0(new q(true, "Unknown/unsupported mraid command " + uri2.getHost()));
        } else {
            m0Var = new l0(new q(false, "Non-mraid url scheme: ".concat(str)));
        }
        if (m0Var instanceof m0) {
            ki1.C(iVar.b, null, null, new g.b(m0Var, iVar, null), 3);
            return true;
        }
        if (m0Var instanceof l0) {
            return ((q) ((l0) m0Var).a).a;
        }
        l2c.g();
        return false;
    }
}
