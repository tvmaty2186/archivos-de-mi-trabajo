package defpackage;

import android.os.Build;
import android.text.StaticLayout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vv9 implements yv9 {
    @Override // defpackage.yv9
    @NotNull
    public StaticLayout a(@NotNull zv9 zv9Var) {
        zv9Var.getClass();
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(zv9Var.a, 0, zv9Var.b, zv9Var.c, zv9Var.d);
        builderObtain.setTextDirection(zv9Var.e);
        builderObtain.setAlignment(zv9Var.f);
        builderObtain.setMaxLines(zv9Var.g);
        builderObtain.setEllipsize(zv9Var.f4776h);
        builderObtain.setEllipsizedWidth(zv9Var.f4777i);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(true);
        builderObtain.setBreakStrategy(0);
        builderObtain.setHyphenationFrequency(0);
        builderObtain.setIndents(null, null);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            wv9.a.a(builderObtain, zv9Var.j);
        }
        if (i2 >= 28) {
            xv9.a.a(builderObtain, true);
        }
        StaticLayout staticLayoutBuild = builderObtain.build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }
}
