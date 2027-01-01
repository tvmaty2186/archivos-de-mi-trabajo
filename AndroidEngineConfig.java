package io.ktor.client.engine.android;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import defpackage.cb;
import io.ktor.client.engine.HttpClientEngineConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/engine/android/AndroidEngineConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "<init>", "()V", "ktor-client-android"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidEngineConfig extends HttpClientEngineConfig {
    public final int a = DefaultOggSeeker.MATCH_BYTE_RANGE;
    public final int b = DefaultOggSeeker.MATCH_BYTE_RANGE;
    public final cb c = new cb(9);
    public final cb d = new cb(10);
}
