package com.mbridge.msdk.config.component.load.downloader.database;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.tools.q0;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    private String a;
    private long b;
    private long c;
    private String d;
    private String e;
    private long f;
    private long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1229i;
    private String j;
    private String k;
    private String l;
    private long m;
    private int n;

    private b() {
    }

    public static b a(Cursor cursor) {
        b bVar = new b();
        cursor.moveToFirst();
        for (String str : cursor.getColumnNames()) {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex != -1) {
                str.getClass();
                switch (str) {
                    case "downloadProgress":
                        bVar.a(cursor.getInt(columnIndex));
                        break;
                    case "successTime":
                        bVar.e(cursor.getLong(columnIndex));
                        break;
                    case "status":
                        bVar.b(cursor.getInt(columnIndex));
                        break;
                    case "filePath":
                        bVar.f(cursor.getString(columnIndex));
                        break;
                    case "fileSize":
                        bVar.c(cursor.getLong(columnIndex));
                        break;
                    case "businessType":
                        bVar.a(cursor.getString(columnIndex));
                        break;
                    case "cacheKey":
                        bVar.b(cursor.getString(columnIndex));
                        break;
                    case "contentType":
                        bVar.c(cursor.getString(columnIndex));
                        break;
                    case "md5":
                        bVar.e(cursor.getString(columnIndex));
                        break;
                    case "touchTime":
                        bVar.d(cursor.getLong(columnIndex));
                        break;
                    case "downloadedSize":
                        bVar.b(cursor.getLong(columnIndex));
                        break;
                    case "createTime":
                        bVar.a(cursor.getLong(columnIndex));
                        break;
                    case "originalURL":
                        bVar.d(cursor.getString(columnIndex));
                        break;
                }
            }
        }
        return bVar;
    }

    public static ContentValues b(b bVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("URL", bVar.m());
        contentValues.put("filePath", bVar.i());
        contentValues.put("fileSize", Long.valueOf(bVar.k()));
        contentValues.put("touchTime", Long.valueOf(bVar.l()));
        contentValues.put("createTime", Long.valueOf(bVar.d()));
        contentValues.put("successTime", Long.valueOf(bVar.n()));
        contentValues.put("downloadedSize", Long.valueOf(bVar.g()));
        contentValues.put("downloadProgress", Integer.valueOf(bVar.e()));
        contentValues.put("md5", bVar.h());
        contentValues.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(bVar.j()));
        contentValues.put("cacheKey", bVar.b());
        contentValues.put("businessType", bVar.a());
        return contentValues;
    }

    public void c(long j) {
        this.g = j;
    }

    public void d(String str) {
        this.d = str;
        try {
            URL url = new URL(str);
            this.e = url.getProtocol() + "://" + url.getHost() + url.getPath();
        } catch (Exception e) {
            q0.b("DownloadInfo", e.getMessage(), e);
        }
    }

    public void e(long j) {
        this.c = j;
    }

    public void f(String str) {
        this.a = str;
    }

    public long g() {
        return this.m;
    }

    public String h() {
        return this.f1228h;
    }

    public String i() {
        return this.a;
    }

    public int j() {
        return this.f1229i;
    }

    public long k() {
        return this.g;
    }

    public long l() {
        return this.f;
    }

    public String m() {
        return this.e;
    }

    public long n() {
        return this.c;
    }

    public String c() {
        return this.j;
    }

    public void e(String str) {
        this.f1228h = str;
    }

    public String f() {
        return this.d;
    }

    public void c(String str) {
        this.j = str;
    }

    public int e() {
        return this.n;
    }

    public long d() {
        return this.b;
    }

    public void d(long j) {
        this.f = j;
    }

    public String b() {
        return this.k;
    }

    public void b(String str) {
        this.k = str;
    }

    public void b(long j) {
        this.m = j;
    }

    public void b(int i2) {
        this.f1229i = i2;
    }

    public String a() {
        return this.l;
    }

    public void a(String str) {
        this.l = str;
    }

    public void a(int i2) {
        this.n = i2;
    }

    public static b a(String str, String str2, long j, long j2, long j3, long j4, long j5, int i2, String str3, int i3, String str4, String str5, String str6) {
        b bVar = new b();
        bVar.d(str);
        bVar.f(str2);
        bVar.c(j4);
        bVar.a(j);
        bVar.e(j2);
        bVar.d(j3);
        bVar.c(str3);
        bVar.b(i3);
        bVar.e(str4);
        bVar.b(str5);
        bVar.a(str6);
        bVar.b(j5);
        bVar.a(i2);
        return bVar;
    }

    public void a(long j) {
        this.b = j;
    }

    public static ContentValues a(b bVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("originalURL", bVar.f());
        contentValues.put("URL", bVar.m());
        contentValues.put("filePath", bVar.i());
        contentValues.put("fileSize", Long.valueOf(bVar.k()));
        contentValues.put("touchTime", Long.valueOf(bVar.l()));
        contentValues.put("createTime", Long.valueOf(bVar.d()));
        contentValues.put("successTime", Long.valueOf(bVar.n()));
        contentValues.put("downloadedSize", Long.valueOf(bVar.g()));
        contentValues.put("downloadProgress", Integer.valueOf(bVar.e()));
        contentValues.put("md5", bVar.h());
        contentValues.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(bVar.j()));
        contentValues.put("cacheKey", bVar.b());
        contentValues.put("businessType", bVar.a());
        return contentValues;
    }
}
