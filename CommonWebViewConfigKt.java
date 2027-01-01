package com.newleaf.app.android.victor.config;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.cd1;
import defpackage.js1;
import defpackage.px8;
import defpackage.y02;
import defpackage.yo0;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.apache.http.HttpHost;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u000b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u000f\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0010H\u0002\u001a,\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u001a\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00150\u0014H\u0002\u001a&\u0010\u0016\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00150\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002\u001a\u000e\u0010\u0019\u001a\u00020\u001a*\u0004\u0018\u00010\u001bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"WEBVIEW_PAGE_LOAD_STATUS", "", "WEBPAGE_CONFIG", "WEBVIEW_LOG_TAG", "WEBVIEW_DIAGNOSTIC_PREFIX", "STATUS_LOADING", "", "STATUS_LOAD_FINISH", "STATUS_LOAD_FAIL", "STATUS_LOAD_START", "LOAD_TITLE_SUC", "sanitizeWebViewUrl", "rawUrl", "escapeWebViewDiagnosticValue", "value", "formatWebViewDiagnosticValue", "", "buildWebViewDiagnostic", NotificationCompat.CATEGORY_EVENT, "fields", "", "Lkotlin/Pair;", "buildWebViewContext", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/webkit/WebView;", "isRedirectCompat", "", "Landroid/webkit/WebResourceRequest;", "WEB_LOAD_FAILURE_MAIN_FRAME_RESOURCE_ERROR", "WEB_LOAD_FAILURE_MAIN_FRAME_HTTP_ERROR", "WEB_LOAD_FAILURE_SSL_ERROR", "common"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CommonWebViewConfigKt {

    @NotNull
    public static final String LOAD_TITLE_SUC = "load_title_suc";
    public static final int STATUS_LOADING = 1;
    public static final int STATUS_LOAD_FAIL = 3;
    public static final int STATUS_LOAD_FINISH = 2;
    public static final int STATUS_LOAD_START = 4;

    @NotNull
    public static final String WEBPAGE_CONFIG = "webpage_config";

    @NotNull
    private static final String WEBVIEW_DIAGNOSTIC_PREFIX = "WebViewDiagnostic";

    @NotNull
    private static final String WEBVIEW_LOG_TAG = "WebView";

    @NotNull
    public static final String WEBVIEW_PAGE_LOAD_STATUS = "webview_page_load_status";

    @NotNull
    public static final String WEB_LOAD_FAILURE_MAIN_FRAME_HTTP_ERROR = "main_frame_http_error";

    @NotNull
    public static final String WEB_LOAD_FAILURE_MAIN_FRAME_RESOURCE_ERROR = "main_frame_resource_error";

    @NotNull
    public static final String WEB_LOAD_FAILURE_SSL_ERROR = "ssl_error";

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Pair<String, Object>> buildWebViewContext(WebView webView) {
        Object objH;
        Object tag;
        Object objH2;
        String string = null;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(webView != null ? webView.getUrl() : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        String str = (String) objH;
        String simpleName = webView != null ? webView.getClass().getSimpleName() : null;
        if (simpleName == null) {
            simpleName = "";
        }
        ArrayList arrayListK = cd1.k(new Pair("webView", simpleName), new Pair("id", Integer.valueOf(webView != null ? System.identityHashCode(webView) : 0)), new Pair("pageUrl", sanitizeWebViewUrl(str)));
        if (webView != null) {
            try {
                tag = webView.getTag();
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                objH2 = y02.h(th2);
            }
        } else {
            tag = null;
        }
        objH2 = Result.m806constructorimpl(tag);
        if (Result.m812isFailureimpl(objH2)) {
            objH2 = null;
        }
        if (objH2 != null) {
            string = ((objH2 instanceof String) || (objH2 instanceof Number) || (objH2 instanceof Boolean)) ? objH2.toString() : objH2.getClass().getSimpleName();
        }
        if (string != null) {
            arrayListK.add(new Pair("viewTag", string));
        }
        return arrayListK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildWebViewDiagnostic(String str, List<? extends Pair<String, ? extends Object>> list) {
        ArrayList arrayListK = cd1.k(new Pair(NotificationCompat.CATEGORY_EVENT, str));
        arrayListK.addAll(list);
        return CollectionsKt.U(arrayListK, " ", "WebViewDiagnostic ", null, new yo0(20), 28);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildWebViewDiagnostic$lambda$0(Pair pair) {
        pair.getClass();
        return js1.i((String) pair.component1(), "=", formatWebViewDiagnosticValue(pair.component2()));
    }

    private static final String escapeWebViewDiagnosticValue(String str) {
        return d.u(d.u(d.u(d.u(d.u(str, "\\", "\\\\", false), "\"", "\\\"", false), "\r\n", " ", false), "\n", " ", false), "\r", " ", false);
    }

    private static final String formatWebViewDiagnosticValue(Object obj) {
        Object objH;
        if (obj == null) {
            return "\"\"";
        }
        if ((obj instanceof Number) || (obj instanceof Boolean)) {
            return obj.toString();
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(obj.toString());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        String simpleName = obj.getClass().getSimpleName();
        if (Result.m812isFailureimpl(objH)) {
            objH = simpleName;
        }
        String str = (String) objH;
        str.getClass();
        return yz0.h("\"", escapeWebViewDiagnosticValue(str), "\"");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isRedirectCompat(WebResourceRequest webResourceRequest) {
        return webResourceRequest != null && webResourceRequest.isRedirect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sanitizeWebViewUrl(String str) {
        Object objH;
        String str2;
        String str3;
        if (str == null || StringsKt.V(str)) {
            return "";
        }
        try {
            px8 px8Var = Result.Companion;
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = scheme.toLowerCase(locale);
            lowerCase.getClass();
            if (lowerCase.length() == 0) {
                str3 = "";
            } else if (Intrinsics.b(lowerCase, HttpHost.DEFAULT_SCHEME_NAME) || Intrinsics.b(lowerCase, "https")) {
                String host = uri.getHost();
                if (host == null) {
                    host = "";
                }
                if (host.length() == 0) {
                    str3 = "";
                } else {
                    if (uri.getPort() >= 0) {
                        str2 = ":" + uri.getPort();
                    } else {
                        str2 = "";
                    }
                    String encodedPath = uri.getEncodedPath();
                    if (encodedPath == null) {
                        encodedPath = "";
                    }
                    str3 = lowerCase + "://" + host + str2 + encodedPath;
                }
            } else {
                str3 = lowerCase + ":";
            }
            objH = Result.m806constructorimpl(str3);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (String) (Result.m812isFailureimpl(objH) ? "" : objH);
    }
}
