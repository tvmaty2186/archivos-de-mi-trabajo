package com.bytedance.ycx.ycx;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteStatement;
import android.os.SystemClock;
import com.bytedance.ycx.ycx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul<T extends com.bytedance.ycx.ycx<?>> {
    private final com.bytedance.ycx.zb<T> dj;
    private SQLiteStatement ea;
    private com.bytedance.ycx.ycx.ycx.ycx jc;
    private volatile long ok;
    private volatile long ry;
    private final zb sya;
    private volatile boolean xkz;
    private final ArrayList<T> zb = new ArrayList<>();
    private final HashSet<String> lud = new HashSet<>();
    private final HashSet<String> lt = new HashSet<>();
    private final HashSet<String> ul = new HashSet<>();
    private final HashSet<String> fby = new HashSet<>();
    private final AtomicInteger jw = new AtomicInteger(0);
    volatile AtomicInteger ycx = new AtomicInteger(0);

    public ul(zb zbVar, com.bytedance.ycx.zb<T> zbVar2) {
        com.bytedance.ycx.sya.InterfaceC0154sya interfaceC0154syaUl;
        this.sya = zbVar;
        this.dj = zbVar2;
        if (zbVar2.lt() && (interfaceC0154syaUl = zbVar2.ul()) != null) {
            this.jc = new com.bytedance.ycx.ycx.ycx.ycx(zbVar, fby(), interfaceC0154syaUl);
        }
        if (zbVar.sya().ul() >= zbVar2.ycx()) {
            zbVar2.toString();
        }
    }

    private void lt(sya syaVar) {
        HashSet<String> hashSet;
        SQLiteDatabase writableDatabase;
        if (this.lt.isEmpty()) {
            return;
        }
        synchronized (this.lt) {
            hashSet = new HashSet(this.lt);
            this.lt.clear();
            try {
            } catch (Exception unused) {
                return;
            }
        }
        try {
            writableDatabase = syaVar.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                HashSet hashSet2 = new HashSet();
                for (String str : hashSet) {
                    if (writableDatabase.delete(this.dj.dj(), "data_id = ?", new String[]{str}) == 0) {
                        hashSet2.add(str);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                hashSet.size();
                hashSet2.size();
                if (writableDatabase.inTransaction()) {
                    writableDatabase.endTransaction();
                }
            } catch (Throwable unused2) {
                try {
                    com.bytedance.ycx.ycx.ycx.ycx ycxVar = this.jc;
                    if (ycxVar != null) {
                        ycxVar.ycx(10002);
                    }
                    if (writableDatabase == null || !writableDatabase.inTransaction()) {
                        return;
                    }
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    if (writableDatabase != null) {
                        try {
                            if (writableDatabase.inTransaction()) {
                                writableDatabase.endTransaction();
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable unused4) {
            writableDatabase = null;
        }
    }

    public void dj(sya syaVar) {
        ArrayList<String> arrayList;
        synchronized (this.ul) {
            arrayList = new ArrayList<>(this.ul);
            this.ul.clear();
        }
        int i2 = 0;
        ycx(syaVar, arrayList, false);
        synchronized (this.lud) {
            try {
                int size = arrayList.size();
                while (i2 < size) {
                    String str = arrayList.get(i2);
                    i2++;
                    this.lud.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long ea() {
        long jYcx = (long) (lud.ycx(true) * this.dj.jc());
        if (jYcx <= 0) {
            return 100L;
        }
        return jYcx;
    }

    public String fby() {
        return this.dj.dj();
    }

    public boolean jc() {
        return this.xkz && this.jw.get() >= this.dj.fby();
    }

    public boolean jw() {
        return !this.lud.isEmpty();
    }

    public final long lud() {
        long jYcx = (long) (lud.ycx(false) * this.dj.ycx());
        if (jYcx <= 0 || jYcx > 600000) {
            jYcx = 15000;
        }
        if (this.ycx.get() < 2) {
            return jYcx;
        }
        long jMin = (long) Math.min(600000.0d, Math.pow(2.0d, this.ycx.get()) * jYcx);
        this.ycx.get();
        return jMin;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x002c A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r10
      0x002c: PHI (r10v3 android.database.Cursor) = (r10v2 android.database.Cursor), (r10v6 android.database.Cursor) binds: [B:20:0x003e, B:10:0x002a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final int sya(sya syaVar) {
        Cursor cursorQuery;
        try {
            cursorQuery = syaVar.getReadableDatabase().query(this.dj.dj(), new String[]{"count(*)"}, null, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i2 = cursorQuery.getInt(0);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                        }
                        return i2;
                    }
                } catch (Throwable unused2) {
                    try {
                        com.bytedance.ycx.ycx.ycx.ycx ycxVar = this.jc;
                        if (ycxVar != null) {
                            ycxVar.ycx(10007);
                        }
                    } finally {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception unused3) {
                            }
                        }
                    }
                }
            }
            if (cursorQuery != null) {
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        return 0;
    }

    public String ul() {
        return this.dj.sya();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ycx(sya syaVar, int i2) {
        Cursor cursor;
        String str;
        String[] strArr;
        ArrayList arrayList;
        this.jw.set(0);
        try {
            try {
                SQLiteDatabase readableDatabase = syaVar.getReadableDatabase();
                int iLt = lt();
                if (this.lud.isEmpty()) {
                    str = null;
                    strArr = null;
                } else {
                    StringBuilder sb = new StringBuilder("data_id NOT IN (");
                    ArrayList arrayList2 = new ArrayList();
                    synchronized (this.lud) {
                        try {
                            for (String str2 : this.lud) {
                                if (!arrayList2.isEmpty()) {
                                    sb.append(",");
                                }
                                sb.append("?");
                                arrayList2.add(str2);
                                if (arrayList2.size() >= iLt) {
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    sb.append(")");
                    String string = sb.toString();
                    String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
                    Arrays.toString(strArr2);
                    str = string;
                    strArr = strArr2;
                }
                Cursor cursorQuery = readableDatabase.query(this.dj.dj(), null, str, strArr, null, null, "priority DESC, create_time DESC", String.valueOf(iLt * i2 * 2));
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToFirst()) {
                            toString();
                            cursorQuery.close();
                            return;
                        }
                        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("data");
                        int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("data_id");
                        int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
                        int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("upload_retry_count");
                        ArrayList arrayList3 = new ArrayList();
                        int i3 = 0;
                        while (true) {
                            try {
                                String string2 = cursorQuery.getString(columnIndexOrThrow2);
                                synchronized (this.lud) {
                                    try {
                                        if (!this.lud.contains(string2)) {
                                            this.lud.add(string2);
                                            byte[] blob = cursorQuery.getBlob(columnIndexOrThrow);
                                            com.bytedance.ycx.sya.ycx ycxVarDj = this.sya.sya().dj();
                                            if (ycxVarDj != null) {
                                                blob = ycxVarDj.zb(blob);
                                                com.bytedance.ycx.ycx.ycx.ycx ycxVar = this.jc;
                                                if (ycxVar != null) {
                                                    ycxVar.ycx(blob != null ? 7 : 8);
                                                }
                                            }
                                            com.bytedance.ycx.ycx ycxVarYcx = this.dj.ycx(string2, blob, cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4));
                                            if (ycxVarYcx == null) {
                                                synchronized (this.lud) {
                                                    this.lud.remove(string2);
                                                }
                                            } else {
                                                arrayList3.add(ycxVarYcx);
                                                if (arrayList3.size() >= iLt) {
                                                    ycx(arrayList3, syaVar, true, null);
                                                    i3++;
                                                    arrayList = new ArrayList();
                                                    if (i3 >= i2) {
                                                        break;
                                                    } else {
                                                        arrayList3 = arrayList;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } catch (Exception unused) {
                                com.bytedance.ycx.ycx.ycx.ycx ycxVar2 = this.jc;
                                if (ycxVar2 != null) {
                                    ycxVar2.ycx(11);
                                }
                            }
                            if (!cursorQuery.moveToNext()) {
                                arrayList = arrayList3;
                                break;
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            ycx(arrayList, syaVar, false, null);
                        }
                    } catch (Throwable unused2) {
                        cursor = cursorQuery;
                        try {
                            com.bytedance.ycx.ycx.ycx.ycx ycxVar3 = this.jc;
                            if (ycxVar3 != null) {
                                ycxVar3.ycx(10005);
                            }
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th3;
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable unused4) {
                cursor = null;
            }
        } catch (Exception unused5) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zb(sya syaVar) {
        ArrayList arrayList = new ArrayList(this.zb.size());
        synchronized (this.zb) {
            try {
                int size = this.zb.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(this.zb.get(i2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.lud) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    com.bytedance.ycx.ycx ycxVar = (com.bytedance.ycx.ycx) it.next();
                    if (this.lud.contains(ycxVar.lt())) {
                        ycxVar.toString();
                        it.remove();
                    } else {
                        this.lud.add(ycxVar.lt());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        arrayList.size();
        if (arrayList.isEmpty()) {
            return;
        }
        ycx(arrayList, syaVar, false, new com.bytedance.ycx.sya.zb<T>() { // from class: com.bytedance.ycx.ycx.ul.1
            @Override // com.bytedance.ycx.sya.zb
            public void ycx(ArrayList<T> arrayList2, boolean z) {
                com.bytedance.ycx.zb unused = ul.this.dj;
                arrayList2.size();
                if (z) {
                    synchronized (ul.this.zb) {
                        ul.this.zb.removeAll(arrayList2);
                    }
                }
            }
        });
    }

    public com.bytedance.ycx.ycx.ycx.ycx dj() {
        return this.jc;
    }

    public void lud(sya syaVar) {
        ArrayList<String> arrayList;
        synchronized (this.fby) {
            arrayList = new ArrayList<>(this.fby);
            this.fby.clear();
        }
        ycx(syaVar, arrayList);
        synchronized (this.lud) {
            try {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    String str = arrayList.get(i2);
                    i2++;
                    this.lud.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int sya() {
        return this.zb.size();
    }

    public int zb() {
        int iYcx = (int) (lud.ycx(true) * this.dj.jw());
        if (iYcx <= 0) {
            return 1;
        }
        return iYcx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(ArrayList<T> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        synchronized (this.fby) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    this.fby.add(arrayList.get(i2).lt());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.sya.zb(this);
    }

    public final int lt() {
        int iYcx = (int) (lud.ycx(true) * this.dj.zb());
        if (iYcx <= 0) {
            return 100;
        }
        return iYcx;
    }

    public com.bytedance.ycx.zb<T> ycx() {
        return this.dj;
    }

    public void ycx(sya syaVar) {
        com.bytedance.ycx.ycx.ycx.ycx ycxVar;
        long jLud = this.dj.lud();
        if (jLud <= 0) {
            return;
        }
        try {
            int iDelete = syaVar.getWritableDatabase().delete(this.dj.dj(), "create_time < ?", new String[]{String.valueOf(System.currentTimeMillis() - jLud)});
            if (iDelete <= 0 || (ycxVar = this.jc) == null) {
                return;
            }
            ycxVar.ycx(4, iDelete);
        } catch (Throwable unused) {
            com.bytedance.ycx.ycx.ycx.ycx ycxVar2 = this.jc;
            if (ycxVar2 != null) {
                ycxVar2.ycx(10003);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ea A[Catch: Exception -> 0x0103, PHI: r0
      0x00ea: PHI (r0v6 android.database.sqlite.SQLiteDatabase) = (r0v5 android.database.sqlite.SQLiteDatabase), (r0v7 android.database.sqlite.SQLiteDatabase) binds: [B:54:0x00e8, B:62:0x0100] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {Exception -> 0x0103, blocks: (B:53:0x00e4, B:55:0x00ea, B:61:0x00fc), top: B:97:0x0014 }] */
    public boolean ycx(com.bytedance.ycx.sya.lud ludVar, sya syaVar) {
        ArrayList arrayList;
        synchronized (this.zb) {
            arrayList = new ArrayList(this.zb);
        }
        boolean z = false;
        if (arrayList.isEmpty()) {
            return false;
        }
        SQLiteDatabase writableDatabase = null;
        try {
            try {
                try {
                    try {
                        writableDatabase = syaVar.getWritableDatabase();
                        writableDatabase.beginTransaction();
                        if (this.ea == null) {
                            this.ea = writableDatabase.compileStatement("INSERT OR REPLACE INTO " + this.dj.dj() + "(data_id,data,priority,upload_retry_count,create_time) VALUES (?,?,?,?,?)");
                        }
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            try {
                                com.bytedance.ycx.ycx ycxVar = (com.bytedance.ycx.ycx) arrayList.get(i2);
                                byte[] bArrDj = ycxVar.dj();
                                if (bArrDj != null && bArrDj.length != 0) {
                                    com.bytedance.ycx.sya.ycx ycxVarDj = ludVar.dj();
                                    if (ycxVarDj != null) {
                                        byte[] bArrYcx = ycxVarDj.ycx(bArrDj);
                                        com.bytedance.ycx.ycx.ycx.ycx ycxVar2 = this.jc;
                                        if (bArrYcx != null) {
                                            if (ycxVar2 != null) {
                                                ycxVar2.ycx(5);
                                            }
                                            bArrDj = bArrYcx;
                                        } else if (ycxVar2 != null) {
                                            ycxVar2.ycx(6);
                                        }
                                    }
                                    this.ea.clearBindings();
                                    this.ea.bindString(1, ycxVar.lt());
                                    this.ea.bindBlob(2, bArrDj);
                                    this.ea.bindLong(3, ycxVar.zb());
                                    this.ea.bindLong(4, ycxVar.lud());
                                    this.ea.bindLong(5, ycxVar.ycx());
                                    this.ea.executeInsert();
                                } else {
                                    ycxVar.toString();
                                    com.bytedance.ycx.ycx.ycx.ycx ycxVar3 = this.jc;
                                    if (ycxVar3 != null) {
                                        ycxVar3.ycx(9);
                                    }
                                }
                            } catch (Exception unused) {
                                com.bytedance.ycx.ycx.ycx.ycx ycxVar4 = this.jc;
                                if (ycxVar4 != null) {
                                    ycxVar4.ycx(12);
                                }
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        arrayList.size();
                        try {
                            if (writableDatabase.inTransaction()) {
                                writableDatabase.endTransaction();
                            }
                        } catch (Exception unused2) {
                        }
                        z = true;
                    } catch (SQLiteFullException unused3) {
                        arrayList.size();
                        com.bytedance.ycx.ycx.ycx.ycx ycxVar5 = this.jc;
                        if (ycxVar5 != null) {
                            ycxVar5.ycx(10006);
                        }
                        if (writableDatabase != null && writableDatabase.inTransaction()) {
                            writableDatabase.endTransaction();
                        }
                    }
                } catch (Throwable unused4) {
                    com.bytedance.ycx.ycx.ycx.ycx ycxVar6 = this.jc;
                    if (ycxVar6 != null) {
                        ycxVar6.ycx(10004);
                    }
                    if (writableDatabase != null && writableDatabase.inTransaction()) {
                        writableDatabase.endTransaction();
                    }
                }
            } catch (Throwable th) {
                if (writableDatabase != null) {
                    try {
                        if (writableDatabase.inTransaction()) {
                            writableDatabase.endTransaction();
                        }
                    } catch (Exception unused5) {
                    }
                }
                throw th;
            }
        } catch (Exception unused6) {
        }
        if (z) {
            this.ry = SystemClock.elapsedRealtime();
            this.jw.addAndGet(arrayList.size());
            synchronized (this.zb) {
                this.zb.removeAll(arrayList);
                arrayList.size();
            }
            lt(syaVar);
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void ycx(ArrayList<T> arrayList, sya syaVar, final boolean z, final com.bytedance.ycx.sya.zb<T> zbVar) {
        arrayList.size();
        toString();
        this.ok = SystemClock.elapsedRealtime();
        this.dj.ycx(arrayList, new com.bytedance.ycx.sya.zb<T>() { // from class: com.bytedance.ycx.ycx.ul.2
            @Override // com.bytedance.ycx.sya.zb
            public void ycx(ArrayList<T> arrayList2, boolean z2) {
                ul.this.xkz = z2;
                int size = arrayList2.size();
                com.bytedance.ycx.zb unused = ul.this.dj;
                boolean z3 = z || ul.this.ry > ul.this.ok;
                ul ulVar = ul.this;
                if (z2) {
                    boolean z4 = ulVar.ycx.get() > 0;
                    ul.this.ycx.set(0);
                    ul.this.ycx(arrayList2);
                    ul.this.sya.ycx(ul.this, z3, true, z4);
                } else {
                    ulVar.ycx.getAndAdd(1);
                    ul.this.zb(arrayList2);
                    ul.this.sya.ycx(ul.this, z3, false, false);
                }
                com.bytedance.ycx.sya.zb zbVar2 = zbVar;
                if (zbVar2 != null) {
                    zbVar2.ycx(arrayList2, z2);
                }
                if (!z2 || ul.this.jc == null) {
                    return;
                }
                ul.this.jc.ycx(2, size);
            }
        });
    }

    private void ycx(sya syaVar, ArrayList<String> arrayList, boolean z) {
        SQLiteDatabase writableDatabase;
        boolean z2 = false;
        try {
            try {
                writableDatabase = syaVar.getWritableDatabase();
                try {
                    writableDatabase.beginTransaction();
                    HashSet hashSet = new HashSet();
                    StringBuilder sb = new StringBuilder("(");
                    String[] strArr = new String[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        strArr[i2] = arrayList.get(i2);
                        if (i2 > 0) {
                            sb.append(",");
                        }
                        sb.append("?");
                    }
                    sb.append(")");
                    if (writableDatabase.delete(this.dj.dj(), "data_id in ".concat(String.valueOf(sb)), strArr) == 0) {
                        hashSet.addAll(arrayList);
                    } else {
                        z2 = true;
                    }
                    writableDatabase.setTransactionSuccessful();
                    arrayList.size();
                    hashSet.size();
                    hashSet.size();
                    if (z && !hashSet.isEmpty()) {
                        synchronized (this.lt) {
                            this.lt.addAll(hashSet);
                        }
                    }
                    if (writableDatabase.inTransaction()) {
                        writableDatabase.endTransaction();
                    }
                } catch (Throwable unused) {
                    if (z && !z2) {
                        try {
                            synchronized (this.lt) {
                                this.lt.addAll(arrayList);
                            }
                        } catch (Throwable th) {
                            if (writableDatabase != null) {
                                try {
                                    if (writableDatabase.inTransaction()) {
                                        writableDatabase.endTransaction();
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                    com.bytedance.ycx.ycx.ycx.ycx ycxVar = this.jc;
                    if (ycxVar != null) {
                        ycxVar.ycx(10001);
                    }
                    if (writableDatabase == null || !writableDatabase.inTransaction()) {
                        return;
                    }
                    writableDatabase.endTransaction();
                }
            } catch (Throwable unused3) {
                writableDatabase = null;
            }
        } catch (Exception unused4) {
        }
    }

    private void ycx(sya syaVar, ArrayList<String> arrayList) {
        try {
            SQLiteDatabase writableDatabase = syaVar.getWritableDatabase();
            StringBuilder sb = new StringBuilder("(");
            String[] strArr = new String[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                strArr[i2] = arrayList.get(i2);
                if (i2 > 0) {
                    sb.append(",");
                }
                sb.append("?");
            }
            sb.append(")");
            writableDatabase.execSQL("UPDATE " + this.dj.dj() + " SET upload_retry_count = upload_retry_count+1 WHERE data_id IN " + ((Object) sb), strArr);
            arrayList.size();
        } catch (Throwable unused) {
            com.bytedance.ycx.ycx.ycx.ycx ycxVar = this.jc;
            if (ycxVar != null) {
                ycxVar.ycx(10000);
            }
        }
    }

    public int ycx(T t) {
        int size;
        synchronized (this.zb) {
            this.zb.add(t);
            size = this.zb.size();
        }
        if (t.zb() == 1) {
            return 6;
        }
        return size > zb() ? 2 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(ArrayList<T> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        synchronized (this.ul) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    this.ul.add(arrayList.get(i2).lt());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.sya.ycx(this);
    }
}
