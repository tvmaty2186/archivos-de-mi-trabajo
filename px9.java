package defpackage;

import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.profile.store.StoreValentine;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class px9 extends QuickMultiTypeViewHolder {
    public static void a(QuickMultiTypeViewHolder.Holder holder, StoreValentine storeValentine) {
        holder.getClass();
        storeValentine.getClass();
        if (holder.getDataBinding() instanceof ke5) {
            w7b dataBinding = holder.getDataBinding();
            ke5 ke5Var = dataBinding instanceof ke5 ? (ke5) dataBinding : null;
            if (ke5Var != null) {
                TextView textView = ke5Var.q;
                String activityName = storeValentine.getActivityName();
                if (activityName == null) {
                    activityName = "";
                }
                textView.setText(activityName);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder.Holder) c0Var, (StoreValentine) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, Object obj) {
        a(holder, (StoreValentine) obj);
    }
}
