package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class sq6 {
    public final ByteString a;
    public cg6 b;
    public final ArrayList c;

    public sq6(int i2) {
        String strD = do3.d();
        ByteString.Companion.getClass();
        this.a = aw0.c(strD);
        this.b = uq6.g;
        this.c = new ArrayList();
    }

    public final void a(zh4 zh4Var, tu8 tu8Var) {
        tu8Var.getClass();
        if ((zh4Var != null ? zh4Var.c("Content-Type") : null) != null) {
            zg0.p("Unexpected header: Content-Type");
            return;
        }
        if ((zh4Var != null ? zh4Var.c(HttpHeaders.CONTENT_LENGTH) : null) == null) {
            this.c.add(new tq6(zh4Var, tu8Var));
        } else {
            zg0.p("Unexpected header: Content-Length");
        }
    }

    public final void b(tq6 tq6Var) {
        tq6Var.getClass();
        this.c.add(tq6Var);
    }

    public final uq6 c() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            j2b.h("Multipart body must have at least one part.");
            return null;
        }
        return new uq6(this.a, this.b, Util.toImmutableList(arrayList));
    }

    public final void d(cg6 cg6Var) {
        cg6Var.getClass();
        if (Intrinsics.b(cg6Var.b, "multipart")) {
            this.b = cg6Var;
        } else {
            kd4.g(cg6Var, "multipart != ");
        }
    }

    public sq6() {
        this(0);
    }
}
