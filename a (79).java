package io.bidmachine.rendering.internal.detector.engagedclick;

import android.graphics.Bitmap;
import android.view.View;
import defpackage.ah4;
import defpackage.b6c;
import defpackage.f93;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mb0;
import defpackage.qib;
import defpackage.u57;
import defpackage.ws1;
import io.bidmachine.rendering.internal.meanbackground.g;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final int a;
    public final Lazy b;
    public final Lazy c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class b extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ Bitmap c;
        final /* synthetic */ Bitmap d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, Bitmap bitmap2, Continuation continuation) {
            super(2, continuation);
            this.c = bitmap;
            this.d = bitmap2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new b(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            a aVar = a.this;
            Bitmap bitmap = this.c;
            Bitmap bitmap2 = this.d;
            aVar.getClass();
            float[] fArrC = a.c(bitmap);
            float[] fArrC2 = a.c(bitmap2);
            int i2 = 0;
            for (int i3 = 0; i3 < 64; i3++) {
                if (Math.abs(fArrC[i3] - fArrC2[i3]) > 0.015686275f) {
                    i2++;
                }
            }
            return Boxing.boxDouble(((double) i2) / 64.0d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends Lambda implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final mb0 invoke() {
            return new mb0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends Lambda implements Function0 {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            int i2 = a.this.a;
            return new g(new b6c(i2, i2, u57.d), io.bidmachine.rendering.internal.d.f3246i, ((ah4) a.this.b.getValue()).a);
        }
    }

    public a(f93 f93Var) {
        f93Var.getClass();
        qib qibVar = f93Var.b;
        this.a = qibVar != null ? qibVar.a : 128;
        this.b = kotlin.a.b(c.a);
        this.c = kotlin.a.b(new d());
    }

    public static float[] c(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float[] fArr = new float[64];
        if (width > 0 && height > 0) {
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            float[] fArr2 = new float[64];
            int[] iArr2 = new int[64];
            for (int i2 = 0; i2 < height; i2++) {
                int i3 = (i2 * 8) / height;
                int i4 = i2 * width;
                for (int i5 = 0; i5 < width; i5++) {
                    int i6 = iArr[i4 + i5];
                    int i7 = (i3 * 8) + ((i5 * 8) / width);
                    fArr2[i7] = fArr2[i7] + ((((i6 & 255) * 0.114f) + ((((i6 >> 8) & 255) * 0.587f) + (((i6 >> 16) & 255) * 0.299f))) / 255.0f);
                    iArr2[i7] = iArr2[i7] + 1;
                }
            }
            for (int i8 = 0; i8 < 64; i8++) {
                int i9 = iArr2[i8];
                fArr[i8] = i9 > 0 ? fArr2[i8] / i9 : 0.0f;
            }
        }
        return fArr;
    }

    public final Object a(Bitmap bitmap, Bitmap bitmap2, ContinuationImpl continuationImpl) {
        return ki1.S(io.bidmachine.rendering.internal.d.f3246i.a(), new b(bitmap, bitmap2, null), continuationImpl);
    }

    public final Object b(View view, ContinuationImpl continuationImpl) {
        return ((g) this.c.getValue()).a(view, continuationImpl);
    }
}
