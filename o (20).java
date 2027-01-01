package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import defpackage.a92;
import defpackage.b92;
import defpackage.d7b;
import defpackage.v82;
import defpackage.w82;
import defpackage.z82;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ o(RecyclerView recyclerView, int i2) {
        this.a = i2;
        this.b = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i2 = this.a;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.mIsAttached) {
                        recyclerView.requestLayout();
                    } else if (!recyclerView.mLayoutSuppressed) {
                        recyclerView.consumePendingUpdateOperations();
                    } else {
                        recyclerView.mLayoutWasDefered = true;
                    }
                    break;
                }
                break;
            default:
                r rVar = recyclerView.mItemAnimator;
                if (rVar != null) {
                    b92 b92Var = (b92) rVar;
                    long j = b92Var.d;
                    ArrayList arrayList = b92Var.f325h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = b92Var.j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = b92Var.k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = b92Var.f326i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z = false;
                    } else {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            c0 c0Var = (c0) obj;
                            View view = c0Var.itemView;
                            ArrayList arrayList5 = arrayList;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            b92Var.q.add(c0Var);
                            viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new w82(b92Var, c0Var, viewPropertyAnimatorAnimate, view)).start();
                            arrayList = arrayList5;
                            zIsEmpty = zIsEmpty;
                            zIsEmpty2 = zIsEmpty2;
                        }
                        boolean z2 = zIsEmpty;
                        boolean z3 = zIsEmpty2;
                        arrayList.clear();
                        if (!z3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList2);
                            b92Var.m.add(arrayList6);
                            arrayList2.clear();
                            v82 v82Var = new v82(b92Var, arrayList6, 0);
                            if (z2) {
                                v82Var.run();
                            } else {
                                View view2 = ((a92) arrayList6.get(0)).a.itemView;
                                WeakHashMap weakHashMap = d7b.a;
                                view2.postOnAnimationDelayed(v82Var, j);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList3);
                            b92Var.n.add(arrayList7);
                            arrayList3.clear();
                            v82 v82Var2 = new v82(b92Var, arrayList7, 1);
                            if (z2) {
                                v82Var2.run();
                            } else {
                                View view3 = ((z82) arrayList7.get(0)).a.itemView;
                                WeakHashMap weakHashMap2 = d7b.a;
                                view3.postOnAnimationDelayed(v82Var2, j);
                            }
                        }
                        if (zIsEmpty4) {
                            z = false;
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.addAll(arrayList4);
                            b92Var.l.add(arrayList8);
                            arrayList4.clear();
                            v82 v82Var3 = new v82(b92Var, arrayList8, 2);
                            if (z2 && z3 && zIsEmpty3) {
                                v82Var3.run();
                                z = false;
                            } else {
                                if (z2) {
                                    j = 0;
                                }
                                long jMax = Math.max(!z3 ? b92Var.e : 0L, zIsEmpty3 ? 0L : b92Var.f) + j;
                                z = false;
                                View view4 = ((c0) arrayList8.get(0)).itemView;
                                WeakHashMap weakHashMap3 = d7b.a;
                                view4.postOnAnimationDelayed(v82Var3, jMax);
                            }
                        }
                    }
                } else {
                    z = false;
                }
                recyclerView.mPostedAnimatorRunner = z;
                break;
        }
    }
}
