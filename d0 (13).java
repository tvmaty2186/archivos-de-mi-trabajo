package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.mbridge.msdk.foundation.tools.SameMD5;
import defpackage.abc;
import defpackage.b46;
import defpackage.dpa;
import defpackage.gn8;
import defpackage.gr3;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.n41;
import defpackage.ntb;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qp9;
import defpackage.rv;
import defpackage.ws1;
import defpackage.y02;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d0 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static final gn8 a(int i2, ws1 ws1Var, gr3 gr3Var) {
        ws1Var.getClass();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i2;
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = i2;
        return kotlinx.coroutines.flow.e.u(new n41(new g$b(ref$IntRef2, gr3Var, ref$IntRef, null)), ws1Var, new kotlinx.coroutines.flow.e0(Long.MAX_VALUE), new dpa(i2));
    }

    public static final SimpleDateFormat b(String str, TimeZone timeZone) {
        Object objH;
        timeZone.getClass();
        try {
            px8 px8Var = Result.Companion;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.ROOT);
            simpleDateFormat.setTimeZone(timeZone);
            objH = Result.m806constructorimpl(simpleDateFormat);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (SimpleDateFormat) objH;
    }

    public static final void c(Activity activity) {
        rv mtbVar;
        activity.getClass();
        View decorView = activity.getWindow().getDecorView();
        if (Build.VERSION.SDK_INT < 30) {
            decorView.getClass();
            decorView.setSystemUiVisibility(4102);
            return;
        }
        abc.H(activity.getWindow(), false);
        Window window = activity.getWindow();
        qp9 qp9Var = new qp9(activity.getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        mtbVar.R(7);
        mtbVar.m0();
    }

    public static final gr3 d(gr3 gr3Var) {
        gr3 gr3VarG = kotlinx.coroutines.flow.e.g(kotlinx.coroutines.flow.e.c(gr3Var, -1));
        pa2 pa2Var = ow2.a;
        return kotlinx.coroutines.flow.e.n(gr3VarG, b46.a);
    }

    public static final String e(String str) throws NoSuchAlgorithmException {
        str.getClass();
        URI uri = new URI(str);
        String string = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        string.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        bArrDigest.getClass();
        char[] cArr = new char[bArrDigest.length * 2];
        int length = bArrDigest.length;
        for (int i2 = 0; i2 < length; i2++) {
            byte b = bArrDigest[i2];
            int i3 = i2 * 2;
            char[] cArr2 = a;
            cArr[i3] = cArr2[(b & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
