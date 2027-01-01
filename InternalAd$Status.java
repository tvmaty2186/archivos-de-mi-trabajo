package io.bidmachine.ads.networks.gam_dynamic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class InternalAd$Status {
    public static final InternalAd$Status Expired;
    public static final InternalAd$Status Idle;
    public static final InternalAd$Status Loaded;
    public static final InternalAd$Status Loading;
    public static final InternalAd$Status Showing;
    public static final InternalAd$Status Shown;
    public static final /* synthetic */ InternalAd$Status[] a;

    static {
        InternalAd$Status internalAd$Status = new InternalAd$Status("Idle", 0);
        Idle = internalAd$Status;
        InternalAd$Status internalAd$Status2 = new InternalAd$Status("Loading", 1);
        Loading = internalAd$Status2;
        InternalAd$Status internalAd$Status3 = new InternalAd$Status("Loaded", 2);
        Loaded = internalAd$Status3;
        InternalAd$Status internalAd$Status4 = new InternalAd$Status("Showing", 3);
        Showing = internalAd$Status4;
        InternalAd$Status internalAd$Status5 = new InternalAd$Status("Shown", 4);
        Shown = internalAd$Status5;
        InternalAd$Status internalAd$Status6 = new InternalAd$Status("Expired", 5);
        Expired = internalAd$Status6;
        a = new InternalAd$Status[]{internalAd$Status, internalAd$Status2, internalAd$Status3, internalAd$Status4, internalAd$Status5, internalAd$Status6};
    }

    public static InternalAd$Status valueOf(String str) {
        return (InternalAd$Status) Enum.valueOf(InternalAd$Status.class, str);
    }

    public static InternalAd$Status[] values() {
        return (InternalAd$Status[]) a.clone();
    }
}
