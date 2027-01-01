package com.aliyun.sls.android.producer;

import android.text.TextUtils;
import com.aliyun.sls.android.producer.utils.ThreadUtils;
import com.aliyun.sls.android.producer.utils.TimeUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class LogProducerClient {
    private final long client;
    private final LogProducerConfig config;
    private boolean enable;
    private final long producer;

    public LogProducerClient(LogProducerConfig logProducerConfig, LogProducerCallback logProducerCallback) throws LogProducerException {
        this.config = logProducerConfig;
        long jCreate_log_producer = create_log_producer(logProducerConfig.getConfig(), logProducerCallback);
        this.producer = jCreate_log_producer;
        if (jCreate_log_producer == 0) {
            throw new LogProducerException("Can not create log producer");
        }
        long j = get_log_producer_client(jCreate_log_producer);
        this.client = j;
        if (j == 0) {
            throw new LogProducerException("Can not create log producer client");
        }
        String endpoint = logProducerConfig.getEndpoint();
        String project = logProducerConfig.getProject();
        if (!TextUtils.isEmpty(endpoint) && !TextUtils.isEmpty(project)) {
            TimeUtils.getInstance().startUpdateServerTime(logProducerConfig.getContext(), endpoint, project);
        }
        this.enable = true;
    }

    private static native long create_log_producer(long j, LogProducerCallback logProducerCallback);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void destroy_log_producer(long j);

    private static native long get_log_producer_client(long j);

    private static native int log_producer_client_add_log_with_len(long j, long j2, int i2, String[] strArr, String[] strArr2, int i3);

    private static native int log_producer_client_add_log_with_len_time_int32(long j, long j2, int i2, byte[][] bArr, byte[][] bArr2);

    private static native void log_producer_set_log_monitor_callback(LogMonitorCallback logMonitorCallback);

    public LogProducerResult addLog(Log log, int i2) {
        if (!this.enable || this.client == 0 || log == null) {
            return LogProducerResult.LOG_PRODUCER_INVALID;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(log.getContent());
        int size = linkedHashMap.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i3 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = "";
            if (str == null) {
                str = "";
            }
            strArr[i3] = str;
            String str3 = (String) entry.getValue();
            if (str3 != null) {
                str2 = str3;
            }
            strArr2[i3] = str2;
            i3++;
        }
        return LogProducerResult.fromInt(log_producer_client_add_log_with_len(this.client, log.getLogTime(), size, strArr, strArr2, i2));
    }

    public LogProducerResult addLogRaw(byte[][] bArr, byte[][] bArr2) {
        if (!this.enable || this.client == 0 || bArr == null || bArr2 == null) {
            return LogProducerResult.LOG_PRODUCER_INVALID;
        }
        return LogProducerResult.fromInt(log_producer_client_add_log_with_len_time_int32(this.client, new Log().getLogTime(), bArr.length, bArr, bArr2));
    }

    public void destroyLogProducer() {
        if (this.enable) {
            this.enable = false;
            ThreadUtils.exec(new Runnable() { // from class: com.aliyun.sls.android.producer.LogProducerClient.1
                @Override // java.lang.Runnable
                public void run() {
                    LogProducerClient.destroy_log_producer(LogProducerClient.this.producer);
                }
            });
        }
    }

    public void setLogMonitorCallback(LogMonitorCallback logMonitorCallback) {
        if (!this.enable || logMonitorCallback == null) {
            return;
        }
        log_producer_set_log_monitor_callback(logMonitorCallback);
    }

    public LogProducerClient(LogProducerConfig logProducerConfig) throws LogProducerException {
        this(logProducerConfig, null);
    }

    public LogProducerResult addLog(Log log) {
        return addLog(log, 0);
    }
}
