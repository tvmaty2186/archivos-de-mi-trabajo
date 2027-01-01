package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ns extends o04 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ns(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.o04
    public void a(w wVar, Fragment fragment) {
        switch (this.a) {
            case 0:
                fragment.getClass();
                os osVar = (os) this.b;
                osVar.c.post(new z4(osVar, 11));
                break;
        }
    }

    @Override // defpackage.o04
    public void b(w wVar, Fragment fragment) {
        View view;
        ViewGroup viewGroup;
        Function1<String, Unit> onReceiveJsMsg;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                fragment.getClass();
                ((os) obj).d(null);
                break;
            case 1:
                fragment.getClass();
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) obj;
                if (fragment == lotteryFloatingView.G && !lotteryFloatingView.M && (view = fragment.getView()) != null && (viewGroup = (ViewGroup) view.findViewById(R.id.fl_container)) != null) {
                    IntRange intRangeJ = jg8.j(0, viewGroup.getChildCount());
                    ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
                    e05 it = intRangeJ.iterator();
                    while (it.c) {
                        arrayList.add(viewGroup.getChildAt(it.nextInt()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        if (obj2 instanceof EarnRewardWebView) {
                            arrayList2.add(obj2);
                        }
                    }
                    EarnRewardWebView earnRewardWebView = (EarnRewardWebView) CollectionsKt.firstOrNull(arrayList2);
                    if (earnRewardWebView != null && lotteryFloatingView.I != earnRewardWebView && (onReceiveJsMsg = earnRewardWebView.getOnReceiveJsMsg()) != null) {
                        lotteryFloatingView.I = earnRewardWebView;
                        earnRewardWebView.setDisableTouchEvent(true);
                        earnRewardWebView.setFocusable(false);
                        earnRewardWebView.setFocusableInTouchMode(false);
                        earnRewardWebView.setRendererGoneListener(new r55(13, earnRewardWebView.getMWebClient().getOnRendererGone(), lotteryFloatingView));
                        earnRewardWebView.setOnReceiveJsMsg(new wd0(lotteryFloatingView, 15, earnRewardWebView, onReceiveJsMsg));
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    @Override // defpackage.o04
    public void d(w wVar, Fragment fragment, View view) {
        TabType tabType;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                fragment.getClass();
                view.getClass();
                ((os) obj).d(null);
                break;
            case 2:
                MainFragment mainFragment = (MainFragment) obj;
                fragment.getClass();
                view.getClass();
                if (!(fragment instanceof DialogFragment)) {
                    LinkedHashSet linkedHashSet = MainFragment.L;
                    Fragment parentFragment = fragment;
                    while (true) {
                        if (parentFragment.getParentFragment() == null || parentFragment.getParentFragment() == mainFragment) {
                            if (parentFragment.getParentFragment() == mainFragment) {
                                TabType[] tabTypeArrValues = TabType.values();
                                int length = tabTypeArrValues.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        TabType tabType2 = tabTypeArrValues[i3];
                                        if (Intrinsics.b(parentFragment.getTag(), MainFragment.S(tabType2))) {
                                            tabType = tabType2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            }
                            if (tabType == null) {
                                view.post(new m91(fragment, view, tabType, mainFragment, 11));
                                break;
                            }
                        } else {
                            parentFragment = parentFragment.getParentFragment();
                            if (parentFragment == null) {
                            }
                        }
                        tabType = null;
                        if (tabType == null) {
                            view.post(new m91(fragment, view, tabType, mainFragment, 11));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.o04
    public void e(w wVar, Fragment fragment) {
        switch (this.a) {
            case 0:
                fragment.getClass();
                ((os) this.b).d(fragment);
                break;
        }
    }
}
