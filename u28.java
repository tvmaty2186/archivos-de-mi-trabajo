package defpackage;

import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.PolystarShape$Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u28 implements up1 {
    public final String a;
    public final PolystarShape$Type b;
    public final xm c;
    public final fn d;
    public final xm e;
    public final xm f;
    public final xm g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xm f4255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xm f4256i;
    public final boolean j;
    public final boolean k;

    public u28(String str, PolystarShape$Type polystarShape$Type, xm xmVar, fn fnVar, xm xmVar2, xm xmVar3, xm xmVar4, xm xmVar5, xm xmVar6, boolean z, boolean z2) {
        this.a = str;
        this.b = polystarShape$Type;
        this.c = xmVar;
        this.d = fnVar;
        this.e = xmVar2;
        this.f = xmVar3;
        this.g = xmVar4;
        this.f4255h = xmVar5;
        this.f4256i = xmVar6;
        this.j = z;
        this.k = z2;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        return new t28(bVar, ue0Var, this);
    }
}
