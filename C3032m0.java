package io.adjoe.foundation;

import com.crazymaple.im.config.CmImConfig;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.logging.backend.dto.EntriesPayload;
import io.adjoe.logging.backend.dto.Entry;
import io.adjoe.logging.dto.DiskStorageItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.adjoe.foundation.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3032m0 {
    public final JsonAdapter a;

    public C3032m0(Joshi joshi) {
        joshi.getClass();
        joshi.getClass();
        this.a = joshi.adapter(EntriesPayload.class, null);
    }

    public final String a(LinkedHashMap linkedHashMap) {
        String str;
        linkedHashMap.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str2 : linkedHashMap.keySet()) {
            Map map = (Map) linkedHashMap.get(str2);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    DiskStorageItem diskStorageItem = (DiskStorageItem) entry.getValue();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    String string = diskStorageItem.a.toString();
                    int i2 = diskStorageItem.b;
                    if (i2 == 0 || i2 == 1) {
                        str = CmImConfig.ENV_DEBUG;
                    } else if (i2 == 2) {
                        str = "info";
                    } else if (i2 == 3) {
                        str = "warn";
                    } else if (i2 != 4) {
                        str = i2 != 5 ? "unknown" : "critical";
                    } else {
                        str = "error";
                    }
                    String strU = CollectionsKt.U(diskStorageItem.d, null, null, null, C3030l0.a, 31);
                    StringBuilder sb = new StringBuilder();
                    sb.append(diskStorageItem.c);
                    String str3 = diskStorageItem.e;
                    if (str3 != null && str3.length() != 0) {
                        sb.append("\n");
                        sb.append(diskStorageItem.e);
                    }
                    String str4 = diskStorageItem.g;
                    if (str4 != null && str4.length() != 0) {
                        sb.append("\n");
                        sb.append(diskStorageItem.g);
                    }
                    String str5 = diskStorageItem.f;
                    if (str5 != null && str5.length() != 0) {
                        sb.append("\n");
                        sb.append("Error message: " + diskStorageItem.f);
                    }
                    arrayList.add(new Entry(string, str, strU, sb.toString(), str2, String.valueOf(iIntValue), diskStorageItem.g));
                }
            }
        }
        try {
            return this.a.toJson(new EntriesPayload(arrayList));
        } catch (Exception unused) {
            return "{\"Entries\": []}";
        }
    }
}
