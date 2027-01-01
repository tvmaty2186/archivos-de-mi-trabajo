package com.mbridge.msdk.tracker;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
class y {
    public static long a(int i2, long j, long j2) {
        if (i2 <= 0 || j == 0 || i2 <= 10) {
            return j2;
        }
        if (i2 <= 20) {
            return ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
        if (i2 <= 30) {
            return 120000L;
        }
        if (i2 <= 40) {
            return 180000L;
        }
        return i2 <= 50 ? 240000L : 300000L;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fe  */
    public static List<i> b(Cursor cursor) {
        int i2;
        int i3;
        int i4;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        try {
            int columnIndex = cursor2.getColumnIndex("name");
            int columnIndex2 = cursor2.getColumnIndex("type");
            int columnIndex3 = cursor2.getColumnIndex("time_stamp");
            int columnIndex4 = cursor2.getColumnIndex(TrackingParamKeys.PROPERTIES);
            int columnIndex5 = cursor2.getColumnIndex(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
            int columnIndex6 = cursor2.getColumnIndex("uuid");
            int columnIndex7 = cursor2.getColumnIndex("duration");
            int columnIndex8 = cursor2.getColumnIndex("state");
            int columnIndex9 = cursor2.getColumnIndex("report_count");
            int columnIndex10 = cursor2.getColumnIndex("ignore_max_timeout");
            int columnIndex11 = cursor2.getColumnIndex("ignore_max_retry_times");
            int columnIndex12 = cursor2.getColumnIndex("invalid_time");
            int columnIndex13 = cursor2.getColumnIndex("report_error_message");
            while (cursor2.moveToNext()) {
                try {
                    i2 = columnIndex;
                    try {
                        e eVar = new e(cursor2.getString(columnIndex));
                        eVar.b(cursor2.getInt(columnIndex2));
                        int i5 = columnIndex12;
                        int i6 = columnIndex13;
                        try {
                            eVar.c(cursor2.getLong(columnIndex3));
                            eVar.a(new JSONObject(cursor2.getString(columnIndex4)));
                            eVar.a(cursor2.getInt(columnIndex5));
                            eVar.a(cursor2.getString(columnIndex6));
                            eVar.a(cursor2.getLong(columnIndex7));
                            i iVar = new i(eVar);
                            iVar.b(cursor2.getInt(columnIndex8));
                            iVar.a(cursor2.getInt(columnIndex9));
                            iVar.b(cursor2.getInt(columnIndex10) == 0);
                            iVar.a(cursor2.getInt(columnIndex11) == 0);
                            i3 = i5;
                            try {
                                iVar.a(cursor2.getLong(i3));
                                i4 = i6;
                                try {
                                    String string = cursor2.getString(i4);
                                    if (TextUtils.isEmpty(string)) {
                                        string = "";
                                    }
                                    iVar.a(string);
                                    arrayList.add(iVar);
                                } catch (JSONException e) {
                                    e = e;
                                    if (a.a) {
                                        Log.e("TrackManager", "create: ", e);
                                    }
                                    cursor2 = cursor;
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                i4 = i6;
                                if (a.a) {
                                    Log.e("TrackManager", "create: ", e);
                                }
                                cursor2 = cursor;
                                columnIndex13 = i4;
                                columnIndex12 = i3;
                                columnIndex = i2;
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            i3 = i5;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        i3 = columnIndex12;
                        i4 = columnIndex13;
                        if (a.a) {
                            Log.e("TrackManager", "create: ", e);
                        }
                        cursor2 = cursor;
                        columnIndex13 = i4;
                        columnIndex12 = i3;
                        columnIndex = i2;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    i2 = columnIndex;
                }
                columnIndex13 = i4;
                columnIndex12 = i3;
                columnIndex = i2;
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static boolean a(Object obj) {
        return obj != null;
    }

    public static boolean a(List<i> list) {
        if (b((List<?>) list)) {
            return false;
        }
        for (i iVar : list) {
            if (!b(iVar)) {
                e eVarD = iVar.d();
                if (!b(eVarD) && eVarD.h() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean a(e eVar) {
        return a((Object) eVar) && eVar.h() == 1;
    }

    public static void a(Cursor cursor) {
        try {
            if (!a((Object) cursor) || cursor.isClosed()) {
                return;
            }
            cursor.close();
        } catch (Exception unused) {
        }
    }

    public static boolean b(List<?> list) {
        return list == null || list.isEmpty();
    }

    public static boolean b(Object obj) {
        return obj == null;
    }
}
