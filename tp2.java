package defpackage;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tp2 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public tp2(String str, rdc rdcVar, int i2, IOException iOException, byte[] bArr, Map map) {
        Preconditions.checkNotNull(rdcVar);
        this.c = rdcVar;
        this.b = i2;
        this.d = iOException;
        this.e = bArr;
        this.f = str;
        this.g = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View childAt;
        int width;
        switch (this.a) {
            case 0:
                kz3 kz3Var = (kz3) this.e;
                ViewPager2 viewPager2 = kz3Var.x;
                ViewGroup viewGroup = (ViewGroup) this.g;
                int i2 = this.b;
                View view = (View) this.c;
                DiscoverFilterRankingFragment discoverFilterRankingFragment = (DiscoverFilterRankingFragment) this.d;
                if (discoverFilterRankingFragment.isAdded() && discoverFilterRankingFragment.getView() == kz3Var.d && ((q) this.f) == viewPager2.getAdapter() && i2 == viewPager2.getCurrentItem() && view.getVisibility() == 0 && (childAt = viewGroup.getChildAt(i2)) != null && (width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight()) > 0) {
                    int width2 = viewGroup.getWidth() - width;
                    if (width2 < 0) {
                        width2 = 0;
                    }
                    view.scrollTo(jg8.d(i2 == 0 ? view.getLayoutDirection() == 1 ? width2 : 0 : (((childAt.getWidth() / 2) + (childAt.getLeft() + viewGroup.getLeft())) - view.getPaddingLeft()) - (width / 2), 0, width2), 0);
                    return;
                }
                return;
            case 1:
                ydc ydcVar = ((oec) ((odc) this.g).b).f3799h;
                oec.b(ydcVar);
                boolean z = ydcVar.c;
                odc odcVar = (odc) this.g;
                if (!z) {
                    Log.println(6, odcVar.V(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (odcVar.d == 0) {
                    fac facVar = ((oec) odcVar.b).g;
                    if (facVar.f == null) {
                        synchronized (facVar) {
                            try {
                                if (facVar.f == null) {
                                    ApplicationInfo applicationInfo = ((oec) facVar.b).a.getApplicationInfo();
                                    String myProcessName = ProcessUtils.getMyProcessName();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        facVar.f = Boolean.valueOf(str != null && str.equals(myProcessName));
                                    }
                                    if (facVar.f == null) {
                                        facVar.f = Boolean.TRUE;
                                        facVar.zzj().g.a("My process not in the list of running processes");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    boolean zBooleanValue = facVar.f.booleanValue();
                    odc odcVar2 = (odc) this.g;
                    if (zBooleanValue) {
                        odcVar2.d = 'C';
                    } else {
                        odcVar2.d = 'c';
                    }
                    break;
                }
                odc odcVar3 = (odc) this.g;
                if (odcVar3.e < 0) {
                    odcVar3.e = 114010L;
                }
                char cCharAt = "01VDIWEA?".charAt(this.b);
                odc odcVar4 = (odc) this.g;
                char c = odcVar4.d;
                long j = odcVar4.e;
                String strN = odc.N(true, (String) this.c, this.d, this.e, this.f);
                StringBuilder sb = new StringBuilder("2");
                sb.append(cCharAt);
                sb.append(c);
                sb.append(j);
                String strL = dv9.l(sb, ":", strN);
                if (strL.length() > 1024) {
                    strL = ((String) this.c).substring(0, 1024);
                }
                eu7 eu7Var = ydcVar.g;
                if (eu7Var != null) {
                    String str2 = (String) eu7Var.d;
                    String str3 = (String) eu7Var.c;
                    ydc ydcVar2 = (ydc) eu7Var.e;
                    ydcVar2.I();
                    if (((ydc) eu7Var.e).P().getLong((String) eu7Var.b, 0L) == 0) {
                        eu7Var.j();
                    }
                    long j2 = ydcVar2.P().getLong(str3, 0L);
                    if (j2 <= 0) {
                        SharedPreferences.Editor editorEdit = ydcVar2.P().edit();
                        editorEdit.putString(str2, strL);
                        editorEdit.putLong(str3, 1L);
                        editorEdit.apply();
                        return;
                    }
                    long j3 = j2 + 1;
                    boolean z2 = (ydcVar2.H().U0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
                    SharedPreferences.Editor editorEdit2 = ydcVar2.P().edit();
                    if (z2) {
                        editorEdit2.putString(str2, strL);
                    }
                    editorEdit2.putLong(str3, j3);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((rdc) this.c).a((String) this.f, this.b, (Throwable) this.d, (byte[]) this.e, (Map) this.g);
                return;
        }
    }

    public tp2(View view, DiscoverFilterRankingFragment discoverFilterRankingFragment, kz3 kz3Var, q qVar, int i2, ViewGroup viewGroup) {
        this.c = view;
        this.d = discoverFilterRankingFragment;
        this.e = kz3Var;
        this.f = qVar;
        this.b = i2;
        this.g = viewGroup;
    }

    public tp2(odc odcVar, int i2, String str, Object obj, Object obj2, Object obj3) {
        this.b = i2;
        this.c = str;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = odcVar;
    }
}
