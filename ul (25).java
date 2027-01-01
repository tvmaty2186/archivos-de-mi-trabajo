package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import android.content.Context;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.foundation.entity.b;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul {
    private static volatile com.bytedance.ycx.dj ycx;

    public static void ycx(final Context context) {
        com.bytedance.ycx.sya.lud ludVar = new com.bytedance.ycx.sya.lud(b.JSON_KEY_ADS) { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.ul.1
            @Override // com.bytedance.ycx.sya.lud
            public boolean ycx() {
                return pmi.ycx(context);
            }
        };
        ludVar.ycx(jw.class, new ycx());
        ludVar.ycx(ea.class, new ok());
        ludVar.ycx(ry.class, new xkz());
        ludVar.ycx(sya.zb().zb);
        ludVar.sya(sya.zb().dj);
        final com.bytedance.sdk.component.fby.zb.ul ulVarOk = yzp.ok();
        if (ulVarOk != null) {
            ludVar.ycx(Math.max(2, ulVarOk.ycx() / 2));
        }
        ludVar.ycx(sya.zb().lud);
        ludVar.dj(sya.zb().lt);
        ludVar.ycx(new com.bytedance.ycx.sya.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.ul.2
            @Override // com.bytedance.ycx.sya.dj
            public ExecutorService ycx() {
                return yzp.ea();
            }
        });
        ludVar.ycx(new com.bytedance.ycx.sya.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.ul.3
            @Override // com.bytedance.ycx.sya.ycx
            public byte[] ycx(byte[] bArr) {
                return com.bytedance.sdk.component.dj.zb.zb(bArr, lud.ycx());
            }

            @Override // com.bytedance.ycx.sya.ycx
            public byte[] zb(byte[] bArr) {
                return com.bytedance.sdk.component.dj.zb.ycx(bArr, lud.ycx());
            }
        });
        ycx = com.bytedance.ycx.sya.ycx(context, ludVar);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.dj.ycx ycxVar) {
        ycx(new jw(ycxVar));
    }

    public static void ycx(com.bytedance.ycx.ycx ycxVar) {
        if (ycx == null || ycxVar == null) {
            return;
        }
        ycx.ycx(ycxVar);
    }

    public static boolean ycx() {
        return ycx != null;
    }
}
