package com.bytedance.sdk.openadsdk.dj.ycx;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.ry;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul implements com.bytedance.sdk.component.lt.ycx.lud {
    private final String ycx = "[8204]";

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public Executor dj() {
        return yzp.dj();
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public com.bytedance.sdk.component.lt.ycx.lt ea() {
        return null;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean fby() {
        return true;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public com.bytedance.sdk.component.lt.ycx.lud.sya jc() {
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            return null;
        }
        return new sya();
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public String jw() {
        return oby.dj();
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public int lt() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public Executor lud() {
        return yzp.fby();
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public long ok() {
        long jYcx = com.bytedance.sdk.openadsdk.dv.lud.ycx("log_queue_timeout", 40000);
        if (jYcx < 30000 || jYcx > 120000) {
            return 40000L;
        }
        return jYcx;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean ry() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("batch_log_config", "enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public int sya(String str) {
        jc jcVarDfk = ea.zb().dfk();
        if (jcVarDfk == null) {
            return 3;
        }
        return jcVarDfk.ycx(str);
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public int syc() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("batch_log_config", "once_max", 10);
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean ul() {
        return false;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean xkz() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("batch_log_config", "log_list_reuse", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public void ycx(boolean z, int i2, long j, com.bytedance.sdk.component.lt.ycx.lt.dj djVar) {
        Runnable runnableYcx;
        if (djVar == null) {
            return;
        }
        if (z) {
            com.bytedance.sdk.openadsdk.dy.dj.ycx("track_link_result", false, new jw(true, djVar));
            return;
        }
        jc jcVarDfk = ea.zb().dfk();
        if (jcVarDfk == null || djVar.dj() >= jcVarDfk.ycx(djVar.lt())) {
            com.bytedance.sdk.openadsdk.dy.dj.ycx("track_link_result", false, new jw(false, djVar));
        } else {
            if (!jcVarDfk.ycx() || (runnableYcx = djVar.ycx(ry.ycx(pmi.ycx()), null)) == null) {
                return;
            }
            yzp.ycx().schedule(runnableYcx, jcVarDfk.zb(djVar.lt()), TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public String zb(String str) {
        return com.bytedance.sdk.component.dj.ycx.ycx(str, com.bytedance.sdk.openadsdk.core.ycx.ycx());
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean zb() {
        return false;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean sya() {
        return true;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean ycx() {
        return false;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public boolean ycx(Context context) {
        return com.bytedance.sdk.component.utils.pmi.ycx(context);
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public String ycx(String str) {
        return com.bytedance.sdk.component.dj.ycx.zb(str, com.bytedance.sdk.openadsdk.core.ycx.ycx());
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public com.bytedance.sdk.component.lt.ycx.dj.ycx ycx(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lud
    public HandlerThread ycx(String str, int i2) {
        return com.bytedance.sdk.component.utils.fby.ycx(str, i2);
    }
}
