package com.aliyun.sls.android.core.feature;

import android.content.Context;
import com.aliyun.sls.android.core.configuration.Configuration;
import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.ot.SpanBuilder;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SdkFeature extends NoOpFeature {
    protected Configuration configuration;
    protected Context context;
    private final AtomicBoolean hasPreInit = new AtomicBoolean(false);
    private final AtomicBoolean hasInitialize = new AtomicBoolean(false);

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public final void initialize(Context context, Credentials credentials, Configuration configuration) {
        if (this.hasInitialize.get()) {
            return;
        }
        preInit(context, credentials, configuration);
        onInitialize(context, credentials, configuration);
        this.hasInitialize.set(true);
        onPostInitialize(context);
    }

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public boolean isInitialize() {
        return this.hasInitialize.get();
    }

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public String name() {
        return "";
    }

    public SpanBuilder newSpanBuilder(String str) {
        Configuration configuration = this.configuration;
        return new SpanBuilder(str, configuration.spanProcessor, configuration.spanProvider);
    }

    public abstract void onInitialize(Context context, Credentials credentials, Configuration configuration);

    public abstract void onPostInitialize(Context context);

    public abstract void onPostStop(Context context);

    public abstract void onPreInit(Context context, Credentials credentials, Configuration configuration);

    public abstract void onStop(Context context);

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public void preInit(Context context, Credentials credentials, Configuration configuration) {
        if (this.hasPreInit.get()) {
            return;
        }
        this.context = context != null ? context.getApplicationContext() : null;
        this.configuration = configuration;
        onInitSender(context, credentials, configuration);
        onPreInit(context, credentials, configuration);
        this.hasPreInit.set(true);
    }

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public final void stop() {
        if (this.hasInitialize.get()) {
            onStop(this.context);
            this.hasInitialize.set(false);
            onPostStop(this.context);
        }
    }

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public String version() {
        return "";
    }

    @Override // com.aliyun.sls.android.core.feature.NoOpFeature, com.aliyun.sls.android.core.feature.Feature
    public void setCredentials(Credentials credentials) {
    }

    public void onInitSender(Context context, Credentials credentials, Configuration configuration) {
    }
}
