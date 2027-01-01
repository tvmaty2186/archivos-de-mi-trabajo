package io.adjoe.foundation;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3023i extends Lambda implements Function0 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ Bitmap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3023i(Function1 function1, Bitmap bitmap) {
        super(0);
        this.a = function1;
        this.b = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.a;
        Bitmap bitmap = this.b;
        bitmap.getClass();
        function1.invoke(bitmap);
        return Unit.a;
    }
}
