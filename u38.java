package defpackage;

import android.graphics.RectF;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.LinkedList;
import razerdp.basepopup.a;
import razerdp.basepopup.b;
import razerdp.basepopup.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class u38 extends FrameLayout implements dg0 {
    public rl7 a;
    public a b;
    public RectF c;

    @Override // defpackage.dg0
    public final void a(Message message) {
        a aVar;
        AlphaAnimation alphaAnimation;
        rl7 rl7Var;
        a aVar2;
        AlphaAnimation alphaAnimation2;
        int i2 = message.what;
        if (i2 != 1) {
            if (i2 != 2 || (rl7Var = this.a) == null || (aVar2 = (a) rl7Var.c) == null) {
                return;
            }
            int i3 = aVar2.f4029i;
            if ((i3 & 128) == 0 || ((ef) rl7Var.b) == null || (alphaAnimation2 = aVar2.o) == null) {
                return;
            }
            if ((i3 & 16777216) != 0 && aVar2.s > 0 && (aVar2.p || alphaAnimation2.getDuration() <= 0)) {
                a aVar3 = (a) rl7Var.c;
                aVar3.o.setDuration(aVar3.s + 50);
            }
            ((ef) rl7Var.b).startAnimation(((a) rl7Var.c).o);
            return;
        }
        rl7 rl7Var2 = this.a;
        if (rl7Var2 == null || (aVar = (a) rl7Var2.c) == null) {
            return;
        }
        int i4 = aVar.f4029i;
        if ((i4 & 128) == 0 || ((ef) rl7Var2.b) == null || (alphaAnimation = aVar.n) == null) {
            return;
        }
        if ((i4 & 16777216) != 0 && aVar.r > 0 && (aVar.p || alphaAnimation.getDuration() == 0)) {
            a aVar4 = (a) rl7Var2.c;
            aVar4.n.setDuration(aVar4.r + 50);
        }
        ((ef) rl7Var2.b).startAnimation(((a) rl7Var2.c).n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        r38 r38Var;
        c cVar;
        LinkedList linkedList;
        int iIndexOf;
        a aVar = this.b;
        if (aVar != null) {
            if ((aVar.f4029i & 8) == 0) {
                motionEvent.offsetLocation(0.0f, w38.a());
            }
            a aVar2 = this.b;
            this.c.contains(motionEvent.getRawX(), motionEvent.getRawY());
            boolean zIsPressed = isPressed();
            b bVar = aVar2.a;
            if (bVar != null) {
                a aVar3 = bVar.c;
                if ((aVar3.f4029i & 1) != 0 && motionEvent.getAction() == 1 && zIsPressed) {
                    bVar.b(true);
                    z = true;
                } else {
                    z = false;
                }
                if ((aVar3.f4029i & 2) != 0) {
                    y38 y38Var = bVar.g.a;
                    c cVar2 = null;
                    if (y38Var != null && (cVar = y38Var.b) != null) {
                        HashMap map = stb.a;
                        rtb.a.getClass();
                        String strA = stb.a(cVar);
                        if (!TextUtils.isEmpty(strA) && (linkedList = (LinkedList) stb.a.get(strA)) != null && (iIndexOf = linkedList.indexOf(cVar) - 1) >= 0 && iIndexOf < linkedList.size()) {
                            cVar2 = (c) linkedList.get(iIndexOf);
                        }
                    }
                    if (cVar2 == null) {
                        if (z) {
                            motionEvent.setAction(3);
                        }
                        View view = bVar.a;
                        if (view != null) {
                            view.getRootView().dispatchTouchEvent(motionEvent);
                        } else {
                            bVar.d.getWindow().getDecorView().getRootView().dispatchTouchEvent(motionEvent);
                        }
                    } else if (!z && (r38Var = cVar2.b) != null) {
                        r38Var.dispatchTouchEvent(motionEvent);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
        rl7 rl7Var = this.a;
        if (rl7Var != null) {
            ef efVar = (ef) rl7Var.b;
            if (efVar != null) {
                efVar.b = null;
                rl7Var.b = null;
            } else {
                rl7Var.b = null;
            }
            this.a = null;
        }
        a aVar = this.b;
        if (aVar != null) {
            aVar.b.remove(this);
            this.b = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.c.set(i2, i3, i4, i5);
        super.onLayout(z, i2, i3, i4, i5);
    }
}
