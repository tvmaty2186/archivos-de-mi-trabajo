package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2671tS extends WebViewClient {
    public static byte[] A05;
    public final WeakReference<C1027Hi> A02;
    public final WeakReference<InterfaceC2668tP> A03;
    public final WeakReference<C2663tK> A04;
    public final InterfaceC2667tO A01 = new InterfaceC2667tO() { // from class: com.facebook.ads.redexgen.X.F5
        @Override // com.facebook.ads.redexgen.X.InterfaceC2667tO
        public final boolean ABN(String str) {
            return C2671tS.A04(str);
        }
    };
    public WeakReference<InterfaceC2669tQ> A00 = new WeakReference<>(null);

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{54, 55, 68, 74, 73, 15, 55, 65, 54, 67, 64, 39, 52, 37, 39, 41, 58, 47, 60, 47, 58, Utf8.REPLACEMENT_BYTE, 51, 64, 54, 68, 65, 59, 54, 0, 59, 64, 70, 55, 64, 70, 0, 51, 53, 70, 59, 65, 64, 0, 40, 27, 23, 41, 9, 22, 12, 26, 23, 17, 12, -42, 17, 22, 28, 13, 22, 28, -42, 11, 9, 28, 13, 15, 23, 26, 33, -42, -22, -6, -9, -1, -5, -23, -22, -12, -19, 7, 23, 20, 28, 24, 10, 23, 4, 11, 6, 17, 17, 7, 6, 8, 16, 4, 26, 23, 17, -54, -57, -38, -57, 49, 54, 60, 45, 54, 60, -36, -39, -45, -95, -121, -30, -48, -51, -54, -31, -44, -48, -30};
    }

    public C2671tS(WeakReference<C1027Hi> weakReference, WeakReference<InterfaceC2668tP> weakReference2, WeakReference<C2663tK> weakReference3) {
        this.A02 = weakReference;
        this.A03 = weakReference2;
        this.A04 = weakReference3;
    }

    private void A02(String str, C1027Hi c1027Hi) {
        c1027Hi.A08().ABz(A00(11, 11, 101), AbstractC2195lf.A09, new C2196lg(A00(111, 5, 6) + str));
    }

    private boolean A03(WebView webView, String str) {
        Intent intent;
        String strA00 = A00(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 8, 10);
        C1027Hi c1027Hi = this.A02.get();
        if (c1027Hi != null) {
            if ((F4.A0A && (TextUtils.isEmpty(str) || A00(0, 11, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE).equals(str))) || !this.A01.ABN(str)) {
                return true;
            }
            try {
                Uri uri = AbstractC2420pP.A00(str);
                String scheme = uri.getScheme();
                try {
                    boolean zA13 = C2272mv.A13(c1027Hi);
                    String strA01 = A00(48, 33, 71);
                    String strA02 = A00(22, 26, 113);
                    String strA03 = A00(105, 6, 103);
                    if (zA13) {
                        if (!F4.A0C.contains(scheme) && !A00(101, 4, 5).equals(scheme)) {
                            if (strA03.equalsIgnoreCase(scheme)) {
                                intent = Intent.parseUri(str, 1);
                                intent.setComponent(null);
                                intent.setSelector(null);
                            } else {
                                intent = new Intent(strA02, uri);
                            }
                            intent.addCategory(strA01);
                            if (Build.VERSION.SDK_INT >= 30) {
                                intent.setFlags(268436480);
                            } else {
                                intent.setFlags(268435456);
                            }
                            try {
                                if (!C2406p8.A0F(c1027Hi, intent)) {
                                    A02(str, c1027Hi);
                                }
                                return true;
                            } catch (C2404p6 unused) {
                                if (strA03.equals(scheme)) {
                                    String stringExtra = intent.getStringExtra(A00(81, 20, 68));
                                    if (!TextUtils.isEmpty(stringExtra)) {
                                        if (!C2406p8.A0F(c1027Hi, new Intent(strA02, AbstractC2420pP.A00(stringExtra)))) {
                                            A02(str, c1027Hi);
                                        }
                                        return true;
                                    }
                                }
                                C2196lg c2196lg = new C2196lg(A00(111, 5, 6) + str);
                                c2196lg.A05(1);
                                c1027Hi.A08().AC0(A00(11, 11, 101), AbstractC2195lf.A06, c2196lg);
                                return true;
                            }
                        }
                        return false;
                    }
                    if (!F4.A0A || !strA03.equalsIgnoreCase(scheme)) {
                        if ((F4.A0A && AbstractC2459q2.A04(str)) || !F4.A0C.contains(scheme)) {
                            return C2406p8.A0F(c1027Hi, new Intent(strA02, uri));
                        }
                    } else {
                        Intent uri2 = Intent.parseUri(str, 1);
                        uri2.addCategory(strA01);
                        uri2.setComponent(null);
                        uri2.setSelector(null);
                        PackageManager packageManager = c1027Hi.getPackageManager();
                        if (packageManager != null && packageManager.resolveActivity(uri2, 65536) != null && C2406p8.A0F(c1027Hi, uri2)) {
                            webView.goBack();
                            return true;
                        }
                    }
                    return false;
                } catch (Exception e) {
                    c1027Hi.A08().AC0(strA00, AbstractC2195lf.A2d, new C2196lg(e));
                    c1027Hi.A0F().AAg(e.toString());
                }
            } catch (SecurityException e2) {
                c1027Hi.A08().AC0(strA00, AbstractC2195lf.A2d, new C2196lg(e2));
                return true;
            }
        } else {
            return false;
        }
    }

    public static /* synthetic */ boolean A04(String str) {
        return true;
    }

    public final void A05(WeakReference<InterfaceC2669tQ> weakReference) {
        this.A00 = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C2663tK timingLogger = this.A04.get();
        if (timingLogger != null) {
            timingLogger.A03();
        }
        InterfaceC2668tP interfaceC2668tP = this.A03.get();
        if (interfaceC2668tP != null) {
            interfaceC2668tP.AGC(str);
        }
        InterfaceC2669tQ interfaceC2669tQ = this.A00.get();
        if (interfaceC2669tQ != null) {
            interfaceC2669tQ.AE7(webView.canGoBack());
            interfaceC2669tQ.AF0(webView.canGoForward());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC2668tP listener = this.A03.get();
        if (listener != null) {
            listener.AGE(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        C1027Hi c1027Hi = this.A02.get();
        if (c1027Hi != null) {
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            String errorMessage = AbstractC2459q2.A01(i2, sb.append(strA00).append(str).toString(), strA00 + str2);
            c1027Hi.A0F().AAd(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        C1027Hi c1027Hi = this.A02.get();
        if (c1027Hi != null) {
            int errorCode = webResourceError.getErrorCode();
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            String errorMessage = AbstractC2459q2.A01(errorCode, sb.append(strA00).append((Object) webResourceError.getDescription()).toString(), strA00 + webResourceRequest.getUrl());
            c1027Hi.A0F().AAd(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C1027Hi context = this.A02.get();
        if (context != null) {
            context.A0F().AAe();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C1027Hi context = this.A02.get();
        if (context != null) {
            context.A0F().AAf();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC2676tX.A0D(AbstractC2195lf.A2e);
        InterfaceC2668tP listener = this.A03.get();
        if (listener != null) {
            listener.AGl();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return A03(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return A03(webView, str);
    }
}
