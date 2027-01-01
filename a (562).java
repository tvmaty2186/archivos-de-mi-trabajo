package com.crazymaple.apm.stability;

import defpackage.dd1;
import defpackage.dn5;
import defpackage.en5;
import defpackage.fn5;
import defpackage.hn5;
import defpackage.in5;
import defpackage.lq;
import defpackage.nd4;
import defpackage.oi5;
import defpackage.t46;
import defpackage.u46;
import defpackage.v46;
import defpackage.zg0;
import defpackage.zm5;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Function0 a;
    public final zm5 b;
    public final lq c;
    public final lq d;
    public final lq e;
    public final lq f;
    public final zm5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zm5 f742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t46 f743i;

    public a(Function0 function0, zm5 zm5Var, lq lqVar, lq lqVar2, lq lqVar3, lq lqVar4, zm5 zm5Var2, zm5 zm5Var3, zm5 zm5Var4, lq lqVar5, v46 v46Var) {
        v46Var.getClass();
        this.a = function0;
        this.b = zm5Var;
        this.c = lqVar;
        this.d = lqVar2;
        this.e = lqVar3;
        this.f = lqVar4;
        this.g = zm5Var2;
        this.f742h = zm5Var4;
        this.f743i = new t46(v46Var, zm5Var2, new fn5(this, 0), new fn5(this, 1), new LagMonitor$observation$3(this), zm5Var3, lqVar5, new nd4(this, 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    public static final en5 a(Ref$ObjectRef ref$ObjectRef, long j, in5 in5Var, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5, a aVar, long j2, boolean z) {
        ?? arrayList;
        Object obj = ref$ObjectRef.element;
        ?? arrayList2 = 0;
        if (obj == null) {
            zg0.p("Required value was null.");
            return null;
        }
        String str = (String) obj;
        ArrayDeque arrayDeque = (ArrayDeque) ref$ObjectRef2.element;
        if (arrayDeque != null) {
            arrayList = new ArrayList(dd1.o(arrayDeque, 10));
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                arrayList.add(((hn5) it.next()).a);
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = EmptyList.INSTANCE;
        }
        ?? r10 = arrayList;
        ArrayDeque arrayDeque2 = (ArrayDeque) ref$ObjectRef2.element;
        if (arrayDeque2 != null) {
            arrayList2 = new ArrayList(dd1.o(arrayDeque2, 10));
            Iterator it2 = arrayDeque2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((hn5) it2.next()).c));
            }
        }
        if (arrayList2 == 0) {
            arrayList2 = EmptyList.INSTANCE;
        }
        return new en5(str, j, j2, in5Var, r10, z, arrayList2, (Map) ref$ObjectRef3.element, ref$BooleanRef.element, (dn5) ref$ObjectRef4.element, (String) ref$ObjectRef5.element, (Map) aVar.f742h.invoke());
    }

    public final void b() {
        t46 t46Var = this.f743i;
        synchronized (t46Var) {
            if (t46Var.f4176h == null && t46Var.f4177i == null) {
                u46 u46Var = new u46();
                Thread thread = new Thread(new oi5(5, t46Var, u46Var), "apm-lag-monitor");
                thread.setDaemon(true);
                u46Var.b = thread;
                t46Var.f4176h = u46Var;
                Thread thread2 = u46Var.b;
                if (thread2 != null) {
                    thread2.start();
                } else {
                    Intrinsics.h("thread");
                    throw null;
                }
            }
        }
    }

    public final void c(boolean z) {
        t46 t46Var = this.f743i;
        synchronized (t46Var) {
            u46 u46Var = t46Var.f4176h;
            if (u46Var == null) {
                return;
            }
            u46Var.a = z;
            t46Var.f4176h = null;
            Thread thread = u46Var.b;
            if (thread != null) {
                thread.interrupt();
            } else {
                Intrinsics.h("thread");
                throw null;
            }
        }
    }
}
