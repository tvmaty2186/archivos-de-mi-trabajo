package com.newleaf.app.android.victor.player.view;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import defpackage.c0;
import defpackage.goa;
import defpackage.ji1;
import defpackage.w34;
import defpackage.z65;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ CatalogView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CatalogView catalogView) {
        super(null, 0, R.layout.item_catalog_group_name);
        this.a = catalogView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, CatalogView.GroupName groupName) {
        holder.getClass();
        groupName.getClass();
        super.onBindViewHolder(holder, groupName);
        int position = getPosition(holder);
        View view = ((z65) holder.getDataBinding()).d;
        CatalogView catalogView = this.a;
        goa.n(new c0(18, catalogView, groupName), view);
        ((z65) holder.getDataBinding()).q.setText(groupName.getName());
        if (!CatalogView.b(catalogView, catalogView.c, groupName)) {
            TextView textView = ((z65) holder.getDataBinding()).q;
            textView.getClass();
            w34.O(textView);
            ((z65) holder.getDataBinding()).q.setTextColor(ji1.g(R.color.color_white50));
            return;
        }
        catalogView.g = position;
        TextView textView2 = ((z65) holder.getDataBinding()).q;
        textView2.getClass();
        w34.N(textView2, null);
        ((z65) holder.getDataBinding()).q.setTextColor(ji1.g(R.color.color_white90));
    }
}
