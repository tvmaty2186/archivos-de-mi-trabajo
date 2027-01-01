package com.bytedance.ycx.ycx;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb implements Handler.Callback, com.bytedance.ycx.dj {
    private volatile sya dj;
    private volatile Handler lt;
    private volatile Handler lud;
    private final ConcurrentHashMap<Class<? extends com.bytedance.ycx.ycx>, ul<? extends com.bytedance.ycx.ycx>> sya = new ConcurrentHashMap<>();
    private volatile boolean ul = false;
    private final Context ycx;
    private final com.bytedance.ycx.sya.lud zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class ycx implements Comparable<ycx>, Runnable {
        private final int ycx;

        public ycx(int i2) {
            this.ycx = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ycx();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public int compareTo(ycx ycxVar) {
            return ycxVar.ycx - this.ycx;
        }

        public abstract void ycx();
    }

    public zb(Context context, com.bytedance.ycx.sya.lud ludVar) {
        this.ycx = context;
        this.zb = ludVar;
        ludVar.zb(true);
        ludVar.toString();
        for (Map.Entry<Class<? extends com.bytedance.ycx.ycx>, com.bytedance.ycx.zb<? extends com.bytedance.ycx.ycx>> entry : ludVar.lud().entrySet()) {
            Class<? extends com.bytedance.ycx.ycx> key = entry.getKey();
            this.sya.put(key, new ul<>(this, entry.getValue()));
            Objects.toString(key);
        }
        new HandlerThread("AppLogS") { // from class: com.bytedance.ycx.ycx.zb.1
            @Override // android.os.HandlerThread
            public void onLooperPrepared() {
                zb.this.lt = new Handler(getLooper(), zb.this);
                zb.this.dj();
            }
        }.start();
        new HandlerThread("AppLogU") { // from class: com.bytedance.ycx.ycx.zb.2
            @Override // android.os.HandlerThread
            public void onLooperPrepared() {
                zb.this.lud = new Handler(getLooper(), zb.this);
                zb.this.dj();
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        if (this.lud == null || this.lt == null) {
            return;
        }
        for (ul<? extends com.bytedance.ycx.ycx> ulVar : this.sya.values()) {
            try {
                ulVar.ycx(ycx());
                ycx((ul) ulVar, false);
                com.bytedance.ycx.ycx.ycx.ycx ycxVarDj = ulVar.dj();
                if (ycxVarDj != null) {
                    ycxVarDj.ycx(this.lud.getLooper(), ulVar);
                }
            } catch (Exception unused) {
            }
        }
        this.ul = true;
    }

    private void sya(ul ulVar) {
        if (ulVar.sya() == 0) {
            Objects.toString(ulVar.ycx());
            return;
        }
        boolean zYcx = ulVar.ycx(this.zb, ycx());
        Objects.toString(ulVar.ycx());
        if (this.lud != null) {
            if (!zYcx) {
                ulVar.zb(ycx());
                return;
            }
            boolean z = true;
            boolean z2 = (this.lud.hasMessages(1002, ulVar) || ulVar.jw()) ? false : true;
            boolean z3 = !this.zb.jw();
            if (z2 || !ulVar.jc()) {
                z = z2;
            } else {
                Objects.toString(ulVar.ycx());
                z3 = true;
            }
            if (z) {
                ycx(ulVar, z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.ycx.ycx<?> ycxVar, boolean z) {
        Objects.toString(ycxVar);
        ul<? extends com.bytedance.ycx.ycx> ulVar = this.sya.get(ycxVar.getClass());
        if (ulVar == null) {
            return;
        }
        int iYcx = ulVar.ycx(ycxVar);
        if ((iYcx & 4) == 4 && this.zb.ycx()) {
            ycxVar.toString();
            ulVar.zb(ycx());
        }
        if (z || (iYcx & 2) == 2) {
            if (this.lt != null) {
                this.lt.removeMessages(1001, ulVar);
            }
            ycxVar.toString();
            sya(ulVar);
        } else if (this.lt != null && !this.lt.hasMessages(1001, ulVar)) {
            this.lt.sendMessageDelayed(this.lt.obtainMessage(1001, ulVar), ulVar.ea());
            ulVar.ea();
        }
        com.bytedance.ycx.ycx.ycx.ycx ycxVarDj = ulVar.dj();
        if (ycxVarDj != null) {
            ycxVarDj.ycx();
        }
    }

    private void zb(final com.bytedance.ycx.ycx ycxVar) {
        com.bytedance.ycx.sya.dj djVarZb = this.zb.zb();
        ExecutorService executorServiceYcx = djVarZb != null ? djVarZb.ycx() : null;
        if (executorServiceYcx == null) {
            executorServiceYcx = com.bytedance.ycx.ycx.zb.ycx.ycx();
        }
        Objects.toString(ycxVar);
        executorServiceYcx.execute(new ycx(ycxVar.ul()) { // from class: com.bytedance.ycx.ycx.zb.3
            @Override // com.bytedance.ycx.ycx.zb.ycx
            public void ycx() {
                zb.this.ycx((com.bytedance.ycx.ycx<?>) ycxVar, true);
            }
        });
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (!com.bytedance.ycx.ycx.ycx.ycx) {
            return true;
        }
        try {
            switch (message.what) {
                case 1000:
                    Object obj = message.obj;
                    if (!(obj instanceof com.bytedance.ycx.ycx)) {
                        obj.getClass();
                    } else {
                        ycx((com.bytedance.ycx.ycx<?>) obj, false);
                    }
                    break;
                case 1001:
                    sya((ul) message.obj);
                    break;
                case 1002:
                    ((ul) message.obj).ycx(ycx(), this.zb.fby());
                    break;
                case 1003:
                    ((ul) message.obj).dj(ycx());
                    break;
                case 1004:
                    ((ul) message.obj).lud(ycx());
                    break;
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public ConcurrentHashMap<Class<? extends com.bytedance.ycx.ycx>, ul<? extends com.bytedance.ycx.ycx>> zb() {
        return this.sya;
    }

    public void zb(ul ulVar) {
        if (this.lud.hasMessages(1004, ulVar)) {
            return;
        }
        this.lud.sendMessageDelayed(this.lud.obtainMessage(1004, ulVar), this.zb.ul());
    }

    public com.bytedance.ycx.sya.lud sya() {
        return this.zb;
    }

    @Override // com.bytedance.ycx.dj
    public boolean ycx(com.bytedance.ycx.ycx ycxVar) {
        ul<? extends com.bytedance.ycx.ycx> ulVar;
        if (ycxVar == null || !com.bytedance.ycx.ycx.ycx.ycx || (ulVar = this.sya.get(ycxVar.getClass())) == null) {
            return false;
        }
        if (!this.ul) {
            ycxVar.toString();
            zb(ycxVar);
            return true;
        }
        if (this.zb.jw()) {
            zb(ycxVar);
        } else {
            this.lt.sendMessage(this.lt.obtainMessage(1000, ycxVar));
        }
        com.bytedance.ycx.ycx.ycx.ycx ycxVarDj = ulVar.dj();
        if (ycxVarDj != null) {
            ycxVarDj.ycx(1);
        }
        return true;
    }

    public sya ycx() {
        if (this.dj == null) {
            synchronized (this) {
                try {
                    if (this.dj == null) {
                        this.dj = new sya(this.ycx, this, this.zb);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.dj;
    }

    public void ycx(ul ulVar, boolean z, boolean z2, boolean z3) {
        if (z2 && !z) {
            Objects.toString(ulVar.ycx());
            return;
        }
        if (z2 && z3) {
            Objects.toString(ulVar.ycx());
        } else if (this.lud.hasMessages(1002, ulVar)) {
            return;
        }
        ycx(ulVar, z2 && z);
    }

    private void ycx(ul ulVar, boolean z) {
        long jLud = z ? 0L : ulVar.lud();
        this.lud.removeMessages(1002, ulVar);
        this.lud.sendMessageDelayed(this.lud.obtainMessage(1002, ulVar), jLud);
        Objects.toString(ulVar.ycx());
    }

    public void ycx(ul ulVar) {
        if (this.lud.hasMessages(1003, ulVar)) {
            return;
        }
        this.lud.sendMessageDelayed(this.lud.obtainMessage(1003, ulVar), this.zb.ul());
    }
}
