package com.newleaf.app.android.victor.dialog;

import android.view.View;
import android.widget.PopupWindow;
import defpackage.b46;
import defpackage.ow2;
import defpackage.pa2;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PopupWindow b;

    public /* synthetic */ b(PopupWindow popupWindow, int i2) {
        this.a = i2;
        this.b = popupWindow;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        PopupWindow popupWindow = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                pa2 pa2Var = ow2.a;
                com.newleaf.app.android.victor.util.c.b(b46.a, null, new DiscoverPullDownFilterPopup$closePopup$1((c) popupWindow, null), 5);
                break;
            default:
                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                pa2 pa2Var2 = ow2.a;
                com.newleaf.app.android.victor.util.c.b(b46.a, null, new DiscoverPullDownSortPopup$closePopup$1((e) popupWindow, null), 5);
                break;
        }
    }
}
