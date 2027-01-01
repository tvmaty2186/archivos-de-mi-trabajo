package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.SparseArray;
import com.android.volley.VolleyError;
import com.facebook.appevents.g;
import com.facebook.internal.n0;
import com.facebook.j0;
import com.facebook.login.widget.LoginButton;
import com.facebook.login.widget.ProfilePictureView;
import com.google.android.gms.common.internal.Preconditions;
import io.bidmachine.iab.vast.a;
import io.bidmachine.iab.vast.tags.AdContentTag;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h20 implements q94, fi3 {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;

    public h20(int i2) {
        switch (i2) {
            case 4:
                this.b = new float[16];
                this.c = new float[16];
                this.d = new dda(1);
                break;
            case 5:
                g.r();
                au auVar = new au(this, 7);
                this.b = auVar;
                kc1 kc1VarC = kc1.c(j0.a());
                kc1VarC.getClass();
                this.c = kc1VarC;
                if (!this.a) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
                    kc1VarC.e(auVar, intentFilter);
                    this.a = true;
                    break;
                }
                break;
            case 11:
                this.b = new ArrayList();
                this.a = true;
                break;
            default:
                this.b = new float[16];
                this.c = new float[16];
                this.d = new dda(0);
                break;
        }
    }

    public static void d(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float f3 = fArr2[10] / fSqrt;
        fArr[0] = f3;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3;
    }

    public static void e(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float f3 = fArr2[10] / fSqrt;
        fArr[0] = f3;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3;
    }

    public void a(AdContentTag adContentTag, a0b a0bVar) {
        this.d = a0bVar;
        Bundle bundle = new Bundle();
        bundle.putInt("params_error_code", a0bVar.b);
        List<String> errorUrlList = adContentTag.getErrorUrlList();
        if (errorUrlList == null || errorUrlList.isEmpty()) {
            return;
        }
        Iterator<String> it = errorUrlList.iterator();
        while (it.hasNext()) {
            String strA = a.a(bundle, it.next());
            if (!TextUtils.isEmpty(strA)) {
                ((ArrayList) this.b).add(strA);
            }
        }
    }

    public void b() {
        cw2.a((cw2) this.d, this, false);
    }

    public void c(boolean z) {
        coil.disk.a aVar = (coil.disk.a) this.d;
        synchronized (aVar) {
            try {
                if (this.a) {
                    throw new IllegalStateException("editor is closed");
                }
                if (Intrinsics.b(((zv2) this.b).g, this)) {
                    coil.disk.a.a(aVar, this, z);
                }
                this.a = true;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fi3
    public void endTracks() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((fi3) this.b).endTracks();
        if (this.a) {
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                ((a2a) sparseArray.valueAt(i2)).f19i = true;
            }
        }
    }

    @Override // defpackage.fi3
    public void f(m99 m99Var) {
        ((fi3) this.b).f(m99Var);
    }

    public ul7 g(int i2) {
        ul7 ul7Var;
        coil.disk.a aVar = (coil.disk.a) this.d;
        synchronized (aVar) {
            if (this.a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.c)[i2] = true;
            Object obj = ((zv2) this.b).d.get(i2);
            bw2 bw2Var = aVar.p;
            ul7 ul7Var2 = (ul7) obj;
            if (!bw2Var.f(ul7Var2)) {
                i.a(bw2Var.k(ul7Var2));
            }
            ul7Var = (ul7) obj;
        }
        return ul7Var;
    }

    @Override // defpackage.q94
    public Object get() {
        if (this.a) {
            j2b.h("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        this.a = true;
        Trace.beginSection(rv.r0("Glide registry"));
        try {
            return qhc.q((com.bumptech.glide.a) this.b, (List) this.c, (kd7) this.d);
        } finally {
            Trace.endSection();
        }
    }

    public File h() {
        File file;
        synchronized (((cw2) this.d)) {
            try {
                yv2 yv2Var = (yv2) this.b;
                if (yv2Var.f != this) {
                    throw new IllegalStateException();
                }
                if (!yv2Var.e) {
                    ((boolean[]) this.c)[0] = true;
                }
                file = yv2Var.d[0];
                ((cw2) this.d).a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public void i() {
        if (this.a) {
            ((m5a) this.d).c(new z4(this, 18));
            this.a = false;
        }
    }

    public String j() {
        if (!this.a) {
            this.a = true;
            this.c = ((ydc) this.d).P().getString((String) this.b, null);
        }
        return (String) this.c;
    }

    public void k(String str) {
        SharedPreferences.Editor editorEdit = ((ydc) this.d).P().edit();
        editorEdit.putString((String) this.b, str);
        editorEdit.apply();
        this.c = str;
    }

    @Override // defpackage.fi3
    public cha track(int i2, int i3) {
        SparseArray sparseArray = (SparseArray) this.d;
        fi3 fi3Var = (fi3) this.b;
        if (i3 != 3) {
            this.a = true;
            return fi3Var.track(i2, i3);
        }
        a2a a2aVar = (a2a) sparseArray.get(i2);
        if (a2aVar != null) {
            return a2aVar;
        }
        a2a a2aVar2 = new a2a(fi3Var.track(i2, i3), (x1a) this.c);
        sparseArray.put(i2, a2aVar2);
        return a2aVar2;
    }

    public h20(n0 n0Var, Exception exc, boolean z, Bitmap bitmap) {
        n0Var.getClass();
        this.b = n0Var;
        this.c = exc;
        this.a = z;
        this.d = bitmap;
    }

    public h20(ProfilePictureView profilePictureView) {
        this.d = profilePictureView;
        g.r();
        au auVar = new au(this, 8);
        this.b = auVar;
        kc1 kc1VarC = kc1.c(j0.a());
        kc1VarC.getClass();
        this.c = kc1VarC;
        if (this.a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        kc1VarC.e(auVar, intentFilter);
        this.a = true;
    }

    public h20(ydc ydcVar, String str) {
        this.d = ydcVar;
        Preconditions.checkNotEmpty(str);
        this.b = str;
    }

    public h20(fi3 fi3Var, x1a x1aVar) {
        this.b = fi3Var;
        this.c = x1aVar;
        this.d = new SparseArray();
    }

    public h20(Context context, Looper looper, Looper looper2, lf3 lf3Var, h5a h5aVar) {
        this.b = context.getApplicationContext();
        this.d = h5aVar.a(looper, null);
        this.c = new f20(this, h5aVar.a(looper2, null), lf3Var);
    }

    public h20(String str, hx0 hx0Var) {
        this.a = false;
        this.b = str;
        this.c = hx0Var;
        this.d = null;
    }

    public h20(VolleyError volleyError) {
        this.a = false;
        this.b = null;
        this.c = null;
        this.d = volleyError;
    }

    public h20(com.bumptech.glide.a aVar, List list, kd7 kd7Var) {
        this.b = aVar;
        this.c = list;
        this.d = kd7Var;
    }

    public h20(h93 h93Var, gm9 gm9Var) {
        this.d = new hi2(this, 2);
        this.c = h93Var;
        this.b = gm9Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h20(LoginButton loginButton) {
        this(5);
        this.d = loginButton;
    }

    public h20(coil.disk.a aVar, zv2 zv2Var) {
        this.d = aVar;
        this.b = zv2Var;
        this.c = new boolean[2];
    }

    public h20(cw2 cw2Var, yv2 yv2Var) {
        this.d = cw2Var;
        this.b = yv2Var;
        this.c = yv2Var.e ? null : new boolean[cw2Var.g];
    }
}
