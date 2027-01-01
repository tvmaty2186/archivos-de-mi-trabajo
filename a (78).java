package io.bidmachine.rendering.internal.detector.brokencreative;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import defpackage.ah4;
import defpackage.dd1;
import defpackage.e2c;
import defpackage.mq5;
import defpackage.ms0;
import defpackage.os0;
import defpackage.ps0;
import defpackage.qza;
import defpackage.txb;
import defpackage.u4c;
import defpackage.wxb;
import defpackage.yzb;
import defpackage.z0c;
import io.bidmachine.rendering.model.StopDetectorAfter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements z0c {
    public final /* synthetic */ wxb a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends Lambda implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ah4 invoke() {
            HandlerThread handlerThread = new HandlerThread("BrokenCreativeDetectorTaskManager");
            handlerThread.start();
            return new ah4(new Handler(handlerThread.getLooper()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends Lambda implements Function1 {
        final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b bVar) {
            super(1);
            this.a = bVar;
        }

        public final void a(List list) {
            u4c u4cVar;
            list.getClass();
            b bVar = this.a;
            if (bVar.b()) {
                Iterator it = list.iterator();
                double d = 0.0d;
                double d2 = 0.0d;
                while (it.hasNext()) {
                    ms0 ms0Var = (ms0) it.next();
                    float f = ms0Var.b.c;
                    if (ms0Var.a) {
                        d2 += (double) f;
                    }
                    d += (double) f;
                }
                double d3 = d == 0.0d ? 0.0d : d2 / d;
                os0 os0Var = bVar.c;
                boolean z = d3 >= os0Var.f;
                if (!os0Var.c || z) {
                    ps0 ps0Var = new ps0(z ? 1.0d : 0.0d, bVar.a, bVar.b, System.currentTimeMillis() - bVar.k, list);
                    if (bVar.c.d || !bVar.f.contains(ps0Var)) {
                        bVar.f.add(ps0Var);
                        if (bVar.b()) {
                            mq5.b("BrokenCreativeDetector", "Notify detector result: %s", false, ps0Var);
                            qza qzaVar = bVar.d;
                            qzaVar.getClass();
                            io.bidmachine.rendering.internal.controller.d dVar = (io.bidmachine.rendering.internal.controller.d) qzaVar.a;
                            if (!dVar.c.f.get() && (u4cVar = dVar.w) != null) {
                                u4cVar.f(ps0Var);
                            }
                        }
                    }
                }
                StopDetectorAfter stopDetectorAfter = bVar.c.e;
                if (!(stopDetectorAfter == StopDetectorAfter.ValidCreative && z) && ((stopDetectorAfter != StopDetectorAfter.BrokenCreative || z) && stopDetectorAfter != StopDetectorAfter.Never)) {
                    bVar.f3249i.set(true);
                } else {
                    bVar.d();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.a;
        }
    }

    public a(wxb wxbVar) {
        this.a = wxbVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    @Override // defpackage.z0c
    public final void a(Bitmap bitmap) {
        Bitmap bitmapCreateScaledBitmap;
        bitmap.getClass();
        final wxb wxbVar = this.a;
        CopyOnWriteArrayList copyOnWriteArrayList = wxbVar.f4526i;
        AtomicBoolean atomicBoolean = wxbVar.b;
        if (atomicBoolean.get()) {
            yzb.E(bitmap);
            return;
        }
        double d2 = wxbVar.d;
        if (d2 > 1.0d) {
            try {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((double) bitmap.getWidth()) / d2), (int) (((double) bitmap.getHeight()) / d2), true);
            } catch (Throwable unused) {
                bitmapCreateScaledBitmap = null;
            }
            if (bitmapCreateScaledBitmap == null) {
                bitmapCreateScaledBitmap = bitmap;
            }
        } else {
            bitmapCreateScaledBitmap = bitmap;
        }
        if (!bitmapCreateScaledBitmap.equals(bitmap)) {
            yzb.E(bitmap);
        }
        if (atomicBoolean.get()) {
            yzb.E(bitmap);
            return;
        }
        ArrayList arrayList = wxbVar.e;
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            arrayList2.add(new txb((e2c) obj, bitmapCreateScaledBitmap, new Function2() { // from class: io.bidmachine.rendering.internal.detector.brokencreative.a$b$b
                {
                    super(2);
                }

                public final void a(txb txbVar, ms0 ms0Var) {
                    txbVar.getClass();
                    wxb wxbVar2 = wxbVar;
                    if (ms0Var != null) {
                        wxbVar2.j.add(ms0Var);
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList2 = wxbVar2.f4526i;
                    copyOnWriteArrayList2.remove(txbVar);
                    if (copyOnWriteArrayList2.isEmpty() && !wxbVar2.b.get()) {
                        wxbVar2.f.invoke(wxbVar2.j);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    a((txb) obj2, (ms0) obj3);
                    return Unit.a;
                }
            }));
        }
        copyOnWriteArrayList.addAll(arrayList2);
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            txb txbVar = (txb) obj2;
            if (!wxbVar.g.b(txbVar)) {
                copyOnWriteArrayList.remove(txbVar);
                if (copyOnWriteArrayList.isEmpty() && !atomicBoolean.get()) {
                    wxbVar.f.invoke(wxbVar.j);
                }
            }
        }
    }

    @Override // defpackage.z0c
    public final void a() {
        wxb wxbVar = this.a;
        if (wxbVar.b.get()) {
            return;
        }
        wxbVar.f.invoke(wxbVar.j);
    }
}
