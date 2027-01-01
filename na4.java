package defpackage;

import com.newleaf.app.android.victor.paylib.iap.BillingMode;
import com.newleaf.app.android.victor.paylib.iap.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class na4 {
    public static final b a;

    static {
        b bVar = new b();
        bVar.a = "allEvent";
        bVar.d = "inapp";
        bVar.e = new ArrayList();
        bVar.l = BillingMode.NORMAL;
        a = bVar;
    }
}
