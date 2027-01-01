package com.crazymaple.reelshort.comic.read.activity;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Function0 {
    public final /* synthetic */ c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;

    public b(c cVar, String str, boolean z, Function0 function0, Function0 function1) {
        this.a = cVar;
        this.b = str;
        this.c = z;
        this.d = function0;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.e;
        c cVar = this.a;
        cVar.h(null, null, new ComicViewModel$notifySubmitRefresh$1$2$1$2(cVar, this.b, this.d, this.c, function0, null));
        return Unit.a;
    }
}
