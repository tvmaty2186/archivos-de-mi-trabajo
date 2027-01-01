package com.bytedance.sdk.openadsdk.htf.ycx;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.ea;
import com.bytedance.sdk.component.lud.fby;
import com.bytedance.sdk.component.lud.jc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.jc.dj;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.htf.ycx.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0136ycx {
        void ycx(int i2, String str, Throwable th);

        void ycx(String str, zb zbVar);
    }

    public void ycx(com.bytedance.sdk.openadsdk.htf.ycx ycxVar, final InterfaceC0136ycx interfaceC0136ycx, int i2, int i3, ImageView.ScaleType scaleType, String str, final int i4, tn tnVar) {
        jc jcVarYcx = dj.ycx(ycxVar.ycx).ycx(ycxVar.zb).ycx(i2).zb(i3).lud(dc.lt(pmi.ycx())).dj(dc.dj(pmi.ycx())).zb(str).ycx(scaleType).ycx(!TextUtils.isEmpty(str));
        if (i4 <= 0 || Build.VERSION.SDK_INT < 26) {
            jcVarYcx.sya(1);
        } else {
            jcVarYcx.sya(2).ycx(new fby() { // from class: com.bytedance.sdk.openadsdk.htf.ycx.ycx.1
                @Override // com.bytedance.sdk.component.lud.fby
                public Bitmap ycx(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.dj.ycx.ycx(pmi.ycx(), bitmap, i4);
                }
            });
        }
        jcVarYcx.ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, ycxVar.ycx, new dy() { // from class: com.bytedance.sdk.openadsdk.htf.ycx.ycx.2
            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(ea eaVar) {
                ycx.this.ycx(eaVar, interfaceC0136ycx);
            }

            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(int i5, String str2, Throwable th) {
                ycx.this.ycx(i5, str2, th, interfaceC0136ycx);
            }
        }));
    }

    public void ycx(ea eaVar, InterfaceC0136ycx interfaceC0136ycx) {
        if (interfaceC0136ycx != null) {
            Object objZb = eaVar.zb();
            int iYcx = ycx(eaVar);
            if (objZb instanceof Drawable) {
                interfaceC0136ycx.ycx(eaVar.ycx(), new zb((Drawable) objZb, iYcx));
                return;
            }
            if (objZb instanceof byte[]) {
                interfaceC0136ycx.ycx(eaVar.ycx(), new zb((byte[]) objZb, iYcx));
                return;
            }
            if (objZb instanceof Bitmap) {
                interfaceC0136ycx.ycx(eaVar.ycx(), new zb((Bitmap) objZb, eaVar.sya() instanceof Bitmap ? (Bitmap) eaVar.sya() : null, iYcx));
            } else {
                interfaceC0136ycx.ycx(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int ycx(ea eaVar) {
        Object obj;
        Map<String, String> mapDj = eaVar.dj();
        if (mapDj == null || (obj = mapDj.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public void ycx(int i2, String str, Throwable th, InterfaceC0136ycx interfaceC0136ycx) {
        if (interfaceC0136ycx != null) {
            interfaceC0136ycx.ycx(i2, str, th);
        }
    }
}
