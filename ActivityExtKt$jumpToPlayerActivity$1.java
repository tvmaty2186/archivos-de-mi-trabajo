package com.newleaf.app.android.victor.common;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.ActivityExtKt$jumpToPlayerActivity$1", f = "ActivityExt.kt", i = {1, 1}, l = {135, 442}, m = "invokeSuspend", n = {"hasCache", "$i$f$runOnMain"}, nl = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 445}, s = {"I$0", "I$1"}, v = 2)
final class ActivityExtKt$jumpToPlayerActivity$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $hallDataId;
    final /* synthetic */ boolean $isFixedChapter;
    final /* synthetic */ boolean $isFromDeeplink;
    final /* synthetic */ String $pageFrom;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ int $shelfId;
    final /* synthetic */ String $sonTabId;
    final /* synthetic */ int $subPageId;
    final /* synthetic */ Context $this_jumpToPlayerActivity;
    int I$0;
    int I$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityExtKt$jumpToPlayerActivity$1(String str, boolean z, String str2, Context context, String str3, String str4, int i2, String str5, int i3, int i4, String str6, boolean z2, Continuation<? super ActivityExtKt$jumpToPlayerActivity$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$isFromDeeplink = z;
        this.$reportInfo = str2;
        this.$this_jumpToPlayerActivity = context;
        this.$pageFrom = str3;
        this.$chapterId = str4;
        this.$shelfId = i2;
        this.$playTraceId = str5;
        this.$hallDataId = i3;
        this.$subPageId = i4;
        this.$sonTabId = str6;
        this.$isFixedChapter = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActivityExtKt$jumpToPlayerActivity$1(this.$bookId, this.$isFromDeeplink, this.$reportInfo, this.$this_jumpToPlayerActivity, this.$pageFrom, this.$chapterId, this.$shelfId, this.$playTraceId, this.$hallDataId, this.$subPageId, this.$sonTabId, this.$isFixedChapter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ActivityExtKt$jumpToPlayerActivity$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
    
        if (defpackage.ki1.S(r3, r5, r20) == r1) goto L19;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L21
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L15
            kotlin.b.b(r21)
            goto L7a
        L15:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r3
        L1b:
            kotlin.b.b(r21)
            r2 = r21
            goto L36
        L21:
            kotlin.b.b(r21)
            com.newleaf.app.android.victor.common.ActivityExtKt$jumpToPlayerActivity$1$hasCache$1 r2 = new com.newleaf.app.android.victor.common.ActivityExtKt$jumpToPlayerActivity$1$hasCache$1
            java.lang.String r6 = r0.$bookId
            r2.<init>(r6, r3)
            r0.label = r5
            r5 = 200(0xc8, double:9.9E-322)
            java.lang.Object r2 = kotlinx.coroutines.c.k(r5, r2, r0)
            if (r2 != r1) goto L36
            goto L79
        L36:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L40
            boolean r2 = r2.booleanValue()
            r8 = r2
            goto L41
        L40:
            r8 = 0
        L41:
            boolean r7 = r0.$isFromDeeplink
            java.lang.String r9 = r0.$bookId
            java.lang.String r10 = r0.$reportInfo
            android.content.Context r11 = r0.$this_jumpToPlayerActivity
            java.lang.String r12 = r0.$pageFrom
            java.lang.String r13 = r0.$chapterId
            int r14 = r0.$shelfId
            java.lang.String r15 = r0.$playTraceId
            int r2 = r0.$hallDataId
            int r5 = r0.$subPageId
            java.lang.String r6 = r0.$sonTabId
            boolean r4 = r0.$isFixedChapter
            pa2 r16 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            r17 = r5
            com.newleaf.app.android.victor.common.ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.common.ActivityExtKt$jumpToPlayerActivity$1$invokeSuspend$$inlined$runOnMain$1
            r18 = r6
            r6 = 0
            r16 = r2
            r19 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0.I$0 = r8
            r2 = 0
            r0.I$1 = r2
            r2 = 2
            r0.label = r2
            java.lang.Object r0 = defpackage.ki1.S(r3, r5, r0)
            if (r0 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.ActivityExtKt$jumpToPlayerActivity$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
