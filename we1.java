package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class we1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ we1(ImageView imageView, boolean z, pr7 pr7Var) {
        this.a = 2;
        this.b = imageView;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        int i3 = R.drawable.icon_item_video_collect_empty;
        boolean z = this.c;
        ImageView imageView = this.b;
        switch (i2) {
            case 0:
                if (z) {
                    i3 = R.drawable.icon_item_video_collect;
                }
                imageView.setImageResource(i3);
                break;
            case 1:
                if (z) {
                    i3 = R.drawable.icon_item_video_collect;
                }
                imageView.setImageResource(i3);
                break;
            default:
                if (Intrinsics.b(imageView.getTag(), Boolean.valueOf(z))) {
                    imageView.setImageResource(z ? R.drawable.icon_collect_yellow_16 : R.drawable.icon_collect_white_16);
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(imageView.getContext(), R.anim.baner_text_anim_click_out);
                    animationLoadAnimation.setDuration(120L);
                    imageView.startAnimation(animationLoadAnimation);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ we1(ImageView imageView, boolean z, int i2) {
        this.a = i2;
        this.b = imageView;
        this.c = z;
    }
}
