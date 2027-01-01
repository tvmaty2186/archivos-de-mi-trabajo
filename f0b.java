package defpackage;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.WebDialog$setUpWebView$1;
import com.facebook.internal.g1;
import com.facebook.internal.j1;
import com.facebook.internal.n1;
import com.facebook.j0;
import com.tiktok.open.sdk.auth.constants.Keys;
import io.bidmachine.iab.vast.activity.VastView;
import java.util.regex.Pattern;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0b extends WebViewClient {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ f0b(KeyEvent.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        ProgressDialog progressDialog;
        switch (this.a) {
            case 0:
                webView.setBackgroundColor(0);
                webView.setLayerType(1, null);
                break;
            default:
                webView.getClass();
                str.getClass();
                super.onPageFinished(webView, str);
                n1 n1Var = (n1) this.b;
                if (!n1Var.j && (progressDialog = n1Var.e) != null) {
                    progressDialog.dismiss();
                }
                FrameLayout frameLayout = n1Var.g;
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                }
                WebDialog$setUpWebView$1 webDialog$setUpWebView$1 = n1Var.d;
                if (webDialog$setUpWebView$1 != null) {
                    webDialog$setUpWebView$1.setVisibility(0);
                }
                ImageView imageView = n1Var.f;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                n1Var.k = true;
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ProgressDialog progressDialog;
        switch (this.a) {
            case 1:
                webView.getClass();
                str.getClass();
                j0 j0Var = j0.a;
                super.onPageStarted(webView, str, bitmap);
                n1 n1Var = (n1) this.b;
                if (!n1Var.j && (progressDialog = n1Var.e) != null) {
                    progressDialog.show();
                    break;
                }
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        switch (this.a) {
            case 1:
                webView.getClass();
                str.getClass();
                str2.getClass();
                super.onReceivedError(webView, i2, str, str2);
                ((n1) this.b).e(new FacebookDialogException(str, i2, str2));
                break;
            default:
                super.onReceivedError(webView, i2, str, str2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.a) {
            case 1:
                webView.getClass();
                sslErrorHandler.getClass();
                sslError.getClass();
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                sslErrorHandler.cancel();
                ((n1) this.b).e(new FacebookDialogException(null, -11, null));
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.a) {
            case 0:
                VastView vastView = (VastView) this.b;
                int i2 = VastView.i0;
                FrameLayout frameLayout = vastView.o;
                if (frameLayout == null) {
                    return true;
                }
                sya.h(frameLayout);
                vastView.o = null;
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i2;
        int i3 = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i3) {
            case 0:
                VastView vastView = (VastView) callback;
                if (vastView.N.contains(webView)) {
                    uza.a(vastView.a, "banner clicked", new Object[0]);
                    VastView.f(vastView, vastView.p, str);
                }
                return true;
            default:
                n1 n1Var = (n1) callback;
                webView.getClass();
                str.getClass();
                j0 j0Var = j0.a;
                Uri uri = Uri.parse(str);
                boolean z = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
                if (!d.y(str, n1Var.b, false)) {
                    if (d.y(str, "fbconnect://cancel", false)) {
                        n1Var.cancel();
                    } else {
                        if (z || StringsKt.M(str, "touch", false)) {
                            return false;
                        }
                        try {
                            n1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        } catch (ActivityNotFoundException unused) {
                            return false;
                        }
                    }
                    break;
                } else {
                    Bundle bundleC = n1Var.c(str);
                    String string = bundleC.getString("error");
                    if (string == null) {
                        string = bundleC.getString("error_type");
                    }
                    String string2 = bundleC.getString("error_msg");
                    if (string2 == null) {
                        string2 = bundleC.getString("error_message");
                    }
                    if (string2 == null) {
                        string2 = bundleC.getString(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION);
                    }
                    String string3 = bundleC.getString("error_code");
                    if (string3 == null || g1.y(string3)) {
                        i2 = -1;
                    } else {
                        try {
                            i2 = Integer.parseInt(string3);
                        } catch (NumberFormatException unused2) {
                            i2 = -1;
                        }
                    }
                    if (g1.y(string) && g1.y(string2) && i2 == -1) {
                        j1 j1Var = n1Var.c;
                        if (j1Var != null && !n1Var.f918i) {
                            n1Var.f918i = true;
                            j1Var.a(bundleC, null);
                            n1Var.dismiss();
                        }
                    } else if ((string == null || !(string.equals("access_denied") || string.equals("OAuthAccessDeniedException"))) && i2 != 4201) {
                        n1Var.e(new FacebookServiceException(new FacebookRequestError(i2, string, string2), string2));
                    } else {
                        n1Var.cancel();
                    }
                    break;
                }
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 0:
                if (webResourceRequest.hasGesture()) {
                    ((VastView) this.b).N.add(webView);
                }
                shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
