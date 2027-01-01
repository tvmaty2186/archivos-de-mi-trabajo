package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nr1 extends Handler {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public Object c;

    public nr1(wa6 wa6Var) {
        this.b = new WeakReference(wa6Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i2 = this.a;
        Object obj = this.b;
        int i3 = 3;
        int i4 = 2;
        int i5 = 1;
        switch (i2) {
            case 0:
                message.getClass();
                if (message.what == 256) {
                    ContinuousWatchView2 continuousWatchView2 = (ContinuousWatchView2) obj;
                    LinearInterpolator linearInterpolator = continuousWatchView2.w;
                    DecelerateInterpolator decelerateInterpolator = continuousWatchView2.v;
                    if (continuousWatchView2.isAttachedToWindow() && continuousWatchView2.F == null) {
                        Context context = continuousWatchView2.getContext();
                        context.getClass();
                        int i6 = u8b.p(context) ? 1 : -1;
                        ConstraintLayout constraintLayout = continuousWatchView2.s.r;
                        int i7 = 0;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, "translationX", 0.0f, constraintLayout.getMeasuredWidth() * i6);
                        objectAnimatorOfFloat.setDuration(400L);
                        objectAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                        objectAnimatorOfFloat.addListener(new mr1(continuousWatchView2, i5));
                        gf8.f(objectAnimatorOfFloat, null, 3);
                        ValueAnimator valueAnimator = continuousWatchView2.y;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        FrameLayout frameLayout = continuousWatchView2.s.s;
                        frameLayout.getClass();
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd() : 0, (continuousWatchView2.s.s.getLeft() - continuousWatchView2.s.q.getRight()) - goa.e(58.0f));
                        valueAnimatorOfInt.addUpdateListener(new ir1(continuousWatchView2, i3));
                        valueAnimatorOfInt.setDuration(165L);
                        valueAnimatorOfInt.setInterpolator(decelerateInterpolator);
                        valueAnimatorOfInt.addListener(new mr1(continuousWatchView2, i4));
                        gf8.f(valueAnimatorOfInt, null, 3);
                        continuousWatchView2.y = valueAnimatorOfInt;
                        ValueAnimator valueAnimator2 = continuousWatchView2.z;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(ji1.g(R.color.color_141414), 0);
                        valueAnimatorOfArgb.setDuration(133L);
                        valueAnimatorOfArgb.setStartDelay(133L);
                        valueAnimatorOfArgb.setInterpolator(linearInterpolator);
                        valueAnimatorOfArgb.addUpdateListener(new ir1(continuousWatchView2, 4));
                        gf8.f(valueAnimatorOfArgb, null, 3);
                        continuousWatchView2.z = valueAnimatorOfArgb;
                        ValueAnimator valueAnimator3 = continuousWatchView2.A;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(continuousWatchView2.x, new float[]{z69.b(49.0f), z69.b(64.0f), 0.0f, 0.0f, 0.0f}, new float[]{z69.b(60.0f), z69.b(78.0f), z69.b(8.0f), z69.b(8.0f), 1.0f});
                        valueAnimatorOfObject.addUpdateListener(new ir1(continuousWatchView2, 5));
                        valueAnimatorOfObject.setInterpolator(decelerateInterpolator);
                        valueAnimatorOfObject.setDuration(366L);
                        valueAnimatorOfObject.setStartDelay(233L);
                        gf8.f(valueAnimatorOfObject, null, 3);
                        continuousWatchView2.A = valueAnimatorOfObject;
                        ValueAnimator valueAnimator4 = continuousWatchView2.B;
                        if (valueAnimator4 != null) {
                            valueAnimator4.cancel();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, continuousWatchView2.getContext().getResources().getDimension(R.dimen.v_book_poster_image_radius));
                        valueAnimatorOfFloat.addUpdateListener(new ir1(continuousWatchView2, i7));
                        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
                        valueAnimatorOfFloat.setDuration(133L);
                        valueAnimatorOfFloat.setStartDelay(233L);
                        gf8.f(valueAnimatorOfFloat, null, 3);
                        continuousWatchView2.B = valueAnimatorOfFloat;
                        ValueAnimator valueAnimator5 = continuousWatchView2.C;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat2.addUpdateListener(new ir1(continuousWatchView2, i5));
                        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
                        valueAnimatorOfFloat2.setDuration(233L);
                        gf8.f(valueAnimatorOfFloat2, null, 3);
                        continuousWatchView2.C = valueAnimatorOfFloat2;
                        return;
                    }
                    return;
                }
                return;
            default:
                WeakReference weakReference = (WeakReference) obj;
                WeakReference weakReference2 = (WeakReference) this.c;
                if (weakReference2 == null || weakReference2.get() == null || weakReference.get() == null) {
                    return;
                }
                Bundle data = message.getData();
                te6.f0(data);
                wa6 wa6Var = (wa6) weakReference.get();
                Messenger messenger = (Messenger) ((WeakReference) this.c).get();
                try {
                    int i8 = message.what;
                    if (i8 == 1) {
                        te6.f0(data.getBundle("data_root_hints"));
                        data.getString("data_media_item_id");
                        wa6Var.getClass();
                        return;
                    }
                    if (i8 == 2) {
                        wa6Var.getClass();
                        return;
                    }
                    if (i8 != 3) {
                        message.toString();
                        return;
                    }
                    te6.f0(data.getBundle("data_options"));
                    te6.f0(data.getBundle("data_notify_children_changed_options"));
                    String string = data.getString("data_media_item_id");
                    data.getParcelableArrayList("data_media_item_list");
                    if (wa6Var.g == messenger && wa6Var.e.get(string) != null) {
                        throw new ClassCastException();
                    }
                    return;
                } catch (BadParcelableException unused) {
                    Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                    if (message.what == 1) {
                        wa6Var.getClass();
                        return;
                    }
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr1(ContinuousWatchView2 continuousWatchView2, Context context, Looper looper) {
        super(looper);
        this.b = continuousWatchView2;
        this.c = context;
    }
}
