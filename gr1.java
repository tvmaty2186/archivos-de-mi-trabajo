package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.ContinueBook;
import com.newleaf.app.android.victor.hall.bean.ContinueWatchBookInfo;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.viewmodel.g;
import com.newleaf.app.android.victor.hall.discover.viewmodel.i;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity;
import com.newleaf.app.android.victor.login.email.EmailSignUpActivity;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import com.newleaf.app.android.victor.login.phone.dialog.CountryRegionDialog;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RetainRewardBean;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog;
import com.newleaf.app.android.victor.profile.preference.DiscoverPreferenceDialog;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.search.SearchActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gr1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gr1(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x037e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0469  */
    /* JADX WARN: Code duplicated, block: B:188:0x046c A[PHI: r9
      0x046c: PHI (r9v36 java.lang.String) = (r9v33 java.lang.String), (r9v42 java.lang.String) binds: [B:194:0x047d, B:186:0x0467] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:262:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:263:0x05c8 A[PHI: r9
      0x05c8: PHI (r9v21 java.lang.String) = (r9v18 java.lang.String), (r9v27 java.lang.String) binds: [B:269:0x05d9, B:261:0x05c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:314:0x06dd A[PHI: r1
      0x06dd: PHI (r1v51 ds5) = (r1v50 ds5), (r1v54 ds5) binds: [B:311:0x06cc, B:313:0x06db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:339:0x075b A[PHI: r1
      0x075b: PHI (r1v44 ds5) = (r1v43 ds5), (r1v47 ds5) binds: [B:336:0x074a, B:338:0x0759] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList<FilterTagInfo> list;
        w wVar;
        w wVarH;
        w wVar2;
        w wVarH2;
        String playlistId;
        BannerJumpParam jump_param;
        String str;
        int i2;
        String id;
        BannerJumpParam jump_param2;
        String playlistId2;
        BannerJumpParam jump_param3;
        String playlistId3;
        String playlistId4;
        BannerJumpParam jump_param4;
        String str2;
        int i3;
        String id2;
        BannerJumpParam jump_param5;
        String playlistId5;
        BannerJumpParam jump_param6;
        String playlistId6;
        i iVar;
        List<Object> convertList;
        List<Object> convertList2;
        String book_id;
        boolean z = false;
        e6 e6Var = null;
        switch (this.a) {
            case 0:
                ContinueWatchCardView continueWatchCardView = (ContinueWatchCardView) this.b;
                ContinueWatchBookInfo continueWatchBookInfo = (ContinueWatchBookInfo) this.c;
                boolean z2 = ContinueWatchCardView.C;
                continueWatchCardView.s();
                Context context = continueWatchCardView.getContext();
                context.getClass();
                String bookId = continueWatchBookInfo.getBookId();
                int bookType = continueWatchBookInfo.getBookType();
                String chapterId = continueWatchBookInfo.getChapterId();
                int i4 = continueWatchCardView.u;
                a.f(context, bookId, bookType, chapterId, null, "for_you", false, i4, ji1.j(1, i4, -1), null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870232);
                continueWatchCardView.u("click");
                return Unit.a;
            case 1:
                ContinuousWatchView2 continuousWatchView2 = (ContinuousWatchView2) this.b;
                ContinueBook continueBook = (ContinueBook) this.c;
                int i5 = ContinuousWatchView2.M;
                aa4.g = true;
                continuousWatchView2.setVisibility(8);
                Function0 function0 = continuousWatchView2.closeClick;
                if (function0 != null) {
                    function0.invoke();
                }
                String book_id2 = continueBook.getBook_id();
                if (book_id2 == null) {
                    book_id2 = "";
                }
                String chapter_id = continueBook.getChapter_id();
                if (chapter_id == null) {
                    chapter_id = "";
                }
                l8c.s(aa4.f, continueBook.getRead_progress(), "close", book_id2, chapter_id);
                return Unit.a;
            case 2:
                CountryRegionDialog countryRegionDialog = (CountryRegionDialog) this.b;
                kt1 kt1Var = (kt1) this.c;
                s8a s8aVar = countryRegionDialog.f2133i;
                if (s8aVar != null) {
                    s8aVar.invoke(kt1Var);
                }
                countryRegionDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 3:
                w42 w42Var = (w42) this.b;
                dm2 dm2Var = (dm2) this.c;
                SimpleBookInfo simpleBookInfo = w42Var.m;
                CollectBookEntity collectBookEntity = new CollectBookEntity();
                CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                String book_id3 = simpleBookInfo.getBook_id();
                Lazy lazy = qy9.a;
                if (book_id3 == null) {
                    book_id3 = "";
                }
                collectBookEntity.setKey(companion.getKey(book_id3));
                collectBookEntity.setBookId(simpleBookInfo.getBook_id());
                Integer book_type = simpleBookInfo.getBook_type();
                collectBookEntity.setBookType(book_type != null ? book_type.intValue() : 1);
                collectBookEntity.setTBookId(simpleBookInfo.getT_book_id());
                collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                collectBookEntity.setBookTitle(simpleBookInfo.getBook_name());
                collectBookEntity.setBookPic(simpleBookInfo.getBook_pic());
                collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                collectBookEntity.setIsSyncNetwork(false);
                Integer is_collect = w42Var.m.getIs_collect();
                boolean z3 = is_collect != null && is_collect.intValue() == 0;
                String str3 = lt8.a.a;
                net.a.b(collectBookEntity, z3, "", -1, "main_scene", str3 == null ? "" : str3, null, 0, 0, "goto_story", w42Var.p, null, 4736);
                Integer is_collect2 = w42Var.m.getIs_collect();
                if (is_collect2 != null && is_collect2.intValue() == 0) {
                    w42Var.m.set_collect(1);
                    dm2Var.t.setImageResource(R.drawable.icon_item_video_collect_40);
                } else {
                    w42Var.m.set_collect(0);
                    dm2Var.t.setImageResource(R.drawable.icon_item_video_collect_empty);
                }
                return Unit.a;
            case 4:
                x42 x42Var = (x42) this.b;
                dm2 dm2Var2 = (dm2) this.c;
                SimpleBookInfo simpleBookInfo2 = x42Var.l;
                CollectBookEntity collectBookEntity2 = new CollectBookEntity();
                CollectRepository companion2 = CollectRepository.INSTANCE.getInstance();
                String book_id4 = simpleBookInfo2.getBook_id();
                Lazy lazy2 = qy9.a;
                if (book_id4 == null) {
                    book_id4 = "";
                }
                collectBookEntity2.setKey(companion2.getKey(book_id4));
                collectBookEntity2.setBookId(simpleBookInfo2.getBook_id());
                Integer book_type2 = simpleBookInfo2.getBook_type();
                collectBookEntity2.setBookType(book_type2 != null ? book_type2.intValue() : 1);
                collectBookEntity2.setTBookId(simpleBookInfo2.getT_book_id());
                collectBookEntity2.setUserId(String.valueOf(xxa.a.z()));
                collectBookEntity2.setBookTitle(simpleBookInfo2.getBook_name());
                collectBookEntity2.setBookPic(simpleBookInfo2.getBook_pic());
                collectBookEntity2.setLastRead(System.currentTimeMillis() / 1000);
                collectBookEntity2.setIsSyncNetwork(false);
                Integer is_collect3 = x42Var.l.getIs_collect();
                boolean z4 = is_collect3 != null && is_collect3.intValue() == 0;
                String str4 = lt8.a.a;
                net.a.b(collectBookEntity2, z4, "", -1, "chap_play_scene", str4 == null ? "" : str4, null, 0, 0, "goto_story_v2", x42Var.o, null, 4736);
                Integer is_collect4 = x42Var.l.getIs_collect();
                if (is_collect4 != null && is_collect4.intValue() == 0) {
                    x42Var.l.set_collect(1);
                    dm2Var2.t.setImageResource(R.drawable.icon_item_video_collect_40);
                } else {
                    x42Var.l.set_collect(0);
                    dm2Var2.t.setImageResource(R.drawable.icon_item_video_collect_empty);
                }
                return Unit.a;
            case 5:
                yz3 yz3Var = (yz3) this.b;
                DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) this.c;
                String currentData = yz3Var.u.getCurrentData();
                int i6 = SearchActivity.J;
                FragmentActivity fragmentActivityRequireActivity = discoverFirstChannelFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                Intent intent = new Intent(fragmentActivityRequireActivity, (Class<?>) SearchActivity.class);
                intent.putExtra("page_from", "discover");
                intent.putExtra("default_key", currentData);
                fragmentActivityRequireActivity.startActivity(intent);
                return Unit.a;
            case 6:
                zq2 zq2Var = (zq2) this.b;
                w9b w9bVar = (w9b) this.c;
                c.S(lt8.a, "main_scene", "more", null, null, null, zq2Var.b.getBs_id(), 92);
                int i7 = SeriesSecondActivity.G;
                Context context2 = w9bVar.r.getContext();
                context2.getClass();
                HallBookShelf hallBookShelf = zq2Var.b;
                String bookshelf_name = hallBookShelf.getBookshelf_name();
                if (bookshelf_name == null) {
                    bookshelf_name = "";
                }
                int i8 = zq2Var.c;
                int bs_id = hallBookShelf.getBs_id();
                int i9 = zq2Var.d;
                int batchId = hallBookShelf.getBatchId();
                String lastPlayListId = hallBookShelf.getLastPlayListId();
                bs8.k(context2, bookshelf_name, bs_id, i8, i9, batchId, lastPlayListId == null ? "" : lastPlayListId);
                return Unit.a;
            case 7:
                cr2 cr2Var = (cr2) this.b;
                w9b w9bVar2 = (w9b) this.c;
                c.S(lt8.a, "main_scene", "more", null, null, null, cr2Var.b.getBs_id(), 92);
                int i10 = SeriesSecondActivity.G;
                Context context3 = w9bVar2.r.getContext();
                context3.getClass();
                HallBookShelf hallBookShelf2 = cr2Var.b;
                String bookshelf_name2 = hallBookShelf2.getBookshelf_name();
                if (bookshelf_name2 == null) {
                    bookshelf_name2 = "";
                }
                int i11 = cr2Var.c;
                int bs_id2 = hallBookShelf2.getBs_id();
                int i12 = cr2Var.d;
                int batchId2 = hallBookShelf2.getBatchId();
                String lastPlayListId2 = hallBookShelf2.getLastPlayListId();
                bs8.k(context3, bookshelf_name2, bs_id2, i11, i12, batchId2, lastPlayListId2 == null ? "" : lastPlayListId2);
                return Unit.a;
            case 8:
                s38 s38Var = (s38) this.b;
                com.newleaf.app.android.victor.dialog.c cVar = (com.newleaf.app.android.victor.dialog.c) this.c;
                q adapter = s38Var.s.getAdapter();
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                if (observableListMultiTypeAdapter != null) {
                    ObservableArrayList observableArrayList = cVar.e;
                    int size = observableArrayList.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), Boolean.TRUE);
                            break;
                        }
                        T t = observableArrayList.get(i13);
                        i13++;
                        DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) t;
                        if (discoverCategoryInfo != null && (list = discoverCategoryInfo.getList()) != null) {
                            int size2 = list.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i15 < size2) {
                                FilterTagInfo filterTagInfo = list.get(i15);
                                i15++;
                                int i16 = i14 + 1;
                                if (i14 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                filterTagInfo.setSelect(i14 == 0);
                                i14 = i16;
                            }
                        }
                    }
                }
                return Unit.a;
            case 9:
                DiscoverCategoryInfo discoverCategoryInfo2 = (DiscoverCategoryInfo) this.b;
                y75 y75Var = (y75) this.c;
                try {
                    discoverCategoryInfo2.setExpand(!discoverCategoryInfo2.isExpand());
                    boolean zIsExpand = discoverCategoryInfo2.isExpand();
                    ImageView imageView = y75Var.q;
                    if (zIsExpand) {
                        imageView.setRotation(180.0f);
                    } else {
                        imageView.setRotation(0.0f);
                    }
                    y75Var.s.setIsExpand(discoverCategoryInfo2.isExpand());
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 10:
                or2 or2Var = (or2) this.b;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) this.c;
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar2 = or2Var.b;
                Object objR = CollectionsKt.R(or2Var.getPosition(baseRecyclerViewRootViewHolder), or2Var.getAdapter().getItems());
                g gVar = objR instanceof g ? (g) objR : null;
                if (gVar != null) {
                    ds5 mLifecycleOwner = or2Var.getMLifecycleOwner();
                    if (mLifecycleOwner == null || (wVarH = goa.h(mLifecycleOwner)) == null) {
                        Context context4 = baseRecyclerViewRootViewHolder.itemView.getContext();
                        context4.getClass();
                        FragmentActivity fragmentActivityC = goa.c(context4);
                        w supportFragmentManager = fragmentActivityC != null ? fragmentActivityC.getSupportFragmentManager() : null;
                        if (supportFragmentManager != null) {
                            wVar = supportFragmentManager;
                        }
                    } else {
                        wVar = wVarH;
                    }
                    ds5 mLifecycleOwner2 = or2Var.getMLifecycleOwner();
                    if (mLifecycleOwner2 == null) {
                        Context context5 = baseRecyclerViewRootViewHolder.itemView.getContext();
                        context5.getClass();
                        mLifecycleOwner2 = goa.c(context5);
                        if (mLifecycleOwner2 != null) {
                            int i17 = cVar2.n;
                            Context context6 = baseRecyclerViewRootViewHolder.itemView.getContext();
                            context6.getClass();
                            com.newleaf.app.android.victor.hall.series.a.a(context6, wVar, mLifecycleOwner2, gVar.c, gVar.d, i17, cVar2.s(), gVar.g());
                        }
                    } else {
                        int i18 = cVar2.n;
                        Context context7 = baseRecyclerViewRootViewHolder.itemView.getContext();
                        context7.getClass();
                        com.newleaf.app.android.victor.hall.series.a.a(context7, wVar, mLifecycleOwner2, gVar.c, gVar.d, i18, cVar2.s(), gVar.g());
                    }
                }
                return Unit.a;
            case 11:
                or2 or2Var2 = (or2) this.b;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = (BaseRecyclerViewRootViewHolder) this.c;
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar3 = or2Var2.b;
                Object objR2 = CollectionsKt.R(or2Var2.getPosition(baseRecyclerViewRootViewHolder2), or2Var2.getAdapter().getItems());
                g gVar2 = objR2 instanceof g ? (g) objR2 : null;
                if (gVar2 != null) {
                    ds5 mLifecycleOwner3 = or2Var2.getMLifecycleOwner();
                    if (mLifecycleOwner3 == null || (wVarH2 = goa.h(mLifecycleOwner3)) == null) {
                        Context context8 = baseRecyclerViewRootViewHolder2.itemView.getContext();
                        context8.getClass();
                        FragmentActivity fragmentActivityC2 = goa.c(context8);
                        w supportFragmentManager2 = fragmentActivityC2 != null ? fragmentActivityC2.getSupportFragmentManager() : null;
                        if (supportFragmentManager2 != null) {
                            wVar2 = supportFragmentManager2;
                        }
                    } else {
                        wVar2 = wVarH2;
                    }
                    ds5 mLifecycleOwner4 = or2Var2.getMLifecycleOwner();
                    if (mLifecycleOwner4 == null) {
                        Context context9 = baseRecyclerViewRootViewHolder2.itemView.getContext();
                        context9.getClass();
                        mLifecycleOwner4 = goa.c(context9);
                        if (mLifecycleOwner4 != null) {
                            int i19 = cVar3.n;
                            Context context10 = baseRecyclerViewRootViewHolder2.itemView.getContext();
                            context10.getClass();
                            com.newleaf.app.android.victor.hall.series.a.a(context10, wVar2, mLifecycleOwner4, gVar2.c, gVar2.d, i19, cVar3.s(), gVar2.g());
                        }
                    } else {
                        int i110 = cVar3.n;
                        Context context11 = baseRecyclerViewRootViewHolder2.itemView.getContext();
                        context11.getClass();
                        com.newleaf.app.android.victor.hall.series.a.a(context11, wVar2, mLifecycleOwner4, gVar2.c, gVar2.d, i110, cVar3.s(), gVar2.g());
                    }
                }
                return Unit.a;
            case 12:
                jt2 jt2Var = (jt2) this.b;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder3 = (BaseRecyclerViewRootViewHolder) this.c;
                int position = jt2Var.getPosition(baseRecyclerViewRootViewHolder3);
                if (position == -1) {
                    return Unit.a;
                }
                Object objR3 = CollectionsKt.R(position, jt2Var.getAdapter().getItems());
                gg4 gg4Var = objR3 instanceof gg4 ? (gg4) objR3 : null;
                if (gg4Var == null) {
                    return Unit.a;
                }
                int i20 = gg4Var.c;
                HallBookBean hallBookBean = gg4Var.b;
                HallBannerInfo hallPic = hallBookBean.getHallPic();
                SeriesCombineInfo playList = hallBookBean.getPlayList();
                Object[] objArr = xxa.a.h0() && (playList != null || (hallPic != null && hallPic.getJump_type() == 2 && hallPic.getApp_page() == 15 && (jump_param3 = hallPic.getJump_param()) != null && (playlistId3 = jump_param3.getPlaylistId()) != null && playlistId3.length() > 0));
                if (objArr != false || (hallPic != null && hallPic.getJump_type() == 2 && hallPic.getApp_page() == 15 && (jump_param2 = hallPic.getJump_param()) != null && (playlistId2 = jump_param2.getPlaylistId()) != null && playlistId2.length() > 0)) {
                    z = true;
                }
                if (objArr == true) {
                    playlistId = (playList == null || (id = playList.getId()) == null) ? null : StringsKt.x0(id).toString();
                    if (playlistId == null) {
                        str = "";
                    } else {
                        str = playlistId;
                    }
                } else {
                    playlistId = (hallPic == null || (jump_param = hallPic.getJump_param()) == null) ? null : jump_param.getPlaylistId();
                    if (playlistId == null) {
                        str = "";
                    } else {
                        str = playlistId;
                    }
                }
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar4 = jt2Var.b;
                int i21 = cVar4.n;
                String strS = cVar4.s();
                if (hallPic == null && objArr != true) {
                    return Unit.a;
                }
                if (!z || objArr == true) {
                    i2 = i21;
                } else {
                    ql4.K("click", 2, gg4Var.l, i21, gg4Var.c, "discover", str, 0, null, 784, null);
                    i2 = i21;
                }
                String str5 = str;
                if (objArr == true) {
                    Context context12 = baseRecyclerViewRootViewHolder3.itemView.getContext();
                    context12.getClass();
                    ju1.H(context12, gg4Var, str5, i2, strS);
                    if (hallPic != null) {
                        lt8.a.p0("pic", gg4Var.a + 1, i20, hallPic);
                    }
                    return Unit.a;
                }
                if (hallPic == null) {
                    return Unit.a;
                }
                int i22 = gg4Var.c;
                int i23 = gg4Var.d + 1;
                int i24 = gg4Var.a + 1;
                StartPlay start_play = hallBookBean.getStart_play();
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                com.newleaf.app.android.victor.common.i.a(hallPic, i22, null, null, i23, i24, i2, start_play, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, "waterFallImage", null, gg4Var.l, i2, strS, null, null, 100380);
                lt8.a.p0("pic", gg4Var.a + 1, i20, hallPic);
                return Unit.a;
            case 13:
                jt2 jt2Var2 = (jt2) this.b;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder4 = (BaseRecyclerViewRootViewHolder) this.c;
                int position2 = jt2Var2.getPosition(baseRecyclerViewRootViewHolder4);
                if (position2 == -1) {
                    return Unit.a;
                }
                Object objR4 = CollectionsKt.R(position2, jt2Var2.getAdapter().getItems());
                gg4 gg4Var2 = objR4 instanceof gg4 ? (gg4) objR4 : null;
                if (gg4Var2 == null) {
                    return Unit.a;
                }
                int i25 = gg4Var2.c;
                HallBookBean hallBookBean2 = gg4Var2.b;
                HallBannerInfo hallPic2 = hallBookBean2.getHallPic();
                SeriesCombineInfo playList2 = hallBookBean2.getPlayList();
                Object[] objArr2 = xxa.a.h0() && (playList2 != null || (hallPic2 != null && hallPic2.getJump_type() == 2 && hallPic2.getApp_page() == 15 && (jump_param6 = hallPic2.getJump_param()) != null && (playlistId6 = jump_param6.getPlaylistId()) != null && playlistId6.length() > 0));
                if (objArr2 != false || (hallPic2 != null && hallPic2.getJump_type() == 2 && hallPic2.getApp_page() == 15 && (jump_param5 = hallPic2.getJump_param()) != null && (playlistId5 = jump_param5.getPlaylistId()) != null && playlistId5.length() > 0)) {
                    z = true;
                }
                if (objArr2 == true) {
                    playlistId4 = (playList2 == null || (id2 = playList2.getId()) == null) ? null : StringsKt.x0(id2).toString();
                    if (playlistId4 == null) {
                        str2 = "";
                    } else {
                        str2 = playlistId4;
                    }
                } else {
                    playlistId4 = (hallPic2 == null || (jump_param4 = hallPic2.getJump_param()) == null) ? null : jump_param4.getPlaylistId();
                    if (playlistId4 == null) {
                        str2 = "";
                    } else {
                        str2 = playlistId4;
                    }
                }
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar5 = jt2Var2.b;
                int i26 = cVar5.n;
                String strS2 = cVar5.s();
                if (hallPic2 == null && objArr2 != true) {
                    return Unit.a;
                }
                if (!z || objArr2 == true) {
                    i3 = i26;
                } else {
                    ql4.K("click", 2, gg4Var2.l, i26, gg4Var2.c, "discover", str2, 0, null, 784, null);
                    i3 = i26;
                }
                String str6 = str2;
                if (objArr2 == true) {
                    Context context13 = baseRecyclerViewRootViewHolder4.itemView.getContext();
                    context13.getClass();
                    ju1.H(context13, gg4Var2, str6, i3, strS2);
                    if (hallPic2 != null) {
                        lt8.a.p0("pic", gg4Var2.a + 1, i25, hallPic2);
                    }
                    return Unit.a;
                }
                if (hallPic2 == null) {
                    return Unit.a;
                }
                int i27 = gg4Var2.c;
                int i28 = gg4Var2.d + 1;
                int i29 = gg4Var2.a + 1;
                StartPlay start_play2 = hallBookBean2.getStart_play();
                BookMarkInfo book_mark2 = hallBookBean2.getBook_mark();
                com.newleaf.app.android.victor.common.i.a(hallPic2, i27, null, null, i28, i29, i3, start_play2, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, "waterFallImage", null, gg4Var2.l, i3, strS2, null, null, 100380);
                lt8.a.p0("pic", gg4Var2.a + 1, i25, hallPic2);
                return Unit.a;
            case 14:
                qt2 qt2Var = (qt2) this.b;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.c;
                int position3 = qt2Var.getPosition(holder);
                if (position3 == -1) {
                    iVar = null;
                } else {
                    Object objR5 = CollectionsKt.R(position3, qt2Var.getAdapter().getItems());
                    if (objR5 instanceof i) {
                        iVar = (i) objR5;
                    } else {
                        iVar = null;
                    }
                }
                if (iVar != null) {
                    SeriesCombineInfo playList3 = iVar.b.getPlayList();
                    String id3 = playList3 != null ? playList3.getId() : null;
                    String string = StringsKt.x0(id3 != null ? id3 : "").toString();
                    Context context14 = holder.itemView.getContext();
                    context14.getClass();
                    com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar6 = qt2Var.a;
                    ju1.H(context14, iVar, string, cVar6.n, cVar6.s());
                }
                return Unit.a;
            case 15:
                jg4 jg4Var = (jg4) this.b;
                ut2 ut2Var = (ut2) this.c;
                com.newleaf.app.android.victor.profile.preference.a.e("entry_click", "discover", Integer.valueOf(jg4Var.c), null, 8);
                PreferenceEntryInfo userPreference = jg4Var.b.getUserPreference();
                if (userPreference != null && (convertList = userPreference.getConvertList()) != null) {
                    List<Object> list2 = convertList.isEmpty() ? null : convertList;
                    if (list2 != null) {
                        w wVar3 = ut2Var.a;
                        String title = userPreference.getTitle();
                        if (title == null) {
                            title = "";
                        }
                        int i30 = jg4Var.c;
                        wVar3.getClass();
                        DiscoverPreferenceDialog discoverPreferenceDialog = new DiscoverPreferenceDialog();
                        discoverPreferenceDialog.setArguments(r32.e(new Pair("preference_title", title), new Pair("shelf_id", Integer.valueOf(i30))));
                        discoverPreferenceDialog.g = list2;
                        if (!wVar3.J && !wVar3.N() && wVar3.D("DiscoverPreferenceDialog") == null) {
                            discoverPreferenceDialog.show(wVar3, "DiscoverPreferenceDialog");
                        }
                    }
                }
                return Unit.a;
            case 16:
                jg4 jg4Var2 = (jg4) this.b;
                vt2 vt2Var = (vt2) this.c;
                com.newleaf.app.android.victor.profile.preference.a.e("entry_click", "discover", Integer.valueOf(jg4Var2.c), null, 8);
                PreferenceEntryInfo userPreference2 = jg4Var2.b.getUserPreference();
                if (userPreference2 != null && (convertList2 = userPreference2.getConvertList()) != null) {
                    List<Object> list3 = convertList2.isEmpty() ? null : convertList2;
                    if (list3 != null) {
                        w wVar4 = vt2Var.a;
                        String title2 = userPreference2.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        int i31 = jg4Var2.c;
                        wVar4.getClass();
                        DiscoverPreferenceDialog discoverPreferenceDialog2 = new DiscoverPreferenceDialog();
                        discoverPreferenceDialog2.setArguments(r32.e(new Pair("preference_title", title2), new Pair("shelf_id", Integer.valueOf(i31))));
                        discoverPreferenceDialog2.g = list3;
                        if (!wVar4.J && !wVar4.N() && wVar4.D("DiscoverPreferenceDialog") == null) {
                            discoverPreferenceDialog2.show(wVar4, "DiscoverPreferenceDialog");
                        }
                    }
                }
                return Unit.a;
            case 17:
                lu2 lu2Var = (lu2) this.b;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder5 = (BaseRecyclerViewRootViewHolder) this.c;
                lu2Var.e(baseRecyclerViewRootViewHolder5, lu2.b(baseRecyclerViewRootViewHolder5));
                return Unit.a;
            case 18:
                com.newleaf.app.android.victor.download.c cVar7 = (com.newleaf.app.android.victor.download.c) this.b;
                String str7 = (String) this.c;
                i93 i93Var = cVar7.a;
                str7.getClass();
                j8c j8cVar = (j8c) i93Var.b;
                j8cVar.getClass();
                e6 e6Var2 = (e6) ((ConcurrentHashMap) j8cVar.a).remove(str7);
                if (e6Var2 != null) {
                    ((ConcurrentHashMap) j8cVar.b).remove(Integer.valueOf(e6Var2.c), e6Var2);
                    e6Var = e6Var2;
                }
                if (e6Var != null) {
                    int i32 = e6Var.c;
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(i32, "cancel taskId=", " ", i93.M(e6Var.a)));
                    try {
                        fd7.c().a.a(e6Var.b);
                    } catch (Throwable th) {
                        j8cVar.A(e6Var);
                        zy5.a.f("CMSRN-DownloadEngine", "cancel exception taskId=" + i32 + " error=" + th);
                        i93.P(i93Var, e6Var.a, "cancel", "cancel", th, "engine_cancel_exception", Integer.valueOf(i32), 128);
                        throw th;
                    }
                    break;
                } else {
                    zy5.a.f("CMSRN-DownloadEngine", "cancel ignored noActive id=".concat(str7));
                }
                return Unit.a;
            case 19:
                m7 m7Var = (m7) this.b;
                EmailBindingAccountActivity emailBindingAccountActivity = (EmailBindingAccountActivity) this.c;
                int i33 = EmailBindingAccountActivity.F;
                ImageView imageView2 = m7Var.v;
                imageView2.setActivated(!imageView2.isActivated());
                boolean zIsActivated = imageView2.isActivated();
                AppCompatEditText appCompatEditText = m7Var.t;
                if (zIsActivated) {
                    appCompatEditText.setInputType(145);
                    imageView2.setContentDescription(emailBindingAccountActivity.getString(R.string.description_autolock_switch_close));
                } else {
                    appCompatEditText.setInputType(129);
                    imageView2.setContentDescription(emailBindingAccountActivity.getString(R.string.description_autolock_switch_open));
                }
                appCompatEditText.setSelection(appCompatEditText.getEditableText().length());
                return Unit.a;
            case 20:
                r7 r7Var = (r7) this.b;
                EmailLoginActivityV2 emailLoginActivityV2 = (EmailLoginActivityV2) this.c;
                int i34 = EmailLoginActivityV2.F;
                ImageView imageView3 = r7Var.u;
                imageView3.setActivated(!imageView3.isActivated());
                boolean zIsActivated2 = imageView3.isActivated();
                AppCompatEditText appCompatEditText2 = r7Var.s;
                if (zIsActivated2) {
                    appCompatEditText2.setInputType(145);
                    imageView3.setContentDescription(emailLoginActivityV2.getString(R.string.description_autolock_switch_close));
                } else {
                    appCompatEditText2.setInputType(129);
                    imageView3.setContentDescription(emailLoginActivityV2.getString(R.string.description_autolock_switch_open));
                }
                appCompatEditText2.setSelection(appCompatEditText2.getEditableText().length());
                return Unit.a;
            case 21:
                u7 u7Var = (u7) this.b;
                EmailSignUpActivity emailSignUpActivity = (EmailSignUpActivity) this.c;
                int i35 = EmailSignUpActivity.F;
                ImageView imageView4 = u7Var.v;
                imageView4.setActivated(!imageView4.isActivated());
                boolean zIsActivated3 = imageView4.isActivated();
                AppCompatEditText appCompatEditText3 = u7Var.t;
                if (zIsActivated3) {
                    appCompatEditText3.setInputType(145);
                    imageView4.setContentDescription(emailSignUpActivity.getString(R.string.description_autolock_switch_close));
                } else {
                    appCompatEditText3.setInputType(129);
                    imageView4.setContentDescription(emailSignUpActivity.getString(R.string.description_autolock_switch_open));
                }
                appCompatEditText3.setSelection(appCompatEditText3.getEditableText().length());
                return Unit.a;
            case 22:
                zq1 zq1Var = (zq1) this.b;
                String str8 = (String) this.c;
                ca3 ca3Var = (ca3) zq1Var.c;
                if (ca3Var == null) {
                    Enum[] enumArr = (Enum[]) zq1Var.b;
                    ca3Var = new ca3(str8, enumArr.length);
                    for (Enum r0 : enumArr) {
                        ca3Var.j(r0.name(), false);
                    }
                }
                return ca3Var;
            case 23:
                EpisodeVoteDialog episodeVoteDialog = (EpisodeVoteDialog) this.b;
                zjb zjbVar = (zjb) this.c;
                EpisodeVoteFragmentV2 episodeVoteFragmentV2 = episodeVoteDialog.f1930h;
                if (episodeVoteFragmentV2 != null) {
                    episodeVoteFragmentV2.x(zjbVar.q);
                }
                return Unit.a;
            case 24:
                ExitRetainRewardDialog exitRetainRewardDialog = (ExitRetainRewardDialog) this.b;
                RetainRewardBean retainRewardBean = (RetainRewardBean) this.c;
                BaseEpisodeEntity baseEpisodeEntity = exitRetainRewardDialog.m;
                if (baseEpisodeEntity != null) {
                    RecommendBook book = retainRewardBean.getBook();
                    String str9 = (book == null || (book_id = book.getBook_id()) == null) ? "" : book_id;
                    String book_id5 = baseEpisodeEntity.getBook_id();
                    String chapter_id2 = baseEpisodeEntity.getChapter_id();
                    int serial_number = baseEpisodeEntity.getSerial_number();
                    PlayRetainBean playRetainBean = exitRetainRewardDialog.l;
                    com.newleaf.app.android.victor.player.report.a.a("exit", str9, book_id5, chapter_id2, serial_number, ExitRetainRewardDialog.A(playRetainBean != null ? Integer.valueOf(playRetainBean.getType()) : null), retainRewardBean.getReward_num());
                }
                exitRetainRewardDialog.dismissAllowingStateLoss();
                FragmentActivity activity = exitRetainRewardDialog.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            case 25:
                return com.newleaf.app.android.victor.notification.a.a((Context) this.b, (cx3) this.c);
            case 26:
                InteractNewPlayerPanelView interactNewPlayerPanelView = (InteractNewPlayerPanelView) this.b;
                InteractEntity interactEntity = (InteractEntity) this.c;
                xw5 xw5Var = interactNewPlayerPanelView.loadingDialog;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                interactNewPlayerPanelView.h(interactEntity);
                return Unit.a;
            case 27:
                InteractNewPlayerPanelView interactNewPlayerPanelView2 = (InteractNewPlayerPanelView) this.b;
                RecyclerView recyclerView = (RecyclerView) this.c;
                int i36 = InteractNewPlayerPanelView.k;
                interactNewPlayerPanelView2.f("get_coins_click");
                int i37 = EarnRewardsActivity.H;
                Context context15 = recyclerView.getContext();
                context15.getClass();
                mf9.p((AppCompatActivity) context15, "player", 12);
                return Unit.a;
            case 28:
                InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = (InteractNewSubscribeUnlockDialog) this.b;
                y47 y47Var = (y47) this.c;
                InteractEntity interactEntity2 = interactNewSubscribeUnlockDialog.y().s;
                if (interactEntity2 != null) {
                    com.newleaf.app.android.victor.interackPlayer.viewmodel.a.w(interactNewSubscribeUnlockDialog.y(), interactEntity2.getBook_id(), true, new r15(y47Var, 0), 20);
                }
                return Unit.a;
            default:
                return InteractPlayerOptionsView.t((InteractPlayerOptionsView) this.b, (uo4) this.c);
        }
    }
}
