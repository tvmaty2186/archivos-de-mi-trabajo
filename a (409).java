package com.newleaf.app.android.victor.cmsrn.orchestrator;

import android.os.Bundle;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import com.newleaf.app.android.victor.cmsrn.bundle.i;
import defpackage.au0;
import defpackage.f6c;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.qw0;
import defpackage.yw0;
import defpackage.zy5;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final a a = new a();

    public static Map d(yw0 yw0Var) {
        return b.h(new Pair("biz", yw0Var.a), new Pair("entry", yw0Var.b));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x019e  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0234  */
    /* JADX WARN: Code duplicated, block: B:67:0x0292  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013e, code lost:
    
        if (b(r15, r13, r14, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x022d, code lost:
    
        if (b(r14, r12, r3, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x02ce, code lost:
    
        if (a(r15, r4, r3, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0330, code lost:
    
        if (b(r15, r13, r14, r0) == r1) goto L81;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0234, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.bw5 r12, defpackage.yw0 r13, com.newleaf.app.android.victor.cmsrn.CMSReactActivity r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 876
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.orchestrator.a.a(bw5, yw0, com.newleaf.app.android.victor.cmsrn.CMSReactActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x0139 A[Catch: all -> 0x018c, TryCatch #2 {all -> 0x018c, blocks: (B:41:0x0132, B:47:0x015b, B:44:0x0139, B:46:0x013d, B:56:0x018e, B:40:0x0127), top: B:63:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x013d A[Catch: all -> 0x018c, TryCatch #2 {all -> 0x018c, blocks: (B:41:0x0132, B:47:0x015b, B:44:0x0139, B:46:0x013d, B:56:0x018e, B:40:0x0127), top: B:63:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0168  */
    /* JADX WARN: Code duplicated, block: B:51:0x0174  */
    /* JADX WARN: Code duplicated, block: B:56:0x018e A[Catch: all -> 0x018c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x018c, blocks: (B:41:0x0132, B:47:0x015b, B:44:0x0139, B:46:0x013d, B:56:0x018e, B:40:0x0127), top: B:63:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x013d, please report this as an issue */
    public final Object b(au0 au0Var, yw0 yw0Var, CMSReactActivity cMSReactActivity, ContinuationImpl continuationImpl) {
        BundleLoadOrchestrator$engineOpen$1 bundleLoadOrchestrator$engineOpen$1;
        a aVar;
        yw0 yw0Var2;
        CMSReactActivity cMSReactActivity2;
        au0 au0Var2;
        Object obj;
        yw0 yw0Var3;
        CMSReactActivity cMSReactActivity3;
        au0 au0Var3;
        Object objM806constructorimpl;
        Throwable thM809exceptionOrNullimpl;
        boolean zBooleanValue;
        if (continuationImpl instanceof BundleLoadOrchestrator$engineOpen$1) {
            bundleLoadOrchestrator$engineOpen$1 = (BundleLoadOrchestrator$engineOpen$1) continuationImpl;
            int i2 = bundleLoadOrchestrator$engineOpen$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bundleLoadOrchestrator$engineOpen$1.label = i2 - Integer.MIN_VALUE;
                aVar = this;
            } else {
                aVar = this;
                bundleLoadOrchestrator$engineOpen$1 = new BundleLoadOrchestrator$engineOpen$1(aVar, continuationImpl);
            }
        } else {
            aVar = this;
            bundleLoadOrchestrator$engineOpen$1 = new BundleLoadOrchestrator$engineOpen$1(aVar, continuationImpl);
        }
        Object obj2 = bundleLoadOrchestrator$engineOpen$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bundleLoadOrchestrator$engineOpen$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            i iVar = i.a;
            bundleLoadOrchestrator$engineOpen$1.L$0 = au0Var;
            yw0Var2 = yw0Var;
            bundleLoadOrchestrator$engineOpen$1.L$1 = yw0Var2;
            cMSReactActivity2 = cMSReactActivity;
            bundleLoadOrchestrator$engineOpen$1.L$2 = cMSReactActivity2;
            bundleLoadOrchestrator$engineOpen$1.label = 1;
            Object objC = i.c(au0Var, bundleLoadOrchestrator$engineOpen$1);
            if (objC != coroutine_suspended) {
                au0Var2 = au0Var;
                obj = objC;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cMSReactActivity3 = (CMSReactActivity) bundleLoadOrchestrator$engineOpen$1.L$2;
            yw0Var3 = (yw0) bundleLoadOrchestrator$engineOpen$1.L$1;
            au0Var3 = (au0) bundleLoadOrchestrator$engineOpen$1.L$0;
            try {
                kotlin.b.b(obj2);
                objM806constructorimpl = Result.m806constructorimpl(Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
            } catch (Throwable th) {
                th = th;
                try {
                    px8 px8Var = Result.Companion;
                    objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                } catch (Throwable th2) {
                    i iVar2 = i.a;
                    i.o(au0Var3);
                    throw th2;
                }
            }
            thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
            if (thM809exceptionOrNullimpl != null) {
                if (!(thM809exceptionOrNullimpl instanceof CancellationException)) {
                    throw thM809exceptionOrNullimpl;
                }
                zy5.a.e("CMSRN-Orchestrator", "engineOpen threw: " + thM809exceptionOrNullimpl.getMessage());
                objM806constructorimpl = Boxing.boxBoolean(false);
            }
            zBooleanValue = ((Boolean) objM806constructorimpl).booleanValue();
            i iVar3 = i.a;
            i.o(au0Var3);
            if (zBooleanValue) {
                cMSReactActivity3.getClass();
                cMSReactActivity3.runOnUiThread(new qw0(cMSReactActivity3, 1));
            } else {
                f6c.M("BUNDLE_LOAD_FAILED", b.l(d(yw0Var3), new Pair("version", au0Var3.c)));
                cMSReactActivity3.C("BUNDLE_LOAD_FAILED");
            }
            return Unit.a;
        }
        CMSReactActivity cMSReactActivity4 = (CMSReactActivity) bundleLoadOrchestrator$engineOpen$1.L$2;
        yw0 yw0Var4 = (yw0) bundleLoadOrchestrator$engineOpen$1.L$1;
        au0Var2 = (au0) bundleLoadOrchestrator$engineOpen$1.L$0;
        kotlin.b.b(obj2);
        cMSReactActivity2 = cMSReactActivity4;
        obj = obj2;
        yw0Var2 = yw0Var4;
        if (!((Boolean) obj).booleanValue()) {
            zy5.a.h("CMSRN-Orchestrator", "engineOpen aborted: version gone before load " + au0Var2);
            f6c.M("BUNDLE_LOAD_FAILED", b.l(d(yw0Var2), new Pair("version", au0Var2.c)));
            cMSReactActivity2.C("BUNDLE_LOAD_FAILED");
            return Unit.a;
        }
        LinkedHashMap linkedHashMap = yw0Var2.e;
        Bundle bundle = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        try {
            px8 px8Var2 = Result.Companion;
            String str = yw0Var2.c;
            bundleLoadOrchestrator$engineOpen$1.L$0 = au0Var2;
            bundleLoadOrchestrator$engineOpen$1.L$1 = yw0Var2;
            bundleLoadOrchestrator$engineOpen$1.L$2 = cMSReactActivity2;
            bundleLoadOrchestrator$engineOpen$1.L$3 = SpillingKt.nullOutSpilledVariable(bundle);
            bundleLoadOrchestrator$engineOpen$1.L$4 = SpillingKt.nullOutSpilledVariable(aVar);
            bundleLoadOrchestrator$engineOpen$1.I$0 = 0;
            bundleLoadOrchestrator$engineOpen$1.label = 2;
            Object objZ = cMSReactActivity2.z(au0Var2, str, bundle, bundleLoadOrchestrator$engineOpen$1);
            if (objZ != coroutine_suspended) {
                yw0Var3 = yw0Var2;
                cMSReactActivity3 = cMSReactActivity2;
                au0Var3 = au0Var2;
                obj2 = objZ;
                objM806constructorimpl = Result.m806constructorimpl(Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
                if (thM809exceptionOrNullimpl != null) {
                    if (!(thM809exceptionOrNullimpl instanceof CancellationException)) {
                        throw thM809exceptionOrNullimpl;
                    }
                    zy5.a.e("CMSRN-Orchestrator", "engineOpen threw: " + thM809exceptionOrNullimpl.getMessage());
                    objM806constructorimpl = Boxing.boxBoolean(false);
                }
                zBooleanValue = ((Boolean) objM806constructorimpl).booleanValue();
                i iVar4 = i.a;
                i.o(au0Var3);
                if (zBooleanValue) {
                    cMSReactActivity3.getClass();
                    cMSReactActivity3.runOnUiThread(new qw0(cMSReactActivity3, 1));
                } else {
                    f6c.M("BUNDLE_LOAD_FAILED", b.l(d(yw0Var3), new Pair("version", au0Var3.c)));
                    cMSReactActivity3.C("BUNDLE_LOAD_FAILED");
                }
                return Unit.a;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            yw0Var3 = yw0Var2;
            cMSReactActivity3 = cMSReactActivity2;
            au0Var3 = au0Var2;
            px8 px8Var3 = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX WARN: Code duplicated, block: B:36:0x013f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0163  */
    /* JADX WARN: Code duplicated, block: B:40:0x016d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0171  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01d6, code lost:
    
        if (com.newleaf.app.android.victor.cmsrn.bundle.i.q(r15, r5, r12, r0) == r1) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.yw0 r13, com.newleaf.app.android.victor.cmsrn.CMSReactActivity r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.orchestrator.a.c(yw0, com.newleaf.app.android.victor.cmsrn.CMSReactActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
