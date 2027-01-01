package com.bytedance.sdk.component.adexpress.lud;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.utils.bhi;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private WeakReference<zb> ycx;
    private zb zb;

    public sya(zb zbVar) {
        ycx(zbVar);
    }

    @JavascriptInterface
    public String adInfo() {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.adInfo();
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.appInfo();
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.appInfo();
    }

    @JavascriptInterface
    public String changeVideoState(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.changeVideoState(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.changeVideoState(str);
    }

    @JavascriptInterface
    public String clickEvent(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.clickEvent(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.clickEvent(str);
    }

    @JavascriptInterface
    public String dynamicTrack(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.dynamicTrack(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.dynamicTrack(str);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.getCurrentVideoState();
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.getCurrentVideoState();
    }

    @JavascriptInterface
    public String getData(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.getData(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.getData(str);
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.getTemplateInfo();
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.getTemplateInfo();
    }

    @JavascriptInterface
    public String initRenderFinish() {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.initRenderFinish();
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.initRenderFinish();
    }

    @JavascriptInterface
    public String muteVideo(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.muteVideo(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.muteVideo(str);
    }

    @JavascriptInterface
    public String renderDidFinish(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.renderDidFinish(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.renderDidFinish(str);
    }

    @JavascriptInterface
    public String requestPauseVideo(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.ycx(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.ycx(str);
    }

    @JavascriptInterface
    public String skipVideo() {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.skipVideo();
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.skipVideo();
    }

    @JavascriptInterface
    public String videoFrameChanged(String str) {
        zb zbVar;
        zb zbVar2 = this.zb;
        if (zbVar2 != null) {
            return zbVar2.videoFrameChanged(str);
        }
        WeakReference<zb> weakReference = this.ycx;
        return (weakReference == null || (zbVar = weakReference.get()) == null) ? "" : zbVar.videoFrameChanged(str);
    }

    public void ycx(zb zbVar) {
        if (bhi.ycx()) {
            this.zb = zbVar;
            this.ycx = null;
        } else {
            this.ycx = new WeakReference<>(zbVar);
            this.zb = null;
        }
    }
}
