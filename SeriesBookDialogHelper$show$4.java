package com.newleaf.app.android.victor.hall.series;

import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesPage;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.qc9;
import defpackage.rea;
import defpackage.sc9;
import defpackage.ws1;
import defpackage.xw5;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$4", f = "SeriesBookDialogHelper.kt", i = {1}, l = {Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE, 81}, m = "invokeSuspend", n = {"ret"}, nl = {81, Sdk.SDKError.Reason.TPAT_ERROR_VALUE}, s = {"L$0"}, v = 2)
final class SeriesBookDialogHelper$show$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $channelId;
    final /* synthetic */ Ref$BooleanRef $isUserCanceled;
    final /* synthetic */ ds5 $lifecycleOwner;
    final /* synthetic */ xw5 $loadingDialog;
    final /* synthetic */ w $manager;
    final /* synthetic */ String $prePageName;
    final /* synthetic */ String $seriesId;
    final /* synthetic */ int $shelfId;
    final /* synthetic */ int $shelfPosition;
    final /* synthetic */ String $sonChannelId;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$4$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$4$1", f = "SeriesBookDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $channelId;
        final /* synthetic */ Ref$BooleanRef $isUserCanceled;
        final /* synthetic */ ds5 $lifecycleOwner;
        final /* synthetic */ xw5 $loadingDialog;
        final /* synthetic */ w $manager;
        final /* synthetic */ String $prePageName;
        final /* synthetic */ BaseResp<BookDetailSeriesPage> $ret;
        final /* synthetic */ String $seriesId;
        final /* synthetic */ int $shelfId;
        final /* synthetic */ int $shelfPosition;
        final /* synthetic */ String $sonChannelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$BooleanRef ref$BooleanRef, xw5 xw5Var, BaseResp<BookDetailSeriesPage> baseResp, w wVar, ds5 ds5Var, String str, int i2, int i3, int i4, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isUserCanceled = ref$BooleanRef;
            this.$loadingDialog = xw5Var;
            this.$ret = baseResp;
            this.$manager = wVar;
            this.$lifecycleOwner = ds5Var;
            this.$prePageName = str;
            this.$shelfId = i2;
            this.$shelfPosition = i3;
            this.$channelId = i4;
            this.$sonChannelId = str2;
            this.$seriesId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isUserCanceled, this.$loadingDialog, this.$ret, this.$manager, this.$lifecycleOwner, this.$prePageName, this.$shelfId, this.$shelfPosition, this.$channelId, this.$sonChannelId, this.$seriesId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$isUserCanceled.element) {
                return Unit.a;
            }
            this.$loadingDialog.dismiss();
            boolean zIsResponceOk = this.$ret.isResponceOk();
            BaseResp<BookDetailSeriesPage> baseResp = this.$ret;
            if (!zIsResponceOk) {
                String strO = baseResp.msg;
                if (strO == null) {
                    strO = ji1.o(R.string.network_exception_des);
                }
                rea.j(strO);
                return Unit.a;
            }
            BookDetailSeriesPage bookDetailSeriesPage = baseResp.data;
            List<BookDetailSeriesItem> list = bookDetailSeriesPage != null ? bookDetailSeriesPage.getList() : null;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            List<BookDetailSeriesItem> list2 = list;
            if (list2.isEmpty()) {
                rea.g(R.string.common_no_data);
                return Unit.a;
            }
            String id = bookDetailSeriesPage != null ? bookDetailSeriesPage.getId() : null;
            if (id == null) {
                id = "";
            }
            String str = id.length() == 0 ? this.$seriesId : id;
            w wVar = this.$manager;
            if (!((wVar.J || wVar.N()) ? false : this.$lifecycleOwner.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED))) {
                return Unit.a;
            }
            qc9 qc9Var = qc9.a;
            String series_title = bookDetailSeriesPage != null ? bookDetailSeriesPage.getSeries_title() : null;
            String str2 = str;
            qc9Var.f(str2, "", series_title == null ? "" : series_title, list2, 1, 10, (bookDetailSeriesPage != null && bookDetailSeriesPage.is_finished() == 1) || list2.isEmpty(), null);
            w wVar2 = this.$manager;
            ds5 ds5Var = this.$lifecycleOwner;
            String str3 = this.$prePageName;
            int i2 = this.$shelfId;
            int i3 = this.$shelfPosition;
            int i4 = this.$channelId;
            String str4 = this.$sonChannelId;
            if ((wVar2.J || wVar2.N()) ? false : ds5Var.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                new sc9(wVar2, str3, i2, i3, i4, str4, str2).invoke();
            } else {
                qc9Var.a(str2);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesBookDialogHelper$show$4(String str, Ref$BooleanRef ref$BooleanRef, xw5 xw5Var, w wVar, ds5 ds5Var, String str2, int i2, int i3, int i4, String str3, Continuation<? super SeriesBookDialogHelper$show$4> continuation) {
        super(2, continuation);
        this.$seriesId = str;
        this.$isUserCanceled = ref$BooleanRef;
        this.$loadingDialog = xw5Var;
        this.$manager = wVar;
        this.$lifecycleOwner = ds5Var;
        this.$prePageName = str2;
        this.$shelfId = i2;
        this.$shelfPosition = i3;
        this.$channelId = i4;
        this.$sonChannelId = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesBookDialogHelper$show$4(this.$seriesId, this.$isUserCanceled, this.$loadingDialog, this.$manager, this.$lifecycleOwner, this.$prePageName, this.$shelfId, this.$shelfPosition, this.$channelId, this.$sonChannelId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeriesBookDialogHelper$show$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (defpackage.ki1.S(r2, r4, r17) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L18
            java.lang.Object r0 = r0.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r18)
            goto L6a
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            r0 = 0
            return r0
        L1f:
            kotlin.b.b(r18)
            r2 = r18
            goto L39
        L25:
            kotlin.b.b(r18)
            n3b r2 = defpackage.qp.c()
            java.lang.String r5 = r0.$seriesId
            r0.label = r4
            r6 = 10
            java.lang.Object r2 = r2.Y0(r5, r4, r6, r0)
            if (r2 != r1) goto L39
            goto L69
        L39:
            r7 = r2
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            pa2 r2 = defpackage.ow2.a
            yg4 r2 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$4$1 r4 = new com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$4$1
            kotlin.jvm.internal.Ref$BooleanRef r5 = r0.$isUserCanceled
            xw5 r6 = r0.$loadingDialog
            androidx.fragment.app.w r8 = r0.$manager
            ds5 r9 = r0.$lifecycleOwner
            java.lang.String r10 = r0.$prePageName
            int r11 = r0.$shelfId
            int r12 = r0.$shelfPosition
            int r13 = r0.$channelId
            java.lang.String r14 = r0.$sonChannelId
            java.lang.String r15 = r0.$seriesId
            r16 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r0 = defpackage.ki1.S(r2, r4, r0)
            if (r0 != r1) goto L6a
        L69:
            return r1
        L6a:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
