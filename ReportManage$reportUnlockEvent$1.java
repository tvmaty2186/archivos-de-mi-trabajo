package com.newleaf.app.android.victor.report.kissreport;

import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.manager.l;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rd8;
import defpackage.ws1;
import defpackage.xxa;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$reportUnlockEvent$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$reportUnlockEvent$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapInfo;
    final /* synthetic */ int $chapNum;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $chapterPosition;
    final /* synthetic */ int $isAutoUnlock;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ String $tBookId;
    final /* synthetic */ int $unlockCost;
    final /* synthetic */ int $unlockType;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$reportUnlockEvent$1(c cVar, String str, String str2, int i2, int i3, int i4, int i5, String str3, int i6, String str4, String str5, String str6, Continuation<? super ReportManage$reportUnlockEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$bookId = str;
        this.$chapterId = str2;
        this.$chapterPosition = i2;
        this.$isAutoUnlock = i3;
        this.$unlockCost = i4;
        this.$unlockType = i5;
        this.$tBookId = str3;
        this.$chapNum = i6;
        this.$chapInfo = str4;
        this.$playTraceId = str5;
        this.$reportInfo = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$reportUnlockEvent$1(this.this$0, this.$bookId, this.$chapterId, this.$chapterPosition, this.$isAutoUnlock, this.$unlockCost, this.$unlockType, this.$tBookId, this.$chapNum, this.$chapInfo, this.$playTraceId, this.$reportInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$reportUnlockEvent$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        UserInfoDetail user_info;
        Account account;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$bookId;
        String str2 = this.$chapterId;
        int i2 = this.$chapterPosition;
        int i3 = this.$isAutoUnlock;
        int i4 = this.$unlockCost;
        int i5 = this.$unlockType;
        String str3 = this.$tBookId;
        int i6 = this.$chapNum;
        String str4 = this.$chapInfo;
        String str5 = this.$playTraceId;
        String str6 = this.$reportInfo;
        linkedHashMap.put("_story_id", str);
        linkedHashMap.put("_chap_id", str2);
        linkedHashMap.put("_chap_order_id", Boxing.boxInt(i2));
        linkedHashMap.put("is_auto_unlock", Boxing.boxInt(i3));
        linkedHashMap.put("vc_exp", Boxing.boxInt(i4));
        linkedHashMap.put("unlock_type", Boxing.boxInt(i5));
        linkedHashMap.put("t_book_id", str3);
        linkedHashMap.put("chap_num", Boxing.boxInt(i6));
        linkedHashMap.put("chap_info", str4);
        linkedHashMap.put("play_trace_id", str5);
        LinkedHashMap linkedHashMapA = rd8.a(str6);
        if (linkedHashMapA != null) {
            obj2 = str6;
            obj2 = linkedHashMapA;
        }
        obj2 = str6;
        linkedHashMap.put("report_info", obj2);
        l lVar = xxa.a;
        linkedHashMap.put("vip_status", Boxing.boxInt(lVar.x()));
        UserInfo userInfoB = lVar.B();
        linkedHashMap.put("pay_amount", Boxing.boxInt((userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) ? 0 : account.getPay_amount()));
        c cVar = this.this$0;
        cVar.getClass();
        cVar.I("m_checkpoint_unlock", "", linkedHashMap);
        return Unit.a;
    }
}
