package defpackage;

import android.content.BroadcastReceiver;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.FragmentActivity;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.m0;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.c;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListDeleteView;
import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p52 implements v27 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public /* synthetic */ p52(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.c = obj;
        this.a = obj2;
        this.b = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static xe6 d(uu7 uu7Var, ImmutableList immutableList, xe6 xe6Var, gda gdaVar) {
        int iB;
        rf3 rf3Var = (rf3) uu7Var;
        lda ldaVarK = rf3Var.k();
        rf3Var.S();
        if (rf3Var.h0.a.p()) {
            iB = 0;
        } else {
            xt7 xt7Var = rf3Var.h0;
            iB = xt7Var.a.b(xt7Var.b.a);
        }
        Object objL = ldaVarK.p() ? null : ldaVarK.l(iB);
        int iB2 = (rf3Var.v() || ldaVarK.p()) ? -1 : ldaVarK.f(iB, gdaVar, false).b(jya.O(rf3Var.i()) - gdaVar.e);
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            xe6 xe6Var2 = (xe6) immutableList.get(i2);
            if (g(xe6Var2, objL, rf3Var.v(), rf3Var.f(), rf3Var.g(), iB2)) {
                return xe6Var2;
            }
        }
        if (immutableList.isEmpty() && xe6Var != null && g(xe6Var, objL, rf3Var.v(), rf3Var.f(), rf3Var.g(), iB2)) {
            return xe6Var;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ye6 e(tu7 tu7Var, ImmutableList immutableList, ye6 ye6Var, hda hdaVar) {
        sf3 sf3Var = (sf3) tu7Var;
        kda kdaVarM = sf3Var.m();
        int iJ = sf3Var.j();
        Object objL = kdaVarM.p() ? null : kdaVarM.l(iJ);
        int iB = (sf3Var.x() || kdaVarM.p()) ? -1 : kdaVarM.f(iJ, hdaVar, false).b(iya.y(sf3Var.k()) - hdaVar.e);
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            ye6 ye6Var2 = (ye6) immutableList.get(i2);
            if (h(ye6Var2, objL, sf3Var.x(), sf3Var.g(), sf3Var.h(), iB)) {
                return ye6Var2;
            }
        }
        if (immutableList.isEmpty() && ye6Var != null && h(ye6Var, objL, sf3Var.x(), sf3Var.g(), sf3Var.h(), iB)) {
            return ye6Var;
        }
        return null;
    }

    public static boolean g(xe6 xe6Var, Object obj, boolean z, int i2, int i3, int i4) {
        Object obj2 = xe6Var.a;
        int i5 = xe6Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i5 == i2 && xe6Var.c == i3) {
            return true;
        }
        return !z && i5 == -1 && xe6Var.e == i4;
    }

    public static boolean h(ye6 ye6Var, Object obj, boolean z, int i2, int i3, int i4) {
        Object obj2 = ye6Var.a;
        int i5 = ye6Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i5 == i2 && ye6Var.c == i3) {
            return true;
        }
        return !z && i5 == -1 && ye6Var.e == i4;
    }

    public void a(m0 m0Var, xe6 xe6Var, lda ldaVar) {
        if (xe6Var == null) {
            return;
        }
        if (ldaVar.b(xe6Var.a) != -1) {
            m0Var.f(xe6Var, ldaVar);
            return;
        }
        lda ldaVar2 = (lda) ((ImmutableMap) this.b).get(xe6Var);
        if (ldaVar2 != null) {
            m0Var.f(xe6Var, ldaVar2);
        }
    }

    public void b(m0 m0Var, ye6 ye6Var, kda kdaVar) {
        if (ye6Var == null) {
            return;
        }
        if (kdaVar.b(ye6Var.a) != -1) {
            m0Var.f(ye6Var, kdaVar);
            return;
        }
        kda kdaVar2 = (kda) ((ImmutableMap) this.b).get(ye6Var);
        if (kdaVar2 != null) {
            m0Var.f(ye6Var, kdaVar2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v27
    public void c(boolean z) {
        MyListBooksEditView myListBooksEditView = (MyListBooksEditView) this.a;
        ct6 ct6Var = (ct6) this.c;
        if (ct6Var.f2570h) {
            return;
        }
        myListBooksEditView.x = z;
        LinkedHashSet linkedHashSet = myListBooksEditView.y;
        linkedHashSet.clear();
        if (z) {
            ObservableArrayList observableArrayList = ct6Var.a;
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                linkedHashSet.add(((LibraryBookBean) t).getBook_id());
            }
        }
        myListBooksEditView.u();
    }

    public void f() {
        Messenger messenger;
        wa6 wa6Var = (wa6) ((ab6) this.f).b;
        j72 j72Var = wa6Var.f;
        if (j72Var != null && (messenger = wa6Var.g) != null) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 7;
                messageObtain.arg1 = 1;
                messageObtain.setData(null);
                messageObtain.replyTo = messenger;
                ((Messenger) j72Var.b).send(messageObtain);
            } catch (RemoteException unused) {
                Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
            }
        }
        wa6Var.b.disconnect();
        ((BroadcastReceiver.PendingResult) this.e).finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i(kda kdaVar) {
        ImmutableList immutableList;
        m0 m0VarBuilder = ImmutableMap.builder();
        if (((ImmutableList) this.a).isEmpty()) {
            b(m0VarBuilder, (ye6) this.e, kdaVar);
            if (!hya.y((ye6) this.f, (ye6) this.e)) {
                b(m0VarBuilder, (ye6) this.f, kdaVar);
            }
            if (!hya.y((ye6) this.d, (ye6) this.e) && !hya.y((ye6) this.d, (ye6) this.f)) {
                b(m0VarBuilder, (ye6) this.d, kdaVar);
            }
        } else {
            int i2 = 0;
            while (true) {
                int size = ((ImmutableList) this.a).size();
                immutableList = (ImmutableList) this.a;
                if (i2 >= size) {
                    break;
                }
                b(m0VarBuilder, (ye6) immutableList.get(i2), kdaVar);
                i2++;
            }
            if (!immutableList.contains((ye6) this.d)) {
                b(m0VarBuilder, (ye6) this.d, kdaVar);
            }
        }
        this.b = m0VarBuilder.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(lda ldaVar) {
        ImmutableList immutableList;
        m0 m0VarBuilder = ImmutableMap.builder();
        if (((ImmutableList) this.a).isEmpty()) {
            a(m0VarBuilder, (xe6) this.e, ldaVar);
            if (!Objects.equals((xe6) this.f, (xe6) this.e)) {
                a(m0VarBuilder, (xe6) this.f, ldaVar);
            }
            if (!Objects.equals((xe6) this.d, (xe6) this.e) && !Objects.equals((xe6) this.d, (xe6) this.f)) {
                a(m0VarBuilder, (xe6) this.d, ldaVar);
            }
        } else {
            int i2 = 0;
            while (true) {
                int size = ((ImmutableList) this.a).size();
                immutableList = (ImmutableList) this.a;
                if (i2 >= size) {
                    break;
                }
                a(m0VarBuilder, (xe6) immutableList.get(i2), ldaVar);
                i2++;
            }
            if (!immutableList.contains((xe6) this.d)) {
                a(m0VarBuilder, (xe6) this.d, ldaVar);
            }
        }
        this.b = m0VarBuilder.c();
    }

    @Override // defpackage.v27
    public void p() {
        MyListBooksEditView myListBooksEditView = (MyListBooksEditView) this.a;
        if (((ct6) this.c).f2570h) {
            return;
        }
        if (myListBooksEditView.x || !myListBooksEditView.y.isEmpty()) {
            new w17((FragmentActivity) this.b, new sk((NewMyListDeleteView) this.d, (String) this.e, (c) this.f, myListBooksEditView, 2)).show();
        }
    }
}
