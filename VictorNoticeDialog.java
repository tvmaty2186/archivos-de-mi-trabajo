package com.newleaf.app.android.victor.dialog;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.GestureDetector;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment;
import com.newleaf.app.android.victor.common.VictorNoticeData;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.ActorOverlapView;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.c81;
import defpackage.goa;
import defpackage.k17;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.nk2;
import defpackage.os6;
import defpackage.qk2;
import defpackage.rv;
import defpackage.t2b;
import defpackage.tm;
import defpackage.wm2;
import defpackage.wq8;
import defpackage.x57;
import defpackage.x94;
import defpackage.yz0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/VictorNoticeDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseToastVMDialogFragment;", "Lwm2;", "Lx57;", "Lqk2;", "<init>", "()V", "f6c", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VictorNoticeDialog extends BaseToastVMDialogFragment<wm2, x57> implements qk2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VictorNoticeData f1964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1965i;
    public long j;
    public GestureDetector l;
    public boolean m;
    public boolean o;
    public TabType k = TabType.HOME;
    public long n = 5300;

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
        LiveEventBus.get(EventBusConfigKt.EVENT_MAIN_SWITCH_TABLE).observe(getViewLifecycleOwner(), new k17(this, 15));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment
    public final void H() {
        J("time_up_close");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment
    /* JADX INFO: renamed from: I, reason: from getter */
    public final long getN() {
        return this.n;
    }

    public final void J(String str) {
        String str2;
        String book_id;
        String actorId;
        String remindId;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        TabType tabType = this.k;
        if (tabType == TabType.HOME) {
            str2 = "discover";
        } else if (tabType == TabType.FOR_YOU) {
            str2 = "for_you";
        } else if (tabType == TabType.LIBRARY) {
            str2 = "library_main";
        } else if (tabType == TabType.REWARDS) {
            str2 = "earn_rewards";
        } else {
            str2 = tabType == TabType.PROFILE ? "profile_main" : cVar.a;
        }
        VictorNoticeData victorNoticeData = this.f1964h;
        int messageType = victorNoticeData != null ? victorNoticeData.getMessageType() : 0;
        VictorNoticeData victorNoticeData2 = this.f1964h;
        String str3 = "";
        if (victorNoticeData2 == null || (book_id = victorNoticeData2.getBook_id()) == null) {
            book_id = "";
        }
        VictorNoticeData victorNoticeData3 = this.f1964h;
        if (victorNoticeData3 == null || (actorId = victorNoticeData3.getActorId()) == null) {
            actorId = "";
        }
        VictorNoticeData victorNoticeData4 = this.f1964h;
        if (victorNoticeData4 != null && (remindId = victorNoticeData4.getRemindId()) != null) {
            str3 = remindId;
        }
        cVar.getClass();
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        yz0.t(linkedHashMap, "_page_name", str2, messageType, "type");
        linkedHashMap.put("_story_id", book_id);
        linkedHashMap.put("actor_id", actorId);
        linkedHashMap.put("message_id", str3);
        cVar.I("m_custom_event", "app_notification", linkedHashMap);
    }

    @Override // defpackage.qk2
    public final /* bridge */ /* synthetic */ String b() {
        return null;
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getG() {
        return this.f1965i;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        try {
            this.k = tabType;
            this.f1965i = System.currentTimeMillis();
            Activity activityE = os6.a.e();
            FragmentActivity fragmentActivity = activityE instanceof FragmentActivity ? (FragmentActivity) activityE : null;
            if (fragmentActivity != null) {
                ki1.C(androidx.lifecycle.b.a(fragmentActivity), null, null, new VictorNoticeDialog$realShow$lambda$0$$inlined$withOnResumedTryCatch$1(fragmentActivity, null, this, fragmentActivity, tabType), 3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime, reason: from getter */
    public final long getF1952h() {
        return this.j;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Integer numValueOf = Integer.valueOf(arguments.getInt("show_time"));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                this.n = ((long) (numValueOf.intValue() * 1000)) + 300;
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.removeCallbacks(this.g);
        }
        if (this.o) {
            J("change_page_close");
        }
        this.j = System.currentTimeMillis();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment, com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String remindId;
        super.onResume();
        if (this.m) {
            return;
        }
        this.m = true;
        HashMap map = nk2.a;
        c81 c81VarA = wq8.a(VictorNoticeDialog.class);
        Iterator it = nk2.a.entrySet().iterator();
        while (it.hasNext()) {
            ((com.newleaf.app.android.victor.common.b) ((Map.Entry) it.next()).getValue()).l(c81VarA);
        }
        VictorNoticeData victorNoticeData = this.f1964h;
        if (victorNoticeData == null || (remindId = victorNoticeData.getRemindId()) == null) {
            rv.C("VictorNoticeDialog", "ackVictorNoticeRead remindId is empty");
            Unit unit = Unit.a;
        } else {
            p().h(null, null, new VictorNoticeDialog$onResume$1$1(remindId, null));
        }
        J("show");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_victor_notice_layout;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        VictorNoticeData victorNoticeData;
        String desc;
        List<String> pics;
        String str;
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                victorNoticeData = (VictorNoticeData) arguments.getSerializable("message_data", VictorNoticeData.class);
            } else {
                victorNoticeData = null;
            }
        } else {
            Bundle arguments2 = getArguments();
            Serializable serializable = arguments2 != null ? arguments2.getSerializable("message_data") : null;
            if (serializable instanceof VictorNoticeData) {
                victorNoticeData = (VictorNoticeData) serializable;
            } else {
                victorNoticeData = null;
            }
        }
        this.f1964h = victorNoticeData;
        AppCompatTextView appCompatTextView = ((wm2) o()).u;
        VictorNoticeData victorNoticeData2 = this.f1964h;
        if (victorNoticeData2 == null || (desc = victorNoticeData2.getDesc()) == null) {
            desc = "";
        }
        appCompatTextView.setText(desc);
        VictorNoticeData victorNoticeData3 = this.f1964h;
        Integer numValueOf = victorNoticeData3 != null ? Integer.valueOf(victorNoticeData3.getUiStyle()) : null;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            RoundImageView roundImageView = ((wm2) o()).s;
            roundImageView.getClass();
            roundImageView.setVisibility(8);
            ActorOverlapView actorOverlapView = ((wm2) o()).q;
            actorOverlapView.getClass();
            actorOverlapView.setVisibility(0);
            ActorOverlapView actorOverlapView2 = ((wm2) o()).q;
            VictorNoticeData victorNoticeData4 = this.f1964h;
            actorOverlapView2.setData(victorNoticeData4 != null ? victorNoticeData4.getPics() : null);
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            RoundImageView roundImageView2 = ((wm2) o()).s;
            roundImageView2.getClass();
            roundImageView2.setVisibility(0);
            ActorOverlapView actorOverlapView3 = ((wm2) o()).q;
            actorOverlapView3.getClass();
            actorOverlapView3.setVisibility(8);
            VictorNoticeData victorNoticeData5 = this.f1964h;
            String str2 = (victorNoticeData5 == null || (pics = victorNoticeData5.getPics()) == null || (str = (String) CollectionsKt.R(0, pics)) == null) ? "" : str;
            Set set = x94.a;
            RoundImageView roundImageView3 = ((wm2) o()).s;
            roundImageView3.getClass();
            x94.g(str2, roundImageView3, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(goa.e(36.0f)), Integer.valueOf(goa.e(48.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(36.0f)), null, null, 6, null), 4056);
        } else {
            RoundImageView roundImageView4 = ((wm2) o()).s;
            roundImageView4.getClass();
            roundImageView4.setVisibility(8);
            ActorOverlapView actorOverlapView4 = ((wm2) o()).q;
            actorOverlapView4.getClass();
            actorOverlapView4.setVisibility(8);
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Context context = getContext();
        if (context != null) {
            this.l = new GestureDetector(context, new t2b(this, ref$BooleanRef));
            ((wm2) o()).t.setOnTouchListener(new tm(this, 6));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
    }
}
