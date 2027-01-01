package com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sya {
    private static int sya = 20;
    private boolean fby;
    private boolean lud;
    private final Context ycx;
    protected final List<com.bytedance.sdk.component.lt.ycx.dj.ycx> zb = new ArrayList();
    private final List<com.bytedance.sdk.component.lt.ycx.dj.ycx> dj = new ArrayList();
    private boolean lt = false;
    private volatile boolean ul = false;
    private final Runnable jw = new Runnable() { // from class: com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.sya.1
        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            synchronized (sya.this) {
                try {
                    sya.this.ul = false;
                    boolean zIsEmpty = sya.this.zb.isEmpty();
                    sya syaVar = sya.this;
                    if (zIsEmpty) {
                        syaVar.lt = false;
                        return;
                    }
                    if (syaVar.lud) {
                        int size = sya.this.zb.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            sya.this.dj.add(sya.this.zb.get(i2));
                        }
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(sya.this.zb);
                    }
                    sya.this.zb.clear();
                    sya.this.lt = false;
                    sya syaVar2 = sya.this;
                    if (arrayList != null) {
                        syaVar2.dj(arrayList);
                    } else {
                        syaVar2.dj(syaVar2.dj);
                        sya.this.dj.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public sya(Context context) {
        this.fby = true;
        this.ycx = context;
        try {
            com.bytedance.sdk.component.lt.ycx.lud ludVarSyc = com.bytedance.sdk.component.lt.ycx.ul.lt().syc();
            if (ludVarSyc != null) {
                this.fby = ludVarSyc.ry();
                this.lud = ludVarSyc.xkz();
                sya = ludVarSyc.syc();
            }
            htf.ycx("DBInsertMemRepo", "enableOpt:" + this.fby + ",BATCH_SIZE:" + sya, Boolean.valueOf(this.lud));
        } catch (Throwable unused) {
        }
    }

    private void ycx() {
        if (!this.lt) {
            com.bytedance.sdk.component.lt.ycx.ul.ycx.ycx().postDelayed(this.jw, this.lud ? lt() : com.bytedance.sdk.component.lt.ycx.ul.ycx.zb());
            this.lt = true;
        }
        if (this.fby && this.zb.size() >= sya && !this.ul) {
            com.bytedance.sdk.component.lt.ycx.ul.ycx.ycx().removeCallbacks(this.jw);
            com.bytedance.sdk.component.lt.ycx.ul.ycx.ycx().post(this.jw);
            this.lt = true;
            this.ul = true;
        }
    }

    public void dj(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), list);
    }

    public long lt() {
        return 10000L;
    }

    public Context lud() {
        return this.ycx;
    }

    public synchronized void sya(List<String> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    Iterator<com.bytedance.sdk.component.lt.ycx.dj.ycx> it = this.zb.iterator();
                    while (it.hasNext()) {
                        com.bytedance.sdk.component.lt.ycx.dj.ycx next = it.next();
                        if (next != null) {
                            String strSya = next.sya();
                            if (!TextUtils.isEmpty(strSya) && list.contains(strSya)) {
                                it.remove();
                            }
                        }
                    }
                } catch (Throwable th) {
                    zb();
                    th.getMessage();
                }
            }
        }
    }

    public abstract String zb();

    public synchronized void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar) {
        if (ycxVar.lt() != null && !TextUtils.isEmpty(ycxVar.sya())) {
            this.zb.add(ycxVar);
            ycx();
        }
    }
}
