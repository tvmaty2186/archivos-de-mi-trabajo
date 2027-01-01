package com.facebook.internal;

import defpackage.st1;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {
    public TreeSet a;

    /* JADX WARN: Code duplicated, block: B:11:0x0010 A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #1 {all -> 0x000e, blocks: (B:4:0x0003, B:6:0x0007, B:20:0x0029, B:22:0x002d, B:24:0x0033, B:11:0x0010, B:19:0x0027, B:18:0x0024, B:15:0x001e), top: B:31:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x001e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized void a(boolean z) {
        z0 z0Var;
        TreeSet treeSetG;
        if (z) {
            z0Var = z0.a;
            treeSetG = null;
            if (!st1.a.contains(z0.class)) {
                treeSetG = z0Var.g(this);
            }
            this.a = treeSetG;
        } else {
            try {
                TreeSet treeSet = this.a;
                if (treeSet == null || treeSet.isEmpty()) {
                    z0Var = z0.a;
                    treeSetG = null;
                    if (!st1.a.contains(z0.class)) {
                        try {
                            treeSetG = z0Var.g(this);
                        } catch (Throwable th) {
                            st1.a(z0.class, th);
                        }
                    }
                    this.a = treeSetG;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        TreeSet treeSet2 = this.a;
        if (treeSet2 == null || treeSet2.isEmpty()) {
            e();
        }
    }

    public abstract String b();

    public abstract String c();

    public String d() {
        return "id_token,token,signed_request,graph_domain";
    }

    public void e() {
    }
}
