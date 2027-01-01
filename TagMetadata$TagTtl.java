package io.opencensus.tags;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum TagMetadata$TagTtl {
    NO_PROPAGATION(0),
    UNLIMITED_PROPAGATION(-1);

    private final int hops;

    TagMetadata$TagTtl(int i2) {
        this.hops = i2;
    }
}
