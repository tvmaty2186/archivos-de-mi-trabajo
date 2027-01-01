package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface s2a extends Closeable {
    void E();

    long G(String str, ContentValues contentValues);

    Cursor H(x2a x2aVar, CancellationSignal cancellationSignal);

    Cursor Q(x2a x2aVar);

    void S(String str);

    boolean b0();

    void c0();

    void f0();

    boolean isOpen();

    c3a k0(String str);

    void p0(Object[] objArr);

    Cursor r0(String str);

    boolean u();

    void v();

    void w();

    boolean w0();

    Cursor y(Object[] objArr);

    int y0(ContentValues contentValues, Object[] objArr);

    void z();
}
