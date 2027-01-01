package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.c0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v82 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ b92 c;

    public /* synthetic */ v82(b92 b92Var, ArrayList arrayList, int i2) {
        this.a = i2;
        this.c = b92Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        int i2 = this.a;
        int i3 = 0;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                int size = arrayList.size();
                while (true) {
                    b92 b92Var = this.c;
                    if (i3 >= size) {
                        arrayList.clear();
                        b92Var.m.remove(arrayList);
                    } else {
                        Object obj = arrayList.get(i3);
                        i3++;
                        a92 a92Var = (a92) obj;
                        c0 c0Var = a92Var.a;
                        int i4 = a92Var.b;
                        int i5 = a92Var.c;
                        int i6 = a92Var.d;
                        int i7 = a92Var.e;
                        b92Var.getClass();
                        View view = c0Var.itemView;
                        int i8 = i6 - i4;
                        int i9 = i7 - i5;
                        if (i8 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i9 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        b92Var.p.add(c0Var);
                        viewPropertyAnimatorAnimate.setDuration(b92Var.e).setListener(new x82(b92Var, c0Var, i8, view, i9, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                int size2 = arrayList.size();
                while (true) {
                    b92 b92Var2 = this.c;
                    if (i3 >= size2) {
                        arrayList.clear();
                        b92Var2.n.remove(arrayList);
                        break;
                    } else {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        z82 z82Var = (z82) obj2;
                        ArrayList arrayList2 = b92Var2.r;
                        long j = b92Var2.f;
                        c0 c0Var2 = z82Var.a;
                        View view2 = c0Var2 == null ? null : c0Var2.itemView;
                        c0 c0Var3 = z82Var.b;
                        View view3 = c0Var3 != null ? c0Var3.itemView : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(z82Var.a);
                            duration.translationX(z82Var.e - z82Var.c);
                            duration.translationY(z82Var.f - z82Var.d);
                            duration.alpha(0.0f).setListener(new y82(b92Var2, z82Var, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList2.add(z82Var.b);
                            c = 0;
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new y82(b92Var2, z82Var, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        } else {
                            c = 0;
                        }
                    }
                }
                break;
            default:
                int size3 = arrayList.size();
                while (true) {
                    b92 b92Var3 = this.c;
                    if (i3 >= size3) {
                        arrayList.clear();
                        b92Var3.l.remove(arrayList);
                    } else {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        c0 c0Var4 = (c0) obj3;
                        b92Var3.getClass();
                        View view4 = c0Var4.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        b92Var3.o.add(c0Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(b92Var3.c).setListener(new w82(b92Var3, c0Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
