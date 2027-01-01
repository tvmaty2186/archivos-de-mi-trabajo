package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nq2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w7b b;
    public final /* synthetic */ QuickMultiTypeViewHolder2 c;

    public /* synthetic */ nq2(w7b w7bVar, QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2, int i2) {
        this.a = i2;
        this.b = w7bVar;
        this.c = quickMultiTypeViewHolder2;
    }

    public final void a(int i2, View view) {
        int bs_id;
        int i3;
        w7b w7bVar;
        ArrayList<HallBannerInfo> banners;
        UserTestGroupInfo userTestGroupInfo;
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        HallBookShelf hallBookShelf;
        int i4 = this.a;
        w7b w7bVar2 = this.b;
        QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2 = this.c;
        switch (i4) {
            case 0:
                qq2 qq2Var = (qq2) quickMultiTypeViewHolder2;
                c cVar = qq2Var.b;
                BannerRecyclerView bannerRecyclerView = ((a95) w7bVar2).q;
                bannerRecyclerView.getClass();
                Object tag = bannerRecyclerView.getTag(R.id.list_auto_player_video);
                HallBookShelf hallBookShelf2 = tag instanceof HallBookShelf ? (HallBookShelf) tag : null;
                if (hallBookShelf2 != null) {
                    cVar.k = i2;
                    bs_id = hallBookShelf2.getBs_id();
                } else {
                    bs_id = 0;
                }
                l lVar = xxa.a;
                lVar.getClass();
                try {
                    UserInfo userInfoB = lVar.B();
                    if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
                        userTestGroupInfo = null;
                    } else {
                        int size = test_group.size();
                        int i5 = 0;
                        do {
                            if (i5 >= size) {
                                userTestGroupInfo2 = null;
                                break;
                            } else {
                                userTestGroupInfo2 = test_group.get(i5);
                                i5++;
                            }
                        } while (!"HallBannerVideoDisplay".equals(userTestGroupInfo2.getName()));
                        userTestGroupInfo = userTestGroupInfo2;
                    }
                    i3 = (userTestGroupInfo != null && (group = userTestGroupInfo.getGroup()) != null) ? Integer.parseInt(group) : 0;
                    break;
                } catch (Exception unused) {
                }
                if (r32.f() != 0 && i3 == 1 && view != null) {
                    DataBinderMapperImpl dataBinderMapperImpl = z02.a;
                    while (true) {
                        if (view != null) {
                            w7bVar = (w7b) view.getTag(R.id.dataBinding);
                            if (w7bVar != null) {
                                break;
                            }
                            Object tag2 = view.getTag();
                            if (tag2 instanceof String) {
                                String str = (String) tag2;
                                if (str.startsWith(TtmlNode.TAG_LAYOUT) && str.endsWith("_0")) {
                                    char cCharAt = str.charAt(6);
                                    int iIndexOf = str.indexOf(47, 7);
                                    if (cCharAt == '/') {
                                        if (iIndexOf == -1) {
                                        }
                                    } else if (cCharAt == '-' && iIndexOf != -1 && str.indexOf(47, iIndexOf + 1) == -1) {
                                    }
                                }
                            }
                            Object parent = view.getParent();
                            view = parent instanceof View ? (View) parent : null;
                        }
                        w7bVar = null;
                        break;
                    }
                    h65 h65Var = (h65) w7bVar;
                    if (h65Var != null) {
                        ExoTextureView exoTextureView = h65Var.D;
                        exoTextureView.getClass();
                        Object tag3 = exoTextureView.getTag(R.id.list_auto_player_video);
                        HallBannerInfo hallBannerInfo = tag3 instanceof HallBannerInfo ? (HallBannerInfo) tag3 : null;
                        if (hallBannerInfo != null) {
                            qq2.b(qq2Var, hallBannerInfo, bs_id, exoTextureView);
                            Object objFirstOrNull = CollectionsKt.firstOrNull(cVar.f2035i);
                            if ((objFirstOrNull instanceof mf4) && (banners = ((mf4) objFirstOrNull).b.getBanners()) != null) {
                                int i6 = i2 + 1;
                                int i7 = i6 < banners.size() ? i6 : 0;
                                if (i2 != i7) {
                                    Lazy lazy = qg4.a;
                                    HallBannerInfo hallBannerInfo2 = (HallBannerInfo) CollectionsKt.R(i7, banners);
                                    qg4.a(hallBannerInfo2 != null ? hallBannerInfo2.getPlay_url() : null, null);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                uq2 uq2Var = (uq2) quickMultiTypeViewHolder2;
                BannerRecyclerView bannerRecyclerView2 = ((b95) w7bVar2).q;
                bannerRecyclerView2.getClass();
                Object tag4 = bannerRecyclerView2.getTag(R.id.list_auto_player_video);
                hallBookShelf = tag4 instanceof HallBookShelf ? (HallBookShelf) tag4 : null;
                if (hallBookShelf != null) {
                    uq2Var.b.k = i2;
                    hallBookShelf.getBs_id();
                }
                break;
            default:
                vq2 vq2Var = (vq2) quickMultiTypeViewHolder2;
                BannerRecyclerView bannerRecyclerView3 = ((c95) w7bVar2).q;
                bannerRecyclerView3.getClass();
                Object tag5 = bannerRecyclerView3.getTag(R.id.list_auto_player_video);
                hallBookShelf = tag5 instanceof HallBookShelf ? (HallBookShelf) tag5 : null;
                if (hallBookShelf != null) {
                    vq2Var.b.k = i2;
                    hallBookShelf.getBs_id();
                }
                break;
        }
    }
}
