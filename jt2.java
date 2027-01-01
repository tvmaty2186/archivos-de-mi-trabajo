package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c0;
import com.bumptech.glide.a;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jt2 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ int a;
    public final c b;
    public Pair c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt2(int i2, ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_discover_staggered_grid_simple_image_layout);
        this.a = i2;
        cVar.getClass();
        switch (i2) {
            case 1:
                super(ds5Var, R.layout.item_discover_staggered_grid_simple_image_v2_layout);
                this.b = cVar;
                this.d = r32.f() != 0;
                break;
            default:
                this.b = cVar;
                this.d = r32.f() != 0;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x023f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0241  */
    /* JADX WARN: Code duplicated, block: B:118:0x0246  */
    /* JADX WARN: Code duplicated, block: B:143:0x028c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    public final void a(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, gg4 gg4Var) {
        String pic;
        String playlistId;
        BannerJumpParam jump_param;
        String id;
        BannerJumpParam jump_param2;
        String playlistId2;
        BannerJumpParam jump_param3;
        String playlistId3;
        String pic2;
        String str;
        String playlistId4;
        BannerJumpParam jump_param4;
        String id2;
        BannerJumpParam jump_param5;
        String playlistId5;
        BannerJumpParam jump_param6;
        String playlistId6;
        int i2 = this.a;
        boolean z = this.d;
        c cVar = this.b;
        switch (i2) {
            case 0:
                Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
                baseRecyclerViewRootViewHolder.getClass();
                gg4Var.getClass();
                super.onBindViewHolder(baseRecyclerViewRootViewHolder, gg4Var);
                int i3 = cVar.n;
                cVar.s();
                ImageView imageView = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_book_poster);
                HallBookBean hallBookBean = gg4Var.b;
                HallBannerInfo hallPic = hallBookBean.getHallPic();
                SeriesCombineInfo playList = hallBookBean.getPlayList();
                boolean z2 = xxa.a.h0() && (playList != null || (hallPic != null && hallPic.getJump_type() == 2 && hallPic.getApp_page() == 15 && (jump_param3 = hallPic.getJump_param()) != null && (playlistId3 = jump_param3.getPlaylistId()) != null && playlistId3.length() > 0));
                if (z2) {
                    if (playList != null && (pic = playList.getPic()) != null) {
                        if (StringsKt.V(pic)) {
                            pic = null;
                        }
                        if (pic == null) {
                            if (hallPic != null) {
                                pic = hallPic.getPic();
                            } else {
                                pic = null;
                            }
                        }
                    } else if (hallPic != null) {
                        pic = hallPic.getPic();
                    } else {
                        pic = null;
                    }
                } else if (hallPic != null) {
                    pic = hallPic.getPic();
                } else {
                    pic = null;
                }
                boolean z3 = z2 || (hallPic != null && hallPic.getJump_type() == 2 && hallPic.getApp_page() == 15 && (jump_param2 = hallPic.getJump_param()) != null && (playlistId2 = jump_param2.getPlaylistId()) != null && playlistId2.length() > 0);
                if (z2) {
                    playlistId = (playList == null || (id = playList.getId()) == null) ? null : StringsKt.x0(id).toString();
                    if (playlistId == null) {
                        playlistId = "";
                    }
                } else {
                    playlistId = (hallPic == null || (jump_param = hallPic.getJump_param()) == null) ? null : jump_param.getPlaylistId();
                    if (playlistId == null) {
                        playlistId = "";
                    }
                }
                if (pic == null || pic.length() == 0) {
                    Set set = x94.a;
                    Pair pair = this.c;
                    x94.f(numValueOf, imageView, pair, new ImageProcessOptions(pair != null ? (Integer) pair.getFirst() : null, null, null, 6, null), 1436);
                } else if (!d.o(pic, ".gif", true)) {
                    f6c.A(imageView, pic, numValueOf, null, null, this.c, false, null, 7864);
                } else if (z) {
                    Set set2 = x94.a;
                    x94.k(pic, imageView, R.drawable.icon_poster_default, R.drawable.icon_poster_default, this.c);
                } else {
                    wg0 wg0VarL = ((wu8) a.e(imageView).h().S(pic).u(R.drawable.icon_poster_default)).l(R.drawable.icon_poster_default);
                    wg0VarL.getClass();
                    wu8 wu8Var = (wu8) wg0VarL;
                    Pair pair2 = this.c;
                    if (pair2 != null) {
                    }
                    wu8Var.M(imageView);
                }
                String str2 = gg4Var.c + SubSlotAdStatusManager.SPLIT_S + playlistId;
                if (z3 && cVar.p.add(str2)) {
                    ql4.K("show", 2, gg4Var.l, i3, gg4Var.c, "discover", playlistId, 0, null, 784, null);
                }
                goa.n(new gr1(12, this, baseRecyclerViewRootViewHolder), baseRecyclerViewRootViewHolder.itemView);
                ((ThreadPoolExecutor) ss2.a.getValue()).execute(new s20(gg4Var, i3, 5));
                break;
            default:
                Integer numValueOf2 = Integer.valueOf(R.drawable.icon_poster_default);
                baseRecyclerViewRootViewHolder.getClass();
                gg4Var.getClass();
                super.onBindViewHolder(baseRecyclerViewRootViewHolder, gg4Var);
                int i4 = cVar.n;
                cVar.s();
                ImageView imageView2 = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_book_poster);
                HallBookBean hallBookBean2 = gg4Var.b;
                HallBannerInfo hallPic2 = hallBookBean2.getHallPic();
                SeriesCombineInfo playList2 = hallBookBean2.getPlayList();
                boolean z4 = xxa.a.h0() && (playList2 != null || (hallPic2 != null && hallPic2.getJump_type() == 2 && hallPic2.getApp_page() == 15 && (jump_param6 = hallPic2.getJump_param()) != null && (playlistId6 = jump_param6.getPlaylistId()) != null && playlistId6.length() > 0));
                if (z4) {
                    if (playList2 != null && (pic2 = playList2.getPic()) != null) {
                        if (StringsKt.V(pic2)) {
                            pic2 = null;
                        }
                        if (pic2 == null) {
                            if (hallPic2 != null) {
                                pic2 = hallPic2.getPic();
                            } else {
                                str = null;
                            }
                        }
                    } else if (hallPic2 != null) {
                        pic2 = hallPic2.getPic();
                    } else {
                        str = null;
                    }
                    str = pic2;
                } else if (hallPic2 != null) {
                    pic2 = hallPic2.getPic();
                    str = pic2;
                } else {
                    str = null;
                }
                boolean z5 = z4 || (hallPic2 != null && hallPic2.getJump_type() == 2 && hallPic2.getApp_page() == 15 && (jump_param5 = hallPic2.getJump_param()) != null && (playlistId5 = jump_param5.getPlaylistId()) != null && playlistId5.length() > 0);
                if (z4) {
                    playlistId4 = (playList2 == null || (id2 = playList2.getId()) == null) ? null : StringsKt.x0(id2).toString();
                    if (playlistId4 == null) {
                        playlistId4 = "";
                    }
                } else {
                    playlistId4 = (hallPic2 == null || (jump_param4 = hallPic2.getJump_param()) == null) ? null : jump_param4.getPlaylistId();
                    if (playlistId4 == null) {
                        playlistId4 = "";
                    }
                }
                if (str == null || str.length() == 0) {
                    Set set3 = x94.a;
                    Pair pair3 = this.c;
                    x94.f(numValueOf2, imageView2, pair3, new ImageProcessOptions(pair3 != null ? (Integer) pair3.getFirst() : null, null, null, 6, null), 1436);
                } else if (!d.o(str, ".gif", true)) {
                    f6c.A(imageView2, str, numValueOf2, null, null, this.c, false, null, 7864);
                } else if (z) {
                    Set set4 = x94.a;
                    x94.k(str, imageView2, R.drawable.icon_poster_default, R.drawable.icon_poster_default, this.c);
                } else {
                    wg0 wg0VarL2 = ((wu8) a.e(imageView2).h().S(str).u(R.drawable.icon_poster_default)).l(R.drawable.icon_poster_default);
                    wg0VarL2.getClass();
                    wu8 wu8Var2 = (wu8) wg0VarL2;
                    Pair pair4 = this.c;
                    if (pair4 != null) {
                    }
                    wu8Var2.M(imageView2);
                }
                String str3 = gg4Var.c + SubSlotAdStatusManager.SPLIT_S + playlistId4;
                if (z5 && cVar.p.add(str3)) {
                    ql4.K("show", 2, gg4Var.l, i4, gg4Var.c, "discover", playlistId4, 0, null, 784, null);
                }
                goa.n(new gr1(13, this, baseRecyclerViewRootViewHolder), baseRecyclerViewRootViewHolder.itemView);
                ((ThreadPoolExecutor) ss2.a.getValue()).execute(new s20(gg4Var, i4, 5));
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        switch (this.a) {
            case 0:
                a((BaseRecyclerViewRootViewHolder) c0Var, (gg4) obj);
                break;
            default:
                a((BaseRecyclerViewRootViewHolder) c0Var, (gg4) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2 = this.a;
        layoutInflater.getClass();
        viewGroup.getClass();
        switch (i2) {
            case 0:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
                int iC = hf4.c(hf4.g(), hf4.d(), hf4.f());
                ViewGroup.LayoutParams layoutParams = ((ImageView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.iv_book_poster)).getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (iC * 224) / 169;
                }
                this.c = new Pair(Integer.valueOf(iC), Integer.valueOf((iC * 224) / 169));
                return baseRecyclerViewRootViewHolderOnCreateViewHolder;
            default:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder2 = super.onCreateViewHolder(layoutInflater, viewGroup);
                int iC2 = hf4.c(hf4.g(), z69.a(8.0f), z69.a(4.0f));
                int i3 = (iC2 * 236) / 177;
                ViewGroup.LayoutParams layoutParams2 = ((ImageView) baseRecyclerViewRootViewHolderOnCreateViewHolder2.view(R.id.iv_book_poster)).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i3;
                }
                this.c = new Pair(Integer.valueOf(iC2), Integer.valueOf(i3));
                return baseRecyclerViewRootViewHolderOnCreateViewHolder2;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    public final /* bridge */ /* synthetic */ void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, Object obj) {
        switch (this.a) {
            case 0:
                a(baseRecyclerViewRootViewHolder, (gg4) obj);
                break;
            default:
                a(baseRecyclerViewRootViewHolder, (gg4) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final /* bridge */ /* synthetic */ c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                break;
        }
        return onCreateViewHolder(layoutInflater, viewGroup);
    }
}
