package defpackage;

import com.newleaf.app.android.victor.hall.discover.c;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class qg4 {
    public static final Lazy a = a.b(new qy3(11));
    public static final Lazy b = a.b(new qy3(12));
    public static final Lazy c = a.b(new qy3(13));

    public static void a(String str, c cVar) {
        if (str != null && str.length() != 0) {
            ((ThreadPoolExecutor) c.getValue()).execute(new og4(str, cVar));
        } else if (cVar != null) {
            cVar.a(str);
        }
    }
}
