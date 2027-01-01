package com.newleaf.app.android.victor.profile.wallet.bill.dialog;

import android.content.DialogInterface;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.BillFilterInfo;
import com.newleaf.app.android.victor.bean.BillFilterOptionInfo;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog;
import com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b0;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.goa;
import defpackage.lb0;
import defpackage.qd0;
import defpackage.qh;
import defpackage.ql9;
import defpackage.rv;
import defpackage.wq8;
import defpackage.yi2;
import defpackage.z69;
import defpackage.zab;
import defpackage.zk0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/wallet/bill/dialog/BillRecordFilterDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lyi2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BillRecordFilterDialog extends BaseBottomDialog<yi2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zab f2308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2309i = 3;
    public qd0 j;

    public BillRecordFilterDialog() {
        final Function0 function0 = null;
        this.f2308h = new zab(wq8.a(a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.e = false;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        qd0 qd0Var = this.j;
        if (qd0Var != null) {
            qd0Var.invoke();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        final int i2 = 0;
        m(false);
        rv.Y(this, new b0(this, 25));
        yi2 yi2Var = (yi2) this.c;
        if (yi2Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = yi2Var.r;
            goa.n(new Function0(this) { // from class: xk0
                public final /* synthetic */ BillRecordFilterDialog b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List<BillFilterOptionInfo> options;
                    int i3 = i2;
                    BillRecordFilterDialog billRecordFilterDialog = this.b;
                    switch (i3) {
                        case 0:
                            billRecordFilterDialog.dismiss();
                            break;
                        case 1:
                            billRecordFilterDialog.dismiss();
                            break;
                        default:
                            billRecordFilterDialog.dismissAllowingStateLoss();
                            a aVar = (a) billRecordFilterDialog.f2308h.getValue();
                            ObservableArrayList observableArrayList = aVar.f2311i;
                            int size = observableArrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                T t = observableArrayList.get(i4);
                                i4++;
                                BillFilterInfo billFilterInfo = (BillFilterInfo) t;
                                List<BillFilterOptionInfo> options2 = billFilterInfo.getOptions();
                                Object obj = null;
                                if (options2 != null) {
                                    for (Object obj2 : options2) {
                                        if (((BillFilterOptionInfo) obj2).isClicked()) {
                                            obj = obj2;
                                            break;
                                        }
                                    }
                                    obj = (BillFilterOptionInfo) obj;
                                }
                                if (obj != null && (options = billFilterInfo.getOptions()) != null) {
                                    for (BillFilterOptionInfo billFilterOptionInfo : options) {
                                        billFilterOptionInfo.setSelected(Intrinsics.b(billFilterOptionInfo, obj));
                                        billFilterOptionInfo.setClicked(false);
                                    }
                                }
                            }
                            aVar.f2310h.clear();
                            aVar.j(true, true);
                            break;
                    }
                    return Unit.a;
                }
            }, yi2Var.q);
            final int i3 = 1;
            goa.n(new Function0(this) { // from class: xk0
                public final /* synthetic */ BillRecordFilterDialog b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List<BillFilterOptionInfo> options;
                    int i4 = i3;
                    BillRecordFilterDialog billRecordFilterDialog = this.b;
                    switch (i4) {
                        case 0:
                            billRecordFilterDialog.dismiss();
                            break;
                        case 1:
                            billRecordFilterDialog.dismiss();
                            break;
                        default:
                            billRecordFilterDialog.dismissAllowingStateLoss();
                            a aVar = (a) billRecordFilterDialog.f2308h.getValue();
                            ObservableArrayList observableArrayList = aVar.f2311i;
                            int size = observableArrayList.size();
                            int i5 = 0;
                            while (i5 < size) {
                                T t = observableArrayList.get(i5);
                                i5++;
                                BillFilterInfo billFilterInfo = (BillFilterInfo) t;
                                List<BillFilterOptionInfo> options2 = billFilterInfo.getOptions();
                                Object obj = null;
                                if (options2 != null) {
                                    for (Object obj2 : options2) {
                                        if (((BillFilterOptionInfo) obj2).isClicked()) {
                                            obj = obj2;
                                            break;
                                        }
                                    }
                                    obj = (BillFilterOptionInfo) obj;
                                }
                                if (obj != null && (options = billFilterInfo.getOptions()) != null) {
                                    for (BillFilterOptionInfo billFilterOptionInfo : options) {
                                        billFilterOptionInfo.setSelected(Intrinsics.b(billFilterOptionInfo, obj));
                                        billFilterOptionInfo.setClicked(false);
                                    }
                                }
                            }
                            aVar.f2310h.clear();
                            aVar.j(true, true);
                            break;
                    }
                    return Unit.a;
                }
            }, yi2Var.t);
            final int i4 = 2;
            goa.n(new Function0(this) { // from class: xk0
                public final /* synthetic */ BillRecordFilterDialog b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List<BillFilterOptionInfo> options;
                    int i5 = i4;
                    BillRecordFilterDialog billRecordFilterDialog = this.b;
                    switch (i5) {
                        case 0:
                            billRecordFilterDialog.dismiss();
                            break;
                        case 1:
                            billRecordFilterDialog.dismiss();
                            break;
                        default:
                            billRecordFilterDialog.dismissAllowingStateLoss();
                            a aVar = (a) billRecordFilterDialog.f2308h.getValue();
                            ObservableArrayList observableArrayList = aVar.f2311i;
                            int size = observableArrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                T t = observableArrayList.get(i6);
                                i6++;
                                BillFilterInfo billFilterInfo = (BillFilterInfo) t;
                                List<BillFilterOptionInfo> options2 = billFilterInfo.getOptions();
                                Object obj = null;
                                if (options2 != null) {
                                    for (Object obj2 : options2) {
                                        if (((BillFilterOptionInfo) obj2).isClicked()) {
                                            obj = obj2;
                                            break;
                                        }
                                    }
                                    obj = (BillFilterOptionInfo) obj;
                                }
                                if (obj != null && (options = billFilterInfo.getOptions()) != null) {
                                    for (BillFilterOptionInfo billFilterOptionInfo : options) {
                                        billFilterOptionInfo.setSelected(Intrinsics.b(billFilterOptionInfo, obj));
                                        billFilterOptionInfo.setClicked(false);
                                    }
                                }
                            }
                            aVar.f2310h.clear();
                            aVar.j(true, true);
                            break;
                    }
                    return Unit.a;
                }
            }, yi2Var.s);
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) this.f2308h.getValue()).f2311i);
            observableListMultiTypeAdapter.register(BillFilterInfo.class, (ItemViewDelegate) new zk0(this));
            maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            lb0.Y(maxHeightRecyclerView, new ql9(0, 0, 0, z69.a(24.0f), 0, 0, null, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
            maxHeightRecyclerView.e(z69.a(124.0f));
            View view = yi2Var.d;
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new qh(this, i3));
            } else {
                u();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_bill_record_filter_layout;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
