package com.crazymaple.reelshort.common.dialog;

import android.os.Bundle;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.view.MaxHeightNestedScrollView;
import defpackage.dj2;
import defpackage.goa;
import defpackage.op0;
import defpackage.qd0;
import defpackage.qh;
import defpackage.rv;
import defpackage.z69;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/reelshort/common/dialog/BookIntroductionDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Ldj2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookIntroductionDialog extends BaseBottomDialog<dj2> {
    public BookIntroductionDialog() {
        this.e = false;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        String string;
        MaxHeightNestedScrollView maxHeightNestedScrollView;
        v(false);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("introduction")) == null) {
            string = "";
        }
        dj2 dj2Var = (dj2) this.c;
        if (dj2Var != null) {
            goa.n(new qd0(this, 8), dj2Var.q);
            dj2Var.s.setText(string);
            dj2 dj2Var2 = (dj2) this.c;
            if (dj2Var2 != null && (maxHeightNestedScrollView = dj2Var2.r) != null) {
                maxHeightNestedScrollView.F = ((int) (z69.h() * 0.8f)) - goa.e(56.0f);
            }
            View view = dj2Var.d;
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new qh(this, 2));
            } else {
                u();
            }
        }
        m(false);
        rv.Y(this, new op0(this, 0));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_book_introduction_layout;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
