package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat;
import com.google.firebase.installations.a;
import com.newleaf.app.android.victor.R;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tr implements ok1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tr(bk1 bk1Var, ok1 ok1Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<af2> set = bk1Var.c;
        Set set2 = bk1Var.g;
        for (af2 af2Var : set) {
            int i2 = af2Var.c;
            int i3 = af2Var.b;
            boolean z = i2 == 0;
            xd8 xd8Var = af2Var.a;
            if (z) {
                if (i3 == 2) {
                    hashSet4.add(xd8Var);
                } else {
                    hashSet.add(xd8Var);
                }
            } else if (i2 == 2) {
                hashSet3.add(xd8Var);
            } else if (i3 == 2) {
                hashSet5.add(xd8Var);
            } else {
                hashSet2.add(xd8Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(xd8.a(gc8.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = ok1Var;
    }

    public static boolean h(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList i(int i2, Context context) {
        int iC = pba.c(R.attr.colorControlHighlight, context);
        int iB = pba.b(R.attr.colorButtonNormal, context);
        int[] iArr = pba.b;
        int[] iArr2 = pba.d;
        int iC2 = ce1.c(iC, i2);
        return new ColorStateList(new int[][]{iArr, iArr2, pba.c, pba.f}, new int[]{iB, iC2, ce1.c(iC, i2), i2});
    }

    public static LayerDrawable k(rw8 rw8Var, Context context, int i2) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i2);
        Drawable drawableC = rw8Var.c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableC2 = rw8Var.c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void n(Drawable drawable, int i2, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = gu.b;
        }
        drawableMutate.setColorFilter(gu.c(i2, mode));
    }

    @Override // defpackage.ok1
    public Object a(Class cls) {
        if (!((Set) this.a).contains(xd8.a(cls))) {
            gx8.i("Attempting to request an undeclared dependency ", cls, ".");
            return null;
        }
        Object objA = ((ok1) this.f).a(cls);
        if (!cls.equals(gc8.class)) {
            return objA;
        }
        return new mx8();
    }

    @Override // defpackage.ok1
    public tb8 b(xd8 xd8Var) {
        if (((Set) this.e).contains(xd8Var)) {
            return ((ok1) this.f).b(xd8Var);
        }
        gx8.i("Attempting to request an undeclared dependency Provider<Set<", xd8Var, ">>.");
        return null;
    }

    @Override // defpackage.ok1
    public Object c(xd8 xd8Var) {
        if (((Set) this.a).contains(xd8Var)) {
            return ((ok1) this.f).c(xd8Var);
        }
        gx8.i("Attempting to request an undeclared dependency ", xd8Var, ".");
        return null;
    }

    @Override // defpackage.ok1
    public tb8 d(Class cls) {
        return f(xd8.a(cls));
    }

    @Override // defpackage.ok1
    public hh7 e(xd8 xd8Var) {
        if (((Set) this.c).contains(xd8Var)) {
            return ((ok1) this.f).e(xd8Var);
        }
        gx8.i("Attempting to request an undeclared dependency Deferred<", xd8Var, ">.");
        return null;
    }

    @Override // defpackage.ok1
    public tb8 f(xd8 xd8Var) {
        if (((Set) this.b).contains(xd8Var)) {
            return ((ok1) this.f).f(xd8Var);
        }
        gx8.i("Attempting to request an undeclared dependency Provider<", xd8Var, ">.");
        return null;
    }

    @Override // defpackage.ok1
    public Set g(xd8 xd8Var) {
        if (((Set) this.d).contains(xd8Var)) {
            return ((ok1) this.f).g(xd8Var);
        }
        gx8.i("Attempting to request an undeclared dependency Set<", xd8Var, ">.");
        return null;
    }

    public hh7 j(Class cls) {
        return e(xd8.a(cls));
    }

    public ColorStateList l(int i2, Context context) {
        if (i2 == R.drawable.abc_edit_text_material) {
            return jx6.o(context, R.color.abc_tint_edittext);
        }
        if (i2 == 2131230850) {
            return jx6.o(context, R.color.abc_tint_switch_track);
        }
        if (i2 != R.drawable.abc_switch_thumb_material) {
            if (i2 == R.drawable.abc_btn_default_mtrl_shape) {
                return i(pba.c(R.attr.colorButtonNormal, context), context);
            }
            if (i2 == R.drawable.abc_btn_borderless_material) {
                return i(0, context);
            }
            if (i2 == R.drawable.abc_btn_colored_material) {
                return i(pba.c(R.attr.colorAccent, context), context);
            }
            if (i2 == 2131230845 || i2 == R.drawable.abc_spinner_textfield_background_material) {
                return jx6.o(context, R.color.abc_tint_spinner);
            }
            if (h(i2, (int[]) this.b)) {
                return pba.d(R.attr.colorControlNormal, context);
            }
            if (h(i2, (int[]) this.e)) {
                return jx6.o(context, R.color.abc_tint_default);
            }
            if (h(i2, (int[]) this.f)) {
                return jx6.o(context, R.color.abc_tint_btn_checkable);
            }
            if (i2 == R.drawable.abc_seekbar_thumb_material) {
                return jx6.o(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = pba.d(R.attr.colorSwitchThumbNormal, context);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = pba.b;
            iArr2[0] = pba.b(R.attr.colorSwitchThumbNormal, context);
            iArr[1] = pba.e;
            iArr2[1] = pba.c(R.attr.colorControlActivated, context);
            iArr[2] = pba.f;
            iArr2[2] = pba.c(R.attr.colorSwitchThumbNormal, context);
        } else {
            int[] iArr3 = pba.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = pba.e;
            iArr2[1] = pba.c(R.attr.colorControlActivated, context);
            iArr[2] = pba.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void m(Bundle bundle, String str, String str2) {
        int i2;
        String str3;
        String strEncodeToString;
        boolean zG;
        HeartBeatInfo$HeartBeat heartBeatInfo$HeartBeat;
        PackageInfo packageInfo;
        bundle.putString(Keys.WebAuth.QUERY_SCOPE, str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        go3 go3Var = (go3) this.a;
        go3Var.a();
        bundle.putString("gmp_app_id", go3Var.c.b);
        vj6 vj6Var = (vj6) this.b;
        synchronized (vj6Var) {
            try {
                if (vj6Var.d == 0) {
                    try {
                        packageInfo = vj6Var.a.getPackageManager().getPackageInfo("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.toString();
                        packageInfo = null;
                    }
                    if (packageInfo != null) {
                        vj6Var.d = packageInfo.versionCode;
                    }
                }
                i2 = vj6Var.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("gmsv", Integer.toString(i2));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((vj6) this.b).a());
        vj6 vj6Var2 = (vj6) this.b;
        synchronized (vj6Var2) {
            try {
                if (vj6Var2.c == null) {
                    vj6Var2.d();
                }
                str3 = vj6Var2.c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bundle.putString("app_ver_name", str3);
        go3 go3Var2 = (go3) this.a;
        go3Var2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(go3Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str4 = ((e90) Tasks.await(((a) ((po3) this.f)).d())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e2);
        }
        bundle.putString(AppsFlyerProperties.APP_ID, (String) Tasks.await(((a) ((po3) this.f)).c()));
        bundle.putString("cliv", "fcm-24.1.0");
        hi4 hi4Var = (hi4) ((tb8) this.e).get();
        gc2 gc2Var = (gc2) ((tb8) this.d).get();
        if (hi4Var == null || gc2Var == null) {
            return;
        }
        i82 i82Var = (i82) hi4Var;
        synchronized (i82Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ii4 ii4Var = (ii4) i82Var.a.get();
            synchronized (ii4Var) {
                zG = ii4Var.g(jCurrentTimeMillis);
            }
            if (zG) {
                synchronized (ii4Var) {
                    String strD = ii4Var.d(System.currentTimeMillis());
                    ii4Var.a.edit().putString("last-used-date", strD).commit();
                    ii4Var.f(strD);
                }
                heartBeatInfo$HeartBeat = HeartBeatInfo$HeartBeat.GLOBAL;
            } else {
                heartBeatInfo$HeartBeat = HeartBeatInfo$HeartBeat.NONE;
            }
        }
        if (heartBeatInfo$HeartBeat != HeartBeatInfo$HeartBeat.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatInfo$HeartBeat.getCode()));
            bundle.putString("Firebase-Client", gc2Var.a());
        }
    }

    public Task o(Bundle bundle, String str, String str2) {
        int i2;
        try {
            m(bundle, str, str2);
            n19 n19Var = (n19) this.c;
            wn2 wn2Var = wn2.c;
            yhc yhcVar = n19Var.c;
            if (yhcVar.a() < 12000000) {
                return yhcVar.b() != 0 ? n19Var.a(bundle).continueWithTask(wn2Var, new byb(n19Var, bundle)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            vhc vhcVarA = vhc.a(n19Var.b);
            synchronized (vhcVarA) {
                i2 = vhcVarA.d;
                vhcVarA.d = i2 + 1;
            }
            return vhcVarA.b(new uhc(i2, 1, bundle)).continueWith(wn2Var, gc1.e);
        } catch (InterruptedException | ExecutionException e) {
            return Tasks.forException(e);
        }
    }

    public tr(String str, String str2, String str3, int i2, String str4, String str5, String str6) {
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        str3 = (i2 & 4) != 0 ? null : str3;
        str4 = (i2 & 8) != 0 ? null : str4;
        str5 = (i2 & 16) != 0 ? null : str5;
        str6 = (i2 & 32) != 0 ? null : str6;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }

    public tr() {
        this.a = new int[]{2131230860, 2131230858, 2131230784};
        this.b = new int[]{2131230808, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.c = new int[]{2131230857, 2131230859, 2131230801, R.drawable.abc_text_cursor_material, 2131230854, 2131230855, 2131230856};
        this.d = new int[]{2131230833, R.drawable.abc_cab_background_internal_bg, 2131230832};
        this.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public tr(go3 go3Var, vj6 vj6Var, tb8 tb8Var, tb8 tb8Var2, po3 po3Var) {
        go3Var.a();
        n19 n19Var = new n19(go3Var.a);
        this.a = go3Var;
        this.b = vj6Var;
        this.c = n19Var;
        this.d = tb8Var;
        this.e = tb8Var2;
        this.f = po3Var;
    }
}
