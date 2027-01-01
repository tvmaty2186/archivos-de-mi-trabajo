package com.aliyun.sls.android.core.sender;

import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.producer.Log;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class NoOpSender implements Sender {
    protected Sender.Callback callback;

    @Override // com.aliyun.sls.android.core.sender.Sender
    public boolean send(Log log) {
        return false;
    }

    @Override // com.aliyun.sls.android.core.sender.Sender
    public void setCallback(Sender.Callback callback) {
        this.callback = callback;
    }

    @Override // com.aliyun.sls.android.core.sender.Sender
    public void initialize(Credentials credentials) {
    }

    @Override // com.aliyun.sls.android.core.sender.Sender
    public void setCredentials(Credentials credentials) {
    }
}
