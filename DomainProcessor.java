package com.aliyun.dns;

import android.text.TextUtils;
import com.aliyun.utils.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class DomainProcessor {
    private static final String TAG;
    private static DomainProcessor sInstance;

    static {
        f.f();
        TAG = "DomainProcessor";
        sInstance = null;
    }

    private DomainProcessor() {
    }

    public static DomainProcessor getInstance() {
        if (sInstance == null) {
            synchronized (DomainProcessor.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DomainProcessor();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    private static native void nAddEnhancedHttpDnsDomain(String str);

    private static native void nAddPreResolveDomain(String str);

    @Deprecated
    public void addEnhancedHttpDnsDomain(String str) {
        if (f.b() && !TextUtils.isEmpty(str)) {
            nAddEnhancedHttpDnsDomain(str);
        }
    }

    public void addPreResolveDomain(String str) {
        if (f.b() && !TextUtils.isEmpty(str)) {
            nAddPreResolveDomain(str);
        }
    }

    public static void loadClass() {
    }
}
