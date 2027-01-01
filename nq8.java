package defpackage;

import android.content.Context;
import android.view.TextureView;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class nq8 {
    public boolean A;
    public int B;
    public boolean C;
    public boolean D;
    public Pair E;
    public TextureView a;
    public mi b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ReelScaleMode f3751i;
    public long j;
    public int k;
    public long l;
    public oq8 m;
    public Controller n;
    public Context o;
    public int p;
    public cq4 q;
    public zp4 r;
    public yp4 s;
    public bq4 t;
    public aq4 u;
    public xp4 v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public static /* synthetic */ int f(wi wiVar, int i2, MovePlayer movePlayer, int i3) {
        if ((i3 & 4) != 0) {
            movePlayer = MovePlayer.MOVE_TO;
        }
        return wiVar.y(0L, movePlayer);
    }

    public final TextureView a() {
        TextureView textureView = this.a;
        if (textureView != null) {
            return textureView;
        }
        Intrinsics.h("playerTextureView");
        throw null;
    }

    public final boolean b() {
        return this.n == Controller.COMMON_FORWARD;
    }

    public final void c(Controller controller) {
        controller.getClass();
        this.n = controller;
    }

    public final void d(int i2, int i3, int i4, int i5, int i6, int i7, String str, boolean z) {
        oq8 oq8Var = this.m;
        oq8Var.g = i4;
        oq8Var.f = i6;
        oq8Var.e = i5;
        if (str == null) {
            str = "";
        }
        oq8Var.f3833h = str;
        oq8Var.f3834i = i7;
        oq8Var.j = z;
        oq8Var.k = i2;
        oq8Var.l = i3;
        if (i2 == 0) {
            oq8Var.m = i3;
        } else {
            oq8Var.m = i2;
        }
    }

    public final void e(int i2, String str) {
        str.getClass();
        this.d = str;
        this.B = i2;
        this.e = StringsKt.p0(str, "_");
        cq4 cq4Var = this.q;
        if (cq4Var != null) {
            cq4Var.a(this.B, str);
        }
    }
}
