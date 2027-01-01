package io.adjoe.foundation;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.joshi.Joshi;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.adjoe.foundation.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3047u0 {
    public static final Time g = TimeKt.hours(1);
    public final Joshi a;
    public final A0 b;
    public final C0 c;
    public final JoExecutorScope d;
    public final SDKLoggingRemoteConfigProvider e;
    public Time f;

    public C3047u0(Joshi joshi, A0 a0, C0 c0, JoExecutorScope joExecutorScope, SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider) {
        joshi.getClass();
        a0.getClass();
        c0.getClass();
        joExecutorScope.getClass();
        sDKLoggingRemoteConfigProvider.getClass();
        this.a = joshi;
        this.b = a0;
        this.c = c0;
        this.d = joExecutorScope;
        this.e = sDKLoggingRemoteConfigProvider;
    }

    public final void a() {
        this.f = null;
        ArrayList arrayListB = this.b.b();
        int size = arrayListB.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListB.get(i2);
            i2++;
            String str = (String) obj;
            C0 c0 = this.c;
            synchronized (c0) {
                try {
                    str.getClass();
                    String str2 = (String) c0.f.get(str);
                    if (str2 != null && str2.length() > 0) {
                        c0.a();
                    }
                    File file = new File(c0.a.getFilesDir(), str);
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
