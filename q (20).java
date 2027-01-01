package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.d7b;
import defpackage.gp8;
import defpackage.hga;
import defpackage.hp8;
import defpackage.ip8;
import defpackage.j2b;
import defpackage.kd4;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q {
    private final hp8 mObservable = new hp8();
    private boolean mHasStableIds = false;
    private RecyclerView$Adapter$StateRestorationPolicy mStateRestorationPolicy = RecyclerView$Adapter$StateRestorationPolicy.ALLOW;

    public final void bindViewHolder(@NonNull c0 c0Var, int i2) {
        boolean z = c0Var.mBindingAdapter == null;
        if (z) {
            c0Var.mPosition = i2;
            if (hasStableIds()) {
                c0Var.mItemId = getItemId(i2);
            }
            c0Var.setFlags(1, 519);
            int i3 = hga.a;
            Trace.beginSection("RV OnBindView");
        }
        c0Var.mBindingAdapter = this;
        if (RecyclerView.sDebugAssertionsEnabled) {
            if (c0Var.itemView.getParent() == null) {
                View view = c0Var.itemView;
                WeakHashMap weakHashMap = d7b.a;
                if (view.isAttachedToWindow() != c0Var.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + c0Var.isTmpDetached() + ", attached to window: " + c0Var.itemView.isAttachedToWindow() + ", holder: " + c0Var);
                }
            }
            if (c0Var.itemView.getParent() == null) {
                View view2 = c0Var.itemView;
                WeakHashMap weakHashMap2 = d7b.a;
                if (view2.isAttachedToWindow()) {
                    kd4.n(c0Var, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                    return;
                }
            }
        }
        onBindViewHolder(c0Var, i2, c0Var.getUnmodifiedPayloads());
        if (z) {
            c0Var.clearPayload();
            ViewGroup.LayoutParams layoutParams = c0Var.itemView.getLayoutParams();
            if (layoutParams instanceof RecyclerView.LayoutParams) {
                ((RecyclerView.LayoutParams) layoutParams).c = true;
            }
            int i4 = hga.a;
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int i2 = gp8.a[this.mStateRestorationPolicy.ordinal()];
        if (i2 != 1) {
            return i2 != 2 || getItemCount() > 0;
        }
        return false;
    }

    @NonNull
    public final c0 createViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        try {
            int i3 = hga.a;
            Trace.beginSection("RV CreateView");
            c0 c0VarOnCreateViewHolder = onCreateViewHolder(viewGroup, i2);
            if (c0VarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            c0VarOnCreateViewHolder.mItemViewType = i2;
            Trace.endSection();
            return c0VarOnCreateViewHolder;
        } catch (Throwable th) {
            int i4 = hga.a;
            Trace.endSection();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(@NonNull q qVar, @NonNull c0 c0Var, int i2) {
        if (qVar == this) {
            return i2;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i2) {
        return -1L;
    }

    public int getItemViewType(int i2) {
        return 0;
    }

    @NonNull
    public final RecyclerView$Adapter$StateRestorationPolicy getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i2) {
        this.mObservable.d(i2, 1, null);
    }

    public final void notifyItemInserted(int i2) {
        this.mObservable.e(i2, 1);
    }

    public final void notifyItemMoved(int i2, int i3) {
        this.mObservable.c(i2, i3);
    }

    public final void notifyItemRangeChanged(int i2, int i3) {
        this.mObservable.d(i2, i3, null);
    }

    public final void notifyItemRangeInserted(int i2, int i3) {
        this.mObservable.e(i2, i3);
    }

    public final void notifyItemRangeRemoved(int i2, int i3) {
        this.mObservable.f(i2, i3);
    }

    public final void notifyItemRemoved(int i2) {
        this.mObservable.f(i2, 1);
    }

    public abstract void onBindViewHolder(c0 c0Var, int i2);

    public void onBindViewHolder(@NonNull c0 c0Var, int i2, @NonNull List<Object> list) {
        onBindViewHolder(c0Var, i2);
    }

    public abstract c0 onCreateViewHolder(ViewGroup viewGroup, int i2);

    public boolean onFailedToRecycleView(@NonNull c0 c0Var) {
        return false;
    }

    public void registerAdapterDataObserver(@NonNull ip8 ip8Var) {
        this.mObservable.registerObserver(ip8Var);
    }

    public void setHasStableIds(boolean z) {
        if (hasObservers()) {
            j2b.h("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.mHasStableIds = z;
        }
    }

    public void setStateRestorationPolicy(@NonNull RecyclerView$Adapter$StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy) {
        this.mStateRestorationPolicy = recyclerView$Adapter$StateRestorationPolicy;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(@NonNull ip8 ip8Var) {
        this.mObservable.unregisterObserver(ip8Var);
    }

    public final void notifyItemRangeChanged(int i2, int i3, @Nullable Object obj) {
        this.mObservable.d(i2, i3, obj);
    }

    public final void notifyItemChanged(int i2, @Nullable Object obj) {
        this.mObservable.d(i2, 1, obj);
    }

    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
    }

    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
    }

    public void onViewAttachedToWindow(@NonNull c0 c0Var) {
    }

    public void onViewDetachedFromWindow(@NonNull c0 c0Var) {
    }

    public void onViewRecycled(@NonNull c0 c0Var) {
    }
}
