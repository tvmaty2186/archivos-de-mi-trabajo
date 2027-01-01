package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.HalfScreenExtraLayoutManager;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.view.ExpandTextView;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wz7 extends SupperMultiViewBinder {
    public final PlayingDetailFragment a;
    public final k b;

    public wz7(PlayingDetailFragment playingDetailFragment, k kVar) {
        super(playingDetailFragment.getViewLifecycleOwner());
        this.a = playingDetailFragment;
        this.b = kVar;
    }

    public static void a(w65 w65Var, boolean z) {
        ImageView imageView = w65Var.q;
        imageView.getClass();
        imageView.setVisibility(!z ? 0 : 8);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        int serial_status;
        sz7 sz7Var = (sz7) c0Var;
        qz7 qz7Var = (qz7) obj;
        sz7Var.getClass();
        qz7Var.getClass();
        if (sz7Var.getDataBinding() instanceof qc5) {
            w7b dataBinding = sz7Var.getDataBinding();
            qc5 qc5Var = dataBinding instanceof qc5 ? (qc5) dataBinding : null;
            if (qc5Var != null) {
                try {
                    KoLevelTagView koLevelTagView = qc5Var.D;
                    FrameLayout frameLayout = qc5Var.q;
                    TextView textView = qc5Var.A;
                    RecyclerView recyclerView = qc5Var.t;
                    RecyclerView recyclerView2 = qc5Var.u;
                    TextView textView2 = qc5Var.B;
                    ImageView imageView = qc5Var.s;
                    ExpandTextView expandTextView = qc5Var.w;
                    TextView textView3 = qc5Var.z;
                    TextView textView4 = qc5Var.C;
                    sp4 sp4Var = qz7Var.m;
                    if (sp4Var != null) {
                        f6c.A(qc5Var.r, sp4Var.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(72.0f)), Integer.valueOf(z69.a(96.0f))), false, Integer.valueOf(goa.e(72.0f)), 6072);
                        textView.getClass();
                        sp4Var.getBook_title();
                        textView.setText(sp4Var.getBook_title());
                        String str = qz7Var.n;
                        String string = str != null ? StringsKt.x0(str).toString() : null;
                        String str2 = "";
                        if (string == null) {
                            string = "";
                        }
                        if (!xxa.a.i0() || 1 > (serial_status = sp4Var.getSerial_status()) || serial_status >= 3) {
                            imageView.getClass();
                            imageView.setVisibility(8);
                            textView3.getClass();
                            textView3.setVisibility(8);
                            textView2.getClass();
                            textView2.setVisibility(8);
                            if (string.length() > 0) {
                                textView4.getClass();
                                textView4.setVisibility(0);
                                textView4.setText(string);
                            } else {
                                textView4.getClass();
                                textView4.setVisibility(8);
                            }
                        } else {
                            int latest_episode = sp4Var.getLatest_episode();
                            if (string.length() > 0) {
                                textView4.getClass();
                                textView4.setVisibility(0);
                                textView4.setText(string);
                            } else {
                                textView4.getClass();
                                textView4.setVisibility(8);
                            }
                            if (latest_episode > 0) {
                                if (string.length() > 0) {
                                    imageView.getClass();
                                    imageView.setVisibility(0);
                                } else {
                                    imageView.getClass();
                                    imageView.setVisibility(8);
                                }
                                textView3.getClass();
                                textView3.setVisibility(0);
                                textView3.setText(qc5Var.d.getContext().getString(R.string.serial_book_updated_to_episode, Integer.valueOf(latest_episode)));
                            } else {
                                imageView.getClass();
                                imageView.setVisibility(8);
                                textView3.getClass();
                                textView3.setVisibility(8);
                            }
                            String schedule_text = sp4Var.getSchedule_text();
                            String string2 = schedule_text != null ? StringsKt.x0(schedule_text).toString() : null;
                            if (string2 != null) {
                                str2 = string2;
                            }
                            if (str2.length() > 0) {
                                textView2.getClass();
                                textView2.setVisibility(0);
                                textView2.setText(str2);
                            } else {
                                textView2.getClass();
                                textView2.setVisibility(8);
                            }
                        }
                        frameLayout.setVisibility(sp4Var.getRank_tag() != null ? 0 : 8);
                        RankTag rank_tag = sp4Var.getRank_tag();
                        if (rank_tag != null) {
                            qc5Var.y.setText(rank_tag.getName());
                        }
                        goa.n(new qv7(6, sp4Var, this), frameLayout);
                        expandTextView.setClickExpandAction(new rz7(qc5Var, 0));
                        goa.n(new l25(qc5Var, 25), qc5Var.v);
                        expandTextView.setRealWidth(z69.i() - z69.a(32.0f));
                        sp4Var.getSpecial_desc();
                        expandTextView.setContentText(sp4Var.getSpecial_desc());
                        List tagList = sp4Var.getTagList();
                        if (tagList == null || tagList.isEmpty()) {
                            recyclerView2.setVisibility(8);
                        } else {
                            recyclerView2.setVisibility(0);
                            List<? extends Object> tagList2 = sp4Var.getTagList();
                            if (tagList2 != null) {
                                q adapter = recyclerView2.getAdapter();
                                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                                if (observableListMultiTypeAdapter != null) {
                                    observableListMultiTypeAdapter.setItems(tagList2);
                                    observableListMultiTypeAdapter.notifyDataSetChanged();
                                }
                            }
                        }
                        List iCast = sp4Var.getICast();
                        if (iCast == null || iCast.isEmpty()) {
                            recyclerView.setVisibility(8);
                        } else {
                            recyclerView.setVisibility(0);
                            q adapter2 = recyclerView.getAdapter();
                            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = adapter2 instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter2 : null;
                            if (observableListMultiTypeAdapter2 != null) {
                                List<? extends Object> iCast2 = sp4Var.getICast();
                                if (iCast2 == null) {
                                    iCast2 = new ArrayList<>();
                                }
                                observableListMultiTypeAdapter2.setItems(iCast2);
                                observableListMultiTypeAdapter2.notifyDataSetChanged();
                            }
                        }
                        KoreanRating korean_rating = sp4Var.getKorean_rating();
                        if (korean_rating != null) {
                            koLevelTagView.r(korean_rating, true);
                            koLevelTagView.setVisibility(0);
                        }
                        PlayingDetailFragment playingDetailFragment = this.a;
                        PlayingDetailFragment playingDetailFragment2 = playingDetailFragment != null ? playingDetailFragment : null;
                        if (playingDetailFragment2 != null) {
                            playingDetailFragment2.y(sp4Var);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        qc5 qc5Var = (qc5) z02.c(layoutInflater, R.layout.item_playing_detail_des, viewGroup, false);
        qc5Var.s(getMLifecycleOwner());
        RecyclerView recyclerView = qc5Var.u;
        recyclerView.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        PlayingDetailFragment playingDetailFragment = this.a;
        observableListMultiTypeAdapter.register(TagBean.class, (ItemViewDelegate) new vz7(this, playingDetailFragment.getViewLifecycleOwner()));
        recyclerView.addItemDecoration(new rl9(0, z69.a(8.0f), 0, false));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        RecyclerView recyclerView2 = qc5Var.t;
        recyclerView2.getClass();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter2.register(Cast.class, (ItemViewDelegate) new tz7(this, playingDetailFragment.getViewLifecycleOwner()));
        recyclerView2.setNestedScrollingEnabled(false);
        recyclerView2.setOverScrollMode(2);
        rl9 rl9Var = new rl9(0, z69.a(16.0f), 0, true);
        u8b.b(rl9Var);
        recyclerView2.addItemDecoration(rl9Var);
        recyclerView2.setLayoutManager(new HalfScreenExtraLayoutManager(recyclerView2));
        recyclerView2.setAdapter(observableListMultiTypeAdapter2);
        return new sz7(qc5Var);
    }
}
