package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.airbnb.lottie.LottieAnimationView;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.OnListChangedCallbackImp;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.foryou.adapter.BaseForYouVideoListAdapter$NotifyType;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.player.view.AiPriorityTagLayout;
import com.newleaf.app.android.victor.player.view.k;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.AutoSizeWrapContentTextView;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.ExpandTextView;
import com.newleaf.app.android.victor.view.RoundImageView;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e5b extends q {
    public float A;
    public boolean B;
    public final GestureDetector C;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public cq4 f2660i;
    public ObservableArrayList j;
    public final ForYouNewFragment k;
    public final ds5 l;
    public OnListChangedCallbackImp m;
    public final k n;
    public int o;
    public boolean p;
    public ei1 q;
    public long r;
    public final long s;
    public iw3 t;
    public jw3 u;
    public iw3 v;
    public iw3 w;
    public iw3 x;
    public hw3 y;
    public jw3 z;

    public e5b(ForYouNewFragment forYouNewFragment, ds5 ds5Var) {
        ds5Var.getClass();
        this.k = forYouNewFragment;
        this.l = ds5Var;
        k kVar = new k();
        kVar.a = this;
        this.n = kVar;
        this.o = -2;
        this.s = 800L;
        this.C = new GestureDetector(forYouNewFragment.requireContext(), new z25(this, 1));
    }

    public static sp4 d(HallBookBean hallBookBean) {
        if (hallBookBean.getBook_type() == 2) {
            InteractPlayletEntity interactPlayletEntity = new InteractPlayletEntity(hallBookBean.getBook_id(), 0, null, 6, null);
            String book_title = hallBookBean.getBook_title();
            if (book_title == null) {
                book_title = "";
            }
            interactPlayletEntity.setBook_title(book_title);
            String book_pic = hallBookBean.getBook_pic();
            if (book_pic == null) {
                book_pic = "";
            }
            interactPlayletEntity.setBook_pic(book_pic);
            InteractEntity interactEntity = new InteractEntity(0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108863, null);
            interactEntity.setBook_id(hallBookBean.getBook_id());
            String chapter_id = hallBookBean.getChapter_id();
            interactEntity.setChapter_id(chapter_id != null ? chapter_id : "");
            interactEntity.setSerial_number(hallBookBean.getSerial_number());
            interactEntity.setT_book_id(hallBookBean.getT_book_id());
            interactEntity.setVideo_type(hallBookBean.getVideo_type());
            interactEntity.set_lock(-1);
            interactPlayletEntity.setCurEpisodeEntity(interactEntity);
            return interactPlayletEntity;
        }
        PlayletEntity playletEntity = new PlayletEntity(hallBookBean.getBook_id(), 0, null, null, 14, null);
        String book_title2 = hallBookBean.getBook_title();
        if (book_title2 == null) {
            book_title2 = "";
        }
        playletEntity.setBook_title(book_title2);
        String book_pic2 = hallBookBean.getBook_pic();
        if (book_pic2 == null) {
            book_pic2 = "";
        }
        playletEntity.setBook_pic(book_pic2);
        EpisodeEntity episodeEntity = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
        episodeEntity.setBook_id(hallBookBean.getBook_id());
        String chapter_id2 = hallBookBean.getChapter_id();
        episodeEntity.setChapter_id(chapter_id2 != null ? chapter_id2 : "");
        episodeEntity.setSerial_number(hallBookBean.getSerial_number());
        episodeEntity.setT_book_id(hallBookBean.getT_book_id());
        episodeEntity.setVideo_type(hallBookBean.getVideo_type());
        episodeEntity.set_lock(-1);
        playletEntity.setCurEpisodeEntity(episodeEntity);
        return playletEntity;
    }

    public static void f(a aVar, HallBookBean hallBookBean) {
        if (hallBookBean.getIs_collect() == 1) {
            aVar.m.q.q.setImageResource(R.drawable.icon_item_video_collect_40);
            aVar.m.q.q.setContentDescription(aVar.c.getString(R.string.description_un_collect));
        } else {
            aVar.m.q.q.setImageResource(R.drawable.icon_item_video_collect_none_40);
            aVar.m.q.q.setContentDescription(aVar.c.getString(R.string.description_collect));
        }
        aVar.m.q.w.setText(String.valueOf(mq5.r(hallBookBean.getCollect_count())));
    }

    public static void g(a aVar, HallBookBean hallBookBean) {
        if (hallBookBean.getIs_like() == 1) {
            aVar.m.q.r.setImageResource(R.drawable.icon_item_video_like2);
            aVar.m.q.r.setContentDescription(aVar.c.getString(R.string.description_dislike));
        } else {
            aVar.m.q.r.setImageResource(R.drawable.icon_item_video_like_none);
            aVar.m.q.r.setContentDescription(aVar.c.getString(R.string.description_like));
        }
        aVar.m.q.x.setText(String.valueOf(mq5.r(hallBookBean.getLike_count())));
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0208  */
    /* JADX WARN: Code duplicated, block: B:132:0x0259  */
    /* JADX WARN: Code duplicated, block: B:135:0x0262 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0264  */
    /* JADX WARN: Code duplicated, block: B:137:0x0266  */
    /* JADX WARN: Code duplicated, block: B:141:0x0274  */
    /* JADX WARN: Code duplicated, block: B:154:0x0299  */
    public final void a(a aVar, HallBookBean hallBookBean, int i2) {
        HallBookBean hallBookBean2;
        boolean z;
        String strH;
        boolean z2;
        boolean z3;
        TextView textView;
        AiPriorityTagLayout aiPriorityTagLayout;
        int i3;
        BookMarkView bookMarkView;
        ConstraintLayout constraintLayout;
        int i4;
        AiContentTag aiTag;
        String strH2;
        cq4 cq4Var = this.f2660i;
        wi wiVar = aVar.e;
        if (wiVar != null) {
            wiVar.q = cq4Var;
        }
        rf5 rf5Var = aVar.m;
        g(aVar, hallBookBean);
        f(aVar, hallBookBean);
        if (i2 == 0) {
            aVar.u(hallBookBean);
        }
        qb qbVar = new qb(hallBookBean, i2, aVar, this, 15);
        TextView textView2 = aVar.q().f4547i;
        if (textView2 != null) {
            String jumpText = hallBookBean.getJumpText();
            if (jumpText == null) {
                jumpText = "";
            }
            textView2.setText(jumpText);
            Unit unit = Unit.a;
        }
        goa.n(qbVar, aVar.q().f4547i);
        aVar.k = hallBookBean.getVideo_pic();
        final wd0 wd0Var = new wd0(hallBookBean, 26, this, aVar);
        final int i5 = 2;
        goa.n(new Function0() { // from class: u4b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                wd0 wd0Var2 = wd0Var;
                switch (i6) {
                    case 0:
                        wd0Var2.invoke("title");
                        break;
                    case 1:
                        wd0Var2.invoke("intro");
                        break;
                    default:
                        wd0Var2.invoke("cover");
                        break;
                }
                return Unit.a;
            }
        }, aVar.q().c);
        final int i6 = 0;
        goa.n(new Function0() { // from class: u4b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                wd0 wd0Var2 = wd0Var;
                switch (i7) {
                    case 0:
                        wd0Var2.invoke("title");
                        break;
                    case 1:
                        wd0Var2.invoke("intro");
                        break;
                    default:
                        wd0Var2.invoke("cover");
                        break;
                }
                return Unit.a;
            }
        }, aVar.q().d);
        final int i7 = 1;
        goa.n(new Function0() { // from class: u4b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                wd0 wd0Var2 = wd0Var;
                switch (i8) {
                    case 0:
                        wd0Var2.invoke("title");
                        break;
                    case 1:
                        wd0Var2.invoke("intro");
                        break;
                    default:
                        wd0Var2.invoke("cover");
                        break;
                }
                return Unit.a;
            }
        }, aVar.q().f4546h);
        v4b v4bVar = new v4b(this, i2, hallBookBean);
        rw4 rw4Var = rf5Var.q;
        SeekBar seekBar = rf5Var.w;
        rw4 rw4Var2 = rf5Var.q;
        goa.n(v4bVar, rw4Var.s);
        goa.n(v4bVar, rw4Var2.y);
        c cVar = lt8.a;
        cVar.d = hallBookBean.getBook_id();
        cVar.e = hallBookBean.getT_book_id();
        cVar.f = hallBookBean.getChapter_id();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = jCurrentTimeMillis - this.r < this.s && this.o > 0;
        if (Math.abs(i2 - this.o) >= 2 || z4) {
            aVar.n();
        }
        this.r = jCurrentTimeMillis;
        aVar.f3402h = "";
        if (hallBookBean.getVideo_type() != 5) {
            BookMarkInfo continue_watch = hallBookBean.getContinue_watch();
            RankTag rank_tag = hallBookBean.getRank_tag();
            String name = rank_tag != null ? rank_tag.getName() : null;
            if (name == null) {
                name = "";
            }
            String text = continue_watch != null ? continue_watch.getText() : null;
            if (text == null || text.length() == 0) {
                if (rank_tag == null || name.length() <= 0) {
                    hallBookBean2 = hallBookBean;
                    BookMarkInfo book_mark = hallBookBean2.getBook_mark();
                    if (book_mark == null || (strH = c94.H(book_mark)) == null) {
                        strH = "";
                    }
                    aVar.f3402h = strH;
                    BookMarkInfo book_mark2 = hallBookBean2.getBook_mark();
                    if (book_mark2 == null || book_mark2.getType() != 19) {
                        z2 = false;
                    } else {
                        BookMarkInfo book_mark3 = hallBookBean2.getBook_mark();
                        String text2 = book_mark3 != null ? book_mark3.getText() : null;
                        if (text2 == null || text2.length() == 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                    BookMarkView bookMarkView2 = aVar.q().b;
                    if (bookMarkView2 != null) {
                        bookMarkView2.setVisibility(0);
                        Unit unit2 = Unit.a;
                    }
                    ConstraintLayout constraintLayout2 = aVar.q().k;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(8);
                        Unit unit3 = Unit.a;
                    }
                    ConstraintLayout constraintLayout3 = aVar.q().k;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setOnClickListener(null);
                        Unit unit4 = Unit.a;
                    }
                    BookMarkView bookMarkView3 = aVar.q().b;
                    if (bookMarkView3 != null) {
                        bookMarkView3.h(hallBookBean2.getBook_mark());
                        Unit unit5 = Unit.a;
                    }
                    z = z2;
                } else {
                    String strH3 = c94.H(rank_tag);
                    strH3.getClass();
                    aVar.f3402h = strH3;
                    boolean z5 = rank_tag.getHasRank() == 1 && rank_tag.getBsId() > 0;
                    BookMarkView bookMarkView4 = aVar.q().b;
                    if (bookMarkView4 != null) {
                        bookMarkView4.setVisibility(8);
                        Unit unit6 = Unit.a;
                    }
                    ConstraintLayout constraintLayout4 = aVar.q().k;
                    if (constraintLayout4 != null) {
                        constraintLayout4.setVisibility(0);
                        Unit unit7 = Unit.a;
                    }
                    TextView textView3 = aVar.q().l;
                    if (textView3 != null) {
                        textView3.setText(name);
                        Unit unit8 = Unit.a;
                    }
                    ImageView imageView = aVar.q().m;
                    if (imageView != null) {
                        imageView.setVisibility(z5 ? 0 : 8);
                        imageView.setScaleX(ji1.x() ? -1.0f : 1.0f);
                    }
                    if (z5) {
                        ConstraintLayout constraintLayout5 = aVar.q().k;
                        if (constraintLayout5 != null) {
                            hallBookBean2 = hallBookBean;
                            constraintLayout5.setOnClickListener(new p25(aVar, 4, rank_tag, hallBookBean2));
                            Unit unit9 = Unit.a;
                        }
                    } else {
                        hallBookBean2 = hallBookBean;
                        ConstraintLayout constraintLayout6 = aVar.q().k;
                        if (constraintLayout6 != null) {
                            constraintLayout6.setOnClickListener(null);
                            Unit unit10 = Unit.a;
                        }
                    }
                    z = false;
                }
                if (xxa.a.X() || (aiTag = hallBookBean2.getAiTag()) == null || !aiTag.getEnabled()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                textView = aVar.q().p;
                if (textView != null) {
                    if (z3) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    textView.setVisibility(i4);
                    Unit unit11 = Unit.a;
                }
                aiPriorityTagLayout = aVar.q().o;
                if (aiPriorityTagLayout != null) {
                    aiPriorityTagLayout.setOverflowEnabled(z3);
                    if (!z3 || (((bookMarkView = aVar.q().b) != null && bookMarkView.getVisibility() == 0) || ((constraintLayout = aVar.q().k) != null && constraintLayout.getVisibility() == 0))) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    aiPriorityTagLayout.setVisibility(i3);
                }
            } else {
                if (continue_watch == null || (strH2 = c94.H(continue_watch)) == null) {
                    strH2 = "";
                }
                aVar.f3402h = strH2;
                BookMarkView bookMarkView5 = aVar.q().b;
                if (bookMarkView5 != null) {
                    bookMarkView5.setVisibility(0);
                    Unit unit12 = Unit.a;
                }
                ConstraintLayout constraintLayout7 = aVar.q().k;
                if (constraintLayout7 != null) {
                    constraintLayout7.setVisibility(8);
                    Unit unit13 = Unit.a;
                }
                ConstraintLayout constraintLayout8 = aVar.q().k;
                if (constraintLayout8 != null) {
                    constraintLayout8.setOnClickListener(null);
                    Unit unit14 = Unit.a;
                }
                BookMarkView bookMarkView6 = aVar.q().b;
                if (bookMarkView6 != null) {
                    bookMarkView6.h(continue_watch);
                    Unit unit15 = Unit.a;
                }
            }
            hallBookBean2 = hallBookBean;
            z = false;
            if (xxa.a.X()) {
                z3 = false;
            } else {
                z3 = false;
            }
            textView = aVar.q().p;
            if (textView != null) {
                if (z3) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                textView.setVisibility(i4);
                Unit unit16 = Unit.a;
            }
            aiPriorityTagLayout = aVar.q().o;
            if (aiPriorityTagLayout != null) {
                aiPriorityTagLayout.setOverflowEnabled(z3);
                if (z3) {
                    i3 = 0;
                } else {
                    i3 = 0;
                }
                aiPriorityTagLayout.setVisibility(i3);
            }
        } else {
            hallBookBean2 = hallBookBean;
            TextView textView4 = aVar.q().p;
            if (textView4 != null) {
                textView4.setVisibility(8);
                Unit unit17 = Unit.a;
            }
            BookMarkView bookMarkView7 = aVar.q().b;
            if (bookMarkView7 != null) {
                bookMarkView7.setVisibility(8);
                Unit unit18 = Unit.a;
            }
            ConstraintLayout constraintLayout9 = aVar.q().k;
            if (constraintLayout9 != null) {
                constraintLayout9.setVisibility(8);
                Unit unit19 = Unit.a;
            }
            ConstraintLayout constraintLayout10 = aVar.q().k;
            if (constraintLayout10 != null) {
                constraintLayout10.setOnClickListener(null);
                Unit unit20 = Unit.a;
            }
            z = false;
        }
        if (z) {
            cVar.e0((128 & 128) != 0 ? 0 : 3, Integer.valueOf(hallBookBean2.getSerial_number()), "show", "main_play_scene", "for_you", hallBookBean2.getBook_id(), hallBookBean2.getChapter_id(), aVar.f3402h, (128 & 256) != 0 ? "" : "foryou");
        } else if (aVar.f3402h.length() > 0) {
            cVar.e0((128 & 128) != 0 ? 0 : 3, Integer.valueOf(hallBookBean2.getSerial_number()), "show", "main_play_scene", "for_you", hallBookBean2.getBook_id(), hallBookBean2.getChapter_id(), aVar.f3402h, (128 & 256) != 0 ? "" : "foryou");
        }
        aVar.s = false;
        seekBar.setOnSeekBarChangeListener(null);
        seekBar.setProgress(0);
        int duration = (int) hallBookBean2.getDuration();
        Integer numValueOf = Integer.valueOf(duration);
        if (duration <= 0) {
            numValueOf = null;
        }
        seekBar.setMax(numValueOf != null ? numValueOf.intValue() : 1);
        seekBar.setOnSeekBarChangeListener(new a35(1, aVar, hallBookBean2));
        ExpandTextView expandTextView = aVar.q().f4546h;
        if (expandTextView != null) {
            expandTextView.p = true;
            Unit unit21 = Unit.a;
        }
        ExpandTextView expandTextView2 = aVar.q().f4546h;
        if (expandTextView2 != null) {
            w34.g(expandTextView2);
            Unit unit22 = Unit.a;
        }
        ExpandTextView expandTextView3 = aVar.q().f4546h;
        if (expandTextView3 != null) {
            String special_desc = hallBookBean2.getSpecial_desc();
            expandTextView3.setContentText(special_desc != null ? special_desc : "");
            Unit unit23 = Unit.a;
        }
        RoundImageView roundImageView = aVar.q().c;
        if (roundImageView != null) {
            roundImageView.setVisibility(8);
            Unit unit24 = Unit.a;
        }
        TextView textView5 = aVar.q().f;
        if (textView5 != null) {
            List<Cast> cast = hallBookBean2.getCast();
            Cast cast2 = cast != null ? (Cast) CollectionsKt.firstOrNull(cast) : null;
            if (cast2 == null) {
                textView5.setVisibility(8);
                textView5.setOnClickListener(null);
            } else {
                textView5.setVisibility(0);
                textView5.setText(cast2.getActor_name());
                lb0.Z(textView5, cast2.getActor_pic(), goa.e(16.0f));
                goa.n(new ft6(hallBookBean2, 22, cast2, this), textView5);
            }
            Unit unit25 = Unit.a;
        }
        TextView textView6 = aVar.q().g;
        List<TagBean> tag_list = hallBookBean2.getTag_list();
        TagBean tagBean = tag_list != null ? (TagBean) CollectionsKt.firstOrNull(tag_list) : null;
        if (tagBean != null) {
            if (textView6 != null) {
                textView6.setVisibility(0);
                Unit unit26 = Unit.a;
            }
            if (textView6 != null) {
                textView6.setText(tagBean.getTagName());
                Unit unit27 = Unit.a;
            }
            goa.n(new ft6(hallBookBean2, 23, tagBean, this), textView6);
            Unit unit28 = Unit.a;
        } else if (textView6 != null) {
            textView6.setVisibility(8);
            Unit unit29 = Unit.a;
        }
        rf5Var.h();
        TextView textView7 = aVar.q().d;
        if (textView7 != null) {
            textView7.setText(hallBookBean2.getBook_title());
            Unit unit30 = Unit.a;
        }
        boolean z6 = hallBookBean2.getVideo_type() != 5;
        View view = aVar.q().e;
        if (view != null) {
            view.setVisibility(z6 ? 0 : 8);
            Unit unit31 = Unit.a;
        }
        ImageView imageView2 = rw4Var2.r;
        imageView2.getClass();
        imageView2.setVisibility(z6 ? 0 : 8);
        TextView textView8 = rw4Var2.x;
        textView8.getClass();
        textView8.setVisibility(z6 ? 0 : 8);
        ImageView imageView3 = rw4Var2.q;
        imageView3.getClass();
        imageView3.setVisibility(z6 ? 0 : 8);
        TextView textView9 = rw4Var2.w;
        textView9.getClass();
        textView9.setVisibility(z6 ? 0 : 8);
        ImageView imageView4 = rw4Var2.s;
        imageView4.getClass();
        imageView4.setVisibility(z6 ? 0 : 8);
        TextView textView10 = rw4Var2.y;
        textView10.getClass();
        textView10.setVisibility(z6 ? 0 : 8);
        TextView textView11 = aVar.q().f4547i;
        if (textView11 != null) {
            textView11.setVisibility(z6 ? 0 : 8);
            Unit unit32 = Unit.a;
        }
        seekBar.getClass();
        seekBar.setVisibility(z6 ? 0 : 8);
        v4b v4bVar2 = new v4b(hallBookBean2, this, i2, 1);
        goa.n(v4bVar2, rw4Var2.r);
        goa.n(v4bVar2, rw4Var2.x);
        v4b v4bVar3 = new v4b(hallBookBean2, this, i2, 2);
        goa.n(v4bVar3, rw4Var2.q);
        goa.n(v4bVar3, rw4Var2.w);
    }

    public final x4b b(rf5 rf5Var, int i2) {
        rf5Var.q.u.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k.requireActivity());
        rw4 rw4Var = rf5Var.q;
        layoutInflaterFrom.inflate(i2, (ViewGroup) rw4Var.u, true);
        ConstraintLayout constraintLayout = rw4Var.u;
        constraintLayout.getClass();
        return new x4b(constraintLayout.findViewById(R.id.ll_details), (BookMarkView) constraintLayout.findViewById(R.id.book_mark_view), (RoundImageView) constraintLayout.findViewById(R.id.img_details_poster), (TextView) constraintLayout.findViewById(R.id.tv_title), constraintLayout.findViewById(R.id.ll_tag), (TextView) constraintLayout.findViewById(R.id.tv_tag1), (TextView) constraintLayout.findViewById(R.id.tv_tag2), (ExpandTextView) constraintLayout.findViewById(R.id.tv_detaile_content), (TextView) constraintLayout.findViewById(R.id.tv_watch), constraintLayout.findViewById(R.id.view_ad_measurement), (ConstraintLayout) constraintLayout.findViewById(R.id.ll_tag_container), (TextView) constraintLayout.findViewById(R.id.tv_top_name), (ImageView) constraintLayout.findViewById(R.id.iv_tag_open), (RecyclerView) constraintLayout.findViewById(R.id.rv_play_list), (AiPriorityTagLayout) constraintLayout.findViewById(R.id.layout_top_tags), (TextView) constraintLayout.findViewById(R.id.tv_ai_badge));
    }

    public final void c(a aVar, boolean z, HallBookBean hallBookBean) {
        if (z) {
            aVar.m.q.w.setText(String.valueOf(mq5.r(hallBookBean.getCollect_count())));
        } else {
            aVar.m.q.x.setText(String.valueOf(mq5.r(hallBookBean.getLike_count())));
        }
        rf5 rf5Var = aVar.m;
        rw4 rw4Var = rf5Var.q;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = rw4Var.r.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = rw4Var.q.animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        rw4Var.r.clearAnimation();
        rw4Var.q.clearAnimation();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(rf5Var.d.getContext(), R.anim.baner_text_anim_click_in);
        animationLoadAnimation.setDuration(120L);
        animationLoadAnimation.setAnimationListener(new hr1(new hh1(aVar, this, hallBookBean, z, 1), 2));
        rw4 rw4Var2 = rf5Var.q;
        if (z) {
            rw4Var2.q.startAnimation(animationLoadAnimation);
        } else {
            rw4Var2.r.startAnimation(animationLoadAnimation);
        }
    }

    public final void e(SeriesCombineInfo seriesCombineInfo) {
        String id = seriesCombineInfo.getId();
        if (id != null) {
            if (StringsKt.V(id)) {
                id = null;
            }
            String str = id;
            if (str == null) {
                return;
            }
            ql4.K("click", 4, 0, 0, 10018, "for_you", str, seriesCombineInfo.getAuditStatus(), "main_play_scene", EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE, null);
            int i2 = PlantGrassSeriesDetailActivity.G;
            Context contextRequireContext = this.k.requireContext();
            contextRequireContext.getClass();
            ol4.B(contextRequireContext, "for_you", 0, str);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        ObservableArrayList observableArrayList = this.j;
        if (observableArrayList == null || observableArrayList.isEmpty()) {
            return 0;
        }
        ObservableArrayList observableArrayList2 = this.j;
        observableArrayList2.getClass();
        return observableArrayList2.size();
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemViewType(int i2) {
        ObservableArrayList observableArrayList = this.j;
        HallBookBean hallBookBean = observableArrayList != null ? (HallBookBean) CollectionsKt.R(i2, observableArrayList) : null;
        return (hallBookBean == null || hallBookBean.getItem_type() != 9) ? 0 : 3;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[PHI: r2
      0x0072: PHI (r2v11 java.lang.String) = (r2v5 java.lang.String), (r2v12 java.lang.String) binds: [B:31:0x0078, B:27:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        ObservableArrayList observableArrayList;
        HallBookBean hallBookBean;
        List<Object> convertList;
        String book_title;
        String str;
        c0Var.getClass();
        ?? arrayList = 0;
        arrayList = 0;
        if (!(c0Var instanceof a)) {
            if (!(c0Var instanceof c5b) || (observableArrayList = this.j) == null || (hallBookBean = (HallBookBean) CollectionsKt.R(i2, observableArrayList)) == null) {
                return;
            }
            c5b c5bVar = (c5b) c0Var;
            z85 z85Var = c5bVar.c;
            c5bVar.a();
            c5bVar.d();
            AutoSizeWrapContentTextView autoSizeWrapContentTextView = z85Var.v;
            PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
            String title = userPreference != null ? userPreference.getTitle() : null;
            if (title == null) {
                title = "";
            }
            autoSizeWrapContentTextView.setText(title);
            AutoSizeWrapContentTextView autoSizeWrapContentTextView2 = z85Var.u;
            PreferenceEntryInfo userPreference2 = hallBookBean.getUserPreference();
            String desc = userPreference2 != null ? userPreference2.getDesc() : null;
            autoSizeWrapContentTextView2.setText(desc != null ? desc : "");
            PreferenceEntryInfo userPreference3 = hallBookBean.getUserPreference();
            if (userPreference3 != null && (convertList = userPreference3.getConvertList()) != null) {
                arrayList = new ArrayList();
                for (Object obj : convertList) {
                    if (obj instanceof r58) {
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList == 0) {
                arrayList = EmptyList.INSTANCE;
            }
            c5bVar.f = arrayList;
            z85Var.t.setEnabled(com.newleaf.app.android.victor.profile.preference.a.c(arrayList));
            c5bVar.g = -1;
            c5bVar.b();
            z85Var.d.addOnLayoutChangeListener(c5bVar.f410h);
            c5bVar.c();
            return;
        }
        ObservableArrayList observableArrayList2 = this.j;
        observableArrayList2.getClass();
        Object obj2 = observableArrayList2.get(i2);
        obj2.getClass();
        HallBookBean hallBookBean2 = (HallBookBean) obj2;
        a aVar = (a) c0Var;
        boolean isForYouPlayListCardCandidate = hallBookBean2.getIsForYouPlayListCardCandidate();
        int i3 = isForYouPlayListCardCandidate ? R.layout.merge_layout_player_control_foryou_playlist : R.layout.merge_layout_player_control_foryou_group2;
        if (aVar.p != i3) {
            aVar.o = b(aVar.m, i3);
            aVar.p = i3;
            if (isForYouPlayListCardCandidate) {
                aVar.p();
            }
        }
        if (!hallBookBean2.getIsForYouPlayListCardCandidate()) {
            a(aVar, hallBookBean2, i2);
            return;
        }
        a(aVar, hallBookBean2, i2);
        final SeriesCombineInfo playList = hallBookBean2.getPlayList();
        if (playList == null) {
            return;
        }
        List<SeriesCombineBookInfo> playListDisplayItems = hallBookBean2.getPlayListDisplayItems();
        int playListSelectedIndex = hallBookBean2.getPlayListSelectedIndex();
        final int i4 = 1;
        int size = playListDisplayItems.size() - 1;
        final int i5 = 0;
        if (size < 0) {
            size = 0;
        }
        int iD = jg8.d(playListSelectedIndex, 0, size);
        String title2 = playList.getTitle();
        if (title2 == null) {
            book_title = hallBookBean2.getBook_title();
            str = book_title != null ? book_title : "";
        } else {
            book_title = StringsKt.V(title2) ? null : title2;
            if (book_title == null) {
                book_title = hallBookBean2.getBook_title();
                if (book_title != null) {
                }
            }
        }
        aVar.q = new ee1(this, hallBookBean2, i2, 18);
        TextView textView = aVar.q().d;
        if (textView != null) {
            textView.setText(str);
        }
        View view = aVar.q().a;
        if (view != null) {
            goa.n(new Function0(this) { // from class: w4b
                public final /* synthetic */ e5b b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    SeriesCombineInfo seriesCombineInfo = playList;
                    e5b e5bVar = this.b;
                    switch (i6) {
                        case 0:
                            e5bVar.e(seriesCombineInfo);
                            break;
                        default:
                            e5bVar.e(seriesCombineInfo);
                            break;
                    }
                    return Unit.a;
                }
            }, view);
        }
        TextView textView2 = aVar.q().d;
        if (textView2 != null) {
            goa.n(new Function0(this) { // from class: w4b
                public final /* synthetic */ e5b b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i4;
                    SeriesCombineInfo seriesCombineInfo = playList;
                    e5b e5bVar = this.b;
                    switch (i6) {
                        case 0:
                            e5bVar.e(seriesCombineInfo);
                            break;
                        default:
                            e5bVar.e(seriesCombineInfo);
                            break;
                    }
                    return Unit.a;
                }
            }, textView2);
        }
        aVar.p();
        b5b b5bVar = aVar.r;
        if (b5bVar != null) {
            ArrayList arrayList2 = b5bVar.j;
            arrayList2.clear();
            arrayList2.addAll(playListDisplayItems);
            b5bVar.k = iD;
            b5bVar.l = hallBookBean2;
            b5bVar.m = i2;
            b5bVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        ForYouNewFragment forYouNewFragment = this.k;
        if (i2 == 3) {
            z85 z85Var = (z85) z02.c(LayoutInflater.from(forYouNewFragment.requireActivity()), R.layout.item_foryou_preference_card, viewGroup, false);
            z85Var.getClass();
            return new c5b(z85Var, new l7a(this, 15));
        }
        rf5 rf5Var = (rf5) z02.c(LayoutInflater.from(forYouNewFragment.requireActivity()), R.layout.item_video_for_you2, viewGroup, false);
        rf5Var.getClass();
        x4b x4bVarB = b(rf5Var, R.layout.merge_layout_player_control_foryou_group2);
        rw4 rw4Var = rf5Var.q;
        View view = rw4Var.d;
        ImageView imageView = rw4Var.t;
        view.getClass();
        view.setVisibility(0);
        rw4Var.d.setOnTouchListener(new tm(this, 7));
        imageView.setImageResource(R.drawable.icon_play2);
        imageView.setContentDescription(ji1.o(R.string.description_episode_status_play));
        imageView.setVisibility(8);
        Context contextRequireContext = forYouNewFragment.requireContext();
        contextRequireContext.getClass();
        View view2 = rf5Var.d;
        view2.getClass();
        a aVar = new a(contextRequireContext, rf5Var, view2, this.l);
        aVar.o = x4bVarB;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0105 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:30:0x00ca, B:35:0x00dd, B:39:0x00e5, B:43:0x00ec, B:46:0x00f1, B:48:0x00f9, B:49:0x00fd, B:51:0x0105, B:54:0x010d, B:56:0x0112, B:59:0x0117, B:61:0x011f, B:62:0x0123, B:64:0x012b), top: B:91:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:64:0x012b A[Catch: Exception -> 0x00e8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e8, blocks: (B:30:0x00ca, B:35:0x00dd, B:39:0x00e5, B:43:0x00ec, B:46:0x00f1, B:48:0x00f9, B:49:0x00fd, B:51:0x0105, B:54:0x010d, B:56:0x0112, B:59:0x0117, B:61:0x011f, B:62:0x0123, B:64:0x012b), top: B:91:0x00ca }] */
    @Override // androidx.recyclerview.widget.q
    public final void onViewAttachedToWindow(c0 c0Var) {
        HallBookBean hallBookBean;
        int i2;
        ImageView.ScaleType scaleType;
        ImageView.ScaleType scaleType2;
        c0Var.getClass();
        super.onViewAttachedToWindow(c0Var);
        if (!(c0Var instanceof a)) {
            if (c0Var instanceof c5b) {
                c5b c5bVar = (c5b) c0Var;
                c5bVar.a();
                c5bVar.d();
                c5bVar.b();
                c5bVar.c.d.addOnLayoutChangeListener(c5bVar.f410h);
                c5bVar.c();
                return;
            }
            return;
        }
        a aVar = (a) c0Var;
        wi wiVar = aVar.e;
        VttSubtitleView vttSubtitleView = aVar.f;
        rf5 rf5Var = aVar.m;
        int bindingAdapterPosition = aVar.getBindingAdapterPosition();
        ObservableArrayList observableArrayList = this.j;
        if (observableArrayList == null || (hallBookBean = (HallBookBean) CollectionsKt.R(bindingAdapterPosition, observableArrayList)) == null) {
            return;
        }
        aVar.k = hallBookBean.getVideo_pic();
        aVar.j = do3.e(aVar.hashCode(), bindingAdapterPosition + "_" + hallBookBean.getChapter_id(), "_");
        String forYouEntityUUID = hallBookBean.getForYouEntityUUID(bindingAdapterPosition);
        forYouEntityUUID.getClass();
        if (wiVar != null) {
            wiVar.e(bindingAdapterPosition, forYouEntityUUID);
        }
        aVar.a(this.q);
        String forYouEntityUUID2 = hallBookBean.getForYouEntityUUID(bindingAdapterPosition);
        PlayInfo playInfo = hallBookBean.getPlayInfo();
        List<String> vtt_lang = hallBookBean.getVtt_lang();
        String str = vtt_lang != null ? (String) CollectionsKt.R(0, vtt_lang) : null;
        boolean z = false;
        long startPlayPosition = hallBookBean.getStartPlayPosition();
        int screen_mode = hallBookBean.getScreen_mode();
        if (hallBookBean.getVideo_type() == 5) {
            z = true;
        }
        String thumbnail_url = hallBookBean.getThumbnail_url();
        if (thumbnail_url == null) {
            thumbnail_url = "";
        }
        aVar.f(forYouEntityUUID2, playInfo, str, startPlayPosition, screen_mode, z, thumbnail_url, this.p, hallBookBean.getAspectRatio());
        FragmentActivity activity = this.k.getActivity();
        boolean z2 = activity != null && u8b.n(activity);
        int screen_mode2 = hallBookBean.getScreen_mode();
        try {
            ImageView imageView = (ImageView) aVar.itemView.findViewById(R.id.img_bg);
            if (imageView != null && (screen_mode2 == 0 || screen_mode2 == 1)) {
                if (screen_mode2 == 1) {
                    if (z69.c || z2) {
                        scaleType2 = ImageView.ScaleType.FIT_CENTER;
                        if (imageView.getScaleType() != scaleType2) {
                            imageView.setScaleType(scaleType2);
                        }
                    } else {
                        if ((wiVar != null ? wiVar.f3751i : null) == ReelScaleMode.SCALE_ASPECT_FIT) {
                            scaleType2 = ImageView.ScaleType.FIT_CENTER;
                            if (imageView.getScaleType() != scaleType2) {
                                imageView.setScaleType(scaleType2);
                            }
                        } else {
                            ImageView.ScaleType scaleType3 = ImageView.ScaleType.CENTER_CROP;
                            if (imageView.getScaleType() != scaleType3) {
                                imageView.setScaleType(scaleType3);
                            }
                        }
                    }
                } else if (z2) {
                    scaleType = ImageView.ScaleType.FIT_CENTER;
                    if (imageView.getScaleType() != scaleType) {
                        imageView.setScaleType(scaleType);
                    }
                } else {
                    if ((wiVar != null ? wiVar.f3751i : null) == ReelScaleMode.SCALE_ASPECT_FIT) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                        if (imageView.getScaleType() != scaleType) {
                            imageView.setScaleType(scaleType);
                        }
                    } else {
                        ImageView.ScaleType scaleType4 = ImageView.ScaleType.CENTER_CROP;
                        if (imageView.getScaleType() != scaleType4) {
                            imageView.setScaleType(scaleType4);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        boolean z3 = Math.abs(bindingAdapterPosition - this.o) == 2;
        if (z3 && this.o > 0) {
            aVar.n();
        }
        if (wiVar != null) {
            i2 = 0;
            wiVar.f3750h = false;
        } else {
            i2 = 0;
        }
        SeekBar seekBar = rf5Var.w;
        RelativeLayout relativeLayout = rf5Var.y;
        seekBar.setProgress(((((int) hallBookBean.getStartPlayPosition()) / 1000) / 5) * 5);
        if (z3) {
            aVar.h();
        }
        if (vttSubtitleView != null) {
            relativeLayout.setVisibility(i2);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            relativeLayout.addView(vttSubtitleView, layoutParams);
            com.newleaf.app.android.victor.player.realPlayer.c cVar = aVar.g;
            if (cVar != null) {
                cVar.d = hallBookBean.getScreen_mode();
            }
        }
        this.o = bindingAdapterPosition;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewDetachedFromWindow(c0 c0Var) {
        c0Var.getClass();
        super.onViewDetachedFromWindow(c0Var);
        if (!(c0Var instanceof a)) {
            if (c0Var instanceof c5b) {
                ((c5b) c0Var).a();
                return;
            }
            return;
        }
        a aVar = (a) c0Var;
        rf5 rf5Var = aVar.m;
        aVar.r();
        rw4 rw4Var = rf5Var.q;
        LottieAnimationView lottieAnimationView = rf5Var.t;
        rw4 rw4Var2 = rf5Var.q;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = rw4Var.r.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = rw4Var2.q.animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        lottieAnimationView.d();
        rw4Var2.r.clearAnimation();
        rw4Var2.q.clearAnimation();
        lottieAnimationView.clearAnimation();
        ImageView imageView = rf5Var.q.t;
        imageView.getClass();
        goa.i(imageView);
        aVar.l(this.q);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewRecycled(c0 c0Var) {
        c0Var.getClass();
        super.onViewRecycled(c0Var);
        if (!(c0Var instanceof a)) {
            if (c0Var instanceof c5b) {
                ((c5b) c0Var).a();
                return;
            }
            return;
        }
        a aVar = (a) c0Var;
        aVar.r();
        rf5 rf5Var = aVar.m;
        rw4 rw4Var = rf5Var.q;
        LottieAnimationView lottieAnimationView = rf5Var.t;
        rw4 rw4Var2 = rf5Var.q;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = rw4Var.r.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = rw4Var2.q.animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        lottieAnimationView.d();
        rw4Var2.r.clearAnimation();
        rw4Var2.q.clearAnimation();
        lottieAnimationView.clearAnimation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2, List list) {
        c0Var.getClass();
        list.getClass();
        if (!list.isEmpty()) {
            if (c0Var instanceof a) {
                a aVar = (a) c0Var;
                ObservableArrayList observableArrayList = this.j;
                observableArrayList.getClass();
                T t = observableArrayList.get(i2);
                t.getClass();
                HallBookBean hallBookBean = (HallBookBean) t;
                for (Object obj : list) {
                    if (obj == BaseForYouVideoListAdapter$NotifyType.LIKE) {
                        g(aVar, hallBookBean);
                    } else if (obj == BaseForYouVideoListAdapter$NotifyType.COLLECT) {
                        f(aVar, hallBookBean);
                    } else if (obj != BaseForYouVideoListAdapter$NotifyType.SHOW_DRAMA) {
                        if (obj == BaseForYouVideoListAdapter$NotifyType.LIKE_ANIMATION) {
                            c(aVar, false, hallBookBean);
                        } else if (obj == BaseForYouVideoListAdapter$NotifyType.COLLECT_ANIMATION) {
                            c(aVar, true, hallBookBean);
                        } else if (obj != BaseForYouVideoListAdapter$NotifyType.LEVEL_TAG) {
                            g(aVar, hallBookBean);
                            f(aVar, hallBookBean);
                        } else if (i2 == 0) {
                            aVar.u(hallBookBean);
                        }
                    }
                }
                return;
            }
            return;
        }
        onBindViewHolder(c0Var, i2);
    }
}
