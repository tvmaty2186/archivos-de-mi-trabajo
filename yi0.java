package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.common.vote.v2.VoteCurrentRankingFragment;
import com.newleaf.app.android.victor.common.vote.v2.VoteHistoryFragment;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment;
import com.newleaf.app.android.victor.library.bean.NewMyListTabInfo;
import com.newleaf.app.android.victor.library.fragment.MyListBooksFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yi0 extends q2b {
    public final /* synthetic */ int r = 1;
    public final List s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi0(Fragment fragment, List list) {
        super(fragment);
        fragment.getClass();
        list.getClass();
        fragment.getClass();
        this.s = list;
    }

    @Override // defpackage.q14
    public boolean b(long j) {
        switch (this.r) {
            case 2:
                ArrayList arrayList = (ArrayList) this.s;
                if (arrayList != null && arrayList.isEmpty()) {
                    return false;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        return false;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    String tabKey = ((NewMyListTabInfo) obj).getTabKey();
                    if (tabKey == null) {
                        tabKey = "";
                    }
                    long jCharAt = 1125899906842597L;
                    for (int i3 = 0; i3 < tabKey.length(); i3++) {
                        jCharAt = (jCharAt * 31) + ((long) tabKey.charAt(i3));
                    }
                    if (jCharAt == j) {
                        return true;
                    }
                }
                break;
            default:
                return super.b(j);
        }
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        int i3 = this.r;
        List list = this.s;
        switch (i3) {
            case 0:
                iq4 iq4Var = (iq4) CollectionsKt.R(i2, list);
                TagRecommendFragment tagRecommendFragment = new TagRecommendFragment();
                Bundle bundle = new Bundle();
                bundle.putString("tagId", iq4Var != null ? iq4Var.getId() : null);
                tagRecommendFragment.setArguments(bundle);
                return tagRecommendFragment;
            case 1:
                try {
                    h6a h6aVar = (h6a) CollectionsKt.R(i2, list);
                    Integer numValueOf = h6aVar != null ? Integer.valueOf(h6aVar.a) : null;
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        return new VoteCurrentRankingFragment();
                    }
                    if (numValueOf != null && numValueOf.intValue() == 3) {
                        return new VoteHistoryFragment();
                    }
                    if (numValueOf != null && numValueOf.intValue() == 2) {
                        return new VotePreviousWinsFragment();
                    }
                    return new Fragment();
                } catch (Exception e) {
                    e.fillInStackTrace();
                    return new Fragment();
                }
            default:
                NewMyListTabInfo newMyListTabInfo = (NewMyListTabInfo) CollectionsKt.R(i2, (ArrayList) list);
                String tabKey = newMyListTabInfo != null ? newMyListTabInfo.getTabKey() : null;
                if (tabKey == null) {
                    tabKey = "";
                }
                int iHashCode = tabKey.hashCode();
                if (iHashCode != 49586) {
                    if (iHashCode != 50547) {
                        MyListBooksFragment myListBooksFragment = new MyListBooksFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("my_list_books_tab", tabKey);
                        myListBooksFragment.setArguments(bundle2);
                        return myListBooksFragment;
                    }
                    MyListBooksFragment myListBooksFragment2 = new MyListBooksFragment();
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("my_list_books_tab", tabKey);
                    myListBooksFragment2.setArguments(bundle3);
                    return myListBooksFragment2;
                }
                if (tabKey.equals("200")) {
                    return new NewMyListWatchListFragment();
                }
                return new NewMyListSavedFragment();
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        switch (this.r) {
            case 0:
                return this.s.size();
            case 1:
                return this.s.size();
            default:
                return ((ArrayList) this.s).size();
        }
    }

    @Override // defpackage.q14, androidx.recyclerview.widget.q
    public long getItemId(int i2) {
        switch (this.r) {
            case 2:
                String tabKey = ((NewMyListTabInfo) ((ArrayList) this.s).get(i2)).getTabKey();
                if (tabKey == null) {
                    tabKey = "";
                }
                long jCharAt = 1125899906842597L;
                for (int i3 = 0; i3 < tabKey.length(); i3++) {
                    jCharAt = (jCharAt * 31) + ((long) tabKey.charAt(i3));
                }
                return jCharAt;
            default:
                return super.getItemId(i2);
        }
    }

    public void i(int i2) {
        ArrayList arrayList = (ArrayList) this.s;
        e05 it = cd1.g(arrayList).iterator();
        while (it.c) {
            int iNextInt = it.nextInt();
            Fragment fragmentH = (iNextInt < 0 || iNextInt >= arrayList.size()) ? null : h(iNextInt);
            NewMyListSavedFragment newMyListSavedFragment = fragmentH instanceof NewMyListSavedFragment ? (NewMyListSavedFragment) fragmentH : null;
            if (newMyListSavedFragment != null && newMyListSavedFragment.f2113i != i2) {
                newMyListSavedFragment.f2113i = i2;
                if (newMyListSavedFragment.getView() != null) {
                    v layoutManager = ((b14) newMyListSavedFragment.k()).q.getLayoutManager();
                    GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                    if (gridLayoutManager != null) {
                        gridLayoutManager.I(i2);
                    }
                    ((b14) newMyListSavedFragment.k()).q.invalidateItemDecorations();
                    q adapter = ((b14) newMyListSavedFragment.k()).q.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi0(BeforeCompleteRecommendDialog beforeCompleteRecommendDialog, ArrayList arrayList) {
        super(beforeCompleteRecommendDialog);
        arrayList.getClass();
        this.s = arrayList;
    }

    public yi0(NewMyListFragment newMyListFragment) {
        super(newMyListFragment);
        this.s = new ArrayList();
    }
}
