package com.newleaf.app.android.victor.ad.backup;

import com.newleaf.app.android.victor.bean.PlayInfo;
import defpackage.fc;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nq8;
import defpackage.rq8;
import defpackage.rv;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.backup.AdBackupPlayActivity$startPlayer$1", f = "AdBackupPlayActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AdBackupPlayActivity$startPlayer$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AdBackupPlayActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBackupPlayActivity$startPlayer$1(AdBackupPlayActivity adBackupPlayActivity, Continuation<? super AdBackupPlayActivity$startPlayer$1> continuation) {
        super(2, continuation);
        this.this$0 = adBackupPlayActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdBackupPlayActivity$startPlayer$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdBackupPlayActivity$startPlayer$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String playURL;
        String play_info;
        PlayInfo playInfo;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        AdBackupPlayActivity adBackupPlayActivity = this.this$0;
        int i2 = AdBackupPlayActivity.J;
        AdBackupBean adBackupBeanJ = ((fc) adBackupPlayActivity.D()).j();
        if (adBackupBeanJ == null || adBackupBeanJ.getType() != 2) {
            AdBackupBean adBackupBeanJ2 = ((fc) this.this$0.D()).j();
            if (adBackupBeanJ2 == null || (play_info = adBackupBeanJ2.getPlay_info()) == null) {
                playURL = null;
            } else {
                List listA = rq8.a(play_info);
                if (listA == null || (playInfo = (PlayInfo) CollectionsKt.R(0, listA)) == null || (playURL = playInfo.getPlayURL()) == null) {
                    return Unit.a;
                }
            }
        } else {
            AdBackupBean adBackupBeanJ3 = ((fc) this.this$0.D()).j();
            if (adBackupBeanJ3 == null || (playURL = adBackupBeanJ3.getPlay_url()) == null) {
                return Unit.a;
            }
        }
        if (playURL == null || playURL.length() <= 0) {
            rv.C("AdBackupPlayActivity", "ad play url is null");
        } else {
            this.this$0.L().u(playURL);
            Boxing.boxInt(nq8.f(this.this$0.L(), 0, null, 6));
        }
        return Unit.a;
    }
}
