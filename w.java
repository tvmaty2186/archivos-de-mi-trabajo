package defpackage;

import com.facebook.internal.g1;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static final void a() {
        File[] fileArrListFiles;
        if (st1.a.contains(w.class)) {
            return;
        }
        try {
            if (g1.w()) {
                return;
            }
            File fileB = d12.B();
            int i2 = 0;
            if (fileB == null) {
                fileArrListFiles = new File[0];
            } else {
                fileArrListFiles = fileB.listFiles(new tt1(6));
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(ju1.G(file));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (((rz4) obj).a()) {
                    arrayList2.add(obj);
                }
            }
            List listI0 = CollectionsKt.i0(arrayList2, new u(0));
            JSONArray jSONArray = new JSONArray();
            e05 it = jg8.j(0, Math.min(listI0.size(), 5)).iterator();
            while (it.c) {
                jSONArray.put(listI0.get(it.nextInt()));
            }
            d12.Q("anr_reports", jSONArray, new v(listI0, i2));
        } catch (Throwable th) {
            st1.a(w.class, th);
        }
    }
}
