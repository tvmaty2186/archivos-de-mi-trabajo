package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.applovin.impl.j5;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import defpackage.ip8;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MaxRecyclerAdapter extends q implements MaxAdPlacer.Listener {
    private final MaxAdPlacer a;
    private final q b;
    private final b c;
    private RecyclerView d;
    private j5 e;
    private MaxAdPlacer.Listener f;
    private int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AdPositionBehavior f710h;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum AdPositionBehavior {
        DYNAMIC_EXCEPT_ON_APPEND,
        DYNAMIC,
        FIXED
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class MaxAdRecyclerViewHolder extends c0 {
        private final ViewGroup a;

        public MaxAdRecyclerViewHolder(View view) {
            super(view);
            this.a = (ViewGroup) view.findViewById(R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements j5.a {
        public a() {
        }

        @Override // com.applovin.impl.j5.a
        public void a(int i2, int i3) {
            MaxRecyclerAdapter.this.a.updateFillablePositions(i2, Math.min(MaxRecyclerAdapter.this.g + i3, MaxRecyclerAdapter.this.getItemCount() - 1));
        }
    }

    public MaxRecyclerAdapter(MaxAdPlacerSettings maxAdPlacerSettings, q qVar, Activity activity) {
        b bVar = new b(this, null);
        this.c = bVar;
        this.g = 8;
        this.f710h = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;
        MaxAdPlacer maxAdPlacer = new MaxAdPlacer(maxAdPlacerSettings, activity);
        this.a = maxAdPlacer;
        maxAdPlacer.setListener(this);
        super.setHasStableIds(qVar.hasStableIds());
        this.b = qVar;
        qVar.registerAdapterDataObserver(bVar);
    }

    public void destroy() {
        try {
            this.b.unregisterAdapterDataObserver(this.c);
        } catch (Exception unused) {
        }
        this.a.destroy();
        j5 j5Var = this.e;
        if (j5Var != null) {
            j5Var.a();
        }
    }

    public MaxAdPlacer getAdPlacer() {
        return this.a;
    }

    public int getAdjustedPosition(int i2) {
        return this.a.getAdjustedPosition(i2);
    }

    @Override // androidx.recyclerview.widget.q
    public int getItemCount() {
        return this.a.getAdjustedCount(this.b.getItemCount());
    }

    @Override // androidx.recyclerview.widget.q
    public long getItemId(int i2) {
        if (this.b.hasStableIds()) {
            return this.a.isFilledPosition(i2) ? this.a.getAdItemId(i2) : this.b.getItemId(this.a.getOriginalPosition(i2));
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.q
    public int getItemViewType(int i2) {
        if (this.a.isAdPosition(i2)) {
            return -42;
        }
        return this.b.getItemViewType(this.a.getOriginalPosition(i2));
    }

    public int getOriginalPosition(int i2) {
        return this.a.getOriginalPosition(i2);
    }

    public void loadAds() {
        this.a.loadAds();
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdClicked(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdLoaded(int i2) {
        notifyItemChanged(i2);
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdLoaded(i2);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRemoved(int i2) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdRemoved(i2);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRevenuePaid(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.d = recyclerView;
        j5 j5Var = new j5(recyclerView);
        this.e = j5Var;
        j5Var.a(new a());
    }

    @Override // androidx.recyclerview.widget.q
    public void onBindViewHolder(@NonNull c0 c0Var, int i2) {
        this.e.a(c0Var.itemView, i2);
        if (!this.a.isAdPosition(i2)) {
            this.b.onBindViewHolder(c0Var, this.a.getOriginalPosition(i2));
            return;
        }
        AppLovinSdkUtils.Size adSize = this.a.getAdSize(i2);
        ViewGroup containerView = ((MaxAdRecyclerViewHolder) c0Var).getContainerView();
        ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
        if (adSize == AppLovinSdkUtils.Size.ZERO) {
            layoutParams.width = -2;
            layoutParams.height = -2;
            containerView.setLayoutParams(layoutParams);
        } else {
            layoutParams.width = adSize.getWidth() < 0 ? adSize.getWidth() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getWidth());
            layoutParams.height = adSize.getHeight() < 0 ? adSize.getHeight() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getHeight());
            containerView.setLayoutParams(layoutParams);
            this.a.renderAd(i2, containerView);
        }
    }

    @Override // androidx.recyclerview.widget.q
    @NonNull
    public c0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        if (i2 != -42) {
            return this.b.onCreateViewHolder(viewGroup, i2);
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.max_native_ad_recycler_view_item, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        v layoutManager = this.d.getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
        }
        viewInflate.setLayoutParams(layoutParams);
        return new MaxAdRecyclerViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.q
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.d = null;
        j5 j5Var = this.e;
        if (j5Var != null) {
            j5Var.a();
            this.e = null;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public boolean onFailedToRecycleView(@NonNull c0 c0Var) {
        return c0Var instanceof MaxAdRecyclerViewHolder ? super.onFailedToRecycleView(c0Var) : this.b.onFailedToRecycleView(c0Var);
    }

    @Override // androidx.recyclerview.widget.q
    public void onViewAttachedToWindow(@NonNull c0 c0Var) {
        if (c0Var instanceof MaxAdRecyclerViewHolder) {
            super.onViewAttachedToWindow(c0Var);
        } else {
            this.b.onViewAttachedToWindow(c0Var);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public void onViewDetachedFromWindow(@NonNull c0 c0Var) {
        if (c0Var instanceof MaxAdRecyclerViewHolder) {
            super.onViewDetachedFromWindow(c0Var);
        } else {
            this.b.onViewDetachedFromWindow(c0Var);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public void onViewRecycled(@NonNull c0 c0Var) {
        j5 j5Var = this.e;
        if (j5Var != null) {
            j5Var.b(c0Var.itemView);
        }
        if (!(c0Var instanceof MaxAdRecyclerViewHolder)) {
            this.b.onViewRecycled(c0Var);
            return;
        }
        if (this.a.isFilledPosition(c0Var.getBindingAdapterPosition())) {
            ((MaxAdRecyclerViewHolder) c0Var).getContainerView().removeAllViews();
        }
        super.onViewRecycled(c0Var);
    }

    public void setAdPositionBehavior(AdPositionBehavior adPositionBehavior) {
        this.f710h = adPositionBehavior;
    }

    @Override // androidx.recyclerview.widget.q
    public void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        this.b.unregisterAdapterDataObserver(this.c);
        this.b.setHasStableIds(z);
        this.b.registerAdapterDataObserver(this.c);
    }

    public void setListener(MaxAdPlacer.Listener listener) {
        this.f = listener;
    }

    public void setLookAhead(int i2) {
        this.g = i2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b extends ip8 {
        private b() {
        }

        @Override // defpackage.ip8
        public void onChanged() {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // defpackage.ip8
        public void onItemRangeChanged(int i2, int i3) {
            int adjustedPosition = MaxRecyclerAdapter.this.a.getAdjustedPosition(i2);
            MaxRecyclerAdapter.this.notifyItemRangeChanged(adjustedPosition, (MaxRecyclerAdapter.this.a.getAdjustedPosition((i2 + i3) - 1) - adjustedPosition) + 1);
        }

        @Override // defpackage.ip8
        public void onItemRangeInserted(int i2, int i3) {
            int i4 = 0;
            boolean z = i2 + i3 >= MaxRecyclerAdapter.this.b.getItemCount();
            if (MaxRecyclerAdapter.this.f710h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f710h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.a.getAdjustedPosition(i2);
            while (true) {
                MaxRecyclerAdapter maxRecyclerAdapter = MaxRecyclerAdapter.this;
                if (i4 >= i3) {
                    maxRecyclerAdapter.notifyItemRangeInserted(adjustedPosition, i3);
                    return;
                } else {
                    maxRecyclerAdapter.a.insertItem(adjustedPosition);
                    i4++;
                }
            }
        }

        @Override // defpackage.ip8
        public void onItemRangeMoved(int i2, int i3, int i4) {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // defpackage.ip8
        public void onItemRangeRemoved(int i2, int i3) {
            MaxRecyclerAdapter maxRecyclerAdapter;
            int itemCount = MaxRecyclerAdapter.this.b.getItemCount();
            int i4 = 0;
            boolean z = i2 + i3 >= itemCount;
            if (MaxRecyclerAdapter.this.f710h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f710h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.a.getAdjustedPosition(i2);
            int adjustedCount = MaxRecyclerAdapter.this.a.getAdjustedCount(itemCount + i3);
            while (true) {
                maxRecyclerAdapter = MaxRecyclerAdapter.this;
                if (i4 >= i3) {
                    break;
                }
                maxRecyclerAdapter.a.removeItem(adjustedPosition);
                i4++;
            }
            int adjustedCount2 = maxRecyclerAdapter.a.getAdjustedCount(itemCount);
            int size = adjustedCount - adjustedCount2;
            Collection<Integer> collectionClearTrailingAds = MaxRecyclerAdapter.this.a.clearTrailingAds(adjustedCount2 - 1);
            if (!collectionClearTrailingAds.isEmpty()) {
                size += collectionClearTrailingAds.size();
            }
            MaxRecyclerAdapter.this.notifyItemRangeRemoved(adjustedPosition - (size - i3), size);
        }

        public /* synthetic */ b(MaxRecyclerAdapter maxRecyclerAdapter, a aVar) {
            this();
        }
    }
}
