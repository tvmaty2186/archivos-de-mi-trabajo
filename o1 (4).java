package io.adjoe.core.net;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import defpackage.d5c;
import defpackage.l8c;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o1 {
    public static final LogTag a = f7.a;

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public static Bitmap a(Context context, String str) {
        byte[] blob;
        try {
            context.getPackageName();
            return a(context.getPackageManager().getApplicationIcon(str));
        } catch (PackageManager.NameNotFoundException e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("getIconForPackage: Could not retrieve icon from installed package");
            logWarn.withTag(a);
            logWarn.withError(e);
            logWarn.log();
            fe feVarA = fe.b.a(context);
            if (str == null) {
                blob = null;
            } else {
                try {
                    Cursor cursorQuery = ((sd) feVarA.a.getValue()).getReadableDatabase().query("PartnerAppIcon", new String[]{"image_data"}, "package_name = ?", new String[]{str}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToNext()) {
                                blob = cursorQuery.getBlob(0);
                            } else {
                                blob = null;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                l8c.b(cursorQuery, th);
                                throw th2;
                            }
                        }
                    } else {
                        blob = null;
                    }
                    l8c.b(cursorQuery, null);
                } catch (Exception e2) {
                    qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{fe.c}, e2);
                    blob = null;
                    if (blob == null) {
                        return null;
                    }
                    try {
                        return BitmapFactory.decodeByteArray(blob, 0, blob.length);
                    } catch (Exception e3) {
                        qub.r(((JoeLogger) e7.a.getValue()).warn("getImage: Could not decode bitmap from byte array"), new LogTag[]{a}, e3);
                        return null;
                    }
                }
            }
            if (blob == null) {
                return null;
            }
            return BitmapFactory.decodeByteArray(blob, 0, blob.length);
        }
    }

    public static void a(Context context, HashMap map) {
        g9.a().execute(new d5c(13, map, context));
    }

    public static void a(Map map, Context context) {
        HashMap map2 = new HashMap();
        try {
            for (String str : map.keySet()) {
                String str2 = (String) map.get(str);
                if (str2 != null && !str2.trim().isEmpty()) {
                    z3.b().a(context, str2, new n1(map2, str));
                }
            }
            fe.b.a(context).a(map2);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error in getAndSaveIcons"), new LogTag[]{a}, e);
        }
    }

    public static Bitmap a(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static byte[] a(File file) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmapDecodeFile.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            if (byteArray.length == 0) {
                return null;
            }
            return byteArray;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("getBytes: Could not convert bitmap to byte array"), new LogTag[]{a}, e);
            return null;
        }
    }
}
