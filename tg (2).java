package io.adjoe.core.net;

import android.webkit.WebView;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class tg extends Lambda implements Function0 {
    public final /* synthetic */ ug a;
    public final /* synthetic */ CountDownLatch b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg(ug ugVar, CountDownLatch countDownLatch) {
        super(0);
        this.a = ugVar;
        this.b = countDownLatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            try {
                WebView webView = new WebView(z3.a());
                this.a.a = webView.getSettings().getUserAgentString();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this = Unit.a;
            return this;
        } finally {
            this.b.countDown();
        }
    }
}
