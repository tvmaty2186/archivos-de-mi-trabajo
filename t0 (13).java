package com.facebook.internal;

import com.facebook.LoggingBehavior;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public static final com.facebook.g d = new com.facebook.g();
    public static final HashMap e = new HashMap();
    public final LoggingBehavior a;
    public final String b;
    public StringBuilder c;

    public t0(LoggingBehavior loggingBehavior) {
        loggingBehavior.getClass();
        this.a = loggingBehavior;
        com.facebook.appevents.g.o("Request", "tag");
        this.b = "FacebookSDK.Request";
        this.c = new StringBuilder();
    }

    public final void a() {
        com.facebook.j0.i(this.a);
    }
}
