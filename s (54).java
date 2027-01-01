package com.mbridge.msdk.tracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.yz0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
class s {
    private final c a;
    private final int b;
    private final int c;
    private final int d;
    private final k e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f1554i;
    private HandlerThread j;
    private final AtomicInteger f = new AtomicInteger(0);
    private final AtomicInteger g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f1553h = new Object();
    private boolean k = true;
    private long l = 0;
    private volatile boolean m = false;
    private volatile boolean n = false;

    public s(k kVar) {
        this.a = kVar.e();
        this.b = kVar.j();
        this.c = kVar.m();
        this.d = kVar.k();
        this.e = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<i> list, String str) {
        if (y.b((List<?>) list)) {
            return;
        }
        int i2 = 0;
        for (i iVar : list) {
            if (!y.b(iVar)) {
                boolean z = !iVar.l() && iVar.h() >= this.d;
                boolean z2 = !iVar.m() && iVar.g() < System.currentTimeMillis();
                if (z || z2) {
                    iVar.b(-1);
                } else {
                    iVar.a(iVar.h() + 1);
                    iVar.b(3);
                    iVar.a(str);
                    i2++;
                }
            }
        }
        this.a.a(list);
        this.g.addAndGet(i2);
    }

    private List<i> c() {
        return this.a.a(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        return this.f.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        List<i> listC = c();
        if (y.b((List<?>) listC)) {
            if (com.mbridge.msdk.tracker.a.a) {
                this.e.w();
                return;
            }
            return;
        }
        a(listC);
        this.g.addAndGet(-listC.size());
        boolean zA = false;
        if (com.mbridge.msdk.tracker.a.a) {
            this.e.w();
            this.g.addAndGet(0);
            this.a.b();
        }
        try {
            zA = this.e.a();
        } catch (IllegalStateException e) {
            if (com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", this.e.w() + " report environment check failed ", e);
            }
        }
        if (!zA) {
            if (com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", this.e.w() + " report 失败，请检查 TrackConfig 配置是否正确");
                return;
            }
            return;
        }
        o oVarN = this.e.n();
        oVarN.a(new a(this.f1554i, this));
        Map<String, String> map = new HashMap<>();
        try {
            map = this.e.g().a(this.e.v(), listC, this.e.p());
        } catch (Exception e2) {
            if (com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", this.e.w() + " report decorate request params failed ", e2);
            }
        }
        oVarN.b(new t(listC), map, y.a(listC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f.set(0);
    }

    private void m() {
        this.a.c();
    }

    public void b() {
        this.f1554i.removeMessages(1);
        Handler handler = this.f1554i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public void e() {
        this.g.incrementAndGet();
    }

    public boolean f() {
        return this.g.addAndGet(0) >= this.b;
    }

    public void j() {
        this.k = true;
        this.f1554i.removeMessages(1);
        this.f1554i.removeMessages(5);
        this.j.quitSafely();
    }

    public void k() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        this.j = handlerThread;
        handlerThread.start();
        b bVar = new b(this.j.getLooper(), this);
        this.f1554i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Handler handler = this.f1554i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.c);
        this.k = false;
    }

    public void l() {
        synchronized (this.f1553h) {
            try {
                if (!this.m) {
                    this.m = true;
                    m();
                }
                if (!this.n) {
                    this.n = true;
                    this.g.addAndGet(this.a.b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean g() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<i> list) {
        if (y.b((List<?>) list)) {
            return;
        }
        this.a.c(list);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Handler {
        private final s a;

        public b(Looper looper, s sVar) {
            super(looper);
            this.a = sVar;
        }

        private synchronized void a() {
            try {
                this.a.h();
            } catch (Exception e) {
                if (com.mbridge.msdk.tracker.a.a) {
                    Log.e("TrackManager", this.a.e.w() + " report failed ", e);
                }
            }
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e) {
                if (com.mbridge.msdk.tracker.a.a) {
                    Log.e("TrackManager", this.a.e.w() + " removeMessages failed ", e);
                }
            }
            if (this.a.g()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), y.a(this.a.f.get(), this.a.l, this.a.c));
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.a) {
                    Log.e("TrackManager", this.a.e.w() + " sendMessageDelayed failed ", e2);
                }
            }
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i2 = message.what;
            if (i2 == 2 || i2 == 3) {
                b();
                if (com.mbridge.msdk.tracker.a.a) {
                    a("触发上报（report result）当前 Event 数量：");
                }
                a();
                return;
            }
            if (i2 == 5) {
                if (com.mbridge.msdk.tracker.a.a) {
                    a("触发删除 当前 Event 数量：");
                }
                this.a.a();
                sendMessageDelayed(Message.obtain(this, 5), 120000L);
                return;
            }
            if (i2 != 6) {
                if (i2 != 7) {
                    b();
                    if (com.mbridge.msdk.tracker.a.a) {
                        a("触发上报（timer）当前 Event 数量：");
                    }
                    a();
                    return;
                }
                this.a.l();
                b();
                if (com.mbridge.msdk.tracker.a.a) {
                    a("触发上报（flush）当前 Event 数量：");
                }
                a();
                return;
            }
            Object obj = message.obj;
            e eVar = obj instanceof e ? (e) obj : null;
            if (com.mbridge.msdk.tracker.a.a && !y.b(eVar)) {
                a(yz0.h("收到 Event( ", eVar.g(), " )，当前 Event 数量："));
            }
            if (y.a(eVar) || this.a.f()) {
                b();
                if (com.mbridge.msdk.tracker.a.a) {
                    a("触发上报（notice check）当前 Event 数量：");
                }
                a();
            }
        }

        private void a(String str) {
            this.a.e.w();
            this.a.g.addAndGet(0);
            this.a.a.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a implements r {
        private final Handler a;
        private final s b;

        public a(Handler handler, s sVar) {
            this.a = handler;
            this.b = sVar;
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar, int i2, String str) {
            this.b.a(tVar.a(), str);
            this.b.l = System.currentTimeMillis();
            int iD = this.b.d();
            if (iD <= 10) {
                this.a.removeMessages(3);
                Handler handler = this.a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), ((long) iD) * 1000);
            }
            if (com.mbridge.msdk.tracker.a.a) {
                this.b.e.w();
                tVar.a().size();
                this.b.g.addAndGet(0);
                this.b.a.b();
            }
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar) {
            this.b.b(tVar.a());
            this.b.i();
            this.b.l = 0L;
            if (this.b.f()) {
                Handler handler = this.a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (com.mbridge.msdk.tracker.a.a) {
                this.b.e.w();
                tVar.a().size();
                this.b.g.addAndGet(0);
                this.b.a.b();
            }
        }
    }

    public void a(e eVar) {
        if (this.f1554i.hasMessages(6)) {
            return;
        }
        long jA = y.a(this.f.get(), this.l, this.c);
        long j = this.c;
        Handler handler = this.f1554i;
        if (jA > j) {
            handler.sendMessageDelayed(Message.obtain(handler, 6, eVar), (long) (jA * 0.1f));
        } else {
            handler.sendMessage(Message.obtain(handler, 6, eVar));
        }
    }

    private void a(List<i> list) {
        this.a.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (com.mbridge.msdk.tracker.a.a) {
            return;
        }
        this.a.a();
        if (com.mbridge.msdk.tracker.a.a) {
            this.e.w();
            this.g.addAndGet(0);
            this.a.b();
        }
    }
}
