package com.newleaf.app.android.victor.hall.category;

import android.util.LruCache;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.ag4;
import defpackage.b21;
import defpackage.b46;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.ff4;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.k21;
import defpackage.ki1;
import defpackage.l21;
import defpackage.lf4;
import defpackage.m21;
import defpackage.m55;
import defpackage.mr6;
import defpackage.n3b;
import defpackage.o57;
import defpackage.od8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qp;
import defpackage.u82;
import defpackage.xc0;
import defpackage.ya1;
import defpackage.yg4;
import defpackage.yo0;
import defpackage.yt9;
import defpackage.z11;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f1999h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2000i = new mr6();
    public final mr6 j = new mr6();
    public final mr6 k = new mr6();
    public final mr6 l = new mr6();
    public final mr6 m = new mr6();
    public final mr6 n = new mr6();
    public final Lazy o = kotlin.a.b(new xc0(28));
    public final int p = 24;
    public final ObservableArrayList q = new ObservableArrayList();
    public String r = "";
    public final LruCache s = new LruCache(10);
    public yt9 t;
    public boolean u;

    public static final Object j(b bVar, List list, SuspendLambda suspendLambda) {
        bVar.getClass();
        pa2 pa2Var = ow2.a;
        return ki1.S(u82.b, new CategoryViewModel$convertFilterRequestParam$2(list, bVar, null), suspendLambda);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x020a  */
    /* JADX WARN: Code duplicated, block: B:112:0x020b A[Catch: Exception -> 0x0211, CancellationException -> 0x0214, TRY_LEAVE, TryCatch #23 {CancellationException -> 0x0214, Exception -> 0x0211, blocks: (B:109:0x01da, B:112:0x020b), top: B:190:0x01da }] */
    /* JADX WARN: Code duplicated, block: B:171:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:176:0x0320  */
    /* JADX WARN: Code duplicated, block: B:190:0x01da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0118  */
    /* JADX WARN: Code duplicated, block: B:78:0x0127 A[Catch: Exception -> 0x013a, CancellationException -> 0x013d, TryCatch #19 {CancellationException -> 0x013d, Exception -> 0x013a, blocks: (B:76:0x011d, B:78:0x0127, B:80:0x012b, B:82:0x0133, B:91:0x0143, B:92:0x0145, B:94:0x015d, B:98:0x0188, B:100:0x0196, B:105:0x01a2, B:119:0x0217), top: B:198:0x011d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public static final Object k(b bVar, boolean z, l21 l21Var, ContinuationImpl continuationImpl) throws Throwable {
        CategoryViewModel$reloadData$1 categoryViewModel$reloadData$1;
        Continuation continuation;
        ?? r6;
        ?? r5;
        ?? r7;
        ?? r8;
        yg4 yg4Var;
        CategoryViewModel$reloadData$$inlined$runOnMain$6 categoryViewModel$reloadData$$inlined$runOnMain$6;
        yg4 yg4Var2;
        CategoryViewModel$reloadData$$inlined$runOnMain$5 categoryViewModel$reloadData$$inlined$runOnMain$5;
        boolean z2;
        l21 l21Var2;
        boolean z3;
        boolean z4;
        l21 l21Var3;
        int i2;
        l21 l21Var4;
        int i3;
        l21 l21Var5;
        boolean z5;
        BaseResp baseResp;
        yg4 yg4Var3;
        CategoryViewModel$reloadData$$inlined$runOnMain$4 categoryViewModel$reloadData$$inlined$runOnMain$4;
        Object obj;
        ?? r0;
        String lastBookId;
        l21 l21Var6;
        List list;
        boolean z6;
        Object objS;
        int i4;
        ?? r9;
        bVar.getClass();
        if (!(continuationImpl instanceof CategoryViewModel$reloadData$1) || (r9 = (i4 = (categoryViewModel$reloadData$1 = (CategoryViewModel$reloadData$1) continuationImpl).label) & Integer.MIN_VALUE) == 0) {
            categoryViewModel$reloadData$1 = new CategoryViewModel$reloadData$1(bVar, continuationImpl);
        } else {
            categoryViewModel$reloadData$1.label = i4 - Integer.MIN_VALUE;
        }
        CategoryViewModel$reloadData$1 categoryViewModel$reloadData$2 = categoryViewModel$reloadData$1;
        Object objW0 = categoryViewModel$reloadData$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = categoryViewModel$reloadData$2.label;
        try {
            switch (i5) {
                case 0:
                    kotlin.b.b(objW0);
                    try {
                        pa2 pa2Var = ow2.a;
                        yg4 yg4Var4 = b46.a;
                        try {
                            CategoryViewModel$reloadData$$inlined$runOnMain$1 categoryViewModel$reloadData$$inlined$runOnMain$1 = new CategoryViewModel$reloadData$$inlined$runOnMain$1(null, bVar);
                            l21Var2 = l21Var;
                            try {
                                categoryViewModel$reloadData$2.L$0 = l21Var2;
                                z2 = z;
                                try {
                                    categoryViewModel$reloadData$2.Z$0 = z2;
                                    categoryViewModel$reloadData$2.I$0 = 0;
                                    categoryViewModel$reloadData$2.label = 1;
                                    if (ki1.S(yg4Var4, categoryViewModel$reloadData$$inlined$runOnMain$1, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    z3 = z2;
                                    try {
                                        n3b n3bVarC = qp.c();
                                        n3bVarC.getClass();
                                        try {
                                            int i6 = l21Var2.b;
                                            try {
                                                int i7 = bVar.p;
                                                try {
                                                    String str = bVar.r;
                                                    String str2 = l21Var2.a;
                                                    if (z3) {
                                                        i2 = 100;
                                                    } else {
                                                        i2 = 1;
                                                    }
                                                    categoryViewModel$reloadData$2.L$0 = l21Var2;
                                                    categoryViewModel$reloadData$2.Z$0 = z3;
                                                    l21Var4 = l21Var2;
                                                    try {
                                                        categoryViewModel$reloadData$2.I$0 = 1;
                                                        categoryViewModel$reloadData$2.label = 2;
                                                        z4 = z3;
                                                        continuation = null;
                                                        l21Var3 = l21Var4;
                                                        try {
                                                            objW0 = n3bVarC.W0(i6, 1, i7, "", str, null, null, str2, i2, categoryViewModel$reloadData$2);
                                                            if (objW0 == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            i3 = 1;
                                                            l21Var5 = l21Var3;
                                                            z5 = z4;
                                                            try {
                                                                baseResp = (BaseResp) objW0;
                                                                if (baseResp.isResponceOk() || (obj = baseResp.data) == null) {
                                                                    pa2 pa2Var2 = ow2.a;
                                                                    yg4Var3 = b46.a;
                                                                    categoryViewModel$reloadData$$inlined$runOnMain$4 = new CategoryViewModel$reloadData$$inlined$runOnMain$4(continuation, bVar, z5);
                                                                    categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(l21Var5);
                                                                    categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                                                                    categoryViewModel$reloadData$2.Z$0 = z5;
                                                                    categoryViewModel$reloadData$2.I$0 = i3;
                                                                    categoryViewModel$reloadData$2.I$1 = 0;
                                                                    categoryViewModel$reloadData$2.label = 6;
                                                                    if (ki1.S(yg4Var3, categoryViewModel$reloadData$$inlined$runOnMain$4, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                } else {
                                                                    String showSessionId = ((QueryBooksByTagResponse) obj).getShowSessionId();
                                                                    if (showSessionId == null) {
                                                                        r0 = continuation;
                                                                    } else if (showSessionId.length() == 0) {
                                                                        r0 = showSessionId;
                                                                        r0 = continuation;
                                                                    }
                                                                    if (r0 != 0) {
                                                                        bVar.r = r0;
                                                                    }
                                                                    ExecutorService executorService = od8.a;
                                                                    od8.d(PvPage.Categories, 0, 6);
                                                                    Object obj2 = baseResp.data;
                                                                    obj2.getClass();
                                                                    ArrayList arrayListO = o((QueryBooksByTagResponse) obj2, i3);
                                                                    if (arrayListO.isEmpty()) {
                                                                        pa2 pa2Var3 = ow2.a;
                                                                        yg4 yg4Var5 = b46.a;
                                                                        CategoryViewModel$reloadData$$inlined$runOnMain$2 categoryViewModel$reloadData$$inlined$runOnMain$2 = new CategoryViewModel$reloadData$$inlined$runOnMain$2(continuation, bVar);
                                                                        categoryViewModel$reloadData$2.L$0 = l21Var5;
                                                                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                                                                        categoryViewModel$reloadData$2.L$2 = SpillingKt.nullOutSpilledVariable(arrayListO);
                                                                        categoryViewModel$reloadData$2.Z$0 = z5;
                                                                        categoryViewModel$reloadData$2.I$0 = i3;
                                                                        categoryViewModel$reloadData$2.I$1 = 0;
                                                                        categoryViewModel$reloadData$2.label = 3;
                                                                        if (ki1.S(yg4Var5, categoryViewModel$reloadData$$inlined$runOnMain$2, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                            return coroutine_suspended;
                                                                        }
                                                                    } else {
                                                                        LruCache lruCache = bVar.s;
                                                                        String string = l21Var5.toString();
                                                                        QueryBooksByTagResponse queryBooksByTagResponse = (QueryBooksByTagResponse) baseResp.data;
                                                                        if (queryBooksByTagResponse == null || (lastBookId = queryBooksByTagResponse.getLastBookId()) == null) {
                                                                            lastBookId = "";
                                                                        }
                                                                        m21 m21Var = new m21(1, lastBookId, arrayListO);
                                                                        m21Var.d = m21.a(m21Var);
                                                                        Unit unit = Unit.a;
                                                                        lruCache.put(string, m21Var);
                                                                        pa2 pa2Var4 = ow2.a;
                                                                        yg4 yg4Var6 = b46.a;
                                                                        CategoryViewModel$reloadData$$inlined$runOnMain$3 categoryViewModel$reloadData$$inlined$runOnMain$3 = new CategoryViewModel$reloadData$$inlined$runOnMain$3(continuation, bVar, arrayListO, baseResp);
                                                                        categoryViewModel$reloadData$2.L$0 = l21Var5;
                                                                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                                                                        categoryViewModel$reloadData$2.L$2 = SpillingKt.nullOutSpilledVariable(arrayListO);
                                                                        categoryViewModel$reloadData$2.Z$0 = z5;
                                                                        categoryViewModel$reloadData$2.I$0 = i3;
                                                                        categoryViewModel$reloadData$2.I$1 = 0;
                                                                        categoryViewModel$reloadData$2.label = 4;
                                                                        if (ki1.S(yg4Var6, categoryViewModel$reloadData$$inlined$runOnMain$3, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                            return coroutine_suspended;
                                                                        }
                                                                    }
                                                                    l21Var6 = l21Var5;
                                                                    list = arrayListO;
                                                                    z6 = z5;
                                                                    if (z6) {
                                                                        try {
                                                                            int i8 = l21Var6.b;
                                                                            List list2 = l21Var6.c;
                                                                            categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(l21Var6);
                                                                            categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                                                                            categoryViewModel$reloadData$2.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                                            categoryViewModel$reloadData$2.Z$0 = z6;
                                                                            categoryViewModel$reloadData$2.I$0 = i3;
                                                                            categoryViewModel$reloadData$2.label = 5;
                                                                            pa2 pa2Var5 = ow2.a;
                                                                            objS = ki1.S(u82.b, new CategoryViewModel$reportClickFilter$2(i8, list2, continuation), categoryViewModel$reloadData$2);
                                                                            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                                                                                objS = Unit.a;
                                                                                break;
                                                                            }
                                                                            if (objS == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                        } catch (CancellationException e) {
                                                                            e = e;
                                                                            r7 = l21Var6;
                                                                            r8 = z6;
                                                                            if (!bVar.u) {
                                                                                throw e;
                                                                            }
                                                                            pa2 pa2Var6 = ow2.a;
                                                                            yg4Var2 = b46.a;
                                                                            categoryViewModel$reloadData$$inlined$runOnMain$5 = new CategoryViewModel$reloadData$$inlined$runOnMain$5(continuation, bVar, r8);
                                                                            categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r7);
                                                                            categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                                                            categoryViewModel$reloadData$2.L$2 = continuation;
                                                                            categoryViewModel$reloadData$2.Z$0 = r8;
                                                                            categoryViewModel$reloadData$2.I$0 = 0;
                                                                            categoryViewModel$reloadData$2.label = 7;
                                                                            if (ki1.S(yg4Var2, categoryViewModel$reloadData$$inlined$runOnMain$5, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                        } catch (Exception e2) {
                                                                            e = e2;
                                                                            r6 = l21Var6;
                                                                            r5 = z6;
                                                                            pa2 pa2Var7 = ow2.a;
                                                                            yg4Var = b46.a;
                                                                            categoryViewModel$reloadData$$inlined$runOnMain$6 = new CategoryViewModel$reloadData$$inlined$runOnMain$6(continuation, bVar, r5);
                                                                            categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r6);
                                                                            categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                                                            categoryViewModel$reloadData$2.L$2 = continuation;
                                                                            categoryViewModel$reloadData$2.Z$0 = r5;
                                                                            categoryViewModel$reloadData$2.I$0 = 0;
                                                                            categoryViewModel$reloadData$2.label = 8;
                                                                            if (ki1.S(yg4Var, categoryViewModel$reloadData$$inlined$runOnMain$6, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (CancellationException e3) {
                                                                e = e3;
                                                                r8 = z5;
                                                                r7 = l21Var5;
                                                                if (!bVar.u) {
                                                                    throw e;
                                                                }
                                                                pa2 pa2Var8 = ow2.a;
                                                                yg4Var2 = b46.a;
                                                                categoryViewModel$reloadData$$inlined$runOnMain$5 = new CategoryViewModel$reloadData$$inlined$runOnMain$5(continuation, bVar, r8);
                                                                categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r7);
                                                                categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                                                categoryViewModel$reloadData$2.L$2 = continuation;
                                                                categoryViewModel$reloadData$2.Z$0 = r8;
                                                                categoryViewModel$reloadData$2.I$0 = 0;
                                                                categoryViewModel$reloadData$2.label = 7;
                                                                if (ki1.S(yg4Var2, categoryViewModel$reloadData$$inlined$runOnMain$5, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                r5 = z5;
                                                                r6 = l21Var5;
                                                                pa2 pa2Var9 = ow2.a;
                                                                yg4Var = b46.a;
                                                                categoryViewModel$reloadData$$inlined$runOnMain$6 = new CategoryViewModel$reloadData$$inlined$runOnMain$6(continuation, bVar, r5);
                                                                categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r6);
                                                                categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                                                categoryViewModel$reloadData$2.L$2 = continuation;
                                                                categoryViewModel$reloadData$2.Z$0 = r5;
                                                                categoryViewModel$reloadData$2.I$0 = 0;
                                                                categoryViewModel$reloadData$2.label = 8;
                                                                if (ki1.S(yg4Var, categoryViewModel$reloadData$$inlined$runOnMain$6, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            }
                                                            return Unit.a;
                                                        } catch (CancellationException e5) {
                                                            e = e5;
                                                            r7 = l21Var3;
                                                            r8 = z4;
                                                            if (!bVar.u) {
                                                                throw e;
                                                            }
                                                            pa2 pa2Var10 = ow2.a;
                                                            yg4Var2 = b46.a;
                                                            categoryViewModel$reloadData$$inlined$runOnMain$5 = new CategoryViewModel$reloadData$$inlined$runOnMain$5(continuation, bVar, r8);
                                                            categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r7);
                                                            categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                                            categoryViewModel$reloadData$2.L$2 = continuation;
                                                            categoryViewModel$reloadData$2.Z$0 = r8;
                                                            categoryViewModel$reloadData$2.I$0 = 0;
                                                            categoryViewModel$reloadData$2.label = 7;
                                                            if (ki1.S(yg4Var2, categoryViewModel$reloadData$$inlined$runOnMain$5, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            return Unit.a;
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            r6 = l21Var3;
                                                            r5 = z4;
                                                            pa2 pa2Var11 = ow2.a;
                                                            yg4Var = b46.a;
                                                            categoryViewModel$reloadData$$inlined$runOnMain$6 = new CategoryViewModel$reloadData$$inlined$runOnMain$6(continuation, bVar, r5);
                                                            categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r6);
                                                            categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                                            categoryViewModel$reloadData$2.L$2 = continuation;
                                                            categoryViewModel$reloadData$2.Z$0 = r5;
                                                            categoryViewModel$reloadData$2.I$0 = 0;
                                                            categoryViewModel$reloadData$2.label = 8;
                                                            if (ki1.S(yg4Var, categoryViewModel$reloadData$$inlined$runOnMain$6, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            return Unit.a;
                                                        }
                                                    } catch (CancellationException e7) {
                                                        e = e7;
                                                        z4 = z3;
                                                        continuation = null;
                                                        l21Var3 = l21Var4;
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        z4 = z3;
                                                        continuation = null;
                                                        l21Var3 = l21Var4;
                                                    }
                                                } catch (CancellationException e9) {
                                                    e = e9;
                                                    z4 = z3;
                                                    l21Var3 = l21Var2;
                                                    continuation = null;
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    z4 = z3;
                                                    l21Var3 = l21Var2;
                                                    continuation = null;
                                                }
                                            } catch (CancellationException e11) {
                                                e = e11;
                                                z4 = z3;
                                                l21Var3 = l21Var2;
                                                continuation = null;
                                            } catch (Exception e12) {
                                                e = e12;
                                                z4 = z3;
                                                l21Var3 = l21Var2;
                                                continuation = null;
                                            }
                                        } catch (CancellationException e13) {
                                            e = e13;
                                            z4 = z3;
                                            l21Var3 = l21Var2;
                                            continuation = null;
                                        } catch (Exception e14) {
                                            e = e14;
                                            z4 = z3;
                                            l21Var3 = l21Var2;
                                            continuation = null;
                                        }
                                    } catch (CancellationException e15) {
                                        e = e15;
                                        z4 = z3;
                                        continuation = null;
                                        l21Var3 = l21Var2;
                                    } catch (Exception e16) {
                                        e = e16;
                                        z4 = z3;
                                        continuation = null;
                                        l21Var3 = l21Var2;
                                    }
                                } catch (CancellationException e17) {
                                    e = e17;
                                    continuation = null;
                                    boolean z7 = z2;
                                    r7 = l21Var2;
                                    r8 = z7;
                                    if (!bVar.u) {
                                        throw e;
                                    }
                                    pa2 pa2Var12 = ow2.a;
                                    yg4Var2 = b46.a;
                                    categoryViewModel$reloadData$$inlined$runOnMain$5 = new CategoryViewModel$reloadData$$inlined$runOnMain$5(continuation, bVar, r8);
                                    categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r7);
                                    categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                    categoryViewModel$reloadData$2.L$2 = continuation;
                                    categoryViewModel$reloadData$2.Z$0 = r8;
                                    categoryViewModel$reloadData$2.I$0 = 0;
                                    categoryViewModel$reloadData$2.label = 7;
                                    if (ki1.S(yg4Var2, categoryViewModel$reloadData$$inlined$runOnMain$5, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.a;
                                } catch (Exception e18) {
                                    e = e18;
                                    continuation = null;
                                    boolean z8 = z2;
                                    r6 = l21Var2;
                                    r5 = z8;
                                    pa2 pa2Var13 = ow2.a;
                                    yg4Var = b46.a;
                                    categoryViewModel$reloadData$$inlined$runOnMain$6 = new CategoryViewModel$reloadData$$inlined$runOnMain$6(continuation, bVar, r5);
                                    categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r6);
                                    categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                    categoryViewModel$reloadData$2.L$2 = continuation;
                                    categoryViewModel$reloadData$2.Z$0 = r5;
                                    categoryViewModel$reloadData$2.I$0 = 0;
                                    categoryViewModel$reloadData$2.label = 8;
                                    if (ki1.S(yg4Var, categoryViewModel$reloadData$$inlined$runOnMain$6, categoryViewModel$reloadData$2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.a;
                                }
                            } catch (CancellationException e19) {
                                e = e19;
                                z2 = z;
                            } catch (Exception e20) {
                                e = e20;
                                z2 = z;
                            }
                        } catch (CancellationException e21) {
                            e = e21;
                            z2 = z;
                            l21Var2 = l21Var;
                        } catch (Exception e22) {
                            e = e22;
                            z2 = z;
                            l21Var2 = l21Var;
                        }
                    } catch (CancellationException e23) {
                        e = e23;
                        z2 = z;
                        l21Var2 = l21Var;
                    } catch (Exception e24) {
                        e = e24;
                        z2 = z;
                        l21Var2 = l21Var;
                    }
                    break;
                case 1:
                    z3 = categoryViewModel$reloadData$2.Z$0;
                    l21Var2 = (l21) categoryViewModel$reloadData$2.L$0;
                    kotlin.b.b(objW0);
                    n3b n3bVarC2 = qp.c();
                    n3bVarC2.getClass();
                    int i9 = l21Var2.b;
                    int i10 = bVar.p;
                    String str3 = bVar.r;
                    String str4 = l21Var2.a;
                    if (z3) {
                        i2 = 100;
                    } else {
                        i2 = 1;
                    }
                    categoryViewModel$reloadData$2.L$0 = l21Var2;
                    categoryViewModel$reloadData$2.Z$0 = z3;
                    l21Var4 = l21Var2;
                    categoryViewModel$reloadData$2.I$0 = 1;
                    categoryViewModel$reloadData$2.label = 2;
                    z4 = z3;
                    continuation = null;
                    l21Var3 = l21Var4;
                    objW0 = n3bVarC2.W0(i9, 1, i10, "", str3, null, null, str4, i2, categoryViewModel$reloadData$2);
                    if (objW0 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = 1;
                    l21Var5 = l21Var3;
                    z5 = z4;
                    baseResp = (BaseResp) objW0;
                    if (baseResp.isResponceOk()) {
                        break;
                    }
                    pa2 pa2Var14 = ow2.a;
                    yg4Var3 = b46.a;
                    categoryViewModel$reloadData$$inlined$runOnMain$4 = new CategoryViewModel$reloadData$$inlined$runOnMain$4(continuation, bVar, z5);
                    categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(l21Var5);
                    categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                    categoryViewModel$reloadData$2.Z$0 = z5;
                    categoryViewModel$reloadData$2.I$0 = i3;
                    categoryViewModel$reloadData$2.I$1 = 0;
                    categoryViewModel$reloadData$2.label = 6;
                    if (ki1.S(yg4Var3, categoryViewModel$reloadData$$inlined$runOnMain$4, categoryViewModel$reloadData$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.a;
                case 2:
                    i3 = categoryViewModel$reloadData$2.I$0;
                    boolean z9 = categoryViewModel$reloadData$2.Z$0;
                    l21 l21Var7 = (l21) categoryViewModel$reloadData$2.L$0;
                    try {
                        kotlin.b.b(objW0);
                        continuation = null;
                        z5 = z9;
                        l21Var5 = l21Var7;
                        baseResp = (BaseResp) objW0;
                        if (baseResp.isResponceOk()) {
                        }
                        pa2 pa2Var15 = ow2.a;
                        yg4Var3 = b46.a;
                        categoryViewModel$reloadData$$inlined$runOnMain$4 = new CategoryViewModel$reloadData$$inlined$runOnMain$4(continuation, bVar, z5);
                        categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(l21Var5);
                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                        categoryViewModel$reloadData$2.Z$0 = z5;
                        categoryViewModel$reloadData$2.I$0 = i3;
                        categoryViewModel$reloadData$2.I$1 = 0;
                        categoryViewModel$reloadData$2.label = 6;
                        if (ki1.S(yg4Var3, categoryViewModel$reloadData$$inlined$runOnMain$4, categoryViewModel$reloadData$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    } catch (CancellationException e25) {
                        e = e25;
                        continuation = null;
                        r8 = z9;
                        r7 = l21Var7;
                        if (!bVar.u) {
                            throw e;
                        }
                        pa2 pa2Var16 = ow2.a;
                        yg4Var2 = b46.a;
                        categoryViewModel$reloadData$$inlined$runOnMain$5 = new CategoryViewModel$reloadData$$inlined$runOnMain$5(continuation, bVar, r8);
                        categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r7);
                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                        categoryViewModel$reloadData$2.L$2 = continuation;
                        categoryViewModel$reloadData$2.Z$0 = r8;
                        categoryViewModel$reloadData$2.I$0 = 0;
                        categoryViewModel$reloadData$2.label = 7;
                        if (ki1.S(yg4Var2, categoryViewModel$reloadData$$inlined$runOnMain$5, categoryViewModel$reloadData$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    } catch (Exception e26) {
                        e = e26;
                        continuation = null;
                        r5 = z9;
                        r6 = l21Var7;
                        pa2 pa2Var17 = ow2.a;
                        yg4Var = b46.a;
                        categoryViewModel$reloadData$$inlined$runOnMain$6 = new CategoryViewModel$reloadData$$inlined$runOnMain$6(continuation, bVar, r5);
                        categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r6);
                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                        categoryViewModel$reloadData$2.L$2 = continuation;
                        categoryViewModel$reloadData$2.Z$0 = r5;
                        categoryViewModel$reloadData$2.I$0 = 0;
                        categoryViewModel$reloadData$2.label = 8;
                        if (ki1.S(yg4Var, categoryViewModel$reloadData$$inlined$runOnMain$6, categoryViewModel$reloadData$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    return Unit.a;
                case 3:
                    i3 = categoryViewModel$reloadData$2.I$0;
                    boolean z10 = categoryViewModel$reloadData$2.Z$0;
                    list = (List) categoryViewModel$reloadData$2.L$2;
                    baseResp = (BaseResp) categoryViewModel$reloadData$2.L$1;
                    z6 = z10;
                    l21Var6 = (l21) categoryViewModel$reloadData$2.L$0;
                    try {
                        kotlin.b.b(objW0);
                        continuation = null;
                        z6 = z6;
                        l21Var6 = l21Var6;
                        if (z6) {
                            int i11 = l21Var6.b;
                            List list3 = l21Var6.c;
                            categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(l21Var6);
                            categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                            categoryViewModel$reloadData$2.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            categoryViewModel$reloadData$2.Z$0 = z6;
                            categoryViewModel$reloadData$2.I$0 = i3;
                            categoryViewModel$reloadData$2.label = 5;
                            pa2 pa2Var18 = ow2.a;
                            objS = ki1.S(u82.b, new CategoryViewModel$reportClickFilter$2(i11, list3, continuation), categoryViewModel$reloadData$2);
                            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                                objS = Unit.a;
                                break;
                            }
                            if (objS == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } catch (CancellationException e27) {
                        e = e27;
                        continuation = null;
                        r7 = l21Var6;
                        r8 = z6;
                        if (!bVar.u) {
                            throw e;
                        }
                        pa2 pa2Var19 = ow2.a;
                        yg4Var2 = b46.a;
                        categoryViewModel$reloadData$$inlined$runOnMain$5 = new CategoryViewModel$reloadData$$inlined$runOnMain$5(continuation, bVar, r8);
                        categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r7);
                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                        categoryViewModel$reloadData$2.L$2 = continuation;
                        categoryViewModel$reloadData$2.Z$0 = r8;
                        categoryViewModel$reloadData$2.I$0 = 0;
                        categoryViewModel$reloadData$2.label = 7;
                        if (ki1.S(yg4Var2, categoryViewModel$reloadData$$inlined$runOnMain$5, categoryViewModel$reloadData$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    } catch (Exception e28) {
                        e = e28;
                        continuation = null;
                        r6 = l21Var6;
                        r5 = z6;
                        pa2 pa2Var110 = ow2.a;
                        yg4Var = b46.a;
                        categoryViewModel$reloadData$$inlined$runOnMain$6 = new CategoryViewModel$reloadData$$inlined$runOnMain$6(continuation, bVar, r5);
                        categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(r6);
                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(e);
                        categoryViewModel$reloadData$2.L$2 = continuation;
                        categoryViewModel$reloadData$2.Z$0 = r5;
                        categoryViewModel$reloadData$2.I$0 = 0;
                        categoryViewModel$reloadData$2.label = 8;
                        if (ki1.S(yg4Var, categoryViewModel$reloadData$$inlined$runOnMain$6, categoryViewModel$reloadData$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    return Unit.a;
                case 4:
                    i3 = categoryViewModel$reloadData$2.I$0;
                    boolean z11 = categoryViewModel$reloadData$2.Z$0;
                    list = (List) categoryViewModel$reloadData$2.L$2;
                    baseResp = (BaseResp) categoryViewModel$reloadData$2.L$1;
                    z6 = z11;
                    l21Var6 = (l21) categoryViewModel$reloadData$2.L$0;
                    kotlin.b.b(objW0);
                    continuation = null;
                    z6 = z6;
                    l21Var6 = l21Var6;
                    if (z6) {
                        int i12 = l21Var6.b;
                        List list4 = l21Var6.c;
                        categoryViewModel$reloadData$2.L$0 = SpillingKt.nullOutSpilledVariable(l21Var6);
                        categoryViewModel$reloadData$2.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
                        categoryViewModel$reloadData$2.L$2 = SpillingKt.nullOutSpilledVariable(list);
                        categoryViewModel$reloadData$2.Z$0 = z6;
                        categoryViewModel$reloadData$2.I$0 = i3;
                        categoryViewModel$reloadData$2.label = 5;
                        pa2 pa2Var111 = ow2.a;
                        objS = ki1.S(u82.b, new CategoryViewModel$reportClickFilter$2(i12, list4, continuation), categoryViewModel$reloadData$2);
                        if (objS != m55.getCOROUTINE_SUSPENDED()) {
                            objS = Unit.a;
                            break;
                        }
                        if (objS == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.a;
                case 5:
                    boolean z12 = categoryViewModel$reloadData$2.Z$0;
                    kotlin.b.b(objW0);
                    return Unit.a;
                case 6:
                    boolean z13 = categoryViewModel$reloadData$2.Z$0;
                    kotlin.b.b(objW0);
                    return Unit.a;
                case 7:
                    kotlin.b.b(objW0);
                    return Unit.a;
                case 8:
                    kotlin.b.b(objW0);
                    return Unit.a;
                default:
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e29) {
            e = e29;
            continuation = null;
            r7 = r9;
            r8 = i5;
        } catch (Exception e30) {
            e = e30;
            continuation = null;
            r6 = r9;
            r5 = i5;
        }
    }

    public static final void l(b bVar, boolean z) {
        mr6 mr6Var = bVar.n;
        ObservableArrayList observableArrayList = bVar.q;
        if (z) {
            observableArrayList.clear();
            mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
        } else if (observableArrayList.isEmpty()) {
            mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
        } else {
            bVar.f2000i.postValue(UIStatus.STATE_REQUEST_ERROR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    public static ArrayList o(QueryBooksByTagResponse queryBooksByTagResponse, int i2) throws Throwable {
        Throwable th;
        ArrayList arrayList;
        ?? r5;
        ArrayList arrayList2 = new ArrayList();
        try {
            List<HallBookBean> books = queryBooksByTagResponse.getBooks();
            List<HallBookBean> recBooks = queryBooksByTagResponse.getRecBooks();
            if ((books != null && (!books.isEmpty())) || (recBooks != null && (!recBooks.isEmpty()))) {
                Throwable th2 = null;
                if (books != null) {
                    List<HallBookBean> list = books;
                    ArrayList arrayList3 = new ArrayList(dd1.o(list, 10));
                    ArrayList arrayList4 = arrayList3;
                    int i3 = 0;
                    for (Object obj : list) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            Throwable th3 = th2;
                            cd1.n();
                            throw th3;
                        }
                        ArrayList arrayList5 = arrayList4;
                        arrayList5.add(new ff4(i3, (HallBookBean) obj, 10016, 0, 0, "", 0, 0, 1536));
                        arrayList4 = arrayList5;
                        i3 = i4;
                        th2 = th2;
                    }
                    th = th2;
                    arrayList = arrayList4;
                } else {
                    th = null;
                    arrayList = null;
                }
                if (recBooks != null) {
                    List<HallBookBean> list2 = recBooks;
                    ArrayList arrayList6 = new ArrayList(dd1.o(list2, 10));
                    int i5 = 0;
                    for (Object obj2 : list2) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            cd1.n();
                            throw th;
                        }
                        arrayList6.add(new ff4(i5, (HallBookBean) obj2, 10017, ((arrayList == null || arrayList.isEmpty()) ? 1 : 0) ^ 1, 0, "", 0, 0, 512));
                        i5 = i6;
                    }
                    r5 = arrayList6;
                } else {
                    r5 = th;
                }
                if (arrayList != null && (!arrayList.isEmpty())) {
                    arrayList2.addAll(arrayList);
                } else if (i2 == 1) {
                    arrayList2.add(new lf4());
                }
                if (r5 != 0 && (!r5.isEmpty())) {
                    String strO = ji1.o(R.string.recommend_for_you);
                    strO.getClass();
                    arrayList2.add(new ag4(strO));
                    arrayList2.addAll(r5);
                }
                if (queryBooksByTagResponse.isFinished() == 1) {
                    arrayList2.add(new o57(th, 3));
                }
            }
        } catch (Exception unused) {
        }
        return arrayList2;
    }

    public final void m() {
        b bVar;
        yt9 yt9VarH;
        yt9 yt9Var = this.t;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        CategoryViewModel$loadMoreData$requestBlock$1 categoryViewModel$loadMoreData$requestBlock$1 = new CategoryViewModel$loadMoreData$requestBlock$1(this, null);
        k21 k21Var = new k21(this, 0);
        if (this.u) {
            ya1 ya1VarL = hya.L(this);
            pa2 pa2Var = ow2.a;
            bVar = this;
            yt9VarH = ki1.C(ya1VarL, u82.b, null, new CategoryViewModel$launchCancelableRequest$1(categoryViewModel$loadMoreData$requestBlock$1, bVar, "api/ms/hall/getBooksBySearchBar", k21Var, null), 2);
        } else {
            bVar = this;
            yt9VarH = bVar.h("api/ms/hall/getBooksBySearchBar", k21Var, categoryViewModel$loadMoreData$requestBlock$1);
        }
        bVar.t = yt9VarH;
    }

    public final void n(boolean z) {
        b bVar;
        yt9 yt9VarH;
        yt9 yt9Var = this.t;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        CategoryViewModel$refreshData$requestBlock$1 categoryViewModel$refreshData$requestBlock$1 = new CategoryViewModel$refreshData$requestBlock$1(this, z, null);
        k21 k21Var = new k21(this, 2);
        if (this.u) {
            ya1 ya1VarL = hya.L(this);
            pa2 pa2Var = ow2.a;
            bVar = this;
            yt9VarH = ki1.C(ya1VarL, u82.b, null, new CategoryViewModel$launchCancelableRequest$1(categoryViewModel$refreshData$requestBlock$1, bVar, "api/ms/hall/getBooksBySearchBar", k21Var, null), 2);
        } else {
            bVar = this;
            yt9VarH = bVar.h("api/ms/hall/getBooksBySearchBar", k21Var, categoryViewModel$refreshData$requestBlock$1);
        }
        bVar.t = yt9VarH;
    }

    public final void p() {
        List list = (List) this.k.getValue();
        if (list == null) {
            return;
        }
        boolean z = true;
        if (!this.u) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    z11 z11Var = ((b21) it.next()).d;
                    if (z11Var != null && z11Var.a != 0) {
                        z = false;
                        break loop1;
                    }
                }
            }
        } else {
            List<b21> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                loop1: for (b21 b21Var : list3) {
                    List list4 = b21Var.e;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                z11 z11Var2 = (z11) it2.next();
                                if (!Intrinsics.b(z11Var2.b, "ID_ALL") && (!b21Var.a || z11Var2.a != 0)) {
                                    z = false;
                                    break loop1;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        }
        boolean z2 = this.u;
        mr6 mr6Var = this.l;
        if (z2) {
            mr6Var.setValue(ji1.o(z ? R.string.category_filter_all_content : R.string.category_filter_selected_filters));
            return;
        }
        if (z) {
            mr6Var.setValue(ji1.o(R.string.categories_page_default_sort));
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            b21 b21Var2 = (b21) obj;
            z11 z11Var3 = b21Var2.d;
            if ((z11Var3 != null && z11Var3.a != 0) || b21Var2.a) {
                arrayList.add(obj);
            }
        }
        mr6Var.setValue(CollectionsKt.U(arrayList, " · ", null, null, new yo0(12), 30));
    }
}
