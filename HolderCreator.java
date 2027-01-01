package com.newleaf.app.android.victor.xbanner.holder;

import com.newleaf.app.android.victor.xbanner.holder.ViewHolder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface HolderCreator<VH extends ViewHolder> {
    VH createViewHolder(int i2);

    int getViewType(int i2);
}
