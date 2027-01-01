package com.moloco.sdk.internal.publisher.nativead.parser;

import android.content.Context;
import android.os.Looper;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p;
import defpackage.bf3;
import defpackage.jna;
import defpackage.sf3;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ a(Context context, int i2) {
        this.a = i2;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Context context = this.b;
        switch (i2) {
            case 0:
                return p.b(context);
            default:
                bf3 bf3Var = new bf3(context);
                Looper mainLooper = Looper.getMainLooper();
                jna.h(!bf3Var.s);
                mainLooper.getClass();
                bf3Var.g = mainLooper;
                jna.h(!bf3Var.s);
                bf3Var.s = true;
                return new sf3(bf3Var);
        }
    }
}
