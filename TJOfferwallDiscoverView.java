package com.tapjoy;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.tapjoy.internal.d1;
import com.tapjoy.internal.f2;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import defpackage.iw9;
import defpackage.rz9;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TJOfferwallDiscoverView extends FrameLayout {
    public TJWebView a;
    public TJAdUnitJSBridge b;
    public TJOfferwallDiscoverListener c;
    public f2 d;
    public final ExecutorService e;
    public boolean f;
    public boolean g;

    public TJOfferwallDiscoverView(Context context) {
        super(context);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }

    public final /* synthetic */ void a() {
        removeAllViews();
        TJWebView tJWebView = this.a;
        if (tJWebView != null) {
            tJWebView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.a.destroy();
            this.b.destroy();
            this.a = null;
            this.b = null;
        }
        this.f = false;
        this.g = false;
    }

    public void clearContent() {
        TapjoyUtil.runOnMainThread(new rz9(this, 4));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchVisibilityChanged(View view, int i2) {
        super.dispatchVisibilityChanged(view, i2);
        TJAdUnitJSBridge tJAdUnitJSBridge = this.b;
        if (i2 == 0) {
            if (tJAdUnitJSBridge != null) {
                tJAdUnitJSBridge.resume();
            }
        } else if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.pause();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        TJAdUnitJSBridge tJAdUnitJSBridge = this.b;
        if (tJAdUnitJSBridge == null || this.f || !this.g) {
            return;
        }
        tJAdUnitJSBridge.display();
        this.f = true;
    }

    public void requestContent(Context context, String str) {
        if (!TapjoyConnectCore.getInstance().isConnected()) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener = this.c;
            if (tJOfferwallDiscoverListener != null) {
                tJOfferwallDiscoverListener.requestFailure(new TJError(-1, "Tapjoy SDK is not connected"));
                return;
            }
            return;
        }
        if (context == null) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener2 = this.c;
            if (tJOfferwallDiscoverListener2 != null) {
                tJOfferwallDiscoverListener2.requestFailure(new TJError(0, "Context is null"));
            }
            clearContent();
            return;
        }
        if (str == null || str.length() == 0) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener3 = this.c;
            if (tJOfferwallDiscoverListener3 != null) {
                tJOfferwallDiscoverListener3.requestFailure(new TJError(0, "Placement is null"));
            }
            clearContent();
            return;
        }
        clearContent();
        TJWebView tJWebView = new TJWebView(context);
        this.a = tJWebView;
        tJWebView.setWebViewClient(new d0(this));
        this.b = new TJAdUnitJSBridge(new c0(this));
        addView(this.a, -1, -1);
        this.e.submit(new iw9(5, this, str));
    }

    public void setListener(TJOfferwallDiscoverListener tJOfferwallDiscoverListener) {
        this.c = tJOfferwallDiscoverListener;
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }

    @TargetApi(21)
    public TJOfferwallDiscoverView(Context context, @Nullable AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }

    public final /* synthetic */ void a(String str) {
        new d1().a(str, new b0(this));
    }
}
