package io.bidmachine.iab.mraid;

import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import defpackage.fp6;
import defpackage.l92;
import defpackage.th0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f extends th0 {
    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(final ConsoleMessage consoleMessage) {
        if (consoleMessage == null || consoleMessage.message() == null) {
            return false;
        }
        fp6 fp6Var = e.a;
        if (fp6Var.e(3)) {
            String strMessage = consoleMessage.message();
            strMessage.getClass();
            if (!StringsKt.M(strMessage, "Uncaught ReferenceError", false)) {
                final String strSourceId = consoleMessage.sourceId();
                l92.f(fp6Var, 3, "JS console", new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebChromeClient$a
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        String str;
                        String str2 = strSourceId;
                        if (str2 == null || str2.length() == 0) {
                            str = "";
                        } else {
                            str = " at " + strSourceId;
                        }
                        return consoleMessage.message() + str + ':' + consoleMessage.lineNumber();
                    }
                }, null, 8);
            }
        }
        if (fp6Var.e(6)) {
            String strMessage2 = consoleMessage.message();
            strMessage2.getClass();
            if (StringsKt.M(strMessage2, "AppodealAlert", false)) {
                l92.f(fp6Var, 6, "Appodeal", new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebChromeClient$b
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        String strMessage3 = consoleMessage.message();
                        strMessage3.getClass();
                        return kotlin.text.d.u(strMessage3, "AppodealAlert:", "", false);
                    }
                }, null, 8);
            }
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, final String str2, JsResult jsResult) {
        jsResult.getClass();
        Function0 function0 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebChromeClient$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return String.valueOf(str2);
            }
        };
        fp6 fp6Var = e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "JS alert", function0, null, 8);
        jsResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, final String str2, JsResult jsResult) {
        jsResult.getClass();
        Function0 function0 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebChromeClient$d
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return String.valueOf(str2);
            }
        };
        fp6 fp6Var = e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "JS confirm", function0, null, 8);
        jsResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, final String str2, String str3, JsPromptResult jsPromptResult) {
        jsPromptResult.getClass();
        Function0 function0 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebChromeClient$e
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return String.valueOf(str2);
            }
        };
        fp6 fp6Var = e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "JS prompt", function0, null, 8);
        jsPromptResult.confirm();
        return true;
    }
}
