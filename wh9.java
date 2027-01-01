package defpackage;

import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wh9 implements up1 {
    public final String a;
    public final xm b;
    public final ArrayList c;
    public final wm d;
    public final wm e;
    public final xm f;
    public final ShapeStroke$LineCapType g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f4498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4499i;
    public final boolean j;

    public wh9(String str, xm xmVar, ArrayList arrayList, wm wmVar, wm wmVar2, xm xmVar2, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f, boolean z) {
        this.a = str;
        this.b = xmVar;
        this.c = arrayList;
        this.d = wmVar;
        this.e = wmVar2;
        this.f = xmVar2;
        this.g = shapeStroke$LineCapType;
        this.f4498h = shapeStroke$LineJoinType;
        this.f4499i = f;
        this.j = z;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        return new iz9(bVar, ue0Var, this);
    }
}
