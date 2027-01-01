package com.bytedance.sdk.openadsdk.core.ea;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.jc.ry;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.tapjoy.TJAdUnitConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static final Long ycx = 0L;
    private AtomicBoolean zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        static final zb ycx = new zb();
    }

    private zb() {
        this.zb = new AtomicBoolean(false);
    }

    private void dy() {
        if (ycx().lud() || this.zb.getAndSet(true)) {
            return;
        }
        ApmHelper.initAPM();
        lud.zb();
        ry.zb();
        com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().zb();
    }

    public boolean dj() {
        long jRy = ry();
        return ok() && jRy != 0 && System.currentTimeMillis() < jRy;
    }

    public boolean ea() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "user_compliance_status", -1) == 1;
    }

    public int fby() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "user_compliance_status", -1);
    }

    public boolean jc() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "user_compliance_status", -1) == -1;
    }

    public boolean jw() {
        int iYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "user_compliance_status", -1);
        return iYcx == 1 || iYcx == 2;
    }

    public boolean lt() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "app_reg", -1) == 1;
    }

    public boolean lud() {
        return (!dj() && lt() && jw()) ? false : true;
    }

    public boolean ok() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "user_compliance_status", -1) == 3;
    }

    public long ry() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "allow_req_time", ycx.longValue());
    }

    public int sya() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "app_reg", -1);
    }

    public void syc() {
        dy();
    }

    public boolean ul() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "app_reg", -1) == -1;
    }

    public void xkz() {
        ycx().zb();
    }

    public void ycx(final dj djVar, final boolean z) {
        sya syaVar = new sya();
        syaVar.ycx(new dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.zb.1
            @Override // com.bytedance.sdk.openadsdk.core.ea.dj
            public void ycx(boolean z2) {
                if (!z2) {
                    djVar.ycx(false);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.ea.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.ea.ycx(z);
                ycxVar.ycx(new dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.zb.1.1
                    @Override // com.bytedance.sdk.openadsdk.core.ea.dj
                    public void ycx(boolean z3) {
                        djVar.ycx(z3);
                    }
                });
                ycxVar.ycx();
            }
        });
        syaVar.ycx();
    }

    public void zb() {
        String strLv = ea.zb().lv();
        if (TextUtils.isEmpty(strLv)) {
            return;
        }
        if (TextUtils.equals("true", strLv)) {
            ycx(1);
        } else if (TextUtils.equals(TJAdUnitConstants.String.FALSE, strLv)) {
            ycx(0);
        }
    }

    public void ycx(int i2) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "app_reg", Integer.valueOf(i2));
    }

    public void ycx(long j) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "allow_req_time", Long.valueOf(j));
    }

    public void ycx(String str) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "user_compliance_status_reason", str);
    }

    public static zb ycx() {
        return ycx.ycx;
    }

    public void zb(int i2) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "user_compliance_status", Integer.valueOf(i2));
    }
}
