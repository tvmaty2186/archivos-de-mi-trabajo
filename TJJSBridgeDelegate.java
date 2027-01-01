package com.tapjoy;

import android.content.Context;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class TJJSBridgeDelegate {
    public boolean dismiss() {
        return false;
    }

    public boolean fireContentError(TJError tJError) {
        return false;
    }

    public boolean fireContentReady() {
        return false;
    }

    public abstract Context getContext();

    public <T> T getData(String str, Class<T> cls) {
        return null;
    }

    public Map<String, Object> getOrientation() {
        return null;
    }

    public int getStatusBarHeight() {
        return 0;
    }

    public void getTextZoom(TJTaskHandler<Float> tJTaskHandler) {
        tJTaskHandler.onComplete(Float.valueOf(1.0f));
    }

    @Nullable
    public abstract WebView getWebView();

    public void setBackgroundColor(String str, TJTaskHandler<Boolean> tJTaskHandler) {
        tJTaskHandler.onComplete(Boolean.FALSE);
    }

    public boolean setOrientation(int i2) {
        return false;
    }

    public boolean unsetOrientation() {
        return false;
    }

    public void setCloseButtonClickable(boolean z) {
    }

    public void setCloseButtonVisible(boolean z) {
    }

    public void setTextZoom(float f) {
    }

    public void setupSdkBeacons(com.tapjoy.internal.g0 g0Var) {
    }

    public void shouldClose(boolean z) {
    }
}
