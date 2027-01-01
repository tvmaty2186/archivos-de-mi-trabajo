package defpackage;

import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q0a extends ObservableListMultiTypeAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3924i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0a(List list, int i2) {
        super(list);
        this.f3924i = i2;
        switch (i2) {
            case 1:
                super(list);
                break;
            default:
                list.getClass();
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public final int getItemCount() {
        switch (this.f3924i) {
        }
        return Integer.MAX_VALUE;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter, com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public final long getItemId(int i2) {
        switch (this.f3924i) {
            case 0:
                break;
        }
        return super.getItemId(i2 % getItems().size());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public final int getItemViewType(int i2) {
        switch (this.f3924i) {
            case 0:
                break;
        }
        return super.getItemViewType(i2 % getItems().size());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2, List list) {
        int i3 = this.f3924i;
        c0Var.getClass();
        list.getClass();
        switch (i3) {
            case 0:
                super.onBindViewHolder(c0Var, i2 % getItems().size(), list);
                break;
            default:
                super.onBindViewHolder(c0Var, i2 % getItems().size(), list);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        int i3 = this.f3924i;
        c0Var.getClass();
        switch (i3) {
            case 0:
                super.onBindViewHolder(c0Var, i2 % getItems().size());
                break;
            default:
                super.onBindViewHolder(c0Var, i2 % getItems().size());
                break;
        }
    }
}
