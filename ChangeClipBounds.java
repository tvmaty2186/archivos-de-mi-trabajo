package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.R;
import defpackage.bfb;
import defpackage.cp8;
import defpackage.wja;
import defpackage.z31;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ChangeClipBounds extends Transition {
    public static final String[] F = {"android:clipBounds:clip"};
    public static final Rect G = new Rect();

    public ChangeClipBounds(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static void N(wja wjaVar, boolean z) {
        View view = wjaVar.b;
        HashMap map = wjaVar.a;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z ? (Rect) view.getTag(R.id.transition_clip) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != G ? clipBounds : null;
        map.put("android:clipBounds:clip", rect);
        if (rect == null) {
            map.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // androidx.transition.Transition
    public final void d(wja wjaVar) {
        N(wjaVar, false);
    }

    @Override // androidx.transition.Transition
    public final void g(wja wjaVar) {
        N(wjaVar, true);
    }

    @Override // androidx.transition.Transition
    public final Animator k(ViewGroup viewGroup, wja wjaVar, wja wjaVar2) {
        if (wjaVar == null) {
            return null;
        }
        HashMap map = wjaVar.a;
        if (wjaVar2 == null) {
            return null;
        }
        View view = wjaVar2.b;
        HashMap map2 = wjaVar2.a;
        if (!map.containsKey("android:clipBounds:clip") || !map2.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) map.get("android:clipBounds:clip");
        Rect rect2 = (Rect) map2.get("android:clipBounds:clip");
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) map.get("android:clipBounds:bounds") : rect;
        Rect rect4 = rect2 == null ? (Rect) map2.get("android:clipBounds:bounds") : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        view.setClipBounds(rect);
        Rect rect5 = new Rect();
        cp8 cp8Var = new cp8(1);
        cp8Var.b = rect5;
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, bfb.c, cp8Var, rect3, rect4);
        z31 z31Var = new z31(view, rect, rect2);
        objectAnimatorOfObject.addListener(z31Var);
        a(z31Var);
        return objectAnimatorOfObject;
    }

    @Override // androidx.transition.Transition
    public final String[] q() {
        return F;
    }

    @Override // androidx.transition.Transition
    public final boolean t() {
        return true;
    }
}
