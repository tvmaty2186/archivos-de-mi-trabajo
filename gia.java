package defpackage;

import androidx.room.Transactor$SQLiteTransactionType;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface gia extends d38 {
    Object b(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda);

    Boolean d(Continuation continuation);
}
