package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b00 implements i12 {
    public final /* synthetic */ int a;
    public Object b;
    public final Comparable c;
    public final Object d;

    public /* synthetic */ b00(int i2, Comparable comparable, Object obj) {
        this.a = i2;
        this.d = obj;
        this.c = comparable;
    }

    @Override // defpackage.i12
    public final void b() {
        switch (this.a) {
            case 0:
                Object obj = this.b;
                if (obj != null) {
                    try {
                        g(obj);
                    } catch (IOException unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                Object obj2 = this.b;
                if (obj2 != null) {
                    try {
                        g(obj2);
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // defpackage.i12
    public final void c(Priority priority, h12 h12Var) {
        int i2 = this.a;
        Object obj = this.d;
        Comparable comparable = this.c;
        switch (i2) {
            case 0:
                try {
                    Object objI = i((AssetManager) obj, (String) comparable);
                    this.b = objI;
                    h12Var.e(objI);
                } catch (IOException e) {
                    h12Var.f(e);
                }
                break;
            default:
                try {
                    Object objH = h((ContentResolver) obj, (Uri) comparable);
                    this.b = objH;
                    h12Var.e(objH);
                } catch (FileNotFoundException e2) {
                    h12Var.f(e2);
                    return;
                }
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

    public abstract void g(Object obj);

    public abstract Object h(ContentResolver contentResolver, Uri uri);

    public abstract Object i(AssetManager assetManager, String str);

    private final void e() {
    }

    private final void f() {
    }
}
