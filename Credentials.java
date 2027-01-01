package com.aliyun.sls.android.core.configuration;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Credentials {
    public String accessKeyId;
    public String accessKeySecret;
    public Credentials crashReporterCredentials;
    public String endpoint;
    public String instanceId;
    public NetworkDiagnosisCredentials networkDiagnosisCredentials;
    public String project;
    public String securityToken;
    public TracerCredentials tracerCredentials;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LogstoreCredentials extends Credentials {
        public String logstore;

        public LogstoreCredentials(Credentials credentials) {
            this.instanceId = credentials.instanceId;
            this.endpoint = credentials.endpoint;
            this.project = credentials.project;
            this.accessKeyId = credentials.accessKeyId;
            this.accessKeySecret = credentials.accessKeySecret;
            this.securityToken = credentials.securityToken;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class NetworkDiagnosisCredentials extends LogstoreCredentials {
        public final Map<String, String> extension;
        public String secretKey;
        public String siteId;

        private NetworkDiagnosisCredentials(Credentials credentials) {
            super(credentials);
            this.siteId = null;
            this.extension = new LinkedHashMap();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class TracerCredentials extends LogstoreCredentials {
        public TracerLogCredentials logCredentials;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static class TracerLogCredentials extends LogstoreCredentials {
            public TracerLogCredentials(Credentials credentials) {
                super(credentials);
            }
        }

        public TracerCredentials(Credentials credentials) {
            super(credentials);
        }

        public TracerLogCredentials createLogCredentials() {
            if (this.logCredentials == null) {
                this.logCredentials = new TracerLogCredentials(this);
            }
            return this.logCredentials;
        }
    }

    public TracerCredentials createTraceCredentials() {
        if (this.tracerCredentials == null) {
            this.tracerCredentials = new TracerCredentials(this);
        }
        return this.tracerCredentials;
    }

    public NetworkDiagnosisCredentials getNetworkDiagnosisCredentials() {
        if (this.networkDiagnosisCredentials == null) {
            this.networkDiagnosisCredentials = new NetworkDiagnosisCredentials();
        }
        return this.networkDiagnosisCredentials;
    }
}
