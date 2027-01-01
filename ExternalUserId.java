package io.bidmachine;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class ExternalUserId {
    private final String sourceId;
    private final String value;

    public ExternalUserId(@NonNull String str, @NonNull String str2) {
        this.sourceId = str;
        this.value = str2;
    }

    @NonNull
    public String getSourceId() {
        return this.sourceId;
    }

    @NonNull
    public String getValue() {
        return this.value;
    }
}
