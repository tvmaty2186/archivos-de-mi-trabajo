package com.bykv.vk.openvk.ycx.ycx.zb.sya;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.thx;
import com.bytedance.sdk.component.utils.tru;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj implements com.bykv.vk.openvk.ycx.ycx.ycx.ycx, sya.dj, sya.lt, sya.lud, sya.InterfaceC0045sya, sya.ul, sya.ycx, sya.zb, tru.ycx {
    private static final SparseIntArray ycx = new SparseIntArray();
    private volatile boolean dc;
    private ArrayList<Runnable> dv;
    private tru dy;
    private volatile boolean kgy;
    private SurfaceHolder lt;
    private SurfaceTexture lud;
    private boolean nji;
    private boolean ok;
    private boolean ry;
    private boolean tn;
    private boolean tru;
    private final boolean zb = false;
    private final List<WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx>> sya = new CopyOnWriteArrayList();
    private final ycx dj = new ycx();
    private int ul = 0;
    private int fby = 3;
    private boolean jw = false;
    private volatile sya jc = null;
    private boolean ea = false;
    private volatile int xkz = 201;
    private long syc = -1;
    private boolean wie = false;
    private long pmi = 0;
    private long uh = Long.MIN_VALUE;
    private long htf = 0;
    private long thx = 0;
    private long wwx = 0;
    private int oty = 0;
    private String hf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    private com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya bhi = null;
    private boolean av = false;
    private CountDownLatch rmf = new CountDownLatch(1);
    private volatile int aeu = 200;
    private AtomicBoolean xz = new AtomicBoolean(false);
    private Surface rmy = null;
    private long ifb = 0;
    private long yzp = 0;
    private boolean dwi = false;
    private final Runnable oby = new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.1
        @Override // java.lang.Runnable
        public void run() {
            if (dj.this.jc == null) {
                return;
            }
            long jPmi = dj.this.pmi();
            if (jPmi > 0 && dj.this.lt() && dj.this.uh != Long.MIN_VALUE) {
                try {
                    long j = dj.this.uh;
                    dj djVar = dj.this;
                    if (j == jPmi) {
                        if (!djVar.wie && dj.this.htf >= 400) {
                            dj.this.zb(701, 800);
                            dj.this.wie = true;
                        }
                        dj.this.htf += (long) dj.this.aeu;
                    } else {
                        if (djVar.wie) {
                            dj.this.pmi += dj.this.htf;
                            dj.this.zb(702, 800);
                            long unused = dj.this.pmi;
                            int unused2 = dj.this.ul;
                        }
                        dj.this.htf = 0L;
                        dj.this.wie = false;
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdH7Q==", "Sfsj", 160);
                    th.getMessage();
                }
            }
            if (dj.this.wie() > 0) {
                if (dj.this.uh != jPmi) {
                    if (com.bykv.vk.openvk.ycx.ycx.ycx.sya.dj()) {
                        long unused3 = dj.this.uh;
                    }
                    dj djVar2 = dj.this;
                    djVar2.ycx(jPmi, djVar2.wie());
                }
                dj.this.uh = jPmi;
            }
            boolean zZb = dj.this.zb();
            dj djVar3 = dj.this;
            if (zZb) {
                djVar3.ycx(djVar3.wie(), dj.this.wie());
            } else if (djVar3.dy != null) {
                dj.this.dy.postDelayed(this, dj.this.aeu);
            }
        }
    };

    public dj() {
        ycx("SSMediaPlayerWrapper");
    }

    private void aeu() {
        ArrayList<Runnable> arrayList = this.dv;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.dv.clear();
    }

    private void av() {
        if (this.ok) {
            return;
        }
        this.ok = true;
        ArrayList arrayList = new ArrayList(this.dv);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        this.dv.clear();
        this.ok = false;
    }

    private void bhi() {
        tru truVar = this.dy;
        if (truVar != null) {
            truVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        dj.this.jc.fby();
                        dj.this.xkz = 207;
                        dj.this.kgy = false;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdH7Tw=", "Sfsj", 1194);
                    }
                }
            });
        }
    }

    private void dv() {
        if (this.jc == null) {
            return;
        }
        try {
            this.jc.ry();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SeshkAKvbOqFTt5cvB2hMV78", 937);
        }
        this.jc.ycx((sya.zb) null);
        this.jc.ycx((sya.ul) null);
        this.jc.ycx((sya.ycx) null);
        this.jc.ycx((sya.dj) null);
        this.jc.ycx((sya.InterfaceC0045sya) null);
        this.jc.ycx((sya.lud) null);
        this.jc.ycx((sya.lt) null);
        try {
            this.jc.ok();
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SeshkAKvbOqFTt5cvB2hMV78", 949);
        }
    }

    private void hf() {
        SparseIntArray sparseIntArray = ycx;
        sparseIntArray.put(this.oty, sparseIntArray.get(this.oty) + 1);
    }

    private void oty() {
        tru truVar = this.dy;
        if (truVar == null || truVar.getLooper() == null) {
            return;
        }
        try {
            this.dy.post(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.6
                @Override // java.lang.Runnable
                public void run() {
                    if (dj.this.dy == null || dj.this.dy.getLooper() == null) {
                        return;
                    }
                    try {
                        com.bytedance.sdk.component.fby.ycx.ycx.ycx().ycx(dj.this.dy);
                        dj.this.dy = null;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdH7T0=", "Sfsj", 967);
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "VOAJkBCoe8iZ", 973);
        }
    }

    private void rmf() {
        ArrayList<Runnable> arrayList = this.dv;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        av();
    }

    private void thx() {
        this.pmi = 0L;
        this.ul = 0;
        this.htf = 0L;
        this.wie = false;
        this.uh = Long.MIN_VALUE;
    }

    private void tn() {
        zb(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.14
            @Override // java.lang.Runnable
            public void run() {
                if (dj.this.dy != null) {
                    dj.this.dy.sendEmptyMessage(104);
                }
            }
        });
    }

    private void tru() {
        this.dc = true;
        this.jw = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.wwx;
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ycx(this, jElapsedRealtime);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wwx() {
        tru truVar = this.dy;
        if (truVar != null) {
            truVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.10
                @Override // java.lang.Runnable
                public void run() {
                    if (dj.this.jc == null) {
                        try {
                            dj.this.jc = new zb();
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdH7w==", "Sfsj", 261);
                            th.getMessage();
                        }
                        if (dj.this.jc == null) {
                            return;
                        }
                        sya unused = dj.this.jc;
                        dj.this.hf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                        dj.this.jc.ycx((sya.lud) dj.this);
                        dj.this.jc.ycx((sya.zb) dj.this);
                        dj.this.jc.ycx((sya.InterfaceC0045sya) dj.this);
                        dj.this.jc.ycx((sya.ycx) dj.this);
                        dj.this.jc.ycx((sya.lt) dj.this);
                        dj.this.jc.ycx((sya.dj) dj.this);
                        dj.this.jc.ycx((sya.ul) dj.this);
                        try {
                            dj.this.jc.sya(false);
                        } catch (Throwable th2) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdH7w==", "Sfsj", 278);
                        }
                        dj.this.ea = false;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(int i2, int i3) {
        if (i2 == 701) {
            this.ifb = SystemClock.elapsedRealtime();
            this.ul++;
            for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().ycx(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            return;
        }
        if (i2 != 702) {
            if (this.dwi && i2 == 3) {
                rmf();
                tru();
                zb(this.av);
                return;
            } else {
                if (i2 == 805) {
                    this.nji = true;
                    return;
                }
                return;
            }
        }
        if (this.ifb > 0) {
            this.yzp = (SystemClock.elapsedRealtime() - this.ifb) + this.yzp;
            this.ifb = 0L;
        }
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference2 : this.sya) {
            if (weakReference2 != null && weakReference2.get() != null) {
                weakReference2.get().ycx((com.bykv.vk.openvk.ycx.ycx.ycx.ycx) this, Integer.MAX_VALUE);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public int dj() {
        if (this.jc == null || fby()) {
            return 0;
        }
        return this.jc.xkz();
    }

    public int dy() {
        return this.ul;
    }

    public void ea() {
        tru truVar;
        if (fby() || (truVar = this.dy) == null) {
            return;
        }
        truVar.removeMessages(100);
        this.kgy = true;
        if (this.dwi) {
            if (!this.jw && !zb(this.bhi)) {
                ycx(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.13
                    @Override // java.lang.Runnable
                    public void run() {
                        if (dj.this.dy != null) {
                            dj.this.dy.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            }
            tru truVar2 = this.dy;
            if (truVar2 != null) {
                truVar2.sendEmptyMessage(101);
                return;
            }
            return;
        }
        if (!this.tn && !zb(this.bhi)) {
            ycx(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.12
                @Override // java.lang.Runnable
                public void run() {
                    if (dj.this.dy != null) {
                        dj.this.dy.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        tru truVar3 = this.dy;
        if (truVar3 != null) {
            truVar3.sendEmptyMessage(101);
        }
    }

    public SurfaceTexture htf() {
        return this.lud;
    }

    public void jc() {
        if (fby() || this.dy == null) {
            return;
        }
        this.xz.set(true);
        this.dy.post(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.11
            @Override // java.lang.Runnable
            public void run() {
                if (!dj.this.ul() || dj.this.jc == null) {
                    return;
                }
                try {
                    dj.this.jc.lt();
                    for (WeakReference weakReference : dj.this.sya) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx) weakReference.get()).lud(dj.this);
                        }
                    }
                    dj.this.xkz = 206;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdH6A==", "Sfsj", 381);
                    th.getMessage();
                }
            }
        });
    }

    public void jw() {
        if (fby() || this.jc == null) {
            return;
        }
        this.xz.set(true);
        if (this.xkz != 206) {
            thx();
            this.kgy = false;
            this.dj.ycx(true);
            zb(0L);
            tru truVar = this.dy;
            if (truVar != null) {
                truVar.removeCallbacks(this.oby);
                this.dy.postDelayed(this.oby, this.aeu);
            }
        }
        this.rmf.countDown();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public boolean lt() {
        tru truVar;
        return (this.xkz == 206 || ((truVar = this.dy) != null && truVar.hasMessages(100))) && !this.kgy;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public int lud() {
        if (this.jc == null || fby()) {
            return 0;
        }
        return this.jc.syc();
    }

    public void ok() {
        if (fby()) {
            return;
        }
        this.ry = true;
        aeu();
        tru truVar = this.dy;
        if (truVar != null) {
            try {
                truVar.removeCallbacksAndMessages(null);
                if (this.jc != null) {
                    this.dy.sendEmptyMessage(103);
                }
                oty();
            } catch (Throwable th) {
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SeshkAKvbA==", 467);
                } finally {
                    oty();
                }
            }
        }
    }

    public long pmi() {
        if (fby()) {
            return 0L;
        }
        if (this.xkz == 206 || this.xkz == 207) {
            try {
                return this.jc.jc();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "XOs5thaue8KOXudSnxi0IVTg", 1376);
            }
        }
        return 0L;
    }

    public boolean ry() {
        return this.xkz == 205;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya.lt
    public void sya(sya syaVar) {
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ycx((com.bykv.vk.openvk.ycx.ycx.ycx.ycx) this, true);
            }
        }
    }

    public long syc() {
        if (this.wie) {
            long j = this.htf;
            if (j > 0) {
                return this.pmi + j;
            }
        }
        return this.pmi;
    }

    public SurfaceHolder uh() {
        return this.lt;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public boolean ul() {
        tru truVar;
        return ((this.xkz != 207 && !this.kgy) || (truVar = this.dy) == null || truVar.hasMessages(100)) ? false : true;
    }

    public long wie() {
        long j = this.thx;
        if (j != 0) {
            return j;
        }
        if (this.xkz == 206 || this.xkz == 207) {
            try {
                this.thx = this.jc.ea();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "XOs5owq4bMikX8VcmBivJg==", 1362);
            }
        }
        return this.thx;
    }

    public boolean xkz() {
        return this.nji;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a2, code lost:
    
        if (r18.xkz != 209) goto L112;
     */
    @Override // com.bytedance.sdk.component.utils.tru.ycx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ycx(android.os.Message r19) {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.ycx(android.os.Message):void");
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx implements Runnable {
        private boolean sya;
        private long zb;

        public ycx() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (dj.this.jc != null) {
                try {
                    if (!this.sya) {
                        long jJc = dj.this.jc.jc();
                        dj.this.syc = Math.max(this.zb, jJc);
                    }
                    long unused = dj.this.syc;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdHk3n0lEvFSbgQsyM=", "Sfsj", 1524);
                    th.toString();
                }
            }
            if (dj.this.dy != null) {
                dj.this.dy.sendEmptyMessageDelayed(100, 0L);
            }
        }

        public void ycx(boolean z) {
            this.sya = z;
        }

        public void ycx(long j) {
            this.zb = j;
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public boolean fby() {
        return this.ry;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public boolean sya() {
        return ry() || lt() || ul();
    }

    private void sya(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) throws Throwable {
        syaVar.dy();
        this.jc.ycx(syaVar);
        syaVar.dy();
    }

    private void zb(long j) {
        this.dj.ycx(j);
        if (this.tru) {
            zb(this.dj);
            return;
        }
        boolean zZb = zb(this.bhi);
        ycx ycxVar = this.dj;
        if (zZb) {
            zb(ycxVar);
        } else {
            ycx(ycxVar);
        }
    }

    private boolean zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        return syaVar != null && syaVar.ul();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public boolean zb() {
        return this.xkz == 209;
    }

    private void zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, File file) {
        try {
            String strYcx = com.bykv.vk.openvk.ycx.ycx.ycx.ul.ycx.ycx(file);
            if (syaVar.wie().equals(strYcx)) {
                ycx(file);
                return;
            }
            JSONObject jSONObjectSya = syaVar.sya();
            boolean zZb = syaVar.zb();
            if (jSONObjectSya != null) {
                jSONObjectSya.put("file_hash", syaVar.wie());
                jSONObjectSya.put("file_real_hash", strYcx);
                jSONObjectSya.put("is_change_play_type", zZb ? 1 : 0);
                jSONObjectSya.put("error_real_code", Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE);
                jSONObjectSya.put("error_real_msg", "md5_not_match");
            }
            if (zZb) {
                boolean zDelete = file.delete();
                if (jSONObjectSya != null) {
                    jSONObjectSya.put("delete_cache_file", zDelete ? 1 : 0);
                }
                if (zDelete) {
                    sya(syaVar);
                    return;
                }
            }
            ycx(file);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "Tes/nAWlT86MT/5TmBSnOlL6NA==", EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_LOSS_VALUE);
        }
    }

    private void zb(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.jc.ycx(fileInputStream.getFD());
        fileInputStream.close();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya.dj
    public boolean zb(sya syaVar, int i2, int i3) {
        if (this.jc != syaVar) {
            return false;
        }
        if (i3 == -1004) {
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar = new com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx(i2, i3);
            for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().ycx(this, ycxVar);
                }
            }
        }
        zb(i2, i3);
        return false;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya.lud
    public void zb(sya syaVar) {
        if (fby()) {
            return;
        }
        this.xkz = 205;
        try {
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar2 = this.bhi;
            if (syaVar2 != null) {
                float fSyc = syaVar2.syc();
                if (fSyc > 0.0f) {
                    com.bykv.vk.openvk.ycx.ycx.ycx.zb zbVar = new com.bykv.vk.openvk.ycx.ycx.ycx.zb();
                    zbVar.ycx(fSyc);
                    this.jc.ycx(zbVar);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "VOAdhwasaNWFTg==", 1147);
        }
        if (this.dy != null) {
            if (this.kgy) {
                bhi();
            } else {
                tru truVar = this.dy;
                truVar.sendMessage(truVar.obtainMessage(100, -1, -1));
            }
        }
        ycx.delete(this.oty);
        boolean z = this.dwi;
        boolean z2 = this.tn;
        if (!z && !z2) {
            tru();
            this.tn = true;
        }
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().zb(this);
            }
        }
    }

    private void zb(Runnable runnable) {
        if (runnable == null || fby()) {
            return;
        }
        if (!this.ry) {
            runnable.run();
        } else {
            ycx(runnable);
        }
    }

    public void zb(final boolean z) {
        tru truVar;
        if (fby() || (truVar = this.dy) == null) {
            return;
        }
        truVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.8
            @Override // java.lang.Runnable
            public void run() {
                if (dj.this.fby() || dj.this.jc == null) {
                    return;
                }
                try {
                    dj.this.av = z;
                    dj.this.jc.dj(z);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdH7T8=", "Sfsj", 1291);
                }
            }
        });
    }

    public void zb(int i2) {
        this.fby = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(long j, long j2) {
        dj djVar;
        long j3;
        long j4;
        if (!this.dc) {
            tru();
        }
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference == null || weakReference.get() == null) {
                djVar = this;
                j3 = j;
                j4 = j2;
            } else {
                djVar = this;
                j3 = j;
                j4 = j2;
                weakReference.get().ycx(djVar, j3, j4);
            }
            this = djVar;
            j = j3;
            j2 = j4;
        }
    }

    private void ycx(String str) {
        this.oty = 0;
        this.dy = com.bytedance.sdk.component.fby.ycx.ycx.ycx().ycx(this, "csj_".concat(String.valueOf(str)));
        this.dwi = true;
        wwx();
    }

    public void ycx(final boolean z) {
        if (fby()) {
            return;
        }
        this.tru = z;
        if (this.jc != null) {
            this.jc.ycx(z);
            return;
        }
        tru truVar = this.dy;
        if (truVar != null) {
            truVar.post(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.9
                @Override // java.lang.Runnable
                public void run() {
                    if (dj.this.jc != null) {
                        dj.this.jc.ycx(z);
                    }
                }
            });
        }
    }

    public void ycx(boolean z, long j, boolean z2) {
        if (fby()) {
            return;
        }
        wwx();
        this.av = z2;
        this.xz.set(true);
        this.kgy = false;
        zb(z2);
        if (z) {
            this.syc = j;
            tn();
        } else {
            zb(j);
        }
        tru truVar = this.dy;
        if (truVar != null) {
            truVar.removeCallbacks(this.oby);
            this.dy.postDelayed(this.oby, this.aeu);
        }
        this.rmf.countDown();
    }

    public void ycx(final long j) {
        if (fby()) {
            return;
        }
        if (this.xkz == 207 || this.xkz == 206 || this.xkz == 209) {
            zb(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.2
                @Override // java.lang.Runnable
                public void run() {
                    if (dj.this.dy != null) {
                        dj.this.dy.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
    public boolean ycx() {
        return this.jw;
    }

    public void ycx(final SurfaceTexture surfaceTexture) {
        if (fby()) {
            return;
        }
        this.lud = surfaceTexture;
        ycx(true);
        zb(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.3
            @Override // java.lang.Runnable
            public void run() {
                dj.this.wwx();
                if (dj.this.dy != null) {
                    dj.this.dy.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void ycx(final SurfaceHolder surfaceHolder) {
        if (fby()) {
            return;
        }
        this.lt = surfaceHolder;
        ycx(true);
        zb(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.4
            @Override // java.lang.Runnable
            public void run() {
                dj.this.wwx();
                if (dj.this.dy != null) {
                    dj.this.dy.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void ycx(final com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        if (fby()) {
            return;
        }
        this.bhi = syaVar;
        if (syaVar != null) {
            this.dwi = this.dwi && !syaVar.ul();
        }
        zb(new Runnable() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.sya.dj.5
            @Override // java.lang.Runnable
            public void run() {
                dj.this.wwx();
                if (dj.this.dy != null) {
                    dj.this.dy.obtainMessage(107, syaVar).sendToTarget();
                }
            }
        });
    }

    private boolean ycx(int i2, int i3) {
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    private void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, File file) {
        if (syaVar.ycx()) {
            zb(syaVar, file);
        } else {
            ycx(file);
        }
    }

    private void ycx(File file) {
        file.getAbsolutePath();
        try {
            if (thx.ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx())) {
                this.jc.ycx(file.getAbsolutePath());
            } else {
                zb(file.getAbsolutePath());
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "S+IsjC+zasaMfN5ZiR4=", 875);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya.ycx
    public void ycx(sya syaVar, int i2) {
        if (this.jc != syaVar) {
            return;
        }
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().zb(this, i2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya.zb
    public void ycx(sya syaVar) {
        this.xkz = 209;
        ycx.delete(this.oty);
        tru truVar = this.dy;
        if (truVar != null) {
            truVar.removeCallbacks(this.oby);
        }
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ycx(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya.InterfaceC0045sya
    public boolean ycx(sya syaVar, int i2, int i3) {
        hf();
        this.xkz = 200;
        tru truVar = this.dy;
        if (truVar != null) {
            truVar.removeCallbacks(this.oby);
        }
        if (ycx(i2, i3)) {
            oty();
        }
        if (!this.xz.get()) {
            return true;
        }
        this.xz.set(false);
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar = new com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx(i2, i3);
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ycx(this, ycxVar);
            }
        }
        return true;
    }

    private void ycx(Runnable runnable) {
        try {
            if (this.dv == null) {
                this.dv = new ArrayList<>();
            }
            this.dv.add(runnable);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "XuA8gAapbOaDXt5Sgg==", 1218);
            th.getMessage();
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya.ul
    public void ycx(sya syaVar, int i2, int i3, int i4, int i5) {
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ycx((com.bykv.vk.openvk.ycx.ycx.ycx.ycx) this, i2, i3);
            }
        }
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx interfaceC0044ycx) {
        if (interfaceC0044ycx == null) {
            return;
        }
        for (WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx> weakReference : this.sya) {
            if (weakReference != null && weakReference.get() == interfaceC0044ycx) {
                return;
            }
        }
        this.sya.add(new WeakReference<>(interfaceC0044ycx));
    }

    public void ycx(int i2) {
        if (fby()) {
            return;
        }
        this.aeu = i2;
    }

    public boolean ycx(float f) {
        PlaybackParams playbackParamsLud;
        if (f <= 0.0f) {
            return false;
        }
        try {
            if (this.jc == null || !sya()) {
                return false;
            }
            try {
                playbackParamsLud = this.jc.lud();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SOs5pQ+9cPSQT9JZvhC0IVQ=", 1482);
                htf.sya("CSJ_VIDEO_MEDIA", "getPlaybackParams error:" + th.getMessage());
                playbackParamsLud = null;
            }
            if ((playbackParamsLud != null ? playbackParamsLud.getSpeed() : 0.0f) == f) {
                return true;
            }
            com.bykv.vk.openvk.ycx.ycx.ycx.zb zbVar = new com.bykv.vk.openvk.ycx.ycx.ycx.zb();
            zbVar.ycx(f);
            this.jc.ycx(zbVar);
            return true;
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SOs5pQ+9cPSQT9JZvhC0IVQ=", 1495);
            htf.ycx("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th2);
            return false;
        }
    }
}
