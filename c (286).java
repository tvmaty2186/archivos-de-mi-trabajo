package com.crazymaple.reelshort.comic.read.activity;

import android.content.Intent;
import android.util.LruCache;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.ComicUrl;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.database.ComicBookCacheEntity;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import defpackage.ag1;
import defpackage.b46;
import defpackage.cd1;
import defpackage.d11;
import defpackage.dd0;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.ed0;
import defpackage.gh1;
import defpackage.hb;
import defpackage.hh1;
import defpackage.if8;
import defpackage.ih1;
import defpackage.j2b;
import defpackage.jv2;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.op0;
import defpackage.ow2;
import defpackage.oz;
import defpackage.pa2;
import defpackage.qd0;
import defpackage.qp;
import defpackage.r94;
import defpackage.rv;
import defpackage.sf1;
import defpackage.sg1;
import defpackage.tg1;
import defpackage.tm9;
import defpackage.ve1;
import defpackage.wd0;
import defpackage.wg1;
import defpackage.xxa;
import defpackage.yg4;
import defpackage.yo0;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends dd0 {
    public final mr6 U = new mr6();
    public final LruCache V = new LruCache(3);
    public final mr6 W = new mr6();
    public final mr6 X = new mr6();
    public final mr6 Y;
    public final mr6 Z;
    public final mr6 a0;
    public String b0;
    public final mr6 c0;
    public boolean d0;
    public boolean e0;
    public final LinkedHashMap f0;
    public volatile boolean g0;
    public final ArrayList h0;

    public c() {
        Boolean bool = Boolean.FALSE;
        this.Y = new mr6(new Pair(bool, 0));
        this.Z = new mr6(Boolean.TRUE);
        this.a0 = new mr6();
        this.b0 = "";
        this.c0 = new mr6(new Pair(bool, 0));
        this.f0 = new LinkedHashMap();
        this.h0 = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object E(c cVar, String str, ContinuationImpl continuationImpl) {
        ComicViewModel$getBookDetail$1 comicViewModel$getBookDetail$1;
        cVar.getClass();
        if (continuationImpl instanceof ComicViewModel$getBookDetail$1) {
            comicViewModel$getBookDetail$1 = (ComicViewModel$getBookDetail$1) continuationImpl;
            int i2 = comicViewModel$getBookDetail$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                comicViewModel$getBookDetail$1.label = i2 - Integer.MIN_VALUE;
            } else {
                comicViewModel$getBookDetail$1 = new ComicViewModel$getBookDetail$1(cVar, continuationImpl);
            }
        } else {
            comicViewModel$getBookDetail$1 = new ComicViewModel$getBookDetail$1(cVar, continuationImpl);
        }
        Object objD = comicViewModel$getBookDetail$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = comicViewModel$getBookDetail$1.label;
        if (i3 == 0) {
            kotlin.b.b(objD);
            if8 if8VarA = qp.a();
            if8VarA.getClass();
            comicViewModel$getBookDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            comicViewModel$getBookDetail$1.label = 1;
            objD = if8VarA.d(str, null, null, comicViewModel$getBookDetail$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objD);
        }
        BaseResp baseResp = (BaseResp) objD;
        if (baseResp != null) {
            return (BookDetailEntity) baseResp.data;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2 A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:51:0x010b A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0130 A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:64:0x014c A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:67:0x015b A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0169 A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0174 A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ba A[Catch: all -> 0x011b, TRY_ENTER, TryCatch #5 {all -> 0x011b, blocks: (B:46:0x00ea, B:48:0x00f2, B:49:0x0105, B:51:0x010b, B:53:0x0117, B:56:0x011e, B:57:0x012a, B:59:0x0130, B:61:0x013c, B:62:0x0140, B:64:0x014c, B:65:0x0153, B:67:0x015b, B:68:0x0162, B:70:0x0169, B:72:0x0174, B:76:0x01ba, B:77:0x01dd), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:89:0x0214 A[Catch: all -> 0x0058, TryCatch #4 {all -> 0x0058, blocks: (B:14:0x0053, B:95:0x0258, B:87:0x01f2, B:89:0x0214), top: B:109:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0253  */
    /* JADX WARN: Code duplicated, block: B:92:0x0254  */
    /* JADX WARN: Code duplicated, block: B:94:0x0256 A[DONT_INVERT, PHI: r7
      0x0256: PHI (r7v7 boolean) = (r7v6 boolean), (r7v8 boolean) binds: [B:88:0x0212, B:93:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0258 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #4 {all -> 0x0058, blocks: (B:14:0x0053, B:95:0x0258, B:87:0x01f2, B:89:0x0214), top: B:109:0x0031 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x01ba, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object F(c cVar, String str, boolean z, boolean z2, Function1 function1, Function0 function0, ContinuationImpl continuationImpl) {
        ComicViewModel$getPayModelNet$1 comicViewModel$getPayModelNet$1;
        Function1 function2;
        Function0 function3;
        boolean z3;
        String str2;
        int i2;
        BaseResp baseResp;
        long jCurrentTimeMillis;
        List<VipSkuDetail> vip_list;
        List<VipSkuDetail> adVipList;
        yg4 yg4Var;
        ComicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1 comicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1;
        yg4 yg4Var2;
        ComicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1;
        boolean z4;
        boolean z5 = z2;
        cVar.getClass();
        if (continuationImpl instanceof ComicViewModel$getPayModelNet$1) {
            comicViewModel$getPayModelNet$1 = (ComicViewModel$getPayModelNet$1) continuationImpl;
            int i3 = comicViewModel$getPayModelNet$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                comicViewModel$getPayModelNet$1.label = i3 - Integer.MIN_VALUE;
            } else {
                comicViewModel$getPayModelNet$1 = new ComicViewModel$getPayModelNet$1(cVar, continuationImpl);
            }
        } else {
            comicViewModel$getPayModelNet$1 = new ComicViewModel$getPayModelNet$1(cVar, continuationImpl);
        }
        Object obj = comicViewModel$getPayModelNet$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = comicViewModel$getPayModelNet$1.label;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    i2 = comicViewModel$getPayModelNet$1.I$0;
                    z5 = comicViewModel$getPayModelNet$1.Z$1;
                    z3 = comicViewModel$getPayModelNet$1.Z$0;
                    Function0 function4 = (Function0) comicViewModel$getPayModelNet$1.L$2;
                    Function1 function5 = (Function1) comicViewModel$getPayModelNet$1.L$1;
                    str2 = (String) comicViewModel$getPayModelNet$1.L$0;
                    try {
                        kotlin.b.b(obj);
                        function3 = function4;
                        function2 = function5;
                        try {
                            baseResp = (BaseResp) obj;
                            if (baseResp.isResponceOk()) {
                                throw new ErrException("-5", "getPayModeV2 fail " + baseResp.code + "," + str2, null, 4, null);
                            }
                            T t = baseResp.data;
                            t.getClass();
                            UnlockModelBean unlockModelBean = (UnlockModelBean) t;
                            cVar.D = unlockModelBean;
                            for (SkuDetail skuDetail : unlockModelBean.getFast_pay_list()) {
                                if (skuDetail.getCount_down() > 0) {
                                    tm9.a(skuDetail);
                                }
                            }
                            for (SkuDetail skuDetail2 : cVar.D.getFast_pay_list_paypal()) {
                                if (skuDetail2.getCount_down() > 0) {
                                    tm9.a(skuDetail2);
                                }
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            vip_list = cVar.D.getVip_list();
                            if (vip_list != null) {
                                mq5.j(vip_list, Boxing.boxLong(jCurrentTimeMillis));
                            }
                            adVipList = cVar.D.getAdVipList();
                            if (adVipList != null) {
                                mq5.j(adVipList, Boxing.boxLong(jCurrentTimeMillis));
                            }
                            cVar.D.setServiceData(true);
                            if (z3) {
                                cVar.z().postValue(cVar.D);
                            }
                            if (function3 != null) {
                                pa2 pa2Var = ow2.a;
                                yg4Var = b46.a;
                                comicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1 = new ComicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1(null, function3);
                                comicViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                comicViewModel$getPayModelNet$1.L$1 = function2;
                                comicViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                                comicViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(baseResp);
                                comicViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function3);
                                comicViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(comicViewModel$getPayModelNet$1);
                                comicViewModel$getPayModelNet$1.Z$0 = z3;
                                comicViewModel$getPayModelNet$1.Z$1 = z5;
                                comicViewModel$getPayModelNet$1.I$0 = i2;
                                comicViewModel$getPayModelNet$1.J$0 = jCurrentTimeMillis;
                                comicViewModel$getPayModelNet$1.I$1 = 0;
                                comicViewModel$getPayModelNet$1.I$2 = 0;
                                comicViewModel$getPayModelNet$1.label = 2;
                                if (ki1.S(yg4Var, comicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1, comicViewModel$getPayModelNet$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                            String string = th.toString();
                            cVar2.getClass();
                            com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, "-1", string, "api/comic/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                            if (function2 != null) {
                                pa2 pa2Var2 = ow2.a;
                                yg4Var2 = b46.a;
                                comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new ComicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                                comicViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                comicViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                                comicViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                                comicViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                comicViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                                comicViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(comicViewModel$getPayModelNet$1);
                                comicViewModel$getPayModelNet$1.Z$0 = z3;
                                comicViewModel$getPayModelNet$1.Z$1 = z5;
                                comicViewModel$getPayModelNet$1.I$0 = 0;
                                comicViewModel$getPayModelNet$1.I$1 = 0;
                                comicViewModel$getPayModelNet$1.label = 3;
                                if (ki1.S(yg4Var2, comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, comicViewModel$getPayModelNet$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                z4 = z3;
                                z3 = z4;
                                if (z3) {
                                    cVar.z().postValue(null);
                                }
                            } else if (z3) {
                                cVar.z().postValue(null);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        function3 = function4;
                        function2 = function5;
                    }
                } else if (i4 == 2) {
                    boolean z6 = comicViewModel$getPayModelNet$1.Z$1;
                    boolean z7 = comicViewModel$getPayModelNet$1.Z$0;
                    Function0 function6 = (Function0) comicViewModel$getPayModelNet$1.L$2;
                    Function1 function7 = (Function1) comicViewModel$getPayModelNet$1.L$1;
                    String str3 = (String) comicViewModel$getPayModelNet$1.L$0;
                    try {
                        kotlin.b.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        function3 = function6;
                        function2 = function7;
                        str2 = str3;
                        z3 = z7;
                        z5 = z6;
                        com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                        String string2 = th.toString();
                        cVar3.getClass();
                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar3, "-1", string2, "api/comic/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                        if (function2 != null) {
                            pa2 pa2Var3 = ow2.a;
                            yg4Var2 = b46.a;
                            comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new ComicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                            comicViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            comicViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                            comicViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                            comicViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                            comicViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                            comicViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(comicViewModel$getPayModelNet$1);
                            comicViewModel$getPayModelNet$1.Z$0 = z3;
                            comicViewModel$getPayModelNet$1.Z$1 = z5;
                            comicViewModel$getPayModelNet$1.I$0 = 0;
                            comicViewModel$getPayModelNet$1.I$1 = 0;
                            comicViewModel$getPayModelNet$1.label = 3;
                            if (ki1.S(yg4Var2, comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, comicViewModel$getPayModelNet$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            z4 = z3;
                            z3 = z4;
                            if (z3) {
                                cVar.z().postValue(null);
                            }
                        } else if (z3) {
                            cVar.z().postValue(null);
                        }
                    }
                } else {
                    if (i4 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z4 = comicViewModel$getPayModelNet$1.Z$0;
                    kotlin.b.b(obj);
                    z3 = z4;
                    if (z3) {
                        cVar.z().postValue(null);
                    }
                }
                com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                String string3 = th.toString();
                cVar4.getClass();
                com.newleaf.app.android.victor.report.kissreport.c.s(cVar4, "-1", string3, "api/comic/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                if (function2 != null) {
                    pa2 pa2Var4 = ow2.a;
                    yg4Var2 = b46.a;
                    comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new ComicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                    comicViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    comicViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    comicViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                    comicViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                    comicViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                    comicViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(comicViewModel$getPayModelNet$1);
                    comicViewModel$getPayModelNet$1.Z$0 = z3;
                    comicViewModel$getPayModelNet$1.Z$1 = z5;
                    comicViewModel$getPayModelNet$1.I$0 = 0;
                    comicViewModel$getPayModelNet$1.I$1 = 0;
                    comicViewModel$getPayModelNet$1.label = 3;
                    if (ki1.S(yg4Var2, comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, comicViewModel$getPayModelNet$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z4 = z3;
                    z3 = z4;
                    if (z3) {
                        cVar.z().postValue(null);
                    }
                } else if (z3) {
                    cVar.z().postValue(null);
                }
            } else {
                kotlin.b.b(obj);
                if (cVar.g0 && !z5) {
                    return Unit.a;
                }
                cVar.g0 = true;
                try {
                    p pVar = p.a;
                    int i5 = !p.r() ? 1 : 0;
                    if8 if8VarA = qp.a();
                    comicViewModel$getPayModelNet$1.L$0 = str;
                    function2 = function1;
                    try {
                        comicViewModel$getPayModelNet$1.L$1 = function2;
                        function3 = function0;
                        try {
                            comicViewModel$getPayModelNet$1.L$2 = function3;
                            z = z;
                            try {
                                comicViewModel$getPayModelNet$1.Z$0 = z;
                                comicViewModel$getPayModelNet$1.Z$1 = z5;
                                comicViewModel$getPayModelNet$1.I$0 = i5;
                                comicViewModel$getPayModelNet$1.label = 1;
                                Object objF = if8VarA.f(str, i5, comicViewModel$getPayModelNet$1);
                                if (objF == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i2 = i5;
                                obj = objF;
                                z3 = z;
                                str2 = str;
                                baseResp = (BaseResp) obj;
                                if (baseResp.isResponceOk()) {
                                    throw new ErrException("-5", "getPayModeV2 fail " + baseResp.code + "," + str2, null, 4, null);
                                }
                                T t2 = baseResp.data;
                                t2.getClass();
                                UnlockModelBean unlockModelBean2 = (UnlockModelBean) t2;
                                cVar.D = unlockModelBean2;
                                while (r4.hasNext()) {
                                    if (skuDetail.getCount_down() > 0) {
                                        tm9.a(skuDetail);
                                    }
                                }
                                while (r4.hasNext()) {
                                    if (skuDetail2.getCount_down() > 0) {
                                        tm9.a(skuDetail2);
                                    }
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                vip_list = cVar.D.getVip_list();
                                if (vip_list != null) {
                                    mq5.j(vip_list, Boxing.boxLong(jCurrentTimeMillis));
                                }
                                adVipList = cVar.D.getAdVipList();
                                if (adVipList != null) {
                                    mq5.j(adVipList, Boxing.boxLong(jCurrentTimeMillis));
                                }
                                cVar.D.setServiceData(true);
                                if (z3) {
                                    cVar.z().postValue(cVar.D);
                                }
                                if (function3 != null) {
                                    pa2 pa2Var5 = ow2.a;
                                    yg4Var = b46.a;
                                    comicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1 = new ComicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1(null, function3);
                                    comicViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                    comicViewModel$getPayModelNet$1.L$1 = function2;
                                    comicViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                                    comicViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(baseResp);
                                    comicViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function3);
                                    comicViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(comicViewModel$getPayModelNet$1);
                                    comicViewModel$getPayModelNet$1.Z$0 = z3;
                                    comicViewModel$getPayModelNet$1.Z$1 = z5;
                                    comicViewModel$getPayModelNet$1.I$0 = i2;
                                    comicViewModel$getPayModelNet$1.J$0 = jCurrentTimeMillis;
                                    comicViewModel$getPayModelNet$1.I$1 = 0;
                                    comicViewModel$getPayModelNet$1.I$2 = 0;
                                    comicViewModel$getPayModelNet$1.label = 2;
                                    if (ki1.S(yg4Var, comicViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1, comicViewModel$getPayModelNet$1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                z3 = z;
                                str2 = str;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z = z;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        function3 = function0;
                        z3 = z;
                        str2 = str;
                        com.newleaf.app.android.victor.report.kissreport.c cVar5 = lt8.a;
                        String string4 = th.toString();
                        cVar5.getClass();
                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar5, "-1", string4, "api/comic/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                        if (function2 != null) {
                            pa2 pa2Var6 = ow2.a;
                            yg4Var2 = b46.a;
                            comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new ComicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                            comicViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            comicViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                            comicViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                            comicViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                            comicViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                            comicViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(comicViewModel$getPayModelNet$1);
                            comicViewModel$getPayModelNet$1.Z$0 = z3;
                            comicViewModel$getPayModelNet$1.Z$1 = z5;
                            comicViewModel$getPayModelNet$1.I$0 = 0;
                            comicViewModel$getPayModelNet$1.I$1 = 0;
                            comicViewModel$getPayModelNet$1.label = 3;
                            if (ki1.S(yg4Var2, comicViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, comicViewModel$getPayModelNet$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            z4 = z3;
                            z3 = z4;
                            if (z3) {
                                cVar.z().postValue(null);
                            }
                        } else if (z3) {
                            cVar.z().postValue(null);
                        }
                        cVar.g0 = false;
                        return Unit.a;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    function2 = function1;
                }
            }
            cVar.g0 = false;
            return Unit.a;
        } catch (Throwable th8) {
            cVar.g0 = false;
            throw th8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object G(c cVar, String str, boolean z, ContinuationImpl continuationImpl) {
        ComicViewModel$loadCacheDisplayContent$1 comicViewModel$loadCacheDisplayContent$1;
        int size;
        int i2;
        cVar.getClass();
        if (continuationImpl instanceof ComicViewModel$loadCacheDisplayContent$1) {
            comicViewModel$loadCacheDisplayContent$1 = (ComicViewModel$loadCacheDisplayContent$1) continuationImpl;
            int i3 = comicViewModel$loadCacheDisplayContent$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                comicViewModel$loadCacheDisplayContent$1.label = i3 - Integer.MIN_VALUE;
            } else {
                comicViewModel$loadCacheDisplayContent$1 = new ComicViewModel$loadCacheDisplayContent$1(cVar, continuationImpl);
            }
        } else {
            comicViewModel$loadCacheDisplayContent$1 = new ComicViewModel$loadCacheDisplayContent$1(cVar, continuationImpl);
        }
        ComicViewModel$loadCacheDisplayContent$1 comicViewModel$loadCacheDisplayContent$2 = comicViewModel$loadCacheDisplayContent$1;
        Object obj = comicViewModel$loadCacheDisplayContent$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = comicViewModel$loadCacheDisplayContent$2.label;
        if (i4 == 0) {
            kotlin.b.b(obj);
            List list = (List) cVar.V.get(str);
            List list2 = list;
            if (list2 == null || list2.isEmpty() || !Intrinsics.b(((ed0) CollectionsKt.P(list)).d(), str)) {
                return Boxing.boxBoolean(false);
            }
            if (z) {
                size = 0;
                i2 = 0;
            } else {
                size = list.size() - 1;
                if (size < 0) {
                    size = 0;
                }
                i2 = 0;
            }
            UnlockMethod unlockMethod = UnlockMethod.AUTO;
            sf1 sf1Var = new sf1(null, Boxing.boxInt(size), Boxing.boxInt(i2), 1);
            comicViewModel$loadCacheDisplayContent$2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            comicViewModel$loadCacheDisplayContent$2.L$1 = SpillingKt.nullOutSpilledVariable(list);
            comicViewModel$loadCacheDisplayContent$2.Z$0 = z;
            comicViewModel$loadCacheDisplayContent$2.I$0 = size;
            comicViewModel$loadCacheDisplayContent$2.label = 1;
            if (i0(cVar, list, unlockMethod, sf1Var, comicViewModel$loadCacheDisplayContent$2, 8) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Boxing.boxBoolean(true);
    }

    public static final ArrayList H(c cVar, BookChapterEntity bookChapterEntity) {
        ArrayList arrayListK;
        ComicUrl comicUrl;
        cVar.getClass();
        if (bookChapterEntity.isReadEnable()) {
            arrayListK = R(bookChapterEntity);
        } else {
            ArrayList arrayListR = R(bookChapterEntity);
            String strK = dv9.k(bookChapterEntity.getBook_id(), "_", bookChapterEntity.getChapter_id(), "_0");
            List<ComicUrl> comic_pics = bookChapterEntity.getComic_pics();
            arrayListK = cd1.k(new wg1(strK, (comic_pics == null || (comicUrl = (ComicUrl) CollectionsKt.firstOrNull(comic_pics)) == null) ? null : comicUrl.getUrl(), bookChapterEntity, arrayListR));
        }
        cVar.V.put(bookChapterEntity.getChapter_id(), arrayListK);
        return arrayListK;
    }

    public static void K(c cVar, BookChapterEntity bookChapterEntity) {
        cVar.getClass();
        bookChapterEntity.getClass();
        cVar.l().setValue(bookChapterEntity);
    }

    public static void P(c cVar, String str, String str2, boolean z, boolean z2, boolean z3, UnlockMethod unlockMethod, Integer num, sf1 sf1Var, Function1 function1, Function0 function0, int i2) {
        boolean z4 = (i2 & 4) != 0 ? false : z;
        int i3 = 1;
        boolean z5 = (i2 & 8) != 0 ? true : z2;
        boolean z6 = (i2 & 16) != 0 ? true : z3;
        UnlockMethod unlockMethod2 = (i2 & 32) != 0 ? UnlockMethod.AUTO : unlockMethod;
        Integer num2 = (i2 & 64) != 0 ? null : num;
        sf1 sf1Var2 = (i2 & 128) != 0 ? null : sf1Var;
        Function0 function2 = (i2 & 512) != 0 ? null : function0;
        mr6 mr6Var = cVar.b;
        unlockMethod2.getClass();
        if (CollectionsKt.H(cVar.h0, str2)) {
            return;
        }
        if (str == null || str.length() == 0) {
            Function0 function3 = function2;
            if (cVar.Q().isEmpty()) {
                mr6Var.setValue(11);
            }
            rv.C("RS_COMIC", "getChapterContentNet bookId is null");
            if (function3 != null) {
                function3.invoke();
                return;
            }
            return;
        }
        if (z5) {
            mr6Var.setValue(1);
        }
        if (!cVar.D.isServiceData()) {
            com.crazymaple.reelshort.common.base.a.y(cVar, str, false, null, null, 30);
        }
        Map mapO = cVar.O(str);
        BookChapterEntity bookChapterEntity = (BookChapterEntity) mapO.get(str2);
        if (bookChapterEntity != null && !unlockMethod2.needUnlock()) {
            cVar.h(null, new ve1(cVar, z5, function2, i3), new ComicViewModel$getChapterContentNet$6(cVar, str2, bookChapterEntity, z4, function1, function2, sf1Var2, z6, z5, null));
            return;
        }
        Function0 function4 = function2;
        cVar.h("api/ms/comic/reading/chapter_detail", new hh1(cVar, str2, function4, z5, 0), new ComicViewModel$getChapterContentNet$3(str2, cVar, str, unlockMethod2, num2, z4, function1, function4, mapO, z5, sf1Var2, z6, null));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    public static ArrayList R(BookChapterEntity bookChapterEntity) {
        jv2 jv2Var;
        File fileA;
        Pair pair;
        Object first;
        List<ComicUrl> comic_pics = bookChapterEntity.getComic_pics();
        ArrayList arrayList = null;
        if (comic_pics != null) {
            List<ComicUrl> list = comic_pics;
            ArrayList arrayList2 = new ArrayList(dd1.o(list, 10));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                ComicUrl comicUrl = (ComicUrl) obj;
                int width = comicUrl.getWidth();
                int height = comicUrl.getHeight();
                ConcurrentHashMap concurrentHashMap = sg1.a;
                String url = comicUrl.getUrl();
                if (url != null) {
                    try {
                        if (url.length() == 0 || (jv2Var = (jv2) sg1.f.getValue()) == null || (fileA = jv2Var.a(new r94(url))) == null) {
                            pair = null;
                        } else {
                            String path = fileA.getPath();
                            String path2 = fileA.getPath();
                            path2.getClass();
                            pair = new Pair(path, sg1.d(path2));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    pair = null;
                }
                if (pair != null) {
                    if (pair.getSecond() != null) {
                        Object second = pair.getSecond();
                        second.getClass();
                        Integer numA = oz.A(0, (int[]) second);
                        width = numA != null ? numA.intValue() : 0;
                        Object second2 = pair.getSecond();
                        second2.getClass();
                        Integer numA2 = oz.A(1, (int[]) second2);
                        height = numA2 != null ? numA2.intValue() : 0;
                    }
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                ag1 ag1Var = new ag1(bookChapterEntity.getBook_id() + "_" + bookChapterEntity.getChapter_id() + "_" + i2, comicUrl.getUrl(), bookChapterEntity, i2);
                ag1Var.b = width;
                ag1Var.c = height;
                ag1Var.a = (String) first;
                arrayList2.add(ag1Var);
                i2 = i3;
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public static /* synthetic */ Object i0(c cVar, List list, UnlockMethod unlockMethod, sf1 sf1Var, ContinuationImpl continuationImpl, int i2) {
        if ((i2 & 2) != 0) {
            unlockMethod = UnlockMethod.AUTO;
        }
        return cVar.h0(list, unlockMethod, sf1Var, true, continuationImpl);
    }

    @Override // com.crazymaple.reelshort.common.base.a
    public final void B(String str, int i2, UnlockMethod unlockMethod) {
        Integer num;
        str.getClass();
        unlockMethod.getClass();
        if (unlockMethod == UnlockMethod.COINS && i2 > xxa.a.j()) {
            rv.C("RS_COMIC", "unlockChapter coins not enough");
            u().setValue(Boolean.TRUE);
            this.W.setValue(Boolean.FALSE);
            return;
        }
        mr6 mr6Var = this.c0;
        Object value = mr6Var.getValue();
        value.getClass();
        if (((Boolean) ((Pair) value).getFirst()).booleanValue()) {
            Object value2 = mr6Var.getValue();
            value2.getClass();
            num = (Integer) ((Pair) value2).getSecond();
        } else {
            num = null;
        }
        P(this, S(), str, false, true, true, unlockMethod, num, null, new gh1(this, 0), new qd0(this, 18), 128);
    }

    @Override // defpackage.dd0
    public final String C() {
        return T();
    }

    @Override // defpackage.dd0
    public final String D() {
        String volume_id;
        BookChapterEntity bookChapterEntityK = k();
        return (bookChapterEntityK == null || (volume_id = bookChapterEntityK.getVolume_id()) == null) ? "" : volume_id;
    }

    public final void I(String str, Function0 function0) {
        h(null, null, new ComicViewModel$changeChapter$1(this, str, function0, null));
    }

    public final void J(boolean z, Function0 function0) {
        String prev_chapter_id = null;
        if (z) {
            BookChapterEntity bookChapterEntityK = k();
            if (bookChapterEntityK != null) {
                prev_chapter_id = bookChapterEntityK.getNext_chapter_id();
            }
        } else {
            BookChapterEntity bookChapterEntityK2 = k();
            if (bookChapterEntityK2 != null) {
                prev_chapter_id = bookChapterEntityK2.getPrev_chapter_id();
            }
        }
        if (prev_chapter_id == null) {
            return;
        }
        I(prev_chapter_id, function0);
    }

    public final Object L(String str, Function1 function1, Function0 function0, SuspendLambda suspendLambda) {
        BookChapterEntity bookChapterEntity = (BookChapterEntity) O(S()).get(str);
        return bookChapterEntity != null ? M(bookChapterEntity, function1, function0, suspendLambda) : Boxing.boxBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(BookChapterEntity bookChapterEntity, Function1 function1, Function0 function0, ContinuationImpl continuationImpl) {
        ComicViewModel$checkChapterOfflineChange$1 comicViewModel$checkChapterOfflineChange$1;
        if (continuationImpl instanceof ComicViewModel$checkChapterOfflineChange$1) {
            comicViewModel$checkChapterOfflineChange$1 = (ComicViewModel$checkChapterOfflineChange$1) continuationImpl;
            int i2 = comicViewModel$checkChapterOfflineChange$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                comicViewModel$checkChapterOfflineChange$1.label = i2 - Integer.MIN_VALUE;
            } else {
                comicViewModel$checkChapterOfflineChange$1 = new ComicViewModel$checkChapterOfflineChange$1(this, continuationImpl);
            }
        } else {
            comicViewModel$checkChapterOfflineChange$1 = new ComicViewModel$checkChapterOfflineChange$1(this, continuationImpl);
        }
        Object obj = comicViewModel$checkChapterOfflineChange$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = comicViewModel$checkChapterOfflineChange$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (bookChapterEntity.getStatus() != 3) {
                return Boxing.boxBoolean(false);
            }
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            ComicViewModel$checkChapterOfflineChange$2 comicViewModel$checkChapterOfflineChange$2 = new ComicViewModel$checkChapterOfflineChange$2(this, bookChapterEntity, function0, function1, null);
            comicViewModel$checkChapterOfflineChange$1.L$0 = SpillingKt.nullOutSpilledVariable(bookChapterEntity);
            comicViewModel$checkChapterOfflineChange$1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
            comicViewModel$checkChapterOfflineChange$1.L$2 = SpillingKt.nullOutSpilledVariable(function0);
            comicViewModel$checkChapterOfflineChange$1.label = 1;
            if (ki1.S(yg4Var, comicViewModel$checkChapterOfflineChange$2, comicViewModel$checkChapterOfflineChange$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Boxing.boxBoolean(true);
    }

    public final void N(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        LruCache lruCache = d11.a;
        d11.b(bookChapterEntity.getBook_id());
        this.V.evictAll();
        O(bookChapterEntity.getBook_id()).clear();
    }

    public final Map O(String str) {
        LinkedHashMap linkedHashMap = this.f0;
        if (linkedHashMap.get(str) == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(str, linkedHashMap2);
            return linkedHashMap2;
        }
        Object obj = linkedHashMap.get(str);
        obj.getClass();
        return (Map) obj;
    }

    public final List Q() {
        List list = (List) this.U.getValue();
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final String S() {
        String book_id;
        BookChapterEntity bookChapterEntityK = k();
        return (bookChapterEntityK == null || (book_id = bookChapterEntityK.getBook_id()) == null) ? "" : book_id;
    }

    public final String T() {
        String chapter_id;
        BookChapterEntity bookChapterEntityK = k();
        return (bookChapterEntityK == null || (chapter_id = bookChapterEntityK.getChapter_id()) == null) ? "" : chapter_id;
    }

    public final int U() {
        Pair pair = (Pair) this.Y.getValue();
        if (pair != null) {
            return ((Number) pair.getSecond()).intValue();
        }
        return 0;
    }

    public final int V() {
        BookChapterEntity bookChapterEntityK = k();
        if (bookChapterEntityK != null) {
            return bookChapterEntityK.getSequence();
        }
        return 0;
    }

    public final String W() {
        String t_book_id;
        BookChapterEntity bookChapterEntityK = k();
        return (bookChapterEntityK == null || (t_book_id = bookChapterEntityK.getT_book_id()) == null) ? "" : t_book_id;
    }

    public final int X() {
        int i2 = 0;
        if (((ed0) CollectionsKt.firstOrNull(Q())) instanceof ag1) {
            Pair pair = (Pair) this.Y.getValue();
            int iIntValue = (int) ((((pair != null ? ((Number) pair.getSecond()).intValue() : 0) + 1) / Q().size()) * 100.0f);
            i2 = iIntValue >= 0 ? iIntValue : 0;
            if (i2 > 100) {
                return 100;
            }
        }
        return i2;
    }

    public final void Y() {
        h(null, new yo0(19), new ComicViewModel$heartbeat$2(this, null));
    }

    public final boolean Z(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        return !this.I && !bookChapterEntity.isReadEnable() && this.D.getUnlock_process() == 2 && bookChapterEntity.isAdultLeveAgree() && bookChapterEntity.getUnlock_coins() > xxa.a.j();
    }

    public final void a0(boolean z, Function0 function0, Function1 function1, Function0 function2, Function0 function3) {
        h(null, new ih1(0, function2), new ComicViewModel$loadChapterNextOrPrev$2(this, z, function3, function2, function0, function1, null));
    }

    public final void b0(String str, String str2) {
        str.getClass();
        this.h0.clear();
        this.b.setValue(1);
        h(null, new wd0(this, 3, str, str2), new ComicViewModel$loadInitData$2(str, str2, this, null));
        h(null, null, new ComicViewModel$getBookDetailNet$1(this, str, null));
    }

    public final void c0(Intent intent) {
        intent.getClass();
        String stringExtra = intent.getStringExtra("book_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.g = stringExtra;
        this.f808h = intent.getStringExtra("chapter_id");
        this.j = intent.getIntExtra("shelf_id", 0);
        this.k = intent.getStringExtra("report_info");
        this.l = intent.getStringExtra("play_trace_id");
        this.m = intent.getStringExtra("page_from");
        this.p = intent.getIntExtra("hall_data_id", -1);
        this.q = intent.getIntExtra("first_channel_id", -1);
        String stringExtra2 = intent.getStringExtra("second_channel_id");
        this.r = stringExtra2 != null ? stringExtra2 : "";
        this.s = intent.getBooleanExtra("fixed_chapter", false);
        boolean booleanExtra = intent.getBooleanExtra("is_from_deeplink", false);
        this.n = booleanExtra;
        this.o = booleanExtra;
    }

    public final void d0() {
        h(null, null, new ComicViewModel$postStartRead$1(this, null));
    }

    public final void e0(BookChapterEntity bookChapterEntity, String str, int i2) {
        bookChapterEntity.getClass();
        if (str.equals("play_start")) {
            this.Q = System.currentTimeMillis();
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str2 = this.m;
        if (str2 == null) {
            str2 = "";
        }
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, str, "chap_play_scene", "comic_reader", str2, bookChapterEntity.getBook_id(), bookChapterEntity.getChapter_id(), bookChapterEntity.getSequence(), str.equals("play_end") ? (System.currentTimeMillis() - this.Q) / 1000 : 0L, bookChapterEntity.getLock_status() == 0 ? 1 : 0, 0L, "", "", i2, this.j, 0, bookChapterEntity.getT_book_id(), 0, 0, null, null, this.l, null, null, null, false, null, 0L, null, null, null, null, null, null, 0, null, null, null, null, null, this.k, null, null, 0, null, 0, this.p, this.q, this.r, 0, null, -2162688, 409343);
    }

    public final void f0() {
        BookChapterEntity bookChapterEntityK = k();
        if (bookChapterEntityK != null) {
            int iU = U();
            tg1 tg1Var = (tg1) this.a0.getValue();
            h(null, null, new ComicViewModel$saveBookCache$1$1(bookChapterEntityK, this, iU, tg1Var != null ? tg1Var.c : 0, null));
        }
    }

    public final void g0(boolean z, Function1 function1) {
        h(null, new op0((hb) function1, 13), new ComicViewModel$setLike$2(z, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object h0(List list, UnlockMethod unlockMethod, sf1 sf1Var, boolean z, ContinuationImpl continuationImpl) {
        ComicViewModel$updateContent$1 comicViewModel$updateContent$1;
        sf1 sf1Var2;
        if (continuationImpl instanceof ComicViewModel$updateContent$1) {
            comicViewModel$updateContent$1 = (ComicViewModel$updateContent$1) continuationImpl;
            int i2 = comicViewModel$updateContent$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                comicViewModel$updateContent$1.label = i2 - Integer.MIN_VALUE;
            } else {
                comicViewModel$updateContent$1 = new ComicViewModel$updateContent$1(this, continuationImpl);
            }
        } else {
            comicViewModel$updateContent$1 = new ComicViewModel$updateContent$1(this, continuationImpl);
        }
        Object obj = comicViewModel$updateContent$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = comicViewModel$updateContent$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            ed0 ed0Var = (ed0) CollectionsKt.firstOrNull(list);
            if (unlockMethod.needUnlock() && (ed0Var instanceof ag1)) {
                for (Map map : this.f0.values()) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!((BookChapterEntity) entry.getValue()).isReadEnable()) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        map.remove((String) obj2);
                    }
                }
                this.V.evictAll();
            }
            if (z) {
                BookChapterEntity bookChapterEntityK = k();
                if (bookChapterEntityK != null && bookChapterEntityK.isReadEnable()) {
                    e0(bookChapterEntityK, "play_end", X());
                }
                BookChapterEntity bookChapterEntityK2 = ed0Var instanceof ag1 ? ((ag1) ed0Var).f : ed0Var instanceof wg1 ? ((wg1) ed0Var).f : k();
                if (bookChapterEntityK2 != null) {
                    e0(bookChapterEntityK2, "play_enter", 0);
                }
            }
            this.U.postValue(CollectionsKt.r0(list));
            ComicViewModel$updateContent$5 comicViewModel$updateContent$5 = new ComicViewModel$updateContent$5(this, null);
            comicViewModel$updateContent$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            comicViewModel$updateContent$1.L$1 = SpillingKt.nullOutSpilledVariable(unlockMethod);
            sf1Var2 = sf1Var;
            comicViewModel$updateContent$1.L$2 = sf1Var2;
            comicViewModel$updateContent$1.L$3 = SpillingKt.nullOutSpilledVariable(ed0Var);
            comicViewModel$updateContent$1.Z$0 = z;
            comicViewModel$updateContent$1.label = 1;
            if (kotlinx.coroutines.c.k(500L, comicViewModel$updateContent$5, comicViewModel$updateContent$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sf1Var2 = (sf1) comicViewModel$updateContent$1.L$2;
            kotlin.b.b(obj);
        }
        if (sf1Var2 != null) {
            ComicBookCacheEntity comicBookCacheEntity = sf1Var2.a;
            Integer num = sf1Var2.c;
            Integer num2 = sf1Var2.b;
            mr6 mr6Var = this.a0;
            mr6 mr6Var2 = this.Y;
            if (comicBookCacheEntity != null) {
                mr6Var2.postValue(new Pair(Boolean.FALSE, Integer.valueOf(comicBookCacheEntity.curChapterIndex)));
                mr6Var.postValue(new tg1(true, comicBookCacheEntity.curChapterIndex, comicBookCacheEntity.curChapterIndexOffset));
            } else if (num2 != null && num != null) {
                mr6Var2.postValue(new Pair(Boolean.FALSE, num2));
                mr6Var.postValue(new tg1(true, num2.intValue(), num.intValue()));
            }
        }
        return Unit.a;
    }

    @Override // com.crazymaple.reelshort.common.base.a
    public final void x(String str, boolean z, boolean z2, Function1 function1, Function0 function0) {
        str.getClass();
        h(null, null, new ComicViewModel$getUnLockModel$1(this, str, z, z2, function1, function0, null));
    }
}
