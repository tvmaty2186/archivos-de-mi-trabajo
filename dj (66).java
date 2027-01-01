package com.bytedance.sdk.component.adexpress.lud;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.ycx.htf;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private WeakReference<htf> ycx;
    private htf zb;

    public dj(htf htfVar) {
        ycx(htfVar);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        htf htfVar;
        htf htfVar2 = this.zb;
        if (htfVar2 != null) {
            htfVar2.invokeMethod(str);
            return;
        }
        WeakReference<htf> weakReference = this.ycx;
        if (weakReference == null || (htfVar = weakReference.get()) == null) {
            return;
        }
        htfVar.invokeMethod(str);
    }

    public void ycx(htf htfVar) {
        if (bhi.ycx()) {
            this.zb = htfVar;
            this.ycx = null;
        } else {
            this.ycx = new WeakReference<>(htfVar);
            this.zb = null;
        }
    }
}
