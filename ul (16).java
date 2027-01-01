package com.bytedance.sdk.openadsdk.component.reward.sya.zb;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.component.reward.sya.jw;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul implements jw {
    private tn ycx;
    private com.bytedance.sdk.openadsdk.core.xkz.lt zb;

    public ul(tn tnVar) {
        this.ycx = tnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.jw
    public void ycx(int i2, JSONObject jSONObject) {
        tn tnVar;
        boolean zOptBoolean;
        long jOptLong;
        long j;
        JSONObject jSONObjectOptJSONObject;
        if (this.zb == null || (tnVar = this.ycx) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = tnVar.qye();
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx = djVarQye != null ? djVarQye.ycx() : null;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(TJAdUnitConstants.String.BEACON_PARAMS)) == null) {
            zOptBoolean = false;
            jOptLong = 0;
            j = 0;
        } else {
            long jOptLong2 = jSONObjectOptJSONObject.optLong("video_duration", 0L);
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_mute", false);
            j = jOptLong2;
            jOptLong = jSONObjectOptJSONObject.optLong("current_position", 0L);
        }
        if (i2 != 3) {
            switch (i2) {
                case 15:
                    int iTz = this.ycx.tz();
                    tn tnVar2 = this.ycx;
                    int iJxj = iTz == 7 ? tnVar2.jxj() : tnVar2.jvd();
                    com.bytedance.sdk.openadsdk.core.xkz.lt ltVar = this.zb;
                    if (ltVar != null) {
                        ltVar.ycx(iJxj > 0, iJxj / 1000);
                    }
                    break;
                case 16:
                    com.bytedance.sdk.openadsdk.core.xkz.lt ltVar2 = this.zb;
                    if (ltVar2 != null) {
                        ltVar2.ycx(j, zOptBoolean);
                    }
                    break;
                case 17:
                    com.bytedance.sdk.openadsdk.core.xkz.lt ltVar3 = this.zb;
                    if (ltVar3 != null) {
                        ltVar3.dj();
                    }
                    break;
                default:
                    com.bytedance.sdk.openadsdk.core.xkz.lt ltVar4 = this.zb;
                    if (ltVar4 != null) {
                        ltVar4.ycx(i2);
                    }
                    break;
            }
        } else {
            com.bytedance.sdk.openadsdk.core.xkz.lt ltVar5 = this.zb;
            if (ltVar5 != null) {
                ltVar5.sya();
            }
        }
        ycx(i2, djVarYcx, jOptLong, j, zOptBoolean);
    }

    public void ycx(ViewGroup viewGroup) {
        if (!this.ycx.cd() || viewGroup == null) {
            return;
        }
        if (this.zb == null) {
            this.zb = com.bytedance.sdk.openadsdk.core.xkz.lt.ycx();
        }
        this.zb.ycx(viewGroup, this.ycx);
    }

    private void ycx(int i2, com.bytedance.sdk.openadsdk.core.xkz.dj djVar, long j, long j2, boolean z) {
        if (djVar == null) {
            return;
        }
        switch (i2) {
            case 0:
                djVar.zb(j);
                break;
            case 1:
                djVar.sya(j);
                break;
            case 2:
                djVar.lt(j);
                djVar.lud(j);
                break;
            case 3:
                djVar.ycx(j);
                break;
            case 6:
            case 7:
            case 8:
            case 15:
                djVar.ycx(i2, j, j2);
                break;
            case 9:
                djVar.dj(j);
                break;
            case 12:
                if (z) {
                    djVar.fby(j);
                } else {
                    djVar.jw(j);
                }
                break;
            case 13:
                djVar.ul(j);
                break;
            case 14:
                djVar.ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.GENERAL_LINEAR_AD_ERROR);
                break;
        }
    }
}
