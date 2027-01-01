package defpackage;

import com.facebook.binaryresource.a;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class k72 {
    public final String a;
    public final a b;
    public long c;
    public long d;

    public k72(File file, String str) {
        str.getClass();
        this.a = str;
        this.b = new a(file);
        this.c = -1L;
        this.d = -1L;
    }

    public final long a() {
        if (this.d < 0) {
            this.d = this.b.a.lastModified();
        }
        return this.d;
    }
}
