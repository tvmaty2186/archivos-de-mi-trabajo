package androidx.core.os;

import android.os.OutcomeReceiver;
import defpackage.zz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final OutcomeReceiver a(zz0 zz0Var) {
        return new ContinuationOutcomeReceiver(zz0Var);
    }
}
