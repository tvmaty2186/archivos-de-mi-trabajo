package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import defpackage.xxa;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "InteractViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class InteractViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HashMap $params$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, a aVar, HashMap map) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = aVar;
        this.$params$inlined = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InteractViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 interactViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new InteractViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0, this.$params$inlined);
        interactViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return interactViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        boolean zIsResponceOk = this.$resp$inlined.isResponceOk();
        a aVar = this.this$0;
        if (zIsResponceOk) {
            HashMap map = this.$params$inlined;
            aVar.getClass();
            try {
                String str = (String) map.get("sid");
                if (str != null) {
                    int i2 = Integer.parseInt(str);
                    if (i2 == 2) {
                        g gVar = g.a;
                        g.l0();
                    } else if (i2 == 3) {
                        g gVar2 = g.a;
                        g.m0();
                    } else if (i2 == 4) {
                        g gVar3 = g.a;
                        g.k0();
                    } else if (i2 == 5) {
                        g gVar4 = g.a;
                        g.n0();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            g gVar5 = g.a;
            g.b0(this.$params$inlined);
            l lVar = xxa.a;
            if (!lVar.w0((UserInfo) this.$resp$inlined.data)) {
                a aVar2 = this.this$0;
                InteractEntity interactEntity = aVar2.s;
                String chapter_id = interactEntity != null ? interactEntity.getChapter_id() : null;
                chapter_id.getClass();
                a.G(aVar2, null, chapter_id, 0, 0, 61);
            }
            c cVar = lt8.a;
            cVar.B(false);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).post("player");
            com.newleaf.app.android.victor.fcm.b.b();
            com.newleaf.app.android.victor.util.b.j();
            cVar.d(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, lVar.d(), "chap_play_scene", "player", "play_unlock_chapter");
            com.newleaf.app.android.victor.util.b.l();
        } else {
            aVar.b.setValue(Boxing.boxInt(0));
            rea.g(R.string.login_fail);
            c.r(lt8.a, String.valueOf(this.$resp$inlined.code), this.$resp$inlined.msg, "binding", null, null, 120);
        }
        return Unit.a;
    }
}
