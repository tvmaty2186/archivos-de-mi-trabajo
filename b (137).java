package androidx.compose.foundation.gestures;

import defpackage.d68;
import defpackage.i28;
import defpackage.j2b;
import defpackage.m55;
import defpackage.xe2;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements d68, xe2 {
    public final /* synthetic */ xe2 a;
    public boolean b;
    public boolean c;
    public final kotlinx.coroutines.sync.a d;

    public b(i28 i28Var) {
        i28Var.getClass();
        this.a = i28Var;
        this.d = new kotlinx.coroutines.sync.a(false);
    }

    @Override // defpackage.xe2
    public final int B(float f) {
        return this.a.B(f);
    }

    @Override // defpackage.xe2
    public final float C(long j) {
        return this.a.C(j);
    }

    @Override // defpackage.xe2
    public final float G(float f) {
        return this.a.G(f);
    }

    @Override // defpackage.xe2
    public final float getDensity() {
        return this.a.getDensity();
    }

    @Override // defpackage.xe2
    public final float getFontScale() {
        return this.a.getFontScale();
    }

    @Override // defpackage.xe2
    public final long t(long j) {
        return this.a.t(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.d68
    public final Object v(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$tryAwaitRelease$1 pressGestureScopeImpl$tryAwaitRelease$1;
        if (continuationImpl instanceof PressGestureScopeImpl$tryAwaitRelease$1) {
            pressGestureScopeImpl$tryAwaitRelease$1 = (PressGestureScopeImpl$tryAwaitRelease$1) continuationImpl;
            int i2 = pressGestureScopeImpl$tryAwaitRelease$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$tryAwaitRelease$1.label = i2 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
            }
        } else {
            pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
        }
        Object obj = pressGestureScopeImpl$tryAwaitRelease$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = pressGestureScopeImpl$tryAwaitRelease$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (!this.b && !this.c) {
                pressGestureScopeImpl$tryAwaitRelease$1.L$0 = this;
                pressGestureScopeImpl$tryAwaitRelease$1.label = 1;
                if (this.d.a(pressGestureScopeImpl$tryAwaitRelease$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (b) pressGestureScopeImpl$tryAwaitRelease$1.L$0;
            kotlin.b.b(obj);
        }
        return Boxing.boxBoolean(this.b);
    }
}
