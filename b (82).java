package io.bidmachine.nativead.tasks;

import android.content.Context;
import defpackage.abc;
import defpackage.hu8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.rv;
import defpackage.sz2;
import defpackage.uq1;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements Runnable {
    public final Object a;
    public final hu8 b;
    public final sz2 c;
    public final String d;
    public final io.bidmachine.util.b e;
    public final uq1 f;
    public final WeakReference g;

    public b(Context context, Object obj, hu8 hu8Var, sz2 sz2Var, String str) {
        io.bidmachine.util.b bVar = io.bidmachine.util.b.g;
        context.getClass();
        obj.getClass();
        hu8Var.getClass();
        bVar.getClass();
        this.a = obj;
        this.b = hu8Var;
        this.c = sz2Var;
        this.d = str;
        this.e = bVar;
        this.f = abc.b(f.plus(rv.b(), bVar.b()));
        this.g = new WeakReference(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        DownloadVastVideoTask$a downloadVastVideoTask$a;
        if (continuationImpl instanceof DownloadVastVideoTask$a) {
            downloadVastVideoTask$a = (DownloadVastVideoTask$a) continuationImpl;
            int i2 = downloadVastVideoTask$a.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                downloadVastVideoTask$a.c = i2 - Integer.MIN_VALUE;
            } else {
                downloadVastVideoTask$a = new DownloadVastVideoTask$a(this, continuationImpl);
            }
        } else {
            downloadVastVideoTask$a = new DownloadVastVideoTask$a(this, continuationImpl);
        }
        Object objS = downloadVastVideoTask$a.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = downloadVastVideoTask$a.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarA = this.e.a();
            DownloadVastVideoTask$execute$2 downloadVastVideoTask$execute$2 = new DownloadVastVideoTask$execute$2(this, null);
            downloadVastVideoTask$a.c = 1;
            objS = ki1.S(ns1VarA, downloadVastVideoTask$execute$2, downloadVastVideoTask$a);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    @Override // java.lang.Runnable
    public final void run() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ki1.C(this.f, null, null, new DownloadVastVideoTask$b(this, null), 3).r(new Function1() { // from class: io.bidmachine.nativead.tasks.DownloadVastVideoTask$c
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
