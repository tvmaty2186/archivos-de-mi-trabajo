package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.ContinueBook;
import com.newleaf.app.android.victor.hall.bean.ContinuousWatchData;
import com.newleaf.app.android.victor.hall.bean.HallCheckDialogBean;
import com.newleaf.app.android.victor.hall.bean.HallDialogData;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c46 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainFragment b;

    public /* synthetic */ c46(MainFragment mainFragment, int i2) {
        this.a = i2;
        this.b = mainFragment;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContinuousWatchView2 continuousWatchView2;
        ContinuousWatchData continuousWatchData;
        String string;
        int i2 = this.a;
        MainFragment mainFragment = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                LinkedHashSet linkedHashSet = MainFragment.L;
                h46 h46Var = (h46) CollectionsKt.R(mainFragment.f1991h, mainFragment.g);
                if ((h46Var != null ? h46Var.a : null) == TabType.FOR_YOU) {
                    LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(Integer.valueOf(zBooleanValue ? 3 : 2));
                }
                break;
            case 1:
                HallCheckDialogBean hallCheckDialogBean = (HallCheckDialogBean) obj;
                LinkedHashSet linkedHashSet2 = MainFragment.L;
                if (hallCheckDialogBean != null) {
                    TabType tabType = TabType.FOR_YOU;
                    h46 h46Var2 = (h46) CollectionsKt.R(mainFragment.f1991h, mainFragment.g);
                    if (tabType != (h46Var2 != null ? h46Var2.a : null)) {
                        ArrayList<HallDialogData> checkPopList = hallCheckDialogBean.getCheckPopList();
                        if (checkPopList != null) {
                            int size = checkPopList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size) {
                                    break;
                                }
                                HallDialogData hallDialogData = checkPopList.get(i3);
                                i3++;
                                HallDialogData hallDialogData2 = hallDialogData;
                                if (Intrinsics.b(hallDialogData2.getPopType(), HallCheckDialogBean.TYPE_CONTINUOUS_WATCH)) {
                                    try {
                                        if (hallDialogData2.isShow() == 1) {
                                            try {
                                                Gson gson = qc4.a;
                                                JsonObject info = hallDialogData2.getInfo();
                                                if (info == null || (string = info.toString()) == null) {
                                                    string = "";
                                                }
                                                continuousWatchData = (ContinuousWatchData) gson.fromJson(string, ContinuousWatchData.class);
                                            } catch (Exception unused) {
                                                continuousWatchData = null;
                                            }
                                            if ((continuousWatchData != null ? continuousWatchData.getContinueBook() : null) != null) {
                                                ((w46) mainFragment.l()).f4453h.getClass();
                                                ((w46) mainFragment.l()).f4453h.getClass();
                                                ((w46) mainFragment.l()).f4453h.b = mainFragment.J();
                                                ContinuousWatchView2 continuousWatchView3 = mainFragment.w;
                                                if (continuousWatchView3 != null) {
                                                    FrameLayout frameLayout = ((k8) mainFragment.k()).u;
                                                    frameLayout.getClass();
                                                    ContinueBook continueBook = continuousWatchData.getContinueBook();
                                                    ds5 viewLifecycleOwner = mainFragment.getViewLifecycleOwner();
                                                    viewLifecycleOwner.getClass();
                                                    continuousWatchView3.w(frameLayout, continueBook, viewLifecycleOwner);
                                                }
                                            } else {
                                                ContinuousWatchView2 continuousWatchView4 = mainFragment.w;
                                                if (continuousWatchView4 != null) {
                                                    continuousWatchView4.u();
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        yz0.p("继续阅读数据异常，exception=", e);
                                    }
                                    break;
                                }
                            }
                            if (mainFragment.w != null) {
                                ((w46) mainFragment.l()).f4453h.getClass();
                                continuousWatchView2 = mainFragment.w;
                                if (continuousWatchView2 != null) {
                                    continuousWatchView2.u();
                                }
                            }
                        } else if (mainFragment.w != null) {
                            ((w46) mainFragment.l()).f4453h.getClass();
                            continuousWatchView2 = mainFragment.w;
                            if (continuousWatchView2 != null) {
                                continuousWatchView2.u();
                            }
                        }
                    }
                }
                break;
            default:
                String str = (String) obj;
                LinkedHashSet linkedHashSet3 = MainFragment.L;
                str.getClass();
                if (str.length() > 0) {
                    int i4 = RewardWebActivity.H;
                    Context contextRequireContext = mainFragment.requireContext();
                    contextRequireContext.getClass();
                    w34.A(contextRequireContext, new d0(str, 6));
                }
                break;
        }
        return Unit.a;
    }
}
