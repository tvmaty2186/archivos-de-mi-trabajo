package com.aliyun.sls.android.core;

import com.aliyun.sls.android.producer.internal.LogProducerHttpHeaderInjector;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements LogProducerHttpHeaderInjector {
    @Override // com.aliyun.sls.android.producer.internal.LogProducerHttpHeaderInjector
    public final String[] injectHeaders(String[] strArr, int i2) {
        return SLSAndroid.AnonymousClass1.lambda$provideLogProducerConfig$0(strArr, i2);
    }
}
