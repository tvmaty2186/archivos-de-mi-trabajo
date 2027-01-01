package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UrlTypeInfo;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jw3 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouNewFragment b;

    public /* synthetic */ jw3(ForYouNewFragment forYouNewFragment, int i2) {
        this.a = i2;
        this.b = forYouNewFragment;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0252  */
    /* JADX WARN: Code duplicated, block: B:105:0x0255  */
    /* JADX WARN: Code duplicated, block: B:107:0x025c  */
    /* JADX WARN: Code duplicated, block: B:111:0x026c  */
    /* JADX WARN: Code duplicated, block: B:113:0x026f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0276  */
    /* JADX WARN: Code duplicated, block: B:119:0x029e  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:129:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:133:0x0309  */
    /* JADX WARN: Code duplicated, block: B:137:0x0394  */
    /* JADX WARN: Code duplicated, block: B:139:0x0397  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:149:0x03be  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:157:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:166:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:172:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:181:0x0415  */
    /* JADX WARN: Code duplicated, block: B:182:0x041a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0431  */
    /* JADX WARN: Code duplicated, block: B:190:0x0436  */
    /* JADX WARN: Code duplicated, block: B:193:0x044a  */
    /* JADX WARN: Code duplicated, block: B:194:0x044f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0458  */
    /* JADX WARN: Code duplicated, block: B:198:0x045d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0468  */
    /* JADX WARN: Code duplicated, block: B:203:0x046b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0470  */
    /* JADX WARN: Code duplicated, block: B:208:0x0482  */
    /* JADX WARN: Code duplicated, block: B:210:0x0485 A[PHI: r15
      0x0485: PHI (r15v36 java.lang.Integer) = (r15v19 java.lang.Integer), (r15v21 java.lang.Integer) binds: [B:209:0x0483, B:216:0x0498] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:211:0x048a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x048c  */
    /* JADX WARN: Code duplicated, block: B:215:0x0497  */
    /* JADX WARN: Code duplicated, block: B:218:0x049b  */
    /* JADX WARN: Code duplicated, block: B:222:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:224:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:230:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:238:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:240:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:241:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:245:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:247:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:248:0x04ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0501  */
    /* JADX WARN: Code duplicated, block: B:252:0x050e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0511  */
    /* JADX WARN: Code duplicated, block: B:255:0x0516  */
    /* JADX WARN: Code duplicated, block: B:258:0x0538  */
    /* JADX WARN: Code duplicated, block: B:261:0x0542  */
    /* JADX WARN: Code duplicated, block: B:263:0x0545  */
    /* JADX WARN: Code duplicated, block: B:266:0x0552  */
    /* JADX WARN: Code duplicated, block: B:268:0x055f  */
    /* JADX WARN: Code duplicated, block: B:269:0x0564  */
    /* JADX WARN: Code duplicated, block: B:275:0x056d  */
    /* JADX WARN: Code duplicated, block: B:279:0x057e  */
    /* JADX WARN: Code duplicated, block: B:285:0x0597  */
    /* JADX WARN: Code duplicated, block: B:286:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:381:0x0568 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x0592 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01df  */
    /* JADX WARN: Code duplicated, block: B:94:0x0217  */
    /* JADX WARN: Code duplicated, block: B:96:0x021d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0230  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String t_book_id;
        String chapter_id;
        String book_id;
        HallBookBean bookInfo;
        HallBookBean hallBookBeanR;
        long jLongValue;
        int i2;
        int iIntValue;
        StartPlay start_play;
        List<String> vtt_lang;
        List<String> vtt_lang2;
        List<TagBean> tag_list;
        List<TagBean> tag_list2;
        int bookGenre;
        Integer numValueOf;
        int bookGenre2;
        int bookSource;
        Integer numValueOf2;
        int bookSource2;
        int count;
        Integer numValueOf3;
        int count2;
        List<BookDetailSeriesItem> list;
        HallBookSeries series;
        SeriesCombineInfo playList;
        ArrayList arrayList;
        SeriesCombineInfo seriesCombineInfoCopy$default;
        HallBookBean hallBookBeanCopy$default;
        String book_id2;
        String t_book_id2;
        String chapter_id2;
        String play_info;
        int like_count;
        Integer numValueOf4;
        int iIntValue2;
        int collect_count;
        Integer numValueOf5;
        int iIntValue3;
        int screen_mode;
        int video_type;
        Integer numValueOf6;
        int video_type2;
        int serial_number;
        Integer numValueOf7;
        int iIntValue4;
        int chapter_index;
        String video_pic;
        int book_type;
        Integer numValueOf8;
        int book_type2;
        float aspectRatio;
        Float fValueOf;
        Float fValueOf2;
        float aspectRatio2;
        float aspectRatio3;
        List<PlayInfo> decodeInfo;
        PlayInfo playInfo;
        Iterator<T> it;
        Object next;
        Iterator<T> it2;
        Object next2;
        PlayInfo playInfo2;
        Integer multiBit;
        int iIntValue5;
        a aVar;
        e5b e5bVar;
        ObservableArrayList observableArrayList;
        ObservableArrayList observableArrayList2;
        switch (this.a) {
            case 0:
                ForYouNewFragment forYouNewFragment = this.b;
                int iIntValue6 = ((Integer) obj).intValue();
                String str = (String) obj2;
                str.getClass();
                HallBookBean hallBookBeanW = forYouNewFragment.w();
                PlayerMoreDialog playerMoreDialog = new PlayerMoreDialog();
                PlayerMoreDialog.A(playerMoreDialog, 0, 0.0f, null, 62);
                playerMoreDialog.g = new jx1(hallBookBeanW, 19);
                playerMoreDialog.f2187h = new qb(forYouNewFragment, playerMoreDialog, hallBookBeanW, iIntValue6, 5);
                playerMoreDialog.f2188i = new pe(forYouNewFragment, hallBookBeanW, playerMoreDialog, str, 6);
                Context context = forYouNewFragment.getContext();
                context.getClass();
                playerMoreDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "PlayerMoreDialog");
                lt8.a.D0("open", "for_you", hallBookBeanW != null ? hallBookBeanW.getSerial_number() : 0, "main_play_scene", (hallBookBeanW == null || (book_id = hallBookBeanW.getBook_id()) == null) ? "" : book_id, hallBookBeanW != null ? Integer.valueOf(hallBookBeanW.getVideo_type()) : null, 10001, (hallBookBeanW == null || (chapter_id = hallBookBeanW.getChapter_id()) == null) ? "" : chapter_id, (hallBookBeanW == null || (t_book_id = hallBookBeanW.getT_book_id()) == null) ? "" : t_book_id);
                return Unit.a;
            default:
                ForYouNewFragment forYouNewFragment2 = this.b;
                SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                seriesCombineBookInfo.getClass();
                f fVar = (f) forYouNewFragment2.l();
                int i3 = fVar.t;
                ObservableArrayList observableArrayList3 = fVar.f2054i;
                HallBookBean hallBookBean = (HallBookBean) CollectionsKt.R(i3, observableArrayList3);
                if (hallBookBean != null && (bookInfo = seriesCombineBookInfo.getBookInfo()) != null) {
                    HallBookBean hallBookBeanR2 = f.r(hallBookBean, hallBookBean.getBook_id(), hallBookBean.getChapter_id());
                    if (hallBookBeanR2 != null) {
                        hallBookBeanR2.set_collect(hallBookBean.getIs_collect());
                        hallBookBeanR2.setCollect_count(hallBookBean.getCollect_count());
                        hallBookBeanR2.set_like(hallBookBean.getIs_like());
                        hallBookBeanR2.setLike_count(hallBookBean.getLike_count());
                    }
                    String resolvedBookId = seriesCombineBookInfo.getResolvedBookId();
                    if (resolvedBookId == null) {
                        hallBookBeanR = null;
                    } else {
                        HallBookBean bookInfo2 = seriesCombineBookInfo.getBookInfo();
                        String chapter_id3 = bookInfo2 != null ? bookInfo2.getChapter_id() : null;
                        if (chapter_id3 == null) {
                            chapter_id3 = "";
                        }
                        hallBookBeanR = f.r(hallBookBean, resolvedBookId, chapter_id3);
                    }
                    HallBookBean hallBookBean2 = hallBookBeanR == null ? bookInfo : hallBookBeanR;
                    int size = hallBookBean.getPlayListDisplayItems().size() - 1;
                    if (size < 0) {
                        size = 0;
                    }
                    int iD = jg8.d(iIntValue7, 0, size);
                    List<SeriesCombineBookInfo> playListDisplayItems = hallBookBean.getPlayListDisplayItems();
                    ArrayList arrayList2 = new ArrayList(dd1.o(playListDisplayItems, 10));
                    Iterator<T> it3 = playListDisplayItems.iterator();
                    int i4 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            StartPlay start_play2 = hallBookBean2.getStart_play();
                            String strM = f.m(hallBookBean2.getBook_title(), hallBookBean.getBook_title());
                            String strM2 = f.m(hallBookBean2.getBook_pic(), hallBookBean.getBook_pic());
                            String strM3 = f.m(hallBookBean2.getSpecial_desc(), hallBookBean.getSpecial_desc());
                            List<String> theme = hallBookBean2.getTheme();
                            List<String> theme2 = hallBookBean.getTheme();
                            if (theme == null) {
                                theme = theme2;
                            }
                            List<String> list2 = theme;
                            int chapter_count = hallBookBean2.getChapter_count();
                            Integer numValueOf9 = Integer.valueOf(chapter_count);
                            if (chapter_count <= 0) {
                                numValueOf9 = null;
                            }
                            int iIntValue8 = numValueOf9 != null ? numValueOf9.intValue() : hallBookBean.getChapter_count();
                            long read_count = hallBookBean2.getRead_count();
                            Long lValueOf = Long.valueOf(read_count);
                            long continueWatchSec = 0;
                            if (read_count <= 0) {
                                lValueOf = null;
                            }
                            long jLongValue2 = lValueOf != null ? lValueOf.longValue() : hallBookBean.getRead_count();
                            long duration = hallBookBean2.getDuration();
                            Long lValueOf2 = Long.valueOf(duration);
                            if (duration <= 0) {
                                lValueOf2 = null;
                            }
                            if (lValueOf2 != null) {
                                jLongValue = lValueOf2.longValue();
                            } else {
                                Long lValueOf3 = start_play2 != null ? Long.valueOf(start_play2.getDuration()) : null;
                                jLongValue = lValueOf3 != null ? lValueOf3.longValue() : hallBookBean.getDuration();
                            }
                            long j = jLongValue;
                            String strM4 = f.m(hallBookBean2.getShare_text(), hallBookBean.getShare_text());
                            String strM5 = f.m(hallBookBean2.getBook_share_url(), hallBookBean.getBook_share_url());
                            int chapter_index2 = hallBookBean2.getChapter_index();
                            Integer numValueOf10 = Integer.valueOf(chapter_index2);
                            if (chapter_index2 <= 0) {
                                numValueOf10 = null;
                            }
                            if (numValueOf10 == null) {
                                Integer numValueOf11 = start_play2 != null ? Integer.valueOf(start_play2.getChapter_index()) : null;
                                if (numValueOf11 != null) {
                                    iIntValue = numValueOf11.intValue();
                                } else {
                                    i2 = 0;
                                }
                                String strM6 = f.m(hallBookBean2.getTrailer_bookshelf_color(), hallBookBean.getTrailer_bookshelf_color());
                                String strM7 = f.m(hallBookBean2.getFree_date(), hallBookBean.getFree_date());
                                if (start_play2 == null) {
                                    start_play = hallBookBean.getStart_play();
                                } else {
                                    start_play = start_play2;
                                }
                                boolean watch_recommend = hallBookBean2.getWatch_recommend();
                                boolean next_chapter_locked = hallBookBean2.getNext_chapter_locked();
                                BookMarkInfo book_mark = hallBookBean2.getBook_mark();
                                RankTag rank_tag = hallBookBean2.getRank_tag();
                                List<Cast> cast = hallBookBean2.getCast();
                                BookMarkInfo continue_watch = hallBookBean2.getContinue_watch();
                                String strM8 = f.m(hallBookBean2.getThumbnail_url(), hallBookBean.getThumbnail_url());
                                vtt_lang = hallBookBean2.getVtt_lang();
                                if (start_play2 != null || (vtt_lang2 = start_play2.getVtt_lang()) == null) {
                                    vtt_lang2 = hallBookBean.getVtt_lang();
                                }
                                if (vtt_lang == null) {
                                    vtt_lang = vtt_lang2;
                                }
                                List<String> list3 = vtt_lang;
                                int leftDays = hallBookBean2.getLeftDays();
                                tag_list = hallBookBean2.getTag_list();
                                tag_list2 = hallBookBean.getTag_list();
                                if (tag_list == null) {
                                    tag_list = tag_list2;
                                }
                                List<TagBean> list4 = tag_list;
                                int item_type = hallBookBean.getItem_type();
                                String strM9 = f.m(hallBookBean2.getRank_level(), hallBookBean.getRank_level());
                                bookGenre = hallBookBean2.getBookGenre();
                                numValueOf = Integer.valueOf(bookGenre);
                                if (bookGenre <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    bookGenre2 = numValueOf.intValue();
                                } else {
                                    bookGenre2 = hallBookBean.getBookGenre();
                                }
                                int i5 = bookGenre2;
                                bookSource = hallBookBean2.getBookSource();
                                numValueOf2 = Integer.valueOf(bookSource);
                                if (bookSource <= 0) {
                                    numValueOf2 = null;
                                }
                                if (numValueOf2 != null) {
                                    bookSource2 = numValueOf2.intValue();
                                } else {
                                    bookSource2 = hallBookBean.getBookSource();
                                }
                                int i6 = bookSource2;
                                String strM10 = f.m(hallBookBean2.getSeriesTitle(), hallBookBean.getSeriesTitle());
                                String strM11 = f.m(hallBookBean2.getSeriesId(), hallBookBean.getSeriesId());
                                count = hallBookBean2.getCount();
                                numValueOf3 = Integer.valueOf(count);
                                if (count <= 0) {
                                    numValueOf3 = null;
                                }
                                if (numValueOf3 != null) {
                                    count2 = numValueOf3.intValue();
                                } else {
                                    count2 = hallBookBean.getCount();
                                }
                                int i7 = count2;
                                list = hallBookBean2.getList();
                                if (list == null) {
                                    list = hallBookBean.getList();
                                }
                                List<BookDetailSeriesItem> list5 = list;
                                series = hallBookBean2.getSeries();
                                if (series == null) {
                                    series = hallBookBean.getSeries();
                                }
                                HallBookSeries hallBookSeries = series;
                                int sortType = hallBookBean.getSortType();
                                String rankListConditions = hallBookBean.getRankListConditions();
                                PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
                                playList = hallBookBean.getPlayList();
                                if (playList != null) {
                                    arrayList = arrayList2;
                                    seriesCombineInfoCopy$default = SeriesCombineInfo.copy$default(playList, null, null, null, null, null, 0L, 0, 0, 0, null, null, null, 0, 0, 0, arrayList, 0, null, null, null, 1015807, null);
                                } else {
                                    arrayList = arrayList2;
                                    seriesCombineInfoCopy$default = null;
                                }
                                ArrayList arrayList3 = arrayList;
                                hallBookBeanCopy$default = HallBookBean.copy$default(hallBookBean2, strM, strM2, strM3, list2, iIntValue8, jLongValue2, null, j, strM4, strM5, i2, 0, 0L, 0, null, 0, strM6, false, false, 0, strM7, false, 0L, 0, 0, start_play, watch_recommend, next_chapter_locked, null, strM9, book_mark, null, 0, 0L, 0, item_type, 0L, null, null, list4, null, 0, null, null, null, null, 0, 0, null, rank_tag, cast, continue_watch, strM8, list3, null, 0, null, leftDays, 0L, null, null, null, 0, i5, i6, strM10, strM11, i7, list5, hallBookSeries, sortType, rankListConditions, userPreference, seriesCombineInfoCopy$default, null, null, null, -1846609856, 2109865847, 7168, null);
                                book_id2 = hallBookBean2.getBook_id();
                                if (StringsKt.V(book_id2)) {
                                    book_id2 = null;
                                }
                                if (book_id2 == null) {
                                    book_id2 = hallBookBean.getBook_id();
                                }
                                hallBookBeanCopy$default.setBook_id(book_id2);
                                t_book_id2 = hallBookBean2.getT_book_id();
                                if (StringsKt.V(t_book_id2)) {
                                    t_book_id2 = null;
                                }
                                if (t_book_id2 == null) {
                                    t_book_id2 = hallBookBean.getT_book_id();
                                }
                                hallBookBeanCopy$default.setT_book_id(t_book_id2);
                                chapter_id2 = hallBookBean2.getChapter_id();
                                if (StringsKt.V(chapter_id2)) {
                                    chapter_id2 = null;
                                }
                                if (chapter_id2 == null) {
                                    if (start_play2 != null || (chapter_id2 = start_play2.getChapter_id()) == null || StringsKt.V(chapter_id2)) {
                                        chapter_id2 = null;
                                    }
                                    if (chapter_id2 == null) {
                                        chapter_id2 = hallBookBean.getChapter_id();
                                    }
                                }
                                hallBookBeanCopy$default.setChapter_id(chapter_id2);
                                play_info = hallBookBean2.getPlay_info();
                                if (play_info != null || StringsKt.V(play_info)) {
                                    play_info = null;
                                }
                                if (play_info == null) {
                                    if (start_play2 != null || (play_info = start_play2.getPlay_info()) == null || StringsKt.V(play_info)) {
                                        play_info = null;
                                    }
                                    if (play_info == null) {
                                        play_info = hallBookBean.getPlay_info();
                                    }
                                }
                                hallBookBeanCopy$default.setPlay_info(play_info);
                                like_count = hallBookBean2.getLike_count();
                                numValueOf4 = Integer.valueOf(like_count);
                                if (like_count <= 1 && hallBookBean2.getIs_like() == 0) {
                                    numValueOf4 = null;
                                }
                                if (numValueOf4 != null) {
                                    iIntValue2 = numValueOf4.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                hallBookBeanCopy$default.setLike_count(iIntValue2);
                                collect_count = hallBookBean2.getCollect_count();
                                numValueOf5 = Integer.valueOf(collect_count);
                                if (collect_count <= 1 && hallBookBean2.getIs_collect() == 0) {
                                    numValueOf5 = null;
                                }
                                if (numValueOf5 != null) {
                                    iIntValue3 = numValueOf5.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                hallBookBeanCopy$default.setCollect_count(iIntValue3);
                                hallBookBeanCopy$default.set_collect(hallBookBean2.getIs_collect());
                                hallBookBeanCopy$default.set_like(hallBookBean2.getIs_like());
                                if (start_play2 != null) {
                                    screen_mode = start_play2.getScreen_mode();
                                } else {
                                    screen_mode = hallBookBean2.getScreen_mode();
                                }
                                hallBookBeanCopy$default.setScreen_mode(screen_mode);
                                if (start_play2 != null) {
                                    video_type2 = start_play2.getVideo_type();
                                } else {
                                    video_type = hallBookBean2.getVideo_type();
                                    numValueOf6 = Integer.valueOf(video_type);
                                    if (video_type <= 0) {
                                        numValueOf6 = null;
                                    }
                                    if (numValueOf6 != null) {
                                        video_type2 = numValueOf6.intValue();
                                    } else {
                                        video_type2 = hallBookBean.getVideo_type();
                                    }
                                }
                                hallBookBeanCopy$default.setVideo_type(video_type2);
                                serial_number = hallBookBean2.getSerial_number();
                                numValueOf7 = Integer.valueOf(serial_number);
                                if (serial_number <= 0) {
                                    numValueOf7 = null;
                                }
                                if (numValueOf7 == null) {
                                    if (start_play2 != null) {
                                        chapter_index = start_play2.getChapter_index();
                                        numValueOf7 = Integer.valueOf(chapter_index);
                                        if (chapter_index <= 0) {
                                            numValueOf7 = null;
                                        }
                                    } else {
                                        numValueOf7 = null;
                                    }
                                    if (numValueOf7 != null) {
                                        iIntValue4 = numValueOf7.intValue();
                                    } else {
                                        iIntValue4 = 1;
                                    }
                                } else {
                                    iIntValue4 = numValueOf7.intValue();
                                }
                                hallBookBeanCopy$default.setSerial_number(iIntValue4);
                                video_pic = hallBookBean2.getVideo_pic();
                                if (StringsKt.V(video_pic)) {
                                    video_pic = null;
                                }
                                if (video_pic == null) {
                                    if (start_play2 != null || (video_pic = start_play2.getVideo_pic()) == null || StringsKt.V(video_pic)) {
                                        video_pic = null;
                                    }
                                    if (video_pic == null && (video_pic = hallBookBean2.getBook_pic()) == null) {
                                        video_pic = "";
                                    }
                                }
                                hallBookBeanCopy$default.setVideo_pic(video_pic);
                                book_type = hallBookBean2.getBook_type();
                                numValueOf8 = Integer.valueOf(book_type);
                                if (book_type <= 0) {
                                    numValueOf8 = null;
                                }
                                if (numValueOf8 != null) {
                                    book_type2 = numValueOf8.intValue();
                                } else {
                                    book_type2 = hallBookBean.getBook_type();
                                }
                                hallBookBeanCopy$default.setBook_type(book_type2);
                                hallBookBeanCopy$default.setReport(hallBookBean.getReport());
                                aspectRatio = hallBookBean2.getAspectRatio();
                                fValueOf = Float.valueOf(aspectRatio);
                                if (aspectRatio <= 0.0f) {
                                    fValueOf = null;
                                }
                                if (fValueOf != null) {
                                    aspectRatio2 = fValueOf.floatValue();
                                } else {
                                    if (start_play2 != null) {
                                        aspectRatio3 = start_play2.getAspectRatio();
                                        fValueOf2 = Float.valueOf(aspectRatio3);
                                        if (aspectRatio3 <= 0.0f) {
                                            fValueOf2 = null;
                                        }
                                    } else {
                                        fValueOf2 = null;
                                    }
                                    if (fValueOf2 != null) {
                                        aspectRatio2 = fValueOf2.floatValue();
                                    } else {
                                        aspectRatio2 = hallBookBean.getAspectRatio();
                                    }
                                }
                                hallBookBeanCopy$default.setAspectRatio(aspectRatio2);
                                hallBookBeanCopy$default.setViewType(hallBookBean.getViewType());
                                hallBookBeanCopy$default.setNativeAdId(hallBookBean.getNativeAdId());
                                hallBookBeanCopy$default.setShowAd(hallBookBean.getIsShowAd());
                                decodeInfo = hallBookBeanCopy$default.getDecodeInfo();
                                if (decodeInfo == null) {
                                    playInfo = null;
                                } else {
                                    if (decodeInfo.isEmpty()) {
                                        decodeInfo = null;
                                    }
                                    if (decodeInfo != null) {
                                        List<PlayInfo> list6 = decodeInfo;
                                        it = list6.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it.next();
                                            multiBit = ((PlayInfo) next).getMultiBit();
                                            if (multiBit != null) {
                                                iIntValue5 = multiBit.intValue();
                                            } else {
                                                iIntValue5 = 0;
                                            }
                                        } while (iIntValue5 < 1);
                                        playInfo = (PlayInfo) next;
                                        if (playInfo == null) {
                                            playInfo = decodeInfo.get(0);
                                        }
                                        it2 = list6.iterator();
                                        do {
                                            if (it2.hasNext()) {
                                                next2 = null;
                                                break;
                                            }
                                            next2 = it2.next();
                                        } while (!Intrinsics.b(((PlayInfo) next2).getEncode(), "H264"));
                                        playInfo2 = (PlayInfo) next2;
                                        if (playInfo2 != null) {
                                            playInfo.setBackupInfo(new BackupInfo(playInfo2.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo), f6c.w(playInfo2)}));
                                        }
                                    } else {
                                        playInfo = null;
                                    }
                                }
                                hallBookBeanCopy$default.setPlayInfo(playInfo);
                                hallBookBeanCopy$default.getPlayInfo();
                                if (hallBookBeanCopy$default.getContinue_watch() != null && hallBookBeanCopy$default.getContinueWatchSec() > 0) {
                                    continueWatchSec = hallBookBeanCopy$default.getContinueWatchSec() * 1000;
                                }
                                hallBookBeanCopy$default.setStartPlayPosition(continueWatchSec);
                                hallBookBeanCopy$default.setForYouPlayListCardCandidate(!arrayList3.isEmpty());
                                hallBookBeanCopy$default.setPlayListDisplayItems(arrayList3);
                                hallBookBeanCopy$default.setPlayListSelectedIndex(iD);
                                hallBookBeanCopy$default.setForYouPlayReportShelfId(10018);
                                hallBookBeanCopy$default.setJumpText(hallBookBean.getJumpText());
                                observableArrayList3.set(i3, hallBookBeanCopy$default);
                                break;
                            }
                            iIntValue = numValueOf10.intValue();
                            i2 = iIntValue;
                            String strM12 = f.m(hallBookBean2.getTrailer_bookshelf_color(), hallBookBean.getTrailer_bookshelf_color());
                            String strM13 = f.m(hallBookBean2.getFree_date(), hallBookBean.getFree_date());
                            if (start_play2 == null) {
                                start_play = hallBookBean.getStart_play();
                            } else {
                                start_play = start_play2;
                            }
                            boolean watch_recommend2 = hallBookBean2.getWatch_recommend();
                            boolean next_chapter_locked2 = hallBookBean2.getNext_chapter_locked();
                            BookMarkInfo book_mark2 = hallBookBean2.getBook_mark();
                            RankTag rank_tag2 = hallBookBean2.getRank_tag();
                            List<Cast> cast2 = hallBookBean2.getCast();
                            BookMarkInfo continue_watch2 = hallBookBean2.getContinue_watch();
                            String strM14 = f.m(hallBookBean2.getThumbnail_url(), hallBookBean.getThumbnail_url());
                            vtt_lang = hallBookBean2.getVtt_lang();
                            if (start_play2 != null) {
                                vtt_lang2 = hallBookBean.getVtt_lang();
                            } else {
                                vtt_lang2 = hallBookBean.getVtt_lang();
                            }
                            if (vtt_lang == null) {
                                vtt_lang = vtt_lang2;
                            }
                            List<String> list7 = vtt_lang;
                            int leftDays2 = hallBookBean2.getLeftDays();
                            tag_list = hallBookBean2.getTag_list();
                            tag_list2 = hallBookBean.getTag_list();
                            if (tag_list == null) {
                                tag_list = tag_list2;
                            }
                            List<TagBean> list8 = tag_list;
                            int item_type2 = hallBookBean.getItem_type();
                            String strM15 = f.m(hallBookBean2.getRank_level(), hallBookBean.getRank_level());
                            bookGenre = hallBookBean2.getBookGenre();
                            numValueOf = Integer.valueOf(bookGenre);
                            if (bookGenre <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                bookGenre2 = numValueOf.intValue();
                            } else {
                                bookGenre2 = hallBookBean.getBookGenre();
                            }
                            int i8 = bookGenre2;
                            bookSource = hallBookBean2.getBookSource();
                            numValueOf2 = Integer.valueOf(bookSource);
                            if (bookSource <= 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                bookSource2 = numValueOf2.intValue();
                            } else {
                                bookSource2 = hallBookBean.getBookSource();
                            }
                            int i9 = bookSource2;
                            String strM16 = f.m(hallBookBean2.getSeriesTitle(), hallBookBean.getSeriesTitle());
                            String strM17 = f.m(hallBookBean2.getSeriesId(), hallBookBean.getSeriesId());
                            count = hallBookBean2.getCount();
                            numValueOf3 = Integer.valueOf(count);
                            if (count <= 0) {
                                numValueOf3 = null;
                            }
                            if (numValueOf3 != null) {
                                count2 = numValueOf3.intValue();
                            } else {
                                count2 = hallBookBean.getCount();
                            }
                            int i10 = count2;
                            list = hallBookBean2.getList();
                            if (list == null) {
                                list = hallBookBean.getList();
                            }
                            List<BookDetailSeriesItem> list9 = list;
                            series = hallBookBean2.getSeries();
                            if (series == null) {
                                series = hallBookBean.getSeries();
                            }
                            HallBookSeries hallBookSeries2 = series;
                            int sortType2 = hallBookBean.getSortType();
                            String rankListConditions2 = hallBookBean.getRankListConditions();
                            PreferenceEntryInfo userPreference2 = hallBookBean.getUserPreference();
                            playList = hallBookBean.getPlayList();
                            if (playList != null) {
                                arrayList = arrayList2;
                                seriesCombineInfoCopy$default = SeriesCombineInfo.copy$default(playList, null, null, null, null, null, 0L, 0, 0, 0, null, null, null, 0, 0, 0, arrayList, 0, null, null, null, 1015807, null);
                            } else {
                                arrayList = arrayList2;
                                seriesCombineInfoCopy$default = null;
                            }
                            ArrayList arrayList4 = arrayList;
                            hallBookBeanCopy$default = HallBookBean.copy$default(hallBookBean2, strM, strM2, strM3, list2, iIntValue8, jLongValue2, null, j, strM4, strM5, i2, 0, 0L, 0, null, 0, strM12, false, false, 0, strM13, false, 0L, 0, 0, start_play, watch_recommend2, next_chapter_locked2, null, strM15, book_mark2, null, 0, 0L, 0, item_type2, 0L, null, null, list8, null, 0, null, null, null, null, 0, 0, null, rank_tag2, cast2, continue_watch2, strM14, list7, null, 0, null, leftDays2, 0L, null, null, null, 0, i8, i9, strM16, strM17, i10, list9, hallBookSeries2, sortType2, rankListConditions2, userPreference2, seriesCombineInfoCopy$default, null, null, null, -1846609856, 2109865847, 7168, null);
                            book_id2 = hallBookBean2.getBook_id();
                            if (StringsKt.V(book_id2)) {
                                book_id2 = null;
                            }
                            if (book_id2 == null) {
                                book_id2 = hallBookBean.getBook_id();
                            }
                            hallBookBeanCopy$default.setBook_id(book_id2);
                            t_book_id2 = hallBookBean2.getT_book_id();
                            if (StringsKt.V(t_book_id2)) {
                                t_book_id2 = null;
                            }
                            if (t_book_id2 == null) {
                                t_book_id2 = hallBookBean.getT_book_id();
                            }
                            hallBookBeanCopy$default.setT_book_id(t_book_id2);
                            chapter_id2 = hallBookBean2.getChapter_id();
                            if (StringsKt.V(chapter_id2)) {
                                chapter_id2 = null;
                            }
                            if (chapter_id2 == null) {
                                if (start_play2 != null) {
                                    chapter_id2 = null;
                                } else {
                                    chapter_id2 = null;
                                }
                                if (chapter_id2 == null) {
                                    chapter_id2 = hallBookBean.getChapter_id();
                                }
                            }
                            hallBookBeanCopy$default.setChapter_id(chapter_id2);
                            play_info = hallBookBean2.getPlay_info();
                            if (play_info != null) {
                                play_info = null;
                            } else {
                                play_info = null;
                            }
                            if (play_info == null) {
                                if (start_play2 != null) {
                                    play_info = null;
                                } else {
                                    play_info = null;
                                }
                                if (play_info == null) {
                                    play_info = hallBookBean.getPlay_info();
                                }
                            }
                            hallBookBeanCopy$default.setPlay_info(play_info);
                            like_count = hallBookBean2.getLike_count();
                            numValueOf4 = Integer.valueOf(like_count);
                            if (like_count <= 1) {
                                numValueOf4 = null;
                            }
                            if (numValueOf4 != null) {
                                iIntValue2 = numValueOf4.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            hallBookBeanCopy$default.setLike_count(iIntValue2);
                            collect_count = hallBookBean2.getCollect_count();
                            numValueOf5 = Integer.valueOf(collect_count);
                            if (collect_count <= 1) {
                                numValueOf5 = null;
                            }
                            if (numValueOf5 != null) {
                                iIntValue3 = numValueOf5.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            hallBookBeanCopy$default.setCollect_count(iIntValue3);
                            hallBookBeanCopy$default.set_collect(hallBookBean2.getIs_collect());
                            hallBookBeanCopy$default.set_like(hallBookBean2.getIs_like());
                            if (start_play2 != null) {
                                screen_mode = start_play2.getScreen_mode();
                            } else {
                                screen_mode = hallBookBean2.getScreen_mode();
                            }
                            hallBookBeanCopy$default.setScreen_mode(screen_mode);
                            if (start_play2 != null) {
                                video_type2 = start_play2.getVideo_type();
                            } else {
                                video_type = hallBookBean2.getVideo_type();
                                numValueOf6 = Integer.valueOf(video_type);
                                if (video_type <= 0) {
                                    numValueOf6 = null;
                                }
                                if (numValueOf6 != null) {
                                    video_type2 = numValueOf6.intValue();
                                } else {
                                    video_type2 = hallBookBean.getVideo_type();
                                }
                            }
                            hallBookBeanCopy$default.setVideo_type(video_type2);
                            serial_number = hallBookBean2.getSerial_number();
                            numValueOf7 = Integer.valueOf(serial_number);
                            if (serial_number <= 0) {
                                numValueOf7 = null;
                            }
                            if (numValueOf7 == null) {
                                if (start_play2 != null) {
                                    chapter_index = start_play2.getChapter_index();
                                    numValueOf7 = Integer.valueOf(chapter_index);
                                    if (chapter_index <= 0) {
                                        numValueOf7 = null;
                                    }
                                } else {
                                    numValueOf7 = null;
                                }
                                if (numValueOf7 != null) {
                                    iIntValue4 = numValueOf7.intValue();
                                } else {
                                    iIntValue4 = 1;
                                }
                            } else {
                                iIntValue4 = numValueOf7.intValue();
                            }
                            hallBookBeanCopy$default.setSerial_number(iIntValue4);
                            video_pic = hallBookBean2.getVideo_pic();
                            if (StringsKt.V(video_pic)) {
                                video_pic = null;
                            }
                            if (video_pic == null) {
                                if (start_play2 != null) {
                                    video_pic = null;
                                } else {
                                    video_pic = null;
                                }
                                if (video_pic == null) {
                                    video_pic = "";
                                }
                            }
                            hallBookBeanCopy$default.setVideo_pic(video_pic);
                            book_type = hallBookBean2.getBook_type();
                            numValueOf8 = Integer.valueOf(book_type);
                            if (book_type <= 0) {
                                numValueOf8 = null;
                            }
                            if (numValueOf8 != null) {
                                book_type2 = numValueOf8.intValue();
                            } else {
                                book_type2 = hallBookBean.getBook_type();
                            }
                            hallBookBeanCopy$default.setBook_type(book_type2);
                            hallBookBeanCopy$default.setReport(hallBookBean.getReport());
                            aspectRatio = hallBookBean2.getAspectRatio();
                            fValueOf = Float.valueOf(aspectRatio);
                            if (aspectRatio <= 0.0f) {
                                fValueOf = null;
                            }
                            if (fValueOf != null) {
                                aspectRatio2 = fValueOf.floatValue();
                            } else {
                                if (start_play2 != null) {
                                    aspectRatio3 = start_play2.getAspectRatio();
                                    fValueOf2 = Float.valueOf(aspectRatio3);
                                    if (aspectRatio3 <= 0.0f) {
                                        fValueOf2 = null;
                                    }
                                } else {
                                    fValueOf2 = null;
                                }
                                if (fValueOf2 != null) {
                                    aspectRatio2 = fValueOf2.floatValue();
                                } else {
                                    aspectRatio2 = hallBookBean.getAspectRatio();
                                }
                            }
                            hallBookBeanCopy$default.setAspectRatio(aspectRatio2);
                            hallBookBeanCopy$default.setViewType(hallBookBean.getViewType());
                            hallBookBeanCopy$default.setNativeAdId(hallBookBean.getNativeAdId());
                            hallBookBeanCopy$default.setShowAd(hallBookBean.getIsShowAd());
                            decodeInfo = hallBookBeanCopy$default.getDecodeInfo();
                            if (decodeInfo == null) {
                                playInfo = null;
                            } else {
                                if (decodeInfo.isEmpty()) {
                                    decodeInfo = null;
                                }
                                if (decodeInfo != null) {
                                    List<PlayInfo> list10 = decodeInfo;
                                    it = list10.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                        multiBit = ((PlayInfo) next).getMultiBit();
                                        if (multiBit != null) {
                                            iIntValue5 = multiBit.intValue();
                                        } else {
                                            iIntValue5 = 0;
                                        }
                                    } while (iIntValue5 < 1);
                                    playInfo = (PlayInfo) next;
                                    if (playInfo == null) {
                                        playInfo = decodeInfo.get(0);
                                    }
                                    it2 = list10.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = null;
                                            break;
                                        }
                                        next2 = it2.next();
                                    } while (!Intrinsics.b(((PlayInfo) next2).getEncode(), "H264"));
                                    playInfo2 = (PlayInfo) next2;
                                    if (playInfo2 != null) {
                                        playInfo.setBackupInfo(new BackupInfo(playInfo2.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo), f6c.w(playInfo2)}));
                                    }
                                } else {
                                    playInfo = null;
                                }
                            }
                            hallBookBeanCopy$default.setPlayInfo(playInfo);
                            hallBookBeanCopy$default.getPlayInfo();
                            if (hallBookBeanCopy$default.getContinue_watch() != null) {
                                continueWatchSec = hallBookBeanCopy$default.getContinueWatchSec() * 1000;
                            }
                            hallBookBeanCopy$default.setStartPlayPosition(continueWatchSec);
                            hallBookBeanCopy$default.setForYouPlayListCardCandidate(!arrayList4.isEmpty());
                            hallBookBeanCopy$default.setPlayListDisplayItems(arrayList4);
                            hallBookBeanCopy$default.setPlayListSelectedIndex(iD);
                            hallBookBeanCopy$default.setForYouPlayReportShelfId(10018);
                            hallBookBeanCopy$default.setJumpText(hallBookBean.getJumpText());
                            observableArrayList3.set(i3, hallBookBeanCopy$default);
                            break;
                        }
                        Object next3 = it3.next();
                        int i11 = i4 + 1;
                        if (i4 < 0) {
                            cd1.n();
                            throw null;
                        }
                        arrayList2.add(SeriesCombineBookInfo.copy$default((SeriesCombineBookInfo) next3, null, 0, i4 == iD ? 1 : 0, null, 0, 27, null));
                        i4 = i11;
                    }
                } else {
                    hallBookBeanCopy$default = null;
                }
                if (hallBookBeanCopy$default != null && (aVar = forYouNewFragment2.k) != null) {
                    aVar.r = false;
                    e5b e5bVar2 = aVar.q;
                    if (((e5bVar2 == null || (observableArrayList2 = e5bVar2.j) == null) ? null : (HallBookBean) CollectionsKt.R(aVar.m, observableArrayList2)) != hallBookBeanCopy$default && (e5bVar = aVar.q) != null && (observableArrayList = e5bVar.j) != null) {
                    }
                    HallBookBean hallBookBeanF = aVar.f(aVar.m);
                    if (hallBookBeanF != null) {
                        c0 c0VarFindViewHolderForAdapterPosition = aVar.b.findViewHolderForAdapterPosition(aVar.m);
                        com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar2 = c0VarFindViewHolderForAdapterPosition instanceof com.newleaf.app.android.victor.hall.foryou.adapterMul.a ? (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) c0VarFindViewHolderForAdapterPosition : null;
                        if (aVar2 != null) {
                            aVar2.u(hallBookBeanF);
                        }
                        je0 je0Var = c0VarFindViewHolderForAdapterPosition instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition : null;
                        if (je0Var != null) {
                            je0Var.m(aVar.d.q);
                            je0Var.k = hallBookBeanF.getVideo_pic();
                            String forYouEntityUUID = hallBookBeanF.getForYouEntityUUID(aVar.m);
                            int i12 = aVar.m;
                            forYouEntityUUID.getClass();
                            wi wiVar = je0Var.e;
                            if (wiVar != null) {
                                wiVar.e(i12, forYouEntityUUID);
                            }
                            je0Var.n();
                            je0Var.a(aVar.d.q);
                            String forYouEntityUUID2 = hallBookBeanF.getForYouEntityUUID(aVar.m);
                            PlayInfo playInfo3 = hallBookBeanF.getPlayInfo();
                            List<String> vtt_lang3 = hallBookBeanF.getVtt_lang();
                            String str2 = vtt_lang3 != null ? (String) CollectionsKt.R(0, vtt_lang3) : null;
                            long startPlayPosition = hallBookBeanF.getStartPlayPosition();
                            int screen_mode2 = hallBookBeanF.getScreen_mode();
                            boolean z = hallBookBeanF.getVideo_type() == 5;
                            String thumbnail_url = hallBookBeanF.getThumbnail_url();
                            je0Var.f(forYouEntityUUID2, playInfo3, str2, startPlayPosition, screen_mode2, z, thumbnail_url == null ? "" : thumbnail_url, aVar.M, hallBookBeanF.getAspectRatio());
                            wi wiVar2 = je0Var.e;
                            if (wiVar2 != null) {
                                wiVar2.f3750h = false;
                            }
                            je0Var.h();
                            je0Var.k();
                            if (aVar.l == Lifecycle$Event.ON_RESUME && !aVar.e && !aVar.g) {
                                HashMap map = nk2.a;
                                if (!nk2.a(TabType.FOR_YOU).e) {
                                    aVar.A(aVar.m, MovePlayer.MOVE_TO);
                                }
                            }
                        }
                        a.Q = hallBookBeanF.getStartPlayPosition();
                    }
                }
                return Unit.a;
        }
    }
}
