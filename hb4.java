package defpackage;

import android.graphics.Path;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hb4 implements up1 {
    public final GradientType a;
    public final Path.FillType b;
    public final wm c;
    public final wm d;
    public final wm e;
    public final wm f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2928h;

    public hb4(String str, GradientType gradientType, Path.FillType fillType, wm wmVar, wm wmVar2, wm wmVar3, wm wmVar4, boolean z) {
        this.a = gradientType;
        this.b = fillType;
        this.c = wmVar;
        this.d = wmVar2;
        this.e = wmVar3;
        this.f = wmVar4;
        this.g = str;
        this.f2928h = z;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        return new ib4(bVar, v16Var, ue0Var, this);
    }
}
