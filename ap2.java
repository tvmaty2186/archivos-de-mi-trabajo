package defpackage;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.VipEntryBannerInfo;
import com.newleaf.app.android.victor.bean.VipEntryInfoResp;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment$observe$lambda$10$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment$observe$lambda$11$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment$observe$lambda$18$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment$observe$lambda$19$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment$onViewCreated$lambda$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment$onViewCreated$lambda$0$$inlined$withOnResumed$2;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.a;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import com.newleaf.app.android.victor.manager.o;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ap2 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverContentFragment b;

    public /* synthetic */ ap2(DiscoverContentFragment discoverContentFragment, int i2) {
        this.a = i2;
        this.b = discoverContentFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        String str;
        Object obj2;
        VipEntryBannerInfo vipBanner;
        ArrayList<HallBookShelf> lists;
        HallBookShelf hallBookShelf;
        ArrayList<HallBookShelf> lists2;
        Object obj3;
        Object obj4;
        int i2 = this.a;
        int ui_style = 0;
        DiscoverContentFragment discoverContentFragment = this.b;
        switch (i2) {
            case 0:
                qs7 qs7Var = (qs7) obj;
                c cVar = (c) discoverContentFragment.l();
                String str2 = qs7Var.a;
                Integer num = qs7Var.d;
                Pair pair = cVar.R;
                if (pair != null && Intrinsics.b(pair.getFirst(), str2)) {
                    cVar.R = null;
                    str = (String) pair.getSecond();
                } else {
                    str = null;
                }
                if (!qs7Var.e || ((c) discoverContentFragment.l()).f2035i.isEmpty()) {
                    rv.S("DiscoverContentFragment", "EVENT_EXIT_PLAYER  exitScene=" + qs7Var.c + "  bookType=" + num + "  lifecycleState=" + discoverContentFragment.getLifecycle().b());
                    if (num.intValue() == 4) {
                        ki1.C(b.a(discoverContentFragment), null, null, new DiscoverContentFragment$onViewCreated$lambda$0$$inlined$withOnResumed$1(discoverContentFragment, null, discoverContentFragment), 3);
                    }
                    ki1.C(b.a(discoverContentFragment), null, null, new DiscoverContentFragment$onViewCreated$lambda$0$$inlined$withOnResumed$2(discoverContentFragment, null, discoverContentFragment, str), 3);
                } else {
                    ((c) discoverContentFragment.l()).H = true;
                }
                break;
            case 1:
                if (((c) discoverContentFragment.l()).y((String) obj)) {
                    ki1.C(b.a(discoverContentFragment), null, null, new DiscoverContentFragment$observe$lambda$11$$inlined$withOnResumed$1(discoverContentFragment, null, discoverContentFragment), 3);
                }
                break;
            case 2:
                ((c) discoverContentFragment.l()).k();
                break;
            case 3:
                ((c) discoverContentFragment.l()).k();
                break;
            case 4:
                ((c) discoverContentFragment.l()).k();
                break;
            case 5:
                c cVar2 = (c) discoverContentFragment.l();
                ObservableArrayList observableArrayList = cVar2.f2035i;
                try {
                    if (cVar2.t()) {
                        int size = observableArrayList.size();
                        int i3 = 0;
                        do {
                            if (i3 >= size) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = observableArrayList.get(i3);
                                i3++;
                            }
                        } while (!(obj2 instanceof sg4));
                        if (obj2 == null && !observableArrayList.isEmpty()) {
                            HallResponse hallResponse = cVar2.C;
                            if (((hallResponse == null || (lists2 = hallResponse.getLists()) == null) ? 0 : lists2.size()) <= 1) {
                                break;
                            } else {
                                HallResponse hallResponse2 = cVar2.C;
                                if (hallResponse2 != null && (lists = hallResponse2.getLists()) != null && (hallBookShelf = (HallBookShelf) CollectionsKt.firstOrNull(lists)) != null) {
                                    ui_style = hallBookShelf.getUi_style();
                                }
                                Lazy lazy = o.a;
                                VipEntryInfoResp vipEntryInfoResp = o.b;
                                vipBanner = vipEntryInfoResp != null ? vipEntryInfoResp.getVipBanner() : null;
                                if (vipBanner != null && c.E(ui_style)) {
                                    a aVar = ip2.a;
                                    if (a.l(vipBanner)) {
                                        a.k(observableArrayList, vipBanner);
                                        if (!o.c) {
                                            a.p(vipBanner.getPopupOrder());
                                            o.c = true;
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 6:
                c cVar3 = (c) discoverContentFragment.l();
                ObservableArrayList observableArrayList2 = cVar3.f2035i;
                try {
                    if (!cVar3.t()) {
                        break;
                    } else {
                        int size2 = observableArrayList2.size();
                        do {
                            if (ui_style >= size2) {
                                obj3 = null;
                                break;
                            } else {
                                obj3 = observableArrayList2.get(ui_style);
                                ui_style++;
                            }
                        } while (!(obj3 instanceof sg4));
                        Lazy lazy2 = o.a;
                        VipEntryInfoResp vipEntryInfoResp2 = o.b;
                        vipBanner = vipEntryInfoResp2 != null ? vipEntryInfoResp2.getVipBanner() : null;
                        if (obj3 != null && vipBanner != null) {
                            ((sg4) obj3).a = vipBanner;
                            int iIndexOf = observableArrayList2.indexOf(obj3);
                            if (iIndexOf >= 0 && iIndexOf < observableArrayList2.size()) {
                                try {
                                    q adapter = ((xz3) discoverContentFragment.k()).s.getAdapter();
                                    if (adapter != null) {
                                        adapter.notifyItemChanged(iIndexOf, Boolean.TRUE);
                                    }
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                                Unit unit = Unit.a;
                                break;
                            }
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (discoverContentFragment.isAdded()) {
                    if (!bool.booleanValue()) {
                        ki1.C(b.a(discoverContentFragment), null, null, new DiscoverContentFragment$observe$lambda$18$$inlined$withOnResumed$1(discoverContentFragment, null, discoverContentFragment), 3);
                    } else {
                        c cVar4 = (c) discoverContentFragment.l();
                        ObservableArrayList observableArrayList3 = cVar4.f2035i;
                        try {
                            if (!observableArrayList3.isEmpty()) {
                                int size3 = observableArrayList3.size();
                                do {
                                    if (ui_style >= size3) {
                                        obj4 = null;
                                        break;
                                    } else {
                                        obj4 = observableArrayList3.get(ui_style);
                                        ui_style++;
                                    }
                                } while (!(obj4 instanceof tg4));
                                tg4 tg4Var = obj4 instanceof tg4 ? (tg4) obj4 : null;
                                if (tg4Var != null) {
                                    cVar4.O = tg4Var;
                                    cVar4.I(tg4Var);
                                } else {
                                    cVar4.O = null;
                                }
                            }
                        } catch (Exception e4) {
                            yz0.n(e4, "removeAndCacheWatchHistoryShelf  exception=", cVar4.B);
                            return;
                        }
                    }
                }
                break;
            case 8:
                Boolean bool2 = (Boolean) obj;
                if (discoverContentFragment.isAdded()) {
                    ki1.C(b.a(discoverContentFragment), null, null, new DiscoverContentFragment$observe$lambda$19$$inlined$withOnResumed$1(discoverContentFragment, null, discoverContentFragment), 3);
                }
                rv.S("DiscoverContentFragment", "isOpen=" + bool2 + " ");
                break;
            case 9:
                ed9 ed9Var = (ed9) obj;
                boolean zIsAdded = discoverContentFragment.isAdded();
                LinkedHashMap linkedHashMap = discoverContentFragment.t;
                if (zIsAdded && discoverContentFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    ObservableArrayList observableArrayList4 = ((c) discoverContentFragment.l()).f2035i;
                    if (observableArrayList4 == null || !observableArrayList4.isEmpty()) {
                        int size4 = observableArrayList4.size();
                        while (ui_style < size4) {
                            T t = observableArrayList4.get(ui_style);
                            ui_style++;
                            if (t instanceof zq2) {
                                if (ed9Var.a) {
                                    linkedHashMap.clear();
                                    discoverContentFragment.K(RefreshScene.OTHER);
                                } else {
                                    for (PlayListCollectItem playListCollectItem : ed9Var.b) {
                                        String playListId = playListCollectItem.getPlayListId();
                                        if (playListId == null) {
                                            playListId = "";
                                        }
                                        String string = StringsKt.x0(playListId).toString();
                                        if (string.length() > 0) {
                                            linkedHashMap.put(string, playListCollectItem);
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 10:
                String str3 = (String) obj;
                if (discoverContentFragment.isAdded() && discoverContentFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    discoverContentFragment.I(str3, true);
                    break;
                }
                break;
            case 11:
                String str4 = (String) obj;
                if (discoverContentFragment.isAdded() && discoverContentFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    discoverContentFragment.I(str4, false);
                    break;
                }
                break;
            case 12:
                discoverContentFragment.P();
                DiscoverContentFragment.O(discoverContentFragment, 0, obj, 1);
                break;
            default:
                if (((c) discoverContentFragment.l()).y((String) obj)) {
                    ki1.C(b.a(discoverContentFragment), null, null, new DiscoverContentFragment$observe$lambda$10$$inlined$withOnResumed$1(discoverContentFragment, null, discoverContentFragment), 3);
                }
                break;
        }
    }
}
