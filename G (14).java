package io.adjoe.foundation;

import io.adjoe.johttp.JoHttp;
import io.adjoe.logger.JoeLogger;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class G {
    public final JoHttp a;
    public final JoeLogger b;
    public final Lazy c;

    public G(JoHttp joHttp, JoeLogger joeLogger) {
        joHttp.getClass();
        this.a = joHttp;
        this.b = joeLogger;
        this.c = kotlin.a.b(new C3048v(this));
    }
}
