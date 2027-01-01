package com.bytedance.sdk.openadsdk.dy.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private int dj;
    private int fby = 0;
    private int jw = 0;
    private String lt;
    private boolean lud;
    private String sya;
    private int ul;
    private String ycx;
    private tn zb;

    public int dj() {
        return this.dj;
    }

    public int fby() {
        return this.fby;
    }

    public int jw() {
        return this.jw;
    }

    public String lt() {
        return this.lt;
    }

    public boolean lud() {
        return this.lud;
    }

    public String sya() {
        tn tnVar;
        if (TextUtils.isEmpty(this.sya) && (tnVar = this.zb) != null) {
            this.sya = oby.ycx(tnVar);
        }
        return this.sya;
    }

    public int ul() {
        return this.ul;
    }

    public String ycx() {
        return this.ycx;
    }

    public tn zb() {
        return this.zb;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void zb(String str) {
        this.sya = str;
    }

    public void ycx(tn tnVar) {
        this.zb = tnVar;
    }

    public void zb(int i2) {
        this.ul = i2;
    }

    public void ycx(int i2) {
        this.dj = i2;
    }

    public void ycx(boolean z) {
        this.lud = z;
    }

    public void sya(String str) {
        this.lt = str;
    }
}
