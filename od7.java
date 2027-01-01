package defpackage;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class od7 implements i12, iy0 {
    public final ey0 a;
    public final r94 b;
    public sp1 c;
    public kx8 d;
    public h12 e;
    public volatile fy0 f;

    public od7(ey0 ey0Var, r94 r94Var) {
        this.a = ey0Var;
        this.b = r94Var;
    }

    @Override // defpackage.i12
    public final Class a() {
        return InputStream.class;
    }

    @Override // defpackage.i12
    public final void b() {
        try {
            sp1 sp1Var = this.c;
            if (sp1Var != null) {
                sp1Var.close();
            }
        } catch (IOException unused) {
        }
        kx8 kx8Var = this.d;
        if (kx8Var != null) {
            kx8Var.close();
        }
        this.e = null;
    }

    @Override // defpackage.i12
    public final void c(Priority priority, h12 h12Var) {
        mu8 mu8Var = new mu8();
        mu8Var.h(this.b.b());
        for (Map.Entry entry : this.b.b.getHeaders().entrySet()) {
            mu8Var.a((String) entry.getKey(), (String) entry.getValue());
        }
        ou8 ou8VarB = mu8Var.b();
        this.e = h12Var;
        this.f = this.a.a(ou8VarB);
        this.f.enqueue(this);
    }

    @Override // defpackage.i12
    public final void cancel() {
        fy0 fy0Var = this.f;
        if (fy0Var != null) {
            fy0Var.cancel();
        }
    }

    @Override // defpackage.i12
    public final DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // defpackage.iy0
    public final void onFailure(fy0 fy0Var, IOException iOException) {
        this.e.f(iOException);
    }

    @Override // defpackage.iy0
    public final void onResponse(fy0 fy0Var, fx8 fx8Var) {
        this.d = fx8Var.g;
        if (!fx8Var.s()) {
            this.e.f(new HttpException(fx8Var.c, fx8Var.d));
            return;
        }
        kx8 kx8Var = this.d;
        in7.q(kx8Var, "Argument must not be null");
        sp1 sp1Var = new sp1(this.d.byteStream(), kx8Var.getContentLength());
        this.c = sp1Var;
        this.e.e(sp1Var);
    }
}
