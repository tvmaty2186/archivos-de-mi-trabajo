package defpackage;

import com.facebook.AccessToken;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xxa {
    public static final l a;

    static {
        l lVar = new l();
        lVar.g = "";
        lVar.j = -1;
        try {
            g gVar = g.a;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            String strE = g58Var.e("adid_str");
            if (strE.length() <= 0) {
                strE = null;
            }
            lVar.z0(strE);
            g gVar2 = g.a;
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            Long lD = g58Var2.d(0L, AccessToken.USER_ID_KEY);
            long jLongValue = lD.longValue();
            lVar.c = jLongValue;
            if (jLongValue <= 0) {
                lD = null;
            }
            mb1.c(lD != null ? String.valueOf(lD.longValue()) : null);
            a = lVar;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
