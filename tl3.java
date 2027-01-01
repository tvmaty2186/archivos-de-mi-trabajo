package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tl3 implements gm5 {
    public final boolean a;

    public tl3(boolean z) {
        this.a = z;
    }

    @Override // defpackage.gm5
    public final String a(Object obj, kh7 kh7Var) {
        File file = (File) obj;
        if (!this.a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
