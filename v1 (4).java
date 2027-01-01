package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v1 {
    public static final v1 c = new v1();
    public final h0 a = new h0();
    public Context b;

    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(Long l) {
        try {
            HashMap map = new HashMap();
            map.put("placement_request_content_retry_timeout", l);
            map.put("placement_request_content_retry_backoff", Arrays.asList(0L, 500L, 10000L, Double.valueOf(2.0d)));
            this.a.a(map);
            StringWriter stringWriter = new StringWriter();
            z zVar = new z(stringWriter);
            try {
                zVar.a(l);
                try {
                    zVar.a.flush();
                    this.b.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).edit().putString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, stringWriter.toString()).apply();
                } catch (IOException e) {
                    if (Error.class.isInstance(e)) {
                        try {
                            throw ((Throwable) Error.class.cast(e));
                        } catch (Throwable th) {
                            th.printStackTrace();
                            if (RuntimeException.class.isInstance(e)) {
                                throw ((Throwable) RuntimeException.class.cast(e));
                            }
                            throw new RuntimeException(e);
                        }
                    }
                    if (RuntimeException.class.isInstance(e)) {
                        try {
                            throw ((Throwable) RuntimeException.class.cast(e));
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            throw new RuntimeException(e);
                        }
                    }
                    throw new RuntimeException(e);
                }
            } catch (IOException e2) {
                if (Error.class.isInstance(e2)) {
                    try {
                        throw ((Throwable) Error.class.cast(e2));
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        if (RuntimeException.class.isInstance(e2)) {
                            throw ((Throwable) RuntimeException.class.cast(e2));
                        }
                        throw new RuntimeException(e2);
                    }
                }
                if (RuntimeException.class.isInstance(e2)) {
                    try {
                        throw ((Throwable) RuntimeException.class.cast(e2));
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                        throw new RuntimeException(e2);
                    }
                }
                throw new RuntimeException(e2);
            }
        } catch (Exception unused) {
        }
    }

    public final synchronized void a() {
        try {
            Context context = TapjoyConnectCore.getInstance().getContext();
            this.b = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
            String string = this.b.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).getString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, null);
            if (string != null) {
                try {
                    if (s.a == null) {
                        s.a = v.n;
                    }
                    v vVar = new v(new StringReader(string));
                    try {
                        LinkedHashMap linkedHashMapA = vVar.a();
                        vVar.close();
                        this.a.a(linkedHashMapA);
                    } catch (Throwable th) {
                        vVar.close();
                        throw th;
                    }
                } catch (Exception unused) {
                    sharedPreferences.edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
