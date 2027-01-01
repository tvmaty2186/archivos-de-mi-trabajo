package com.explorestack.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
final class MapField$StorageMode {
    public static final MapField$StorageMode BOTH;
    public static final MapField$StorageMode LIST;
    public static final MapField$StorageMode MAP;
    public static final /* synthetic */ MapField$StorageMode[] a;

    static {
        MapField$StorageMode mapField$StorageMode = new MapField$StorageMode("MAP", 0);
        MAP = mapField$StorageMode;
        MapField$StorageMode mapField$StorageMode2 = new MapField$StorageMode("LIST", 1);
        LIST = mapField$StorageMode2;
        MapField$StorageMode mapField$StorageMode3 = new MapField$StorageMode("BOTH", 2);
        BOTH = mapField$StorageMode3;
        a = new MapField$StorageMode[]{mapField$StorageMode, mapField$StorageMode2, mapField$StorageMode3};
    }

    public static MapField$StorageMode valueOf(String str) {
        return (MapField$StorageMode) java.lang.Enum.valueOf(MapField$StorageMode.class, str);
    }

    public static MapField$StorageMode[] values() {
        return (MapField$StorageMode[]) a.clone();
    }
}
