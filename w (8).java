package io.adjoe.johttp;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import io.adjoe.utils.TimeKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w extends Lambda implements Function1 {
    public static final w a = new w();

    public w() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return TimeKt.millis((long) (((Random.Default.nextDouble() * 0.4d) + 0.8d) * Math.min(250 << (((Number) obj).intValue() - 1), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS)));
    }
}
