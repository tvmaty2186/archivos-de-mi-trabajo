package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.a;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.PointerEventHelper$EVENT;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mh5 {
    public static final int[] j = {0, 0};
    public int a;
    public int b;
    public int c;
    public int d;
    public HashMap e;
    public HashMap f;
    public final HashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashSet f3637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3638i;

    public mh5(ViewGroup viewGroup) {
        this.f3637h = new HashSet();
        this.a = -1;
        this.b = -1;
        this.c = 0;
        this.d = 0;
        this.f3638i = viewGroup;
        this.g = new HashMap();
    }

    public static void a(String str, mh5 mh5Var, MotionEvent motionEvent, ArrayList arrayList, EventDispatcher eventDispatcher) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            eventDispatcher.d(u18.m(str, ((cga) obj).a, mh5Var, motionEvent));
        }
    }

    public static ArrayList b(List list, PointerEventHelper$EVENT pointerEventHelper$EVENT, PointerEventHelper$EVENT pointerEventHelper$EVENT2, boolean z) {
        ArrayList arrayList = new ArrayList(list);
        if (!z) {
            boolean z2 = false;
            for (int size = list.size() - 1; size >= 0; size--) {
                View view = ((cga) list.get(size)).b;
                if (!z2 && !f94.z(view, pointerEventHelper$EVENT2) && !f94.z(view, pointerEventHelper$EVENT)) {
                    arrayList.remove(size);
                } else if (!z2 && f94.z(view, pointerEventHelper$EVENT2)) {
                    z2 = true;
                }
            }
        }
        return arrayList;
    }

    public static boolean e(List list, PointerEventHelper$EVENT pointerEventHelper$EVENT, PointerEventHelper$EVENT pointerEventHelper$EVENT2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cga cgaVar = (cga) it.next();
            if (f94.z(cgaVar.b, pointerEventHelper$EVENT) || f94.z(cgaVar.b, pointerEventHelper$EVENT2)) {
                return true;
            }
        }
        return false;
    }

    public void c(int i2, mh5 mh5Var, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int i3 = mh5Var.b;
        HashMap map = mh5Var.f;
        List arrayList = i2 != -1 ? (List) map.get(Integer.valueOf(i3)) : new ArrayList();
        HashMap map2 = this.e;
        List arrayList2 = (map2 == null || !map2.containsKey(Integer.valueOf(i3))) ? new ArrayList() : (List) this.e.get(Integer.valueOf(i3));
        int i4 = 0;
        boolean z = false;
        boolean z2 = false;
        while (i4 < Math.min(arrayList.size(), arrayList2.size()) && ((cga) arrayList.get((arrayList.size() - 1) - i4)).equals(arrayList2.get((arrayList2.size() - 1) - i4))) {
            View view = ((cga) arrayList.get((arrayList.size() - 1) - i4)).b;
            if (!z && f94.z(view, PointerEventHelper$EVENT.ENTER_CAPTURE)) {
                z = true;
            }
            if (!z2 && f94.z(view, PointerEventHelper$EVENT.LEAVE_CAPTURE)) {
                z2 = true;
            }
            i4++;
        }
        if (i4 < Math.max(arrayList.size(), arrayList2.size())) {
            this.c = (this.c + 1) % Integer.MAX_VALUE;
            if (arrayList2.size() > 0) {
                int i5 = ((cga) arrayList2.get(0)).a;
                if (e(arrayList2, PointerEventHelper$EVENT.OUT, PointerEventHelper$EVENT.OUT_CAPTURE)) {
                    eventDispatcher.d(u18.m("topPointerOut", i5, mh5Var, motionEvent));
                }
                ArrayList arrayListB = b(arrayList2.subList(0, arrayList2.size() - i4), PointerEventHelper$EVENT.LEAVE, PointerEventHelper$EVENT.LEAVE_CAPTURE, z2);
                if (arrayListB.size() > 0) {
                    a("topPointerLeave", mh5Var, motionEvent, arrayListB, eventDispatcher);
                }
            }
            if (e(arrayList, PointerEventHelper$EVENT.OVER, PointerEventHelper$EVENT.OVER_CAPTURE)) {
                eventDispatcher.d(u18.m("topPointerOver", i2, mh5Var, motionEvent));
            }
            ArrayList arrayListB2 = b(arrayList.subList(0, arrayList.size() - i4), PointerEventHelper$EVENT.ENTER, PointerEventHelper$EVENT.ENTER_CAPTURE, z);
            if (arrayListB2.size() > 0) {
                Collections.reverse(arrayListB2);
                a("topPointerEnter", mh5Var, motionEvent, arrayListB2, eventDispatcher);
            }
        }
        HashMap map3 = new HashMap(map);
        if (i2 == -1) {
            map3.remove(Integer.valueOf(i3));
        }
        this.e = map3;
    }

    public void d(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z) {
        int[] iArr;
        int i2;
        int i3;
        View view;
        ArrayList arrayList;
        int i4;
        float[] fArr;
        char c;
        int i5;
        int i6;
        ViewGroup viewGroup = (ViewGroup) this.f3638i;
        if (this.a != -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 10 || motionEvent.getButtonState() == 0) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            HashSet hashSet = this.f3637h;
            int i7 = 0;
            if (actionMasked == 0) {
                this.b = motionEvent.getPointerId(0);
            } else if (actionMasked == 7) {
                hashSet.add(Integer.valueOf(pointerId));
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            int i8 = 0;
            while (true) {
                int pointerCount = motionEvent.getPointerCount();
                iArr = j;
                i2 = i7;
                if (i8 >= pointerCount) {
                    break;
                }
                float x = motionEvent.getX(i8);
                float y = motionEvent.getY(i8);
                float[] fArr2 = new float[2];
                fArr2[i2] = x;
                fArr2[1] = y;
                float f = fArr2[i2];
                float f2 = fArr2[1];
                float[] fArr3 = a.a;
                viewGroup.getClass();
                UiThreadUtil.assertOnUiThread();
                HashSet hashSet2 = hashSet;
                float[] fArr4 = new float[2];
                fArr4[i2] = f;
                fArr4[1] = f2;
                ArrayList arrayList2 = new ArrayList();
                View viewC = a.c(fArr4, viewGroup, arrayList2);
                if (viewC != null) {
                    i6 = pointerId;
                    View view2 = viewC;
                    int i9 = i2;
                    while (view2 != null && view2.getId() <= 0) {
                        Object parent = view2.getParent();
                        view2 = parent instanceof View ? (View) parent : null;
                        i9++;
                    }
                    if (i9 > 0 && i9 <= arrayList2.size()) {
                        arrayList2.subList(i9, arrayList2.size());
                    }
                    if (view2 != null) {
                        i5 = actionMasked;
                        int iD = view2 instanceof jh8 ? ((jh8) view2).d(fArr4[i2], fArr4[1]) : view2.getId();
                        if (iD != view2.getId()) {
                            arrayList2.add(i2, new cga(iD, null));
                        }
                    } else {
                        i5 = actionMasked;
                    }
                } else {
                    i5 = actionMasked;
                    i6 = pointerId;
                }
                int pointerId2 = motionEvent.getPointerId(i8);
                map.put(Integer.valueOf(pointerId2), fArr4);
                map2.put(Integer.valueOf(pointerId2), arrayList2);
                map3.put(Integer.valueOf(pointerId2), fArr2);
                Integer numValueOf = Integer.valueOf(pointerId2);
                viewGroup.getLocationOnScreen(iArr);
                map4.put(numValueOf, new float[]{fArr2[0] + iArr[0], fArr2[1] + iArr[1]});
                i8++;
                i7 = 0;
                pointerId = i6;
                hashSet = hashSet2;
                actionMasked = i5;
            }
            int i10 = actionMasked;
            HashSet hashSet3 = hashSet;
            int i11 = pointerId;
            mh5 mh5Var = new mh5(this.b, pointerId, this.d, jr0.y(viewGroup), map, map2, map3, map4, hashSet3);
            int i12 = (z && i10 == 10) ? 1 : i2;
            if (i12 != 0) {
                HashMap map5 = this.e;
                List list = map5 != null ? (List) map5.get(Integer.valueOf(i11)) : null;
                if (list == null || list.isEmpty()) {
                    return;
                }
                cga cgaVar = (cga) v10.c(1, list);
                i3 = cgaVar.a;
                view = cgaVar.b;
                map2.put(Integer.valueOf(i11), new ArrayList());
            } else {
                List list2 = (List) map2.get(Integer.valueOf(i11));
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                cga cgaVar2 = (cga) list2.get(0);
                i3 = cgaVar2.a;
                view = cgaVar2.b;
            }
            c(i3, mh5Var, motionEvent, eventDispatcher);
            HashMap map6 = this.g;
            switch (i10) {
                case 0:
                case 5:
                    List list3 = (List) map2.get(Integer.valueOf(i11));
                    this.c = (this.c + 1) % Integer.MAX_VALUE;
                    if (!hashSet3.contains(Integer.valueOf(i11))) {
                        if (e(list3, PointerEventHelper$EVENT.OVER, PointerEventHelper$EVENT.OVER_CAPTURE)) {
                            eventDispatcher.d(u18.m("topPointerOver", i3, mh5Var, motionEvent));
                        }
                        ArrayList arrayListB = b(list3, PointerEventHelper$EVENT.ENTER, PointerEventHelper$EVENT.ENTER_CAPTURE, false);
                        Collections.reverse(arrayListB);
                        a("topPointerEnter", mh5Var, motionEvent, arrayListB, eventDispatcher);
                    }
                    if (e(list3, PointerEventHelper$EVENT.CLICK, PointerEventHelper$EVENT.CLICK_CAPTURE)) {
                        map6.put(Integer.valueOf(i11), new ArrayList(list3));
                    }
                    if (e(list3, PointerEventHelper$EVENT.DOWN, PointerEventHelper$EVENT.DOWN_CAPTURE)) {
                        eventDispatcher.d(u18.m("topPointerDown", i3, mh5Var, motionEvent));
                    }
                    break;
                case 1:
                case 6:
                    this.c = (this.c + 1) % Integer.MAX_VALUE;
                    List<cga> list4 = (List) map2.get(Integer.valueOf(i11));
                    if (e(list4, PointerEventHelper$EVENT.UP, PointerEventHelper$EVENT.UP_CAPTURE)) {
                        eventDispatcher.d(u18.m("topPointerUp", i3, mh5Var, motionEvent));
                    }
                    if (!hashSet3.contains(Integer.valueOf(i11))) {
                        if (e(list4, PointerEventHelper$EVENT.OUT, PointerEventHelper$EVENT.OUT_CAPTURE)) {
                            eventDispatcher.d(u18.m("topPointerOut", i3, mh5Var, motionEvent));
                        }
                        a("topPointerLeave", mh5Var, motionEvent, b(list4, PointerEventHelper$EVENT.LEAVE, PointerEventHelper$EVENT.LEAVE_CAPTURE, false), eventDispatcher);
                    }
                    List list5 = (List) map6.remove(Integer.valueOf(i11));
                    if (list5 != null && e(list4, PointerEventHelper$EVENT.CLICK, PointerEventHelper$EVENT.CLICK_CAPTURE)) {
                        if (list5.isEmpty() || list4.isEmpty()) {
                            arrayList = new ArrayList();
                        } else {
                            HashSet hashSet4 = new HashSet(list5);
                            ArrayList arrayList3 = new ArrayList();
                            for (cga cgaVar3 : list4) {
                                if (hashSet4.contains(cgaVar3)) {
                                    arrayList3.add(cgaVar3);
                                }
                            }
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            eventDispatcher.d(u18.m("topClick", ((cga) arrayList.get(0)).a, mh5Var, motionEvent));
                        }
                    }
                    if (motionEvent.getActionMasked() == 1) {
                        this.b = -1;
                    }
                    hashSet3.remove(Integer.valueOf(i11));
                    break;
                case 2:
                    g(i3, mh5Var, motionEvent, eventDispatcher);
                    break;
                case 3:
                    yzb.e(this.a == -1, "Expected to not have already sent a cancel for this gesture");
                    List list6 = (List) map2.get(Integer.valueOf(i11));
                    if (list6.isEmpty() || view == null) {
                        i4 = -1;
                    } else {
                        if (e(list6, PointerEventHelper$EVENT.CANCEL, PointerEventHelper$EVENT.CANCEL_CAPTURE)) {
                            int i13 = ((cga) list6.get(0)).a;
                            Rect rect = new Rect(0, 0, 1, 1);
                            viewGroup.offsetDescendantRectToMyCoords(view, rect);
                            int[] iArr2 = {rect.top, rect.left};
                            float f3 = iArr2[0];
                            float f4 = iArr2[1];
                            HashMap map7 = new HashMap(map);
                            HashMap map8 = new HashMap(map3);
                            HashMap map9 = new HashMap(map4);
                            float[] fArr5 = {f3, f4};
                            Iterator it = map7.entrySet().iterator();
                            while (it.hasNext()) {
                                ((Map.Entry) it.next()).setValue(fArr5);
                            }
                            float[] fArr6 = {0.0f, 0.0f};
                            Iterator it2 = map8.entrySet().iterator();
                            while (it2.hasNext()) {
                                ((Map.Entry) it2.next()).setValue(fArr6);
                            }
                            viewGroup.getLocationOnScreen(iArr);
                            float[] fArr7 = {fArr5[0] + iArr[0], fArr5[1] + iArr[1]};
                            Iterator it3 = map9.entrySet().iterator();
                            while (it3.hasNext()) {
                                ((Map.Entry) it3.next()).setValue(fArr7);
                            }
                            mh5 mh5Var2 = new mh5(mh5Var.a, mh5Var.b, mh5Var.c, mh5Var.d, map7, new HashMap(map2), map8, map9, new HashSet(mh5Var.f3637h));
                            yzb.f(eventDispatcher);
                            eventDispatcher.d(u18.m("topPointerCancel", i13, mh5Var2, motionEvent));
                        }
                        this.c = (this.c + 1) % Integer.MAX_VALUE;
                        i4 = -1;
                        this.b = -1;
                    }
                    c(i4, mh5Var, motionEvent, eventDispatcher);
                    break;
                case 4:
                case 8:
                default:
                    xi3.o("ReactNative", "Motion Event was ignored. Action=" + i10 + " Target=" + i3);
                    return;
                case 7:
                    float[] fArr8 = (float[]) map3.get(Integer.valueOf(i11));
                    HashMap map10 = this.f;
                    if (map10 == null || !map10.containsKey(Integer.valueOf(i11))) {
                        c = 0;
                        fArr = new float[]{0.0f, 0.0f};
                    } else {
                        fArr = (float[]) this.f.get(Integer.valueOf(i11));
                        c = 0;
                    }
                    if (Math.abs(fArr[c] - fArr8[c]) <= 0.1f && Math.abs(fArr[1] - fArr8[1]) <= 0.1f) {
                        return;
                    } else {
                        g(i3, mh5Var, motionEvent, eventDispatcher);
                    }
                    break;
                case 9:
                    return;
                case 10:
                    if (i12 != 0) {
                        g(i3, mh5Var, motionEvent, eventDispatcher);
                    }
                    break;
            }
            this.f = new HashMap(mh5Var.g);
            this.d = motionEvent.getButtonState();
            hashSet3.retainAll(this.f.keySet());
        }
    }

    public void f(ViewGroup viewGroup, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.a == -1) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            int[] iArr = new int[2];
            ((ViewGroup) this.f3638i).getLocationOnScreen(iArr);
            motionEventObtain.setLocation(motionEvent.getRawX() - iArr[0], motionEvent.getRawY() - iArr[1]);
            motionEventObtain.setAction(3);
            d(motionEventObtain, eventDispatcher, false);
            this.a = viewGroup.getId();
        }
    }

    public void g(int i2, mh5 mh5Var, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (e((List) mh5Var.f.get(Integer.valueOf(mh5Var.b)), PointerEventHelper$EVENT.MOVE, PointerEventHelper$EVENT.MOVE_CAPTURE)) {
            short s = (short) (this.c & 65535);
            u18 u18Var = (u18) u18.n.e();
            if (u18Var == null) {
                u18Var = new u18();
            }
            yzb.f(motionEvent);
            int i3 = mh5Var.d;
            long eventTime = motionEvent.getEventTime();
            u18Var.b = i3;
            u18Var.c = i2;
            u18Var.d = eventTime;
            u18Var.a = true;
            u18Var.f4250i = "topPointerMove";
            u18Var.f4249h = MotionEvent.obtain(motionEvent);
            u18Var.j = s;
            u18Var.l = mh5Var;
            eventDispatcher.d(u18Var);
        }
    }

    public mh5(int i2, int i3, int i4, int i5, HashMap map, HashMap map2, HashMap map3, HashMap map4, HashSet hashSet) {
        hashSet.getClass();
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = map;
        this.f = map2;
        this.g = map3;
        this.f3638i = map4;
        this.f3637h = new HashSet(hashSet);
    }
}
