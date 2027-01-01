package com.crazymaple.reelshort.novel.read.activity;

import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.util.LruCache;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.BookChapterOfflinePopup;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.database.NovelBookCacheEntity;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.b46;
import defpackage.c35;
import defpackage.cd1;
import defpackage.d11;
import defpackage.do3;
import defpackage.eg4;
import defpackage.fa7;
import defpackage.if8;
import defpackage.ih1;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ka7;
import defpackage.ki1;
import defpackage.ks6;
import defpackage.l25;
import defpackage.lh1;
import defpackage.lj7;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.nba;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qp;
import defpackage.rv;
import defpackage.sa2;
import defpackage.sf0;
import defpackage.t97;
import defpackage.ta7;
import defpackage.tf0;
import defpackage.tg1;
import defpackage.tm9;
import defpackage.ve1;
import defpackage.w97;
import defpackage.xxa;
import defpackage.xz8;
import defpackage.yg4;
import defpackage.yt9;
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
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends sf0 {
    public final mr6 U = new mr6();
    public final LruCache V = new LruCache(3);
    public final mr6 W = new mr6();
    public final mr6 X = new mr6();
    public final mr6 Y;
    public final mr6 Z;
    public final mr6 a0;
    public final mr6 b0;
    public final mr6 c0;
    public String d0;
    public final mr6 e0;
    public final mr6 f0;
    public final LinkedHashMap g0;
    public volatile boolean h0;
    public BookDetailEntity i0;
    public int j0;
    public yt9 k0;
    public final ArrayList l0;
    public volatile int m0;
    public String n0;
    public final ConcurrentHashMap o0;
    public final ConcurrentHashMap p0;
    public yt9 q0;
    public String r0;
    public String s0;
    public BookChapterEntity t0;
    public yt9 u0;
    public final mr6 v0;
    public boolean w0;

    public c() {
        Boolean bool = Boolean.FALSE;
        this.Y = new mr6(new Pair(bool, 0));
        this.Z = new mr6(Integer.valueOf(nba.e()));
        this.a0 = new mr6(Integer.valueOf(nba.c()));
        this.b0 = new mr6(Boolean.TRUE);
        this.c0 = new mr6();
        this.d0 = "";
        this.e0 = new mr6(new Pair(bool, 0));
        this.f0 = new mr6();
        this.g0 = new LinkedHashMap();
        this.l0 = new ArrayList();
        this.n0 = xxa.a.A();
        this.o0 = new ConcurrentHashMap();
        this.p0 = new ConcurrentHashMap();
        this.v0 = new mr6(bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object D(c cVar, String str, ContinuationImpl continuationImpl) {
        NovelViewModel$getBookDetail$1 novelViewModel$getBookDetail$1;
        cVar.getClass();
        if (continuationImpl instanceof NovelViewModel$getBookDetail$1) {
            novelViewModel$getBookDetail$1 = (NovelViewModel$getBookDetail$1) continuationImpl;
            int i2 = novelViewModel$getBookDetail$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                novelViewModel$getBookDetail$1.label = i2 - Integer.MIN_VALUE;
            } else {
                novelViewModel$getBookDetail$1 = new NovelViewModel$getBookDetail$1(cVar, continuationImpl);
            }
        } else {
            novelViewModel$getBookDetail$1 = new NovelViewModel$getBookDetail$1(cVar, continuationImpl);
        }
        Object objI = novelViewModel$getBookDetail$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = novelViewModel$getBookDetail$1.label;
        if (i3 == 0) {
            kotlin.b.b(objI);
            if8 if8VarA = qp.a();
            if8VarA.getClass();
            novelViewModel$getBookDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            novelViewModel$getBookDetail$1.label = 1;
            objI = if8VarA.i(str, null, novelViewModel$getBookDetail$1);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objI);
        }
        BaseResp baseResp = (BaseResp) objI;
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
    public static final Object E(c cVar, String str, boolean z, boolean z2, Function1 function1, Function0 function0, ContinuationImpl continuationImpl) {
        NovelViewModel$getPayModelNet$1 novelViewModel$getPayModelNet$1;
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
        NovelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1 novelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1;
        yg4 yg4Var2;
        NovelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1;
        boolean z4;
        boolean z5 = z2;
        cVar.getClass();
        if (continuationImpl instanceof NovelViewModel$getPayModelNet$1) {
            novelViewModel$getPayModelNet$1 = (NovelViewModel$getPayModelNet$1) continuationImpl;
            int i3 = novelViewModel$getPayModelNet$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                novelViewModel$getPayModelNet$1.label = i3 - Integer.MIN_VALUE;
            } else {
                novelViewModel$getPayModelNet$1 = new NovelViewModel$getPayModelNet$1(cVar, continuationImpl);
            }
        } else {
            novelViewModel$getPayModelNet$1 = new NovelViewModel$getPayModelNet$1(cVar, continuationImpl);
        }
        Object obj = novelViewModel$getPayModelNet$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = novelViewModel$getPayModelNet$1.label;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    i2 = novelViewModel$getPayModelNet$1.I$0;
                    z5 = novelViewModel$getPayModelNet$1.Z$1;
                    z3 = novelViewModel$getPayModelNet$1.Z$0;
                    Function0 function4 = (Function0) novelViewModel$getPayModelNet$1.L$2;
                    Function1 function5 = (Function1) novelViewModel$getPayModelNet$1.L$1;
                    str2 = (String) novelViewModel$getPayModelNet$1.L$0;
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
                                novelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1 = new NovelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1(null, function3);
                                novelViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                novelViewModel$getPayModelNet$1.L$1 = function2;
                                novelViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                                novelViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(baseResp);
                                novelViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function3);
                                novelViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(novelViewModel$getPayModelNet$1);
                                novelViewModel$getPayModelNet$1.Z$0 = z3;
                                novelViewModel$getPayModelNet$1.Z$1 = z5;
                                novelViewModel$getPayModelNet$1.I$0 = i2;
                                novelViewModel$getPayModelNet$1.J$0 = jCurrentTimeMillis;
                                novelViewModel$getPayModelNet$1.I$1 = 0;
                                novelViewModel$getPayModelNet$1.I$2 = 0;
                                novelViewModel$getPayModelNet$1.label = 2;
                                if (ki1.S(yg4Var, novelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1, novelViewModel$getPayModelNet$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                            String string = th.toString();
                            cVar2.getClass();
                            com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, "-1", string, "api/novel/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                            if (function2 != null) {
                                pa2 pa2Var2 = ow2.a;
                                yg4Var2 = b46.a;
                                novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new NovelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                                novelViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                novelViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                                novelViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                                novelViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                                novelViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                                novelViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(novelViewModel$getPayModelNet$1);
                                novelViewModel$getPayModelNet$1.Z$0 = z3;
                                novelViewModel$getPayModelNet$1.Z$1 = z5;
                                novelViewModel$getPayModelNet$1.I$0 = 0;
                                novelViewModel$getPayModelNet$1.I$1 = 0;
                                novelViewModel$getPayModelNet$1.label = 3;
                                if (ki1.S(yg4Var2, novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, novelViewModel$getPayModelNet$1) == coroutine_suspended) {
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
                    boolean z6 = novelViewModel$getPayModelNet$1.Z$1;
                    boolean z7 = novelViewModel$getPayModelNet$1.Z$0;
                    Function0 function6 = (Function0) novelViewModel$getPayModelNet$1.L$2;
                    Function1 function7 = (Function1) novelViewModel$getPayModelNet$1.L$1;
                    String str3 = (String) novelViewModel$getPayModelNet$1.L$0;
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
                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar3, "-1", string2, "api/novel/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                        if (function2 != null) {
                            pa2 pa2Var3 = ow2.a;
                            yg4Var2 = b46.a;
                            novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new NovelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                            novelViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            novelViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                            novelViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                            novelViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                            novelViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                            novelViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(novelViewModel$getPayModelNet$1);
                            novelViewModel$getPayModelNet$1.Z$0 = z3;
                            novelViewModel$getPayModelNet$1.Z$1 = z5;
                            novelViewModel$getPayModelNet$1.I$0 = 0;
                            novelViewModel$getPayModelNet$1.I$1 = 0;
                            novelViewModel$getPayModelNet$1.label = 3;
                            if (ki1.S(yg4Var2, novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, novelViewModel$getPayModelNet$1) == coroutine_suspended) {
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
                    z4 = novelViewModel$getPayModelNet$1.Z$0;
                    kotlin.b.b(obj);
                    z3 = z4;
                    if (z3) {
                        cVar.z().postValue(null);
                    }
                }
                com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                String string3 = th.toString();
                cVar4.getClass();
                com.newleaf.app.android.victor.report.kissreport.c.s(cVar4, "-1", string3, "api/novel/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                if (function2 != null) {
                    pa2 pa2Var4 = ow2.a;
                    yg4Var2 = b46.a;
                    novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new NovelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                    novelViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    novelViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    novelViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                    novelViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                    novelViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                    novelViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(novelViewModel$getPayModelNet$1);
                    novelViewModel$getPayModelNet$1.Z$0 = z3;
                    novelViewModel$getPayModelNet$1.Z$1 = z5;
                    novelViewModel$getPayModelNet$1.I$0 = 0;
                    novelViewModel$getPayModelNet$1.I$1 = 0;
                    novelViewModel$getPayModelNet$1.label = 3;
                    if (ki1.S(yg4Var2, novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, novelViewModel$getPayModelNet$1) == coroutine_suspended) {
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
                if (cVar.h0 && !z5) {
                    return Unit.a;
                }
                cVar.h0 = true;
                try {
                    p pVar = p.a;
                    int i5 = !p.r() ? 1 : 0;
                    if8 if8VarA = qp.a();
                    novelViewModel$getPayModelNet$1.L$0 = str;
                    function2 = function1;
                    try {
                        novelViewModel$getPayModelNet$1.L$1 = function2;
                        function3 = function0;
                        try {
                            novelViewModel$getPayModelNet$1.L$2 = function3;
                            z = z;
                            try {
                                novelViewModel$getPayModelNet$1.Z$0 = z;
                                novelViewModel$getPayModelNet$1.Z$1 = z5;
                                novelViewModel$getPayModelNet$1.I$0 = i5;
                                novelViewModel$getPayModelNet$1.label = 1;
                                Object objE = if8VarA.e(str, i5, novelViewModel$getPayModelNet$1);
                                if (objE == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i2 = i5;
                                obj = objE;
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
                                    novelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1 = new NovelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1(null, function3);
                                    novelViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                    novelViewModel$getPayModelNet$1.L$1 = function2;
                                    novelViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                                    novelViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(baseResp);
                                    novelViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function3);
                                    novelViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(novelViewModel$getPayModelNet$1);
                                    novelViewModel$getPayModelNet$1.Z$0 = z3;
                                    novelViewModel$getPayModelNet$1.Z$1 = z5;
                                    novelViewModel$getPayModelNet$1.I$0 = i2;
                                    novelViewModel$getPayModelNet$1.J$0 = jCurrentTimeMillis;
                                    novelViewModel$getPayModelNet$1.I$1 = 0;
                                    novelViewModel$getPayModelNet$1.I$2 = 0;
                                    novelViewModel$getPayModelNet$1.label = 2;
                                    if (ki1.S(yg4Var, novelViewModel$getPayModelNet$lambda$2$$inlined$runOnMain$1, novelViewModel$getPayModelNet$1) == coroutine_suspended) {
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
                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar5, "-1", string4, "api/novel/reading/getFastPayPanel", "", "", 0, 0, "", "", null, 512);
                        if (function2 != null) {
                            pa2 pa2Var6 = ow2.a;
                            yg4Var2 = b46.a;
                            novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1 = new NovelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1(null, function2, th);
                            novelViewModel$getPayModelNet$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            novelViewModel$getPayModelNet$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                            novelViewModel$getPayModelNet$1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                            novelViewModel$getPayModelNet$1.L$3 = SpillingKt.nullOutSpilledVariable(th);
                            novelViewModel$getPayModelNet$1.L$4 = SpillingKt.nullOutSpilledVariable(function2);
                            novelViewModel$getPayModelNet$1.L$5 = SpillingKt.nullOutSpilledVariable(novelViewModel$getPayModelNet$1);
                            novelViewModel$getPayModelNet$1.Z$0 = z3;
                            novelViewModel$getPayModelNet$1.Z$1 = z5;
                            novelViewModel$getPayModelNet$1.I$0 = 0;
                            novelViewModel$getPayModelNet$1.I$1 = 0;
                            novelViewModel$getPayModelNet$1.label = 3;
                            if (ki1.S(yg4Var2, novelViewModel$getPayModelNet$lambda$3$$inlined$runOnMain$1, novelViewModel$getPayModelNet$1) == coroutine_suspended) {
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
                        cVar.h0 = false;
                        return Unit.a;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    function2 = function1;
                }
            }
            cVar.h0 = false;
            return Unit.a;
        } catch (Throwable th8) {
            cVar.h0 = false;
            throw th8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object F(c cVar, String str, boolean z, ContinuationImpl continuationImpl) {
        NovelViewModel$loadCacheDisplayContent$1 novelViewModel$loadCacheDisplayContent$1;
        int size;
        cVar.getClass();
        if (continuationImpl instanceof NovelViewModel$loadCacheDisplayContent$1) {
            novelViewModel$loadCacheDisplayContent$1 = (NovelViewModel$loadCacheDisplayContent$1) continuationImpl;
            int i2 = novelViewModel$loadCacheDisplayContent$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                novelViewModel$loadCacheDisplayContent$1.label = i2 - Integer.MIN_VALUE;
            } else {
                novelViewModel$loadCacheDisplayContent$1 = new NovelViewModel$loadCacheDisplayContent$1(cVar, continuationImpl);
            }
        } else {
            novelViewModel$loadCacheDisplayContent$1 = new NovelViewModel$loadCacheDisplayContent$1(cVar, continuationImpl);
        }
        NovelViewModel$loadCacheDisplayContent$1 novelViewModel$loadCacheDisplayContent$2 = novelViewModel$loadCacheDisplayContent$1;
        Object obj = novelViewModel$loadCacheDisplayContent$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = novelViewModel$loadCacheDisplayContent$2.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            BookChapterEntity bookChapterEntity = (BookChapterEntity) cVar.Q(cVar.S()).get(str);
            if (bookChapterEntity != null && bookChapterEntity.getLimited_status() == 3 && !cVar.b0(bookChapterEntity)) {
                return Boxing.boxBoolean(false);
            }
            List list = (List) cVar.V.get(str);
            List list2 = list;
            if (list2 == null || list2.isEmpty() || !Intrinsics.b(((tf0) CollectionsKt.P(list)).d(), str)) {
                return Boxing.boxBoolean(false);
            }
            if (z || (size = list.size() - 1) < 0) {
                size = 0;
            }
            UnlockMethod unlockMethod = UnlockMethod.AUTO;
            int i4 = size;
            w97 w97Var = new w97(null, Boxing.boxInt(i4), Boxing.boxInt(0), 1);
            novelViewModel$loadCacheDisplayContent$2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            novelViewModel$loadCacheDisplayContent$2.L$1 = SpillingKt.nullOutSpilledVariable(bookChapterEntity);
            novelViewModel$loadCacheDisplayContent$2.L$2 = SpillingKt.nullOutSpilledVariable(list);
            novelViewModel$loadCacheDisplayContent$2.Z$0 = z;
            novelViewModel$loadCacheDisplayContent$2.I$0 = i4;
            novelViewModel$loadCacheDisplayContent$2.label = 1;
            if (p0(cVar, list, unlockMethod, w97Var, 0, novelViewModel$loadCacheDisplayContent$2, 24) == coroutine_suspended) {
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

    public static final ArrayList G(c cVar, BookChapterEntity bookChapterEntity) {
        BookChapterEntity bookChapterEntity2;
        ArrayList arrayListK;
        cVar.getClass();
        int i2 = 0;
        if (bookChapterEntity.isReadEnable()) {
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) sa2.v(xz8.z(SBUtil.PRIVATE_KEY_VERSION, bookChapterEntity.getNovel_content()).concat("<br/> "), 24.0f, false);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class);
            while (i2 < clickableSpanArr.length) {
                spannableStringBuilder.removeSpan(clickableSpanArr[i2]);
                i2++;
            }
            bookChapterEntity.setBuilder(spannableStringBuilder);
            arrayListK = new lj7(bookChapterEntity).e;
            bookChapterEntity2 = bookChapterEntity;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) sa2.v(xz8.z(SBUtil.PRIVATE_KEY_VERSION, bookChapterEntity.getNovel_content()), 24.0f, true);
            ClickableSpan[] clickableSpanArr2 = (ClickableSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ClickableSpan.class);
            while (i2 < clickableSpanArr2.length) {
                spannableStringBuilder2.removeSpan(clickableSpanArr2[i2]);
                i2++;
            }
            bookChapterEntity.setBuilder(spannableStringBuilder2);
            bookChapterEntity2 = bookChapterEntity;
            arrayListK = cd1.k(new ka7(js1.i(bookChapterEntity.getBook_id(), "_", bookChapterEntity.getChapter_id()), bookChapterEntity.getBuilder(), bookChapterEntity2, System.currentTimeMillis()));
        }
        cVar.V.put(bookChapterEntity2.getChapter_id(), arrayListK);
        return arrayListK;
    }

    public static final void H(c cVar, UnlockMethod unlockMethod, BookChapterEntity bookChapterEntity) {
        cVar.getClass();
        Account account = bookChapterEntity.getAccount();
        if (account != null) {
            xxa.a.E0(account, false);
        }
        if (bookChapterEntity.getUnlock_coins() > 0 && bookChapterEntity.getUnlock_type() == 1) {
            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
            cVar2.O("chap_play_scene", "novel_reader", bookChapterEntity.getBook_id(), bookChapterEntity.getChapter_id(), Integer.valueOf(bookChapterEntity.getSequence()), "vc_01", Integer.valueOf(bookChapterEntity.getUnlock_coins()), Integer.valueOf(xxa.a.y()), unlockMethod.needUnlock() ? "manual_unlock_exp" : "auto_unlock_exp", bookChapterEntity.getT_book_id(), (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : cVar.l, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : cVar.k);
            com.newleaf.app.android.victor.report.kissreport.c.e1(cVar2, bookChapterEntity.getBook_id(), bookChapterEntity.getChapter_id(), bookChapterEntity.getSequence(), bookChapterEntity.getUnlock_coins(), unlockMethod == UnlockMethod.AUTO ? 1 : 0, 1, bookChapterEntity.getT_book_id(), 0, cVar.l, cVar.k, 384);
        } else if (bookChapterEntity.getUnlock_type() == 2) {
            com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
            String book_id = bookChapterEntity.getBook_id();
            String chapter_id = bookChapterEntity.getChapter_id();
            int sequence = bookChapterEntity.getSequence();
            int unlock_coins = bookChapterEntity.getUnlock_coins();
            String t_book_id = bookChapterEntity.getT_book_id();
            List<String> adv_unlock_chapters = bookChapterEntity.getAdv_unlock_chapters();
            com.newleaf.app.android.victor.report.kissreport.c.e1(cVar3, book_id, chapter_id, sequence, unlock_coins, 0, 3, t_book_id, adv_unlock_chapters != null ? adv_unlock_chapters.size() : 1, cVar.l, cVar.k, 256);
        }
    }

    public static void L(c cVar, BookChapterEntity bookChapterEntity) {
        BookChapterOfflinePopup offline_popup;
        String show_text;
        int vip_expire;
        UserInfoDetail user_info;
        Account account;
        cVar.getClass();
        bookChapterEntity.getClass();
        cVar.k0(bookChapterEntity);
        yt9 yt9Var = cVar.q0;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        if (bookChapterEntity.getLimited_status() == 3) {
            Account account2 = bookChapterEntity.getAccount();
            if (account2 != null) {
                vip_expire = account2.getVip_expire();
            } else {
                UserInfo userInfoB = xxa.a.B();
                vip_expire = (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) ? 0 : account.getVip_expire();
            }
            long jCurrentTimeMillis = (((long) vip_expire) * 1000) - System.currentTimeMillis();
            if (jCurrentTimeMillis > 0) {
                cVar.q0 = cVar.h(null, null, new NovelViewModel$scheduleVipExpiry$1(jCurrentTimeMillis, cVar, null));
            }
        }
        mr6 mr6Var = cVar.f0;
        if (mr6Var.getValue() == null && !bookChapterEntity.getIsDbData() && bookChapterEntity.isAdultLeveAgree() && (offline_popup = bookChapterEntity.getOffline_popup()) != null && (show_text = offline_popup.getShow_text()) != null && !StringsKt.V(show_text)) {
            mr6Var.setValue(offline_popup);
        }
        cVar.l().setValue(bookChapterEntity);
    }

    public static void R(final c cVar, String str, final String str2, boolean z, boolean z2, boolean z3, UnlockMethod unlockMethod, Integer num, w97 w97Var, Function1 function1, Function0 function0, int i2) {
        boolean z4 = (i2 & 4) != 0 ? false : z;
        boolean z5 = (i2 & 8) != 0 ? true : z2;
        boolean z6 = (i2 & 16) != 0 ? true : z3;
        UnlockMethod unlockMethod2 = (i2 & 32) != 0 ? UnlockMethod.AUTO : unlockMethod;
        Integer num2 = (i2 & 64) != 0 ? null : num;
        w97 w97Var2 = (i2 & 128) != 0 ? null : w97Var;
        final Function0 function2 = (i2 & 512) != 0 ? null : function0;
        boolean z7 = (i2 & 1024) == 0;
        final int i3 = cVar.m0;
        final String strA = xxa.a.A();
        UnlockMethod unlockMethod3 = unlockMethod2 == UnlockMethod.VIP ? UnlockMethod.AUTO : unlockMethod2;
        if (CollectionsKt.H(cVar.l0, str2)) {
            return;
        }
        if (str == null || str.length() == 0) {
            if (cVar.X().isEmpty()) {
                cVar.b.setValue(11);
            }
            rv.C("rs_novel", "getChapterContentNet bookId is null");
            if (function2 != null) {
                function2.invoke();
                return;
            }
            return;
        }
        if (z5) {
            cVar.b.setValue(1);
        }
        if (!cVar.D.isServiceData()) {
            com.crazymaple.reelshort.common.base.a.y(cVar, str, false, null, null, 30);
        }
        UnlockMethod unlockMethod4 = unlockMethod3;
        Map mapQ = cVar.Q(str);
        final BookChapterEntity bookChapterEntity = (BookChapterEntity) mapQ.get(str2);
        if (bookChapterEntity != null && !unlockMethod2.needUnlock() && !z7 && (bookChapterEntity.getLimited_status() != 3 || cVar.b0(bookChapterEntity))) {
            cVar.h(null, new ve1(cVar, z5, function2, 6), new NovelViewModel$getChapterContentNet$6(i3, cVar, strA, str2, bookChapterEntity, z4, function1, function2, w97Var2, z6, z5, null));
            return;
        }
        Integer num3 = num2;
        boolean z8 = z4;
        final boolean z9 = z5;
        final boolean z10 = z7;
        cVar.h("api/ms/novel/reading/chapter_detail", new Function1() { // from class: ua7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                c cVar2 = cVar;
                String str3 = strA;
                boolean z11 = z10;
                BookChapterEntity bookChapterEntity2 = bookChapterEntity;
                boolean z12 = z9;
                String str4 = str2;
                Function0 function3 = function2;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                if (i4 != cVar2.m0 || !Intrinsics.b(str3, xxa.a.A())) {
                    return Unit.a;
                }
                if (cVar2.X().isEmpty() || z11 || (bookChapterEntity2 != null && bookChapterEntity2.getLimited_status() == 3)) {
                    cVar2.b.setValue(11);
                } else if (z12) {
                    cVar2.b.setValue(0);
                }
                xla.a(cVar2.l0).remove(str4);
                rv.C("rs_novel", "getChapterContentNet error :" + errException);
                if (function3 != null) {
                    function3.invoke();
                }
                return Unit.a;
            }
        }, new NovelViewModel$getChapterContentNet$3(str2, cVar, str, unlockMethod4, num3, i3, strA, bookChapterEntity, z8, function1, function2, mapQ, z9, unlockMethod2, w97Var2, z6, null));
    }

    public static /* synthetic */ Object p0(c cVar, List list, UnlockMethod unlockMethod, w97 w97Var, int i2, ContinuationImpl continuationImpl, int i3) {
        if ((i3 & 2) != 0) {
            unlockMethod = UnlockMethod.AUTO;
        }
        UnlockMethod unlockMethod2 = unlockMethod;
        boolean z = (i3 & 8) != 0;
        if ((i3 & 16) != 0) {
            i2 = cVar.m0;
        }
        return cVar.o0(list, unlockMethod2, w97Var, z, i2, continuationImpl);
    }

    @Override // com.crazymaple.reelshort.common.base.a
    public final void B(String str, int i2, UnlockMethod unlockMethod) {
        Integer num;
        str.getClass();
        unlockMethod.getClass();
        if (unlockMethod == UnlockMethod.COINS && i2 > xxa.a.y()) {
            rv.C("rs_novel", "unlockChapter coins not enough");
            u().setValue(Boolean.TRUE);
            this.W.setValue(Boolean.FALSE);
            return;
        }
        int i3 = 1;
        if (unlockMethod == UnlockMethod.VIP) {
            if (this.l0.contains(str)) {
                return;
            }
            this.w0 = true;
            v().setValue(Boolean.FALSE);
        }
        mr6 mr6Var = this.e0;
        Object value = mr6Var.getValue();
        value.getClass();
        if (((Boolean) ((Pair) value).getFirst()).booleanValue()) {
            Object value2 = mr6Var.getValue();
            value2.getClass();
            num = (Integer) ((Pair) value2).getSecond();
        } else {
            num = null;
        }
        R(this, S(), str, false, true, true, unlockMethod, num, null, new ta7(this, i3), new l25(this, 13), 1152);
    }

    @Override // defpackage.sf0
    public final String C() {
        return W();
    }

    public final boolean I(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        return bookChapterEntity.is_vip_unlock() == 1 && bookChapterEntity.getLimited_status() == 3 && bookChapterEntity.getLock_status() == 2 && !bookChapterEntity.getIsDbData() && b0(bookChapterEntity);
    }

    public final void J(String str, Function0 function0) {
        h(null, null, new NovelViewModel$changeChapter$1(this, str, function0, null));
    }

    public final void K(boolean z, Function0 function0) {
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
        J(prev_chapter_id, function0);
    }

    public final Object M(String str, Function1 function1, Function0 function0, SuspendLambda suspendLambda) {
        BookChapterEntity bookChapterEntity = (BookChapterEntity) Q(S()).get(str);
        return bookChapterEntity != null ? N(bookChapterEntity, function1, function0, suspendLambda) : Boxing.boxBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(BookChapterEntity bookChapterEntity, Function1 function1, Function0 function0, ContinuationImpl continuationImpl) {
        NovelViewModel$checkChapterOfflineChange$1 novelViewModel$checkChapterOfflineChange$1;
        if (continuationImpl instanceof NovelViewModel$checkChapterOfflineChange$1) {
            novelViewModel$checkChapterOfflineChange$1 = (NovelViewModel$checkChapterOfflineChange$1) continuationImpl;
            int i2 = novelViewModel$checkChapterOfflineChange$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                novelViewModel$checkChapterOfflineChange$1.label = i2 - Integer.MIN_VALUE;
            } else {
                novelViewModel$checkChapterOfflineChange$1 = new NovelViewModel$checkChapterOfflineChange$1(this, continuationImpl);
            }
        } else {
            novelViewModel$checkChapterOfflineChange$1 = new NovelViewModel$checkChapterOfflineChange$1(this, continuationImpl);
        }
        Object obj = novelViewModel$checkChapterOfflineChange$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = novelViewModel$checkChapterOfflineChange$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (bookChapterEntity.getStatus() != 3) {
                return Boxing.boxBoolean(false);
            }
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            NovelViewModel$checkChapterOfflineChange$2 novelViewModel$checkChapterOfflineChange$2 = new NovelViewModel$checkChapterOfflineChange$2(this, bookChapterEntity, function0, function1, null);
            novelViewModel$checkChapterOfflineChange$1.L$0 = SpillingKt.nullOutSpilledVariable(bookChapterEntity);
            novelViewModel$checkChapterOfflineChange$1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
            novelViewModel$checkChapterOfflineChange$1.L$2 = SpillingKt.nullOutSpilledVariable(function0);
            novelViewModel$checkChapterOfflineChange$1.label = 1;
            if (ki1.S(yg4Var, novelViewModel$checkChapterOfflineChange$2, novelViewModel$checkChapterOfflineChange$1) == coroutine_suspended) {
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

    public final void O(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        LruCache lruCache = d11.a;
        d11.c(bookChapterEntity.getBook_id());
        this.V.evictAll();
        Q(bookChapterEntity.getBook_id()).clear();
    }

    public final void P() {
        AdvUnlockEntity advUnlock;
        BookChapterEntity bookChapterEntityK = k();
        if (((bookChapterEntityK == null || (advUnlock = bookChapterEntityK.getAdvUnlock()) == null) ? 0 : advUnlock.getRequire_watch()) >= 1) {
            q().postValue("refresh_ad_num");
            return;
        }
        String strT = T();
        BookChapterEntity bookChapterEntityK2 = k();
        B(strT, bookChapterEntityK2 != null ? bookChapterEntityK2.getUnlock_coins() : 0, UnlockMethod.AD);
    }

    public final Map Q(String str) {
        LinkedHashMap linkedHashMap = this.g0;
        if (linkedHashMap.get(str) == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(str, linkedHashMap2);
            return linkedHashMap2;
        }
        Object obj = linkedHashMap.get(str);
        obj.getClass();
        return (Map) obj;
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

    public final List X() {
        List list = (List) this.U.getValue();
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final int Y() {
        tf0 tf0Var = (tf0) CollectionsKt.firstOrNull(X());
        int i2 = 0;
        if (tf0Var instanceof fa7) {
            int i3 = (int) (((this.j0 + 1) / ((fa7) tf0Var).g) * 100.0f);
            i2 = i3 >= 0 ? i3 : 0;
            if (i2 > 100) {
                return 100;
            }
        }
        return i2;
    }

    public final void Z() {
        h(null, new c35(29), new NovelViewModel$heartbeat$2(this, null));
    }

    public final boolean a0(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        return !this.I && !bookChapterEntity.isReadEnable() && this.D.getUnlock_process() == 2 && bookChapterEntity.isAdultLeveAgree() && bookChapterEntity.getUnlock_coins() > xxa.a.y();
    }

    public final boolean b0(BookChapterEntity bookChapterEntity) {
        if (!Intrinsics.b(this.n0, xxa.a.A())) {
            return false;
        }
        Long l = (Long) this.o0.get(bookChapterEntity.getBook_id() + "_" + bookChapterEntity.getChapter_id());
        return (l != null ? l.longValue() : 0L) > System.currentTimeMillis();
    }

    public final void c0(boolean z, Function0 function0, Function1 function1, Function0 function2, Function0 function3) {
        h(null, new ih1(5, function2), new NovelViewModel$loadChapterNextOrPrev$2(this, z, function3, function2, function0, function1, null));
    }

    public final void d0(String str, String str2) {
        str.getClass();
        if (Intrinsics.b(this.r0, str) && Intrinsics.b(this.n0, xxa.a.A())) {
            BookChapterEntity bookChapterEntity = this.t0;
            if (bookChapterEntity != null) {
                l0(bookChapterEntity);
                return;
            }
            return;
        }
        this.m0++;
        this.w0 = false;
        int i2 = this.m0;
        String strA = xxa.a.A();
        this.n0 = strA;
        this.r0 = null;
        this.t0 = null;
        yt9 yt9Var = this.u0;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.o0.clear();
        yt9 yt9Var2 = this.q0;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        this.l0.clear();
        this.b.setValue(1);
        h(null, new eg4(i2, this, strA, str, str2), new NovelViewModel$loadInitData$3(str, str2, this, i2, strA, null));
        this.T = null;
        h(null, null, new NovelViewModel$getRecommendData$1(this, str, null));
        h(null, null, new NovelViewModel$getBookDetailNet$1(this, str, null));
    }

    public final void e0(Intent intent) {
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

    public final void f0() {
        h(null, null, new NovelViewModel$postStartRead$1(this, null));
    }

    public final synchronized void g0(int i2) {
        try {
            BookChapterEntity bookChapterEntityK = k();
            if (bookChapterEntityK != null) {
                yt9 yt9Var = this.k0;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                synchronized (X()) {
                    this.k0 = h(null, null, new NovelViewModel$rePagination$1$1(bookChapterEntityK, i2, this, null));
                    Unit unit = Unit.a;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void h0() {
        BookChapterEntity bookChapterEntityK = k();
        if (bookChapterEntityK == null) {
            return;
        }
        if (!Intrinsics.b(this.n0, xxa.a.A())) {
            O(bookChapterEntityK);
            d0(this.g, this.f808h);
        } else if (this.r0 != null) {
            l0(bookChapterEntityK);
        } else {
            if (bookChapterEntityK.getLimited_status() != 3) {
                return;
            }
            this.o0.clear();
            R(this, bookChapterEntityK.getBook_id(), bookChapterEntityK.getChapter_id(), false, true, false, null, null, new w97(null, null, null, 7), new ta7(this, 2), null, 628);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        if (r1.length() != 0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i0(java.lang.Integer r11, java.lang.Integer r12) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            if (r12 != 0) goto L5
            goto Ld
        L5:
            int r2 = r12.intValue()
            if (r2 != r1) goto Ld
            r2 = r1
            goto Le
        Ld:
            r2 = r0
        Le:
            r3 = 0
            if (r2 == 0) goto L3c
            com.crazymaple.reelshort.common.bean.BookChapterEntity r4 = r10.k()
            if (r4 != 0) goto L18
            goto L32
        L18:
            int r5 = r4.getLock_status()
            if (r5 != r1) goto L32
            com.newleaf.app.android.victor.player.bean.AdvUnlockEntity r1 = r4.getAdvUnlock()
            if (r1 == 0) goto L29
            java.lang.String r1 = r1.getAdvId()
            goto L2a
        L29:
            r1 = r3
        L2a:
            if (r1 == 0) goto L32
            int r1 = r1.length()
            if (r1 != 0) goto L3c
        L32:
            mr6 r10 = r10.t()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r10.setValue(r11)
            return
        L3c:
            com.crazymaple.reelshort.common.bean.BookChapterEntity r1 = r10.k()
            if (r1 == 0) goto L4c
            com.newleaf.app.android.victor.player.bean.AdvUnlockEntity r1 = r1.getAdvUnlock()
            if (r1 == 0) goto L4c
            java.lang.String r3 = r1.getAdvId()
        L4c:
            r5 = r3
            if (r5 == 0) goto L55
            int r1 = r5.length()
            if (r1 != 0) goto L57
        L55:
            r8 = r10
            goto L74
        L57:
            mr6 r1 = r10.t()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setValue(r2)
            ta7 r1 = new ta7
            r1.<init>(r10, r0)
            com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3 r4 = new com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3
            r9 = 0
            r8 = r10
            r6 = r11
            r7 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.String r10 = "/api/video/video-ad/apiFinish"
            r8.h(r10, r1, r4)
            return
        L74:
            mr6 r10 = r8.t()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r10.setValue(r11)
            if (r2 != 0) goto L97
            r8.P()
            com.google.firebase.crashlytics.FirebaseCrashlytics r10 = defpackage.ap3.c()
            java.lang.String r11 = "stop reportAdFinish, because advId is null"
            if (r10 == 0) goto L92
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            r12.<init>(r11)
            r10.recordException(r12)
        L92:
            java.lang.String r10 = "rs_novel"
            defpackage.rv.C(r10, r11)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.c.i0(java.lang.Integer, java.lang.Integer):void");
    }

    public final void j0(BookChapterEntity bookChapterEntity, String str, int i2) {
        bookChapterEntity.getClass();
        if (str.equals("play_start")) {
            k0(bookChapterEntity);
            this.Q = System.currentTimeMillis();
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str2 = this.m;
        if (str2 == null) {
            str2 = "";
        }
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, str, "chap_play_scene", "novel_reader", str2, bookChapterEntity.getBook_id(), bookChapterEntity.getChapter_id(), bookChapterEntity.getSequence(), str.equals("play_end") ? (System.currentTimeMillis() - this.Q) / 1000 : 0L, bookChapterEntity.getLock_status() == 0 ? 1 : 0, 0L, "", "", i2, this.j, 0, bookChapterEntity.getT_book_id(), 0, 0, null, null, this.l, null, null, null, false, null, 0L, null, null, null, null, null, null, 0, null, null, null, null, null, this.k, null, null, 0, null, 0, this.p, this.q, this.r, 0, null, -2162688, 409343);
    }

    public final void k0(BookChapterEntity bookChapterEntity) {
        if (I(bookChapterEntity) && bookChapterEntity.isAdultLeveAgree()) {
            String strK = do3.k(this.n0, "_", bookChapterEntity.getBook_id(), "_", bookChapterEntity.getChapter_id());
            ConcurrentHashMap concurrentHashMap = this.p0;
            Integer num = (Integer) concurrentHashMap.get(strK);
            if (num != null) {
                if (num.intValue() < 0) {
                    num = null;
                }
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (concurrentHashMap.replace(strK, num, -1)) {
                        com.newleaf.app.android.victor.report.kissreport.c.e1(lt8.a, bookChapterEntity.getBook_id(), bookChapterEntity.getChapter_id(), bookChapterEntity.getSequence(), 0, iIntValue, 21, bookChapterEntity.getT_book_id(), 1, this.l, this.k, 256);
                    }
                }
            }
        }
    }

    public final void l0(BookChapterEntity bookChapterEntity) {
        yt9 yt9Var = this.u0;
        if (yt9Var == null || !yt9Var.isActive()) {
            String book_id = this.r0;
            if (book_id == null) {
                book_id = bookChapterEntity.getBook_id();
            }
            String str = book_id;
            this.r0 = str;
            this.t0 = bookChapterEntity;
            this.w0 = false;
            this.s0 = null;
            this.m0++;
            int i2 = this.m0;
            String strA = xxa.a.A();
            yt9 yt9Var2 = this.q0;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            this.o0.clear();
            this.l0.clear();
            O(bookChapterEntity);
            this.C = null;
            this.U.setValue(EmptyList.INSTANCE);
            r().setValue(Boolean.TRUE);
            this.b.setValue(1);
            this.u0 = h(null, new lh1(i2, this, strA, 8), new NovelViewModel$resetExpiredVipProgress$2(str, i2, this, strA, null));
        }
    }

    public final void m0() {
        BookChapterEntity bookChapterEntityK = k();
        if (bookChapterEntityK == null || Intrinsics.b(this.r0, bookChapterEntityK.getBook_id())) {
            return;
        }
        int i2 = this.m0;
        String strA = xxa.a.A();
        int iU = U();
        tg1 tg1Var = (tg1) this.c0.getValue();
        h(null, null, new NovelViewModel$saveBookCache$1$1(i2, this, strA, bookChapterEntityK, iU, tg1Var != null ? tg1Var.c : 0, null));
    }

    public final void n0(boolean z, Function1 function1) {
        h(null, new ks6((t97) function1, 14), new NovelViewModel$setLike$2(z, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object o0(List list, UnlockMethod unlockMethod, w97 w97Var, boolean z, int i2, ContinuationImpl continuationImpl) {
        NovelViewModel$updateContent$1 novelViewModel$updateContent$1;
        tf0 tf0Var;
        List list2;
        int i3;
        w97 w97Var2;
        boolean z2;
        UnlockMethod unlockMethod2;
        int i4;
        w97 w97Var3;
        mr6 mr6Var;
        mr6 mr6Var2;
        NovelBookCacheEntity novelBookCacheEntity;
        Integer num;
        Integer num2;
        if (continuationImpl instanceof NovelViewModel$updateContent$1) {
            novelViewModel$updateContent$1 = (NovelViewModel$updateContent$1) continuationImpl;
            int i5 = novelViewModel$updateContent$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                novelViewModel$updateContent$1.label = i5 - Integer.MIN_VALUE;
            } else {
                novelViewModel$updateContent$1 = new NovelViewModel$updateContent$1(this, continuationImpl);
            }
        } else {
            novelViewModel$updateContent$1 = new NovelViewModel$updateContent$1(this, continuationImpl);
        }
        Object obj = novelViewModel$updateContent$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i6 = novelViewModel$updateContent$1.label;
        if (i6 != 0) {
            if (i6 == 1) {
                int i7 = novelViewModel$updateContent$1.I$0;
                z2 = novelViewModel$updateContent$1.Z$0;
                tf0Var = (tf0) novelViewModel$updateContent$1.L$3;
                w97Var2 = (w97) novelViewModel$updateContent$1.L$2;
                UnlockMethod unlockMethod3 = (UnlockMethod) novelViewModel$updateContent$1.L$1;
                List list3 = (List) novelViewModel$updateContent$1.L$0;
                kotlin.b.b(obj);
                i3 = i7;
                unlockMethod2 = unlockMethod3;
                list2 = list3;
            } else {
                if (i6 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i4 = novelViewModel$updateContent$1.I$0;
                w97Var3 = (w97) novelViewModel$updateContent$1.L$2;
                kotlin.b.b(obj);
            }
            if (i4 == this.m0 && Intrinsics.b(this.n0, xxa.a.A()) && w97Var3 != null) {
                mr6Var = this.c0;
                mr6Var2 = this.Y;
                novelBookCacheEntity = w97Var3.a;
                num = w97Var3.c;
                num2 = w97Var3.b;
                if (novelBookCacheEntity != null) {
                    mr6Var2.postValue(new Pair(Boolean.FALSE, Integer.valueOf(novelBookCacheEntity.curChapterIndex)));
                    mr6Var.postValue(new tg1(true, novelBookCacheEntity.curChapterIndex, novelBookCacheEntity.curChapterIndexOffset));
                } else if (num2 != null && num != null) {
                    mr6Var2.postValue(new Pair(Boolean.FALSE, num2));
                    mr6Var.postValue(new tg1(true, num2.intValue(), num.intValue()));
                }
            }
            return Unit.a;
        }
        kotlin.b.b(obj);
        if (i2 != this.m0 || !Intrinsics.b(this.n0, xxa.a.A())) {
            return Unit.a;
        }
        tf0Var = (tf0) CollectionsKt.firstOrNull(list);
        if (unlockMethod.needUnlock() && (tf0Var instanceof fa7)) {
            for (Map map : this.g0.values()) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    if (!((BookChapterEntity) entry.getValue()).isReadEnable()) {
                        arrayList.add(entry.getKey());
                    }
                }
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    map.remove((String) obj2);
                }
            }
            this.V.evictAll();
        }
        if (z) {
            BookChapterEntity bookChapterEntityK = k();
            if (bookChapterEntityK != null && bookChapterEntityK.isReadEnable()) {
                j0(bookChapterEntityK, "play_end", Y());
            }
            BookChapterEntity bookChapterEntityK2 = tf0Var instanceof fa7 ? ((fa7) tf0Var).e : tf0Var instanceof ka7 ? ((ka7) tf0Var).d : k();
            if (bookChapterEntityK2 != null) {
                j0(bookChapterEntityK2, "play_enter", 0);
            }
        }
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a;
        list2 = list;
        NovelViewModel$updateContent$5 novelViewModel$updateContent$5 = new NovelViewModel$updateContent$5(i2, this, list2, null);
        novelViewModel$updateContent$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
        novelViewModel$updateContent$1.L$1 = SpillingKt.nullOutSpilledVariable(unlockMethod);
        novelViewModel$updateContent$1.L$2 = w97Var;
        novelViewModel$updateContent$1.L$3 = SpillingKt.nullOutSpilledVariable(tf0Var);
        novelViewModel$updateContent$1.Z$0 = z;
        novelViewModel$updateContent$1.I$0 = i2;
        novelViewModel$updateContent$1.label = 1;
        if (ki1.S(yg4Var, novelViewModel$updateContent$5, novelViewModel$updateContent$1) != coroutine_suspended) {
            i3 = i2;
            w97Var2 = w97Var;
            z2 = z;
            unlockMethod2 = unlockMethod;
        }
        return coroutine_suspended;
        NovelViewModel$updateContent$6 novelViewModel$updateContent$6 = new NovelViewModel$updateContent$6(this, null);
        novelViewModel$updateContent$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
        novelViewModel$updateContent$1.L$1 = SpillingKt.nullOutSpilledVariable(unlockMethod2);
        novelViewModel$updateContent$1.L$2 = w97Var2;
        novelViewModel$updateContent$1.L$3 = SpillingKt.nullOutSpilledVariable(tf0Var);
        novelViewModel$updateContent$1.Z$0 = z2;
        novelViewModel$updateContent$1.I$0 = i3;
        novelViewModel$updateContent$1.label = 2;
        if (kotlinx.coroutines.c.k(500L, novelViewModel$updateContent$6, novelViewModel$updateContent$1) != coroutine_suspended) {
            i4 = i3;
            w97Var3 = w97Var2;
            if (i4 == this.m0) {
                mr6Var = this.c0;
                mr6Var2 = this.Y;
                novelBookCacheEntity = w97Var3.a;
                num = w97Var3.c;
                num2 = w97Var3.b;
                if (novelBookCacheEntity != null) {
                    mr6Var2.postValue(new Pair(Boolean.FALSE, Integer.valueOf(novelBookCacheEntity.curChapterIndex)));
                    mr6Var.postValue(new tg1(true, novelBookCacheEntity.curChapterIndex, novelBookCacheEntity.curChapterIndexOffset));
                } else if (num2 != null) {
                    mr6Var2.postValue(new Pair(Boolean.FALSE, num2));
                    mr6Var.postValue(new tg1(true, num2.intValue(), num.intValue()));
                }
            }
            return Unit.a;
        }
        return coroutine_suspended;
    }

    @Override // com.crazymaple.reelshort.common.base.a
    public final void x(String str, boolean z, boolean z2, Function1 function1, Function0 function0) {
        str.getClass();
        h(null, null, new NovelViewModel$getUnLockModel$1(this, str, z, z2, function1, function0, null));
    }
}
