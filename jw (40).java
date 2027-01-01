package com.bytedance.sdk.component.ycx;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import defpackage.zg0;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw {
    ul dj;
    ea fby;
    ok jw;
    boolean lt;
    Context lud;
    boolean ry;
    boolean ul;
    WebView ycx;
    ycx zb;
    String sya = "IESJSBridge";
    String jc = "host";
    final Set<String> ea = new LinkedHashSet();
    final Set<String> ok = new LinkedHashSet();

    public jw(WebView webView) {
        this.ycx = webView;
    }

    private void zb() {
        if (!(this.ycx == null && !this.ry && this.zb == null) && ((!TextUtils.isEmpty(this.sya) || this.ycx == null) && this.dj != null)) {
            return;
        }
        zg0.p("Requested arguments aren't set properly when building JsBridge.");
    }

    public syc ycx() {
        zb();
        return new syc(this);
    }

    public jw ycx(String str) {
        this.sya = str;
        return this;
    }

    public jw ycx(jc jcVar) {
        this.dj = ul.ycx(jcVar);
        return this;
    }

    public jw ycx(boolean z) {
        this.lt = z;
        return this;
    }

    public jw ycx(ycx ycxVar) {
        this.zb = ycxVar;
        return this;
    }

    public jw() {
    }

    public jw zb(boolean z) {
        this.ul = z;
        return this;
    }
}
