package androidx.recyclerview.widget;

import android.os.Trace;
import defpackage.hga;
import defpackage.j2b;
import defpackage.k64;
import defpackage.se7;
import defpackage.wp8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final se7 f = new se7(16);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static c0 d(RecyclerView recyclerView, int i2, long j) {
        int iH = recyclerView.mChildHelper.h();
        for (int i3 = 0; i3 < iH; i3++) {
            c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.g(i3));
            if (childViewHolderInt.mPosition == i2 && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        w wVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            c0 c0VarN = wVar.n(i2, j);
            if (c0VarN != null) {
                if (!c0VarN.isBound() || c0VarN.isInvalid()) {
                    wVar.a(c0VarN, false);
                } else {
                    wVar.k(c0VarN.itemView);
                }
            }
            return c0VarN;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i2, int i3) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.a.contains(recyclerView)) {
                j2b.h("attempting to post unregistered view!");
                return;
            } else if (this.b == 0) {
                this.b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        g gVar = recyclerView.mPrefetchRegistry;
        gVar.a = i2;
        gVar.b = i3;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    public final void c(long j) {
        k64 k64Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        k64 k64Var2;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i3);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.b(recyclerView3, false);
                i2 += recyclerView3.mPrefetchRegistry.d;
            }
        }
        arrayList.ensureCapacity(i2);
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i5);
            if (recyclerView4.getWindowVisibility() == 0) {
                g gVar = recyclerView4.mPrefetchRegistry;
                int iAbs = Math.abs(gVar.b) + Math.abs(gVar.a);
                for (int i6 = 0; i6 < gVar.d * 2; i6 += 2) {
                    if (i4 >= arrayList.size()) {
                        k64Var2 = new k64();
                        arrayList.add(k64Var2);
                    } else {
                        k64Var2 = (k64) arrayList.get(i4);
                    }
                    int[] iArr = gVar.c;
                    int i7 = iArr[i6 + 1];
                    k64Var2.a = i7 <= iAbs;
                    k64Var2.b = iAbs;
                    k64Var2.c = i7;
                    k64Var2.d = recyclerView4;
                    k64Var2.e = iArr[i6];
                    i4++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i8 = 0; i8 < arrayList.size() && (recyclerView = (k64Var = (k64) arrayList.get(i8)).d) != null; i8++) {
            c0 c0VarD = d(recyclerView, k64Var.e, k64Var.a ? Long.MAX_VALUE : j);
            if (c0VarD != null && c0VarD.mNestedRecyclerView != null && c0VarD.isBound() && !c0VarD.isInvalid() && (recyclerView2 = c0VarD.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.h() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                g gVar2 = recyclerView2.mPrefetchRegistry;
                gVar2.b(recyclerView2, true);
                if (gVar2.d != 0) {
                    try {
                        int i9 = hga.a;
                        Trace.beginSection("RV Nested Prefetch");
                        wp8 wp8Var = recyclerView2.mState;
                        q qVar = recyclerView2.mAdapter;
                        wp8Var.d = 1;
                        wp8Var.e = qVar.getItemCount();
                        wp8Var.g = false;
                        wp8Var.f4510h = false;
                        wp8Var.f4511i = false;
                        for (int i10 = 0; i10 < gVar2.d * 2; i10 += 2) {
                            d(recyclerView2, gVar2.c[i10], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i11 = hga.a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            k64Var.a = false;
            k64Var.b = 0;
            k64Var.c = 0;
            k64Var.d = null;
            k64Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i2 = hga.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i3);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    c(TimeUnit.MILLISECONDS.toNanos(jMax) + this.c);
                }
            }
            this.b = 0L;
        } finally {
            this.b = 0L;
            int i4 = hga.a;
            Trace.endSection();
        }
    }
}
