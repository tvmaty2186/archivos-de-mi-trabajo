package com.bytedance.sdk.component.jw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.bhi;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt extends WebView {
    private boolean dj;
    private lud fby;
    private int lt;
    private boolean lud;
    private boolean sya;
    private sya ul;
    public long ycx;
    private final HashSet<String> zb;

    public lt(Context context, AttributeSet attributeSet) {
        super(ycx(context), attributeSet);
        this.zb = new HashSet<>();
        this.ycx = System.currentTimeMillis();
        lud();
    }

    private void lud() {
        if (bhi.zb()) {
            return;
        }
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new fby.ycx());
    }

    private static Context ycx(Context context) {
        return (bhi.ycx() && !(context instanceof MutableContextWrapper)) ? new MutableContextWrapper(context) : context;
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (this.sya || this.lud) {
            return;
        }
        super.addJavascriptInterface(obj, str);
        this.zb.add(str);
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z) {
        if (this.sya || this.lud) {
            return;
        }
        super.clearCache(z);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.sya) {
            return;
        }
        zb();
        this.sya = true;
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        super.destroy();
    }

    public boolean dj() {
        return this.lud;
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.sya && !this.lud) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }

    public int getReuseCount() {
        return this.lt;
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.sya || this.lud) {
            return;
        }
        super.goBack();
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i2) {
        if (this.sya || this.lud) {
            return;
        }
        super.goBackOrForward(i2);
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (this.sya || this.lud) {
            return;
        }
        super.goForward();
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.sya || this.lud) {
            return;
        }
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.sya || this.lud) {
            return;
        }
        try {
            super.loadUrl(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "V+EskTauZQ==", 197);
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.dj) {
            destroy();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.sya || this.lud) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.sya || this.lud) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i2, i3);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (this.sya || this.lud) {
            return;
        }
        try {
            super.onPause();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "VOAdlBavbA==", 113);
        }
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (this.sya || this.lud) {
            return;
        }
        try {
            super.onResume();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "VOAfkBCpZMI=", 126);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        lud ludVar = this.fby;
        return (ludVar == null || !ludVar.zb(motionEvent)) ? super.onTouchEvent(motionEvent) : this.fby.ycx(motionEvent);
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (this.sya || this.lud) {
            return;
        }
        super.pauseTimers();
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (this.sya || this.lud) {
            return;
        }
        super.reload();
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (this.sya || this.lud) {
            return;
        }
        super.removeJavascriptInterface(str);
        this.zb.remove(str);
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (this.sya || this.lud) {
            return;
        }
        super.resumeTimers();
    }

    public void setDestroyOnDetached(boolean z) {
        this.dj = z;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        sya syaVar = this.ul;
        if (syaVar == null) {
            super.setOnTouchListener(onTouchListener);
        } else {
            syaVar.ycx(onTouchListener);
            super.setOnTouchListener(this.ul);
        }
    }

    public void setRecycled(boolean z) {
        if (this.lud != z && !z) {
            this.lt++;
        }
        this.lud = z;
    }

    public void setTouchListenerProxy(sya syaVar) {
        this.ul = syaVar;
    }

    public void setWebEventProxy(lud ludVar) {
        this.fby = ludVar;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.sya || this.lud) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "SPoihS+zaMOJRNA=", 139);
        }
    }

    public void sya() {
        if (this.sya) {
            return;
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        setOnScrollChangeListener(null);
        setDownloadListener(null);
    }

    public void zb() {
        if (this.sya) {
            return;
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        setOnScrollChangeListener(null);
        setDownloadListener(null);
        Iterator<String> it = this.zb.iterator();
        while (it.hasNext()) {
            super.removeJavascriptInterface(it.next());
        }
        this.zb.clear();
    }

    public boolean ycx() {
        return this.sya;
    }

    public lt(Context context, AttributeSet attributeSet, int i2) {
        super(ycx(context), attributeSet, i2);
        this.zb = new HashSet<>();
        this.ycx = System.currentTimeMillis();
        lud();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (this.sya || this.lud) {
            return;
        }
        try {
            super.loadUrl(str, map);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "V+EskTauZQ==", 210);
        }
    }
}
