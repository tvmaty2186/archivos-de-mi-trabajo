package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2678tZ {
    public static String[] A07 = {"FOFLIt4izaDLaQDOMIXk8qYNT283z5pM", "oiToeohcscvINDKXEsytRf9HFldaqPXB", "4ipPd9h88IiL3d99rWL92oIsRR1k6HBA", "hPx", "0GhefH5NzI2ypbPnqUG75Cq8VmhNX1", "2b6", "snO0JYp8WiAdMwbOevXppfTs6iFhTSIS", "awSLBYFe7Md8cHgboMT9P3Pgh1wlsZGE"};
    public final String A00 = C2678tZ.class.getSimpleName();
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<InterfaceC1709df> A03;
    public final WeakReference<InterfaceC2679ta> A04;
    public final WeakReference<C1608c2> A05;
    public final WeakReference<C0963Ev> A06;

    public C2678tZ(C0963Ev c0963Ev, InterfaceC2679ta interfaceC2679ta, C1608c2 c1608c2, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, C1027Hi c1027Hi) {
        this.A06 = new WeakReference<>(c0963Ev);
        this.A04 = new WeakReference<>(interfaceC2679ta);
        this.A05 = new WeakReference<>(c1608c2);
        this.A01 = new WeakReference<>(atomicBoolean);
        this.A02 = new WeakReference<>(atomicBoolean2);
        this.A03 = new WeakReference<>(c1027Hi.A0F());
    }

    private InterfaceC1709df A00() {
        InterfaceC1709df funnel = this.A03.get();
        if (funnel == null) {
            return new C1166Mx();
        }
        return funnel;
    }

    @JavascriptInterface
    public void alert(String str) {
        Log.e(this.A00, str);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return AbstractC2461q4.A01(C2205lp.A02());
    }

    @JavascriptInterface
    public void logFunnel(int i2, String str) {
        A00().AMB(i2, str);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AMC();
        if (this.A06.get() == null || this.A01.get() == null || this.A02.get() == null) {
            return;
        }
        boolean z = this.A02.get().get();
        String[] strArr = A07;
        if (strArr[4].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        A07[1] = "xXjDpbk5Vvc7CvrBd08NYXaJ46SIZN7q";
        if (z) {
            this.A01.get().set(true);
            A00().AMD();
            if (this.A06.get().isShown()) {
                A00().AME();
                new Handler(Looper.getMainLooper()).post(new C0965Ex(this.A05));
            }
            InterfaceC2679ta interfaceC2679ta = this.A04.get();
            if (interfaceC2679ta != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC2677tY(this, interfaceC2679ta));
            }
        }
    }

    @JavascriptInterface
    public void onPageInitialized() {
        C0963Ev webView = this.A06.get();
        if (webView == null || webView.A0J()) {
            A00().AMF(true);
            return;
        }
        InterfaceC2679ta listener = this.A04.get();
        if (listener == null) {
            A00().AMF(true);
        } else {
            A00().AMF(false);
            listener.AGD();
        }
    }
}
