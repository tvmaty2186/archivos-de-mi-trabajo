package com.bytedance.sdk.component.lud.zb.sya;

import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.ea;
import com.bytedance.sdk.component.lud.uh;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx<T> {
    private sya ycx;
    private uh zb;

    public ycx(sya syaVar, uh uhVar) {
        this.ycx = syaVar;
        this.zb = uhVar;
    }

    public void ycx(ea<T> eaVar) {
        try {
            uh uhVar = this.zb;
            if (uhVar != null) {
                uhVar.ycx("success", this.ycx);
            }
            String strUh = this.ycx.uh();
            Map<String, List<sya>> mapJw = this.ycx.dy().jw();
            List<sya> list = mapJw.get(strUh);
            if (list == null) {
                dy dyVarLt = this.ycx.lt();
                if (dyVarLt != null) {
                    dyVarLt.toString();
                    this.ycx.fby();
                    dyVarLt.ycx(eaVar);
                }
            } else {
                synchronized (list) {
                    try {
                        list.size();
                        for (sya syaVar : list) {
                            dy dyVarLt2 = syaVar.lt();
                            if (dyVarLt2 != null) {
                                dyVarLt2.toString();
                                syaVar.fby();
                                dyVarLt2.ycx(eaVar);
                            }
                        }
                        list.clear();
                        mapJw.remove(strUh);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            uh uhVar2 = this.zb;
            if (uhVar2 != null) {
                uhVar2.zb("success", this.ycx);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a88KpwavfMuUadZRgBOhK1A=", "VOAegAC/bNST", 57);
        }
    }

    public void ycx(int i2, String str, Throwable th) {
        try {
            uh uhVar = this.zb;
            if (uhVar != null) {
                uhVar.ycx("failed", this.ycx);
            }
            String strUh = this.ycx.uh();
            Map<String, List<sya>> mapJw = this.ycx.dy().jw();
            List<sya> list = mapJw.get(strUh);
            if (list == null) {
                dy dyVarLt = this.ycx.lt();
                if (dyVarLt != null) {
                    dyVarLt.ycx(i2, str, th);
                }
            } else {
                synchronized (list) {
                    try {
                        Iterator<sya> it = list.iterator();
                        while (it.hasNext()) {
                            dy dyVarLt2 = it.next().lt();
                            if (dyVarLt2 != null) {
                                dyVarLt2.toString();
                                dyVarLt2.ycx(i2, str, th);
                            }
                        }
                        list.clear();
                        mapJw.remove(strUh);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            uh uhVar2 = this.zb;
            if (uhVar2 != null) {
                uhVar2.zb("failed", this.ycx);
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a88KpwavfMuUadZRgBOhK1A=", "VOALlAqwbMM=", 94);
        }
    }
}
