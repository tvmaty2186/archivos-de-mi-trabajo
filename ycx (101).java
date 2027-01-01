package com.bytedance.sdk.openadsdk.core.ry.zb.lt;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.bytedance.adsdk.ugeno.lud;
import com.bytedance.adsdk.ugeno.zb.sya;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends FrameLayout {
    private lud dj;
    private final C0111ycx sya;
    private final RecyclerView ycx;
    private final List<sya> zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb extends c0 {
        private final ViewGroup ycx;

        public zb(@NonNull View view) {
            super(view);
            this.ycx = (ViewGroup) view;
        }

        public void ycx(sya syaVar) {
            View viewEa = syaVar.ea();
            ViewParent parent = viewEa.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewEa);
            }
            this.ycx.removeAllViews();
            this.ycx.addView(viewEa, new com.bytedance.adsdk.ugeno.yoga.zb.sya.ycx(syaVar.ifb(), syaVar.yzp()));
        }
    }

    public ycx(@NonNull Context context) {
        super(context);
        this.zb = new CopyOnWriteArrayList();
        C0111ycx c0111ycx = new C0111ycx();
        this.sya = c0111ycx;
        RecyclerView recyclerView = new RecyclerView(context);
        this.ycx = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(c0111ycx);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lud ludVar = this.dj;
        if (ludVar != null) {
            ludVar.ul();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lud ludVar = this.dj;
        if (ludVar != null) {
            ludVar.fby();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        lud ludVar = this.dj;
        if (ludVar != null) {
            ludVar.lt();
        }
        super.onLayout(z, i2, i3, i4, i5);
        lud ludVar2 = this.dj;
        if (ludVar2 != null) {
            ludVar2.ycx(i2, i3, i4, i5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        lud ludVar = this.dj;
        if (ludVar != null) {
            int[] iArrYcx = ludVar.ycx(i2, i3);
            super.onMeasure(iArrYcx[0], iArrYcx[1]);
        } else {
            super.onMeasure(i2, i3);
        }
        lud ludVar2 = this.dj;
        if (ludVar2 != null) {
            ludVar2.lud();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        lud ludVar = this.dj;
        if (ludVar != null) {
            ludVar.zb(i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        lud ludVar = this.dj;
        if (ludVar != null) {
            ludVar.ycx(z);
        }
    }

    public void setOrientation(int i2) {
        RecyclerView recyclerView = this.ycx;
        if (i2 == 1) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.ry.zb.lt.zb zbVar) {
        ViewGroup.LayoutParams layoutParams = this.ycx.getLayoutParams();
        layoutParams.width = zbVar.ifb();
        layoutParams.height = zbVar.yzp();
        this.ycx.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ry.zb.lt.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0111ycx extends q {
        private C0111ycx() {
        }

        @Override // androidx.recyclerview.widget.q
        public int getItemCount() {
            return ycx.this.zb.size();
        }

        @Override // androidx.recyclerview.widget.q
        @NonNull
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public zb onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
            com.bytedance.adsdk.ugeno.yoga.zb.sya syaVar = new com.bytedance.adsdk.ugeno.yoga.zb.sya(viewGroup.getContext());
            sya syaVar2 = (sya) ycx.this.zb.get(i2);
            syaVar.setLayoutParams(new ViewGroup.LayoutParams(syaVar2.ifb(), syaVar2.yzp()));
            return new zb(syaVar);
        }

        @Override // androidx.recyclerview.widget.q
        public int getItemViewType(int i2) {
            return i2;
        }

        @Override // androidx.recyclerview.widget.q
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull zb zbVar, int i2) {
            zbVar.ycx((sya) ycx.this.zb.get(i2));
        }
    }

    public void ycx(sya<View> syaVar) {
        if (syaVar == null) {
            return;
        }
        this.zb.add(syaVar);
        C0111ycx c0111ycx = this.sya;
        if (c0111ycx != null) {
            c0111ycx.notifyDataSetChanged();
        }
    }

    public void ycx(lud ludVar) {
        this.dj = ludVar;
    }
}
