package defpackage;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.Cast;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y25 extends c0 implements fn4 {
    public final dz7 c;
    public InteractNewPlayerPanelView d;
    public SameCastDialog e;

    public y25(dz7 dz7Var) {
        super(dz7Var.d);
        this.c = dz7Var;
    }

    public final void a(a aVar, BaseEpisodeEntity baseEpisodeEntity, InteractClipEntity interactClipEntity) {
        InteractPlayletEntity interactPlayletEntity;
        String sort_name;
        baseEpisodeEntity.getClass();
        if (aVar == null || (interactPlayletEntity = aVar.r) == null) {
            return;
        }
        int i2 = 0;
        boolean zB = interactClipEntity != null ? x05.b(interactClipEntity) : false;
        dz7 dz7Var = this.c;
        ConstraintLayout constraintLayout = dz7Var.y;
        TextView textView = dz7Var.O;
        TextView textView2 = dz7Var.P;
        constraintLayout.getClass();
        constraintLayout.setVisibility(zB ? 4 : 0);
        SeekBar seekBar = dz7Var.K;
        seekBar.getClass();
        seekBar.setVisibility(zB ? 4 : 0);
        BookDetailSeries bookDetailSeries = aVar.G;
        String string = (bookDetailSeries == null || (sort_name = bookDetailSeries.getSort_name()) == null) ? null : StringsKt.x0(sort_name).toString();
        if (string == null) {
            string = "";
        }
        textView2.setText(string);
        textView2.setVisibility(string.length() > 0 ? 0 : 8);
        textView.getClass();
        textView.getClass();
        w34.k(textView, new wd0(baseEpisodeEntity, 14, interactPlayletEntity, aVar));
        LinearLayout linearLayout = dz7Var.z;
        if (textView2.getVisibility() != 0) {
            return;
        }
        x25 x25Var = new x25(this, i2);
        if (linearLayout.getWidth() > 0) {
            x25Var.invoke();
        } else {
            linearLayout.post(new lw3(x25Var, 11));
        }
    }

    public final void b(a aVar) {
        aVar.getClass();
        InteractPlayletEntity interactPlayletEntity = aVar.r;
        if (interactPlayletEntity == null) {
            return;
        }
        dz7 dz7Var = this.c;
        TextView textView = dz7Var.r.C;
        textView.getClass();
        w34.r(textView);
        dz7Var.r.C.setText(mq5.r(interactPlayletEntity.getCollect_count()));
        if (interactPlayletEntity.is_collect() == 1) {
            dz7Var.r.r.setImageResource(R.drawable.icon_item_video_collect_40);
            dz7Var.r.r.setContentDescription(ji1.o(R.string.description_un_collect));
        } else {
            dz7Var.r.r.setImageResource(R.drawable.icon_item_video_collect_none_40);
            dz7Var.r.r.setContentDescription(ji1.o(R.string.description_collect));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    public final void c(a aVar) {
        InteractPlayletEntity interactPlayletEntity;
        boolean z;
        y25 y25Var;
        a aVar2;
        List<TagBean> tag_list;
        List<Cast> cast;
        AiContentTag ai_tag;
        if (aVar == null || (interactPlayletEntity = aVar.r) == null) {
            return;
        }
        boolean zIsInstanceEntity = interactPlayletEntity.getIsInstanceEntity();
        dz7 dz7Var = this.c;
        if (zIsInstanceEntity) {
            ConstraintLayout constraintLayout = dz7Var.r.x;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            LinearLayout linearLayout = dz7Var.r.y;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            return;
        }
        qw4 qw4Var = dz7Var.r;
        qw4 qw4Var2 = dz7Var.r;
        ConstraintLayout constraintLayout2 = qw4Var.x;
        constraintLayout2.getClass();
        constraintLayout2.setVisibility(0);
        LinearLayout linearLayout2 = qw4Var2.y;
        linearLayout2.getClass();
        linearLayout2.setVisibility(0);
        if (xxa.a.X() && (ai_tag = interactPlayletEntity.getAi_tag()) != null) {
            z = ai_tag.getEnabled();
        }
        AppCompatTextView appCompatTextView = qw4Var2.B;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(z ? 0 : 8);
        qw4Var2.K.setText(interactPlayletEntity.getBook_title());
        qw4Var2.D.setContentText(interactPlayletEntity.getSpecial_desc());
        qw4Var2.D.getClass();
        interactPlayletEntity.getSpecial_desc();
        TextView textView = qw4Var2.I;
        InteractPlayletEntity interactPlayletEntity2 = aVar.r;
        TagBean tagBean = null;
        Cast cast2 = (interactPlayletEntity2 == null || (cast = interactPlayletEntity2.getCast()) == null) ? null : (Cast) CollectionsKt.firstOrNull(cast);
        if (cast2 == null) {
            textView.getClass();
            textView.setVisibility(8);
            textView.setOnClickListener(null);
            y25Var = this;
            aVar2 = aVar;
        } else {
            textView.getClass();
            textView.setVisibility(0);
            qw4Var2.I.setText(cast2.getActor_name());
            lb0.Z(textView, cast2.getActor_pic(), goa.e(16.0f));
            y25Var = this;
            aVar2 = aVar;
            goa.n(new pe(interactPlayletEntity, cast2, aVar2, y25Var, 9), textView);
        }
        TextView textView2 = qw4Var2.J;
        InteractPlayletEntity interactPlayletEntity3 = aVar2.r;
        if (interactPlayletEntity3 != null && (tag_list = interactPlayletEntity3.getTag_list()) != null) {
            tagBean = (TagBean) CollectionsKt.firstOrNull(tag_list);
        }
        TagBean tagBean2 = tagBean;
        if (tagBean2 == null) {
            textView2.getClass();
            textView2.setVisibility(8);
        } else {
            textView2.getClass();
            textView2.setVisibility(0);
            textView2.setText(tagBean2.getTagName());
            goa.n(new pe(interactPlayletEntity, tagBean2, aVar2, y25Var, 10), textView2);
        }
    }

    public final void d(BaseEpisodeEntity baseEpisodeEntity) {
        baseEpisodeEntity.getClass();
        dz7 dz7Var = this.c;
        TextView textView = dz7Var.r.G;
        textView.getClass();
        w34.r(textView);
        dz7Var.r.G.setText(mq5.r(baseEpisodeEntity.getLike_count()));
        if (baseEpisodeEntity.getIs_like() == 1) {
            dz7Var.r.t.setImageResource(R.drawable.icon_item_video_like2);
            dz7Var.r.t.setContentDescription(ji1.o(R.string.description_dislike));
        } else {
            dz7Var.r.t.setImageResource(R.drawable.icon_item_video_like_none);
            dz7Var.r.t.setContentDescription(ji1.o(R.string.description_like));
        }
    }

    public final void e(String str) {
        str.getClass();
        dz7 dz7Var = this.c;
        dz7Var.w.setVisibility(0);
        Set set = x94.a;
        ImageView imageView = dz7Var.w;
        imageView.getClass();
        x94.g(str, imageView, null, null, null, new Pair(Integer.valueOf(z69.a(560.0f)), Integer.valueOf(z69.a(960.0f))), false, false, false, null, 8156);
    }
}
