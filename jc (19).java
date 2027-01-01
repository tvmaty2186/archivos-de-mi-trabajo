package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.ry;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.jl5;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class jc implements lud {
    private boolean ea;
    private final ycx jc;
    private final String ul;
    private final ConcurrentHashMap<String, Object> sya = new ConcurrentHashMap<>();
    private final Object dj = new Object();
    private final Object lud = new Object();
    private final CountDownLatch lt = new CountDownLatch(1);
    private Properties fby = new Properties();
    private volatile boolean jw = false;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx();

        void zb();
    }

    public jc(ycx ycxVar) {
        String strYcx = ycx();
        this.ul = strYcx;
        this.jc = ycxVar;
        yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya(jl5.h("SetL_", strYcx)) { // from class: com.bytedance.sdk.openadsdk.core.settings.jc.1
            @Override // java.lang.Runnable
            public void run() {
                jc.this.ycx(false);
            }
        });
    }

    private void lt() {
        if (this.ea && pmi.ycx() != null) {
            ycx(true);
        }
        if (this.jw) {
            return;
        }
        try {
            SystemClock.elapsedRealtime();
            this.lt.await(yzp.lt() ? 4 : 8, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "WvksnBeQZsaET9NxgxKrLV8=", 91);
            htf.ycx("SdkSettings.Prop", "awaitLoadedLocked: ", e);
        }
    }

    @Nullable
    private File ul() {
        Context contextYcx = pmi.ycx();
        if (contextYcx != null) {
            return new File(contextYcx.getFilesDir(), this.ul);
        }
        return null;
    }

    public void dj() {
        File fileUl = ul();
        if (fileUl == null || !fileUl.exists()) {
            return;
        }
        fileUl.delete();
    }

    public void lud() {
        ycx ycxVar = this.jc;
        if (ycxVar != null) {
            ycxVar.zb();
        }
    }

    public boolean sya() {
        return this.jw;
    }

    public abstract String ycx();

    public void ycx(boolean z) {
        ycx ycxVar;
        synchronized (this.dj) {
            try {
                if (!this.jw || z) {
                    if (pmi.ycx() != null) {
                        this.ea = false;
                        File fileUl = ul();
                        if (fileUl != null && fileUl.exists()) {
                            Properties properties = new Properties();
                            FileInputStream fileInputStream = null;
                            try {
                                try {
                                    FileInputStream fileInputStream2 = new FileInputStream(fileUl);
                                    try {
                                        properties.load(fileInputStream2);
                                        properties.size();
                                        new StringBuilder("items from ").append(fileUl.getAbsolutePath());
                                        if (!properties.isEmpty()) {
                                            this.fby = properties;
                                            this.sya.clear();
                                        }
                                        ry.ycx(fileInputStream2);
                                    } catch (OutOfMemoryError e) {
                                        e = e;
                                        fileInputStream = fileInputStream2;
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SeshmgK4", 190);
                                        try {
                                            com.bytedance.sdk.component.utils.ul.sya(fileUl);
                                        } catch (Throwable th) {
                                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SeshmgK4", 193);
                                            htf.ycx("SdkSettings.Prop", "delete: ", th);
                                        }
                                        if (fileInputStream != null) {
                                            ry.ycx(fileInputStream);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileInputStream = fileInputStream2;
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SeshmgK4", 196);
                                        htf.ycx("SdkSettings.Prop", "reload: ", th);
                                        if (fileInputStream != null) {
                                            ry.ycx(fileInputStream);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    if (fileInputStream != null) {
                                        ry.ycx(fileInputStream);
                                    }
                                    this.dj.notifyAll();
                                    throw th3;
                                }
                            } catch (OutOfMemoryError e2) {
                                e = e2;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            this.dj.notifyAll();
                        }
                    } else {
                        this.ea = true;
                    }
                    boolean z2 = this.jw;
                    this.lt.countDown();
                    this.jw = true;
                    if (!z2 && (ycxVar = this.jc) != null) {
                        ycxVar.ycx();
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public lud.ycx zb() {
        return new zb();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class zb implements lud.ycx {
        private final Map<String, Object> zb = new HashMap();
        private final Object sya = new Object();

        public zb() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.ycx
        public void ycx() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.sya) {
                try {
                    properties.putAll(jc.this.fby);
                    boolean z = false;
                    for (Map.Entry<String, Object> entry : this.zb.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == this || value == null) {
                            if (properties.containsKey(key)) {
                                properties.remove(key);
                                z = true;
                            }
                        } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(value)) {
                            properties.put(key, String.valueOf(value));
                            z = true;
                        }
                    }
                    this.zb.clear();
                    if (z) {
                        jc.this.ycx(properties);
                        jc.this.fby = properties;
                        jc.this.sya.clear();
                        jc.this.ea = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.ycx
        public lud.ycx ycx(String str, String str2) {
            synchronized (this.sya) {
                this.zb.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.ycx
        public lud.ycx ycx(String str, int i2) {
            synchronized (this.sya) {
                this.zb.put(str, Integer.valueOf(i2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.ycx
        public lud.ycx ycx(String str, long j) {
            synchronized (this.sya) {
                this.zb.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.ycx
        public lud.ycx ycx(String str) {
            synchronized (this.sya) {
                this.zb.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.ycx
        public lud.ycx ycx(String str, float f) {
            synchronized (this.sya) {
                this.zb.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.lud.ycx
        public lud.ycx ycx(String str, boolean z) {
            synchronized (this.sya) {
                this.zb.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    public String ycx(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        lt();
        return this.fby.getProperty(str, str2);
    }

    public int ycx(String str, int i2) {
        if (str != null && !str.isEmpty()) {
            lt();
            try {
                return Integer.parseInt(this.fby.getProperty(str, String.valueOf(i2)));
            } catch (NumberFormatException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5vA2o", 108);
                htf.ycx("SdkSettings.Prop", "", e);
            }
        }
        return i2;
    }

    public long ycx(String str, long j) {
        if (str != null && !str.isEmpty()) {
            lt();
            try {
                return Long.parseLong(this.fby.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5uQyybg==", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
                htf.ycx("SdkSettings.Prop", "", e);
            }
        }
        return j;
    }

    public float ycx(String str, float f) {
        if (str != null && !str.isEmpty()) {
            lt();
            try {
                return Float.parseFloat(this.fby.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5sw+zaNM=", 142);
                htf.ycx("SdkSettings.Prop", "", e);
            }
        }
        return f;
    }

    public boolean ycx(String str, boolean z) {
        if (str != null && !str.isEmpty()) {
            lt();
            try {
                return Boolean.parseBoolean(this.fby.getProperty(str, String.valueOf(z)));
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5twyzZcKBRA==", 159);
                htf.ycx("SdkSettings.Prop", "", e);
            }
        }
        return z;
    }

    public <T> T ycx(String str, T t, lud.zb<T> zbVar) {
        T tZb;
        if (str != null && !str.isEmpty()) {
            T t2 = (T) this.sya.get(str);
            if (t2 != null) {
                return t2;
            }
            lt();
            String property = this.fby.getProperty(str, null);
            if (property != null && zbVar != null && (tZb = zbVar.zb(property)) != null) {
                this.sya.put(str, tZb);
                return tZb;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(Properties properties) {
        synchronized (this.lud) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(ul());
                    try {
                        properties.store(fileOutputStream2, (String) null);
                        ry.ycx(fileOutputStream2);
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SO87kDezRciDS9s=", 277);
                        htf.ycx("SdkSettings.Prop", "saveToLocal: ", e);
                        if (fileOutputStream != null) {
                            ry.ycx(fileOutputStream);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            ry.ycx(fileOutputStream);
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }
}
