package com.newleaf.app.android.victor.notification;

import android.content.Context;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notification.PushWorkManage$sendAlarm$1", f = "PushWorkManage.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"$this$launch"}, nl = {MBSupportMuteAdType.REWARD_VIDEO}, s = {"L$0"}, v = 2)
final class PushWorkManage$sendAlarm$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushWorkManage$sendAlarm$1(Context context, Continuation<? super PushWorkManage$sendAlarm$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PushWorkManage$sendAlarm$1 pushWorkManage$sendAlarm$1 = new PushWorkManage$sendAlarm$1(this.$context, continuation);
        pushWorkManage$sendAlarm$1.L$0 = obj;
        return pushWorkManage$sendAlarm$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PushWorkManage$sendAlarm$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002e -> B:14:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            ws1 r0 = (defpackage.ws1) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L1a
            if (r2 != r3) goto L13
            kotlin.b.b(r7)
            goto L31
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L1a:
            kotlin.b.b(r7)
        L1d:
            boolean r7 = defpackage.abc.C(r0)
            if (r7 == 0) goto L4a
            r6.L$0 = r0
            r6.label = r3
            r4 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r7 = defpackage.l8c.e(r4, r6)
            if (r7 != r1) goto L31
            return r1
        L31:
            android.content.Intent r7 = new android.content.Intent
            r7.<init>()
            java.lang.String r2 = "com.newleaf.app.android.victor.work_action"
            r7.setAction(r2)
            java.lang.String r2 = "type"
            java.lang.String r4 = "ForegroundService Coroutine"
            r7.putExtra(r2, r4)
            java.util.concurrent.CopyOnWriteArrayList r2 = defpackage.dd8.a
            android.content.Context r2 = r6.$context
            defpackage.dd8.a(r2, r7)
            goto L1d
        L4a:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.notification.PushWorkManage$sendAlarm$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
