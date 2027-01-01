package com.bytedance.sdk.openadsdk.xkz;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private volatile long dj;
    private final HashSet<String> lud = new HashSet<>();
    private volatile boolean sya;
    private String ycx;
    private ry zb;

    public dj(ry ryVar) {
        this.zb = ryVar;
    }

    private boolean dj(String str) {
        return !TextUtils.equals(this.ycx, str);
    }

    private boolean lud() {
        return this.sya && this.dj != 0 && System.currentTimeMillis() - this.dj <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    }

    private boolean sya(String str) {
        if (str != null) {
            return str.startsWith("intent://") || str.startsWith("market://") || str.contains("play.google.com/store");
        }
        return false;
    }

    public void ycx(String str) {
        ry ryVar;
        if (dj() && !TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(this.ycx)) {
                this.ycx = str;
            }
            if (sya(str) && !this.lud.contains(str)) {
                this.lud.add(str);
                boolean zZb = zb();
                boolean zLud = lud();
                long jCurrentTimeMillis = zZb ? System.currentTimeMillis() - this.dj : -1L;
                if (zLud || (ryVar = this.zb) == null) {
                    return;
                }
                ryVar.ycx(this.ycx, str, jCurrentTimeMillis);
            }
        }
    }

    public void zb(String str) {
        ry ryVar;
        if (dj() && !TextUtils.isEmpty(str) && sya(str) && !this.lud.contains(str)) {
            this.lud.add(str);
            boolean zZb = zb();
            boolean zLud = lud();
            boolean zDj = dj(str);
            long jCurrentTimeMillis = zZb ? System.currentTimeMillis() - this.dj : -1L;
            if (!zDj || zLud || (ryVar = this.zb) == null) {
                return;
            }
            ryVar.ycx(this.ycx, str, jCurrentTimeMillis);
        }
    }

    public boolean dj() {
        return com.bytedance.sdk.openadsdk.utils.zb.dj();
    }

    public void sya() {
        this.ycx = null;
        this.dj = 0L;
        this.sya = false;
        this.lud.clear();
    }

    public boolean zb() {
        return this.sya;
    }

    public void ycx() {
        if (dj()) {
            this.dj = System.currentTimeMillis();
            this.sya = true;
        }
    }
}
