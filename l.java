package defpackage;

import io.adjoe.foundation.A0;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements FileFilter {
    public final /* synthetic */ int a;

    public /* synthetic */ l(int i2) {
        this.a = i2;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.a) {
            case 0:
                return A0.a(file);
            case 1:
                return js1.w(file, ".trace", false) || js1.w(file, ".trace.bak", false);
            case 2:
                return js1.w(file, ".trace", false) || js1.w(file, ".trace.bak", false);
            case 3:
                return file.isFile() && (vm3.l(file).equals("bad") || js1.w(file, ".bad.bak", false));
            case 4:
                return js1.w(file, ".json", false) || js1.w(file, ".json.bak", false);
            case 5:
                return js1.w(file, ".json", false) || js1.w(file, ".json.bak", false);
            case 6:
                file.getClass();
                return vm3.l(file).equals("crash");
            default:
                file.getClass();
                return vm3.l(file).equals("json") || js1.w(file, ".json.bak", false);
        }
    }
}
