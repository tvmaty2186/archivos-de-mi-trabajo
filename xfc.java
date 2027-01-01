package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.soloader.y;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.measurement.zzpq;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzjm;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzpm;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.services.core.fid.Constants;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xfc extends ucc {
    public final hgc d;
    public adc e;
    public volatile Boolean f;
    public final agc g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e61 f4563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f4564i;
    public final agc j;

    public xfc(oec oecVar) {
        super(oecVar);
        this.f4564i = new ArrayList();
        this.f4563h = new e61(oecVar.n);
        this.d = new hgc(this);
        this.g = new agc(this, oecVar, 0);
        this.j = new agc(this, oecVar, 1);
    }

    @Override // defpackage.ucc
    public final boolean M() {
        return false;
    }

    public final void P(zzag zzagVar) {
        boolean zQ;
        Preconditions.checkNotNull(zzagVar);
        I();
        N();
        kdc kdcVarK = ((oec) this.b).k();
        kdcVarK.H();
        byte[] bArrY0 = hhc.y0(zzagVar);
        if (bArrY0.length > 131072) {
            kdcVarK.zzj().f3792h.a("Conditional user property too long for local database. Sending directly to service");
            zQ = false;
        } else {
            zQ = kdcVarK.Q(2, bArrY0);
        }
        boolean z = zQ;
        S(new y(this, a0(true), z, new zzag(zzagVar), zzagVar));
    }

    public final void Q(AtomicReference atomicReference) {
        I();
        N();
        S(new ky0(this, atomicReference, a0(false), false, 25));
    }

    /* JADX WARN: Code duplicated, block: B:169:0x029a A[Catch: all -> 0x0116, TRY_ENTER, TryCatch #51 {all -> 0x0116, blocks: (B:61:0x010d, B:63:0x0112, B:169:0x029a, B:171:0x02a0, B:172:0x02a3, B:179:0x02c0, B:80:0x0141, B:81:0x0144, B:79:0x013d, B:91:0x015a, B:93:0x016e, B:100:0x0185, B:101:0x0189, B:102:0x018c, B:98:0x017f, B:104:0x018f, B:108:0x01a3, B:120:0x01c1, B:121:0x01c5, B:122:0x01c8, B:118:0x01bb, B:127:0x01d1, B:128:0x01dd, B:142:0x0220, B:144:0x023c, B:145:0x0247), top: B:262:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:174:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:184:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:196:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:198:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:202:0x0312  */
    /* JADX WARN: Code duplicated, block: B:203:0x031b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0335  */
    /* JADX WARN: Code duplicated, block: B:212:0x0341  */
    /* JADX WARN: Code duplicated, block: B:221:0x0360  */
    /* JADX WARN: Code duplicated, block: B:224:0x036b A[Catch: RemoteException -> 0x0392, TRY_LEAVE, TryCatch #50 {RemoteException -> 0x0392, blocks: (B:222:0x0364, B:224:0x036b), top: B:288:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x0396  */
    /* JADX WARN: Code duplicated, block: B:238:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:244:0x03da  */
    /* JADX WARN: Code duplicated, block: B:250:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:273:0x03c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0345 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x03de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void R(adc adcVar, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) throws Throwable {
        ArrayList arrayList;
        int i2;
        int i3;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseT;
        Cursor cursorQuery;
        Cursor cursor2;
        int i4;
        String str;
        String[] strArr;
        int i5;
        zzag zzagVarCreateFromParcel;
        zzpm zzpmVarCreateFromParcel;
        int size;
        boolean zR;
        int size2;
        int i6;
        AbstractSafeParcelable abstractSafeParcelable2;
        boolean z;
        long jElapsedRealtime;
        long j;
        long jCurrentTimeMillis;
        oec oecVar = (oec) this.b;
        I();
        N();
        int i7 = 100;
        int i8 = 100;
        int i9 = 0;
        while (i9 < 1001 && i8 == i7) {
            ArrayList arrayList2 = new ArrayList();
            kdc kdcVarK = oecVar.k();
            Clock clock = oecVar.n;
            kdcVarK.I();
            if (kdcVarK.e) {
                i2 = i7;
            } else {
                arrayList = new ArrayList();
                if (((oec) kdcVarK.b).a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i10 = 5;
                    i2 = i7;
                    int i11 = 5;
                    int i12 = 0;
                    while (true) {
                        if (i12 < i10) {
                            try {
                                sQLiteDatabaseT = kdcVarK.T();
                                if (sQLiteDatabaseT == null) {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    kdcVarK.e = true;
                                                    if (sQLiteDatabaseT != null) {
                                                        sQLiteDatabaseT.close();
                                                    }
                                                } catch (SQLiteException e) {
                                                    e = e;
                                                    cursor2 = null;
                                                    i9 = i9;
                                                    if (sQLiteDatabaseT != null && sQLiteDatabaseT.inTransaction()) {
                                                        sQLiteDatabaseT.endTransaction();
                                                    }
                                                    kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                    kdcVarK.e = true;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    if (sQLiteDatabaseT != null) {
                                                        sQLiteDatabaseT.close();
                                                    }
                                                    i12++;
                                                    i9 = i9;
                                                    i10 = 5;
                                                }
                                            } catch (SQLiteFullException e2) {
                                                e = e2;
                                                sQLiteDatabaseT = sQLiteDatabaseT;
                                                cursorQuery = null;
                                                i9 = i9;
                                                try {
                                                    kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                    kdcVarK.e = true;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    if (sQLiteDatabaseT != null) {
                                                        sQLiteDatabaseT.close();
                                                    }
                                                    i12++;
                                                    i9 = i9;
                                                    i10 = 5;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    cursor = cursorQuery;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabaseT != null) {
                                                        sQLiteDatabaseT.close();
                                                    }
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteDatabaseT = sQLiteDatabaseT;
                                            cursor = null;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseT != null) {
                                                sQLiteDatabaseT.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        cursor2 = null;
                                        SystemClock.sleep(i11);
                                        i11 += 20;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabaseT != null) {
                                            sQLiteDatabaseT.close();
                                        }
                                        i12++;
                                        i9 = i9;
                                        i10 = 5;
                                    }
                                } else {
                                    try {
                                        sQLiteDatabaseT.beginTransaction();
                                        long jP = kdc.P(sQLiteDatabaseT);
                                        long j2 = -1;
                                        if (jP != -1) {
                                            i4 = 0;
                                            try {
                                                try {
                                                    str = "rowid<?";
                                                    strArr = new String[]{String.valueOf(jP)};
                                                } catch (SQLiteDatabaseLockedException unused2) {
                                                    cursor2 = null;
                                                    SystemClock.sleep(i11);
                                                    i11 += 20;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    if (sQLiteDatabaseT != null) {
                                                        sQLiteDatabaseT.close();
                                                    }
                                                    i12++;
                                                    i9 = i9;
                                                    i10 = 5;
                                                }
                                            } catch (SQLiteException e3) {
                                                e = e3;
                                                cursor2 = null;
                                                i9 = i9;
                                                if (sQLiteDatabaseT != null) {
                                                    sQLiteDatabaseT.endTransaction();
                                                }
                                                kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                kdcVarK.e = true;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                if (sQLiteDatabaseT != null) {
                                                    sQLiteDatabaseT.close();
                                                }
                                                i12++;
                                                i9 = i9;
                                                i10 = 5;
                                            }
                                        } else {
                                            i4 = 0;
                                            str = null;
                                            strArr = null;
                                        }
                                        try {
                                            cursorQuery = sQLiteDatabaseT.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(i2));
                                            sQLiteDatabaseT = sQLiteDatabaseT;
                                            while (cursorQuery.moveToNext()) {
                                                try {
                                                    try {
                                                        try {
                                                            j2 = cursorQuery.getLong(i4);
                                                            try {
                                                                int i13 = cursorQuery.getInt(1);
                                                                i9 = i9;
                                                                try {
                                                                    try {
                                                                        byte[] blob = cursorQuery.getBlob(2);
                                                                        if (i13 == 0) {
                                                                            try {
                                                                                Parcel parcelObtain = Parcel.obtain();
                                                                                try {
                                                                                    cursor2 = cursorQuery;
                                                                                    try {
                                                                                        try {
                                                                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                            parcelObtain.setDataPosition(0);
                                                                                            zzbl zzblVarCreateFromParcel = zzbl.CREATOR.createFromParcel(parcelObtain);
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        parcelObtain.recycle();
                                                                                                        if (zzblVarCreateFromParcel != null) {
                                                                                                            arrayList.add(zzblVarCreateFromParcel);
                                                                                                        }
                                                                                                    } catch (SQLiteFullException e4) {
                                                                                                        e = e4;
                                                                                                        cursorQuery = cursor2;
                                                                                                        kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                                                                        kdcVarK.e = true;
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseT != null) {
                                                                                                            sQLiteDatabaseT.close();
                                                                                                        }
                                                                                                        i12++;
                                                                                                        i9 = i9;
                                                                                                        i10 = 5;
                                                                                                    }
                                                                                                } catch (Throwable th3) {
                                                                                                    th = th3;
                                                                                                    cursor = cursor2;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseT != null) {
                                                                                                        sQLiteDatabaseT.close();
                                                                                                    }
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (SQLiteDatabaseLockedException unused3) {
                                                                                                SystemClock.sleep(i11);
                                                                                                i11 += 20;
                                                                                                if (cursor2 != null) {
                                                                                                    cursor2.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseT != null) {
                                                                                                    sQLiteDatabaseT.close();
                                                                                                }
                                                                                                i12++;
                                                                                                i9 = i9;
                                                                                                i10 = 5;
                                                                                            } catch (SQLiteException e5) {
                                                                                                e = e5;
                                                                                                if (sQLiteDatabaseT != null) {
                                                                                                    sQLiteDatabaseT.endTransaction();
                                                                                                }
                                                                                                kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                                                                kdcVarK.e = true;
                                                                                                if (cursor2 != null) {
                                                                                                    cursor2.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseT != null) {
                                                                                                    sQLiteDatabaseT.close();
                                                                                                }
                                                                                                i12++;
                                                                                                i9 = i9;
                                                                                                i10 = 5;
                                                                                            }
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            parcelObtain.recycle();
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (SafeParcelReader.ParseException unused4) {
                                                                                        kdcVarK.zzj().g.a("Failed to load event from local database");
                                                                                        parcelObtain.recycle();
                                                                                    }
                                                                                } catch (SafeParcelReader.ParseException unused5) {
                                                                                    cursor2 = cursorQuery;
                                                                                } catch (Throwable th5) {
                                                                                    th = th5;
                                                                                }
                                                                            } catch (SQLiteFullException e6) {
                                                                                e = e6;
                                                                                kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                                                kdcVarK.e = true;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                }
                                                                                if (sQLiteDatabaseT != null) {
                                                                                    sQLiteDatabaseT.close();
                                                                                }
                                                                                i12++;
                                                                                i9 = i9;
                                                                                i10 = 5;
                                                                            }
                                                                        } else {
                                                                            cursor2 = cursorQuery;
                                                                            if (i13 == 1) {
                                                                                Parcel parcelObtain2 = Parcel.obtain();
                                                                                try {
                                                                                    try {
                                                                                        parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                        parcelObtain2.setDataPosition(0);
                                                                                        zzpmVarCreateFromParcel = zzpm.CREATOR.createFromParcel(parcelObtain2);
                                                                                        parcelObtain2.recycle();
                                                                                    } catch (SafeParcelReader.ParseException unused6) {
                                                                                        kdcVarK.zzj().g.a("Failed to load user property from local database");
                                                                                        parcelObtain2.recycle();
                                                                                        zzpmVarCreateFromParcel = null;
                                                                                    }
                                                                                    if (zzpmVarCreateFromParcel != null) {
                                                                                        arrayList.add(zzpmVarCreateFromParcel);
                                                                                    }
                                                                                } catch (Throwable th6) {
                                                                                    parcelObtain2.recycle();
                                                                                    throw th6;
                                                                                }
                                                                            } else if (i13 == 2) {
                                                                                try {
                                                                                    Parcel parcelObtain3 = Parcel.obtain();
                                                                                    try {
                                                                                        i5 = 0;
                                                                                        try {
                                                                                            try {
                                                                                                parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                                parcelObtain3.setDataPosition(0);
                                                                                                zzagVarCreateFromParcel = zzag.CREATOR.createFromParcel(parcelObtain3);
                                                                                                try {
                                                                                                    parcelObtain3.recycle();
                                                                                                    if (zzagVarCreateFromParcel != null) {
                                                                                                        arrayList.add(zzagVarCreateFromParcel);
                                                                                                    }
                                                                                                } catch (SQLiteDatabaseLockedException unused7) {
                                                                                                    SystemClock.sleep(i11);
                                                                                                    i11 += 20;
                                                                                                    if (cursor2 != null) {
                                                                                                        cursor2.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseT != null) {
                                                                                                        sQLiteDatabaseT.close();
                                                                                                    }
                                                                                                    i12++;
                                                                                                    i9 = i9;
                                                                                                    i10 = 5;
                                                                                                } catch (SQLiteException e7) {
                                                                                                    e = e7;
                                                                                                    if (sQLiteDatabaseT != null) {
                                                                                                        sQLiteDatabaseT.endTransaction();
                                                                                                    }
                                                                                                    kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                                                                    kdcVarK.e = true;
                                                                                                    if (cursor2 != null) {
                                                                                                        cursor2.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseT != null) {
                                                                                                        sQLiteDatabaseT.close();
                                                                                                    }
                                                                                                    i12++;
                                                                                                    i9 = i9;
                                                                                                    i10 = 5;
                                                                                                }
                                                                                            } catch (Throwable th7) {
                                                                                                th = th7;
                                                                                                parcelObtain3.recycle();
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (SafeParcelReader.ParseException unused8) {
                                                                                            kdcVarK.zzj().g.a("Failed to load conditional user property from local database");
                                                                                            parcelObtain3.recycle();
                                                                                            zzagVarCreateFromParcel = null;
                                                                                        }
                                                                                    } catch (SafeParcelReader.ParseException unused9) {
                                                                                        i5 = 0;
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                    }
                                                                                } catch (SQLiteFullException e8) {
                                                                                    e = e8;
                                                                                    cursorQuery = cursor2;
                                                                                    kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                                                                    kdcVarK.e = true;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabaseT != null) {
                                                                                        sQLiteDatabaseT.close();
                                                                                    }
                                                                                    i12++;
                                                                                    i9 = i9;
                                                                                    i10 = 5;
                                                                                }
                                                                            } else {
                                                                                i5 = 0;
                                                                                if (i13 == 3) {
                                                                                    kdcVarK.zzj().j.a("Skipping app launch break");
                                                                                } else {
                                                                                    kdcVarK.zzj().g.a("Unknown record type in local database");
                                                                                }
                                                                            }
                                                                            i4 = i5;
                                                                            i9 = i9;
                                                                            cursorQuery = cursor2;
                                                                        }
                                                                        i5 = 0;
                                                                        i4 = i5;
                                                                        i9 = i9;
                                                                        cursorQuery = cursor2;
                                                                    } catch (SQLiteFullException e9) {
                                                                        e = e9;
                                                                        cursor2 = cursorQuery;
                                                                    }
                                                                } catch (SQLiteDatabaseLockedException unused10) {
                                                                    cursor2 = cursorQuery;
                                                                } catch (SQLiteException e10) {
                                                                    e = e10;
                                                                    cursor2 = cursorQuery;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused11) {
                                                                cursor2 = cursorQuery;
                                                                i9 = i9;
                                                            } catch (SQLiteFullException e11) {
                                                                e = e11;
                                                                cursor2 = cursorQuery;
                                                                i9 = i9;
                                                            } catch (SQLiteException e12) {
                                                                e = e12;
                                                                cursor2 = cursorQuery;
                                                                i9 = i9;
                                                            }
                                                        } catch (SQLiteDatabaseLockedException unused12) {
                                                            cursor2 = cursorQuery;
                                                            i9 = i9;
                                                        } catch (SQLiteFullException e13) {
                                                            e = e13;
                                                            cursor2 = cursorQuery;
                                                            i9 = i9;
                                                        } catch (SQLiteException e14) {
                                                            e = e14;
                                                            cursor2 = cursorQuery;
                                                            i9 = i9;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        cursor2 = cursorQuery;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused13) {
                                                    cursor2 = cursorQuery;
                                                    i9 = i9;
                                                } catch (SQLiteFullException e15) {
                                                    e = e15;
                                                    cursor2 = cursorQuery;
                                                    i9 = i9;
                                                } catch (SQLiteException e16) {
                                                    e = e16;
                                                    cursor2 = cursorQuery;
                                                    i9 = i9;
                                                }
                                            }
                                            Cursor cursor3 = cursorQuery;
                                            i3 = i9;
                                            if (sQLiteDatabaseT.delete("messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList.size()) {
                                                kdcVarK.zzj().g.a("Fewer entries removed from local database than expected");
                                            }
                                            sQLiteDatabaseT.setTransactionSuccessful();
                                            sQLiteDatabaseT.endTransaction();
                                            cursor3.close();
                                            sQLiteDatabaseT.close();
                                        } catch (SQLiteFullException e17) {
                                            e = e17;
                                            i9 = i9;
                                            cursorQuery = null;
                                            kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                            kdcVarK.e = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseT != null) {
                                                sQLiteDatabaseT.close();
                                            }
                                            i12++;
                                            i9 = i9;
                                            i10 = 5;
                                        } catch (SQLiteException e18) {
                                            e = e18;
                                            cursor2 = null;
                                            if (sQLiteDatabaseT != null) {
                                                sQLiteDatabaseT.endTransaction();
                                            }
                                            kdcVarK.zzj().g.b("Error reading entries from local database", e);
                                            kdcVarK.e = true;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabaseT != null) {
                                                sQLiteDatabaseT.close();
                                            }
                                            i12++;
                                            i9 = i9;
                                            i10 = 5;
                                        }
                                    } catch (SQLiteFullException e19) {
                                        e = e19;
                                    } catch (SQLiteException e20) {
                                        e = e20;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused14) {
                                sQLiteDatabaseT = null;
                            } catch (SQLiteFullException e21) {
                                e = e21;
                                i9 = i9;
                                cursorQuery = null;
                                sQLiteDatabaseT = null;
                            } catch (SQLiteException e22) {
                                e = e22;
                                sQLiteDatabaseT = null;
                            } catch (Throwable th10) {
                                th = th10;
                                cursor = null;
                                sQLiteDatabaseT = null;
                            }
                        } else {
                            i3 = i9;
                            kdcVarK.zzj().j.a("Failed to read events from database in reasonable time");
                            arrayList = null;
                        }
                        i12++;
                        i9 = i9;
                        i10 = 5;
                    }
                } else {
                    i2 = i7;
                    i3 = i9;
                }
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                int i14 = i2;
                if (abstractSafeParcelable != null && size < i14) {
                    arrayList2.add(abstractSafeParcelable);
                }
                zR = oecVar.g.R(null, vbc.O0);
                size2 = arrayList2.size();
                i6 = 0;
                while (i6 < size2) {
                    int i15 = i6 + 1;
                    abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList2.get(i6);
                    if (abstractSafeParcelable2 instanceof zzbl) {
                        if (zR) {
                            try {
                                jCurrentTimeMillis = clock.currentTimeMillis();
                                try {
                                    jElapsedRealtime = clock.elapsedRealtime();
                                    j = jCurrentTimeMillis;
                                } catch (RemoteException e23) {
                                    e = e23;
                                    z = zR;
                                    jElapsedRealtime = 0;
                                    j = jCurrentTimeMillis;
                                    zzj().g.b("Failed to send event to the service", e);
                                    if (!z && j != 0) {
                                        mdc.a(oecVar).b(13, (int) (clock.elapsedRealtime() - jElapsedRealtime), j, clock.currentTimeMillis());
                                    }
                                    i6 = i15;
                                    zR = z;
                                }
                            } catch (RemoteException e24) {
                                e = e24;
                                z = zR;
                                jElapsedRealtime = 0;
                                j = 0;
                            }
                        } else {
                            jElapsedRealtime = 0;
                            j = 0;
                        }
                        try {
                            adcVar.y((zzbl) abstractSafeParcelable2, zzpVar);
                            if (zR) {
                                zzj().o.a("Logging telemetry for logEvent from database");
                                z = zR;
                                try {
                                    mdc.a(oecVar).b(0, (int) (clock.elapsedRealtime() - jElapsedRealtime), j, clock.currentTimeMillis());
                                } catch (RemoteException e25) {
                                    e = e25;
                                    zzj().g.b("Failed to send event to the service", e);
                                    if (!z) {
                                    }
                                }
                            } else {
                                z = zR;
                            }
                        } catch (RemoteException e26) {
                            e = e26;
                            z = zR;
                        }
                    } else {
                        z = zR;
                        if (abstractSafeParcelable2 instanceof zzpm) {
                            try {
                                adcVar.l((zzpm) abstractSafeParcelable2, zzpVar);
                            } catch (RemoteException e27) {
                                zzj().g.b("Failed to send user property to the service", e27);
                            }
                        } else if (abstractSafeParcelable2 instanceof zzag) {
                            try {
                                adcVar.p((zzag) abstractSafeParcelable2, zzpVar);
                            } catch (RemoteException e28) {
                                zzj().g.b("Failed to send conditional user property to the service", e28);
                            }
                        } else {
                            zzj().g.a("Discarding data. Unrecognized parcel type.");
                        }
                    }
                    i6 = i15;
                    zR = z;
                }
                i9 = i3 + 1;
                i7 = 100;
                i8 = size;
            }
            i3 = i9;
            arrayList = null;
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = 0;
            }
            int i16 = i2;
            if (abstractSafeParcelable != null) {
                arrayList2.add(abstractSafeParcelable);
            }
            zR = oecVar.g.R(null, vbc.O0);
            size2 = arrayList2.size();
            i6 = 0;
            while (i6 < size2) {
                int i17 = i6 + 1;
                abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList2.get(i6);
                if (abstractSafeParcelable2 instanceof zzbl) {
                    if (zR) {
                        jCurrentTimeMillis = clock.currentTimeMillis();
                        jElapsedRealtime = clock.elapsedRealtime();
                        j = jCurrentTimeMillis;
                    } else {
                        jElapsedRealtime = 0;
                        j = 0;
                    }
                    adcVar.y((zzbl) abstractSafeParcelable2, zzpVar);
                    if (zR) {
                        zzj().o.a("Logging telemetry for logEvent from database");
                        z = zR;
                        mdc.a(oecVar).b(0, (int) (clock.elapsedRealtime() - jElapsedRealtime), j, clock.currentTimeMillis());
                    } else {
                        z = zR;
                    }
                } else {
                    z = zR;
                    if (abstractSafeParcelable2 instanceof zzpm) {
                        adcVar.l((zzpm) abstractSafeParcelable2, zzpVar);
                    } else if (abstractSafeParcelable2 instanceof zzag) {
                        adcVar.p((zzag) abstractSafeParcelable2, zzpVar);
                    } else {
                        zzj().g.a("Discarding data. Unrecognized parcel type.");
                    }
                }
                i6 = i17;
                zR = z;
            }
            i9 = i3 + 1;
            i7 = 100;
            i8 = size;
        }
    }

    public final void S(Runnable runnable) {
        I();
        if (V()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f4564i;
        if (arrayList.size() >= 1000) {
            zzj().g.a("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.j.b(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        T();
    }

    public final void T() {
        I();
        N();
        if (V()) {
            return;
        }
        if (X()) {
            hgc hgcVar = this.d;
            hgcVar.c.I();
            Context context = ((oec) hgcVar.c.b).a;
            synchronized (hgcVar) {
                try {
                    if (hgcVar.a) {
                        hgcVar.c.zzj().o.a("Connection attempt already in progress");
                        return;
                    }
                    if (hgcVar.b != null && (hgcVar.b.isConnecting() || hgcVar.b.isConnected())) {
                        hgcVar.c.zzj().o.a("Already awaiting connection attempt");
                        return;
                    }
                    hgcVar.b = new ndc(context, Looper.getMainLooper(), 93, hgcVar, hgcVar, null);
                    hgcVar.c.zzj().o.a("Connecting to remote service");
                    hgcVar.a = true;
                    Preconditions.checkNotNull(hgcVar.b);
                    hgcVar.b.checkAvailabilityAndConnect();
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (((oec) this.b).g.U()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = ((oec) this.b).a.getPackageManager().queryIntentServices(new Intent().setClassName(((oec) this.b).a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzj().g.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(((oec) this.b).a, "com.google.android.gms.measurement.AppMeasurementService"));
        hgc hgcVar2 = this.d;
        hgcVar2.c.I();
        Context context2 = ((oec) hgcVar2.c.b).a;
        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
        synchronized (hgcVar2) {
            try {
                boolean z = hgcVar2.a;
                xfc xfcVar = hgcVar2.c;
                if (z) {
                    xfcVar.zzj().o.a("Connection attempt already in progress");
                    return;
                }
                xfcVar.zzj().o.a("Using local app measurement service");
                hgcVar2.a = true;
                connectionTracker.bindService(context2, intent, hgcVar2.c.d, 129);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void U() {
        I();
        N();
        hgc hgcVar = this.d;
        if (hgcVar.b != null && (hgcVar.b.isConnected() || hgcVar.b.isConnecting())) {
            hgcVar.b.disconnect();
        }
        hgcVar.b = null;
        try {
            ConnectionTracker.getInstance().unbindService(((oec) this.b).a, this.d);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.e = null;
    }

    public final boolean V() {
        I();
        N();
        return this.e != null;
    }

    public final boolean W() {
        I();
        N();
        return !X() || H().N0() >= ((Integer) vbc.D0.a(null)).intValue();
    }

    public final boolean X() {
        boolean z;
        I();
        N();
        if (this.f == null) {
            I();
            N();
            ydc ydcVarG = G();
            ydcVarG.I();
            boolean z2 = false;
            Boolean boolValueOf = !ydcVarG.P().contains("use_service") ? null : Boolean.valueOf(ydcVarG.P().getBoolean("use_service", false));
            boolean z3 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                idc idcVarJ = ((oec) this.b).j();
                idcVarJ.N();
                if (idcVarJ.m == 1) {
                    z = true;
                } else {
                    zzj().o.a("Checking service availability");
                    int iIsGooglePlayServicesAvailable = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(((oec) H().b).a, 12451000);
                    if (iIsGooglePlayServicesAvailable != 0) {
                        if (iIsGooglePlayServicesAvailable == 1) {
                            zzj().o.a("Service missing");
                        } else if (iIsGooglePlayServicesAvailable != 2) {
                            if (iIsGooglePlayServicesAvailable == 3) {
                                zzj().j.a("Service disabled");
                            } else if (iIsGooglePlayServicesAvailable == 9) {
                                zzj().j.a("Service invalid");
                            } else if (iIsGooglePlayServicesAvailable != 18) {
                                zzj().j.b("Unexpected service status", Integer.valueOf(iIsGooglePlayServicesAvailable));
                            } else {
                                zzj().j.a("Service updating");
                            }
                            z = false;
                            z3 = false;
                        } else {
                            zzj().n.a("Service container out of date");
                            if (H().N0() >= 17443) {
                                z3 = boolValueOf == null;
                                z = false;
                            }
                        }
                        z = true;
                        z3 = false;
                    } else {
                        zzj().o.a("Service available");
                    }
                    z = true;
                }
                if (z3 || !((oec) this.b).g.U()) {
                    z2 = z;
                } else {
                    zzj().g.a("No way to upload. Consider using the full version of Analytics");
                }
                if (z2) {
                    ydc ydcVarG2 = G();
                    ydcVarG2.I();
                    SharedPreferences.Editor editorEdit = ydcVarG2.P().edit();
                    editorEdit.putBoolean("use_service", z3);
                    editorEdit.apply();
                }
            }
            this.f = Boolean.valueOf(z3);
        }
        return this.f.booleanValue();
    }

    public final void Y() {
        I();
        pdc pdcVar = zzj().o;
        ArrayList arrayList = this.f4564i;
        pdcVar.b("Processing queued up service tasks", Integer.valueOf(arrayList.size()));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                ((Runnable) obj).run();
            } catch (RuntimeException e) {
                zzj().g.b("Task exception while flushing queue", e);
            }
        }
        arrayList.clear();
        this.j.a();
    }

    public final void Z() {
        I();
        e61 e61Var = this.f4563h;
        e61Var.b = ((Clock) e61Var.c).elapsedRealtime();
        this.g.b(((Long) vbc.T.a(null)).longValue());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ad  */
    public final zzp a0(boolean z) {
        String str;
        long j;
        long j2;
        String str2;
        String str3;
        String str4;
        int i2;
        int i3;
        long j3;
        long j4;
        int iF0;
        long j5;
        String strI;
        long jAbs;
        Pair pair;
        idc idcVarJ = ((oec) this.b).j();
        if (z) {
            odc odcVarZzj = zzj();
            if (odcVarZzj.G().g == null) {
                strI = null;
            } else {
                eu7 eu7Var = odcVarZzj.G().g;
                ydc ydcVar = (ydc) eu7Var.e;
                ydcVar.I();
                ydcVar.I();
                long j6 = ((ydc) eu7Var.e).P().getLong((String) eu7Var.b, 0L);
                if (j6 == 0) {
                    eu7Var.j();
                    jAbs = 0;
                } else {
                    jAbs = Math.abs(j6 - ((oec) ydcVar.b).n.currentTimeMillis());
                }
                long j7 = eu7Var.a;
                if (jAbs < j7) {
                    pair = null;
                } else if (jAbs > (j7 << 1)) {
                    eu7Var.j();
                    pair = null;
                } else {
                    String string = ydcVar.P().getString((String) eu7Var.d, null);
                    long j8 = ydcVar.P().getLong((String) eu7Var.c, 0L);
                    eu7Var.j();
                    pair = (string == null || j8 <= 0) ? ydc.B : new Pair(string, Long.valueOf(j8));
                }
                if (pair == null || pair == ydc.B) {
                    strI = null;
                } else {
                    strI = js1.i(String.valueOf(pair.second), ":", (String) pair.first);
                }
            }
            str = strI;
        } else {
            str = null;
        }
        oec oecVar = (oec) idcVarJ.b;
        idcVarJ.I();
        String strP = idcVarJ.P();
        String strQ = idcVarJ.Q();
        idcVarJ.N();
        String str5 = idcVarJ.e;
        idcVarJ.N();
        long j9 = idcVarJ.f;
        idcVarJ.N();
        Preconditions.checkNotNull(idcVarJ.g);
        String str6 = idcVarJ.g;
        idcVarJ.N();
        idcVarJ.I();
        if (idcVarJ.f3017i == 0) {
            hhc hhcVar = oecVar.l;
            oec.b(hhcVar);
            Context context = oecVar.a;
            j = 0;
            String packageName = context.getPackageName();
            hhcVar.I();
            Preconditions.checkNotNull(context);
            Preconditions.checkNotEmpty(packageName);
            PackageManager packageManager = context.getPackageManager();
            MessageDigest messageDigestT0 = hhc.T0();
            long jQ = -1;
            if (messageDigestT0 == null) {
                hhcVar.zzj().g.a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (!hhcVar.H0(context, packageName)) {
                            Signature[] signatureArr = Wrappers.packageManager(context).getPackageInfo(((oec) hhcVar.b).a.getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                hhcVar.zzj().j.a("Could not get signatures");
                            } else {
                                jQ = hhc.Q(messageDigestT0.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        hhcVar.zzj().g.b("Package name not found", e);
                    }
                    idcVarJ.f3017i = j5;
                }
                j5 = 0;
                idcVarJ.f3017i = j5;
            }
            j5 = jQ;
            idcVarJ.f3017i = j5;
        } else {
            j = 0;
        }
        long j10 = idcVarJ.f3017i;
        long j11 = j;
        boolean zF = oecVar.f();
        Context context2 = oecVar.a;
        fac facVar = oecVar.g;
        boolean z2 = !idcVarJ.G().t;
        idcVarJ.I();
        if (oecVar.f()) {
            if (zzpq.zza() && facVar.R(null, vbc.B0)) {
                idcVarJ.zzj().o.a("Disabled IID for tests.");
                j2 = j10;
                str2 = null;
            } else {
                try {
                    Class<?> clsLoadClass = context2.getClassLoader().loadClass(Constants.FID_CLASS);
                    if (clsLoadClass == null) {
                        j2 = j10;
                    } else {
                        try {
                            j2 = j10;
                            try {
                                Object objInvoke = clsLoadClass.getDeclaredMethod(Constants.GET_INSTANCE, Context.class).invoke(null, context2);
                                if (objInvoke == null) {
                                    str2 = null;
                                } else {
                                    try {
                                        str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                    } catch (Exception unused) {
                                        idcVarJ.zzj().l.a("Failed to retrieve Firebase Instance Id");
                                        str2 = null;
                                    }
                                }
                            } catch (Exception unused2) {
                                idcVarJ.zzj().k.a("Failed to obtain Firebase Analytics instance");
                            }
                        } catch (Exception unused3) {
                            j2 = j10;
                        }
                    }
                } catch (ClassNotFoundException unused4) {
                }
                str2 = null;
            }
            str3 = str2;
        } else {
            j2 = j10;
            str3 = null;
        }
        ydc ydcVar2 = oecVar.f3799h;
        oec.b(ydcVar2);
        String str7 = str3;
        long jF = ydcVar2.f4622h.f();
        long jMin = oecVar.I;
        if (jF != j11) {
            jMin = Math.min(jMin, jF);
        }
        idcVarJ.N();
        int i4 = idcVarJ.m;
        Boolean boolQ = facVar.Q("google_analytics_adid_collection_enabled");
        boolean z3 = boolQ == null || boolQ.booleanValue();
        ydc ydcVarG = idcVarJ.G();
        ydcVarG.I();
        boolean z4 = ydcVarG.P().getBoolean("deferred_analytics_collection", false);
        idcVarJ.N();
        String str8 = idcVarJ.o;
        Boolean boolValueOf = Boolean.valueOf(facVar.O("google_analytics_default_allow_ad_personalization_signals", true) != zzjm.GRANTED);
        long j12 = idcVarJ.j;
        List list = idcVarJ.k;
        String strL = idcVarJ.G().R().l();
        if (idcVarJ.l == null) {
            idcVarJ.l = idcVarJ.H().S0();
        }
        String str9 = idcVarJ.l;
        if (idcVarJ.G().R().i(zzjj$zza.ANALYTICS_STORAGE)) {
            idcVarJ.I();
            if (idcVarJ.q != j11) {
                long jCurrentTimeMillis = oecVar.n.currentTimeMillis() - idcVarJ.q;
                if (idcVarJ.p != null && jCurrentTimeMillis > 86400000 && idcVarJ.r == null) {
                    idcVarJ.R();
                }
            }
            if (idcVarJ.p == null) {
                idcVarJ.R();
            }
            str4 = idcVarJ.p;
        } else {
            str4 = null;
        }
        Boolean boolQ2 = facVar.Q("google_analytics_sgtm_upload_enabled");
        boolean zBooleanValue = boolQ2 == null ? false : boolQ2.booleanValue();
        hhc hhcVarH = idcVarJ.H();
        boolean z5 = zBooleanValue;
        String strP2 = idcVarJ.P();
        oec oecVar2 = (oec) hhcVarH.b;
        String str10 = str4;
        if (oecVar2.a.getPackageManager() == null) {
            j3 = j11;
        } else {
            try {
                i2 = 0;
                try {
                    ApplicationInfo applicationInfo = Wrappers.packageManager(oecVar2.a).getApplicationInfo(strP2, 0);
                    i3 = applicationInfo != null ? applicationInfo.targetSdkVersion : i2;
                } catch (PackageManager.NameNotFoundException unused5) {
                    hhcVarH.zzj().m.b("PackageManager failed to find running app: app_id", strP2);
                }
            } catch (PackageManager.NameNotFoundException unused6) {
                i2 = 0;
            }
            j3 = i3;
        }
        int i5 = idcVarJ.G().R().b;
        ydc ydcVarG2 = idcVarJ.G();
        ydcVarG2.I();
        SharedPreferences sharedPreferencesP = ydcVarG2.P();
        long j13 = j3;
        String str11 = mbc.c(sharedPreferencesP.getString("dma_consent_settings", null)).b;
        if (zzoy.zza() && facVar.R(null, vbc.Q0)) {
            idcVarJ.H();
            iF0 = hhc.F0();
            j4 = j13;
        } else {
            j4 = j13;
            iF0 = 0;
        }
        return new zzp(strP, strQ, str5, j9, str6, 114010L, j2, str, zF, z2, str7, jMin, i4, z3, z4, str8, boolValueOf, j12, list, strL, str9, str10, z5, j4, i5, str11, iF0, (zzoy.zza() && facVar.R(null, vbc.Q0)) ? idcVarJ.H().Q0() : j11, facVar.d, String.valueOf(xec.a(facVar.O("google_analytics_default_allow_ad_personalization_signals", true))), oecVar.I, facVar.R(null, vbc.L0) ? oecVar.m().Q().zza() : 0);
    }
}
