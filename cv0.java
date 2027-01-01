package defpackage;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cv0 implements i12 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ cv0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.i12
    public final Class a() {
        switch (this.a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.b.getClass();
        }
    }

    @Override // defpackage.i12
    public final void b() {
        int i2 = this.a;
    }

    @Override // defpackage.i12
    public final void c(Priority priority, h12 h12Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                try {
                    h12Var.e(hv0.a((File) obj));
                } catch (IOException e) {
                    h12Var.f(e);
                    return;
                }
                break;
            default:
                h12Var.e(obj);
                break;
        }
    }

    @Override // defpackage.i12
    public final void cancel() {
        int i2 = this.a;
    }

    @Override // defpackage.i12
    public final DataSource d() {
        switch (this.a) {
            case 0:
                break;
        }
        return DataSource.LOCAL;
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
