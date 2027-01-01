package io.adjoe.core.net;

import android.os.Build;
import defpackage.do3;
import io.adjoe.logger.LogTag;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class he {
    public final String a = do3.d();
    public final long b;

    public he(long j) {
        this.b = j;
    }

    public final void a(cf cfVar) {
        String string;
        cfVar.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        if (System.currentTimeMillis() >= this.b) {
            return;
        }
        synchronized (ie.a) {
            try {
                cfVar.getClass();
                long j = cfVar.a.get("semto_bf", 0L);
                String str = cfVar.a.get("sem_bf", "");
                if (str == null || (string = str.toString()) == null) {
                    string = "";
                }
                if (j < System.currentTimeMillis() || Intrinsics.b(this.a, string) || string.length() == 0) {
                    cfVar.a("semto_bf", 0L);
                    cfVar.a("sem_bf", "");
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        return "AdjoeSem{semUUID='" + this.a + "', semKey='bf', expiryTime=" + io.adjoe.sdk.internal.o.a(this.b) + '}';
    }
}
