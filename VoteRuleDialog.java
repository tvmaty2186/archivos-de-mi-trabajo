package com.newleaf.app.android.victor.common.vote;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.common.vote.VoteRuleDialog;
import defpackage.bh7;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.ehb;
import defpackage.goa;
import defpackage.hn2;
import defpackage.l7a;
import defpackage.rv;
import defpackage.uo5;
import defpackage.w34;
import defpackage.x57;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteRuleDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lhn2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VoteRuleDialog extends BaseVMDialogFragment<hn2, x57> {
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 80;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        return (int) (z69.h() * 0.8f);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_vote_rule_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return j();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        String string;
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: hkb
            public final /* synthetic */ VoteRuleDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                VoteRuleDialog voteRuleDialog = this.b;
                switch (i3) {
                    case 0:
                        voteRuleDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        voteRuleDialog.dismissAllowingStateLoss();
                        break;
                }
                return Unit.a;
            }
        }, ((hn2) o()).r);
        goa.n(new ehb(12), ((hn2) o()).q);
        ConstraintLayout constraintLayout = ((hn2) o()).q;
        constraintLayout.getClass();
        bh7.U(constraintLayout);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: hkb
            public final /* synthetic */ VoteRuleDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                VoteRuleDialog voteRuleDialog = this.b;
                switch (i4) {
                    case 0:
                        voteRuleDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        voteRuleDialog.dismissAllowingStateLoss();
                        break;
                }
                return Unit.a;
            }
        }, ((hn2) o()).s);
        rv.Y(this, new l7a(this, 23));
        ((hn2) o()).v.setTextColor(-1);
        TextView textView = ((hn2) o()).v;
        textView.getClass();
        w34.J(textView, new String[]{"#FFF1D9", "#FF9350"}, 1);
        View view = ((hn2) o()).t;
        GradientDrawable gradientDrawable = new GradientDrawable();
        List listI = cd1.i("#00FFC195", "#FFC195", "#00FFC195");
        ArrayList arrayList = new ArrayList(dd1.o(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        gradientDrawable.setColors(CollectionsKt.p0(arrayList));
        gradientDrawable.setOrientation(uo5.b);
        view.setBackground(gradientDrawable);
        TextView textView2 = ((hn2) o()).u;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("content")) == null) {
            string = "";
        }
        textView2.setText(string);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean x() {
        return false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
    }
}
