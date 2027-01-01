package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface TJSetUserIDListener {
    @Deprecated
    default void onSetUserIDFailure(String str) {
    }

    default void onSetUserIDSuccess() {
    }

    default void onSetUserIDFailure(int i2, String str) {
    }
}
