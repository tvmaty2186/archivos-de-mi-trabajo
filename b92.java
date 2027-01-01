package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.r;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b92 extends r {
    public static TimeInterpolator s;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f326i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((c0) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean a(c0 c0Var, c0 c0Var2, mp8 mp8Var, mp8 mp8Var2) {
        int i2;
        int i3;
        int i4 = mp8Var.a;
        int i5 = mp8Var.b;
        if (c0Var2.shouldIgnore()) {
            int i6 = mp8Var.a;
            i3 = mp8Var.b;
            i2 = i6;
        } else {
            i2 = mp8Var2.a;
            i3 = mp8Var2.b;
        }
        if (c0Var == c0Var2) {
            return g(c0Var, i4, i5, i2, i3);
        }
        float translationX = c0Var.itemView.getTranslationX();
        float translationY = c0Var.itemView.getTranslationY();
        float alpha = c0Var.itemView.getAlpha();
        l(c0Var);
        c0Var.itemView.setTranslationX(translationX);
        c0Var.itemView.setTranslationY(translationY);
        c0Var.itemView.setAlpha(alpha);
        l(c0Var2);
        c0Var2.itemView.setTranslationX(-((int) ((i2 - i4) - translationX)));
        c0Var2.itemView.setTranslationY(-((int) ((i3 - i5) - translationY)));
        c0Var2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        z82 z82Var = new z82();
        z82Var.a = c0Var;
        z82Var.b = c0Var2;
        z82Var.c = i4;
        z82Var.d = i5;
        z82Var.e = i2;
        z82Var.f = i3;
        arrayList.add(z82Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.r
    public final void d(c0 c0Var) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = c0Var.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((a92) arrayList4.get(size)).a == c0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(c0Var);
                arrayList4.remove(size);
            }
        }
        j(this.k, c0Var);
        if (this.f325h.remove(c0Var)) {
            view.setAlpha(1.0f);
            c(c0Var);
        }
        if (this.f326i.remove(c0Var)) {
            view.setAlpha(1.0f);
            c(c0Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, c0Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((a92) arrayList6.get(size4)).a == c0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(c0Var);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(c0Var)) {
                view.setAlpha(1.0f);
                c(c0Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(c0Var);
        this.o.remove(c0Var);
        this.r.remove(c0Var);
        this.p.remove(c0Var);
        i();
    }

    @Override // androidx.recyclerview.widget.r
    public final void e() {
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.n;
        ArrayList arrayList3 = this.l;
        ArrayList arrayList4 = this.m;
        ArrayList arrayList5 = this.f326i;
        ArrayList arrayList6 = this.f325h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            a92 a92Var = (a92) arrayList7.get(size);
            View view = a92Var.a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(a92Var.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((c0) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            c0 c0Var = (c0) arrayList5.get(size3);
            c0Var.itemView.setAlpha(1.0f);
            c(c0Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            z82 z82Var = (z82) arrayList.get(size4);
            c0 c0Var2 = z82Var.a;
            if (c0Var2 != null) {
                k(z82Var, c0Var2);
            }
            c0 c0Var3 = z82Var.b;
            if (c0Var3 != null) {
                k(z82Var, c0Var3);
            }
        }
        arrayList.clear();
        if (f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    a92 a92Var2 = (a92) arrayList8.get(size6);
                    View view2 = a92Var2.a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(a92Var2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    c0 c0Var4 = (c0) arrayList9.get(size8);
                    c0Var4.itemView.setAlpha(1.0f);
                    c(c0Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    z82 z82Var2 = (z82) arrayList10.get(size10);
                    c0 c0Var5 = z82Var2.a;
                    if (c0Var5 != null) {
                        k(z82Var2, c0Var5);
                    }
                    c0 c0Var6 = z82Var2.b;
                    if (c0Var6 != null) {
                        k(z82Var2, c0Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                throw dv9.d(0, arrayList11);
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean f() {
        return (this.f326i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.f325h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(c0 c0Var, int i2, int i3, int i4, int i5) {
        View view = c0Var.itemView;
        int translationX = i2 + ((int) view.getTranslationX());
        int translationY = i3 + ((int) c0Var.itemView.getTranslationY());
        l(c0Var);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            c(c0Var);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        ArrayList arrayList = this.j;
        a92 a92Var = new a92();
        a92Var.a = c0Var;
        a92Var.b = translationX;
        a92Var.c = translationY;
        a92Var.d = i4;
        a92Var.e = i5;
        arrayList.add(a92Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() > 0) {
            throw dv9.d(0, arrayList);
        }
        arrayList.clear();
    }

    public final void j(ArrayList arrayList, c0 c0Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            z82 z82Var = (z82) arrayList.get(size);
            if (k(z82Var, c0Var) && z82Var.a == null && z82Var.b == null) {
                arrayList.remove(z82Var);
            }
        }
    }

    public final boolean k(z82 z82Var, c0 c0Var) {
        if (z82Var.b == c0Var) {
            z82Var.b = null;
        } else {
            if (z82Var.a != c0Var) {
                return false;
            }
            z82Var.a = null;
        }
        c0Var.itemView.setAlpha(1.0f);
        c0Var.itemView.setTranslationX(0.0f);
        c0Var.itemView.setTranslationY(0.0f);
        c(c0Var);
        return true;
    }

    public final void l(c0 c0Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        c0Var.itemView.animate().setInterpolator(s);
        d(c0Var);
    }
}
