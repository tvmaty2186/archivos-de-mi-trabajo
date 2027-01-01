package defpackage;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class in6 {
    public long a;
    public final SparseLongArray b = new SparseLongArray();
    public final SparseBooleanArray c = new SparseBooleanArray();
    public final ArrayList d = new ArrayList();
    public int e = -1;
    public int f = -1;

    /* JADX WARN: Code duplicated, block: B:100:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0141  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0146  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x0160  */
    /* JADX WARN: Code duplicated, block: B:94:0x0193  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a5  */
    public final ee6 a(MotionEvent motionEvent, AndroidComposeView androidComposeView) {
        long j;
        int i2;
        int i3;
        long jValueAt;
        long j2;
        long j3;
        long jA;
        long jR;
        int toolType;
        int i4;
        int historySize;
        int i5;
        char c;
        char c2;
        long jC;
        float historicalX;
        int i6;
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.b;
        SparseBooleanArray sparseBooleanArray = this.c;
        int i7 = 3;
        if (actionMasked == 3) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.e || source != this.f) {
                this.e = toolType2;
                this.f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            j = 1;
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j4 = this.a;
                this.a = j4 + 1;
                sparseLongArray.put(pointerId, j4);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 != 9) {
            j = 1;
        } else {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j5 = this.a;
                j = 1;
                this.a = j5 + 1;
                sparseLongArray.put(pointerId2, j5);
            } else {
                j = 1;
            }
        }
        boolean z = actionMasked == 10 || actionMasked == 7 || actionMasked == 9;
        boolean z2 = actionMasked == 8;
        if (z) {
            i2 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i2 = 1;
        }
        int actionIndex2 = actionMasked != i2 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.d;
        arrayList.clear();
        long j6 = j;
        int pointerCount = motionEvent.getPointerCount();
        int i8 = 0;
        while (i8 < pointerCount) {
            boolean z3 = (z || i8 == actionIndex2 || (z2 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i8);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j7 = this.a;
                this.a = j7 + j6;
                sparseLongArray.put(pointerId3, j7);
                jValueAt = j7;
            }
            long jC2 = lu0.c(motionEvent.getX(i8), motionEvent.getY(i8));
            if (i8 == 0) {
                jA = lu0.c(motionEvent.getRawX(), motionEvent.getRawY());
                jR = androidComposeView.r(jA);
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jA = jn6.a.a(motionEvent, i8);
                    jR = androidComposeView.r(jA);
                } else {
                    j2 = jC2;
                    j3 = androidComposeView.j(jC2);
                }
                toolType = motionEvent.getToolType(i8);
                if (toolType == 0) {
                    i4 = 0;
                } else if (toolType != 1) {
                    i6 = 2;
                    if (toolType != 2) {
                        if (toolType != i7) {
                            i6 = 4;
                            if (toolType != 4) {
                                i4 = 0;
                            }
                        }
                        i4 = i6;
                    } else {
                        i4 = i7;
                    }
                } else {
                    i4 = 1;
                }
                ArrayList arrayList2 = new ArrayList();
                historySize = motionEvent.getHistorySize();
                i5 = 0;
                while (i5 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i8, i5);
                    float historicalY = motionEvent.getHistoricalY(i8, i5);
                    if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                        arrayList2.add(new zi4(motionEvent.getHistoricalEventTime(i5), lu0.c(historicalX, historicalY)));
                    }
                    i5++;
                    i8 = i8;
                }
                int i9 = i8;
                if (motionEvent.getActionMasked() == 8) {
                    c2 = '\n';
                    c = '\t';
                    jC = lu0.c(motionEvent.getAxisValue(10), -motionEvent.getAxisValue(9));
                } else {
                    c = '\t';
                    c2 = '\n';
                    jC = vc7.b;
                }
                arrayList.add(new f28(jValueAt, motionEvent.getEventTime(), j3, j2, z3, i4, sparseBooleanArray.get(motionEvent.getPointerId(i9), false), arrayList2, jC));
                i8 = i9 + 1;
                z2 = z2;
                i7 = 3;
                z = z;
            }
            j3 = jA;
            j2 = jR;
            toolType = motionEvent.getToolType(i8);
            if (toolType == 0) {
                i4 = 0;
            } else if (toolType != 1) {
                i6 = 2;
                if (toolType != 2) {
                    if (toolType != i7) {
                        i6 = 4;
                        if (toolType != 4) {
                            i4 = 0;
                        }
                    }
                    i4 = i6;
                } else {
                    i4 = i7;
                }
            } else {
                i4 = 1;
            }
            ArrayList arrayList3 = new ArrayList();
            historySize = motionEvent.getHistorySize();
            i5 = 0;
            while (i5 < historySize) {
                historicalX = motionEvent.getHistoricalX(i8, i5);
                float historicalY2 = motionEvent.getHistoricalY(i8, i5);
                if (Float.isInfinite(historicalX)) {
                }
                i5++;
                i8 = i8;
            }
            int i10 = i8;
            if (motionEvent.getActionMasked() == 8) {
                c2 = '\n';
                c = '\t';
                jC = lu0.c(motionEvent.getAxisValue(10), -motionEvent.getAxisValue(9));
            } else {
                c = '\t';
                c2 = '\n';
                jC = vc7.b;
            }
            arrayList.add(new f28(jValueAt, motionEvent.getEventTime(), j3, j2, z3, i4, sparseBooleanArray.get(motionEvent.getPointerId(i10), false), arrayList3, jC));
            i8 = i10 + 1;
            z2 = z2;
            i7 = 3;
            z = z;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i3 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i3 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i11 = i3;
                while (true) {
                    if (i11 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i11) == iKeyAt) {
                        break;
                    }
                    i11++;
                }
            }
        }
        motionEvent.getEventTime();
        return new ee6(arrayList, motionEvent);
    }
}
