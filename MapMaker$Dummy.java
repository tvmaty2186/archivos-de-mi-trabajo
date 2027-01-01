package com.google.common.collect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class MapMaker$Dummy {
    public static final MapMaker$Dummy VALUE;
    public static final /* synthetic */ MapMaker$Dummy[] a;

    static {
        MapMaker$Dummy mapMaker$Dummy = new MapMaker$Dummy("VALUE", 0);
        VALUE = mapMaker$Dummy;
        a = new MapMaker$Dummy[]{mapMaker$Dummy};
    }

    public static MapMaker$Dummy valueOf(String str) {
        return (MapMaker$Dummy) Enum.valueOf(MapMaker$Dummy.class, str);
    }

    public static MapMaker$Dummy[] values() {
        return (MapMaker$Dummy[]) a.clone();
    }
}
