package com.crazymaple.apm.runtime;

import com.crazymaple.apm.transport.c;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.aq;
import defpackage.b0;
import defpackage.c0;
import defpackage.cd1;
import defpackage.cn5;
import defpackage.cr;
import defpackage.cs5;
import defpackage.fi4;
import defpackage.gq;
import defpackage.gs;
import defpackage.hb;
import defpackage.in1;
import defpackage.iq;
import defpackage.jq;
import defpackage.jw4;
import defpackage.kq;
import defpackage.kr;
import defpackage.kw4;
import defpackage.l8c;
import defpackage.lq;
import defpackage.mq;
import defpackage.nq;
import defpackage.nt9;
import defpackage.of9;
import defpackage.oq;
import defpackage.or;
import defpackage.ot1;
import defpackage.pq;
import defpackage.t68;
import defpackage.ts;
import defpackage.uq;
import defpackage.us;
import defpackage.v46;
import defpackage.vq;
import defpackage.wb7;
import defpackage.we;
import defpackage.yb7;
import defpackage.yg6;
import defpackage.zr;
import defpackage.zs;
import java.io.File;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, nt9] */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, aq] */
    /* JADX WARN: Type inference failed for: r7v10, types: [T, kw4] */
    /* JADX WARN: Type inference failed for: r9v9, types: [T, java.lang.Object, jw4] */
    public static pq a(VictorApplication victorApplication, gq gqVar, yb7 yb7Var, iq iqVar, Function0 function0, fi4 fi4Var, zs zsVar) {
        com.crazymaple.apm.crash.b bVar;
        int i2;
        in1 in1Var;
        ts tsVar = yb7Var.e;
        gqVar.getClass();
        File noBackupFilesDir = victorApplication.getNoBackupFilesDir();
        StringBuilder sb = new StringBuilder("apm-stability/");
        uq uqVar = gqVar.a;
        byte[] bytes = uqVar.a.getBytes(Charsets.UTF_8);
        bytes.getClass();
        sb.append(UUID.nameUUIDFromBytes(bytes));
        File file = new File(noBackupFilesDir, sb.toString());
        t68 t68Var = new t68(victorApplication, uqVar.a, zsVar.k);
        WeakHashMap weakHashMap = cs5.f2568i;
        cs5 cs5VarT = l8c.t(victorApplication);
        v46 v46Var = v46.b;
        if (iqVar.c()) {
            com.crazymaple.apm.crash.b bVar2 = tsVar.d;
            if (bVar2 == null) {
                bVar2 = new com.crazymaple.apm.crash.b(iqVar, new jq(cs5VarT, 0), new ApmComposition$Companion$create$collector$2(v46Var), new ApmComposition$Companion$create$collector$3(t68Var));
            }
            bVar = bVar2;
        } else {
            bVar = null;
        }
        Function0 function1 = tsVar.b;
        Function0 function2 = tsVar.c;
        function1.getClass();
        function2.getClass();
        ts tsVar2 = new ts(true, function1, function2, bVar, iqVar);
        us usVar = new us(zsVar.f4763h, zsVar.l, uqVar.j);
        yg6 yg6Var = new yg6(victorApplication, kr.b());
        zr zrVar = new zr(new File(file, "quarantine"));
        or orVar = new or(function1, function2);
        cr crVar = new cr(victorApplication);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (iqVar.c) {
            wb7 wb7Var = yb7Var.c;
            i2 = 0;
            oq oqVar = new oq(i2, ref$ObjectRef);
            wb7Var.getClass();
            usVar.d.getClass();
            in1 in1Var2 = new in1();
            in1Var2.c = victorApplication;
            in1Var2.d = oqVar;
            in1Var = in1Var2;
        } else {
            i2 = 0;
            in1Var = null;
        }
        ?? kw4Var = new kw4(gqVar, tsVar2, usVar.d, usVar, file, zrVar, crVar);
        ref$ObjectRef.element = kw4Var;
        in1 in1Var3 = in1Var;
        boolean z = i2;
        vq vqVar = new vq(victorApplication, gqVar, tsVar2, zsVar, file, yb7Var, function0, yg6Var, v46Var, usVar, kw4Var);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        AtomicBoolean atomicBoolean = new AtomicBoolean(z);
        cn5 cn5Var = new cn5(vqVar, new nq(1, ref$ObjectRef2), new we(ref$ObjectRef2, 3, atomicBoolean, cs5VarT), new hb(2, ref$ObjectRef, ref$ObjectRef4));
        of9 of9Var = new of9(victorApplication, gqVar, tsVar2, usVar.d, zsVar, usVar, file, zrVar, orVar, new jq(cs5VarT, 1), new kq(atomicBoolean, 0), new c0(9, iqVar, cn5Var), new lq(cn5Var, 0), crVar);
        ot1 ot1Var = new ot1(bVar, vqVar, new b0(of9Var, 14), new mq(ref$ObjectRef2, ref$ObjectRef4, 0));
        ref$ObjectRef2.element = new nt9(zsVar, of9Var, usVar, yg6Var, new mq(ref$ObjectRef3, ref$ObjectRef4, 1));
        com.crazymaple.apm.runtime.capability.a aVar = new com.crazymaple.apm.runtime.capability.a(ot1Var, in1Var3);
        com.crazymaple.apm.runtime.capability.b bVar3 = new com.crazymaple.apm.runtime.capability.b(ot1Var);
        T t = ref$ObjectRef2.element;
        if (t == 0) {
            Intrinsics.h("stability");
            throw null;
        }
        ref$ObjectRef3.element = new aq(vqVar, cd1.i(bVar3, aVar, cn5Var, (nt9) t));
        c cVarK = gqVar.k();
        c0 c0Var = new c0(10, ref$ObjectRef2, cs5VarT);
        T t2 = ref$ObjectRef.element;
        if (t2 == 0) {
            Intrinsics.h("incidents");
            throw null;
        }
        gs gsVar = new gs(gqVar, tsVar2, cVarK, c0Var, new ApmComposition$Companion$create$uploader$2((kw4) t2), crVar, orVar, new kq(atomicBoolean, 1));
        T t3 = ref$ObjectRef.element;
        if (t3 == 0) {
            Intrinsics.h("incidents");
            throw null;
        }
        ?? jw4Var = new jw4(vqVar, (kw4) t3, gsVar, new nq(0, ref$ObjectRef2));
        ref$ObjectRef4.element = jw4Var;
        T t4 = ref$ObjectRef3.element;
        if (t4 == 0) {
            Intrinsics.h("registry");
            throw null;
        }
        aq aqVar = (aq) t4;
        T t5 = ref$ObjectRef2.element;
        if (t5 == 0) {
            Intrinsics.h("stability");
            throw null;
        }
        T t6 = ref$ObjectRef.element;
        if (t6 != 0) {
            return new pq(aqVar, aVar, jw4Var, new kq(atomicBoolean, 2));
        }
        Intrinsics.h("incidents");
        throw null;
    }
}
