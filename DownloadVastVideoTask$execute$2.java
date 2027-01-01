package io.bidmachine.nativead.tasks;

import android.content.Context;
import android.net.Uri;
import defpackage.az5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.qub;
import defpackage.ws1;
import defpackage.y02;
import defpackage.yy5;
import defpackage.yza;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class DownloadVastVideoTask$execute$2 extends SuspendLambda implements Function2 {
    Object a;
    int b;
    final /* synthetic */ b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadVastVideoTask$execute$2(b bVar, Continuation continuation) {
        super(2, continuation);
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((DownloadVastVideoTask$execute$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DownloadVastVideoTask$execute$2(this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD;
        MediaFileTag pickedMediaFileTag;
        Object objA;
        Pair pair;
        Object objH;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.b.b(obj);
            b bVar = this.c;
            Context context = (Context) bVar.g.get();
            if (context == null) {
                px8 px8Var = Result.Companion;
                objD = qub.d(new Exception("Context is detached"));
            } else {
                try {
                    yza yzaVar = new yza();
                    yzaVar.b = CacheControl.Stream;
                    yzaVar.h(context, bVar.d, null);
                    VastAd vastAd = yzaVar.d;
                    String text = (vastAd == null || (pickedMediaFileTag = vastAd.getPickedMediaFileTag()) == null) ? null : pickedMediaFileTag.getText();
                    if (text == null || text.length() == 0) {
                        text = null;
                    }
                    if (text != null) {
                        px8 px8Var2 = Result.Companion;
                        objD = Result.m806constructorimpl(new Pair(text, yzaVar));
                    } else {
                        px8 px8Var3 = Result.Companion;
                        objD = Result.m806constructorimpl(new Result.Failure(new Exception("Vast video url is empty")));
                    }
                } catch (Exception e) {
                    az5.i(e);
                    px8 px8Var4 = Result.Companion;
                    objD = qub.d(e);
                }
            }
            Pair pair2 = (Pair) (Result.m812isFailureimpl(objD) ? null : objD);
            if (pair2 == null) {
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objD);
                if (thM809exceptionOrNullimpl == null) {
                    thM809exceptionOrNullimpl = new Exception("Unknown error");
                }
                objH = y02.h(thM809exceptionOrNullimpl);
            } else {
                yy5 yy5Var = new yy5(9);
                b bVar2 = this.c;
                c cVar = new c(bVar2.a, bVar2.b, yy5Var, (String) pair2.getFirst(), this.c.e);
                this.a = pair2;
                this.b = 1;
                objA = cVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair = pair2;
            }
            return Result.m805boximpl(objH);
        }
        if (i2 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pair = (Pair) this.a;
        kotlin.b.b(obj);
        objA = ((Result) obj).getValue();
        Uri uri = (Uri) (Result.m812isFailureimpl(objA) ? null : objA);
        if (uri != null) {
            objH = Result.m806constructorimpl(new Pair(uri, pair.getSecond()));
        } else {
            Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objA);
            if (thM809exceptionOrNullimpl2 == null) {
                thM809exceptionOrNullimpl2 = new Exception("Unknown error");
            }
            objH = y02.h(thM809exceptionOrNullimpl2);
        }
        return Result.m805boximpl(objH);
    }
}
