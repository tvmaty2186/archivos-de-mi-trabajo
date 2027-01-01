package com.google.firebase.messaging.reporting;

import defpackage.cb8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum MessagingClientEvent$SDKPlatform implements cb8 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);

    private final int number_;

    MessagingClientEvent$SDKPlatform(int i2) {
        this.number_ = i2;
    }

    @Override // defpackage.cb8
    public int getNumber() {
        return this.number_;
    }
}
