package com.github.rubensousa.gravitysnaphelper;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.le8;
import defpackage.rb4;
import defpackage.sb4;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class GravitySnapRecyclerView extends OrientationAwareRecyclerView {
    public final sb4 d;
    public final boolean e;

    public GravitySnapRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.e = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, le8.a, i2, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(1, 0);
        if (i3 == 0) {
            this.d = new sb4(8388611);
        } else if (i3 == 1) {
            this.d = new sb4(48);
        } else if (i3 == 2) {
            this.d = new sb4(8388613);
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    this.d = new sb4(17);
                }
                zg0.p("Invalid gravity value. Use START | END | BOTTOM | TOP | CENTER constants");
                throw null;
            }
            this.d = new sb4(80);
        }
        this.d.f = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.d.e = typedArrayObtainStyledAttributes.getBoolean(2, false);
        sb4 sb4Var = this.d;
        float f = typedArrayObtainStyledAttributes.getFloat(3, -1.0f);
        sb4Var.f4113h = -1;
        sb4Var.f4114i = f;
        this.d.g = typedArrayObtainStyledAttributes.getFloat(4, 100.0f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, true);
        sb4 sb4Var2 = this.d;
        if (z) {
            sb4Var2.attachToRecyclerView(this);
        } else {
            sb4Var2.attachToRecyclerView(null);
        }
        this.e = z;
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getCurrentSnappedPosition() {
        View viewB;
        sb4 sb4Var = this.d;
        RecyclerView recyclerView = sb4Var.l;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewB = sb4Var.b(sb4Var.l.getLayoutManager(), true)) == null) {
            return -1;
        }
        return sb4Var.l.getChildAdapterPosition(viewB);
    }

    @NonNull
    public sb4 getSnapHelper() {
        return this.d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void scrollToPosition(int i2) {
        if (this.e) {
            sb4 sb4Var = this.d;
            boolean zH = false;
            if (i2 == -1) {
                sb4Var.getClass();
            } else {
                zH = sb4Var.h(i2, false);
            }
            if (zH) {
                return;
            }
        }
        super.scrollToPosition(i2);
    }

    public void setSnapListener(@Nullable rb4 rb4Var) {
        this.d.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void smoothScrollToPosition(int i2) {
        boolean zH;
        if (this.e) {
            sb4 sb4Var = this.d;
            if (i2 == -1) {
                sb4Var.getClass();
                zH = false;
            } else {
                zH = sb4Var.h(i2, true);
            }
            if (zH) {
                return;
            }
        }
        super.smoothScrollToPosition(i2);
    }

    public GravitySnapRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
