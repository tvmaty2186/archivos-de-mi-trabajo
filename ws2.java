package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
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
public final class ws2 extends a {
    public final x85 c;
    public Pair d;
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws2(ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_discover_staggered_grid_recommend_layout, cVar, true);
        cVar.getClass();
        this.c = new x85();
        this.e = r32.f() != 0;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, e eVar) {
        int i2;
        HallBookBean hallBookBean;
        String strO;
        String str;
        String name;
        holder.getClass();
        eVar.getClass();
        b(holder, eVar);
        w7b dataBinding = holder.getDataBinding();
        g85 g85Var = dataBinding instanceof g85 ? (g85) dataBinding : null;
        if (g85Var != null) {
            TextView textView = g85Var.y;
            ImageView imageView = g85Var.s;
            TextView textView2 = g85Var.x;
            TextView textView3 = g85Var.z;
            TextView textView4 = g85Var.A;
            TextView textView5 = g85Var.w;
            FrameLayout frameLayout = g85Var.r;
            LinearLayout linearLayout = g85Var.u;
            c cVar = this.a;
            int i3 = cVar.n;
            String strS = cVar.s();
            String strA = eVar.a();
            HallBookBean hallBookBean2 = eVar.b;
            ImageView imageView2 = g85Var.t;
            Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
            Pair pair = this.d;
            boolean zNeedLoadImageForARGB8888 = hallBookBean2.needLoadImageForARGB8888();
            Pair pair2 = this.d;
            f6c.A(imageView2, strA, numValueOf, null, null, pair, zNeedLoadImageForARGB8888, pair2 != null ? (Integer) pair2.getFirst() : null, 5304);
            if (this.e) {
                String gif_pic = hallBookBean2.getGif_pic();
                if (gif_pic == null || gif_pic.length() == 0) {
                    imageView.getClass();
                    imageView.setVisibility(8);
                } else {
                    imageView.getClass();
                    imageView.setVisibility(0);
                    Set set = x94.a;
                    String gif_pic2 = hallBookBean2.getGif_pic();
                    imageView.getClass();
                    x94.k(gif_pic2, imageView, R.drawable.bg_transparent, R.drawable.bg_transparent, this.d);
                }
            } else {
                imageView.getClass();
                imageView.setVisibility(8);
            }
            if (z69.c) {
                frameLayout.getClass();
                u8b.a(frameLayout, 0, Integer.valueOf(goa.e(20.0f)));
                textView2.setTextSize(10.0f);
            } else {
                frameLayout.getClass();
                u8b.a(frameLayout, 0, Integer.valueOf(goa.e(24.0f)));
                textView2.setTextSize(12.0f);
            }
            int display_continue = hallBookBean2.getDisplay_continue();
            View view = g85Var.v;
            if (display_continue == 1) {
                view.getClass();
                view.setVisibility(8);
                textView5.getClass();
                textView5.setVisibility(8);
                textView.getClass();
                textView.setVisibility(8);
                frameLayout.getClass();
                frameLayout.setVisibility(0);
                hallBookBean = hallBookBean2;
            } else {
                view.getClass();
                view.setVisibility(0);
                frameLayout.getClass();
                frameLayout.setVisibility(8);
                if (eVar.n) {
                    textView5.getClass();
                    textView5.setVisibility(0);
                    if (hallBookBean2.is_preview() == 1) {
                        strO = ji1.o(R.string.trailer);
                    } else {
                        Locale locale = Locale.ENGLISH;
                        String strO2 = ji1.o(R.string.ep_d);
                        strO2.getClass();
                        strO = String.format(locale, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(hallBookBean2.getChapter_count())}, 1));
                    }
                    textView5.setText(strO);
                    i2 = 8;
                } else {
                    textView5.getClass();
                    i2 = 8;
                    textView5.setVisibility(8);
                }
                if (eVar.m) {
                    textView.getClass();
                    hallBookBean = hallBookBean2;
                    lb0.a0(textView, hallBookBean2.getBook_type(), hallBookBean2.getRead_count(), hallBookBean.getScore());
                } else {
                    hallBookBean = hallBookBean2;
                    textView.getClass();
                    textView.setVisibility(i2);
                }
            }
            String title = hallBookBean.getTitle();
            if (title == null || title.length() == 0) {
                title = null;
            }
            if (title == null && (title = hallBookBean.getBook_title()) == null) {
                title = "";
            }
            textView4.setText(title);
            CharSequence text = textView4.getText();
            if (text != null) {
                text.toString();
            }
            String copywriting = hallBookBean.getCopywriting();
            if (copywriting == null || copywriting.length() == 0) {
                copywriting = null;
            }
            linearLayout.getClass();
            x85 x85Var = this.c;
            x85Var.b(linearLayout);
            ArrayList arrayList = new ArrayList();
            RankTag rank_tag = hallBookBean.getRank_tag();
            String name2 = rank_tag != null ? rank_tag.getName() : null;
            if (name2 != null && name2.length() != 0) {
                RankTag rank_tag2 = hallBookBean.getRank_tag();
                if (rank_tag2 == null || (name = rank_tag2.getName()) == null) {
                    name = "";
                }
                TextView textViewA = x85Var.a(linearLayout, name, R.layout.view_discover_hot_text);
                if (textViewA != null) {
                    textViewA.setText(name);
                    arrayList.add(name);
                    goa.n(new we(eVar, 14, g85Var, this), textViewA);
                }
            }
            if (copywriting == null || copywriting.length() == 0) {
                textView3.getClass();
                textView3.setVisibility(8);
                List<TagBean> tag_list = hallBookBean.getTag_list();
                if (tag_list != null) {
                    for (TagBean tagBean : tag_list) {
                        String tagName = tagBean.getTagName();
                        String str2 = tagName == null ? "" : tagName;
                        if (str2.length() > 0) {
                            TextView textViewA2 = x85Var.a(linearLayout, str2, R.layout.view_discover_tag_text);
                            if (textViewA2 == null) {
                                break;
                            }
                            textViewA2.setText(str2);
                            String tagId = tagBean.getTagId();
                            if (tagId == null) {
                                tagId = str2;
                            }
                            arrayList.add(tagId);
                            str = strS;
                            goa.n(new vs2(g85Var, eVar, tagBean, str2, i3, str), textViewA2);
                        } else {
                            str = strS;
                        }
                        strS = str;
                    }
                }
            } else {
                textView3.getClass();
                textView3.setVisibility(0);
                textView3.setText(copywriting);
            }
            String str3 = strS;
            if (linearLayout.getChildCount() == 0) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
            }
            eVar.b(i3, str3, arrayList, getMLifecycleOwner());
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        int iC = hf4.c(hf4.g(), hf4.d(), hf4.f());
        this.c.a = iC;
        w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
        g85 g85Var = dataBinding instanceof g85 ? (g85) dataBinding : null;
        if (g85Var != null) {
            g85Var.r.setBackground(new g95(0.0f));
            ViewGroup.LayoutParams layoutParams = g85Var.t.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iC;
                i2 = (iC * 224) / 169;
                layoutParams.height = i2;
            } else {
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams2 = g85Var.s.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = iC;
                i2 = (iC * 224) / 169;
                layoutParams2.height = i2;
            }
            this.d = new Pair(Integer.valueOf(iC), Integer.valueOf(i2));
        }
        return holderOnCreateViewHolder;
    }
}
