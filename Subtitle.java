package com.mbridge.msdk.playercommon.exoplayer2.text;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface Subtitle {
    List<Cue> getCues(long j);

    long getEventTime(int i2);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j);
}
