package com.bytedance.sdk.openadsdk.wwx.ycx;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.ry.ul;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private static volatile dj zb;
    private final Handler ycx;
    private int sya = 0;
    private int dj = 2;
    private int lud = 3600000;
    private final ArrayList<zb> lt = new ArrayList<>();

    private dj() {
        yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("pag_pre_render_init") { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.dj.1
            @Override // java.lang.Runnable
            public void run() {
                dj.this.sya = lud.ycx("plb_pre_render_enable", 0);
                dj.this.dj = lud.ycx("plb_pre_render_max_count", 2);
                if (dj.this.dj <= 0 || dj.this.dj > 4) {
                    dj.this.dj = 2;
                }
                dj.this.lud = lud.ycx("plb_pre_render_alive_time", 3600000);
                if (dj.this.lud <= 0 || dj.this.lud > 3600000) {
                    dj.this.lud = 3600000;
                }
            }
        });
        this.ycx = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.dj.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                if (!(message.obj instanceof zb)) {
                    return false;
                }
                dj.this.lt.remove(message.obj);
                ((zb) message.obj).dj();
                return true;
            }
        });
    }

    public zb ycx(@NonNull tn tnVar, FrameLayout frameLayout, ul ulVar) {
        zb zbVar;
        if (zb() && tnVar.qn() != null && !TextUtils.isEmpty(tnVar.qn().getBidAdm()) && av.lt(tnVar) && frameLayout != null) {
            String strAc = tnVar.ac();
            if (TextUtils.isEmpty(strAc)) {
                return null;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= this.lt.size()) {
                    i2 = -1;
                    zbVar = null;
                    break;
                }
                zbVar = this.lt.get(i2);
                if (strAc.equals(zbVar.jw())) {
                    break;
                }
                i2++;
            }
            if (zbVar != null) {
                this.ycx.removeMessages(strAc.hashCode());
                this.lt.remove(i2);
                this.lt.size();
                tnVar.dy(true);
                zbVar.ycx(frameLayout, ulVar);
                com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, oby.sya(tnVar.qn().getDurationSlotType()), "PL_use_pre_render", 1);
                return zbVar;
            }
        }
        return null;
    }

    public boolean zb() {
        return this.sya == 1;
    }

    public static dj ycx() {
        if (zb == null) {
            synchronized (dj.class) {
                try {
                    if (zb == null) {
                        zb = new dj();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zb;
    }

    public void ycx(@Nullable final tn tnVar) {
        if (zb() && tnVar != null && av.lt(tnVar)) {
            final String strAc = tnVar.ac();
            if (TextUtils.isEmpty(strAc)) {
                return;
            }
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.dj.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (dj.this.lt.size() >= dj.this.dj) {
                            dj.this.lt.size();
                            zb zbVar = (zb) dj.this.lt.remove(0);
                            if (zbVar != null) {
                                dj.this.ycx.removeMessages(zbVar.jw().hashCode());
                                zbVar.dj();
                            }
                        }
                        tnVar.dy(true);
                        Context contextYcx = pmi.ycx();
                        tn tnVar2 = tnVar;
                        final zb zbVar2 = new zb(contextYcx, tnVar2, tnVar2.pvm(), true, new FrameLayout(pmi.ycx()), strAc);
                        dj.this.lt.add(zbVar2);
                        zbVar2.fby();
                        Message messageObtain = Message.obtain();
                        messageObtain.what = strAc.hashCode();
                        messageObtain.obj = zbVar2;
                        dj.this.ycx.sendMessageDelayed(messageObtain, dj.this.lud);
                        zbVar2.ycx(new ycx.zb() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.dj.3.1
                            @Override // com.bytedance.sdk.openadsdk.wwx.ycx.ycx.zb
                            public void ycx() {
                                dj.this.ycx.removeMessages(strAc.hashCode());
                                dj.this.lt.remove(zbVar2);
                                zbVar2.dj();
                            }
                        });
                        tn tnVar3 = tnVar;
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar3, oby.sya(tnVar3.qn().getDurationSlotType()), "PL_start_pre_render", 1);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IvpRG5W8KOTtJPoRCuKVzrP9FQ", "Sfsj", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
                        th.getMessage();
                    }
                }
            });
        }
    }
}
