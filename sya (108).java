package com.bytedance.sdk.component.lt.ycx.zb.zb;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.lt.ycx.lud;
import com.bytedance.sdk.component.lt.ycx.ul;
import com.bytedance.sdk.component.lt.ycx.ycx.dj;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya extends HandlerThread implements Handler.Callback {
    private static int uh = 200;
    private static int wie = 10;
    private com.bytedance.sdk.component.lt.ycx.zb.sya dj;
    private final AtomicInteger dy;
    private final long ea;
    private volatile long fby;
    private final int htf;
    private final long jc;
    private final AtomicInteger jw;
    private volatile int lt;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.lt.ycx.dj.ycx> lud;
    private final AtomicInteger ok;
    private long pmi;
    private volatile Handler ry;
    private final Object sya;
    private final AtomicInteger syc;
    private final int thx;
    private volatile long ul;
    private final int wwx;
    private final List<com.bytedance.sdk.component.lt.ycx.dj.ycx> xkz;
    protected dj ycx;
    private volatile boolean zb;

    public sya(PriorityBlockingQueue<com.bytedance.sdk.component.lt.ycx.dj.ycx> priorityBlockingQueue) {
        super("csj_log");
        this.zb = true;
        this.sya = new Object();
        this.ul = 0L;
        this.fby = 0L;
        this.jw = new AtomicInteger(0);
        this.jc = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.ea = 5000000000L;
        this.ok = new AtomicInteger(0);
        this.xkz = new ArrayList();
        this.syc = new AtomicInteger(0);
        this.dy = new AtomicInteger(0);
        this.pmi = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        this.htf = 1;
        this.thx = 2;
        this.wwx = 3;
        this.lud = priorityBlockingQueue;
        this.ycx = new com.bytedance.sdk.component.lt.ycx.ycx.zb();
        if (com.bytedance.sdk.component.lt.ycx.zb.zb()) {
            return;
        }
        long jOk = ul.lt().syc().ok();
        if (jOk > 0) {
            this.pmi = jOk;
        }
    }

    private boolean dj(int i2) {
        if (i2 < 4 || this.ok.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.lt.ycx.zb.dj djVar = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
        return (djVar.zb || djVar.sya) ? false : true;
    }

    private boolean fby() {
        if (com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.zb) {
            return this.lt == 4 || this.lt == 7 || this.lt == 6 || this.lt == 5 || this.lt == 2;
        }
        return false;
    }

    private void jc() {
        if (this.ry.hasMessages(11)) {
            jw();
        } else {
            lud(1);
        }
        com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx ycxVar = com.bytedance.sdk.component.lt.ycx.zb.dj.dj;
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.zb(), 1);
        if (this.lt != 2) {
            return;
        }
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.ul(), 1);
        synchronized (this.sya) {
            try {
                try {
                    long jNanoTime = System.nanoTime();
                    this.sya.wait(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    com.bytedance.sdk.component.lt.ycx.zb.dj djVar = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
                    if (!djVar.zb) {
                        boolean z = djVar.sya;
                    }
                    if (jNanoTime2 < 5000000000L && 5000000000L - jNanoTime2 >= 50000000) {
                        if (!djVar.zb && !djVar.sya) {
                            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.yzp(), 1);
                            sya(2);
                            return;
                        }
                        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.ea(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.jc(), 1);
                } catch (InterruptedException e) {
                    e.getMessage();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void jw() {
        try {
            if (this.lud.size() == 0 && this.ry.hasMessages(11) && ycx()) {
                ycx(false);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void lt() {
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.wwx(), 1);
        ycx(false);
        com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.sya();
    }

    private void lud() {
        while (ycx()) {
            try {
                com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx ycxVar = com.bytedance.sdk.component.lt.ycx.zb.dj.dj;
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.fby(), 1);
                com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVarPoll = this.lud.poll(this.pmi, TimeUnit.MILLISECONDS);
                int size = this.lud.size();
                if (ycxVarPoll instanceof com.bytedance.sdk.component.lt.ycx.dj.zb) {
                    ycx(ycxVarPoll, size);
                } else if (ycxVarPoll == null) {
                    int iIncrementAndGet = this.jw.incrementAndGet();
                    com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.sz(), 1);
                    if (dj(iIncrementAndGet)) {
                        lt();
                        return;
                    } else if (iIncrementAndGet < 4) {
                        this.lt = 1;
                        zb((com.bytedance.sdk.component.lt.ycx.dj.ycx) null);
                    }
                } else {
                    ycx(ycxVarPoll);
                    zb(ycxVarPoll);
                }
            } catch (Throwable th) {
                th.getMessage();
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.dwi(), 1);
            }
        }
    }

    private void ul() {
        if (this.lud.size() >= 100) {
            for (int i2 = 0; i2 < 100; i2++) {
                com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVarPoll = this.lud.poll();
                if (!(ycxVarPoll instanceof com.bytedance.sdk.component.lt.ycx.dj.zb) && ycxVarPoll != null) {
                    ycx(ycxVarPoll);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008d A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd A[Catch: all -> 0x0040, DONT_GENERATE, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x0040, DONT_GENERATE, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    private void ycx(int i2, List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, long j) {
        com.bytedance.sdk.component.lt.ycx.zb.dj djVar;
        synchronized (this.sya) {
            if (list != null) {
                try {
                    if (this.ry != null) {
                        com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(i2, list, j);
                        this.ycx.ycx(i2, list);
                        ul.lt().syc();
                        if (i2 == -2) {
                            com.bytedance.sdk.component.lt.ycx.zb.dj djVar2 = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
                            djVar2.zb = false;
                            djVar2.sya = true;
                            if (this.ry.hasMessages(3)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.fby < 15000) {
                                return;
                            }
                            this.fby = System.currentTimeMillis();
                            if (this.ry.hasMessages(2)) {
                                this.ry.removeMessages(2);
                            }
                            ycx(3, 15000L);
                        } else if (i2 == -1) {
                            djVar = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
                            if (djVar.zb || djVar.sya) {
                                djVar.zb = false;
                                djVar.sya = false;
                                if (this.ry.hasMessages(2)) {
                                    this.ry.removeMessages(2);
                                }
                                if (this.ry.hasMessages(3)) {
                                    this.ry.removeMessages(3);
                                }
                                this.fby = 0L;
                                this.ul = 0L;
                                this.syc.set(0);
                                this.dy.set(0);
                                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.oby(), 1);
                                sya(2);
                            }
                        } else if (i2 == 0) {
                            com.bytedance.sdk.component.lt.ycx.zb.dj djVar3 = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
                            djVar3.zb = false;
                            djVar3.sya = true;
                            if (this.ry.hasMessages(3)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.fby < 15000) {
                                return;
                            }
                            this.fby = System.currentTimeMillis();
                            if (this.ry.hasMessages(2)) {
                                this.ry.removeMessages(2);
                            }
                            ycx(3, 15000L);
                        } else if (i2 == 200) {
                            djVar = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
                            if (djVar.zb) {
                                djVar.zb = false;
                                djVar.sya = false;
                                if (this.ry.hasMessages(2)) {
                                    this.ry.removeMessages(2);
                                }
                                if (this.ry.hasMessages(3)) {
                                    this.ry.removeMessages(3);
                                }
                                this.fby = 0L;
                                this.ul = 0L;
                                this.syc.set(0);
                                this.dy.set(0);
                                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.oby(), 1);
                                sya(2);
                            } else {
                                djVar.zb = false;
                                djVar.sya = false;
                                if (this.ry.hasMessages(2)) {
                                    this.ry.removeMessages(2);
                                }
                                if (this.ry.hasMessages(3)) {
                                    this.ry.removeMessages(3);
                                }
                                this.fby = 0L;
                                this.ul = 0L;
                                this.syc.set(0);
                                this.dy.set(0);
                                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.oby(), 1);
                                sya(2);
                            }
                        } else if (i2 == 509) {
                            com.bytedance.sdk.component.lt.ycx.zb.dj djVar4 = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
                            djVar4.zb = true;
                            djVar4.sya = false;
                            if (this.ry.hasMessages(2)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.ul < 30000) {
                                return;
                            }
                            this.ul = System.currentTimeMillis();
                            if (this.ry.hasMessages(3)) {
                                this.ry.removeMessages(3);
                            }
                            ycx(2, 30000L);
                        }
                        if (this.lt == 2) {
                            this.sya.notify();
                        }
                        this.lud.size();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void zb(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, final boolean z, final long j) {
        this.ok.incrementAndGet();
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.ur(), 1);
        try {
            HashMap map = new HashMap();
            Iterator<com.bytedance.sdk.component.lt.ycx.dj.ycx> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.lt.ycx.dj.ycx next = it.next();
                int iJw = next == null ? 0 : next.jw();
                if (map.get(Integer.valueOf(iJw)) == null) {
                    map.put(Integer.valueOf(iJw), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(iJw))).add(next);
            }
            for (Integer num : map.keySet()) {
                if (num.intValue() == 0 || ul.lt().zb() == null || ul.lt().zb().get(num) == null) {
                    this.dj.ycx(list, new com.bytedance.sdk.component.lt.ycx.zb.zb() { // from class: com.bytedance.sdk.component.lt.ycx.zb.zb.sya.2
                        @Override // com.bytedance.sdk.component.lt.ycx.zb.zb
                        public void ycx(List<ycx> list2) {
                            try {
                                sya.this.ok.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    ycx ycxVar = list2.get(i2);
                                    if (ycxVar != null) {
                                        sya.this.ycx(z, ycxVar.ycx(), ycxVar.zb(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                } else {
                    ul.lt().zb().get(num).ycx(list, new com.bytedance.sdk.component.lt.ycx.zb.zb() { // from class: com.bytedance.sdk.component.lt.ycx.zb.zb.sya.3
                        @Override // com.bytedance.sdk.component.lt.ycx.zb.zb
                        public void ycx(List<ycx> list2) {
                            try {
                                sya.this.ok.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    ycx ycxVar = list2.get(i2);
                                    if (ycxVar != null) {
                                        sya.this.ycx(z, ycxVar.ycx(), ycxVar.zb(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            e.getMessage();
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.dwi(), 1);
            this.ok.decrementAndGet();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        try {
            if (i2 == 1) {
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.jw(), 1);
                zb();
                ycx(true);
                lud();
            } else {
                if (i2 != 2 && i2 != 3) {
                    if (i2 == 11) {
                        ArrayList arrayList = new ArrayList(this.xkz);
                        this.xkz.clear();
                        ycx((List<com.bytedance.sdk.component.lt.ycx.dj.ycx>) arrayList, false, "timeout_dispatch");
                        jc();
                    }
                    return true;
                }
                sya();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.ry = new Handler(getLooper(), this);
        com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.ycx(this.ry);
        this.ry.sendEmptyMessage(1);
    }

    public void sya(int i2) {
        try {
            boolean zYcx = ycx(i2, com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.zb);
            if (i2 != 6 && !zYcx) {
                return;
            }
            com.bytedance.sdk.component.lt.ycx.dj.zb zbVar = new com.bytedance.sdk.component.lt.ycx.dj.zb();
            zbVar.ycx(i2);
            this.lud.add(zbVar);
            lud(3);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void dj() {
        if (!isAlive()) {
            com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.dj();
        } else {
            if (ycx()) {
                return;
            }
            sya(6);
        }
    }

    private void sya() {
        dj();
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.ifb(), 1);
        sya(1);
    }

    private void lud(int i2) {
        if (!ycx()) {
            if (this.ry == null) {
                return;
            }
            com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx ycxVar = com.bytedance.sdk.component.lt.ycx.zb.dj.dj;
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.sya(), 1);
            if (this.ry.hasMessages(1)) {
                return;
            }
            if (i2 == 1) {
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.lt(), 1);
            } else if (i2 == 2) {
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.dj(), 1);
            } else if (i2 == 3) {
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar.lud(), 1);
            }
            this.ry.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.ycx(), 1);
    }

    public static void zb(int i2) {
        uh = i2;
    }

    private void zb() {
        long jDy = ul.lt().dy();
        if (jDy <= 0) {
            return;
        }
        this.ycx.ycx(Integer.MAX_VALUE, jDy);
    }

    private void zb(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar) {
        List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx;
        if (com.bytedance.sdk.component.lt.ycx.sya.ycx.zb() && ul.lt().ycx()) {
            return;
        }
        int i2 = 0;
        if (fby()) {
            com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(this.lt);
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.ok(), 1);
            if (this.lud.size() != 0) {
                return;
            }
            if (!this.ry.hasMessages(2)) {
                com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.zb = false;
                this.fby = 0L;
                this.ul = 0L;
                this.syc.set(0);
                this.dy.set(0);
            } else {
                ycx(false);
                return;
            }
        }
        do {
            boolean zYcx = ycx(this.lt, com.bytedance.sdk.component.lt.ycx.zb.dj.ycx.zb);
            com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(zYcx, this.lt, ycxVar);
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.ry(), 1);
            if (zYcx && (listYcx = this.ycx.ycx(this.lt, -1, null)) != null) {
                listYcx.size();
                ycx(listYcx);
            } else {
                jw();
            }
            i2++;
            if (!zYcx) {
                return;
            }
        } while (i2 <= 6);
    }

    private void zb(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
        this.xkz.addAll(list);
        this.xkz.size();
        lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc != null && ludVarSyc.ea() != null) {
            wie = ludVarSyc.ea().zb();
        }
        if (this.xkz.size() >= wie) {
            if (this.ry.hasMessages(11)) {
                this.ry.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.xkz);
            this.xkz.clear();
            ycx((List<com.bytedance.sdk.component.lt.ycx.dj.ycx>) arrayList, false, "max_size_dispatch");
            jc();
            return;
        }
        if (this.lud.size() == 0) {
            ycx(false);
            if (this.ry.hasMessages(11)) {
                this.ry.removeMessages(11);
            }
            if (this.ry.hasMessages(1)) {
                this.ry.removeMessages(1);
            }
            long jYcx = uh;
            if (ludVarSyc != null && ludVarSyc.ea() != null) {
                jYcx = ludVarSyc.ea().ycx();
            }
            this.ry.sendEmptyMessageDelayed(11, jYcx);
            return;
        }
        this.xkz.size();
    }

    public static void ycx(int i2) {
        wie = i2;
    }

    public void ycx(boolean z) {
        this.zb = z;
    }

    public boolean ycx() {
        return this.zb;
    }

    public boolean ycx(int i2, boolean z) {
        lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc == null || !ludVarSyc.ycx(ul.lt().lud())) {
            return false;
        }
        return this.ycx.ycx(i2, z);
    }

    public void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, boolean z) {
        if (ycxVar == null) {
            return;
        }
        ycxVar.dj();
        if (z) {
            if (this.ry != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ycxVar);
                ycx((List<com.bytedance.sdk.component.lt.ycx.dj.ycx>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            return;
        }
        this.lud.add(ycxVar);
        lud(2);
    }

    private void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, int i2) {
        this.jw.set(0);
        if (i2 == 0) {
            this.lt = ((com.bytedance.sdk.component.lt.ycx.dj.zb) ycxVar).jc();
            if (this.lt != 6) {
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.dc(), 1);
                zb(ycxVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.lt.ycx.dj.zb zbVar = (com.bytedance.sdk.component.lt.ycx.dj.zb) ycxVar;
        if (zbVar.jc() == 1) {
            this.lt = 1;
            zb(ycxVar);
        } else if (zbVar.jc() == 2) {
            ul();
            this.lt = 2;
            zb(ycxVar);
        }
    }

    private void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar) {
        this.jw.set(0);
        com.bytedance.sdk.component.lt.ycx.zb.dj djVar = com.bytedance.sdk.component.lt.ycx.zb.dj.ycx;
        if (djVar.zb) {
            this.lt = 5;
        } else if (djVar.sya) {
            this.lt = 7;
        } else {
            this.lt = 4;
        }
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.mp(), 1);
        this.ycx.ycx(ycxVar, this.lt);
        com.bytedance.sdk.component.lt.ycx.sya.ycx.ul(ycxVar);
    }

    private void ycx(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, String str) {
        ycx(str);
        ycx(list, false, str);
        jc();
    }

    private void ycx(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(list, this.lud.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.lt.ycx.sya.ycx.sya()) {
                com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar = list.get(0);
                if (ycxVar != null) {
                    if (ycxVar.lud() == 1) {
                        ycx(list, "highPriority");
                        return;
                    }
                    if (ycxVar.dj() == 0 && ycxVar.lud() == 2) {
                        if (ycxVar.zb() == 3) {
                            ycx(list, "version_v3");
                            return;
                        } else {
                            zb(list);
                            return;
                        }
                    }
                    if (ycxVar.dj() == 1) {
                        ycx(list, "stats");
                        return;
                    } else if (ycxVar.dj() == 3) {
                        ycx(list, "adType_v3");
                        return;
                    } else {
                        if (ycxVar.dj() == 2) {
                            ycx(list, "other");
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            ycx(list, "batchRead");
            return;
        }
        jw();
    }

    private void ycx(String str) {
        if (this.ry.hasMessages(11)) {
            this.ry.removeMessages(11);
        }
        if (this.xkz.size() != 0) {
            ArrayList arrayList = new ArrayList(this.xkz);
            this.xkz.clear();
            ycx((List<com.bytedance.sdk.component.lt.ycx.dj.ycx>) arrayList, false, "before_".concat(String.valueOf(str)));
            jc();
            arrayList.size();
        }
    }

    private void ycx(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, boolean z, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(list, this.lt, str);
        com.bytedance.sdk.component.lt.ycx.zb.sya syaVarUl = ul.lt().ul();
        this.dj = syaVarUl;
        if (syaVarUl != null) {
            zb(list, z, jCurrentTimeMillis);
        } else {
            ycx(list, z, jCurrentTimeMillis);
        }
    }

    private void ycx(final List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, final boolean z, final long j) {
        lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc != null) {
            Executor executorLud = ludVarSyc.lud();
            if (list.get(0).lud() == 1) {
                executorLud = ludVarSyc.dj();
            }
            if (executorLud == null) {
                return;
            }
            this.ok.incrementAndGet();
            executorLud.execute(new com.bytedance.sdk.component.lt.ycx.lud.lud("csj_log_upload") { // from class: com.bytedance.sdk.component.lt.ycx.zb.zb.sya.1
                @Override // java.lang.Runnable
                public void run() {
                    sya syaVar = sya.this;
                    syaVar.ycx((List<com.bytedance.sdk.component.lt.ycx.dj.ycx>) list, z, j, syaVar.lt);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, boolean z, long j, int i2) {
        sya syaVar;
        Throwable th;
        zb zbVarYcx;
        try {
            com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar = list.get(0);
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.ur(), 1);
            try {
                if (ycxVar.dj() == 0) {
                    zbVarYcx = ul.dj().ycx(list);
                    ycx(zbVarYcx, list);
                    if (zbVarYcx != null) {
                        com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(list, zbVarYcx.dj);
                    }
                } else {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<com.bytedance.sdk.component.lt.ycx.dj.ycx> it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next().lt());
                        }
                        jSONObject.put("stats_list", jSONArray);
                    } catch (Exception e) {
                        e.getMessage();
                    }
                    zbVarYcx = ul.dj().ycx(jSONObject);
                }
                zb zbVar = zbVarYcx;
                this.ok.decrementAndGet();
                syaVar = this;
                try {
                    syaVar.ycx(z, zbVar, list, j);
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    th.getMessage();
                    com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.dwi(), 1);
                    syaVar.ok.decrementAndGet();
                }
            } catch (Throwable th3) {
                th = th3;
                syaVar = this;
                th.getMessage();
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.dwi(), 1);
                syaVar.ok.decrementAndGet();
            }
        } catch (Throwable th4) {
            th = th4;
            syaVar = this;
        }
    }

    private void ycx(zb zbVar, List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
        if (zbVar == null || !zbVar.ycx) {
            return;
        }
        List<Object> listYcx = com.bytedance.sdk.component.lt.ycx.zb.ycx();
        if (list == null || listYcx == null || listYcx.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar : list) {
            if (ycxVar.lud() == 1) {
                com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(ycxVar);
                com.bytedance.sdk.component.lt.ycx.sya.ycx.lud(ycxVar);
                Iterator<Object> it = listYcx.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z, zb zbVar, List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, long j) {
        if (z || zbVar == null) {
            return;
        }
        int i2 = zbVar.zb;
        int i3 = -2;
        if (zbVar.lud) {
            i2 = -1;
        } else if (i2 < 0) {
            i2 = -2;
        }
        if (i2 == 510 || i2 == 511) {
            i2 = -2;
        }
        if (zbVar.ycx || ((i2 < 500 || i2 >= 509) && i2 <= 513 && i2 != 404)) {
            i3 = i2;
        }
        if (list != null) {
            list.size();
            this.ok.get();
        }
        ycx(i3, list, j);
    }

    public void ycx(int i2, long j) {
        if (this.ry == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        if (i2 == 2) {
            this.ry.sendMessageDelayed(messageObtain, ((long) (((this.syc.incrementAndGet() - 1) % 4) + 1)) * j);
        } else if (i2 == 3) {
            this.ry.sendMessageDelayed(messageObtain, ((long) (((this.dy.incrementAndGet() - 1) % 4) + 1)) * j);
        }
    }
}
