package com.newleaf.app.android.victor.deeplink;

import android.content.Context;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.ws1;
import defpackage.x94;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.DeeplinkManager$priorityDeeplink$20", f = "DeeplinkManager.kt", i = {}, l = {1027}, m = "invokeSuspend", n = {}, nl = {1026}, s = {}, v = 2)
final class DeeplinkManager$priorityDeeplink$20 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<SimpleBookInfo> $simpleBookInfo;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeeplinkManager$priorityDeeplink$20(Ref$ObjectRef<SimpleBookInfo> ref$ObjectRef, b bVar, Continuation<? super DeeplinkManager$priorityDeeplink$20> continuation) {
        super(2, continuation);
        this.$simpleBookInfo = ref$ObjectRef;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeeplinkManager$priorityDeeplink$20(this.$simpleBookInfo, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeeplinkManager$priorityDeeplink$20) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVar = (n3b) ji1.n(n3b.class);
            String book_id = this.$simpleBookInfo.element.getBook_id();
            book_id.getClass();
            this.label = 1;
            obj = n3bVar.m0(book_id, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        boolean zIsResponceOk = baseResp.isResponceOk();
        b bVar = this.this$0;
        if (zIsResponceOk) {
            SimpleBookInfo simpleBookInfo = (SimpleBookInfo) baseResp.data;
            bVar.k = simpleBookInfo;
            if (simpleBookInfo != null) {
                simpleBookInfo.setChapter_id(this.$simpleBookInfo.element.getChapter_id());
            }
            SimpleBookInfo simpleBookInfo2 = this.this$0.k;
            if (simpleBookInfo2 != null) {
                simpleBookInfo2.setBook_type(this.$simpleBookInfo.element.getBook_type());
            }
            SimpleBookInfo simpleBookInfo3 = this.this$0.k;
            if (simpleBookInfo3 != null) {
                simpleBookInfo3.setClipboardLinkParams(this.$simpleBookInfo.element.getClipboardLinkParams());
            }
            SimpleBookInfo simpleBookInfo4 = this.this$0.k;
            if (simpleBookInfo4 != null) {
                simpleBookInfo4.setCustomLinkParams(this.$simpleBookInfo.element.getCustomLinkParams());
            }
            SimpleBookInfo simpleBookInfo5 = this.this$0.k;
            if (simpleBookInfo5 != null) {
                simpleBookInfo5.setGoogleUacLinkParams(this.$simpleBookInfo.element.getGoogleUacLinkParams());
            }
            SimpleBookInfo simpleBookInfo6 = this.this$0.k;
            if (simpleBookInfo6 != null) {
                simpleBookInfo6.setDeepLinkParams(this.$simpleBookInfo.element.getDeepLinkParams());
            }
            SimpleBookInfo simpleBookInfo7 = this.this$0.k;
            if (simpleBookInfo7 != null) {
                simpleBookInfo7.setApplovinParams(this.$simpleBookInfo.element.getApplovinParams());
            }
            SimpleBookInfo simpleBookInfo8 = this.this$0.k;
            if (simpleBookInfo8 != null) {
                simpleBookInfo8.setAppLinkParams(this.$simpleBookInfo.element.getAppLinkParams());
            }
            Set set = x94.a;
            Context applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
            applicationContext.getClass();
            SimpleBookInfo simpleBookInfo9 = this.this$0.k;
            x94.n(applicationContext, simpleBookInfo9 != null ? simpleBookInfo9.getBook_pic() : null, null, 12);
        } else {
            b.a(bVar, "get simpleInfo request data not ok " + Boxing.boxInt(baseResp.code), -1);
        }
        return Unit.a;
    }
}
