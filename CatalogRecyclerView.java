package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/CatalogRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "enable", "", "setScrollUpEnabled", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CatalogRecyclerView extends RecyclerView {
    public boolean a;
    public int b;
    public int c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatalogRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = true;
        this.c = -1;
        this.d = true;
        setLayoutManager(new GridLayoutManager(context) { // from class: com.newleaf.app.android.victor.player.view.CatalogRecyclerView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
            public final boolean canScrollVertically() {
                return this.d;
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        int actionIndex = motionEvent != null ? motionEvent.getActionIndex() : 0;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.c = motionEvent.getPointerId(0);
            this.b = (int) (motionEvent.getY() + 0.5f);
        } else if (numValueOf != null && numValueOf.intValue() == 5) {
            this.c = motionEvent.getPointerId(actionIndex);
            this.b = (int) (motionEvent.getY() + 0.5f);
        } else if (numValueOf != null && numValueOf.intValue() == 2 && (iFindPointerIndex = motionEvent.findPointerIndex(this.c)) >= 0) {
            int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (y <= this.b) {
                boolean z = this.a;
                this.d = z;
                if (!z) {
                    return true;
                }
            } else {
                this.d = true;
            }
            this.b = y;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setScrollUpEnabled(boolean enable) {
        this.a = enable;
        this.d = enable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CatalogRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
