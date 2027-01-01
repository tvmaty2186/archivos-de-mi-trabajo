package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n20 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ o20 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n20(o20 o20Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = o20Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        o20 o20Var = this.c;
        o20Var.a(k20.b(o20Var.a, o20Var.f3775i, o20Var.f3774h));
    }
}
