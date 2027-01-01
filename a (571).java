package com.crazymaple.reelshort.common.pay;

import android.view.View;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.ki1;
import defpackage.op8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements op8 {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ BookRechargeDialog b;
    public final /* synthetic */ MaxHeightRecyclerView c;

    public a(MaxHeightRecyclerView maxHeightRecyclerView, BookRechargeDialog bookRechargeDialog, MaxHeightRecyclerView maxHeightRecyclerView2) {
        this.a = maxHeightRecyclerView;
        this.b = bookRechargeDialog;
        this.c = maxHeightRecyclerView2;
    }

    @Override // defpackage.op8
    public final void b(View view) {
        view.getClass();
    }

    @Override // defpackage.op8
    public final void d(View view) {
        view.getClass();
        BookRechargeDialog bookRechargeDialog = this.b;
        ki1.C(b.a(bookRechargeDialog), null, null, new BookRechargeDialog$initView$3$1$1(this.c, bookRechargeDialog, null), 3);
        this.a.removeOnChildAttachStateChangeListener(this);
    }
}
