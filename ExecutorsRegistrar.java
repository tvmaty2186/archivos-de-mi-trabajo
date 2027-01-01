package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.dra;
import defpackage.ed2;
import defpackage.eo0;
import defpackage.gz1;
import defpackage.hb0;
import defpackage.ks5;
import defpackage.l8c;
import defpackage.m53;
import defpackage.pp5;
import defpackage.uk1;
import defpackage.xd8;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final pp5 a = new pp5(new uk1(1));
    public static final pp5 b = new pp5(new uk1(2));
    public static final pp5 c = new pp5(new uk1(3));
    public static final pp5 d = new pp5(new uk1(4));

    public static ed2 a() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return new ed2(Executors.newFixedThreadPool(4, new gz1("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xd8 xd8Var = new xd8(hb0.class, ScheduledExecutorService.class);
        xd8[] xd8VarArr = {new xd8(hb0.class, ExecutorService.class), new xd8(hb0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(xd8Var);
        for (xd8 xd8Var2 : xd8VarArr) {
            l8c.a(xd8Var2, "Null interface");
        }
        Collections.addAll(hashSet, xd8VarArr);
        bk1 bk1Var = new bk1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new m53(4), hashSet3);
        xd8 xd8Var3 = new xd8(eo0.class, ScheduledExecutorService.class);
        xd8[] xd8VarArr2 = {new xd8(eo0.class, ExecutorService.class), new xd8(eo0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(xd8Var3);
        for (xd8 xd8Var4 : xd8VarArr2) {
            l8c.a(xd8Var4, "Null interface");
        }
        Collections.addAll(hashSet4, xd8VarArr2);
        bk1 bk1Var2 = new bk1(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new m53(5), hashSet6);
        xd8 xd8Var5 = new xd8(ks5.class, ScheduledExecutorService.class);
        xd8[] xd8VarArr3 = {new xd8(ks5.class, ExecutorService.class), new xd8(ks5.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(xd8Var5);
        for (xd8 xd8Var6 : xd8VarArr3) {
            l8c.a(xd8Var6, "Null interface");
        }
        Collections.addAll(hashSet7, xd8VarArr3);
        bk1 bk1Var3 = new bk1(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new m53(6), hashSet9);
        ak1 ak1VarA = bk1.a(new xd8(dra.class, Executor.class));
        ak1VarA.f = new m53(7);
        return Arrays.asList(bk1Var, bk1Var2, bk1Var3, ak1VarA.b());
    }
}
