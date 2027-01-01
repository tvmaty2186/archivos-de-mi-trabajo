package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xkz extends com.bytedance.ycx.zb<ry> {
    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(ry ryVar, com.bytedance.ycx.sya.zb<ry> zbVar) {
        String strYcx = com.bytedance.sdk.openadsdk.oty.ycx.ycx(ryVar.jc(), ryVar.jw());
        com.bytedance.sdk.openadsdk.dj.ycx.sya syaVar = new com.bytedance.sdk.openadsdk.dj.ycx.sya();
        syaVar.ycx("User-Agent", oby.dj());
        syaVar.ycx("csj_client_source_from", "1");
        syaVar.ycx(strYcx);
        com.bytedance.sdk.component.lt.ycx.lud.dj djVarYcx = syaVar.ycx();
        com.bytedance.sdk.component.lt.ycx.lt.dj djVar = new com.bytedance.sdk.component.lt.ycx.lt.dj(ryVar.lt(), strYcx, ryVar.jw(), ryVar.fby(), ryVar.ea());
        djVar.zb(true);
        ArrayList<T> arrayList = new ArrayList<>();
        arrayList.add(ryVar);
        if (djVarYcx != null && djVarYcx.ycx()) {
            zbVar.ycx(arrayList, true);
            com.bytedance.sdk.openadsdk.dy.dj.ycx("track_link_result", false, new com.bytedance.sdk.openadsdk.dj.ycx.jw(true, djVar));
            return;
        }
        if (djVarYcx != null) {
            djVar.zb(djVarYcx.zb());
            djVar.sya(djVarYcx.sya());
        }
        if (ryVar.lud() < ycx(ryVar.ea())) {
            zbVar.ycx(arrayList, false);
        } else {
            zbVar.ycx(arrayList, true);
            com.bytedance.sdk.openadsdk.dy.dj.ycx("track_link_result", false, new com.bytedance.sdk.openadsdk.dj.ycx.jw(false, djVar));
        }
    }

    @Override // com.bytedance.ycx.zb
    public String dj() {
        return "track_urls";
    }

    @Override // com.bytedance.ycx.zb
    public int fby() {
        return sya.ycx().sya().lt;
    }

    @Override // com.bytedance.ycx.zb
    public long jc() {
        return sya.ycx().sya().fby;
    }

    @Override // com.bytedance.ycx.zb
    public int jw() {
        return sya.ycx().sya().ul;
    }

    @Override // com.bytedance.ycx.zb
    public boolean lt() {
        return zb.zb();
    }

    @Override // com.bytedance.ycx.zb
    public long lud() {
        return sya.ycx().sya().sya;
    }

    @Override // com.bytedance.ycx.zb
    public com.bytedance.ycx.sya.InterfaceC0154sya ul() {
        return zb.ycx();
    }

    @Override // com.bytedance.ycx.zb
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public ry ycx(String str, byte[] bArr, int i2, int i3) {
        try {
            ry ryVar = new ry(str, new JSONObject(new String(bArr, StandardCharsets.UTF_8)));
            ryVar.ycx(i2);
            ryVar.zb(i3);
            return ryVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.ycx.zb
    public int zb() {
        return sya.ycx().sya().zb;
    }

    @Override // com.bytedance.ycx.zb
    public void ycx(ArrayList<ry> arrayList, final com.bytedance.ycx.sya.zb<ry> zbVar) {
        int i2 = 0;
        if (!pmi.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx())) {
            zbVar.ycx(arrayList, false);
            return;
        }
        int size = arrayList.size();
        while (i2 < size) {
            ry ryVar = arrayList.get(i2);
            i2++;
            final ry ryVar2 = ryVar;
            if (!com.bytedance.sdk.component.ul.sya.lt.ycx(ryVar2.jc())) {
                ArrayList<T> arrayList2 = new ArrayList<>();
                arrayList2.add(ryVar2);
                zbVar.ycx(arrayList2, true);
            } else if (ryVar2.lud() >= ycx(ryVar2.ea())) {
                ArrayList<T> arrayList3 = new ArrayList<>();
                arrayList3.add(ryVar2);
                zbVar.ycx(arrayList3, true);
            } else {
                yzp.ycx().submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.xkz.1
                    @Override // java.lang.Runnable
                    public void run() {
                        xkz.this.ycx(ryVar2, (com.bytedance.ycx.sya.zb<ry>) zbVar);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.ycx.zb
    public long ycx() {
        return sya.ycx().sya().ycx;
    }

    public int ycx(String str) {
        com.bytedance.sdk.openadsdk.dj.ycx.jc jcVarDfk = com.bytedance.sdk.openadsdk.core.settings.ea.zb().dfk();
        if (jcVarDfk == null) {
            return 3;
        }
        return jcVarDfk.ycx(str);
    }
}
