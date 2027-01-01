package com.aliyun.sls.android.core.sender;

import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.producer.Log;
import com.aliyun.sls.android.producer.LogProducerResult;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface Sender {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Callback {
        void onCall(String str, LogProducerResult logProducerResult);
    }

    void initialize(Credentials credentials);

    boolean send(Log log);

    void setCallback(Callback callback);

    void setCredentials(Credentials credentials);
}
