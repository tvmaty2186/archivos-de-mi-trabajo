package com.newleaf.app.android.victor.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.SubScribeSuccessRewardInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog;
import com.newleaf.app.android.victor.view.AutoPollRecyclerView;
import defpackage.goa;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.lq7;
import defpackage.lt8;
import defpackage.pr9;
import defpackage.q0a;
import defpackage.r0a;
import defpackage.rm2;
import defpackage.rv;
import defpackage.rz7;
import defpackage.rz9;
import defpackage.u8b;
import defpackage.ue9;
import defpackage.w34;
import defpackage.wx1;
import defpackage.x94;
import defpackage.z69;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/SubscribeSuccessDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lrm2;", "<init>", "()V", "t57", "q0a", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubscribeSuccessDialog extends BaseBottomDialog<rm2> {
    public int l;
    public SubScribeSuccessPopupInfo o;
    public DialogInterface.OnDismissListener p;
    public final Lazy q;
    public final Lazy r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1958h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1959i = "";
    public String j = "";
    public String k = "";
    public String m = "";
    public String n = "";

    public SubscribeSuccessDialog() {
        this.e = false;
        this.f = true;
        this.q = kotlin.a.b(new ue9(21));
        this.r = kotlin.a.b(new ue9(22));
    }

    public final void A() {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        rm2 rm2Var;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        FrameLayout frameLayout;
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.n(activity)) {
            rm2 rm2Var2 = (rm2) this.c;
            if (rm2Var2 != null && (constraintLayout = rm2Var2.F) != null) {
                constraintLayout.setBackground((wx1) this.q.getValue());
            }
            m(false);
            return;
        }
        rm2 rm2Var3 = (rm2) this.c;
        if (rm2Var3 != null && (frameLayout = rm2Var3.x) != null) {
            jr0.L(new pr9(this, 2), frameLayout);
        }
        rm2 rm2Var4 = (rm2) this.c;
        if (rm2Var4 != null && (constraintLayout4 = rm2Var4.F) != null) {
            jr0.L(new ue9(23), constraintLayout4);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && u8b.q(activity2) && (rm2Var = (rm2) this.c) != null && (constraintLayout3 = rm2Var.F) != null) {
            constraintLayout3.setPaddingRelative(0, 0, z69.b, 0);
        }
        rm2 rm2Var5 = (rm2) this.c;
        if (rm2Var5 == null || (constraintLayout2 = rm2Var5.F) == null) {
            return;
        }
        constraintLayout2.setBackground((wx1) this.r.getValue());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        AutoPollRecyclerView autoPollRecyclerView;
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        try {
            try {
                rm2 rm2Var = (rm2) this.c;
                if (rm2Var != null && (autoPollRecyclerView = rm2Var.w) != null) {
                    autoPollRecyclerView.c = false;
                    autoPollRecyclerView.removeCallbacks(autoPollRecyclerView.autoPollTask);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_DIALOG_SUCCESS).post("");
            DialogInterface.OnDismissListener onDismissListener = this.p;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(dialogInterface);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        rv.Y(this, new rz7(this, 29));
        v(false);
        try {
            Bundle arguments = getArguments();
            String str = "";
            if (arguments == null || (string = arguments.getString("_scene_name")) == null) {
                string = "";
            }
            this.f1958h = string;
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("_page_name")) == null) {
                string2 = "";
            }
            this.f1959i = string2;
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (string3 = arguments3.getString("_story_id")) == null) {
                string3 = "";
            }
            this.j = string3;
            Bundle arguments4 = getArguments();
            if (arguments4 == null || (string4 = arguments4.getString("_chap_id")) == null) {
                string4 = "";
            }
            this.k = string4;
            Bundle arguments5 = getArguments();
            this.l = arguments5 != null ? arguments5.getInt("_chap_order_id") : 0;
            Bundle arguments6 = getArguments();
            if (arguments6 == null || (string5 = arguments6.getString("location_pop")) == null) {
                string5 = "";
            }
            this.m = string5;
            Bundle arguments7 = getArguments();
            if (arguments7 != null && (string6 = arguments7.getString("_trace_id")) != null) {
                str = string6;
            }
            this.n = str;
            Bundle arguments8 = getArguments();
            Serializable serializable = arguments8 != null ? arguments8.getSerializable("popup_info") : null;
            this.o = serializable instanceof SubScribeSuccessPopupInfo ? (SubScribeSuccessPopupInfo) serializable : null;
        } catch (Exception e) {
            e.printStackTrace();
            rv.C("SubscribeSuccessDialog", "initData Exception=" + e);
        }
        A();
        z();
        y("show");
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_subscribe_success_layout;
    }

    public final void y(String str) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_action", str);
            linkedHashMap.put("_scene_name", this.f1958h);
            linkedHashMap.put("_page_name", this.f1959i);
            linkedHashMap.put("_story_id", this.j);
            linkedHashMap.put("_chap_id", this.k);
            linkedHashMap.put("_chap_order_id", Integer.valueOf(this.l));
            linkedHashMap.put("_trace_id", this.n);
            linkedHashMap.put(RequestParameters.POSITION, this.m);
            lt8.a.I("m_custom_event", "subscribe_success_popup", linkedHashMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void z() {
        FrameLayout frameLayout;
        String name;
        String icon;
        rm2 rm2Var = (rm2) this.c;
        final int i2 = 1;
        if (rm2Var != null) {
            ImageView imageView = rm2Var.t;
            TextView textView = rm2Var.C;
            TextView textView2 = rm2Var.y;
            TextView textView3 = rm2Var.z;
            AutoPollRecyclerView autoPollRecyclerView = rm2Var.w;
            SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = this.o;
            if (subScribeSuccessPopupInfo != null) {
                ImageView imageView2 = rm2Var.v;
                imageView2.getClass();
                u8b.s(goa.e(16.0f), imageView2);
                textView2.getClass();
                u8b.r(goa.e(4.0f), textView2);
                textView3.getClass();
                u8b.r(goa.e(4.0f), textView3);
                final int i3 = 0;
                rm2Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: p0a
                    public final /* synthetic */ SubscribeSuccessDialog b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i3;
                        SubscribeSuccessDialog subscribeSuccessDialog = this.b;
                        switch (i4) {
                            case 0:
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                            case 1:
                                subscribeSuccessDialog.y("confirm");
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                            default:
                                subscribeSuccessDialog.y("to_my_vip");
                                if (!Intrinsics.b(subscribeSuccessDialog.f1959i, "my_vip")) {
                                    Context context = subscribeSuccessDialog.getContext();
                                    context.getClass();
                                    ql4.E((AppCompatActivity) context, subscribeSuccessDialog.f1959i, "", subscribeSuccessDialog.j, subscribeSuccessDialog.k, Integer.valueOf(subscribeSuccessDialog.l), 108, subscribeSuccessDialog.n, "", 1, null, 3072);
                                }
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                        }
                    }
                });
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: p0a
                    public final /* synthetic */ SubscribeSuccessDialog b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i2;
                        SubscribeSuccessDialog subscribeSuccessDialog = this.b;
                        switch (i4) {
                            case 0:
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                            case 1:
                                subscribeSuccessDialog.y("confirm");
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                            default:
                                subscribeSuccessDialog.y("to_my_vip");
                                if (!Intrinsics.b(subscribeSuccessDialog.f1959i, "my_vip")) {
                                    Context context = subscribeSuccessDialog.getContext();
                                    context.getClass();
                                    ql4.E((AppCompatActivity) context, subscribeSuccessDialog.f1959i, "", subscribeSuccessDialog.j, subscribeSuccessDialog.k, Integer.valueOf(subscribeSuccessDialog.l), 108, subscribeSuccessDialog.n, "", 1, null, 3072);
                                }
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                        }
                    }
                });
                final int i4 = 2;
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: p0a
                    public final /* synthetic */ SubscribeSuccessDialog b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = i4;
                        SubscribeSuccessDialog subscribeSuccessDialog = this.b;
                        switch (i5) {
                            case 0:
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                            case 1:
                                subscribeSuccessDialog.y("confirm");
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                            default:
                                subscribeSuccessDialog.y("to_my_vip");
                                if (!Intrinsics.b(subscribeSuccessDialog.f1959i, "my_vip")) {
                                    Context context = subscribeSuccessDialog.getContext();
                                    context.getClass();
                                    ql4.E((AppCompatActivity) context, subscribeSuccessDialog.f1959i, "", subscribeSuccessDialog.j, subscribeSuccessDialog.k, Integer.valueOf(subscribeSuccessDialog.l), 108, subscribeSuccessDialog.n, "", 1, null, 3072);
                                }
                                subscribeSuccessDialog.dismissAllowingStateLoss();
                                break;
                        }
                    }
                });
                String title = subScribeSuccessPopupInfo.getTitle();
                if (title == null) {
                    title = "";
                }
                textView.setText(title);
                w34.J(textView, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
                SubScribeSuccessRewardInfo reward = subScribeSuccessPopupInfo.getReward();
                Group group = rm2Var.q;
                if (reward != null) {
                    if (group != null) {
                        group.setVisibility(0);
                    }
                    boolean zX = ji1.x();
                    ImageView imageView3 = rm2Var.s;
                    if (zX) {
                        imageView3.setScaleX(-1.0f);
                        imageView.setScaleX(-1.0f);
                    } else {
                        imageView3.setScaleX(1.0f);
                        imageView.setScaleX(1.0f);
                    }
                    ImageView imageView4 = rm2Var.u;
                    if (imageView4 != null) {
                        Set set = x94.a;
                        SubScribeSuccessRewardInfo reward2 = subScribeSuccessPopupInfo.getReward();
                        x94.g((reward2 == null || (icon = reward2.getIcon()) == null) ? "" : icon, imageView4, Integer.valueOf(R.drawable.icon_coins_24), null, null, null, false, false, false, null, 8184);
                    }
                    TextView textView4 = rm2Var.B;
                    if (textView4 != null) {
                        SubScribeSuccessRewardInfo reward3 = subScribeSuccessPopupInfo.getReward();
                        textView4.setText(String.valueOf(reward3 != null ? reward3.getValue() : 0));
                    }
                    TextView textView5 = rm2Var.A;
                    if (textView5 != null) {
                        SubScribeSuccessRewardInfo reward4 = subScribeSuccessPopupInfo.getReward();
                        if (reward4 == null || (name = reward4.getName()) == null) {
                            name = "";
                        }
                        textView5.setText(name);
                    }
                } else if (group != null) {
                    group.setVisibility(8);
                }
                List<InterestDetail> benefitsList = subScribeSuccessPopupInfo.getBenefitsList();
                if (benefitsList == null || !(!benefitsList.isEmpty())) {
                    autoPollRecyclerView.getClass();
                    autoPollRecyclerView.setVisibility(8);
                } else {
                    autoPollRecyclerView.getClass();
                    autoPollRecyclerView.setVisibility(0);
                    List<InterestDetail> benefitsList2 = subScribeSuccessPopupInfo.getBenefitsList();
                    if (benefitsList2 == null) {
                        benefitsList2 = EmptyList.INSTANCE;
                    }
                    q0a q0aVar = new q0a(benefitsList2, 0);
                    q0aVar.register(InterestDetail.class, (ItemViewDelegate) new r0a(getViewLifecycleOwner(), 4, R.layout.item_subscribed_vip_interest_list_layout));
                    autoPollRecyclerView.setFirstInterval(800L);
                    autoPollRecyclerView.setNestedScrollingEnabled(false);
                    autoPollRecyclerView.setAdapter(q0aVar);
                    autoPollRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                    autoPollRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new lq7(1, rm2Var, this));
                    autoPollRecyclerView.scrollToPosition(1073741823);
                }
                String confirmBtnText = subScribeSuccessPopupInfo.getConfirmBtnText();
                if (confirmBtnText == null) {
                    confirmBtnText = ji1.o(R.string.confirm);
                }
                textView2.setText(confirmBtnText);
                if (subScribeSuccessPopupInfo.getShowBenefitsConfirmBtn()) {
                    textView3.setVisibility(0);
                    String benefitsConfirmBtnText = subScribeSuccessPopupInfo.getBenefitsConfirmBtnText();
                    textView3.setText(benefitsConfirmBtnText != null ? benefitsConfirmBtnText : "");
                } else {
                    textView3.setVisibility(8);
                }
            }
        }
        rm2 rm2Var2 = (rm2) this.c;
        if (rm2Var2 == null || (frameLayout = rm2Var2.x) == null) {
            return;
        }
        frameLayout.post(new rz9(this, 1));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
