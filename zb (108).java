package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.v10;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    private static ArrayMap<String, File> ok = null;
    private static ArrayMap<File, zb> ry = null;
    protected static ycx ycx = null;
    private static boolean zb = false;
    private final Object dj;
    private final File ea;
    private long fby;
    private final File jc;
    private long jw;
    private volatile boolean lt;
    private Properties lud;
    private final Object sya;
    private int ul;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        HandlerThread ycx(String str, int i2);

        ExecutorService ycx();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0078zb {
        volatile boolean dj;
        boolean lud;
        final CountDownLatch sya;
        final long ycx;
        final Properties zb;

        private C0078zb(long j, Properties properties) {
            this.sya = new CountDownLatch(1);
            this.dj = false;
            this.lud = false;
            this.ycx = j;
            this.zb = properties;
        }

        public void ycx(boolean z, boolean z2) {
            this.lud = z;
            this.dj = z2;
            this.sya.countDown();
        }
    }

    private zb(File file) {
        Object obj = new Object();
        this.sya = obj;
        this.dj = new Object();
        this.lud = new Properties();
        this.lt = false;
        this.ul = 0;
        this.jc = file;
        this.ea = ycx(file);
        synchronized (obj) {
            this.lt = false;
        }
        ycx ycxVar = ycx;
        if (ycxVar == null || ycxVar.ycx() == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.zb.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    zb.this.ycx();
                }
            }.start();
        } else {
            ycx.ycx().execute(new Runnable() { // from class: com.bytedance.sdk.component.zb.2
                @Override // java.lang.Runnable
                public void run() {
                    zb.this.ycx();
                }
            });
        }
    }

    private void dj() {
        while (!this.lt) {
            try {
                this.sya.wait();
            } catch (InterruptedException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "WvksnBeQZsaET9NxgxKrLV8=", 196);
            }
        }
    }

    public static /* synthetic */ int jw(zb zbVar) {
        int i2 = zbVar.ul;
        zbVar.ul = i2 - 1;
        return i2;
    }

    public static /* synthetic */ long lt(zb zbVar) {
        long j = zbVar.fby;
        zbVar.fby = 1 + j;
        return j;
    }

    public static /* synthetic */ int lud(zb zbVar) {
        int i2 = zbVar.ul;
        zbVar.ul = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void zb(C0078zb c0078zb, boolean z) {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e;
        String str;
        String str2;
        String str3;
        boolean z2;
        if (zb) {
            System.currentTimeMillis();
        }
        boolean zExists = this.jc.exists();
        if (zb) {
            System.currentTimeMillis();
        }
        if (zExists) {
            if (this.jw >= c0078zb.ycx) {
                z2 = false;
            } else if (z) {
                z2 = true;
            } else {
                synchronized (this.sya) {
                    z2 = this.fby == c0078zb.ycx;
                }
            }
            if (!z2) {
                c0078zb.ycx(false, true);
                return;
            }
            boolean zExists2 = this.ea.exists();
            if (zb) {
                System.currentTimeMillis();
            }
            File file = this.jc;
            if (zExists2) {
                file.delete();
            } else if (!file.renameTo(this.ea)) {
                Log.e("TTPropHelper", "Couldn't rename file " + this.jc + " to backup file " + this.ea);
                c0078zb.ycx(false, false);
                return;
            }
        }
        try {
            synchronized (this.dj) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(this.jc);
                        try {
                            if (zb) {
                                System.currentTimeMillis();
                            }
                            c0078zb.zb.store(fileOutputStream, (String) null);
                            if (zb) {
                                Objects.toString(c0078zb.zb);
                                this.jc.getAbsolutePath();
                            }
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th = th2;
                                str = "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD";
                                str2 = "b9odhwysQcKMWtJP";
                                str3 = "TPwkgQaIZuGJRtI=";
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, str3, EventTypeExtended.EVENT_TYPE_EXTENDED_CLOSE_VALUE);
                                th.getMessage();
                            }
                        } catch (Exception e2) {
                            e = e2;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE);
                            Log.e("TTPropHelper", "saveToLocal: ", e);
                            c0078zb.ycx(false, false);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    str = "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD";
                                    str2 = "b9odhwysQcKMWtJP";
                                    str3 = "TPwkgQaIZuGJRtI=";
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str, str2, str3, EventTypeExtended.EVENT_TYPE_EXTENDED_CLOSE_VALUE);
                                    th.getMessage();
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        if (0 != 0) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th5) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th5, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", EventTypeExtended.EVENT_TYPE_EXTENDED_CLOSE_VALUE);
                                th5.getMessage();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    fileOutputStream = null;
                    e = e3;
                } catch (Throwable th6) {
                    th = th6;
                    if (0 != 0) {
                        fileOutputStream2.close();
                    }
                    throw th;
                }
            }
            if (zb) {
                System.currentTimeMillis();
            }
            this.ea.delete();
            if (zb) {
                System.currentTimeMillis();
            }
            this.jw = c0078zb.ycx;
            c0078zb.ycx(true, true);
        } catch (Throwable th7) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th7, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", 646);
            if (this.jc.exists() && !this.jc.delete()) {
                Log.e("TTPropHelper", "Couldn't clean up partially-written file " + this.jc);
            }
            c0078zb.ycx(false, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5 A[Catch: all -> 0x00a8, TryCatch #2 {all -> 0x00a8, blocks: (B:47:0x009f, B:49:0x00a5, B:52:0x00aa, B:53:0x00b2), top: B:63:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:63:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void ycx() {
        FileInputStream fileInputStream;
        Throwable th;
        synchronized (this.sya) {
            try {
                if (this.lt) {
                    return;
                }
                if (this.ea.exists()) {
                    this.jc.delete();
                    this.ea.renameTo(this.jc);
                }
                if (zb) {
                    this.jc.getAbsolutePath();
                    this.jc.exists();
                }
                Properties properties = null;
                if (this.jc.exists()) {
                    Properties properties2 = new Properties();
                    try {
                        fileInputStream = new FileInputStream(this.jc);
                        try {
                            properties2.load(fileInputStream);
                            if (zb) {
                                properties2.size();
                                this.jc.getAbsolutePath();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "V+EskSWuZsqkQ8RW", 171);
                                Log.e("TTPropHelper", "reload: ", th);
                                if (fileInputStream != null) {
                                }
                                properties = properties2;
                                synchronized (this.sya) {
                                    if (properties != null) {
                                        try {
                                            if (!properties.isEmpty()) {
                                                this.lud = properties;
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    this.lt = true;
                                    this.sya.notifyAll();
                                }
                            } catch (Throwable th4) {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th5) {
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th5, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "V+EskSWuZsqkQ8RW", 177);
                                        th5.getMessage();
                                    }
                                }
                                throw th4;
                            }
                        }
                    } catch (Throwable th6) {
                        fileInputStream = null;
                        th = th6;
                    }
                    try {
                        fileInputStream.close();
                    } catch (Throwable th7) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th7, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "V+EskSWuZsqkQ8RW", 177);
                        th7.getMessage();
                    }
                    properties = properties2;
                }
                synchronized (this.sya) {
                    if (properties != null) {
                        if (!properties.isEmpty()) {
                            this.lud = properties;
                        }
                    }
                    this.lt = true;
                    this.sya.notifyAll();
                }
            } catch (Throwable th8) {
                throw th8;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class sya implements SharedPreferences.Editor {
        private final Object zb = new Object();
        private final Map<String, Object> sya = new HashMap();
        private boolean dj = false;

        public sya() {
        }

        private C0078zb zb() {
            Properties properties;
            long j;
            Object obj;
            boolean z;
            synchronized (zb.this.sya) {
                try {
                    if (zb.this.ul > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(zb.this.lud);
                        zb.this.lud = properties2;
                    }
                    properties = zb.this.lud;
                    zb.lud(zb.this);
                    synchronized (this.zb) {
                        try {
                            boolean z2 = false;
                            if (this.dj) {
                                if (properties.isEmpty()) {
                                    z = false;
                                } else {
                                    properties.clear();
                                    z = true;
                                }
                                this.dj = false;
                                z2 = z;
                            }
                            for (Map.Entry<String, Object> entry : this.sya.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value == this || value == null) {
                                    if (properties.containsKey(key)) {
                                        properties.remove(key);
                                        z2 = true;
                                    }
                                } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z2 = true;
                                }
                            }
                            this.sya.clear();
                            if (z2) {
                                zb.lt(zb.this);
                            }
                            j = zb.this.fby;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return new C0078zb(j, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            zb.this.ycx(zb(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            if (zb.zb) {
                System.currentTimeMillis();
            }
            C0078zb c0078zbZb = zb();
            zb.this.ycx(c0078zbZb, true);
            try {
                try {
                    c0078zbZb.sya.await();
                    if (zb.zb) {
                        zb.this.jc.getName();
                        System.currentTimeMillis();
                    }
                    return c0078zbZb.dj;
                } catch (InterruptedException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJPyCGyJ0vLKZwXs3s=", "WOEgmAqo", TTAdConstant.DEEPLINK_UNAVAILABLE_CODE);
                    if (!zb.zb) {
                        return false;
                    }
                    zb.this.jc.getName();
                    long j = c0078zbZb.ycx;
                    System.currentTimeMillis();
                    return false;
                }
            } catch (Throwable th) {
                if (zb.zb) {
                    zb.this.jc.getName();
                    long j2 = c0078zbZb.ycx;
                    System.currentTimeMillis();
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return ycx(str, (Set<String>) set);
        }

        public sya ycx(String str, Set<String> set) {
            synchronized (this.zb) {
                this.sya.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya putInt(String str, int i2) {
            synchronized (this.zb) {
                this.sya.put(str, Integer.valueOf(i2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya putLong(String str, long j) {
            synchronized (this.zb) {
                this.sya.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya putFloat(String str, float f) {
            synchronized (this.zb) {
                this.sya.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya putString(String str, String str2) {
            synchronized (this.zb) {
                this.sya.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya putBoolean(String str, boolean z) {
            synchronized (this.zb) {
                this.sya.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya remove(String str) {
            synchronized (this.zb) {
                this.sya.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public sya clear() {
            synchronized (this.zb) {
                this.dj = true;
            }
            return this;
        }
    }

    public static void ycx(@NotNull ycx ycxVar) {
        ycx = ycxVar;
    }

    public static zb ycx(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (zb.class) {
            try {
                if (ok == null) {
                    ok = new ArrayMap<>();
                }
                File file = ok.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    ok.put(str, file);
                }
                if (ry == null) {
                    ry = new ArrayMap<>();
                }
                zb zbVar = ry.get(file);
                if (zbVar != null) {
                    return zbVar;
                }
                zb zbVar2 = new zb(file);
                ry.put(file, zbVar2);
                return zbVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static File ycx(File file) {
        return new File(v10.e(file, new StringBuilder(), ".bak"));
    }

    public String ycx(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.sya) {
            dj();
            property = this.lud.getProperty(str, str2);
        }
        return property;
    }

    public int ycx(String str, int i2) {
        int i3;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.sya) {
                try {
                    try {
                        dj();
                        i3 = Integer.parseInt(this.lud.getProperty(str, String.valueOf(i2)));
                    } catch (NumberFormatException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "XOs5vA2o", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i3;
        }
        return i2;
    }

    public long ycx(String str, long j) {
        long j2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.sya) {
                try {
                    try {
                        dj();
                        j2 = Long.parseLong(this.lud.getProperty(str, String.valueOf(j)));
                    } catch (NumberFormatException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "XOs5uQyybg==", 236);
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j2;
        }
        return j;
    }

    public boolean ycx(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.sya) {
                try {
                    try {
                        dj();
                        z2 = Boolean.parseBoolean(this.lud.getProperty(str, String.valueOf(z)));
                    } catch (NumberFormatException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "XOs5twyzZcKBRA==", 267);
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final C0078zb c0078zb, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.zb.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (zb.this.dj) {
                    try {
                        zb.this.zb(c0078zb, z);
                    } catch (OutOfMemoryError e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJPyEI=", "Sfsj", 500);
                    }
                }
                synchronized (zb.this.sya) {
                    zb.jw(zb.this);
                }
            }
        };
        if (z) {
            synchronized (this.sya) {
                z2 = this.ul == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.sya.ycx(runnable, !z);
    }

    public sya zb() {
        return new sya();
    }
}
