package com.vungle.ads.internal.load;

import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.File;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d extends Lambda implements Function1 {
    public final /* synthetic */ i a;
    public final /* synthetic */ String b;
    public final /* synthetic */ com.vungle.ads.internal.downloader.e c;
    public final /* synthetic */ com.vungle.ads.internal.downloader.l d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, String str, c cVar, com.vungle.ads.internal.downloader.l lVar) {
        super(1);
        this.a = iVar;
        this.b = str;
        this.c = cVar;
        this.d = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (this.a.l.get()) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Template callback ignored after cancel: ");
            sbA.append(this.b);
            t.a("BaseAdLoader", sbA.toString());
        } else {
            com.vungle.ads.internal.downloader.e eVar = this.c;
            com.vungle.ads.internal.downloader.l lVar = this.d;
            if (Result.m813isSuccessimpl(value)) {
                eVar.a((File) value, lVar);
            }
            com.vungle.ads.internal.downloader.e eVar2 = this.c;
            com.vungle.ads.internal.downloader.l lVar2 = this.d;
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
            if (thM809exceptionOrNullimpl != null) {
                eVar2.a(new com.vungle.ads.internal.downloader.c(-1, thM809exceptionOrNullimpl, 1), lVar2);
            }
        }
        return Unit.a;
    }
}
