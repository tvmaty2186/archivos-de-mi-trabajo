package com.newleaf.app.android.victor.hall.discover.dialog;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.gj;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.rea;
import defpackage.u82;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$Companion$show$job$2", f = "BookDetailDialog.kt", i = {1}, l = {110, 111}, m = "invokeSuspend", n = {"ret"}, nl = {109, 143}, s = {"L$0"}, v = 2)
final class BookDetailDialog$Companion$show$job$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Context $context;
    final /* synthetic */ Function0<Unit> $dismissCallback;
    final /* synthetic */ qr5 $lifecycle;
    final /* synthetic */ xw5 $loadingDialog;
    final /* synthetic */ w $manager;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $sceneName;
    final /* synthetic */ int $shelfId;
    final /* synthetic */ String $traceId;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$Companion$show$job$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$Companion$show$job$2$1", f = "BookDetailDialog.kt", i = {}, l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Unit> $dismissCallback;
        final /* synthetic */ qr5 $lifecycle;
        final /* synthetic */ xw5 $loadingDialog;
        final /* synthetic */ w $manager;
        final /* synthetic */ String $pageName;
        final /* synthetic */ String $reportInfo;
        final /* synthetic */ BaseResp<PlayletEntity> $ret;
        final /* synthetic */ String $sceneName;
        final /* synthetic */ int $shelfId;
        final /* synthetic */ String $traceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseResp<PlayletEntity> baseResp, String str, qr5 qr5Var, Context context, xw5 xw5Var, Function0<Unit> function0, w wVar, String str2, int i2, String str3, String str4, String str5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ret = baseResp;
            this.$bookId = str;
            this.$lifecycle = qr5Var;
            this.$context = context;
            this.$loadingDialog = xw5Var;
            this.$dismissCallback = function0;
            this.$manager = wVar;
            this.$pageName = str2;
            this.$shelfId = i2;
            this.$traceId = str3;
            this.$reportInfo = str4;
            this.$sceneName = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ret, this.$bookId, this.$lifecycle, this.$context, this.$loadingDialog, this.$dismissCallback, this.$manager, this.$pageName, this.$shelfId, this.$traceId, this.$reportInfo, this.$sceneName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ef  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (this.$ret.isSuccess()) {
                    xxa.a.B0(this.$ret.data.getAd_free_status());
                    if (this.$ret.data.getStatus() == 2) {
                        rea.l(R.string.book_offline_tips);
                        LiveEventBus.get("book_offline").post(this.$bookId);
                    } else {
                        if (this.$lifecycle.b() == Lifecycle$State.RESUMED) {
                            if (this.$ret.data.is_preview() == 1 || this.$ret.data.getOnline_count_down() > 0) {
                                PlayletEntity playletEntity = this.$ret.data;
                                playletEntity.getClass();
                                this.label = 1;
                                pa2 pa2Var = ow2.a;
                                Object objS = ki1.S(u82.b, new BookDetailDialog$Companion$cacheTrailerData$2(playletEntity, null), this);
                                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                                    objS = Unit.a;
                                }
                                if (objS == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                        ConcurrentLinkedQueue concurrentLinkedQueue = gj.a;
                        Preload preLoad = this.$ret.data.getPreLoad();
                        gj.b(preLoad != null ? preLoad.getPlay_info() : null, "BookDetailDialog}");
                    }
                } else {
                    Context context = this.$context;
                    context.getClass();
                    rea.h((Activity) context, R.string.network_exception_des);
                }
                this.$loadingDialog.dismiss();
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            BookDetailDialog bookDetailDialog = new BookDetailDialog();
            Function0<Unit> function0 = this.$dismissCallback;
            w wVar = this.$manager;
            BaseResp<PlayletEntity> baseResp = this.$ret;
            String str = this.$pageName;
            int i3 = this.$shelfId;
            String str2 = this.$traceId;
            String str3 = this.$reportInfo;
            String str4 = this.$sceneName;
            Bundle bundle = new Bundle();
            bundle.putSerializable(ModuleConfig.BOOK_INFO, baseResp.data);
            bundle.putString("page_name", str);
            bundle.putInt("shelf_id", i3);
            bundle.putString("play_trace_id", str2);
            bundle.putString("report_info", str3);
            bundle.putString("_scene_name", str4);
            bookDetailDialog.setArguments(bundle);
            bookDetailDialog.l = function0;
            bookDetailDialog.show(wVar, "BookDetailDialog");
            ConcurrentLinkedQueue concurrentLinkedQueue2 = gj.a;
            Preload preLoad2 = this.$ret.data.getPreLoad();
            gj.b(preLoad2 != null ? preLoad2.getPlay_info() : null, "BookDetailDialog}");
            this.$loadingDialog.dismiss();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookDetailDialog$Companion$show$job$2(String str, qr5 qr5Var, Context context, xw5 xw5Var, Function0<Unit> function0, w wVar, String str2, int i2, String str3, String str4, String str5, Continuation<? super BookDetailDialog$Companion$show$job$2> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$lifecycle = qr5Var;
        this.$context = context;
        this.$loadingDialog = xw5Var;
        this.$dismissCallback = function0;
        this.$manager = wVar;
        this.$pageName = str2;
        this.$shelfId = i2;
        this.$traceId = str3;
        this.$reportInfo = str4;
        this.$sceneName = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BookDetailDialog$Companion$show$job$2(this.$bookId, this.$lifecycle, this.$context, this.$loadingDialog, this.$dismissCallback, this.$manager, this.$pageName, this.$shelfId, this.$traceId, this.$reportInfo, this.$sceneName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BookDetailDialog$Companion$show$job$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0072, code lost:
    
        if (defpackage.ki1.S(r2, r4, r18) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L18
            java.lang.Object r0 = r0.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r19)
            goto L75
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            r0 = 0
            return r0
        L1f:
            kotlin.b.b(r19)
            r2 = r19
            goto L3f
        L25:
            kotlin.b.b(r19)
            java.lang.Class<n3b> r2 = defpackage.n3b.class
            java.lang.Object r2 = defpackage.ji1.n(r2)
            r2.getClass()
            n3b r2 = (defpackage.n3b) r2
            java.lang.String r5 = r0.$bookId
            r0.label = r4
            r4 = 0
            java.lang.Object r2 = r2.U1(r5, r4, r0)
            if (r2 != r1) goto L3f
            goto L74
        L3f:
            r5 = r2
            com.newleaf.app.android.victor.base.BaseResp r5 = (com.newleaf.app.android.victor.base.BaseResp) r5
            pa2 r2 = defpackage.ow2.a
            yg4 r2 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$Companion$show$job$2$1 r4 = new com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$Companion$show$job$2$1
            java.lang.String r6 = r0.$bookId
            qr5 r7 = r0.$lifecycle
            android.content.Context r8 = r0.$context
            xw5 r9 = r0.$loadingDialog
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r0.$dismissCallback
            androidx.fragment.app.w r11 = r0.$manager
            java.lang.String r12 = r0.$pageName
            int r13 = r0.$shelfId
            java.lang.String r14 = r0.$traceId
            java.lang.String r15 = r0.$reportInfo
            java.lang.String r3 = r0.$sceneName
            r17 = 0
            r16 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r3
            r3 = 2
            r0.label = r3
            java.lang.Object r0 = defpackage.ki1.S(r2, r4, r0)
            if (r0 != r1) goto L75
        L74:
            return r1
        L75:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$Companion$show$job$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
