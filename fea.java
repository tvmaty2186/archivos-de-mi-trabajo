package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.rewards.widget.b;
import com.newleaf.app.android.victor.view.RoundImageView;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fea extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BaseEpisodeEntity f2766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f2767i;
    public final Function0 j;
    public final Lazy k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fea(Context context, BaseEpisodeEntity baseEpisodeEntity, Function0 function0, Function0 function1) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f2766h = baseEpisodeEntity;
        this.f2767i = function0;
        this.j = function1;
        this.k = a.b(new nw7(this, 18));
    }

    @Override // defpackage.td0
    public final void k() {
        dismiss();
        Function0 function0 = this.f2767i;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        Context context = this.d;
        context.getClass();
        ((Activity) context).finish();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int iA;
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        super.onCreate(bundle);
        Lazy lazy = this.k;
        jk2 jk2Var = (jk2) lazy.getValue();
        Context context = this.d;
        if (jk2Var != null) {
            goa.n(new eea(this, 0), jk2Var.s);
            TextView textView = jk2Var.q;
            context.getClass();
            textView.setBackground(new b(context, goa.e(6.0f)));
        }
        Window window = getWindow();
        if (window != null && (attributes2 = window.getAttributes()) != null) {
            attributes2.dimAmount = 0.7f;
        }
        Window window2 = getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -2;
        }
        jk2 jk2Var2 = (jk2) lazy.getValue();
        if (jk2Var2 != null) {
            RoundImageView roundImageView = jk2Var2.s;
            roundImageView.getClass();
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.getClass();
            if (z69.m((Activity) context)) {
                iA = z69.a(330.0f);
            } else {
                context.getClass();
                if (u8b.o(context)) {
                    iA = z69.a(330.0f);
                } else {
                    iA = z69.i() - z69.a(60.0f);
                }
            }
            layoutParams.width = iA;
            roundImageView.setLayoutParams(layoutParams);
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        String book_id;
        String chapter_id;
        super.show();
        c cVar = lt8.a;
        String str = "";
        BaseEpisodeEntity baseEpisodeEntity = this.f2766h;
        if (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) {
            book_id = "";
        }
        Pair pair = new Pair("_story_id", book_id);
        if (baseEpisodeEntity != null && (chapter_id = baseEpisodeEntity.getChapter_id()) != null) {
            str = chapter_id;
        }
        int i2 = 1;
        c.i0(cVar, "show", "story_to_earn_reward_popup", "chap_play_scene", "player", c94.H(kotlin.collections.b.g(pair, new Pair("_chap_id", str), new Pair("_chap_order_id", String.valueOf(baseEpisodeEntity != null ? baseEpisodeEntity.getSerial_number() : 1)))), 32);
        Lazy lazy = this.k;
        ((jk2) lazy.getValue()).s.setBackgroundResource(R.drawable.dialog_earn_rewards_img);
        ImageView imageView = ((jk2) lazy.getValue()).r;
        imageView.getClass();
        imageView.setVisibility(0);
        goa.n(new eea(this, i2), ((jk2) lazy.getValue()).r);
    }
}
