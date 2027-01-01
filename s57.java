package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextPaint;
import com.bumptech.glide.a;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.internal.measurement.zzno;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.newleaf.app.android.victor.bean.OwnedUserInfo;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.dialog.i;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s57 implements nza, gp9, mp9, x35, hz5, g34, ro4, uj3, w35, ov8, z3b, ycc {
    public static s57 b;
    public static final s57 c = new s57(1);
    public static final s57 d = new s57(2);
    public static final /* synthetic */ s57 e = new s57(3);
    public final /* synthetic */ int a;

    public /* synthetic */ s57(int i2) {
        this.a = i2;
    }

    public static final void d(TextPaint textPaint, int i2, int i3, String str, String str2, AssetManager assetManager) {
        int i4 = my1.f;
        Typeface typefaceF = iw6.f(textPaint.getTypeface(), i2, i3, str2, assetManager);
        textPaint.setFontFeatureSettings(str);
        textPaint.setTypeface(typefaceF);
        textPaint.setSubpixelText(true);
        if (d12.c.enableAndroidLinearText()) {
            textPaint.setLinearText(true);
        }
    }

    public static void m(TestDialogActivity testDialogActivity) {
        testDialogActivity.getClass();
        new t31(testDialogActivity, "ttttttt@qq.com", "setting").show();
    }

    public static void r(TestDialogActivity testDialogActivity, OwnedUserInfo ownedUserInfo, i7a i7aVar, i7a i7aVar2) {
        testDialogActivity.getClass();
        new i(testDialogActivity, "main_scene", "profile_main", ownedUserInfo, "test_order_123", i7aVar, i7aVar2).show();
    }

    public ApiException a(Bundle bundle) {
        int i2 = bundle.getInt("error");
        if (i2 == 0) {
            return null;
        }
        return new StandardIntegrityException(i2, null);
    }

    @Override // defpackage.uj3
    public Object create() {
        return new gy5();
    }

    @Override // defpackage.z3b
    public void g(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // defpackage.gp9
    public boolean h(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.ov8
    public mv8 i(a aVar, pr5 pr5Var, qv8 qv8Var, Context context) {
        return new mv8(aVar, pr5Var, qv8Var, context);
    }

    @Override // defpackage.nza
    public Object k(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        return Float.valueOf(uk5.d(aVar) * f);
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "ReferentialEqualityPolicy";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Integer.valueOf((int) zznu.zzaw());
            case 20:
                return Long.valueOf(zznu.zzw());
            case 21:
                return Boolean.valueOf(zzno.zza());
            default:
                return Boolean.valueOf(zzoh.zzc());
        }
    }

    @Override // defpackage.hz5
    public void w() {
    }

    @Override // defpackage.hz5
    public void b(kq5 kq5Var) {
    }

    @Override // defpackage.hz5
    public void c(Throwable th) {
    }

    @Override // defpackage.hz5
    public void e(kq5 kq5Var) {
    }

    @Override // defpackage.hz5
    public void l(vya vyaVar) {
    }

    @Override // defpackage.hz5
    public void n(Throwable th) {
    }

    @Override // defpackage.hz5
    public void o(String str) {
    }

    @Override // defpackage.hz5
    public void p(String str) {
    }

    @Override // defpackage.hz5
    public void q(String str) {
    }

    @Override // defpackage.hz5
    public void d(Object obj, String str) {
    }

    @Override // defpackage.hz5
    public void f(Object obj, Throwable th) {
    }

    @Override // defpackage.hz5
    public void j(Object obj, kq5 kq5Var) {
    }

    @Override // defpackage.hz5
    public void s(Object obj, kq5 kq5Var) {
    }

    @Override // defpackage.hz5
    public void t(Object obj, kq5 kq5Var) {
    }
}
