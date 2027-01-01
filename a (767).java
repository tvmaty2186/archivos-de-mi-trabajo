package com.mbridge.msdk.config.component.database.file;

import android.text.TextUtils;
import defpackage.jl5;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    final String a = "FileOperate";

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    public void a(String str) {
        String str2;
        ArrayList arrayList;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("WHERE")) {
            String[] strArrSplit = str.split("WHERE");
            if (strArrSplit.length > 1) {
                str2 = strArrSplit[1];
            } else {
                str2 = "";
            }
        } else if (str.contains("where")) {
            String[] strArrSplit2 = str.split("where");
            if (strArrSplit2.length > 1) {
                str2 = strArrSplit2[1];
            } else {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        Map<String, Object> mapD = com.mbridge.msdk.config.component.database.a.a().d(jl5.h("SELECT filePath FROM FileDB WHERE ", str2));
        if (mapD == null || mapD.isEmpty() || !(mapD.get("data") instanceof List) || (arrayList = (ArrayList) mapD.get("data")) == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (((String) entry.getKey()).equals("filePath")) {
                    arrayList2.add(String.valueOf(entry.getValue()));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj2;
            a(new File(str3));
            if (str3.contains(".zip")) {
                String strReplace = str3.replace(".zip", "");
                if (!TextUtils.isEmpty(strReplace)) {
                    a(new File(strReplace));
                }
            }
        }
    }

    public void a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                a(new File(file2.getAbsolutePath()));
            }
        }
        file.delete();
    }
}
