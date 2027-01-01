package androidx.datastore.preferences.core;

import defpackage.gr3;
import defpackage.h22;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h22 {
    public final h22 a;

    public b(h22 h22Var) {
        this.a = h22Var;
    }

    @Override // defpackage.h22
    public final Object a(Function2 function2, Continuation continuation) {
        return this.a.a(new PreferenceDataStore$updateData$2(function2, null), continuation);
    }

    @Override // defpackage.h22
    public final gr3 getData() {
        return this.a.getData();
    }
}
