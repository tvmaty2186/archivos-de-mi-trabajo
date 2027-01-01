package com.unity3d.ads.core.data.datasource;

import com.unity3d.services.core.misc.JsonStorage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidMediationDataSource;", "Lcom/unity3d/ads/core/data/datasource/MediationDataSource;", "storage", "Lcom/unity3d/services/core/misc/JsonStorage;", "<init>", "(Lcom/unity3d/services/core/misc/JsonStorage;)V", "name", "", "getName", "()Ljava/lang/String;", "version", "getVersion", "adapterVersion", "getAdapterVersion", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidMediationDataSource implements MediationDataSource {

    @NotNull
    private static final String MEDIATION_ADAPTER_VERSION = "adapter_version";

    @NotNull
    public static final String MEDIATION_ADAPTER_VERSION_KEY = "mediation.adapter_version.value";

    @NotNull
    private static final String MEDIATION_NAME = "name";

    @NotNull
    public static final String MEDIATION_NAME_KEY = "mediation.name.value";

    @NotNull
    private static final String MEDIATION_STORAGE_NAME = "mediation";

    @NotNull
    private static final String MEDIATION_VALUE = "value";

    @NotNull
    private static final String MEDIATION_VERSION = "version";

    @NotNull
    public static final String MEDIATION_VERSION_KEY = "mediation.version.value";

    @NotNull
    private final JsonStorage storage;

    public AndroidMediationDataSource(@NotNull JsonStorage jsonStorage) {
        jsonStorage.getClass();
        this.storage = jsonStorage;
    }

    @Override // com.unity3d.ads.core.data.datasource.MediationDataSource
    @Nullable
    public String getAdapterVersion() {
        Object obj = this.storage.get(MEDIATION_ADAPTER_VERSION_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.unity3d.ads.core.data.datasource.MediationDataSource
    @Nullable
    public String getName() {
        Object obj = this.storage.get(MEDIATION_NAME_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.unity3d.ads.core.data.datasource.MediationDataSource
    @Nullable
    public String getVersion() {
        Object obj = this.storage.get(MEDIATION_VERSION_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
