package com.bytedance.sdk.component.adexpress.ycx.zb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.thx;
import com.facebook.imageutils.TiffUtil;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud extends sya {
    private static File ycx;
    private static volatile lud zb;
    private AtomicBoolean sya = new AtomicBoolean(true);
    private AtomicBoolean dj = new AtomicBoolean(false);
    private boolean lud = false;
    private AtomicBoolean lt = new AtomicBoolean(false);
    private AtomicInteger ul = new AtomicInteger(0);
    private AtomicLong fby = new AtomicLong();

    private lud() {
        jw();
    }

    public static File fby() {
        if (ycx == null) {
            try {
                File fileYcx = dj.ycx();
                Context contextZb = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().zb();
                File file = new File(contextZb != null ? com.bytedance.sdk.component.utils.ul.ycx(contextZb, "tt_tmpl_pkg") : new File(fileYcx, "tt_tmpl_pkg"), "template");
                file.mkdirs();
                ycx = file;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKtS9lcixSy", "XOs5oQaxecuBXtJ5hQM=", TiffUtil.TIFF_TAG_ORIENTATION);
            }
        }
        return ycx;
    }

    private void jc() {
        if (this.ul.getAndSet(0) <= 0 || System.currentTimeMillis() - this.fby.get() <= 600000) {
            return;
        }
        ul();
    }

    private void jw() {
        com.bytedance.sdk.component.adexpress.dj.dj.zb(new com.bytedance.sdk.component.fby.zb.sya("init") { // from class: com.bytedance.sdk.component.adexpress.ycx.zb.lud.1
            @Override // java.lang.Runnable
            public void run() {
                fby.ycx();
                lud.this.sya.set(false);
                lud.this.dj();
                lud.this.ul();
                if (com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya() == null || !thx.ycx(com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().zb()) || com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya() == null) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().dj();
            }
        }, 10);
    }

    public static lud zb() {
        if (zb == null) {
            synchronized (lud.class) {
                try {
                    if (zb == null) {
                        zb = new lud();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zb;
    }

    public void dj() {
        com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVarZb = fby.zb();
        if (ycxVarZb == null || !ycxVarZb.fby()) {
            return;
        }
        boolean zYcx = ycx(ycxVarZb);
        if (!zYcx) {
            fby.dj();
        }
        this.lud = zYcx;
    }

    public com.bytedance.sdk.component.adexpress.ycx.sya.ycx lt() {
        return fby.zb();
    }

    public boolean lud() {
        return this.lud;
    }

    public void sya() {
        jw();
    }

    public void ul() {
        ycx(false);
    }

    public void ycx(boolean z) {
        List<com.bytedance.sdk.component.adexpress.ycx.sya.ycx.C0069ycx> listYcx;
        boolean z2;
        if (this.sya.get()) {
            return;
        }
        try {
            if (this.dj.get()) {
                if (z) {
                    this.ul.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z3 = true;
            this.dj.set(true);
            com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVarLud = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().lud();
            com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVarZb = fby.zb();
            if (ycxVarLud != null && ycxVarLud.fby()) {
                if (!fby.zb(ycxVarLud)) {
                    this.dj.set(false);
                    this.fby.set(System.currentTimeMillis());
                    return;
                }
                if (com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya() != null) {
                    com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().sya().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.ycx.zb.lud.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.lud.lud.ycx().zb();
                        }
                    });
                }
                fby.ycx(ycxVarLud);
                boolean zYcx = (ycxVarLud.lud() == null || TextUtils.isEmpty(ycxVarLud.lud().ycx())) ? false : ycx(ycxVarLud.lud().ycx());
                if (ycxVarLud.ycx().size() != 0) {
                    listYcx = ycx(ycxVarLud, ycxVarZb);
                    z2 = listYcx != null;
                } else {
                    listYcx = null;
                    z2 = zYcx;
                }
                if (!zYcx) {
                    List<com.bytedance.sdk.component.adexpress.ycx.sya.ycx.C0069ycx> listZb = zb(ycxVarLud, ycxVarZb);
                    if (listYcx == null || listZb == null) {
                        listYcx = listZb;
                    } else {
                        listYcx.addAll(listZb);
                    }
                    if (listZb == null) {
                        z3 = false;
                    }
                    if (listZb == null) {
                        this.dj.set(false);
                    }
                    z2 = z3;
                }
                if (z2 && ycx(ycxVarLud)) {
                    fby.ycx(ycxVarLud);
                    fby.sya();
                    zb(listYcx);
                }
                dj();
                this.dj.set(false);
                this.fby.set(System.currentTimeMillis());
                jc();
                return;
            }
            this.dj.set(false);
            ycx(109);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKtS9lcixSy", "V+EskTe5ZNeMS8NY", 239);
        }
    }

    public boolean ycx(com.bytedance.sdk.component.adexpress.ycx.sya.ycx ycxVar) {
        if (ycxVar == null) {
            return false;
        }
        return ycx(ycxVar.ycx()) || ycx(ycxVar.lud()) || ycx(ycxVar.lt());
    }

    @Override // com.bytedance.sdk.component.adexpress.ycx.zb.sya
    public File ycx() {
        return fby();
    }
}
