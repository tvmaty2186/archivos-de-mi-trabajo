package com.bytedance.sdk.openadsdk.uh.ycx;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx implements Cursor {
    int sya = 0;
    Map<String, List<String>> ycx;
    String[] zb;

    public ycx(Map<String, List<String>> map) {
        if (map == null || map.keySet() == null) {
            this.ycx = new HashMap();
            return;
        }
        this.ycx = map;
        try {
            this.zb = (String[]) map.keySet().toArray(new String[map.keySet().size()]);
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "B+cjnBfi", 27);
        }
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i2) {
        return new byte[0];
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        String[] strArr = this.zb;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        String[] strArr = this.zb;
        if (strArr == null || strArr.length == 0) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            String[] strArr2 = this.zb;
            if (i2 >= strArr2.length) {
                return 0;
            }
            if (str.equals(strArr2[i2])) {
                return i2;
            }
            i2++;
        }
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        return 0;
    }

    @Override // android.database.Cursor
    public String getColumnName(int i2) {
        if (i2 < 0) {
            return "";
        }
        String[] strArr = this.zb;
        return i2 < strArr.length ? strArr[i2] : "";
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.zb;
    }

    @Override // android.database.Cursor
    public int getCount() {
        try {
            String[] strArr = this.zb;
            if (strArr != null && strArr.length != 0) {
                return this.ycx.get(strArr[0]).size();
            }
            return 0;
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5tgypZ9M=", 39);
            return 0;
        }
    }

    @Override // android.database.Cursor
    public double getDouble(int i2) {
        try {
            return Double.parseDouble(getString(i2));
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5sQypa8uF", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
            return 0.0d;
        }
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return null;
    }

    @Override // android.database.Cursor
    public float getFloat(int i2) {
        try {
            return Float.parseFloat(getString(i2));
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5sw+zaNM=", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
            return 0.0f;
        }
    }

    @Override // android.database.Cursor
    public int getInt(int i2) {
        try {
            return Integer.parseInt(getString(i2));
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5vA2o", 195);
            return 0;
        }
    }

    @Override // android.database.Cursor
    public long getLong(int i2) {
        try {
            return Long.parseLong(getString(i2));
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5uQyybg==", 205);
            return 0L;
        }
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.sya;
    }

    @Override // android.database.Cursor
    public short getShort(int i2) {
        try {
            return Short.parseShort(getString(i2));
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5pguze9M=", 186);
            return (short) 0;
        }
    }

    @Override // android.database.Cursor
    public String getString(int i2) {
        return (i2 < 0 || i2 >= getColumnCount()) ? "" : this.ycx.get(this.zb[i2]).get(getPosition());
    }

    @Override // android.database.Cursor
    public int getType(int i2) {
        return 0;
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.sya == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.sya == getCount() - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i2) {
        return getString(i2) == null;
    }

    @Override // android.database.Cursor
    public boolean move(int i2) {
        if (this.sya + i2 >= getCount()) {
            return false;
        }
        this.sya += i2;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        if (getCount() <= 0) {
            return false;
        }
        this.sya = 0;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        if (getCount() <= 0) {
            return false;
        }
        this.sya = this.ycx.get(this.zb[0]).size() - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        if (this.sya + 1 >= getCount()) {
            return false;
        }
        this.sya++;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i2) {
        if (i2 >= getCount()) {
            return false;
        }
        this.sya = i2;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i2 = this.sya;
        if (i2 - 1 < 0) {
            return false;
        }
        this.sya = i2 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return false;
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        return null;
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.database.Cursor
    public void deactivate() {
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i2, CharArrayBuffer charArrayBuffer) {
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
    }
}
