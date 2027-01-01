package com.google.firebase.heartbeatinfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum HeartBeatInfo$HeartBeat {
    NONE(0),
    SDK(1),
    GLOBAL(2),
    COMBINED(3);

    private final int code;

    HeartBeatInfo$HeartBeat(int i2) {
        this.code = i2;
    }

    public int getCode() {
        return this.code;
    }
}
