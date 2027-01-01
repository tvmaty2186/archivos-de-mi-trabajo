package androidx.work;

import android.content.Context;
import defpackage.aa4;
import defpackage.tm1;
import defpackage.vy5;
import defpackage.xx4;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class WorkManagerInitializer implements xx4 {
    static {
        vy5.e("WrkMgrInitializer");
    }

    @Override // defpackage.xx4
    public final Object create(Context context) {
        vy5.c().getClass();
        tm1 tm1Var = new tm1(new aa4(8, false));
        context.getClass();
        androidx.work.impl.a.c(context, tm1Var);
        androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
        aVarB.getClass();
        return aVarB;
    }

    @Override // defpackage.xx4
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
