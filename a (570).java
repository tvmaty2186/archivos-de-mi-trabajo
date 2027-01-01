package com.crazymaple.eventtracking.internal.db;

import java.util.ArrayList;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static DynamicRoomEventStore.Affinity a(String str) {
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        if (StringsKt.M(upperCase, "INT", false)) {
            return DynamicRoomEventStore.Affinity.INTEGER;
        }
        if (StringsKt.M(upperCase, "CHAR", false) || StringsKt.M(upperCase, "CLOB", false) || StringsKt.M(upperCase, "TEXT", false)) {
            return DynamicRoomEventStore.Affinity.TEXT;
        }
        if (upperCase.length() == 0 || StringsKt.M(upperCase, "BLOB", false)) {
            return DynamicRoomEventStore.Affinity.BLOB;
        }
        return (StringsKt.M(upperCase, "REAL", false) || StringsKt.M(upperCase, "FLOA", false) || StringsKt.M(upperCase, "DOUB", false)) ? DynamicRoomEventStore.Affinity.REAL : DynamicRoomEventStore.Affinity.NUMERIC;
    }

    public static String b(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add("?");
        }
        return CollectionsKt.U(arrayList, null, null, null, null, 63);
    }
}
