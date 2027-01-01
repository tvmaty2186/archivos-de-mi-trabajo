package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wp {
    public final File a;

    public wp(File file) {
        this.a = file;
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        j2b.h("Check failed.");
        throw null;
    }

    public final void a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        File[] fileArrListFiles = this.a.listFiles();
        int i2 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.lastModified() < jCurrentTimeMillis) {
                arrayList.add(file);
            }
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((File) obj).delete();
        }
    }
}
