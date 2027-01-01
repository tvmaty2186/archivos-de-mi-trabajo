package defpackage;

import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ep8 implements up1 {
    public final /* synthetic */ int a = 2;
    public final Object b;
    public final xm c;
    public final boolean d;
    public final fn e;
    public final Object f;

    public ep8(String str, xm xmVar, xm xmVar2, dn dnVar, boolean z) {
        this.b = str;
        this.c = xmVar;
        this.e = xmVar2;
        this.f = dnVar;
        this.d = z;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        switch (this.a) {
            case 0:
                return new dp8(bVar, ue0Var, this);
            case 1:
                return new ss8(bVar, ue0Var, this);
            default:
                return new vka(ue0Var, this);
        }
    }

    public String toString() {
        int i2 = this.a;
        Object obj = this.f;
        fn fnVar = this.e;
        switch (i2) {
            case 0:
                return "RectangleShape{position=" + fnVar + ", size=" + ((fn) obj) + '}';
            case 1:
            default:
                return super.toString();
            case 2:
                return "Trim Path: {start: " + this.c + ", end: " + ((xm) fnVar) + ", offset: " + ((xm) obj) + "}";
        }
    }

    public ep8(String str, fn fnVar, wm wmVar, xm xmVar, boolean z) {
        this.b = str;
        this.e = fnVar;
        this.f = wmVar;
        this.c = xmVar;
        this.d = z;
    }

    public ep8(String str, ShapeTrimPath$Type shapeTrimPath$Type, xm xmVar, xm xmVar2, xm xmVar3, boolean z) {
        this.b = shapeTrimPath$Type;
        this.c = xmVar;
        this.e = xmVar2;
        this.f = xmVar3;
        this.d = z;
    }
}
