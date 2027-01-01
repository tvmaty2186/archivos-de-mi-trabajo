package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import defpackage.e5a;
import defpackage.f53;
import defpackage.g53;
import defpackage.h53;
import defpackage.i53;
import defpackage.j53;
import defpackage.r32;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);

    public static void a(CommonActivity commonActivity) {
        r32 g53Var;
        SystemBarStyle$Companion$auto$1 systemBarStyle$Companion$auto$1 = new Function1<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Resources resources) {
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }
        };
        systemBarStyle$Companion$auto$1.getClass();
        e5a e5aVar = new e5a(0, 0, systemBarStyle$Companion$auto$1);
        systemBarStyle$Companion$auto$1.getClass();
        e5a e5aVar2 = new e5a(a, b, systemBarStyle$Companion$auto$1);
        View decorView = commonActivity.getWindow().getDecorView();
        decorView.getClass();
        Resources resources = decorView.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) systemBarStyle$Companion$auto$1.invoke((Object) resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        resources2.getClass();
        boolean zBooleanValue2 = ((Boolean) systemBarStyle$Companion$auto$1.invoke((Object) resources2)).booleanValue();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            g53Var = new j53();
        } else if (i2 >= 29) {
            g53Var = new i53();
        } else if (i2 >= 28) {
            g53Var = new h53();
        } else {
            g53Var = i2 >= 26 ? new g53() : new f53();
        }
        r32 r32Var = g53Var;
        Window window = commonActivity.getWindow();
        window.getClass();
        r32Var.F(e5aVar, e5aVar2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = commonActivity.getWindow();
        window2.getClass();
        r32Var.c(window2);
    }
}
