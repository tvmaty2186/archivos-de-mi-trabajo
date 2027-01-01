package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.ad.CommonVideoCardData;
import com.newleaf.app.android.victor.player.ad.VoteAvailableResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.op0;
import defpackage.qp;
import defpackage.zy5;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public static final e a = new e();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(CommonVideoCardData commonVideoCardData, op0 op0Var, ContinuationImpl continuationImpl) {
        VoteAvailableChecker$check$1 voteAvailableChecker$check$1;
        String voteId;
        Function1 function1;
        VoteAvailableResp voteAvailableResp;
        if (continuationImpl instanceof VoteAvailableChecker$check$1) {
            voteAvailableChecker$check$1 = (VoteAvailableChecker$check$1) continuationImpl;
            int i2 = voteAvailableChecker$check$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voteAvailableChecker$check$1.label = i2 - Integer.MIN_VALUE;
            } else {
                voteAvailableChecker$check$1 = new VoteAvailableChecker$check$1(this, continuationImpl);
            }
        } else {
            voteAvailableChecker$check$1 = new VoteAvailableChecker$check$1(this, continuationImpl);
        }
        Object objX = voteAvailableChecker$check$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = voteAvailableChecker$check$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objX);
                if (commonVideoCardData.getJump_type() == 2 && (commonVideoCardData.getApp_page() == 6 || commonVideoCardData.getApp_page() == 7)) {
                    String book_id = commonVideoCardData.getBook_id();
                    if (book_id == null || book_id.length() == 0 || (voteId = commonVideoCardData.getVoteId()) == null || voteId.length() == 0) {
                        throw new ErrException("-5", "bookId is isNullOrEmpty or voteId is isNullOrEmpty", null, 4, null);
                    }
                    if (op0Var != null) {
                        op0Var.invoke(Boxing.boxBoolean(true));
                    }
                    n3b n3bVarC = qp.c();
                    String book_id2 = commonVideoCardData.getBook_id();
                    String str = "";
                    if (book_id2 == null) {
                        book_id2 = "";
                    }
                    String voteId2 = commonVideoCardData.getVoteId();
                    if (voteId2 != null) {
                        str = voteId2;
                    }
                    voteAvailableChecker$check$1.L$0 = SpillingKt.nullOutSpilledVariable(commonVideoCardData);
                    voteAvailableChecker$check$1.L$1 = op0Var;
                    voteAvailableChecker$check$1.label = 1;
                    objX = n3bVarC.X(book_id2, str, voteAvailableChecker$check$1);
                    function1 = op0Var;
                    if (objX == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(false);
            }
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function1 function2 = (Function1) voteAvailableChecker$check$1.L$1;
            kotlin.b.b(objX);
            function1 = function2;
            BaseResp baseResp = (BaseResp) objX;
            if (function1 != null) {
                function1.invoke(Boxing.boxBoolean(false));
            }
            return Boxing.boxBoolean((baseResp == null || !baseResp.isResponceOk() || (voteAvailableResp = (VoteAvailableResp) baseResp.data) == null) ? false : voteAvailableResp.getAvailable());
        } catch (Throwable th) {
            zy5 zy5Var = zy5.a;
            zy5.a.e("reelshort", "VoteAvailableChecker,check(),exception ==>" + th);
            if (op0Var != null) {
                op0Var.invoke(Boxing.boxBoolean(false));
            }
        }
    }
}
