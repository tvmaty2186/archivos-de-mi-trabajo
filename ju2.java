package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.applovin.impl.b2;
import com.applovin.impl.c2;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.l;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.google.common.collect.ImmutableList;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallRankDetail;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.HallSecondChannelTabViewV2;
import io.bidmachine.media3.ui.PlayerControlView;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ju2 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ju2(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, RecyclerView recyclerView, lu2 lu2Var, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2) {
        this.a = 0;
        this.b = baseRecyclerViewRootViewHolder;
        this.d = recyclerView;
        this.e = lu2Var;
        this.c = baseRecyclerViewRootViewHolder2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rf4 rf4Var;
        int i2 = this.a;
        int i3 = -1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj2;
                lu2 lu2Var = (lu2) obj;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) obj3;
                int bindingAdapterPosition = ((BaseRecyclerViewRootViewHolder) obj4).getBindingAdapterPosition();
                if (bindingAdapterPosition == -1) {
                    return;
                }
                q adapter = recyclerView.getAdapter();
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                if (observableListMultiTypeAdapter == null) {
                    return;
                }
                Object objR = CollectionsKt.R(bindingAdapterPosition, observableListMultiTypeAdapter.getItems());
                HallRankDetail hallRankDetail = objR instanceof HallRankDetail ? (HallRankDetail) objR : null;
                if (hallRankDetail == null || hallRankDetail.isSelect()) {
                    return;
                }
                HallRankDetail hallRankDetailB = lu2.b(baseRecyclerViewRootViewHolder);
                if (hallRankDetailB != null) {
                    v layoutManager = ((RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rlv_rank_list)).getLayoutManager();
                    Parcelable parcelableOnSaveInstanceState = layoutManager != null ? layoutManager.onSaveInstanceState() : null;
                    c cVar = lu2Var.b;
                    int shelfId = hallRankDetailB.getShelfId();
                    String title = hallRankDetailB.getTitle();
                    cVar.getClass();
                    if (shelfId <= 0 || title == null || title.length() == 0) {
                        rv.B("DiscoverViewModel updateCacheRankData error shelfId=" + shelfId + " tabName=" + title);
                    } else {
                        HashMap map = (HashMap) cVar.q.get(shelfId);
                        if (map != null && (rf4Var = (rf4) map.get(title)) != null) {
                            rf4Var.b = parcelableOnSaveInstanceState;
                        }
                    }
                }
                Iterator<T> it = observableListMultiTypeAdapter.getItems().iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        if (i3 >= 0) {
                            observableListMultiTypeAdapter.notifyItemChanged(i3, Boolean.TRUE);
                        }
                        observableListMultiTypeAdapter.notifyItemChanged(bindingAdapterPosition, Boolean.TRUE);
                        lu2Var.e(baseRecyclerViewRootViewHolder, hallRankDetail);
                        return;
                    }
                    Object next = it.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (next instanceof HallRankDetail) {
                        HallRankDetail hallRankDetail2 = (HallRankDetail) next;
                        if (hallRankDetail2.isSelect() && i4 != bindingAdapterPosition) {
                            i3 = i4;
                        }
                        hallRankDetail2.setSelect(i4 == bindingAdapterPosition);
                    }
                    i4 = i5;
                }
                break;
            case 1:
                HallSecondChannelTabViewV2 hallSecondChannelTabViewV2 = (HallSecondChannelTabViewV2) obj3;
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = (ObservableListMultiTypeAdapter) obj2;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = (BaseRecyclerViewRootViewHolder) obj4;
                iq4 iq4Var = (iq4) obj;
                ObservableArrayList observableArrayList = hallSecondChannelTabViewV2.e;
                int size = observableArrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    T t = observableArrayList.get(i6);
                    i6++;
                    iq4 iq4Var2 = (iq4) t;
                    iq4Var2.setItemSelect(Intrinsics.b(iq4Var2, iq4Var));
                }
                observableListMultiTypeAdapter2.notifyItemRangeChanged(0, observableListMultiTypeAdapter2.getItemCount(), "hall_second_tab_v2_state");
                View view2 = baseRecyclerViewRootViewHolder2.itemView;
                view2.getClass();
                hallSecondChannelTabViewV2.smoothScrollBy(view2.getLeft() - ((hallSecondChannelTabViewV2.getWidth() - view2.getWidth()) / 2), 0);
                int bindingAdapterPosition2 = baseRecyclerViewRootViewHolder2.getBindingAdapterPosition();
                Integer numValueOf = bindingAdapterPosition2 != -1 ? Integer.valueOf(bindingAdapterPosition2) : null;
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    Function1<Integer, Unit> selectAction = hallSecondChannelTabViewV2.getSelectAction();
                    if (selectAction != null) {
                        selectAction.invoke(Integer.valueOf(iIntValue));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                dx7 dx7Var = (dx7) obj4;
                uga ugaVar = (uga) obj2;
                cx7 cx7Var = (cx7) obj;
                rf3 rf3Var = (rf3) ((uu7) obj3);
                if (rf3Var.s(29)) {
                    pb2 pb2VarR = rf3Var.r();
                    pb2VarR.getClass();
                    nb2 nb2Var = new nb2(pb2VarR);
                    hha hhaVar = new hha(ugaVar, ImmutableList.of(Integer.valueOf(cx7Var.b)));
                    uga ugaVar2 = hhaVar.a;
                    nb2Var.a(ugaVar2.c);
                    nb2Var.s.put(ugaVar2, hhaVar);
                    nb2Var.d(cx7Var.a.b.c);
                    rf3Var.L(new pb2(nb2Var));
                    dx7Var.e(cx7Var.c);
                    ((PlayerControlView) dx7Var.k).k.dismiss();
                    return;
                }
                return;
            case 3:
                p11 p11Var = (p11) obj4;
                sd9 sd9Var = (sd9) obj3;
                td9 td9Var = (td9) obj2;
                sd9 sd9Var2 = (sd9) obj;
                if (ji1.t()) {
                    return;
                }
                MultiTypeAdapter adapter2 = p11Var.getAdapter();
                adapter2.getClass();
                rd9 rd9Var = (rd9) adapter2;
                int position = p11Var.getPosition(sd9Var);
                Object objR2 = CollectionsKt.R(position, rd9Var.getItems());
                od9 od9Var = objR2 instanceof od9 ? (od9) objR2 : null;
                pd9 pd9Var = rd9Var.f4036i;
                if (od9Var == null || pd9Var == null) {
                    return;
                }
                View view3 = sd9Var2.itemView;
                view3.getClass();
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c cVar2 = td9Var.b;
                HallBookBean hallBookBean = od9Var.b;
                String book_id = hallBookBean.getBook_id();
                if (book_id != null) {
                    String str = !StringsKt.V(book_id) ? book_id : null;
                    if (str == null) {
                        return;
                    }
                    int i7 = cVar2.n;
                    int i8 = pd9Var.f3875h;
                    int i9 = pd9Var.b;
                    String strK = ji1.k(i8 + 1, i9, position + 1, String.valueOf(i7));
                    com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                    String book_id2 = hallBookBean.getBook_id();
                    int i10 = pd9Var.b;
                    String t_book_id = hallBookBean.getT_book_id();
                    boolean z = hallBookBean.getBook_type() == 2;
                    BookMarkInfo book_mark = hallBookBean.getBook_mark();
                    Integer numValueOf2 = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
                    String report = hallBookBean.getReport();
                    Integer numQ = cVar2.q();
                    com.newleaf.app.android.victor.report.kissreport.c.j(cVar3, "discover", book_id2, null, null, i10, 0, t_book_id, null, strK, z, numValueOf2, report, null, "", numQ != null ? numQ.intValue() : 0, i7, cVar2.s(), 4236);
                    if (od9Var.d && !od9Var.e) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(hallBookBean.getBook_id(), i9, strK, hallBookBean.getReport()));
                        return;
                    }
                    Context context = view3.getContext();
                    context.getClass();
                    FragmentActivity fragmentActivityC = goa.c(context);
                    if (fragmentActivityC == null) {
                        return;
                    }
                    cVar2.R = new Pair(str, pd9Var.a);
                    int book_type = hallBookBean.getBook_type();
                    int i11 = pd9Var.b;
                    StartPlay start_play = hallBookBean.getStart_play();
                    String report2 = hallBookBean.getReport();
                    Integer numQ2 = cVar2.q();
                    a.f(fragmentActivityC, str, book_type, null, null, "discover", false, i11, strK, start_play, null, null, report2, false, numQ2 != null ? numQ2.intValue() : 0, i7, cVar2.s(), null, null, null, null, false, true, 266582364);
                    return;
                }
                return;
            case 4:
                dx7 dx7Var2 = (dx7) obj4;
                a0a a0aVar = (a0a) obj;
                sf3 sf3Var = (sf3) ((tu7) obj3);
                qb2 qb2VarT = sf3Var.t();
                qb2VarT.getClass();
                ob2 ob2Var = new ob2(qb2VarT);
                iha ihaVar = new iha((vga) obj2, ImmutableList.of(Integer.valueOf(a0aVar.b)));
                vga vgaVar = ihaVar.a;
                ob2Var.a(vgaVar.c);
                ob2Var.y.put(vgaVar, ihaVar);
                ob2Var.e(a0aVar.a.b.c);
                sf3Var.P(new qb2(ob2Var));
                dx7Var2.e(a0aVar.c);
                ((StyledPlayerControlView) dx7Var2.k).k.dismiss();
                return;
            case 5:
                ((b2) obj4).a((b) obj3, (l) obj2, (Activity) obj, view);
                return;
            default:
                ((c2) obj4).a((b) obj3, (l) obj2, (Activity) obj, view);
                return;
        }
    }

    public /* synthetic */ ju2(HallSecondChannelTabViewV2 hallSecondChannelTabViewV2, ObservableListMultiTypeAdapter observableListMultiTypeAdapter, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, iq4 iq4Var) {
        this.a = 1;
        this.c = hallSecondChannelTabViewV2;
        this.d = observableListMultiTypeAdapter;
        this.b = baseRecyclerViewRootViewHolder;
        this.e = iq4Var;
    }

    public /* synthetic */ ju2(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
