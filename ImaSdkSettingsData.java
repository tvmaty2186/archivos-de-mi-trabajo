package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.impl.zzbt;
import com.google.ads.interactivemedia.v3.internal.zzqx;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ImaSdkSettingsData {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class Builder {
        public abstract ImaSdkSettingsData build();

        public abstract Builder setAutoPlayAdBreaks(boolean z);

        public abstract Builder setDebugMode(boolean z);

        public abstract Builder setFeatureFlags(Map<String, String> map);

        public abstract Builder setNumRedirects(int i2);

        public abstract Builder setPlayerType(String str);

        public abstract Builder setPlayerVersion(String str);

        public abstract Builder setPpid(String str);

        public abstract Builder setSessionId(String str);

        public abstract Builder setSupportsMultipleVideoDisplayChannels(boolean z);

        public abstract Builder setTestingConfig(TestingConfiguration testingConfiguration);
    }

    public static Builder builder() {
        return new AutoValue_ImaSdkSettingsData.Builder();
    }

    public static ImaSdkSettingsData createFromImaSdkSettingsImpl(zzbt zzbtVar) {
        Builder builder = builder();
        builder.setSupportsMultipleVideoDisplayChannels(true);
        builder.setPpid(zzbtVar.getPpid());
        builder.setPlayerType(zzbtVar.getPlayerType());
        builder.setPlayerVersion(zzbtVar.getPlayerVersion());
        builder.setNumRedirects(zzbtVar.getMaxRedirects());
        builder.setAutoPlayAdBreaks(zzbtVar.getAutoPlayAdBreaks());
        builder.setDebugMode(zzbtVar.isDebugMode());
        builder.setSessionId(zzbtVar.getSessionId());
        builder.setTestingConfig(zzbtVar.getTestingConfig());
        builder.setFeatureFlags(zzbtVar.getFeatureFlags());
        return builder.build();
    }

    public abstract boolean autoPlayAdBreaks();

    public abstract boolean debugMode();

    public abstract zzqx<String, String> featureFlags();

    public abstract int numRedirects();

    @NonNull
    public abstract String playerType();

    @NonNull
    public abstract String playerVersion();

    @NonNull
    public abstract String ppid();

    @NonNull
    public abstract String sessionId();

    public abstract boolean supportsMultipleVideoDisplayChannels();

    @NonNull
    public abstract TestingConfiguration testingConfig();
}
