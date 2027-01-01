package com.bytedance.sdk.openadsdk.jc;

import android.content.Context;
import com.bytedance.sdk.component.lud.htf;
import com.bytedance.sdk.component.lud.jc;
import com.bytedance.sdk.component.lud.syc;
import com.bytedance.sdk.component.lud.thx;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.lt;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.ifb;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    public static jc ycx(String str) {
        return ycx.zb(str);
    }

    public static boolean zb() {
        return ycx.ycx;
    }

    public static jc ycx(pmi pmiVar) {
        return ycx.zb(pmiVar);
    }

    public static InputStream ycx(String str, String str2) {
        return ycx.zb(str, str2);
    }

    public static boolean ycx(String str, String str2, String str3) {
        return ycx.zb(str, str2, str3);
    }

    public static syc ycx() {
        return ycx.zb;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        private static final syc zb = ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx());
        private static int sya = 10;
        private static int dj = 15;
        private static int lud = 30;
        public static boolean ycx = false;

        private static syc ycx(Context context) {
            ycx();
            return com.bytedance.sdk.component.lud.zb.sya.zb.ycx(context, new com.bytedance.sdk.component.lud.zb.sya.lud.ycx().ycx(new com.bytedance.sdk.component.lud.zb.sya.ycx.zb(0, sya, dj, lud, new File(CacheDirFactory.getImageCacheDir("image_p")))).ycx(ycx).ycx(new htf() { // from class: com.bytedance.sdk.openadsdk.jc.dj.ycx.2
                @Override // com.bytedance.sdk.component.lud.htf
                public ExecutorService ycx() {
                    return yzp.zb();
                }

                @Override // com.bytedance.sdk.component.lud.htf
                public ExecutorService zb() {
                    return yzp.sya();
                }
            }).ycx(new thx() { // from class: com.bytedance.sdk.openadsdk.jc.dj.ycx.1
                @Override // com.bytedance.sdk.component.lud.thx
                public void ycx(int i2, String str) {
                    com.bytedance.sdk.openadsdk.dy.dj.ycx(str, true);
                }
            }).ycx(new C0137ycx()).ycx());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static jc zb(pmi pmiVar) {
            return ycx(zb.ycx(pmiVar.ycx()).ycx(pmiVar.zb()).zb(pmiVar.sya()).lud(dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx())).dj(dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx())).ycx(pmiVar.ul()));
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.jc.dj$ycx$ycx, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static class C0137ycx implements com.bytedance.sdk.component.lud.dj {
            private C0137ycx() {
            }

            private Map<String, String> ycx(com.bytedance.sdk.component.lud.lud ludVar, xkz xkzVar) {
                if (!ludVar.zb()) {
                    return null;
                }
                lt ltVarUl = xkzVar.ul();
                HashMap map = new HashMap();
                int iYcx = ltVarUl.ycx();
                for (int i2 = 0; i2 < iYcx; i2++) {
                    String strYcx = ltVarUl.ycx(i2);
                    String strZb = ltVarUl.zb(i2);
                    if (strYcx != null) {
                        map.put(strYcx, strZb);
                    }
                }
                return map;
            }

            @Override // com.bytedance.sdk.component.lud.dj
            /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
            public com.bytedance.sdk.component.lud.ycx.sya ycx(com.bytedance.sdk.component.lud.lud ludVar) {
                ea eaVarFby = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().fby();
                ok okVarZb = new ok.ycx().zb(ludVar.ycx()).ycx().zb();
                com.bytedance.sdk.component.lud.ycx.dj djVar = ludVar.sya() ? new com.bytedance.sdk.component.lud.ycx.dj() : null;
                if (djVar != null) {
                    djVar.ycx(System.currentTimeMillis());
                }
                try {
                    xkz xkzVarZb = eaVarFby.ycx(okVarZb).zb();
                    if (djVar != null) {
                        djVar.zb(System.currentTimeMillis());
                    }
                    Map<String, String> mapYcx = ycx(ludVar, xkzVarZb);
                    com.bytedance.sdk.component.zb.ycx.syc sycVarLt = xkzVarZb.lt();
                    if (sycVarLt == null) {
                        com.bytedance.sdk.component.lud.ycx.sya syaVarYcx = ycx(djVar, new RuntimeException("net response body is null"));
                        com.bytedance.sdk.component.utils.jc.ycx(xkzVarZb);
                        return syaVarYcx;
                    }
                    com.bytedance.sdk.component.lud.ycx.sya syaVar = new com.bytedance.sdk.component.lud.ycx.sya(xkzVarZb.sya(), sycVarLt.dj(), "", mapYcx);
                    com.bytedance.sdk.component.utils.jc.ycx(xkzVarZb);
                    return syaVar;
                } catch (Throwable th) {
                    try {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4Ucpw==", "cuMskgaQZsaET8VqnhCwOF78abwOvW7CrEXWWYkDlzpa/j2QEZRmy4RPxRmlHKEvXsY5gROfZc6FRMM=", "WO8hmQ==", TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173);
                        return ycx(djVar, th);
                    } finally {
                        com.bytedance.sdk.component.utils.jc.ycx(null);
                    }
                }
            }

            private com.bytedance.sdk.component.lud.ycx.sya ycx(com.bytedance.sdk.component.lud.ycx.dj djVar, Throwable th) {
                th.getMessage();
                if (djVar != null) {
                    djVar.sya(System.currentTimeMillis());
                }
                com.bytedance.sdk.component.lud.ycx.sya syaVar = new com.bytedance.sdk.component.lud.ycx.sya(98765, th, "net failed");
                syaVar.ycx(djVar);
                return syaVar;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static jc zb(String str) {
            return ycx(zb.ycx(str).lud(dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx())).dj(dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InputStream zb(String str, String str2) {
            return zb.ycx(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean zb(String str, String str2, String str3) {
            return zb.ycx(str, str2, str3);
        }

        public static void ycx() {
            sya = com.bytedance.sdk.openadsdk.dv.lud.ycx("image_config", "bitmap_cache_count", 10);
            dj = com.bytedance.sdk.openadsdk.dv.lud.ycx("image_config", "data_cache_count", 15);
            lud = com.bytedance.sdk.openadsdk.dv.lud.ycx("image_config", "disk_cache_count", 30);
            ycx = com.bytedance.sdk.openadsdk.dv.lud.ycx("img_need_scale", 0) == 1;
        }

        private static jc ycx(jc jcVar) {
            return ifb.ycx() ? jcVar.ycx(new lud()) : jcVar;
        }
    }
}
