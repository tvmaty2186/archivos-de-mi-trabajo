package com.newleaf.app.android.victor.player.opening;

import android.os.Handler;
import com.newleaf.app.android.victor.bean.OpeningAnimConfig;
import com.newleaf.app.android.victor.player.opening.h;
import defpackage.a26;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n26;
import defpackage.px8;
import defpackage.rv;
import defpackage.t26;
import defpackage.vf7;
import defpackage.ws1;
import defpackage.y02;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.opening.OpeningAnimInterceptor$preparePlayResources$3", f = "OpeningAnimInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class OpeningAnimInterceptor$preparePlayResources$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ OpeningAnimConfig $cfg;
    final /* synthetic */ vf7 $pack;
    final /* synthetic */ int $token;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpeningAnimInterceptor$preparePlayResources$3(h hVar, OpeningAnimConfig openingAnimConfig, vf7 vf7Var, int i2, Continuation<? super OpeningAnimInterceptor$preparePlayResources$3> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$cfg = openingAnimConfig;
        this.$pack = vf7Var;
        this.$token = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpeningAnimInterceptor$preparePlayResources$3 openingAnimInterceptor$preparePlayResources$3 = new OpeningAnimInterceptor$preparePlayResources$3(this.this$0, this.$cfg, this.$pack, this.$token, continuation);
        openingAnimInterceptor$preparePlayResources$3.L$0 = obj;
        return openingAnimInterceptor$preparePlayResources$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((OpeningAnimInterceptor$preparePlayResources$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objH;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        vf7 vf7Var = this.$pack;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(new FileInputStream(vf7Var.a));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        FileInputStream fileInputStream = (FileInputStream) (Result.m812isFailureimpl(objH) ? null : objH);
        if (fileInputStream == null) {
            final h hVar = this.this$0;
            Handler handler = hVar.e;
            final int i2 = this.$token;
            handler.post(new Runnable() { // from class: com.newleaf.app.android.victor.player.opening.d
                @Override // java.lang.Runnable
                public final void run() {
                    h hVar2 = hVar;
                    if (i2 == hVar2.v) {
                        hVar2.g = OpeningAnimInterceptor$State.IDLE;
                    }
                }
            });
            return Unit.a;
        }
        kotlinx.coroutines.sync.a aVar = i.a;
        String animationVersion = this.$cfg.getAnimationVersion();
        animationVersion.getClass();
        t26 t26VarD = a26.d(fileInputStream, "opening_anim_".concat(animationVersion));
        final h hVar2 = this.this$0;
        final int i3 = this.$token;
        t26VarD.b(new n26() { // from class: tf7
            @Override // defpackage.n26
            public final void onResult(Object obj2) {
                h hVar3 = hVar2;
                hVar3.e.post(new u11(i3, hVar3, (v16) obj2, 16));
            }
        });
        final h hVar3 = this.this$0;
        final int i4 = this.$token;
        final vf7 vf7Var2 = this.$pack;
        t26VarD.a(new n26() { // from class: uf7
            @Override // defpackage.n26
            public final void onResult(Object obj2) {
                final Throwable th2 = (Throwable) obj2;
                final h hVar4 = hVar3;
                Handler handler2 = hVar4.e;
                final int i5 = i4;
                final vf7 vf7Var3 = vf7Var2;
                handler2.post(new Runnable() { // from class: com.newleaf.app.android.victor.player.opening.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        h hVar5 = hVar4;
                        if (i5 != hVar5.v) {
                            return;
                        }
                        rv.C("OpeningAnim", "composition parse failed: " + th2);
                        kotlinx.coroutines.sync.a aVar2 = i.a;
                        File file = vf7Var3.a;
                        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.a(new OpeningAnimResourceManager$deleteCorruptedFile$1(file, null));
                        hVar5.g = OpeningAnimInterceptor$State.IDLE;
                        hVar5.j();
                    }
                });
            }
        });
        return Unit.a;
    }
}
