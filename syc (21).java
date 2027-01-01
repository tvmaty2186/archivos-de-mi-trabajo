package com.bytedance.sdk.component.ycx;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class syc {
    private final List<ok> dj;
    private volatile boolean lud;
    private final jw sya;
    private final ycx ycx;
    private final WebView zb;

    public syc(jw jwVar) {
        ArrayList arrayList = new ArrayList();
        this.dj = arrayList;
        this.lud = false;
        this.sya = jwVar;
        WebView webView = jwVar.ycx;
        ycx ycxVar = jwVar.zb;
        if (webView == null || ycxVar != null) {
            this.ycx = ycxVar;
        } else {
            this.ycx = new htf();
        }
        this.ycx.sya(jwVar);
        this.zb = jwVar.ycx;
        arrayList.add(jwVar.jw);
        uh.ycx(jwVar.ul);
    }

    private void zb() {
        if (this.lud) {
            fby.ycx(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public void ycx() {
        if (this.lud) {
            return;
        }
        this.ycx.zb();
        this.lud = true;
        Iterator<ok> it = this.dj.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public syc ycx(String str, dj<?, ?> djVar) {
        return ycx(str, (String) null, djVar);
    }

    public syc ycx(Set<String> set, pmi<?, ?> pmiVar) {
        return ycx(set, (String) null, pmiVar);
    }

    public syc ycx(String str, String str2, dj<?, ?> djVar) {
        zb();
        this.ycx.ul.ycx(str, djVar);
        return this;
    }

    public syc ycx(Set<String> set, String str, pmi<?, ?> pmiVar) {
        zb();
        this.ycx.ul.ycx(set, pmiVar);
        return this;
    }

    public syc ycx(String str, sya.zb zbVar) {
        return ycx(str, (String) null, zbVar);
    }

    public syc ycx(String str, String str2, sya.zb zbVar) {
        zb();
        this.ycx.ul.ycx(str, zbVar);
        return this;
    }

    public static jw ycx(WebView webView) {
        return new jw(webView);
    }
}
