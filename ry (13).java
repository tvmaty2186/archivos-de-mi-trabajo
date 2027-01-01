package com.bytedance.sdk.openadsdk.core.jc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry {
    private static String sya;
    private static final AtomicBoolean ycx = new AtomicBoolean(false);
    private static String zb;

    public static String dj() {
        Map<String, com.bytedance.sdk.component.adexpress.ycx.sya.ycx> mapYcx;
        com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVar;
        String strSya;
        if (sya == null) {
            sya = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVarZb = com.bytedance.sdk.component.adexpress.ycx.zb.fby.zb();
        if (ycxVarZb != null && (mapYcx = ycxVarZb.ycx()) != null && (ycxVar = mapYcx.get("v3")) != null && (strSya = ycxVar.sya()) != null && !strSya.equals(sya)) {
            sya = strSya;
            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_sp", "js_render_v3_ver", strSya);
        }
        return sya;
    }

    @NonNull
    public static String sya() {
        String strSya;
        if (zb == null) {
            zb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVarZb = com.bytedance.sdk.component.adexpress.ycx.zb.fby.zb();
        if (ycxVarZb != null && (strSya = ycxVarZb.sya()) != null && !strSya.equals(zb)) {
            zb = strSya;
            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_sp", "js_render_ver", strSya);
        }
        return zb;
    }

    public static void ycx() {
        com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().ycx(new com.bytedance.sdk.component.adexpress.ycx.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.1
            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.zb
            public Cursor ycx(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.uh.zb.ycx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.zb
            public int ycx(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.uh.zb.ycx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.zb
            public int ycx(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.uh.zb.ycx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.zb
            public void ycx(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.uh.zb.ycx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().ycx(new com.bytedance.sdk.component.adexpress.ycx.ycx.sya() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.2

            /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.jc.ry$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ int sya;
                final /* synthetic */ MessageQueue[] ycx;
                final /* synthetic */ int zb;

                public AnonymousClass1(MessageQueue[] messageQueueArr, int i2, int i3) {
                    this.ycx = messageQueueArr;
                    this.zb = i2;
                    this.sya = i3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.ycx[0] = Looper.myQueue();
                    ycx(this.ycx[0], this.zb, this.sya);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ycx(final MessageQueue messageQueue, final int i2, final int i3) {
                if (messageQueue != null) {
                    final int iYcx = com.bytedance.sdk.openadsdk.dv.lud.ycx("ad_load_and_render_opt", "w_p_delay", 500);
                    Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            zb(messageQueue, i2);
                            ycx(messageQueue, i3);
                        }
                    };
                    if (iYcx > 0) {
                        com.bytedance.sdk.openadsdk.core.syc.sya().postDelayed(runnable, iYcx);
                    } else {
                        runnable.run();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void zb(final MessageQueue messageQueue, final int i2) {
                if (messageQueue == null || i2 <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.2.4
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.ycx.sya(i2, false, messageQueue).zb();
                        return false;
                    }
                });
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public void dj() {
                int iDqs = com.bytedance.sdk.openadsdk.core.pmi.dj().dqs();
                int iUr = com.bytedance.sdk.openadsdk.core.pmi.dj().ur();
                if (iDqs == 0 && iUr == 0) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.lud.lud.ycx().ycx(iDqs);
                com.bytedance.sdk.component.adexpress.lud.lud.ycx().zb(iUr);
                int iUl = com.bytedance.sdk.openadsdk.dv.lud.ul();
                int iLt = com.bytedance.sdk.openadsdk.dv.lud.lt();
                if (iUl == 0 && iLt == 0) {
                    return;
                }
                ycx(new MessageQueue[]{com.bytedance.sdk.openadsdk.core.syc.sya().getLooper().getQueue()}[0], iLt, iUl);
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int dy() {
                return dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx());
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int ea() {
                return com.bytedance.sdk.openadsdk.core.pmi.dj().ur();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public String fby() {
                return com.bytedance.sdk.openadsdk.core.jc.zb().dj();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int jc() {
                return com.bytedance.sdk.openadsdk.core.pmi.dj().dqs();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int jw() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public com.bytedance.sdk.component.ul.zb.ycx lt() {
                com.bytedance.sdk.component.ul.zb.ycx ycxVarDj = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().dj();
                ycxVarDj.ycx(8);
                ycxVarDj.zb("express_down");
                return ycxVarDj;
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public com.bytedance.sdk.component.adexpress.ycx.sya.ycx lud() {
                return com.bytedance.sdk.openadsdk.core.pmi.sya().ycx();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int ok() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int pmi() {
                return com.bytedance.sdk.openadsdk.dv.lud.ycx("gaussian_blur_type", 0);
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public ExecutorService ry() {
                return yzp.lud();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public Handler sya() {
                return com.bytedance.sdk.openadsdk.core.syc.sya();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public ScheduledExecutorService syc() {
                return yzp.ycx();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public com.bytedance.sdk.component.ul.zb.zb ul() {
                com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
                zbVarSya.ycx(8);
                zbVarSya.zb("express_get");
                return zbVarSya;
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int wie() {
                return dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx());
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public ExecutorService xkz() {
                return yzp.jc();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public Context zb() {
                return com.bytedance.sdk.openadsdk.core.pmi.ycx();
            }

            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.sya
            public int ycx() {
                if (com.bytedance.sdk.openadsdk.core.pmi.dj() == null) {
                    return 0;
                }
                return com.bytedance.sdk.openadsdk.core.pmi.dj().lud();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ycx(final MessageQueue messageQueue, final int i2) {
                if (messageQueue == null || i2 <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.2.3
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.ycx.sya(i2, true, messageQueue).zb();
                        return false;
                    }
                });
            }
        });
        com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().ycx(new com.bytedance.sdk.component.adexpress.ycx.ycx.dj() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.3
            @Override // com.bytedance.sdk.component.adexpress.ycx.ycx.dj
            public void ycx(int i2) {
                com.bytedance.sdk.openadsdk.dy.dj.ycx().ycx(com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().zb(i2).lt(com.bytedance.sdk.openadsdk.core.jw.ycx(i2)));
            }
        });
        com.bytedance.sdk.component.jw.ycx.ycx.ycx().ycx(new com.bytedance.sdk.component.jw.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.4
            @Override // com.bytedance.sdk.component.jw.ycx.zb
            public void ycx(com.bytedance.sdk.component.jw.zb.ycx ycxVar, String str, final String str2, final JSONObject jSONObject, final JSONObject jSONObject2) {
                if (ycxVar != null) {
                    com.bytedance.sdk.openadsdk.core.model.tn tnVar = new com.bytedance.sdk.openadsdk.core.model.tn();
                    tnVar.rmf(ycxVar.zb());
                    tnVar.tru(ycxVar.sya());
                    tnVar.dv(ycxVar.dj());
                    tnVar.oty(ycxVar.lud());
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, str, str2, new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.jc.ry.4.1
                        @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                        public JSONObject sya() {
                            return jSONObject2;
                        }

                        @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                        public JSONObject ycx() {
                            return jSONObject;
                        }
                    });
                }
            }

            @Override // com.bytedance.sdk.component.jw.ycx.zb
            public void ycx(com.bytedance.sdk.component.jw.zb.ycx ycxVar, String str, String str2, JSONObject jSONObject, long j) {
                com.bytedance.sdk.openadsdk.core.model.tn tnVar = new com.bytedance.sdk.openadsdk.core.model.tn();
                tnVar.rmf(ycxVar.zb());
                tnVar.tru(ycxVar.sya());
                tnVar.dv(ycxVar.dj());
                tnVar.oty(ycxVar.lud());
                tnVar.htf(ycxVar.ycx());
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, str, str2, jSONObject, j);
            }

            @Override // com.bytedance.sdk.component.jw.ycx.zb
            public void ycx(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.dj.sya.sya(com.bytedance.sdk.openadsdk.utils.zb.ul(), str, str2, jSONObject);
            }
        });
    }

    public static void zb() {
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud() || ycx.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.ycx.zb.zb.ycx();
    }
}
