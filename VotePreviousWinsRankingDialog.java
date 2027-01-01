package com.newleaf.app.android.victor.common.vote.v2;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.common.vote.VoteEpisodeItem;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.dn2;
import defpackage.ehb;
import defpackage.goa;
import defpackage.l7a;
import defpackage.qx1;
import defpackage.rv;
import defpackage.rx1;
import defpackage.rz9;
import defpackage.u8b;
import defpackage.ujb;
import defpackage.vjb;
import defpackage.w34;
import defpackage.x57;
import defpackage.xx1;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/v2/VotePreviousWinsRankingDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Ldn2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VotePreviousWinsRankingDialog extends BaseVMDialogFragment<dn2, x57> {
    public final Lazy g = kotlin.a.b(new ujb(this, 0));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f1941h = kotlin.a.b(new ehb(11));

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 81;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        float f;
        float f2;
        int iH = z69.h();
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.n(activity)) {
            f = iH;
            f2 = 0.8f;
        } else {
            f = iH;
            f2 = 0.9f;
        }
        return (int) (f * f2);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_vote_previous_wins_layout;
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
        j();
        rv.Y(this, new l7a(this, 21));
        ConstraintLayout constraintLayout = ((dn2) o()).q;
        constraintLayout.getClass();
        ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#211313"), 1.0f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
        constraintLayout.setBackground(new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), z69.a(10.0f), new rx1(cd1.k(new qx1(Color.parseColor("#FFC195"), 0.0f), new qx1(Color.parseColor("#00997459"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.a(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
        goa.n(new ujb(this, 1), ((dn2) o()).r);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("title")) == null) {
            string = "";
        }
        ((dn2) o()).u.setText(string);
        ((dn2) o()).u.setTextColor(-1);
        AppCompatTextView appCompatTextView = ((dn2) o()).u;
        appCompatTextView.getClass();
        w34.J(appCompatTextView, new String[]{"#FF9350", "#FFF1D9"}, 1);
        Context context = getContext();
        if (context != null) {
            ((dn2) o()).s.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView = ((dn2) o()).s;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((c) this.g.getValue()).D);
        observableListMultiTypeAdapter.register(VoteEpisodeItem.class, (ItemViewDelegate) new vjb(this));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        ((dn2) o()).d.post(new rz9(this, 29));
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
