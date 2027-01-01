package com.newleaf.app.android.victor.base.multitype;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.c0;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0003\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/BaseRecyclerViewRootViewHolder;", "Landroidx/recyclerview/widget/c0;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "id", "(I)Landroid/view/View;", "Landroid/util/SparseArray;", "viewCache", "Landroid/util/SparseArray;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseRecyclerViewRootViewHolder extends c0 {

    @NotNull
    private final SparseArray<View> viewCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecyclerViewRootViewHolder(@NotNull View view) {
        super(view);
        view.getClass();
        this.viewCache = new SparseArray<>();
    }

    @NotNull
    public final <T extends View> T view(int id) {
        T t = (T) this.viewCache.get(id);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.itemView.findViewById(id);
        this.viewCache.put(id, t2);
        t2.getClass();
        return t2;
    }
}
