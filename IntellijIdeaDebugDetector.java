package io.ktor.util.debug;

import defpackage.uo4;
import java.lang.management.ManagementFactory;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/debug/IntellijIdeaDebugDetector;", "", "<init>", "()V", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntellijIdeaDebugDetector {
    public static final Lazy a;

    static {
        new IntellijIdeaDebugDetector();
        a = a.b(new uo4(2));
    }

    private IntellijIdeaDebugDetector() {
    }

    public static final boolean a() {
        try {
            return StringsKt.M(ManagementFactory.getRuntimeMXBean().getInputArguments().toString(), "jdwp", false);
        } catch (Throwable unused) {
            return false;
        }
    }
}
