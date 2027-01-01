package com.newleaf.app.android.victor.base.multitype;

import androidx.recyclerview.widget.q;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.cc7;
import defpackage.dc7;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/OnListChangedCallbackImp;", "Ldc7;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcc7;", "Landroidx/recyclerview/widget/q;", "Landroidx/recyclerview/widget/c0;", "adapter", "<init>", "(Landroidx/recyclerview/widget/q;)V", "sender", "", "onChanged", "(Ldc7;)V", "", "positionStart", "itemCount", "onItemRangeRemoved", "(Ldc7;II)V", "fromPosition", "toPosition", "onItemRangeMoved", "(Ldc7;III)V", "onItemRangeInserted", "onItemRangeChanged", "Landroidx/recyclerview/widget/q;", "", "TAG", "Ljava/lang/String;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OnListChangedCallbackImp<T extends dc7> extends cc7 {

    @NotNull
    private final String TAG;

    @NotNull
    private q adapter;

    public OnListChangedCallbackImp(@NotNull q qVar) {
        qVar.getClass();
        this.adapter = qVar;
        this.TAG = "OnListChangedCallbackImp";
    }

    @Override // defpackage.cc7
    public void onChanged(@NotNull T sender) {
        sender.getClass();
        this.adapter.notifyDataSetChanged();
    }

    @Override // defpackage.cc7
    public void onItemRangeChanged(@NotNull T sender, int positionStart, int itemCount) {
        sender.getClass();
        this.adapter.notifyItemRangeChanged(positionStart, itemCount);
    }

    @Override // defpackage.cc7
    public void onItemRangeInserted(@NotNull T sender, int positionStart, int itemCount) {
        sender.getClass();
        this.adapter.notifyItemRangeInserted(positionStart, itemCount);
    }

    @Override // defpackage.cc7
    public void onItemRangeMoved(@NotNull T sender, int fromPosition, int toPosition, int itemCount) {
        sender.getClass();
        this.adapter.notifyItemMoved(fromPosition, toPosition);
    }

    @Override // defpackage.cc7
    public void onItemRangeRemoved(@NotNull T sender, int positionStart, int itemCount) {
        sender.getClass();
        this.adapter.notifyItemRangeRemoved(positionStart, itemCount);
    }
}
