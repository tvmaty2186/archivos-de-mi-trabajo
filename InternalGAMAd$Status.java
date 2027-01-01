package io.bidmachine.ads.networks.gam;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class InternalGAMAd$Status {
    public static final InternalGAMAd$Status Expired;
    public static final InternalGAMAd$Status Idle;
    public static final InternalGAMAd$Status Loaded;
    public static final InternalGAMAd$Status Loading;
    public static final InternalGAMAd$Status Showing;
    public static final InternalGAMAd$Status Shown;
    public static final /* synthetic */ InternalGAMAd$Status[] a;

    static {
        InternalGAMAd$Status internalGAMAd$Status = new InternalGAMAd$Status("Idle", 0);
        Idle = internalGAMAd$Status;
        InternalGAMAd$Status internalGAMAd$Status2 = new InternalGAMAd$Status("Loading", 1);
        Loading = internalGAMAd$Status2;
        InternalGAMAd$Status internalGAMAd$Status3 = new InternalGAMAd$Status("Loaded", 2);
        Loaded = internalGAMAd$Status3;
        InternalGAMAd$Status internalGAMAd$Status4 = new InternalGAMAd$Status("Showing", 3);
        Showing = internalGAMAd$Status4;
        InternalGAMAd$Status internalGAMAd$Status5 = new InternalGAMAd$Status("Shown", 4);
        Shown = internalGAMAd$Status5;
        InternalGAMAd$Status internalGAMAd$Status6 = new InternalGAMAd$Status("Expired", 5);
        Expired = internalGAMAd$Status6;
        a = new InternalGAMAd$Status[]{internalGAMAd$Status, internalGAMAd$Status2, internalGAMAd$Status3, internalGAMAd$Status4, internalGAMAd$Status5, internalGAMAd$Status6};
    }

    public static InternalGAMAd$Status valueOf(String str) {
        return (InternalGAMAd$Status) Enum.valueOf(InternalGAMAd$Status.class, str);
    }

    public static InternalGAMAd$Status[] values() {
        return (InternalGAMAd$Status[]) a.clone();
    }
}
