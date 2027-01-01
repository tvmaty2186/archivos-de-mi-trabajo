package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b;
import androidx.room.RoomDatabase;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.series.SeriesBookDialog;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.login.email.ResetEmailPasswordActivity;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.player.view.SerialBeforeCompleteView;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import com.newleaf.app.android.victor.profile.report.ReportMoreDialog;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity$showLoadingDialog$$inlined$withOnResumedTryCatch$1;
import com.newleaf.app.android.victor.view.ShimmerView;
import com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rz7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rz7(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        int i3 = this.a;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                ((qc5) obj2).v.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                return Unit.a;
            case 1:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return serialDescriptor.f(iIntValue) + ": " + serialDescriptor.d(iIntValue).h();
            case 2:
                r28 r28Var = (r28) obj2;
                d81 d81Var = (d81) obj;
                d81Var.getClass();
                mq5.U(py9.a);
                d81.a(d81Var, "type", uy9.b);
                d81.a(d81Var, "value", w34.j("kotlinx.serialization.Polymorphic<" + r28Var.a.getSimpleName() + '>', bc9.r, new SerialDescriptor[0]));
                EmptyList emptyList = r28Var.b;
                emptyList.getClass();
                d81Var.b = emptyList;
                return Unit.a;
            case 3:
                PrivacySettingsDetailActivity privacySettingsDetailActivity = (PrivacySettingsDetailActivity) obj2;
                Boolean bool = (Boolean) obj;
                int i4 = PrivacySettingsDetailActivity.F;
                bool.getClass();
                ki1.C(b.a(privacySettingsDetailActivity), null, null, new PrivacySettingsDetailActivity$showLoadingDialog$$inlined$withOnResumedTryCatch$1(privacySettingsDetailActivity, null, bool.booleanValue(), privacySettingsDetailActivity), 3);
                return Unit.a;
            case 4:
                ((ErrException) obj).getClass();
                ((d78) obj2).g.setValue(UIStatus.STATE_REQUEST_ERROR);
                return Unit.a;
            case 5:
                ((ErrException) obj).getClass();
                ((a98) obj2).b.setValue(12);
                return Unit.a;
            case 6:
                tn4 tn4Var = (tn4) obj;
                tn4Var.getClass();
                tn4Var.b((Notification) obj2);
                return Unit.a;
            case 7:
                ReactHostImpl reactHostImpl = (ReactHostImpl) obj2;
                b8a b8aVar = (b8a) obj;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                b8aVar.getClass();
                if (b8aVar.f()) {
                    reactHostImpl.e.execute(new fr7(14, reactHostImpl, b8aVar));
                    return Unit.a;
                }
                Object objD = b8aVar.d();
                if (objD == null) {
                    j2b.h("Required value was null.");
                    return null;
                }
                vi8 vi8Var = (vi8) objD;
                es0 es0Var = vi8Var.b;
                boolean z = vi8Var.c;
                ee6 ee6Var = reactHostImpl.o;
                LifecycleState lifecycleState = (LifecycleState) ee6Var.c;
                a0b a0bVar = (a0b) ee6Var.b;
                LifecycleState lifecycleState2 = LifecycleState.RESUMED;
                int i5 = lifecycleState == lifecycleState2 ? 1 : 0;
                if (z && i5 == 0) {
                    Activity activityB = reactHostImpl.b();
                    if (((LifecycleState) ee6Var.c) != lifecycleState2) {
                        a0bVar.e("ReactContext.onHostResume()", null);
                        es0Var.onHostResume(activityB);
                        ee6Var.c = lifecycleState2;
                    }
                } else {
                    Activity activityB2 = reactHostImpl.b();
                    if (((LifecycleState) ee6Var.c) == lifecycleState2) {
                        a0bVar.e("ReactContext.onHostResume()", null);
                        es0Var.onHostResume(activityB2);
                    }
                }
                reactHostImpl.n.e("getOrCreateReactInstanceTask()", "Executing ReactInstanceEventListeners");
                Iterator it = reactHostImpl.r.iterator();
                if (it.hasNext()) {
                    throw dv9.e(it);
                }
                return Unit.a;
            case 8:
                FrameTimingSequence frameTimingSequence = (FrameTimingSequence) obj;
                AtomicInteger atomicInteger2 = ReactHostImpl.z;
                frameTimingSequence.getClass();
                ((ReactHostInspectorTarget) obj2).recordFrameTimings(frameTimingSequence);
                return Unit.a;
            case 9:
                ((v69) obj).getClass();
                ((ReadSettingDialog) obj2).m(true);
                return Unit.a;
            case 10:
                RechargeMethodDialog rechargeMethodDialog = (RechargeMethodDialog) obj2;
                ((v69) obj).getClass();
                Dialog dialog = rechargeMethodDialog.getDialog();
                if (dialog != null) {
                    gj2 gj2Var = (gj2) z02.c(LayoutInflater.from(rechargeMethodDialog.requireContext()), R.layout.dialog_choose_pay_method_layout, null, false);
                    gj2Var.s(rechargeMethodDialog.getViewLifecycleOwner());
                    View view = gj2Var.d;
                    dialog.setContentView(view);
                    rechargeMethodDialog.c = gj2Var;
                    FragmentActivity activity = rechargeMethodDialog.getActivity();
                    if (activity == null || !u8b.n(activity)) {
                        rechargeMethodDialog.w();
                    }
                    rechargeMethodDialog.I();
                    BaseBottomDialog.t(rechargeMethodDialog, view, 6);
                }
                return Unit.a;
            case 11:
                RechargeMethodV2Dialog rechargeMethodV2Dialog = (RechargeMethodV2Dialog) obj2;
                ((v69) obj).getClass();
                Dialog dialog2 = rechargeMethodV2Dialog.getDialog();
                if (dialog2 != null) {
                    am2 am2Var = (am2) z02.c(LayoutInflater.from(rechargeMethodV2Dialog.requireContext()), R.layout.dialog_recharge_method_v2_layout, null, false);
                    am2Var.s(rechargeMethodV2Dialog.getViewLifecycleOwner());
                    View view2 = am2Var.d;
                    dialog2.setContentView(view2);
                    rechargeMethodV2Dialog.c = am2Var;
                    FragmentActivity activity2 = rechargeMethodV2Dialog.getActivity();
                    if (activity2 == null || !u8b.n(activity2)) {
                        rechargeMethodV2Dialog.w();
                    }
                    rechargeMethodV2Dialog.u.clear();
                    rechargeMethodV2Dialog.v.clear();
                    rechargeMethodV2Dialog.P();
                    BaseBottomDialog.t(rechargeMethodV2Dialog, view2, 6);
                }
                return Unit.a;
            case 12:
                TextView textView = ((u9) obj2).u;
                CharSequence charSequence = (CharSequence) obj;
                int i6 = RedeemCodeActivity.H;
                if (charSequence != null) {
                    String string = StringsKt.x0(charSequence).toString();
                    if (string.length() <= 0 || string.length() < 6) {
                        textView.setEnabled(false);
                    } else {
                        textView.setEnabled(true);
                    }
                }
                return Unit.a;
            case 13:
                ((ErrException) obj).getClass();
                ((mq8) obj2).j.setValue(UIStatus.STATE_REQUEST_ERROR);
                rea.j(ji1.o(R.string.network_exception_des));
                return Unit.a;
            case 14:
                ((v69) obj).getClass();
                ((ReportMoreDialog) obj2).z(true);
                return Unit.a;
            case 15:
                Lazy lazy = ((ResetEmailPasswordActivity) obj2).E;
                UIStatus uIStatus = (UIStatus) obj;
                int i7 = ResetEmailPasswordActivity.F;
                i2 = uIStatus != null ? xv8.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i2 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i2 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                return Unit.a;
            case 16:
                RewardGuideDialog rewardGuideDialog = (RewardGuideDialog) obj2;
                Rect rect = (Rect) obj;
                rect.getClass();
                Rect rect2 = new Rect();
                Function1 function1 = rewardGuideDialog.o;
                if (function1 != null) {
                    function1.invoke(rect2);
                }
                rect.set(rewardGuideDialog.K(rect2));
                return Unit.a;
            case 17:
                s2a s2aVar = (s2a) obj;
                s2aVar.getClass();
                ((rz8) obj2).f4084h = s2aVar;
                return Unit.a;
            case 18:
                n22 n22Var = (n22) obj;
                n22Var.getClass();
                return ((RoomDatabase) obj2).createOpenHelper(n22Var);
            case 19:
                ((Boolean) obj).getClass();
                Lazy lazy2 = g.u;
                n39.o().j((Activity) obj2);
                return Unit.a;
            case 20:
                SameCastDialog sameCastDialog = (SameCastDialog) obj2;
                ((v69) obj).getClass();
                sameCastDialog.l();
                sameCastDialog.y();
                return Unit.a;
            case 21:
                ((v69) obj).getClass();
                ((ScoringDialog) obj2).m(true);
                return Unit.a;
            case 22:
                SerialBeforeCompleteView serialBeforeCompleteView = (SerialBeforeCompleteView) obj2;
                v69 v69Var = (v69) obj;
                int i8 = SerialBeforeCompleteView.m;
                v69Var.getClass();
                boolean z2 = serialBeforeCompleteView.l;
                boolean z3 = v69Var.d;
                if (z2 == z3) {
                    return Unit.a;
                }
                serialBeforeCompleteView.l = z3;
                u8b.a(serialBeforeCompleteView, Integer.valueOf(z3 ? goa.e(480.0f) : -1), Integer.valueOf(goa.e(z3 ? 207.0f : 148.0f)));
                if (serialBeforeCompleteView.b != null) {
                    serialBeforeCompleteView.b(z3);
                }
                return Unit.a;
            case 23:
                ((v69) obj).getClass();
                ((SeriesBookDialog) obj2).A();
                return Unit.a;
            case 24:
                SeriesSecondaryListActivity seriesSecondaryListActivity = (SeriesSecondaryListActivity) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                int i9 = SeriesSecondaryListActivity.F;
                ((na) seriesSecondaryListActivity.C()).q.post(new s20(seriesSecondaryListActivity, iIntValue2, 23));
                return Unit.a;
            case 25:
                SeriesSecondaryListFragment seriesSecondaryListFragment = (SeriesSecondaryListFragment) obj2;
                UIStatus uIStatus2 = (UIStatus) obj;
                i2 = uIStatus2 != null ? ge9.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                if (i2 == 1) {
                    ((n14) seriesSecondaryListFragment.k()).q.k();
                } else if (i2 == 2) {
                    ((n14) seriesSecondaryListFragment.k()).q.f();
                } else if (i2 == 3) {
                    ((n14) seriesSecondaryListFragment.k()).q.h();
                } else if (i2 == 4) {
                    rea.g(R.string.network_exception_des);
                } else if (i2 == 5) {
                    rea.g(R.string.network_exception_des);
                    ((n14) seriesSecondaryListFragment.k()).q.i();
                }
                return Unit.a;
            case 26:
                return ShimmerView.a((ShimmerView) obj2);
            case 27:
                ((CountDownLatch) obj2).countDown();
                return Unit.a;
            case 28:
                int iIntValue3 = ((Integer) obj).intValue();
                int i10 = SubscribeLimitTimeDiscountFloatView.F;
                ((heb) obj2).s.setText(mq5.f(iIntValue3));
                return Unit.a;
            default:
                SubscribeSuccessDialog subscribeSuccessDialog = (SubscribeSuccessDialog) obj2;
                ((v69) obj).getClass();
                Dialog dialog3 = subscribeSuccessDialog.getDialog();
                if (dialog3 != null) {
                    FragmentActivity activity3 = subscribeSuccessDialog.getActivity();
                    boolean z4 = activity3 != null && u8b.n(activity3);
                    rm2 rm2Var = (rm2) z02.c(LayoutInflater.from(subscribeSuccessDialog.requireContext()), R.layout.dialog_subscribe_success_layout, null, false);
                    rm2Var.s(subscribeSuccessDialog.getViewLifecycleOwner());
                    View view3 = rm2Var.d;
                    dialog3.setContentView(view3);
                    subscribeSuccessDialog.c = rm2Var;
                    subscribeSuccessDialog.v(false);
                    if (!z4) {
                        subscribeSuccessDialog.w();
                    }
                    subscribeSuccessDialog.A();
                    subscribeSuccessDialog.z();
                    BaseBottomDialog.t(subscribeSuccessDialog, view3, 6);
                }
                return Unit.a;
        }
    }
}
