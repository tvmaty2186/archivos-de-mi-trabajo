package defpackage;

import io.adjoe.foundation.A0;
import io.bidmachine.util.cache.a;
import java.io.File;
import java.io.FileFilter;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements FileFilter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return A0.a((String) obj, file);
            case 1:
                String name = file.getName();
                name.getClass();
                if (d.y(name, ((String) obj).concat("-"), false)) {
                    return vm3.l(file).equals("data") || js1.w(file, ".data.bak", false);
                }
                return false;
            default:
                file.getClass();
                yc6 yc6Var = a.l;
                ((a) obj).getClass();
                return StringsKt.V(vm3.l(file));
        }
    }
}
