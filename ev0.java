package defpackage;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ev0 implements t12 {
    public final /* synthetic */ int a;

    @Override // defpackage.t12
    public final Class a() {
        switch (this.a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // defpackage.t12
    public final u12 b(Object obj) {
        switch (this.a) {
            case 0:
                return new fv0((ByteBuffer) obj);
            case 1:
                return new j4(obj);
            default:
                return new a((ParcelFileDescriptor) obj);
        }
    }
}
