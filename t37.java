package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t37 implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t37(int i2, e eVar, boolean z) {
        this.c = i2;
        this.d = eVar;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        int i3 = this.c;
        boolean z = this.b;
        Object obj2 = this.d;
        switch (i2) {
            case 0:
                e eVar = (e) obj2;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                if (i3 == eVar.N) {
                    boolean z2 = false;
                    eVar.L = false;
                    eVar.m.setValue(Boolean.valueOf(z));
                    if (z && eVar.w.isEmpty()) {
                        z2 = true;
                    }
                    eVar.o.setValue(Boolean.valueOf(z2));
                    if (!z2) {
                        eVar.c.setValue(errException);
                    }
                }
                break;
            default:
                ImageView imageView = (ImageView) obj2;
                if (Intrinsics.b(imageView.getTag(), Boolean.valueOf(z))) {
                    if (z) {
                        i3 = R.drawable.icon_collect_yellow_16;
                    }
                    imageView.setImageResource(i3);
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(imageView.getContext(), R.anim.baner_text_anim_click_out);
                    animationLoadAnimation.setDuration(120L);
                    imageView.startAnimation(animationLoadAnimation);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ t37(ImageView imageView, boolean z, int i2) {
        this.d = imageView;
        this.b = z;
        this.c = i2;
    }
}
