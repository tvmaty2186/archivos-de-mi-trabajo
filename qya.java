package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qya {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static qya c;
    public final a4a a;

    public qya(a4a a4aVar) {
        this.a = a4aVar;
    }

    public final boolean a(m90 m90Var) {
        if (TextUtils.isEmpty(m90Var.c)) {
            return true;
        }
        long j = m90Var.f + m90Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
