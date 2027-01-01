package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.facebook.imageutils.JfifUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ex5 extends ix5 implements kca {
    public static final String[] d = {DynamicRoomEventStore.ID_COLUMN, "_data"};
    public static final String[] e = {"_data"};
    public static final Rect f = new Rect(0, 0, 512, 384);
    public static final Rect g = new Rect(0, 0, 96, 96);
    public final ContentResolver c;

    public ex5(ExecutorService executorService, ah6 ah6Var, ContentResolver contentResolver) {
        super(executorService, ah6Var);
        this.c = contentResolver;
    }

    @Override // defpackage.kca
    public final boolean a(dw8 dw8Var) {
        Rect rect = f;
        return d94.C(rect.width(), rect.height(), dw8Var);
    }

    @Override // defpackage.ix5
    public final o83 d(ut4 ut4Var) {
        dw8 dw8Var;
        Cursor cursorQuery;
        o83 o83VarF;
        int autoRotateAngleFromOrientation;
        Uri uri = ut4Var.b;
        Uri uri2 = qwa.a;
        String string = uri.toString();
        if ((!string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) && !string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) || (dw8Var = ut4Var.f4322h) == null || (cursorQuery = this.c.query(uri, d, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (o83VarF = f(dw8Var, cursorQuery.getLong(cursorQuery.getColumnIndex(DynamicRoomEventStore.ID_COLUMN)))) == null) {
                cursorQuery.close();
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                String string2 = cursorQuery.getString(columnIndex);
                if (string2 != null) {
                    try {
                        autoRotateAngleFromOrientation = JfifUtil.getAutoRotateAngleFromOrientation(new ExifInterface(string2).getAttributeInt("Orientation", 1));
                    } catch (IOException e2) {
                        xi3.a.getClass();
                        if (nl4.z(6)) {
                            nl4.D(ex5.class.getSimpleName(), 6, "Unable to retrieve thumbnail rotation for ".concat(string2), e2);
                        }
                        autoRotateAngleFromOrientation = 0;
                    }
                    o83VarF.c = autoRotateAngleFromOrientation;
                } else {
                    autoRotateAngleFromOrientation = 0;
                    o83VarF.c = autoRotateAngleFromOrientation;
                }
            }
            cursorQuery.close();
            return o83VarF;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // defpackage.ix5
    public final String e() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    public final o83 f(dw8 dw8Var, long j) {
        int i2;
        Cursor cursorQueryMiniThumbnail;
        int columnIndex;
        Rect rect = g;
        if (d94.C(rect.width(), rect.height(), dw8Var)) {
            i2 = 3;
        } else {
            Rect rect2 = f;
            i2 = d94.C(rect2.width(), rect2.height(), dw8Var) ? 1 : 0;
        }
        if (i2 == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.c, j, i2, e)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String string = cursorQueryMiniThumbnail.getString(columnIndex);
                string.getClass();
                if (new File(string).exists()) {
                    return c((int) new File(string).length(), new FileInputStream(string));
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }
}
