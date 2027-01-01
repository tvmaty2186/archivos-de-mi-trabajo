package com.bytedance.sdk.openadsdk.core.syc.ycx;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya;
import com.bykv.vk.openvk.ycx.ycx.ycx.lt.dj;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc.zb.lud;
import com.bytedance.sdk.openadsdk.core.widget.thx;
import com.bytedance.sdk.openadsdk.core.xkz.lt;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.bytedance.sdk.openadsdk.dj.ul;
import io.bidmachine.protobuf.EventTypeExtended;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ycx implements sya, tru.ycx, com.bytedance.sdk.openadsdk.core.syc.zb.ycx {
    protected long aeu;
    protected boolean av;
    protected lt bhi;
    protected SurfaceHolder dj;
    protected boolean dv;
    protected boolean dy;

    @NonNull
    protected final Context ea;

    @NonNull
    protected final tn fby;
    protected WeakReference<sya.zb> hf;
    private long ifb;
    protected com.bytedance.sdk.openadsdk.core.syc.dj.sya lt;
    protected SurfaceTexture lud;
    protected final ViewGroup oty;
    protected long rmy;
    protected boolean thx;
    protected zb tn;
    protected sya.ycx tru;
    protected lud ul;
    protected String ycx = "TTAD.VideoController";
    protected final int zb = 100;
    protected final tru sya = new tru(Looper.getMainLooper(), this);
    protected long jw = 0;
    protected long jc = 0;
    protected final List<Runnable> ok = new ArrayList();
    protected boolean ry = false;
    protected boolean xkz = false;
    protected boolean syc = true;
    protected boolean wie = false;
    protected boolean pmi = false;
    protected boolean uh = false;
    protected AtomicBoolean htf = new AtomicBoolean(false);
    protected boolean wwx = true;
    protected AtomicInteger rmf = new AtomicInteger(0);
    protected boolean xz = false;
    protected Runnable kgy = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.ycx.ycx.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z = ycx.this.ry;
            ycx.this.htf();
        }
    };
    private long yzp = 0;
    private boolean dwi = true;
    private int oby = 1;
    private final AtomicBoolean nji = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.syc.ycx.ycx$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] ycx;

        static {
            int[] iArr = new int[thx.ycx.values().length];
            ycx = iArr;
            try {
                iArr[thx.ycx.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnxI9Ew0+DHawtSQ==", "ee8+kCCzZ9OSRdtRiQPkfA==", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[thx.ycx.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnxI9Ew0+DHawtSQ==", "ee8+kCCzZ9OSRdtRiQPkfA==", "B+0hnA21fZk=", -1);
            }
            try {
                ycx[thx.ycx.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnxI9Ew0+DHawtSQ==", "ee8+kCCzZ9OSRdtRiQPkfA==", "B+0hnA21fZk=", -1);
            }
        }
    }

    public ycx(Context context, @NonNull tn tnVar, ViewGroup viewGroup) {
        this.fby = tnVar;
        this.ea = context;
        this.oty = viewGroup;
        this.ycx += hashCode();
    }

    private boolean dy() {
        lud ludVar = this.ul;
        if (ludVar != null) {
            return ludVar.ry() instanceof dj;
        }
        return false;
    }

    private void kgy() {
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.dj(0);
            this.ul.ycx(false, false);
            this.ul.sya(false);
            this.ul.lud();
            this.ul.ul();
        }
    }

    public int aeu() {
        return this.oby;
    }

    public final void av() {
        this.xz = true;
        syc.ycx ycxVar = new syc.ycx();
        ycxVar.zb(lt());
        ycxVar.dj(jw() / ((long) aeu()));
        ycxVar.sya(ul());
        ycxVar.ycx(wie());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.ul, ycxVar);
    }

    public final void bhi() {
        this.xz = true;
        syc.ycx ycxVar = new syc.ycx();
        ycxVar.zb(lt());
        ycxVar.dj(jw() / ((long) aeu()));
        ycxVar.sya(ul());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.zb(ok(), ycxVar);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void dj(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view) {
        if (!this.uh) {
            ycx(true, 3);
            return;
        }
        sya(false);
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.zb(this.oty);
        }
        ycx(1);
    }

    public boolean dv() {
        return this.dy;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public com.bykv.vk.openvk.ycx.ycx.ycx.ycx ea() {
        return this.lt;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final int fby() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar == null) {
            return 0;
        }
        return syaVar.dy();
    }

    public final boolean hf() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        return syaVar == null || syaVar.zb();
    }

    public void htf() {
        this.sya.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.ycx.ycx.2
            @Override // java.lang.Runnable
            public void run() {
                ycx ycxVar = ycx.this;
                if (ycxVar.lt != null) {
                    boolean z = ycxVar.ry;
                    ycx.this.lt.jc();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final int jc() {
        return com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(this.jc, this.rmy);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final long jw() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar == null) {
            return 0L;
        }
        return syaVar.wie();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public long lt() {
        return this.jw;
    }

    public final void lud(long j) {
        this.jw = j;
        this.jc = Math.max(this.jc, j);
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx();
        }
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.ycx(true, this.jw, this.dy);
        }
    }

    public boolean oty() {
        return this.dwi;
    }

    public void pmi() {
        if (this.lt == null) {
            return;
        }
        if (dy()) {
            SurfaceTexture surfaceTexture = this.lud;
            if (surfaceTexture == null || surfaceTexture == this.lt.htf()) {
                return;
            }
            this.lt.ycx(this.lud);
            return;
        }
        SurfaceHolder surfaceHolder = this.dj;
        if (surfaceHolder == null || surfaceHolder == this.lt.uh()) {
            return;
        }
        this.lt.ycx(this.dj);
    }

    public final void rmf() {
        this.xz = true;
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.fby, this.ul, this.tn);
    }

    public final void rmy() {
        com.bytedance.sdk.openadsdk.dj.ycx.zb.ycx(com.bytedance.sdk.openadsdk.oty.ycx.ycx(this.fby.nq(), true, this.fby), 5, this.fby.m336if());
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ry() {
        return this.xkz;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void sya(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view) {
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.jw();
        }
        ycx(true, 3);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean syc() {
        return true;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    /* JADX INFO: renamed from: thx, reason: merged with bridge method [inline-methods] */
    public final lud ok() {
        return this.ul;
    }

    public boolean tn() {
        return this.wie;
    }

    public final boolean tru() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        return syaVar != null && syaVar.lt();
    }

    public void uh() {
        if (this.ok.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.ok);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        this.ok.clear();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final long ul() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar == null) {
            return 0L;
        }
        return syaVar.syc();
    }

    public long wie() {
        return this.aeu;
    }

    public boolean wwx() {
        return this.syc;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final boolean xkz() {
        return this.dv;
    }

    public final long xz() {
        return ul() + lt();
    }

    public final void ycx(ul ulVar) {
        boolean z = false;
        if (this.htf.compareAndSet(false, true)) {
            this.xz = true;
            lt ltVar = this.bhi;
            if (ltVar != null) {
                ltVar.ycx(jw(), dv());
            }
            syc.ycx ycxVar = new syc.ycx();
            ycxVar.ycx(oty());
            ycxVar.dj(jw());
            com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
            if (syaVar != null && syaVar.xkz()) {
                z = true;
            }
            ycxVar.zb(z);
            com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(pmi.ycx(), this.ul, ycxVar, ulVar);
        }
    }

    public final void zb(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view, boolean z, boolean z2) {
        sya(!this.uh);
        Context context = this.ea;
        if (context != null && (context instanceof Activity)) {
            if (this.uh) {
                ycx(z ? 8 : 0);
                lud ludVar = this.ul;
                if (ludVar != null) {
                    ludVar.ycx(this.oty);
                    this.ul.sya(false);
                }
            } else {
                ycx(1);
                lud ludVar2 = this.ul;
                if (ludVar2 != null) {
                    ludVar2.zb(this.oty);
                    this.ul.sya(false);
                }
            }
            WeakReference<sya.zb> weakReference = this.hf;
            sya.zb zbVar2 = weakReference != null ? weakReference.get() : null;
            if (zbVar2 != null) {
                zbVar2.ycx(this.uh);
            }
        }
    }

    public void sya(boolean z) {
        this.uh = z;
    }

    public void sya(long j) {
        this.yzp = j;
    }

    private boolean sya(int i2) {
        return this.ul.zb(i2);
    }

    public final void dj(boolean z) {
        this.dwi = z;
    }

    public void dj(long j) {
        this.rmy = j;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void lud(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view) {
        ycx(zbVar, view, false);
    }

    public void lud(boolean z) {
        this.wwx = z;
    }

    public void ycx(sya.dj djVar) {
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view, boolean z) {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        return false;
    }

    public void ycx(Runnable runnable) {
        if (this.ul.wwx() && this.ry) {
            runnable.run();
        } else {
            zb(runnable);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, SurfaceHolder surfaceHolder) {
        this.ry = true;
        this.dj = surfaceHolder;
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar == null) {
            return;
        }
        syaVar.ycx(surfaceHolder);
        uh();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, SurfaceTexture surfaceTexture) {
        this.ry = true;
        this.lud = surfaceTexture;
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.ycx(surfaceTexture);
            this.lt.ycx(this.ry);
        }
        uh();
    }

    public void zb(Runnable runnable) {
        this.ok.add(runnable);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, SurfaceHolder surfaceHolder) {
        this.ry = false;
        this.dj = null;
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.ycx(false);
        }
    }

    public void ycx(boolean z) {
        this.syc = z;
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.dj(z);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, SurfaceTexture surfaceTexture) {
        this.ry = false;
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.ycx(false);
        }
        this.lud = null;
        uh();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final void ycx(final boolean z, String str) {
        this.dy = z;
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.zb(z);
            com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.ul, z, str);
        }
        if (this.bhi != null) {
            if (com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
                this.bhi.ycx(z);
            } else {
                this.sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.ycx.ycx.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ycx.this.bhi.ycx(z);
                    }
                });
            }
        }
    }

    public final void zb(boolean z) {
        this.xkz = z;
    }

    public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        zb zbVar = (zb) syaVar;
        this.tn = zbVar;
        this.dy = zbVar.ea();
        syaVar.dj(String.valueOf(this.fby.ksy()));
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void zb(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view) {
        zb(zbVar, view, false, false);
    }

    public void zb(long j) {
        this.jw = j;
        this.jc = Math.max(this.jc, j);
    }

    public final void ycx(sya.zb zbVar) {
        this.hf = new WeakReference<>(zbVar);
    }

    public final void ycx(int i2) {
        Context context = this.ea;
        if (context == null) {
            return;
        }
        boolean z = i2 == 0 || i2 == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i2);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnxI9Ew0+DHawtSQ==", "ee8+kCCzZ9OSRdtRiQM=", "Ses8gAavfeiSQ9JTjQWpJ1U=", EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
            }
            if (!z) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void zb(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, int i2) {
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.lt();
        }
    }

    public final void zb(ul ulVar) {
        this.xz = true;
        syc.ycx ycxVar = new syc.ycx();
        ycxVar.zb(lt());
        ycxVar.dj(jw() / ((long) aeu()));
        ycxVar.sya(ul());
        ycxVar.dj(fby());
        ycxVar.ycx(wie());
        ycxVar.sya(this.av);
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.zb(this.ul, ycxVar, ulVar);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view, boolean z, boolean z2) {
        if (this.syc) {
            zb();
        }
        if (z && !this.syc && !hf()) {
            this.ul.zb(!tru(), false);
            this.ul.ycx(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null && syaVar.lt()) {
            this.ul.lt();
            this.ul.lud();
        } else {
            this.ul.lt();
        }
    }

    public void zb(int i2) {
        this.oby = i2;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final void zb() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.ea();
        }
        if (this.thx || !this.htf.get()) {
            return;
        }
        av();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, int i2, boolean z) {
        if (this.ea == null) {
            return;
        }
        long j = this.rmy;
        long j2 = (long) (((((long) i2) * j) * 1.0f) / 100.0f);
        if (j > 0) {
            this.ifb = (int) j2;
        } else {
            this.ifb = 0L;
        }
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx(this.ifb);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public final void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, int i2) {
        if (this.lt == null) {
            return;
        }
        ycx(this.ifb, sya(i2));
    }

    private void ycx(long j, boolean z) {
        if (this.lt == null) {
            return;
        }
        if (z) {
            kgy();
        }
        this.lt.ycx(j);
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
    }

    public final void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar) {
        this.xz = true;
        syc.ycx ycxVar2 = new syc.ycx();
        ycxVar2.sya(ul());
        ycxVar2.dj(jw() / ((long) aeu()));
        ycxVar2.zb(lt());
        ycxVar2.ycx(ycxVar);
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.sya(ok(), ycxVar2);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public final void ycx(sya.ycx ycxVar) {
        this.tru = ycxVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.ycx
    public final void ycx(thx.ycx ycxVar, String str) {
        int i2 = AnonymousClass4.ycx[ycxVar.ordinal()];
        if (i2 == 1) {
            zb();
            return;
        }
        if (i2 == 2) {
            dj();
        } else {
            if (i2 != 3) {
                return;
            }
            sya();
            this.wie = false;
            this.pmi = true;
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(long j) {
        this.aeu = j;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ycx(float f) {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            return syaVar.ycx(f);
        }
        return false;
    }

    public void ycx(long j, long j2) {
        if (!this.nji.get() && com.bytedance.sdk.openadsdk.lt.ycx.ycx().sya() && (j * 1.0d) / j2 > 0.3d) {
            this.nji.set(true);
            if (this.fby != null) {
                com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("videoPercent30", this.fby);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(SurfaceTexture surfaceTexture) {
        this.av = true;
        this.rmf.incrementAndGet();
    }
}
