package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private static volatile Handler zb;
    private static final Object ycx = new Object();
    private static final LinkedList<Runnable> sya = new LinkedList<>();
    private static Object dj = new Object();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends Handler {
        public ycx(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    sya.sya();
                } catch (OutOfMemoryError e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9ocgAapbMO3RcVWyCC1LU7rKaIMrmLvgUTTUYkD", "U+8jkQ+5RMKTWdZaiQ==", 150);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sya() {
        LinkedList linkedList;
        synchronized (dj) {
            try {
                synchronized (ycx) {
                    LinkedList<Runnable> linkedList2 = sya;
                    linkedList = (LinkedList) linkedList2.clone();
                    linkedList2.clear();
                    zb().removeMessages(1);
                }
                if (linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void ycx(Runnable runnable, boolean z) {
        try {
            Handler handlerZb = zb();
            synchronized (ycx) {
                try {
                    sya.add(runnable);
                    if (z) {
                        handlerZb.sendEmptyMessageDelayed(1, 100L);
                    } else {
                        handlerZb.sendEmptyMessage(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (OutOfMemoryError e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9ocgAapbMO3RcVW", "SvsogAY=", 74);
        }
    }

    private static Handler zb() {
        Handler handler;
        if (zb != null) {
            return zb;
        }
        synchronized (ycx) {
            try {
                if (zb == null) {
                    zb.ycx ycxVar = zb.ycx;
                    HandlerThread handlerThreadYcx = ycxVar != null ? ycxVar.ycx("queued-work-looper", -2) : null;
                    if (handlerThreadYcx == null) {
                        handlerThreadYcx = new HandlerThread("queued-work-looper", -2);
                        handlerThreadYcx.start();
                    }
                    zb = new ycx(handlerThreadYcx.getLooper());
                }
                handler = zb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }
}
