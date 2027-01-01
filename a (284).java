package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch;

import androidx.compose.foundation.gestures.GestureCancellationException;
import defpackage.d68;
import defpackage.i28;
import defpackage.j2b;
import defpackage.m55;
import defpackage.xe2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements d68, xe2 {
    public final /* synthetic */ xe2 a;
    public boolean b;
    public boolean c;
    public final kotlinx.coroutines.sync.a d;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.PressGestureScopeImpl2", f = "Tap.kt", i = {}, l = {128}, m = "awaitRelease", n = {}, s = {})
    public final class C0362a extends ContinuationImpl {
        public /* synthetic */ Object a;
        public int c;

        public C0362a(Continuation<? super C0362a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            a aVar = a.this;
            aVar.getClass();
            int i2 = this.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                this.c = i2 - Integer.MIN_VALUE;
            } else {
                this = aVar.new C0362a(this);
            }
            Object objV = this.a;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = this.c;
            if (i3 == 0) {
                kotlin.b.b(objV);
                this.c = 1;
                objV = aVar.v(this);
                if (objV == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(objV);
            }
            if (((Boolean) objV).booleanValue()) {
                return Unit.a;
            }
            throw new GestureCancellationException("The press gesture was canceled.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.PressGestureScopeImpl2", f = "Tap.kt", i = {0}, l = {135}, m = "tryAwaitRelease", n = {"this"}, s = {"L$0"})
    public final class b extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return a.this.v(this);
        }
    }

    public a(i28 i28Var) {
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
        b bVar;
        if (continuationImpl instanceof b) {
            bVar = (b) continuationImpl;
            int i2 = bVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuationImpl);
            }
        } else {
            bVar = new b(continuationImpl);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bVar.d;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (!this.b && !this.c) {
                bVar.a = this;
                bVar.d = 1;
                if (this.d.a(bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (a) bVar.a;
            kotlin.b.b(obj);
        }
        return Boxing.boxBoolean(this.b);
    }
}
