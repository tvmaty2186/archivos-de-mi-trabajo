package io.adjoe.foundation;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.dd1;
import defpackage.js1;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class A0 {
    public final Context a;

    public A0(Context context) {
        context.getClass();
        this.a = context;
    }

    public static String a(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default(StringsKt.u0(str, "."), new String[]{"-"}, false, 0, 6, null);
        if (listSplit$default.size() < 4) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        return StringsKt.a0((String) listSplit$default.get(0), "log_") + '-' + ((String) listSplit$default.get(1)) + '-' + ((String) listSplit$default.get(2));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public final ArrayList b() {
        ?? arrayList;
        Iterable<File> iterableI0;
        int i2 = 0;
        File[] fileArrListFiles = this.a.getFilesDir().listFiles(new defpackage.m(a(), i2));
        if (fileArrListFiles != null) {
            arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                String name = file.getName();
                name.getClass();
                if (!b(name)) {
                    arrayList.add(file);
                }
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        if (fileArrListFiles != null) {
            ArrayList arrayList2 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                String name2 = file2.getName();
                name2.getClass();
                if (b(name2)) {
                    arrayList2.add(file2);
                }
            }
            iterableI0 = CollectionsKt.i0(arrayList2, new C3057z0());
            if (iterableI0 == null) {
                iterableI0 = EmptyList.INSTANCE;
            }
        } else {
            iterableI0 = EmptyList.INSTANCE;
        }
        Iterator it = iterableI0.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        if (length <= 5242880) {
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((File) it2.next()).getName());
            }
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        for (File file3 : iterableI0) {
            if (length > 5242880) {
                file3.getClass();
                arrayList4.add(file3);
                length -= file3.length();
            }
        }
        ArrayList arrayListB0 = CollectionsKt.b0(arrayList4, arrayList);
        ArrayList arrayList5 = new ArrayList(dd1.o(arrayListB0, 10));
        int size = arrayListB0.size();
        while (i2 < size) {
            Object obj = arrayListB0.get(i2);
            i2++;
            arrayList5.add(((File) obj).getName());
        }
        return arrayList5;
    }

    public final List c() {
        File[] fileArrListFiles = this.a.getFilesDir().listFiles(new defpackage.l(0));
        if (fileArrListFiles == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(file.getName());
        }
        return arrayList;
    }

    public static final boolean a(String str, File file) {
        str.getClass();
        return file.isFile() && (js1.w(file, ".bin", false) || js1.w(file, ".sent", false)) && !Intrinsics.b(file.getName(), str);
    }

    public static final boolean a(File file) {
        return file.isFile() && js1.w(file, ".bin", false);
    }

    public static String a() {
        StringBuilder sb = new StringBuilder("log_");
        String str = new SimpleDateFormat("yyyy-MM-dd-HH", Locale.US).format(new Date(System.currentTimeMillis()));
        str.getClass();
        sb.append(str);
        sb.append(".bin");
        return sb.toString();
    }

    public static boolean b(String str) {
        try {
            str.getClass();
            Date date = new SimpleDateFormat("yyyy-MM-dd-HH", Locale.US).parse(StringsKt.b0(StringsKt.b0(StringsKt.a0(str, "log_"), ".bin"), ".sent"));
            if (date == null) {
                return false;
            }
            long time = (new Date().getTime() - date.getTime()) / 86400000;
            return 0 <= time && time < 8;
        } catch (Exception unused) {
            return false;
        }
    }
}
