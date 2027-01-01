package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b6 extends Lambda implements Function0 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ PlaytimeException b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(ArrayList arrayList, PlaytimeException playtimeException) {
        super(0);
        this.a = arrayList;
        this.b = playtimeException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList = this.a;
        PlaytimeException playtimeException = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((PlaytimeInitialisationListener) obj).onInitialisationError(playtimeException);
        }
        return Unit.a;
    }
}
