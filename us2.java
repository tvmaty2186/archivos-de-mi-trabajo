package defpackage;

import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.a;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class us2 extends a {
    public final x85 c;
    public Pair d;
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us2(ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_discover_staggered_grid_recommend_v2_layout, cVar, true);
        cVar.getClass();
        this.c = new x85();
        this.e = r32.f() != 0;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, e eVar) {
        HallBookBean hallBookBean;
        int i2;
        String strO;
        int i3;
        String gif_pic;
        holder.getClass();
        eVar.getClass();
        b(holder, eVar);
        w7b dataBinding = holder.getDataBinding();
        h85 h85Var = dataBinding instanceof h85 ? (h85) dataBinding : null;
        if (h85Var != null) {
            TextView textView = h85Var.A;
            TextView textView2 = h85Var.y;
            TextView textView3 = h85Var.z;
            ImageView imageView = h85Var.t;
            FrameLayout frameLayout = h85Var.r;
            LinearLayout linearLayout = h85Var.v;
            c cVar = this.a;
            int i4 = cVar.n;
            String strS = cVar.s();
            ImageView imageView2 = h85Var.u;
            String strA = eVar.a();
            HallBookBean hallBookBean2 = eVar.b;
            Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
            Pair pair = this.d;
            boolean zNeedLoadImageForARGB8888 = hallBookBean2.needLoadImageForARGB8888();
            Pair pair2 = this.d;
            f6c.A(imageView2, strA, numValueOf, null, null, pair, zNeedLoadImageForARGB8888, pair2 != null ? (Integer) pair2.getFirst() : null, 5304);
            if (!this.e || (gif_pic = hallBookBean2.getGif_pic()) == null || gif_pic.length() == 0) {
                imageView.getClass();
                imageView.setVisibility(8);
            } else {
                imageView.getClass();
                imageView.setVisibility(0);
                Set set = x94.a;
                x94.k(hallBookBean2.getGif_pic(), imageView, R.drawable.bg_transparent, R.drawable.bg_transparent, this.d);
            }
            if (z69.c) {
                frameLayout.getClass();
                u8b.a(frameLayout, 0, Integer.valueOf(goa.e(20.0f)));
                textView3.setTextSize(10.0f);
            } else {
                frameLayout.getClass();
                u8b.a(frameLayout, 0, Integer.valueOf(goa.e(24.0f)));
                textView3.setTextSize(12.0f);
            }
            int display_continue = hallBookBean2.getDisplay_continue();
            View view = h85Var.w;
            if (display_continue == 1) {
                view.getClass();
                view.setVisibility(8);
                textView2.getClass();
                textView2.setVisibility(8);
                textView.getClass();
                textView.setVisibility(8);
                frameLayout.getClass();
                frameLayout.setVisibility(0);
                hallBookBean = hallBookBean2;
                i2 = 8;
            } else {
                view.getClass();
                view.setVisibility(0);
                frameLayout.getClass();
                frameLayout.setVisibility(8);
                if (eVar.n) {
                    textView2.getClass();
                    textView2.setVisibility(0);
                    if (hallBookBean2.is_preview() == 1) {
                        strO = ji1.o(R.string.trailer);
                    } else {
                        Locale locale = Locale.ENGLISH;
                        String strO2 = ji1.o(R.string.ep_d);
                        strO2.getClass();
                        strO = String.format(locale, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(hallBookBean2.getChapter_count())}, 1));
                    }
                    textView2.setText(strO);
                } else {
                    textView2.getClass();
                    textView2.setVisibility(8);
                }
                if (eVar.m) {
                    textView.getClass();
                    hallBookBean = hallBookBean2;
                    i2 = 8;
                    lb0.b0(textView, hallBookBean2.getBook_type(), hallBookBean2.getRead_count(), hallBookBean2.getScore());
                } else {
                    hallBookBean = hallBookBean2;
                    i2 = 8;
                    textView.getClass();
                    textView.setVisibility(8);
                }
            }
            AppCompatTextView appCompatTextView = h85Var.x;
            String book_title = hallBookBean.getBook_title();
            if (book_title == null) {
                book_title = "";
            }
            appCompatTextView.setText(book_title);
            linearLayout.getClass();
            x85 x85Var = this.c;
            x85Var.b(linearLayout);
            ArrayList arrayList = new ArrayList();
            RankTag rank_tag = hallBookBean.getRank_tag();
            String name = rank_tag != null ? rank_tag.getName() : null;
            if (name == null) {
                name = "";
            }
            int length = name.length();
            TextView textView4 = h85Var.B;
            if (length == 0) {
                textView4.getClass();
                textView4.setVisibility(i2);
                i3 = i2;
            } else {
                textView4.getClass();
                textView4.setVisibility(0);
                textView4.setText(name);
                arrayList.add(name);
                i3 = i2;
                goa.n(new ts2(eVar, rank_tag, name, h85Var, this, 0), textView4);
            }
            List<TagBean> tag_list = hallBookBean.getTag_list();
            if (tag_list != null) {
                for (TagBean tagBean : tag_list) {
                    String tagName = tagBean.getTagName();
                    if (tagName == null) {
                        tagName = "";
                    }
                    if (tagName.length() != 0) {
                        String strConcat = SubSlotAdStatusManager.SPLIT_S.concat(tagName);
                        TextView textViewA = x85Var.a(linearLayout, strConcat, R.layout.view_discover_tag_text_v2);
                        if (textViewA == null) {
                            break;
                        }
                        TextPaint paint = textViewA.getPaint();
                        paint.getClass();
                        textViewA.setText(bh7.V(paint, strConcat));
                        String tagId = tagBean.getTagId();
                        if (tagId != null) {
                            tagName = tagId;
                        }
                        arrayList.add(tagName);
                    }
                }
            }
            if (linearLayout.getChildCount() == 0) {
                linearLayout.setVisibility(i3);
            } else {
                linearLayout.setVisibility(0);
            }
            eVar.b(i4, strS, arrayList, getMLifecycleOwner());
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        int iC = hf4.c(hf4.g(), goa.e(8.0f), goa.e(4.0f));
        int i2 = (iC * 4) / 3;
        this.c.a = iC;
        w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
        h85 h85Var = dataBinding instanceof h85 ? (h85) dataBinding : null;
        if (h85Var != null) {
            View view = h85Var.d;
            view.getClass();
            u8b.r(goa.e(12.0f), view);
            FrameLayout frameLayout = h85Var.s;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = iC;
            layoutParams.height = i2;
            frameLayout.setLayoutParams(layoutParams);
            h85Var.r.setBackground(new g95(0.0f));
        }
        this.d = new Pair(Integer.valueOf(iC), Integer.valueOf(i2));
        return holderOnCreateViewHolder;
    }
}
