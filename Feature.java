package com.aliyun.sls.android.core.feature;

import android.content.Context;
import com.aliyun.sls.android.core.configuration.Configuration;
import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.core.sender.Sender;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface Feature {
    void initialize(Context context, Credentials credentials, Configuration configuration);

    boolean isFeatureEnabled();

    boolean isInitialize();

    String name();

    void preInit(Context context, Credentials credentials, Configuration configuration);

    void setCallback(Sender.Callback callback);

    void setCredentials(Credentials credentials);

    void setFeatureEnabled(boolean z);

    void stop();

    String version();
}
