package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements Application.ActivityLifecycleCallbacks {
    public static long sya = 0;
    public static boolean ycx = false;
    public static long zb;
    private final lud fby;
    private final lud jw;
    private volatile WeakReference<Activity> xkz;
    private final AtomicBoolean dj = new AtomicBoolean(false);
    private final RunnableC0145ycx lud = new RunnableC0145ycx();
    private final ul lt = new ul();
    private final lt ul = new lt();
    private int jc = 0;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.ycx>> ea = new CopyOnWriteArrayList<>();
    private HandlerThread ok = null;
    private Handler ry = null;
    private final LinkedList<Activity> syc = new LinkedList<>();
    private volatile CopyOnWriteArrayList<WeakReference<zb>> dy = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class dj extends lud {
        private dj() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.ycx.lud, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.utils.lud.ycx();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class fby implements Runnable {
        private boolean dj;
        private long sya;
        private long zb;

        public fby(long j, long j2, boolean z) {
            this.zb = j;
            this.sya = j2;
            this.dj = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.dj) {
                com.bytedance.sdk.openadsdk.dy.dj.ycx().ycx(this.zb / 1000, this.sya / 1000);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class lt implements Runnable {
        public lt() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler handlerZb = com.bytedance.sdk.openadsdk.core.syc.zb();
                Message messageObtain = Message.obtain(handlerZb, ycx.this.lud);
                messageObtain.what = 1001;
                handlerZb.sendMessageDelayed(messageObtain, 30000L);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class lud implements Runnable {
        private lud() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.dj.ycx.jc jcVarDfk = com.bytedance.sdk.openadsdk.core.settings.ea.zb().dfk();
            if (jcVarDfk == null || jcVarDfk.ycx() || !com.bytedance.sdk.component.utils.pmi.fby(com.bytedance.sdk.openadsdk.core.pmi.ycx())) {
                return;
            }
            com.bytedance.sdk.openadsdk.dj.ycx.zb.ycx(com.bytedance.sdk.openadsdk.core.ry.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya extends lud {
        private sya() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.ycx.lud, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.lt.zb.ycx().zb();
            com.bytedance.sdk.openadsdk.utils.lud.zb();
            com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ul implements Runnable {
        public ul() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.syc.zb().removeMessages(1001);
            com.bytedance.sdk.openadsdk.core.pmi.ycx();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class RunnableC0145ycx implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.ycx.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx();

        void zb();
    }

    public ycx() {
        this.fby = new sya();
        this.jw = new dj();
        sya();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.syc.addFirst(activity);
        com.bytedance.sdk.openadsdk.core.widget.lud.ycx(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        com.bytedance.sdk.openadsdk.core.widget.lud.zb(activity);
        if (this.ea != null && this.ea.size() > 0) {
            for (WeakReference<com.bytedance.sdk.component.adexpress.ycx> weakReference : this.ea) {
                if (weakReference != null && weakReference.get() != null) {
                    try {
                        weakReference.get().ycx(activity);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eu05nBW1fd6sQ9FYjwijJF7CJIYXuWfCkg==", "VOAMlhe1f86UU/NYnwWyJ0LrKQ==", 386);
                    }
                }
            }
        }
        if (this.xkz != null && this.xkz.get() == activity) {
            this.xkz = null;
        }
        this.syc.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i2 = this.jc - 1;
        this.jc = i2;
        if (i2 < 0) {
            this.jc = 0;
        }
        if (ApmHelper.isIsInit()) {
            ycx(this.ul);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        ycx(this.lt);
        if (!ycx) {
            zb = System.currentTimeMillis();
            ycx = true;
        }
        this.xkz = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        Window window;
        try {
            if (dc.zb() && (window = activity.getWindow()) != null) {
                final View decorView = window.getDecorView();
                if (!decorView.isAttachedToWindow()) {
                    decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ycx.1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(@NonNull View view) {
                            decorView.removeOnAttachStateChangeListener(this);
                            if (dc.lud(activity)) {
                                dc.ycx(true);
                            }
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(@NonNull View view) {
                            decorView.removeOnAttachStateChangeListener(this);
                        }
                    });
                } else if (dc.lud(activity)) {
                    dc.ycx(true);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eu05nBW1fd6sQ9FYjwijJF7CJIYXuWfCkg==", "VOAMlhe1f86UU+RJjQO0LV8=", Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.ActivityLifecycle", th);
        }
        this.jc++;
        if (this.dj.get()) {
            this.ry.removeCallbacks(this.jw);
            this.ry.removeCallbacks(this.fby);
            ycx(this.jw);
            if (this.dy != null) {
                for (WeakReference<zb> weakReference : this.dy) {
                    if (weakReference != null && weakReference.get() != null) {
                        weakReference.get().ycx();
                    }
                }
            }
        }
        this.dj.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.jc <= 0) {
            this.dj.set(true);
        }
        if (ycx()) {
            ycx = false;
            com.bytedance.sdk.openadsdk.core.syc.zb.set(false);
            sya = System.currentTimeMillis();
            this.ry.removeCallbacks(this.jw);
            this.ry.removeCallbacks(this.fby);
            ycx(this.fby);
            if (this.dy != null) {
                for (WeakReference<zb> weakReference : this.dy) {
                    if (weakReference != null && weakReference.get() != null) {
                        weakReference.get().zb();
                    }
                }
            }
        }
        ycx(new fby(zb, sya, ycx()));
    }

    public boolean sya(com.bytedance.sdk.component.adexpress.ycx ycxVar) {
        int i2 = 0;
        if (ycxVar == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<WeakReference<com.bytedance.sdk.component.adexpress.ycx>> it = this.ea.iterator();
        boolean z = false;
        while (it.hasNext()) {
            WeakReference<com.bytedance.sdk.component.adexpress.ycx> next = it.next();
            com.bytedance.sdk.component.adexpress.ycx ycxVar2 = next != null ? next.get() : null;
            if (ycxVar2 == null || ycxVar2 == ycxVar) {
                arrayList.add(next);
                if (ycxVar2 == ycxVar) {
                    z = true;
                }
            }
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.ea.remove((WeakReference) obj);
        }
        return z;
    }

    public boolean ycx(boolean z) {
        Window window;
        if (this.xkz != null) {
            try {
                Activity activity = this.xkz.get();
                if (activity != null && (window = activity.getWindow()) != null) {
                    return window.getDecorView().hasWindowFocus();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eu05nBW1fd6sQ9FYjwijJF7CJIYXuWfCkg==", "U+8+ogqybciXbNhemQI=", 424);
                return z;
            }
        }
        return z;
    }

    public boolean zb(zb zbVar) {
        int i2 = 0;
        if (zbVar == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<WeakReference<zb>> it = this.dy.iterator();
        boolean z = false;
        while (it.hasNext()) {
            WeakReference<zb> next = it.next();
            zb zbVar2 = next != null ? next.get() : null;
            if (zbVar2 == null || zbVar2 == zbVar) {
                arrayList.add(next);
                if (zbVar2 == zbVar) {
                    z = true;
                }
            }
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            Objects.toString(weakReference.get());
            zbVar.toString();
            this.dy.remove(weakReference);
        }
        this.dy.size();
        return z;
    }

    private void ycx(Runnable runnable) {
        if (!this.ok.isAlive()) {
            sya();
        }
        this.ry.postDelayed(runnable, 1000L);
    }

    public void ycx(zb zbVar) {
        this.dy.add(new WeakReference<>(zbVar));
        this.dy.size();
        Objects.toString(zbVar);
    }

    public void ycx(com.bytedance.sdk.component.adexpress.ycx ycxVar) {
        this.ea.add(new WeakReference<>(ycxVar));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public boolean ycx() {
        return this.dj.get();
    }

    private void sya() {
        this.ok = com.bytedance.sdk.component.utils.fby.ycx(RequestParameters.SUBRESOURCE_LIFECYCLE, 10);
        this.ry = new Handler(this.ok.getLooper());
    }

    public boolean zb(com.bytedance.sdk.component.adexpress.ycx ycxVar) {
        return this.ea.remove(new WeakReference(ycxVar));
    }

    public Activity zb() {
        if (this.syc.isEmpty()) {
            return null;
        }
        return this.syc.getFirst();
    }
}
