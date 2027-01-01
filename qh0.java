package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.GlideException;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qh0 implements iv8 {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ String b;
    public final /* synthetic */ BaseVideoCardView c;
    public final /* synthetic */ TextView d;

    public qh0(ImageView imageView, String str, BaseVideoCardView baseVideoCardView, TextView textView) {
        this.a = imageView;
        this.b = str;
        this.c = baseVideoCardView;
        this.d = textView;
    }

    @Override // defpackage.iv8
    public final boolean c(Object obj, Object obj2) {
        ImageView imageView = this.a;
        if (!Intrinsics.b(imageView.getTag(R.id.key_tag_video_card_button_bg_url), this.b)) {
            return true;
        }
        this.d.setBackground(null);
        imageView.setVisibility(0);
        return false;
    }

    @Override // defpackage.iv8
    public final boolean h(GlideException glideException, Object obj) {
        ImageView imageView = this.a;
        if (!Intrinsics.b(imageView.getTag(R.id.key_tag_video_card_button_bg_url), this.b)) {
            return true;
        }
        imageView.setVisibility(4);
        this.c.setVideoCardButtonFallbackBackground(this.d);
        return true;
    }
}
