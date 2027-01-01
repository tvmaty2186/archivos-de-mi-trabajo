package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import defpackage.byb;
import defpackage.f4c;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o3c;
import defpackage.y0c;
import defpackage.y5c;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e implements f4c {
    public final y5c a;
    public final g b;
    public final a c;
    public final y0c d;
    public final byb e;
    public final f f;

    public e(y5c y5cVar, g gVar, a aVar, y0c y0cVar, byb bybVar, f fVar) {
        y5cVar.getClass();
        gVar.getClass();
        y0cVar.getClass();
        fVar.getClass();
        this.a = y5cVar;
        this.b = gVar;
        this.c = aVar;
        this.d = y0cVar;
        this.e = bybVar;
        this.f = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.f4c
    public final Object a(CoroutineContext coroutineContext, View view, ContinuationImpl continuationImpl) {
        k$a k_a;
        CoroutineContext coroutineContext2;
        e eVar;
        Bitmap bitmap;
        CoroutineContext coroutineContext3;
        Rect rect;
        Bitmap bitmap2;
        e eVar2 = this;
        if (continuationImpl instanceof k$a) {
            k_a = (k$a) continuationImpl;
            int i2 = k_a.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k_a.f = i2 - Integer.MIN_VALUE;
            } else {
                k_a = new k$a(eVar2, continuationImpl);
            }
        } else {
            k_a = new k$a(eVar2, continuationImpl);
        }
        Object objA = k_a.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = k_a.f;
        if (i3 == 0) {
            kotlin.b.b(objA);
            k$d k_d = new k$d(eVar2, view, null);
            k_a.a = eVar2;
            coroutineContext2 = coroutineContext;
            k_a.b = coroutineContext2;
            k_a.f = 1;
            objA = eVar2.f.a("Screenshot", k_d, k_a);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            CoroutineContext coroutineContext4 = (CoroutineContext) k_a.b;
            e eVar3 = (e) k_a.a;
            kotlin.b.b(objA);
            coroutineContext2 = coroutineContext4;
            eVar2 = eVar3;
        } else {
            if (i3 == 2) {
                Bitmap bitmap3 = (Bitmap) k_a.c;
                coroutineContext2 = (CoroutineContext) k_a.b;
                e eVar4 = (e) k_a.a;
                kotlin.b.b(objA);
                bitmap = bitmap3;
                eVar = eVar4;
                coroutineContext3 = coroutineContext2;
                rect = (Rect) objA;
                if (rect == null) {
                    return new o3c(bitmap, 1);
                }
                f fVar = eVar.f;
                k$b k_b = new k$b(coroutineContext3, eVar, rect, bitmap, null);
                k_a.a = bitmap;
                k_a.b = null;
                k_a.c = null;
                k_a.f = 3;
                objA = fVar.a("Extract content corners", k_b, k_a);
                if (objA != coroutine_suspended) {
                    bitmap2 = bitmap;
                }
                return coroutine_suspended;
            }
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bitmap2 = (Bitmap) k_a.a;
            kotlin.b.b(objA);
        }
        return new o3c((List) objA, bitmap2);
        Bitmap bitmap4 = (Bitmap) objA;
        if (bitmap4 == null) {
            return new o3c((Bitmap) null, 3);
        }
        f fVar2 = eVar2.f;
        k$c k_c = new k$c(eVar2, bitmap4, null);
        k_a.a = eVar2;
        k_a.b = coroutineContext2;
        k_a.c = bitmap4;
        k_a.f = 2;
        Object objA2 = fVar2.a("Scan bounds", k_c, k_a);
        if (objA2 != coroutine_suspended) {
            eVar = eVar2;
            bitmap = bitmap4;
            objA = objA2;
            coroutineContext3 = coroutineContext2;
            rect = (Rect) objA;
            if (rect == null) {
                return new o3c(bitmap, 1);
            }
            f fVar3 = eVar.f;
            k$b k_b2 = new k$b(coroutineContext3, eVar, rect, bitmap, null);
            k_a.a = bitmap;
            k_a.b = null;
            k_a.c = null;
            k_a.f = 3;
            objA = fVar3.a("Extract content corners", k_b2, k_a);
            if (objA != coroutine_suspended) {
                bitmap2 = bitmap;
                return new o3c((List) objA, bitmap2);
            }
        }
        return coroutine_suspended;
    }
}
