package io.bidmachine.nativead.tasks;

import defpackage.abc;
import defpackage.hu8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.px8;
import defpackage.pz;
import defpackage.qub;
import defpackage.rv;
import defpackage.rya;
import defpackage.uq1;
import defpackage.wwa;
import io.bidmachine.rendering.model.MediaSource$DeliveryType;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {
    public final Object a;
    public final hu8 b;
    public final pz c;
    public final String d;
    public final io.bidmachine.util.b e;
    public final uq1 f;

    public a(Object obj, hu8 hu8Var, pz pzVar, String str) {
        io.bidmachine.util.b bVar = io.bidmachine.util.b.g;
        obj.getClass();
        hu8Var.getClass();
        bVar.getClass();
        this.a = obj;
        this.b = hu8Var;
        this.c = pzVar;
        this.d = str;
        this.e = bVar;
        this.f = abc.b(f.plus(rv.b(), bVar.b()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        DownloadImageTask$a downloadImageTask$a;
        if (continuationImpl instanceof DownloadImageTask$a) {
            downloadImageTask$a = (DownloadImageTask$a) continuationImpl;
            int i2 = downloadImageTask$a.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                downloadImageTask$a.c = i2 - Integer.MIN_VALUE;
            } else {
                downloadImageTask$a = new DownloadImageTask$a(this, continuationImpl);
            }
        } else {
            downloadImageTask$a = new DownloadImageTask$a(this, continuationImpl);
        }
        Object obj = downloadImageTask$a.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = downloadImageTask$a.c;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.b.b(obj);
                return ((Result) obj).getValue();
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        String str = this.d;
        if (!rya.i(str)) {
            px8 px8Var = Result.Companion;
            return qub.d(new Exception("Invalid http url: ".concat(str)));
        }
        wwa wwaVar = new wwa(str, MediaSource$DeliveryType.PRELOAD);
        downloadImageTask$a.c = 1;
        Object objK = ((io.bidmachine.rendering.internal.repository.b) this.b).k(wwaVar, this.a, downloadImageTask$a);
        return objK == coroutine_suspended ? coroutine_suspended : objK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ki1.C(this.f, null, null, new DownloadImageTask$b(this, null), 3).r(new Function1() { // from class: io.bidmachine.nativead.tasks.DownloadImageTask$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(Throwable th) {
                countDownLatch.countDown();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Throwable) obj);
                return Unit.a;
            }
        });
        try {
            countDownLatch.await();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }
}
