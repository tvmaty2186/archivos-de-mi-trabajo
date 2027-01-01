package io.adjoe.storage;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends Lambda implements Function0 {
    public final /* synthetic */ Storage a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Storage storage) {
        super(0);
        this.a = storage;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.a.a;
        String str = this.a.b;
        context.getClass();
        str.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }
}
