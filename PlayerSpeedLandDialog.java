package com.newleaf.app.android.victor.player.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.land.BaseLandVMDialogFragment;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedLandDialog;
import defpackage.az7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.ks6;
import defpackage.r97;
import defpackage.rl9;
import defpackage.rv;
import defpackage.u8b;
import defpackage.x57;
import defpackage.ycb;
import defpackage.z69;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/PlayerSpeedLandDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/land/BaseLandVMDialogFragment;", "Lycb;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerSpeedLandDialog extends BaseLandVMDialogFragment<ycb, x57> {
    public ObservableListMultiTypeAdapter e;
    public Function1 f;
    public Function0 g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2192i;
    public final ObservableArrayList c = new ObservableArrayList();
    public float d = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2191h = true;

    @Override // com.newleaf.app.android.victor.base.mvvm.land.BaseLandVMDialogFragment
    public final void k() {
        Float fValueOf = Float.valueOf(2.0f);
        ObservableArrayList observableArrayList = this.c;
        observableArrayList.add(fValueOf);
        observableArrayList.add(Float.valueOf(1.5f));
        observableArrayList.add(Float.valueOf(1.25f));
        observableArrayList.add(Float.valueOf(1.0f));
        observableArrayList.add(Float.valueOf(0.75f));
        observableArrayList.add(Float.valueOf(0.5f));
        FragmentActivity activity = getActivity();
        int i2 = 1;
        if (activity != null && u8b.n(activity)) {
            i2 = 2;
        }
        this.f2192i = i2;
        rv.Y(this, new ks6(this, 26));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.land.BaseLandVMDialogFragment
    public final void l() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        final int i2 = 0;
        ((ycb) j()).d.setOnClickListener(new View.OnClickListener(this) { // from class: zy7
            public final /* synthetic */ PlayerSpeedLandDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                PlayerSpeedLandDialog playerSpeedLandDialog = this.b;
                switch (i3) {
                    case 0:
                        playerSpeedLandDialog.dismiss();
                        Function0 function0 = playerSpeedLandDialog.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    default:
                        playerSpeedLandDialog.dismiss();
                        Function0 function1 = playerSpeedLandDialog.g;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                }
            }
        });
        ConstraintLayout constraintLayout = ((ycb) j()).q;
        constraintLayout.getClass();
        jr0.L(new r97(18), constraintLayout);
        FragmentActivity activity = getActivity();
        if (activity != null && u8b.q(activity)) {
            ((ycb) j()).q.setPaddingRelative(0, 0, z69.b, 0);
        }
        ycb ycbVar = (ycb) j();
        RecyclerView recyclerView = ycbVar.s;
        ycbVar.t.setText(ji1.o(R.string.speed));
        final int i3 = 1;
        ycbVar.r.setOnClickListener(new View.OnClickListener(this) { // from class: zy7
            public final /* synthetic */ PlayerSpeedLandDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                PlayerSpeedLandDialog playerSpeedLandDialog = this.b;
                switch (i4) {
                    case 0:
                        playerSpeedLandDialog.dismiss();
                        Function0 function0 = playerSpeedLandDialog.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    default:
                        playerSpeedLandDialog.dismiss();
                        Function0 function1 = playerSpeedLandDialog.g;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                }
            }
        });
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.c);
        observableListMultiTypeAdapter.register(Float.class, (ItemViewDelegate) new az7(this, context, observableListMultiTypeAdapter));
        this.e = observableListMultiTypeAdapter;
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.addItemDecoration(new rl9(0, 0, 0, 0));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        Function0 function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.land.BaseLandVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setDimAmount(0.0f);
    }
}
