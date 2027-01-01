package com.newleaf.app.android.victor.player.opening;

import defpackage.rv;
import java.io.File;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;
    public final /* synthetic */ File c;

    public /* synthetic */ c(int i2, h hVar, File file) {
        this.a = i2;
        this.b = hVar;
        this.c = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h hVar = this.b;
        if (this.a != hVar.v) {
            return Unit.a;
        }
        hVar.j = false;
        rv.C("OpeningAnim", "audio failed, skip animation");
        kotlinx.coroutines.sync.a aVar = i.a;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new OpeningAnimResourceManager$deleteCorruptedFile$1(this.c, null));
        OpeningAnimInterceptor$State openingAnimInterceptor$State = hVar.g;
        if (openingAnimInterceptor$State == OpeningAnimInterceptor$State.PLAYING || openingAnimInterceptor$State == OpeningAnimInterceptor$State.RELEASED) {
            hVar.m();
        } else {
            hVar.g = OpeningAnimInterceptor$State.IDLE;
            hVar.j();
        }
        return Unit.a;
    }
}
