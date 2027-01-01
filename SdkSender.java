package com.aliyun.sls.android.core.sender;

import android.content.Context;
import android.text.TextUtils;
import com.aliyun.sls.android.core.SLSLog;
import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.ot.ISpanProcessor;
import com.aliyun.sls.android.ot.Span;
import com.aliyun.sls.android.producer.Log;
import com.aliyun.sls.android.producer.LogProducerClient;
import com.aliyun.sls.android.producer.LogProducerConfig;
import com.aliyun.sls.android.producer.LogProducerException;
import com.aliyun.sls.android.producer.LogProducerResult;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.ads.BuildConfig;
import defpackage.da8;
import defpackage.do3;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SdkSender extends NoOpSender implements ISpanProcessor {
    private LogProducerClient client;
    private LogProducerConfig config;
    private final Context context;
    protected String TAG = "SdkSender";
    private final AtomicBoolean hasInitialize = new AtomicBoolean(false);

    public SdkSender(Context context) {
        this.context = context;
    }

    private String getLogstoreByInstanceId(String str) {
        return TextUtils.isEmpty(str) ? "" : do3.i(str, "-track-raw");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initLogProducer$0(int i2, String str, String str2, int i3, int i4) {
        SLSLog.d(this.TAG, "resultCode: " + i2 + ", errorMessage: " + str2);
        Sender.Callback callback = this.callback;
        if (callback != null) {
            callback.onCall(provideFeatureName(), LogProducerResult.fromInt(i2));
        }
    }

    public void initLogProducer(Credentials credentials, String str) {
        try {
            LogProducerConfig logProducerConfig = new LogProducerConfig(this.context, provideEndpoint(credentials), provideProjectName(credentials), provideLogstoreName(credentials), provideAccessKeyId(credentials), provideAccessKeySecret(credentials), provideSecurityToken(credentials));
            this.config = logProducerConfig;
            logProducerConfig.setTopic("sls_android");
            this.config.setPacketLogBytes(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
            this.config.setPacketLogCount(4096);
            this.config.setPacketTimeout(2000);
            this.config.setMaxBufferLimit(67108864);
            this.config.setSendThreadCount(1);
            this.config.setPersistent(1);
            File file = new File(new File(this.context.getFilesDir(), "sls"), "logs");
            if (!file.exists()) {
                file.mkdirs();
            }
            this.config.setPersistentFilePath(file + File.separator + str);
            this.config.setPersistentForceFlush(0);
            this.config.setPersistentMaxFileCount(10);
            this.config.setPersistentMaxFileSize(10485760);
            this.config.setPersistentMaxLogCount(65536);
            this.config.setDropDelayLog(0);
            this.config.setDropUnauthorizedLog(0);
            provideLogProducerConfig(this.config);
            try {
                this.client = new LogProducerClient(this.config, new da8(this, 13));
            } catch (LogProducerException e) {
                SLSLog.e(this.TAG, "init LogProducerClient error. error: " + e.getMessage());
            }
        } catch (LogProducerException e2) {
            SLSLog.e(this.TAG, "init LogProducer error. error: " + e2.getMessage());
        }
    }

    @Override // com.aliyun.sls.android.core.sender.NoOpSender, com.aliyun.sls.android.core.sender.Sender
    public final void initialize(Credentials credentials) {
        super.initialize(credentials);
        if (this.hasInitialize.get()) {
            return;
        }
        initLogProducer(credentials, provideLogFileName());
        this.hasInitialize.set(true);
    }

    @Override // com.aliyun.sls.android.ot.ISpanProcessor
    public boolean onEnd(Span span) {
        if (span == null) {
            return false;
        }
        Map<String, String> map = span.toMap();
        Log log = new Log();
        log.putContents(map);
        return send(log);
    }

    public String provideAccessKeyId(Credentials credentials) {
        return credentials.accessKeyId;
    }

    public String provideAccessKeySecret(Credentials credentials) {
        return credentials.accessKeySecret;
    }

    public String provideEndpoint(Credentials credentials) {
        return !TextUtils.isEmpty(credentials.endpoint) ? credentials.endpoint : "";
    }

    public String provideFeatureName() {
        return BuildConfig.FLAVOR;
    }

    public String provideLogFileName() {
        return "data.dat";
    }

    public String provideLogstoreName(Credentials credentials) {
        return getLogstoreByInstanceId(credentials.instanceId);
    }

    public String provideProjectName(Credentials credentials) {
        return credentials.project;
    }

    public String provideSecurityToken(Credentials credentials) {
        return credentials.securityToken;
    }

    @Override // com.aliyun.sls.android.core.sender.NoOpSender, com.aliyun.sls.android.core.sender.Sender
    public boolean send(Log log) {
        LogProducerClient logProducerClient = this.client;
        if (logProducerClient == null) {
            return false;
        }
        boolean z = logProducerClient.addLog(log) == LogProducerResult.LOG_PRODUCER_OK;
        String str = this.TAG;
        if (z) {
            SLSLog.d(str, "add log success.");
            return z;
        }
        SLSLog.w(str, "add log fail. please check your configuration");
        return z;
    }

    @Override // com.aliyun.sls.android.core.sender.NoOpSender, com.aliyun.sls.android.core.sender.Sender
    public void setCredentials(Credentials credentials) {
        super.setCredentials(credentials);
        if (credentials == null || this.config == null) {
            return;
        }
        String strProvideAccessKeyId = provideAccessKeyId(credentials);
        String strProvideAccessKeySecret = provideAccessKeySecret(credentials);
        if (TextUtils.isEmpty(provideSecurityToken(credentials))) {
            if (!TextUtils.isEmpty(strProvideAccessKeyId) && !TextUtils.isEmpty(strProvideAccessKeySecret)) {
                this.config.setAccessKeyId(strProvideAccessKeyId);
                this.config.setAccessKeySecret(strProvideAccessKeySecret);
            }
        } else if (!TextUtils.isEmpty(strProvideAccessKeyId) && !TextUtils.isEmpty(strProvideAccessKeySecret)) {
            this.config.resetSecurityToken(credentials.accessKeyId, credentials.accessKeySecret, credentials.securityToken);
        }
        String strProvideEndpoint = provideEndpoint(credentials);
        String strProvideProjectName = provideProjectName(credentials);
        String strProvideLogstoreName = provideLogstoreName(credentials);
        if (!TextUtils.isEmpty(strProvideEndpoint)) {
            this.config.setEndpoint(strProvideEndpoint);
        }
        if (!TextUtils.isEmpty(strProvideProjectName)) {
            this.config.setProject(strProvideProjectName);
        }
        if (TextUtils.isEmpty(strProvideLogstoreName)) {
            return;
        }
        this.config.setLogstore(strProvideLogstoreName);
    }

    public void provideLogProducerConfig(LogProducerConfig logProducerConfig) {
    }
}
