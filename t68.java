package defpackage;

import android.util.AtomicFile;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t68 {
    public final long a;
    public final File b;
    public final List c;

    public t68(VictorApplication victorApplication, String str, long j) {
        int i2;
        Object objH;
        JSONObject jSONObject;
        str.getClass();
        this.a = j;
        File noBackupFilesDir = victorApplication.getNoBackupFilesDir();
        StringBuilder sb = new StringBuilder("apm-stability/");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        sb.append(UUID.nameUUIDFromBytes(bytes));
        this.b = new File(noBackupFilesDir, sb.toString());
        List listI = cd1.i("runs", "starts");
        ArrayList arrayList = new ArrayList();
        Iterator it = listI.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            File[] fileArrListFiles = new File(this.b, (String) it.next()).listFiles();
            fileArrListFiles = fileArrListFiles == null ? new File[0] : fileArrListFiles;
            ArrayList arrayList2 = new ArrayList();
            for (File file : fileArrListFiles) {
                if (js1.w(file, ".json", false) || js1.w(file, ".json.bak", false)) {
                    arrayList2.add(file);
                }
            }
            hd1.s(arrayList2, arrayList);
        }
        ArrayList arrayListC0 = CollectionsKt.c0(arrayList, new File(this.b, "session.json"));
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayListC0, 10));
        int size = arrayListC0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListC0.get(i3);
            i3++;
            String path = ((File) obj).getPath();
            path.getClass();
            arrayList3.add(new File(StringsKt.b0(path, ".bak")));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            if (hashSet.add(((File) obj2).getPath())) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            File file2 = (File) obj3;
            try {
                px8 px8Var = Result.Companion;
                long jMax = Math.max(file2.length(), new File(file2.getPath() + ".bak").length());
                if (1 > jMax || jMax >= 1048577) {
                    jSONObject = null;
                } else {
                    byte[] fully = new AtomicFile(file2).readFully();
                    fully.getClass();
                    jSONObject = new JSONObject(new String(fully, Charsets.UTF_8));
                }
                objH = Result.m806constructorimpl(jSONObject);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            JSONObject jSONObject2 = (JSONObject) (Result.m812isFailureimpl(objH) ? null : objH);
            if (jSONObject2 != null) {
                arrayList5.add(jSONObject2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            String strOptString = ((JSONObject) obj4).optString("launch_id");
            strOptString.getClass();
            if (!StringsKt.V(strOptString)) {
                arrayList6.add(obj4);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        int size5 = arrayList6.size();
        while (i2 < size5) {
            Object obj5 = arrayList6.get(i2);
            i2++;
            if (hashSet2.add(((JSONObject) obj5).optString("launch_id"))) {
                arrayList7.add(obj5);
            }
        }
        this.c = CollectionsKt.i0(arrayList7, new uo(11));
    }
}
