package defpackage;

import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kb4 implements up1 {
    public final String a;
    public final GradientType b;
    public final wm c;
    public final wm d;
    public final wm e;
    public final wm f;
    public final xm g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineCapType f3472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f3473i;
    public final float j;
    public final ArrayList k;
    public final xm l;
    public final boolean m;

    public kb4(String str, GradientType gradientType, wm wmVar, wm wmVar2, wm wmVar3, wm wmVar4, xm xmVar, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f, ArrayList arrayList, xm xmVar2, boolean z) {
        this.a = str;
        this.b = gradientType;
        this.c = wmVar;
        this.d = wmVar2;
        this.e = wmVar3;
        this.f = wmVar4;
        this.g = xmVar;
        this.f3472h = shapeStroke$LineCapType;
        this.f3473i = shapeStroke$LineJoinType;
        this.j = f;
        this.k = arrayList;
        this.l = xmVar2;
        this.m = z;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        return new lb4(bVar, ue0Var, this);
    }
}
