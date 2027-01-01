package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.aq8;
import defpackage.d7b;
import defpackage.e61;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.jx6;
import defpackage.l2c;
import defpackage.mp8;
import defpackage.r3;
import defpackage.sp8;
import defpackage.tp8;
import defpackage.yz0;
import defpackage.zg0;
import defpackage.zp8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public tp8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f260h;

    public w(RecyclerView recyclerView) {
        this.f260h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public static void f(ViewGroup viewGroup, boolean z) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                f((ViewGroup) childAt, true);
            }
        }
        if (z) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
            } else {
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }
    }

    public final void a(c0 c0Var, boolean z) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(c0Var);
        View view = c0Var.itemView;
        RecyclerView recyclerView = this.f260h;
        aq8 aq8Var = recyclerView.mAccessibilityDelegate;
        if (aq8Var != null) {
            r3 r3VarK = aq8Var.k();
            d7b.o(view, r3VarK instanceof zp8 ? (r3) ((zp8) r3VarK).e.remove(view) : null);
        }
        if (z) {
            if (recyclerView.mRecyclerListeners.size() > 0) {
                recyclerView.mRecyclerListeners.get(0).getClass();
                j2b.c();
                return;
            }
            q qVar = recyclerView.mAdapter;
            if (qVar != null) {
                qVar.onViewRecycled(c0Var);
            }
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.d(c0Var);
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Objects.toString(c0Var);
            }
        }
        c0Var.mBindingAdapter = null;
        c0Var.mOwnerRecyclerView = null;
        tp8 tp8VarD = d();
        tp8VarD.getClass();
        int itemViewType = c0Var.getItemViewType();
        ArrayList arrayList = tp8VarD.b(itemViewType).a;
        if (((sp8) tp8VarD.a.get(itemViewType)).b <= arrayList.size()) {
            jx6.f(c0Var.itemView);
        } else if (RecyclerView.sDebugAssertionsEnabled && arrayList.contains(c0Var)) {
            zg0.p("this scrap item already exists");
        } else {
            c0Var.resetInternal();
            arrayList.add(c0Var);
        }
    }

    public final void b() {
        this.a.clear();
        i();
    }

    public final int c(int i2) {
        RecyclerView recyclerView = this.f260h;
        if (i2 >= 0 && i2 < recyclerView.mState.b()) {
            return !recyclerView.mState.g ? i2 : recyclerView.mAdapterHelper.f(i2, 0);
        }
        StringBuilder sbM = js1.m(i2, "invalid position ", ". State item count is ");
        sbM.append(recyclerView.mState.b());
        sbM.append(recyclerView.exceptionLabel());
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public final tp8 d() {
        if (this.g == null) {
            this.g = new tp8();
            g();
        }
        return this.g;
    }

    public final View e(int i2) {
        return n(i2, Long.MAX_VALUE).itemView;
    }

    public final void g() {
        if (this.g != null) {
            RecyclerView recyclerView = this.f260h;
            if (recyclerView.mAdapter == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            tp8 tp8Var = this.g;
            tp8Var.c.add(recyclerView.mAdapter);
        }
    }

    public final void h(q qVar, boolean z) {
        tp8 tp8Var = this.g;
        if (tp8Var != null) {
            SparseArray sparseArray = tp8Var.a;
            Set set = tp8Var.c;
            set.remove(qVar);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                ArrayList arrayList = ((sp8) sparseArray.get(sparseArray.keyAt(i2))).a;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    jx6.f(((c0) arrayList.get(i3)).itemView);
                }
            }
        }
    }

    public final void i() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            g gVar = this.f260h.mPrefetchRegistry;
            int[] iArr = gVar.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            gVar.d = 0;
        }
    }

    public final void j(int i2) {
        int i3 = RecyclerView.HORIZONTAL;
        ArrayList arrayList = this.c;
        c0 c0Var = (c0) arrayList.get(i2);
        if (RecyclerView.sVerboseLoggingEnabled) {
            Objects.toString(c0Var);
        }
        a(c0Var, true);
        arrayList.remove(i2);
    }

    public final void k(View view) {
        c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zIsTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.f260h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (childViewHolderInt.isScrap()) {
            childViewHolderInt.unScrap();
        } else if (childViewHolderInt.wasReturnedFromScrap()) {
            childViewHolderInt.clearReturnedFromScrapFlag();
        }
        l(childViewHolderInt);
        if (recyclerView.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
            return;
        }
        recyclerView.mItemAnimator.d(childViewHolderInt);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1 A[LOOP:2: B:57:0x00b6->B:61:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x00c4 A[EDGE_INSN: B:87:0x00c4->B:62:0x00c4 BREAK  A[LOOP:1: B:53:0x00a1->B:60:0x00be], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00c4 A[EDGE_INSN: B:88:0x00c4->B:62:0x00c4 BREAK  A[LOOP:1: B:53:0x00a1->B:60:0x00be, LOOP_LABEL: LOOP:1: B:53:0x00a1->B:60:0x00be], SYNTHETIC] */
    public final void l(c0 c0Var) {
        boolean z;
        int i2;
        int i3;
        g gVar;
        int i4;
        int i5;
        boolean zIsScrap = c0Var.isScrap();
        boolean z2 = false;
        boolean z3 = true;
        RecyclerView recyclerView = this.f260h;
        if (zIsScrap || c0Var.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(c0Var.isScrap());
            sb.append(" isAttached:");
            sb.append(c0Var.itemView.getParent() != null);
            sb.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb.toString());
        }
        if (c0Var.isTmpDetached()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(c0Var);
            zg0.p(yz0.g(recyclerView, sb2));
            return;
        }
        if (c0Var.shouldIgnore()) {
            zg0.p(yz0.g(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            return;
        }
        boolean zDoesTransientStatePreventRecycling = c0Var.doesTransientStatePreventRecycling();
        q qVar = recyclerView.mAdapter;
        boolean z4 = qVar != null && zDoesTransientStatePreventRecycling && qVar.onFailedToRecycleView(c0Var);
        boolean z5 = RecyclerView.sDebugAssertionsEnabled;
        ArrayList arrayList = this.c;
        if (z5 && arrayList.contains(c0Var)) {
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(c0Var);
            zg0.p(yz0.g(recyclerView, sb3));
            return;
        }
        if (z4 || c0Var.isRecyclable()) {
            if (this.f <= 0 || c0Var.hasAnyOfTheFlags(526)) {
                z = false;
            } else {
                int size = arrayList.size();
                if (size >= this.f && size > 0) {
                    j(0);
                    size--;
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0) {
                    g gVar2 = recyclerView.mPrefetchRegistry;
                    int i6 = c0Var.mPosition;
                    if (gVar2.c != null) {
                        int i7 = gVar2.d * 2;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                i2 = size - 1;
                                loop1: while (i2 >= 0) {
                                    i3 = ((c0) arrayList.get(i2)).mPosition;
                                    gVar = recyclerView.mPrefetchRegistry;
                                    if (gVar.c != null) {
                                        break;
                                    }
                                    i4 = gVar.d * 2;
                                    i5 = 0;
                                    while (true) {
                                        if (i5 < i4) {
                                            break loop1;
                                        } else if (gVar.c[i5] == i3) {
                                            break;
                                        } else {
                                            i5 += 2;
                                        }
                                    }
                                    i2--;
                                }
                                size = i2 + 1;
                            } else if (gVar2.c[i8] != i6) {
                                i8 += 2;
                            }
                        }
                    } else {
                        i2 = size - 1;
                        loop1: while (i2 >= 0) {
                            i3 = ((c0) arrayList.get(i2)).mPosition;
                            gVar = recyclerView.mPrefetchRegistry;
                            if (gVar.c != null) {
                                break;
                                break;
                            }
                            i4 = gVar.d * 2;
                            i5 = 0;
                            while (true) {
                                if (i5 < i4) {
                                    break loop1;
                                    break loop1;
                                } else if (gVar.c[i5] == i3) {
                                    break;
                                } else {
                                    i5 += 2;
                                }
                            }
                            i2--;
                        }
                        size = i2 + 1;
                    }
                }
                arrayList.add(size, c0Var);
                z = true;
            }
            if (z) {
                z3 = false;
            } else {
                a(c0Var, true);
            }
            z2 = z;
        } else {
            if (RecyclerView.sVerboseLoggingEnabled) {
                recyclerView.exceptionLabel();
            }
            z3 = false;
        }
        recyclerView.mViewInfoStore.d(c0Var);
        if (z2 || z3 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        jx6.f(c0Var.itemView);
        c0Var.mBindingAdapter = null;
        c0Var.mOwnerRecyclerView = null;
    }

    public final void m(View view) {
        c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zHasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f260h;
        if (!zHasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            this.b.add(childViewHolderInt);
            return;
        }
        if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !recyclerView.mAdapter.hasStableIds()) {
            zg0.p(yz0.g(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        } else {
            childViewHolderInt.setScrapContainer(this, false);
            this.a.add(childViewHolderInt);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0182  */
    /* JADX WARN: Code duplicated, block: B:106:0x019d  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01da  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:133:0x0216  */
    /* JADX WARN: Code duplicated, block: B:182:0x0312 A[EDGE_INSN: B:182:0x0312->B:183:0x0313 BREAK  A[LOOP:5: B:177:0x02fa->B:181:0x030f]] */
    /* JADX WARN: Code duplicated, block: B:211:0x039f  */
    /* JADX WARN: Code duplicated, block: B:219:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:225:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:227:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:233:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:235:0x0401  */
    /* JADX WARN: Code duplicated, block: B:242:0x0430  */
    /* JADX WARN: Code duplicated, block: B:244:0x043c  */
    /* JADX WARN: Code duplicated, block: B:248:0x0447  */
    /* JADX WARN: Code duplicated, block: B:249:0x0459  */
    /* JADX WARN: Code duplicated, block: B:252:0x0461  */
    /* JADX WARN: Code duplicated, block: B:256:0x047c  */
    /* JADX WARN: Code duplicated, block: B:259:0x048b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0495  */
    /* JADX WARN: Code duplicated, block: B:262:0x049b  */
    /* JADX WARN: Code duplicated, block: B:266:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:268:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:270:0x04b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x04be  */
    /* JADX WARN: Code duplicated, block: B:276:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:280:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:281:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:283:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:284:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:287:0x04f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:289:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:300:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0083 A[EDGE_INSN: B:35:0x0083->B:36:0x0084 BREAK  A[LOOP:0: B:14:0x0027->B:20:0x0041]] */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:75:0x011b A[EDGE_INSN: B:75:0x011b->B:95:0x0176 BREAK  A[LOOP:1: B:43:0x0095->B:56:0x00c1]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x013b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0178  */
    /* JADX WARN: Code duplicated, block: B:98:0x017e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final c0 n(int i2, long j) {
        c0 childViewHolderInt;
        int i3;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i4;
        long j2;
        long j3;
        long j4;
        int itemViewType;
        int i5;
        long nanoTime;
        long j5;
        int i6;
        int i7;
        View view;
        aq8 aq8Var;
        r3 r3VarK;
        zp8 zp8Var;
        r3 r3VarC;
        long j6;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView.LayoutParams layoutParams2;
        boolean z;
        int iF;
        RecyclerView recyclerViewFindNestedRecyclerView;
        c0 c0Var;
        int size;
        int i8;
        ArrayList arrayList3;
        int size2;
        int i9;
        View view2;
        int size3;
        int i10;
        c0 c0Var2;
        b bVar;
        e61 e61Var;
        int iIndexOfChild;
        int iJ;
        c0 childViewHolderInt2;
        int i11;
        boolean z2;
        int size4;
        int iF2;
        RecyclerView recyclerView = this.f260h;
        if (i2 < 0 || i2 >= recyclerView.mState.b()) {
            StringBuilder sbM = jl5.m(i2, i2, "Invalid item position ", "(", "). Item count:");
            sbM.append(recyclerView.mState.b());
            sbM.append(recyclerView.exceptionLabel());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        int i12 = 1;
        if (recyclerView.mState.g) {
            ArrayList arrayList4 = this.b;
            if (arrayList4 != null && (size4 = arrayList4.size()) != 0) {
                int i13 = 0;
                while (true) {
                    if (i13 >= size4) {
                        if (recyclerView.mAdapter.hasStableIds() && (iF2 = recyclerView.mAdapterHelper.f(i2, 0)) > 0 && iF2 < recyclerView.mAdapter.getItemCount()) {
                            long itemId = recyclerView.mAdapter.getItemId(iF2);
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size4) {
                                    childViewHolderInt = null;
                                    break;
                                }
                                c0 c0Var3 = (c0) this.b.get(i14);
                                if (!c0Var3.wasReturnedFromScrap() && c0Var3.getItemId() == itemId) {
                                    c0Var3.addFlags(32);
                                    childViewHolderInt = c0Var3;
                                    break;
                                }
                                i14++;
                            }
                        } else {
                            childViewHolderInt = null;
                            break;
                        }
                    } else {
                        childViewHolderInt = (c0) this.b.get(i13);
                        if (!childViewHolderInt.wasReturnedFromScrap() && childViewHolderInt.getLayoutPosition() == i2) {
                            childViewHolderInt.addFlags(32);
                            break;
                        }
                        i13++;
                    }
                }
            } else {
                childViewHolderInt = null;
                break;
            }
            if (childViewHolderInt != null) {
                i3 = 1;
            }
            arrayList = this.a;
            arrayList2 = this.c;
            if (childViewHolderInt == null) {
                size = arrayList.size();
                i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        arrayList3 = recyclerView.mChildHelper.c;
                        size2 = arrayList3.size();
                        i9 = 0;
                        while (true) {
                            if (i9 < size2) {
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList3.get(i9);
                            childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view2);
                            if (childViewHolderInt2.getLayoutPosition() != i2 && !childViewHolderInt2.isInvalid() && !childViewHolderInt2.isRemoved()) {
                                break;
                            }
                            i9++;
                        }
                        if (view2 != null) {
                            size3 = arrayList2.size();
                            i10 = 0;
                            while (true) {
                                if (i10 < size3) {
                                    childViewHolderInt = null;
                                    break;
                                }
                                c0Var2 = (c0) arrayList2.get(i10);
                                if (c0Var2.isInvalid() && c0Var2.getLayoutPosition() == i2 && !c0Var2.isAttachedToTransitionOverlay()) {
                                    arrayList2.remove(i10);
                                    if (RecyclerView.sVerboseLoggingEnabled) {
                                        c0Var2.toString();
                                    }
                                } else {
                                    i10++;
                                }
                            }
                        } else {
                            childViewHolderInt = RecyclerView.getChildViewHolderInt(view2);
                            bVar = recyclerView.mChildHelper;
                            e61Var = bVar.b;
                            iIndexOfChild = ((RecyclerView) bVar.a.a).indexOfChild(view2);
                            if (iIndexOfChild >= 0) {
                                ho3.g(view2, "view is not a child, cannot hide ");
                                return null;
                            }
                            if (e61Var.p(iIndexOfChild)) {
                                j2b.n(view2, "trying to unhide a view that was not hidden");
                                return null;
                            }
                            e61Var.l(iIndexOfChild);
                            bVar.l(view2);
                            iJ = recyclerView.mChildHelper.j(view2);
                            if (iJ != -1) {
                                recyclerView.mChildHelper.c(iJ);
                                m(view2);
                                childViewHolderInt.addFlags(8224);
                                break;
                            }
                            StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb.append(childViewHolderInt);
                            j2b.h(yz0.g(recyclerView, sb));
                            return null;
                        }
                    } else {
                        c0Var2 = (c0) arrayList.get(i8);
                        if (!c0Var2.wasReturnedFromScrap() || c0Var2.getLayoutPosition() != i2 || c0Var2.isInvalid() || (!recyclerView.mState.g && c0Var2.isRemoved())) {
                            i8++;
                        } else {
                            c0Var2.addFlags(32);
                        }
                    }
                    childViewHolderInt = c0Var2;
                    break;
                }
                if (childViewHolderInt != null) {
                    if (!childViewHolderInt.isRemoved()) {
                        i11 = childViewHolderInt.mPosition;
                        if (i11 >= 0 || i11 >= recyclerView.mAdapter.getItemCount()) {
                            StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb2.append(childViewHolderInt);
                            l2c.i(yz0.g(recyclerView, sb2));
                            return null;
                        }
                        z2 = (recyclerView.mState.g || recyclerView.mAdapter.getItemViewType(childViewHolderInt.mPosition) == childViewHolderInt.getItemViewType()) && (!recyclerView.mAdapter.hasStableIds() || childViewHolderInt.getItemId() == recyclerView.mAdapter.getItemId(childViewHolderInt.mPosition));
                    } else {
                        if (!RecyclerView.sDebugAssertionsEnabled && !recyclerView.mState.g) {
                            j2b.h(yz0.g(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                            return null;
                        }
                        z2 = recyclerView.mState.g;
                    }
                    if (z2) {
                        i3 = 1;
                    } else {
                        childViewHolderInt.addFlags(4);
                        if (childViewHolderInt.isScrap()) {
                            recyclerView.removeDetachedView(childViewHolderInt.itemView, false);
                            childViewHolderInt.unScrap();
                        } else if (childViewHolderInt.wasReturnedFromScrap()) {
                            childViewHolderInt.clearReturnedFromScrapFlag();
                        }
                        l(childViewHolderInt);
                        childViewHolderInt = null;
                    }
                }
            }
            if (childViewHolderInt == null) {
                j2 = 3;
                iF = recyclerView.mAdapterHelper.f(i2, 0);
                if (iF >= 0 || iF >= recyclerView.mAdapter.getItemCount()) {
                    StringBuilder sbM2 = jl5.m(i2, iF, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                    sbM2.append(recyclerView.mState.b());
                    sbM2.append(recyclerView.exceptionLabel());
                    throw new IndexOutOfBoundsException(sbM2.toString());
                }
                int itemViewType2 = recyclerView.mAdapter.getItemViewType(iF);
                j3 = 4;
                if (recyclerView.mAdapter.hasStableIds()) {
                    long itemId2 = recyclerView.mAdapter.getItemId(iF);
                    int size5 = arrayList.size() - 1;
                    while (true) {
                        if (size5 < 0) {
                            i4 = i12;
                            j4 = 0;
                            int size6 = arrayList2.size() - 1;
                            while (true) {
                                if (size6 >= 0) {
                                    c0 c0Var4 = (c0) arrayList2.get(size6);
                                    if (c0Var4.getItemId() != itemId2 || c0Var4.isAttachedToTransitionOverlay()) {
                                        size6--;
                                    } else {
                                        if (itemViewType2 == c0Var4.getItemViewType()) {
                                            arrayList2.remove(size6);
                                            childViewHolderInt = c0Var4;
                                            break;
                                        }
                                        j(size6);
                                    }
                                }
                                childViewHolderInt = null;
                                break;
                            }
                        }
                        j4 = 0;
                        c0 c0Var5 = (c0) arrayList.get(size5);
                        if (c0Var5.getItemId() != itemId2 || c0Var5.wasReturnedFromScrap()) {
                            i4 = i12;
                        } else {
                            i4 = i12;
                            if (itemViewType2 == c0Var5.getItemViewType()) {
                                c0Var5.addFlags(32);
                                if (c0Var5.isRemoved() && !recyclerView.mState.g) {
                                    c0Var5.setFlags(2, 14);
                                }
                                childViewHolderInt = c0Var5;
                                break;
                            }
                            arrayList.remove(size5);
                            recyclerView.removeDetachedView(c0Var5.itemView, false);
                            c0 childViewHolderInt3 = RecyclerView.getChildViewHolderInt(c0Var5.itemView);
                            childViewHolderInt3.mScrapContainer = null;
                            childViewHolderInt3.mInChangeScrap = false;
                            childViewHolderInt3.clearReturnedFromScrapFlag();
                            l(childViewHolderInt3);
                        }
                        size5--;
                        i12 = i4;
                    }
                    if (childViewHolderInt != null) {
                        childViewHolderInt.mPosition = iF;
                        i3 = i4;
                    }
                } else {
                    i4 = 1;
                    j4 = 0;
                }
                if (childViewHolderInt == null) {
                    int i15 = RecyclerView.HORIZONTAL;
                    sp8 sp8Var = (sp8) d().a.get(itemViewType2);
                    if (sp8Var == null) {
                        c0Var = null;
                        break;
                    }
                    ArrayList arrayList5 = sp8Var.a;
                    if (!arrayList5.isEmpty()) {
                        int size7 = arrayList5.size() - 1;
                        while (true) {
                            if (size7 < 0) {
                                c0Var = null;
                                break;
                            }
                            if (!((c0) arrayList5.get(size7)).isAttachedToTransitionOverlay()) {
                                c0Var = (c0) arrayList5.remove(size7);
                                break;
                            }
                            size7--;
                        }
                    } else {
                        c0Var = null;
                        break;
                    }
                    if (c0Var != null) {
                        c0Var.resetInternal();
                        if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                            View view3 = c0Var.itemView;
                            if (view3 instanceof ViewGroup) {
                                f((ViewGroup) view3, false);
                            }
                        }
                    }
                    childViewHolderInt = c0Var;
                }
                if (childViewHolderInt == null) {
                    long nanoTime2 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        long j7 = this.g.b(itemViewType2).c;
                        if (j7 != j4 && j7 + nanoTime2 >= j) {
                            return null;
                        }
                    }
                    c0 c0VarCreateViewHolder = recyclerView.mAdapter.createViewHolder(recyclerView, itemViewType2);
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK && (recyclerViewFindNestedRecyclerView = RecyclerView.findNestedRecyclerView(c0VarCreateViewHolder.itemView)) != null) {
                        c0VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                    }
                    long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                    sp8 sp8VarB = this.g.b(itemViewType2);
                    long j8 = sp8VarB.c;
                    if (j8 != j4) {
                        nanoTime3 = (nanoTime3 / 4) + ((j8 / 4) * 3);
                    }
                    sp8VarB.c = nanoTime3;
                    childViewHolderInt = c0VarCreateViewHolder;
                }
            } else {
                i4 = 1;
                j2 = 3;
                j3 = 4;
                j4 = 0;
            }
            if (i3 != 0 && !recyclerView.mState.g && childViewHolderInt.hasAnyOfTheFlags(8192)) {
                childViewHolderInt.setFlags(0, 8192);
                if (recyclerView.mState.j) {
                    r.b(childViewHolderInt);
                    r rVar = recyclerView.mItemAnimator;
                    childViewHolderInt.getUnmodifiedPayloads();
                    rVar.getClass();
                    mp8 mp8Var = new mp8();
                    mp8Var.a(childViewHolderInt);
                    recyclerView.recordAnimationInfoIfBouncedHiddenView(childViewHolderInt, mp8Var);
                }
            }
            if (recyclerView.mState.g || !childViewHolderInt.isBound()) {
                if (childViewHolderInt.isBound() || childViewHolderInt.needsUpdate() || childViewHolderInt.isInvalid()) {
                    if (!RecyclerView.sDebugAssertionsEnabled && childViewHolderInt.isRemoved()) {
                        StringBuilder sb3 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                        sb3.append(childViewHolderInt);
                        j2b.h(yz0.g(recyclerView, sb3));
                        return null;
                    }
                    int iF3 = recyclerView.mAdapterHelper.f(i2, 0);
                    childViewHolderInt.mBindingAdapter = null;
                    childViewHolderInt.mOwnerRecyclerView = recyclerView;
                    itemViewType = childViewHolderInt.getItemViewType();
                    long nanoTime4 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j6 = this.g.b(itemViewType).d;
                        if (j6 != j4 || j6 + nanoTime4 < j) {
                        }
                    }
                    if (childViewHolderInt.isTmpDetached()) {
                        recyclerView.attachViewToParent(childViewHolderInt.itemView, recyclerView.getChildCount(), childViewHolderInt.itemView.getLayoutParams());
                        i5 = i4;
                    } else {
                        i5 = 0;
                    }
                    recyclerView.mAdapter.bindViewHolder(childViewHolderInt, iF3);
                    if (i5 != 0) {
                        recyclerView.detachViewFromParent(childViewHolderInt.itemView);
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    sp8 sp8VarB2 = this.g.b(childViewHolderInt.getItemViewType());
                    j5 = sp8VarB2.d;
                    if (j5 != j4) {
                        nanoTime = (nanoTime / j3) + ((j5 / j3) * j2);
                    }
                    sp8VarB2.d = nanoTime;
                    if (recyclerView.isAccessibilityEnabled()) {
                        view = childViewHolderInt.itemView;
                        WeakHashMap weakHashMap = d7b.a;
                        if (view.getImportantForAccessibility() == 0) {
                            i6 = i4;
                            view.setImportantForAccessibility(i6);
                        } else {
                            i6 = i4;
                        }
                        aq8Var = recyclerView.mAccessibilityDelegate;
                        if (aq8Var != null) {
                            r3VarK = aq8Var.k();
                            if (r3VarK instanceof zp8) {
                                zp8Var = (zp8) r3VarK;
                                r3VarC = d7b.c(view);
                                if (r3VarC != null && r3VarC != zp8Var) {
                                    zp8Var.e.put(view, r3VarC);
                                }
                            }
                            d7b.o(view, r3VarK);
                        }
                    } else {
                        i6 = i4;
                    }
                    if (recyclerView.mState.g) {
                        childViewHolderInt.mPreLayoutPosition = i2;
                    }
                    i7 = i6;
                }
                layoutParams = childViewHolderInt.itemView.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams2 = (RecyclerView.LayoutParams) recyclerView.generateDefaultLayoutParams();
                    childViewHolderInt.itemView.setLayoutParams(layoutParams2);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                } else {
                    layoutParams2 = (RecyclerView.LayoutParams) recyclerView.generateLayoutParams(layoutParams);
                    childViewHolderInt.itemView.setLayoutParams(layoutParams2);
                }
                layoutParams2.a = childViewHolderInt;
                if (i3 != 0 || i7 == 0) {
                    z = 0;
                } else {
                    z = i6;
                }
                layoutParams2.d = z;
                return childViewHolderInt;
            }
            childViewHolderInt.mPreLayoutPosition = i2;
            i7 = 0;
            i6 = i4;
            layoutParams = childViewHolderInt.itemView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams2 = (RecyclerView.LayoutParams) recyclerView.generateDefaultLayoutParams();
                childViewHolderInt.itemView.setLayoutParams(layoutParams2);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                layoutParams2 = (RecyclerView.LayoutParams) recyclerView.generateLayoutParams(layoutParams);
                childViewHolderInt.itemView.setLayoutParams(layoutParams2);
            } else {
                layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            }
            layoutParams2.a = childViewHolderInt;
            if (i3 != 0) {
                z = 0;
            } else {
                z = 0;
            }
            layoutParams2.d = z;
            return childViewHolderInt;
        }
        childViewHolderInt = null;
        i3 = 0;
        arrayList = this.a;
        arrayList2 = this.c;
        if (childViewHolderInt == null) {
            size = arrayList.size();
            i8 = 0;
            while (true) {
                if (i8 >= size) {
                    c0Var2 = (c0) arrayList.get(i8);
                    if (c0Var2.wasReturnedFromScrap()) {
                    }
                    i8++;
                } else {
                    arrayList3 = recyclerView.mChildHelper.c;
                    size2 = arrayList3.size();
                    i9 = 0;
                    while (true) {
                        if (i9 < size2) {
                            view2 = null;
                            break;
                        }
                        view2 = (View) arrayList3.get(i9);
                        childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view2);
                        if (childViewHolderInt2.getLayoutPosition() != i2) {
                        }
                        i9++;
                    }
                    if (view2 != null) {
                        size3 = arrayList2.size();
                        i10 = 0;
                        while (true) {
                            if (i10 < size3) {
                                childViewHolderInt = null;
                                break;
                            }
                            c0Var2 = (c0) arrayList2.get(i10);
                            if (c0Var2.isInvalid()) {
                            }
                            i10++;
                        }
                    } else {
                        childViewHolderInt = RecyclerView.getChildViewHolderInt(view2);
                        bVar = recyclerView.mChildHelper;
                        e61Var = bVar.b;
                        iIndexOfChild = ((RecyclerView) bVar.a.a).indexOfChild(view2);
                        if (iIndexOfChild >= 0) {
                            ho3.g(view2, "view is not a child, cannot hide ");
                            return null;
                        }
                        if (e61Var.p(iIndexOfChild)) {
                            j2b.n(view2, "trying to unhide a view that was not hidden");
                            return null;
                        }
                        e61Var.l(iIndexOfChild);
                        bVar.l(view2);
                        iJ = recyclerView.mChildHelper.j(view2);
                        if (iJ != -1) {
                            recyclerView.mChildHelper.c(iJ);
                            m(view2);
                            childViewHolderInt.addFlags(8224);
                            break;
                        }
                        StringBuilder sb4 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                        sb4.append(childViewHolderInt);
                        j2b.h(yz0.g(recyclerView, sb4));
                        return null;
                    }
                    if (childViewHolderInt != null) {
                        if (!childViewHolderInt.isRemoved()) {
                            i11 = childViewHolderInt.mPosition;
                            if (i11 >= 0) {
                            }
                            StringBuilder sb5 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb5.append(childViewHolderInt);
                            l2c.i(yz0.g(recyclerView, sb5));
                            return null;
                        }
                        if (!RecyclerView.sDebugAssertionsEnabled) {
                        }
                        z2 = recyclerView.mState.g;
                        if (z2) {
                            childViewHolderInt.addFlags(4);
                            if (childViewHolderInt.isScrap()) {
                                recyclerView.removeDetachedView(childViewHolderInt.itemView, false);
                                childViewHolderInt.unScrap();
                            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                                childViewHolderInt.clearReturnedFromScrapFlag();
                            }
                            l(childViewHolderInt);
                            childViewHolderInt = null;
                        } else {
                            i3 = 1;
                        }
                    }
                }
                childViewHolderInt = c0Var2;
                if (childViewHolderInt != null) {
                    if (!childViewHolderInt.isRemoved()) {
                        i11 = childViewHolderInt.mPosition;
                        if (i11 >= 0) {
                        }
                        StringBuilder sb6 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb6.append(childViewHolderInt);
                        l2c.i(yz0.g(recyclerView, sb6));
                        return null;
                    }
                    if (!RecyclerView.sDebugAssertionsEnabled) {
                    }
                    z2 = recyclerView.mState.g;
                    if (z2) {
                        childViewHolderInt.addFlags(4);
                        if (childViewHolderInt.isScrap()) {
                            recyclerView.removeDetachedView(childViewHolderInt.itemView, false);
                            childViewHolderInt.unScrap();
                        } else if (childViewHolderInt.wasReturnedFromScrap()) {
                            childViewHolderInt.clearReturnedFromScrapFlag();
                        }
                        l(childViewHolderInt);
                        childViewHolderInt = null;
                    } else {
                        i3 = 1;
                    }
                }
            }
        }
        if (childViewHolderInt == null) {
            j2 = 3;
            iF = recyclerView.mAdapterHelper.f(i2, 0);
            if (iF >= 0) {
            }
            StringBuilder sbM3 = jl5.m(i2, iF, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
            sbM3.append(recyclerView.mState.b());
            sbM3.append(recyclerView.exceptionLabel());
            throw new IndexOutOfBoundsException(sbM3.toString());
        }
        i4 = 1;
        j2 = 3;
        j3 = 4;
        j4 = 0;
        if (i3 != 0) {
            childViewHolderInt.setFlags(0, 8192);
            if (recyclerView.mState.j) {
                r.b(childViewHolderInt);
                r rVar2 = recyclerView.mItemAnimator;
                childViewHolderInt.getUnmodifiedPayloads();
                rVar2.getClass();
                mp8 mp8Var2 = new mp8();
                mp8Var2.a(childViewHolderInt);
                recyclerView.recordAnimationInfoIfBouncedHiddenView(childViewHolderInt, mp8Var2);
            }
        }
        if (recyclerView.mState.g) {
            if (childViewHolderInt.isBound()) {
                if (!RecyclerView.sDebugAssertionsEnabled) {
                }
                int iF4 = recyclerView.mAdapterHelper.f(i2, 0);
                childViewHolderInt.mBindingAdapter = null;
                childViewHolderInt.mOwnerRecyclerView = recyclerView;
                itemViewType = childViewHolderInt.getItemViewType();
                long nanoTime5 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j6 = this.g.b(itemViewType).d;
                    if (j6 != j4) {
                    }
                }
                if (childViewHolderInt.isTmpDetached()) {
                    recyclerView.attachViewToParent(childViewHolderInt.itemView, recyclerView.getChildCount(), childViewHolderInt.itemView.getLayoutParams());
                    i5 = i4;
                } else {
                    i5 = 0;
                }
                recyclerView.mAdapter.bindViewHolder(childViewHolderInt, iF4);
                if (i5 != 0) {
                    recyclerView.detachViewFromParent(childViewHolderInt.itemView);
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime5;
                sp8 sp8VarB3 = this.g.b(childViewHolderInt.getItemViewType());
                j5 = sp8VarB3.d;
                if (j5 != j4) {
                    nanoTime = (nanoTime / j3) + ((j5 / j3) * j2);
                }
                sp8VarB3.d = nanoTime;
                if (recyclerView.isAccessibilityEnabled()) {
                    view = childViewHolderInt.itemView;
                    WeakHashMap weakHashMap2 = d7b.a;
                    if (view.getImportantForAccessibility() == 0) {
                        i6 = i4;
                        view.setImportantForAccessibility(i6);
                    } else {
                        i6 = i4;
                    }
                    aq8Var = recyclerView.mAccessibilityDelegate;
                    if (aq8Var != null) {
                        r3VarK = aq8Var.k();
                        if (r3VarK instanceof zp8) {
                            zp8Var = (zp8) r3VarK;
                            r3VarC = d7b.c(view);
                            if (r3VarC != null) {
                                zp8Var.e.put(view, r3VarC);
                            }
                        }
                        d7b.o(view, r3VarK);
                    }
                } else {
                    i6 = i4;
                }
                if (recyclerView.mState.g) {
                    childViewHolderInt.mPreLayoutPosition = i2;
                }
                i7 = i6;
            } else {
                if (!RecyclerView.sDebugAssertionsEnabled) {
                }
                int iF5 = recyclerView.mAdapterHelper.f(i2, 0);
                childViewHolderInt.mBindingAdapter = null;
                childViewHolderInt.mOwnerRecyclerView = recyclerView;
                itemViewType = childViewHolderInt.getItemViewType();
                long nanoTime6 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j6 = this.g.b(itemViewType).d;
                    if (j6 != j4) {
                    }
                }
                if (childViewHolderInt.isTmpDetached()) {
                    recyclerView.attachViewToParent(childViewHolderInt.itemView, recyclerView.getChildCount(), childViewHolderInt.itemView.getLayoutParams());
                    i5 = i4;
                } else {
                    i5 = 0;
                }
                recyclerView.mAdapter.bindViewHolder(childViewHolderInt, iF5);
                if (i5 != 0) {
                    recyclerView.detachViewFromParent(childViewHolderInt.itemView);
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime6;
                sp8 sp8VarB4 = this.g.b(childViewHolderInt.getItemViewType());
                j5 = sp8VarB4.d;
                if (j5 != j4) {
                    nanoTime = (nanoTime / j3) + ((j5 / j3) * j2);
                }
                sp8VarB4.d = nanoTime;
                if (recyclerView.isAccessibilityEnabled()) {
                    view = childViewHolderInt.itemView;
                    WeakHashMap weakHashMap3 = d7b.a;
                    if (view.getImportantForAccessibility() == 0) {
                        i6 = i4;
                        view.setImportantForAccessibility(i6);
                    } else {
                        i6 = i4;
                    }
                    aq8Var = recyclerView.mAccessibilityDelegate;
                    if (aq8Var != null) {
                        r3VarK = aq8Var.k();
                        if (r3VarK instanceof zp8) {
                            zp8Var = (zp8) r3VarK;
                            r3VarC = d7b.c(view);
                            if (r3VarC != null) {
                                zp8Var.e.put(view, r3VarC);
                            }
                        }
                        d7b.o(view, r3VarK);
                    }
                } else {
                    i6 = i4;
                }
                if (recyclerView.mState.g) {
                    childViewHolderInt.mPreLayoutPosition = i2;
                }
                i7 = i6;
            }
        } else if (childViewHolderInt.isBound()) {
            if (!RecyclerView.sDebugAssertionsEnabled) {
            }
            int iF6 = recyclerView.mAdapterHelper.f(i2, 0);
            childViewHolderInt.mBindingAdapter = null;
            childViewHolderInt.mOwnerRecyclerView = recyclerView;
            itemViewType = childViewHolderInt.getItemViewType();
            long nanoTime7 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j6 = this.g.b(itemViewType).d;
                if (j6 != j4) {
                }
            }
            if (childViewHolderInt.isTmpDetached()) {
                recyclerView.attachViewToParent(childViewHolderInt.itemView, recyclerView.getChildCount(), childViewHolderInt.itemView.getLayoutParams());
                i5 = i4;
            } else {
                i5 = 0;
            }
            recyclerView.mAdapter.bindViewHolder(childViewHolderInt, iF6);
            if (i5 != 0) {
                recyclerView.detachViewFromParent(childViewHolderInt.itemView);
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime7;
            sp8 sp8VarB5 = this.g.b(childViewHolderInt.getItemViewType());
            j5 = sp8VarB5.d;
            if (j5 != j4) {
                nanoTime = (nanoTime / j3) + ((j5 / j3) * j2);
            }
            sp8VarB5.d = nanoTime;
            if (recyclerView.isAccessibilityEnabled()) {
                view = childViewHolderInt.itemView;
                WeakHashMap weakHashMap4 = d7b.a;
                if (view.getImportantForAccessibility() == 0) {
                    i6 = i4;
                    view.setImportantForAccessibility(i6);
                } else {
                    i6 = i4;
                }
                aq8Var = recyclerView.mAccessibilityDelegate;
                if (aq8Var != null) {
                    r3VarK = aq8Var.k();
                    if (r3VarK instanceof zp8) {
                        zp8Var = (zp8) r3VarK;
                        r3VarC = d7b.c(view);
                        if (r3VarC != null) {
                            zp8Var.e.put(view, r3VarC);
                        }
                    }
                    d7b.o(view, r3VarK);
                }
            } else {
                i6 = i4;
            }
            if (recyclerView.mState.g) {
                childViewHolderInt.mPreLayoutPosition = i2;
            }
            i7 = i6;
        } else {
            if (!RecyclerView.sDebugAssertionsEnabled) {
            }
            int iF7 = recyclerView.mAdapterHelper.f(i2, 0);
            childViewHolderInt.mBindingAdapter = null;
            childViewHolderInt.mOwnerRecyclerView = recyclerView;
            itemViewType = childViewHolderInt.getItemViewType();
            long nanoTime8 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j6 = this.g.b(itemViewType).d;
                if (j6 != j4) {
                }
            }
            if (childViewHolderInt.isTmpDetached()) {
                recyclerView.attachViewToParent(childViewHolderInt.itemView, recyclerView.getChildCount(), childViewHolderInt.itemView.getLayoutParams());
                i5 = i4;
            } else {
                i5 = 0;
            }
            recyclerView.mAdapter.bindViewHolder(childViewHolderInt, iF7);
            if (i5 != 0) {
                recyclerView.detachViewFromParent(childViewHolderInt.itemView);
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime8;
            sp8 sp8VarB6 = this.g.b(childViewHolderInt.getItemViewType());
            j5 = sp8VarB6.d;
            if (j5 != j4) {
                nanoTime = (nanoTime / j3) + ((j5 / j3) * j2);
            }
            sp8VarB6.d = nanoTime;
            if (recyclerView.isAccessibilityEnabled()) {
                view = childViewHolderInt.itemView;
                WeakHashMap weakHashMap5 = d7b.a;
                if (view.getImportantForAccessibility() == 0) {
                    i6 = i4;
                    view.setImportantForAccessibility(i6);
                } else {
                    i6 = i4;
                }
                aq8Var = recyclerView.mAccessibilityDelegate;
                if (aq8Var != null) {
                    r3VarK = aq8Var.k();
                    if (r3VarK instanceof zp8) {
                        zp8Var = (zp8) r3VarK;
                        r3VarC = d7b.c(view);
                        if (r3VarC != null) {
                            zp8Var.e.put(view, r3VarC);
                        }
                    }
                    d7b.o(view, r3VarK);
                }
            } else {
                i6 = i4;
            }
            if (recyclerView.mState.g) {
                childViewHolderInt.mPreLayoutPosition = i2;
            }
            i7 = i6;
        }
        layoutParams = childViewHolderInt.itemView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams2 = (RecyclerView.LayoutParams) recyclerView.generateDefaultLayoutParams();
            childViewHolderInt.itemView.setLayoutParams(layoutParams2);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            layoutParams2 = (RecyclerView.LayoutParams) recyclerView.generateLayoutParams(layoutParams);
            childViewHolderInt.itemView.setLayoutParams(layoutParams2);
        } else {
            layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        }
        layoutParams2.a = childViewHolderInt;
        if (i3 != 0) {
            z = 0;
        } else {
            z = 0;
        }
        layoutParams2.d = z;
        return childViewHolderInt;
    }

    public final void o(c0 c0Var) {
        if (c0Var.mInChangeScrap) {
            this.b.remove(c0Var);
        } else {
            this.a.remove(c0Var);
        }
        c0Var.mScrapContainer = null;
        c0Var.mInChangeScrap = false;
        c0Var.clearReturnedFromScrapFlag();
    }

    public final void p() {
        v vVar = this.f260h.mLayout;
        this.f = this.e + (vVar != null ? vVar.mPrefetchMaxCountObserved : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            j(size);
        }
    }
}
