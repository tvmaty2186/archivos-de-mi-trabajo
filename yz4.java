package defpackage;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ViewManager;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yz4 implements MountItem {
    public final int a;
    public final int[] b;
    public final Object[] c;
    public final int d;
    public final int e;
    public final int f;

    public yz4(int i2, int[] iArr, Object[] objArr, int i3) {
        this.a = i2;
        this.b = iArr;
        this.c = objArr;
        this.d = i3;
        this.e = iArr.length;
        this.f = objArr.length;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:152:0x02de  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e6  */
    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        int i2;
        String str;
        char c;
        int i3;
        int i4;
        int i5;
        f3a f3aVarD;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        pq4 pq4Var;
        int i13;
        char c2;
        ao6Var.getClass();
        g3a g3aVarA = ao6Var.a(this.a);
        if (g3aVarA == null) {
            xi3.h("IntBufferBatchMountItem", "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.a));
            return;
        }
        if (g3aVarA.a) {
            xi3.h("IntBufferBatchMountItem", "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.a));
            return;
        }
        if (d12.c.enableFabricLogs()) {
            xi3.a(Integer.valueOf(this.a), "IntBufferBatchMountItem", "Executing IntBufferBatchMountItem on surface [%d]");
        }
        Trace.beginSection(rv.r0("IntBufferBatchMountItem::mountViews"));
        int i14 = this.d;
        if (i14 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i14);
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < this.e) {
            int[] iArr = this.b;
            int i17 = i15 + 1;
            int i18 = iArr[i15];
            int i19 = i18 & (-2);
            if ((i18 & 1) != 0) {
                int i20 = iArr[i17];
                i17 = i15 + 2;
                i2 = i20;
            } else {
                i2 = 1;
            }
            String[] strArr = {"numInstructions", String.valueOf(i2)};
            char c3 = '@';
            int i21 = 32;
            int i22 = 16;
            int i23 = 1;
            int i24 = 8;
            int i25 = 4;
            int i26 = 2;
            if (i19 == 2) {
                str = "CREATE";
            } else if (i19 == 4) {
                str = "DELETE";
            } else if (i19 == 8) {
                str = "INSERT";
            } else if (i19 == 16) {
                str = "REMOVE";
            } else if (i19 == 32) {
                str = "UPDATE_PROPS";
            } else if (i19 == 64) {
                str = "UPDATE_STATE";
            } else if (i19 == 128) {
                str = "UPDATE_LAYOUT";
            } else if (i19 == 256) {
                str = "UPDATE_EVENT_EMITTER";
            } else if (i19 != 512) {
                str = i19 != 1024 ? "UNKNOWN" : "UPDATE_OVERFLOW_INSET";
            } else {
                str = "UPDATE_PADDING";
            }
            String strConcat = "IntBufferBatchMountItem::mountInstructions::".concat(str);
            StringBuilder sb = new StringBuilder();
            String str2 = strArr[0];
            String str3 = strArr[1];
            sb.append(str2);
            sb.append('=');
            sb.append(str3);
            Trace.beginSection(rv.r0(strConcat + "|" + sb.toString()));
            int i27 = 0;
            i15 = i17;
            while (i27 < i2) {
                if (i19 != i26) {
                    if (i19 == i25) {
                        c = c3;
                        i19 = i19;
                        g3aVarA.c(this.b[i15]);
                        i15++;
                    } else if (i19 == i24) {
                        int i28 = i16;
                        i19 = i19;
                        c = '@';
                        int[] iArr2 = this.b;
                        int i29 = iArr2[i15];
                        int i30 = i15 + 2;
                        int i31 = iArr2[i15 + 1];
                        int i32 = i15 + 3;
                        int i33 = iArr2[i30];
                        UiThreadUtil.assertOnUiThread();
                        if (g3aVarA.a) {
                            i2 = i2;
                            i27 = i27;
                        } else {
                            f3a f3aVarE = g3aVarA.e(i31);
                            View view = f3aVarE.a;
                            if (!(view instanceof ViewGroup)) {
                                StringBuilder sbM = jl5.m(i31, i29, "Unable to add a view into a view that is not a ViewGroup. ParentTag: ", " - Tag: ", " - Index: ");
                                sbM.append(i33);
                                String string = sbM.toString();
                                xi3.f("g3a", string);
                                j2b.h(string);
                                return;
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            f3a f3aVarE2 = g3aVarA.e(i29);
                            View view2 = f3aVarE2.a;
                            if (view2 == null) {
                                throw new IllegalStateException("Unable to find view for viewState " + f3aVarE2 + " and tag " + i29);
                            }
                            ViewParent parent = view2.getParent();
                            if (parent != null) {
                                boolean z = parent instanceof ViewGroup;
                                int id = z ? ((ViewGroup) parent).getId() : -1;
                                StringBuilder sbM2 = jl5.m(i29, i31, "addViewAt: cannot insert view [", "] into parent [", "]: View already has a parent: [");
                                sbM2.append(id);
                                sbM2.append("]  Parent: ");
                                sbM2.append(parent.getClass().getSimpleName());
                                sbM2.append(" View: ");
                                sbM2.append(view2.getClass().getSimpleName());
                                ReactSoftExceptionLogger.logSoftException("g3a", new IllegalStateException(sbM2.toString()));
                                if (z) {
                                    ((ViewGroup) parent).removeView(view2);
                                }
                                g3aVarA.j.add(Integer.valueOf(i29));
                            }
                            try {
                                NativeModule nativeModule = f3aVarE.d;
                                if (nativeModule == null) {
                                    throw new IllegalStateException("Unable to find ViewManager for view: " + f3aVarE);
                                }
                                ((pq4) nativeModule).addView(viewGroup, view2, i33);
                            } catch (IllegalStateException e) {
                                e = e;
                                StringBuilder sbM3 = jl5.m(i29, i31, "addViewAt: failed to insert view [", "] into parent [", "] at index ");
                                sbM3.append(i33);
                                throw new IllegalStateException(sbM3.toString(), e);
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                                StringBuilder sbM4 = jl5.m(i29, i31, "addViewAt: failed to insert view [", "] into parent [", "] at index ");
                                sbM4.append(i33);
                                throw new IllegalStateException(sbM4.toString(), e);
                            }
                        }
                        i16 = i28;
                        i15 = i32;
                        i3 = 1;
                        i4 = 32;
                        i5 = 2;
                    } else if (i19 != i22) {
                        if (i19 == i21) {
                            int i34 = i16;
                            i7 = 2;
                            i8 = i15 + 1;
                            i9 = i34 + 1;
                            g3aVarA.i(this.b[i15], (ReadableMap) this.c[i34], Boolean.FALSE);
                        } else if (i19 == 64) {
                            int i35 = i16;
                            i7 = 2;
                            i8 = i15 + 1;
                            int i36 = this.b[i15];
                            i9 = i35 + 1;
                            pv9 pv9Var = (pv9) this.c[i35];
                            UiThreadUtil.assertOnUiThread();
                            if (!g3aVarA.a) {
                                f3a f3aVarE3 = g3aVarA.e(i36);
                                pv9 pv9Var2 = f3aVarE3.f;
                                f3aVarE3.f = pv9Var;
                                ViewManager viewManager = f3aVarE3.d;
                                if (viewManager == null) {
                                    j2b.h(dv9.h("Unable to find ViewManager for tag: ", i36));
                                    return;
                                }
                                Object objUpdateState = viewManager.updateState(f3aVarE3.a, f3aVarE3.e, pv9Var);
                                if (objUpdateState != null) {
                                    viewManager.updateExtraData(f3aVarE3.a, objUpdateState);
                                }
                                if (pv9Var2 != null) {
                                    pv9Var2.destroyState();
                                }
                            }
                        } else if (i19 != 128) {
                            if (i19 != 256) {
                                c2 = 512;
                                if (i19 == 512) {
                                    int[] iArr3 = this.b;
                                    int i37 = iArr3[i15];
                                    int i38 = iArr3[i15 + 1];
                                    int i39 = iArr3[i15 + 2];
                                    int i40 = i15 + 4;
                                    int i41 = iArr3[i15 + 3];
                                    i15 += 5;
                                    int i42 = iArr3[i40];
                                    UiThreadUtil.assertOnUiThread();
                                    if (!g3aVarA.a) {
                                        f3a f3aVarE4 = g3aVarA.e(i37);
                                        if (!f3aVarE4.c) {
                                            View view3 = f3aVarE4.a;
                                            if (view3 == null) {
                                                j2b.h(dv9.h("Unable to find View for tag: ", i37));
                                                return;
                                            }
                                            ViewManager viewManager2 = f3aVarE4.d;
                                            if (viewManager2 == null) {
                                                kd4.n(f3aVarE4, "Unable to find ViewManager for view: ");
                                                return;
                                            }
                                            viewManager2.setPadding(view3, i38, i39, i41, i42);
                                        }
                                    }
                                } else {
                                    if (i19 != 1024) {
                                        zg0.p(jl5.e(i19, i15, "Invalid type argument to IntBufferBatchMountItem: ", " at index: "));
                                        return;
                                    }
                                    int[] iArr4 = this.b;
                                    int i43 = iArr4[i15];
                                    int i44 = iArr4[i15 + 1];
                                    int i45 = iArr4[i15 + 2];
                                    int i46 = i15 + 4;
                                    int i47 = iArr4[i15 + 3];
                                    i15 += 5;
                                    int i48 = iArr4[i46];
                                    if (!g3aVarA.a) {
                                        f3a f3aVarE5 = g3aVarA.e(i43);
                                        if (!f3aVarE5.c) {
                                            KeyEvent.Callback callback = f3aVarE5.a;
                                            if (callback == null) {
                                                j2b.h(dv9.h("Unable to find View for tag: ", i43));
                                                return;
                                            } else if (callback instanceof ak8) {
                                                ((ak8) callback).e(i44, i45, i47, i48);
                                            }
                                        }
                                    }
                                }
                            } else {
                                c2 = 512;
                                int i49 = i16 + 1;
                                EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) this.c[i16];
                                if (eventEmitterWrapper != null) {
                                    int i50 = i15 + 1;
                                    int i51 = this.b[i15];
                                    UiThreadUtil.assertOnUiThread();
                                    if (!g3aVarA.a) {
                                        f3a f3aVar = (f3a) g3aVarA.d.get(Integer.valueOf(i51));
                                        if (f3aVar == null) {
                                            f3aVar = new f3a(i51);
                                            g3aVarA.d.put(Integer.valueOf(i51), f3aVar);
                                        }
                                        EventEmitterWrapper eventEmitterWrapper2 = f3aVar.g;
                                        f3aVar.g = eventEmitterWrapper;
                                        if (eventEmitterWrapper2 != eventEmitterWrapper && eventEmitterWrapper2 != null) {
                                            eventEmitterWrapper2.destroy();
                                        }
                                        LinkedList<e3a> linkedList = f3aVar.f2734h;
                                        if (linkedList != null) {
                                            for (e3a e3aVar : linkedList) {
                                                WritableMap writableMap = e3aVar.d;
                                                boolean z2 = e3aVar.b;
                                                String str4 = e3aVar.a;
                                                if (z2) {
                                                    eventEmitterWrapper.dispatchUnique(str4, writableMap);
                                                } else {
                                                    eventEmitterWrapper.dispatch(str4, writableMap, e3aVar.c);
                                                }
                                            }
                                            f3aVar.f2734h = null;
                                        }
                                    }
                                    i16 = i49;
                                    i15 = i50;
                                } else {
                                    i16 = i49;
                                }
                            }
                            i19 = i19;
                            i2 = i2;
                            i27 = i27;
                            i3 = i23;
                            i4 = 32;
                            i5 = 2;
                            c = '@';
                        } else {
                            int[] iArr5 = this.b;
                            int i52 = iArr5[i15];
                            int i53 = iArr5[i15 + 1];
                            int i54 = iArr5[i15 + 2];
                            int i55 = iArr5[i15 + 3];
                            int i56 = iArr5[i15 + 4];
                            int i57 = iArr5[i15 + 5];
                            int i58 = i15 + 7;
                            int i59 = iArr5[i15 + 6];
                            int i60 = i15 + 8;
                            int i61 = iArr5[i58];
                            if (g3aVarA.a) {
                                i10 = i16;
                            } else {
                                f3a f3aVarE6 = g3aVarA.e(i52);
                                i10 = i16;
                                if (!f3aVarE6.c) {
                                    View view4 = f3aVarE6.a;
                                    if (view4 == null) {
                                        j2b.h(dv9.h("Unable to find View for tag: ", i52));
                                        return;
                                    }
                                    if (i61 == i23) {
                                        i12 = 0;
                                        i11 = 2;
                                    } else {
                                        i11 = 2;
                                        i12 = i61 == 2 ? 1 : 2;
                                    }
                                    view4.setLayoutDirection(i12);
                                    view4.measure(View.MeasureSpec.makeMeasureSpec(i56, 1073741824), View.MeasureSpec.makeMeasureSpec(i57, 1073741824));
                                    ViewParent parent2 = view4.getParent();
                                    if (parent2 instanceof h09) {
                                        parent2.requestLayout();
                                    }
                                    f3a f3aVarD2 = g3aVarA.d(i53);
                                    if (f3aVarD2 == null) {
                                        ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(ij6.k(i53, "Unable to find viewState for tag: ", " for updateLayout")));
                                    } else {
                                        NativeModule nativeModule2 = f3aVarD2.d;
                                        pq4Var = nativeModule2 != null ? (pq4) nativeModule2 : null;
                                        if (pq4Var != null || !pq4Var.needsCustomLayoutForChildren()) {
                                            view4.layout(i54, i55, i56 + i54, i57 + i55);
                                        }
                                        if (i59 == 0) {
                                            i13 = 4;
                                        } else {
                                            i13 = 0;
                                        }
                                        if (view4.getVisibility() != i13) {
                                            view4.setVisibility(i13);
                                        }
                                    }
                                    if (pq4Var != null) {
                                        view4.layout(i54, i55, i56 + i54, i57 + i55);
                                    } else {
                                        view4.layout(i54, i55, i56 + i54, i57 + i55);
                                    }
                                    if (i59 == 0) {
                                        i13 = 4;
                                    } else {
                                        i13 = 0;
                                    }
                                    if (view4.getVisibility() != i13) {
                                        view4.setVisibility(i13);
                                    }
                                }
                                i5 = i11;
                                i2 = i2;
                                i27 = i27;
                                i15 = i60;
                                i16 = i10;
                                i3 = 1;
                                i4 = 32;
                                c = '@';
                                i19 = i19;
                            }
                            i11 = 2;
                            i5 = i11;
                            i2 = i2;
                            i27 = i27;
                            i15 = i60;
                            i16 = i10;
                            i3 = 1;
                            i4 = 32;
                            c = '@';
                            i19 = i19;
                        }
                        i5 = i7;
                        i15 = i8;
                        i16 = i9;
                        i19 = i19;
                        i2 = i2;
                        i27 = i27;
                        i3 = 1;
                        i4 = 32;
                        c = '@';
                    } else {
                        c = '@';
                        int[] iArr6 = this.b;
                        int i62 = iArr6[i15];
                        int i63 = i15 + 2;
                        int i64 = iArr6[i15 + 1];
                        int i65 = i15 + 3;
                        int i66 = iArr6[i63];
                        if (g3aVarA.a) {
                            i6 = i65;
                        } else {
                            i6 = i65;
                            if (g3aVarA.j.contains(Integer.valueOf(i62))) {
                                ReactSoftExceptionLogger.logSoftException("g3a", new IllegalViewOperationException(ij6.k(i62, "removeViewAt tried to remove a React View that was actually reused. This indicates a bug in the Differ (specifically instruction ordering). [", "]")));
                            } else {
                                UiThreadUtil.assertOnUiThread();
                                f3a f3aVarD3 = g3aVarA.d(i64);
                                if (f3aVarD3 == null) {
                                    ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new IllegalStateException(ij6.k(i64, "Unable to find viewState for tag: [", "] for removeViewAt")));
                                } else {
                                    View view5 = f3aVarD3.a;
                                    if (!(view5 instanceof ViewGroup)) {
                                        StringBuilder sbM5 = jl5.m(i64, i62, "Unable to remove a view from a view that is not a ViewGroup. ParentTag: ", " - Tag: ", " - Index: ");
                                        sbM5.append(i66);
                                        String string2 = sbM5.toString();
                                        xi3.f("g3a", string2);
                                        j2b.h(string2);
                                        return;
                                    }
                                    ViewGroup viewGroup2 = (ViewGroup) view5;
                                    NativeModule nativeModule3 = f3aVarD3.d;
                                    if (nativeModule3 == null) {
                                        kd4.n(f3aVarD3, "Unable to find ViewManager for view: ");
                                        return;
                                    }
                                    pq4 pq4Var2 = (pq4) nativeModule3;
                                    View childAt = pq4Var2.getChildAt(viewGroup2, i66);
                                    int id2 = childAt != null ? childAt.getId() : -1;
                                    if (id2 != i62) {
                                        int childCount = viewGroup2.getChildCount();
                                        int i67 = 0;
                                        while (true) {
                                            if (i67 >= childCount) {
                                                i67 = -1;
                                                break;
                                            } else if (viewGroup2.getChildAt(i67).getId() == i62) {
                                                break;
                                            } else {
                                                i67++;
                                            }
                                        }
                                        if (i67 == -1) {
                                            StringBuilder sbM6 = jl5.m(i62, i64, "removeViewAt: [", "] -> [", "] @");
                                            sbM6.append(i66);
                                            sbM6.append(": view already removed from parent! Children in parent: ");
                                            sbM6.append(childCount);
                                            xi3.f("g3a", sbM6.toString());
                                        } else {
                                            g3a.f(viewGroup2);
                                            StringBuilder sbM7 = jl5.m(i62, i64, "Tried to remove view [", "] of parent [", "] at index ");
                                            dv9.r(i66, id2, ", but got view tag ", " - actual index of view: ", sbM7);
                                            sbM7.append(i67);
                                            ReactSoftExceptionLogger.logSoftException("g3a", new IllegalStateException(sbM7.toString()));
                                            i66 = i67;
                                        }
                                    }
                                    try {
                                        pq4Var2.removeViewAt(viewGroup2, i66);
                                        i15 = i6;
                                    } catch (RuntimeException e3) {
                                        int childCount2 = pq4Var2.getChildCount(viewGroup2);
                                        g3a.f(viewGroup2);
                                        StringBuilder sbM8 = js1.m(i66, "Cannot remove child at index ", " from parent ViewGroup [");
                                        sbM8.append(viewGroup2.getId());
                                        sbM8.append("], only ");
                                        sbM8.append(childCount2);
                                        sbM8.append(" children in parent. Warning: childCount may be incorrect!");
                                        throw new IllegalStateException(sbM8.toString(), e3);
                                    }
                                }
                            }
                        }
                        i19 = i19;
                        i15 = i6;
                    }
                    i16 = i16;
                    i3 = 1;
                    i4 = 32;
                    i5 = 2;
                } else {
                    int i68 = i16;
                    c = c3;
                    i19 = i19;
                    i2 = i2;
                    i27 = i27;
                    int i69 = i68 + 1;
                    String str5 = (String) this.c[i68];
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = (String) cj3.a.get(str5);
                    if (str6 != null) {
                        str5 = str6;
                    }
                    int[] iArr7 = this.b;
                    int i70 = iArr7[i15];
                    Object[] objArr = this.c;
                    ReadableMap readableMap = (ReadableMap) objArr[i69];
                    pv9 pv9Var3 = (pv9) objArr[i68 + 2];
                    int i71 = i68 + 4;
                    EventEmitterWrapper eventEmitterWrapper3 = (EventEmitterWrapper) objArr[i68 + 3];
                    int i72 = i15 + 2;
                    i3 = 1;
                    boolean z3 = iArr7[i15 + 1] == 1;
                    if (!g3aVarA.a && ((f3aVarD = g3aVarA.d(i70)) == null || f3aVarD.a == null)) {
                        i4 = 32;
                        i5 = 2;
                        g3aVarA.b(str5, i70, readableMap, pv9Var3, eventEmitterWrapper3, z3);
                    } else {
                        i4 = 32;
                        i5 = 2;
                    }
                    i15 = i72;
                    i16 = i71;
                }
                i27++;
                i23 = i3;
                i21 = i4;
                i26 = i5;
                c3 = c;
                i19 = i19;
                i2 = i2;
                i22 = 16;
                i25 = 4;
                i24 = 8;
            }
            Trace.endSection();
        }
        int i73 = this.d;
        if (i73 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i73);
        }
        Trace.endSection();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0325 A[LOOP:2: B:89:0x0323->B:90:0x0325, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x033e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0342  */
    /* JADX WARN: Code duplicated, block: B:97:0x0347  */
    public final String toString() {
        Object[] objArr;
        int[] iArr;
        StringBuilder sb;
        int i2;
        int i3;
        Object obj;
        String strValueOf;
        int i4;
        int i5;
        int i6;
        String str = "";
        int i7 = this.e;
        Object[] objArr2 = this.c;
        int[] iArr2 = this.b;
        try {
            StringBuilder sb2 = new StringBuilder();
            int i8 = 1;
            sb2.append(String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.a)}, 1)));
            int i9 = 0;
            int i10 = 0;
            while (i9 < i7) {
                int i11 = i9 + 1;
                int i12 = iArr2[i9];
                int i13 = i12 & (-2);
                if ((i12 & i8) != 0) {
                    i9 += 2;
                    i4 = iArr2[i11];
                } else {
                    i9 = i11;
                    i4 = i8;
                }
                int i14 = 0;
                while (i14 < i4) {
                    if (i13 == 2) {
                        str = str;
                        objArr = objArr2;
                        iArr = iArr2;
                        String str2 = (String) objArr[i10];
                        if (str2 == null) {
                            str2 = str;
                        }
                        String str3 = (String) cj3.a.get(str2);
                        if (str3 != null) {
                            str2 = str3;
                        }
                        i10 += 4;
                        Locale locale = Locale.ROOT;
                        int i15 = i9 + 1;
                        Integer numValueOf = Integer.valueOf(iArr[i9]);
                        i9 += 2;
                        sb2.append(String.format(locale, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{numValueOf, Integer.valueOf(iArr[i15]), str2}, 3)));
                    } else if (i13 != 4) {
                        if (i13 == 8) {
                            str = str;
                            objArr = objArr2;
                            iArr = iArr2;
                            Locale locale2 = Locale.ROOT;
                            Integer numValueOf2 = Integer.valueOf(iArr[i9]);
                            int i16 = i9 + 2;
                            Integer numValueOf3 = Integer.valueOf(iArr[i9 + 1]);
                            i9 += 3;
                            sb2.append(String.format(locale2, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf2, numValueOf3, Integer.valueOf(iArr[i16])}, 3)));
                        } else if (i13 != 16) {
                            String string = "<hidden>";
                            if (i13 == 32) {
                                objArr = objArr2;
                                iArr = iArr2;
                                i5 = i10 + 1;
                                Object obj2 = objArr[i10];
                                i6 = i9 + 1;
                                sb2.append(String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(iArr[i9]), (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (obj2 == null || (string = obj2.toString()) == null)) ? "<null>" : string}, 2)));
                            } else if (i13 == 64) {
                                objArr = objArr2;
                                iArr = iArr2;
                                i5 = i10 + 1;
                                pv9 pv9Var = (pv9) objArr[i10];
                                i6 = i9 + 1;
                                sb2.append(String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(iArr[i9]), (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (pv9Var == null || (string = pv9Var.toString()) == null)) ? "<null>" : string}, 2)));
                            } else if (i13 == 128) {
                                str = str;
                                objArr = objArr2;
                                iArr = iArr2;
                                Locale locale3 = Locale.ROOT;
                                Integer numValueOf4 = Integer.valueOf(iArr[i9]);
                                Integer numValueOf5 = Integer.valueOf(iArr[i9 + 1]);
                                Integer numValueOf6 = Integer.valueOf(iArr[i9 + 2]);
                                Integer numValueOf7 = Integer.valueOf(iArr[i9 + 3]);
                                Integer numValueOf8 = Integer.valueOf(iArr[i9 + 4]);
                                Integer numValueOf9 = Integer.valueOf(iArr[i9 + 5]);
                                int i17 = i9 + 7;
                                Integer numValueOf10 = Integer.valueOf(iArr[i9 + 6]);
                                i9 += 8;
                                sb2.append(String.format(locale3, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf10, Integer.valueOf(iArr[i17])}, 8)));
                            } else if (i13 == 256) {
                                str = str;
                                objArr = objArr2;
                                iArr = iArr2;
                                i10++;
                                sb2.append(String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(iArr[i9])}, 1)));
                                i9++;
                            } else if (i13 == 512) {
                                str = str;
                                objArr = objArr2;
                                iArr = iArr2;
                                Locale locale4 = Locale.ROOT;
                                Integer numValueOf11 = Integer.valueOf(iArr[i9]);
                                Integer numValueOf12 = Integer.valueOf(iArr[i9 + 1]);
                                Integer numValueOf13 = Integer.valueOf(iArr[i9 + 2]);
                                int i18 = i9 + 4;
                                Integer numValueOf14 = Integer.valueOf(iArr[i9 + 3]);
                                i9 += 5;
                                sb2.append(String.format(locale4, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{numValueOf11, numValueOf12, numValueOf13, numValueOf14, Integer.valueOf(iArr[i18])}, 5)));
                            } else {
                                if (i13 != 1024) {
                                    xi3.f("IntBufferBatchMountItem", "String so far: " + ((Object) sb2));
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i13 + " at index: " + i9);
                                }
                                Locale locale5 = Locale.ROOT;
                                Integer numValueOf15 = Integer.valueOf(iArr2[i9]);
                                Integer numValueOf16 = Integer.valueOf(iArr2[i9 + 1]);
                                int i19 = i9 + 3;
                                str = str;
                                try {
                                    Integer numValueOf17 = Integer.valueOf(iArr2[i9 + 2]);
                                    int i20 = i9 + 4;
                                    objArr = objArr2;
                                    try {
                                        i9 += 5;
                                        iArr = iArr2;
                                        try {
                                            sb2.append(String.format(locale5, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{numValueOf15, numValueOf16, numValueOf17, Integer.valueOf(iArr2[i19]), Integer.valueOf(iArr2[i20])}, 5)));
                                        } catch (Exception e) {
                                            e = e;
                                            xi3.g("IntBufferBatchMountItem", "Caught exception trying to print", e);
                                            sb = new StringBuilder();
                                            for (i2 = 0; i2 < i7; i2++) {
                                                sb.append(iArr[i2]);
                                                sb.append(", ");
                                            }
                                            xi3.f("IntBufferBatchMountItem", sb.toString());
                                            for (i3 = 0; i3 < this.f; i3++) {
                                                obj = objArr[i3];
                                                if (obj != null) {
                                                    strValueOf = String.valueOf(obj);
                                                } else {
                                                    strValueOf = "null";
                                                }
                                                xi3.f("IntBufferBatchMountItem", strValueOf);
                                            }
                                            return str;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        iArr = iArr2;
                                        xi3.g("IntBufferBatchMountItem", "Caught exception trying to print", e);
                                        sb = new StringBuilder();
                                        while (i2 < i7) {
                                            sb.append(iArr[i2]);
                                            sb.append(", ");
                                        }
                                        xi3.f("IntBufferBatchMountItem", sb.toString());
                                        while (i3 < this.f) {
                                            obj = objArr[i3];
                                            if (obj != null) {
                                                strValueOf = String.valueOf(obj);
                                            } else {
                                                strValueOf = "null";
                                            }
                                            xi3.f("IntBufferBatchMountItem", strValueOf);
                                        }
                                        return str;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    objArr = objArr2;
                                    iArr = iArr2;
                                    xi3.g("IntBufferBatchMountItem", "Caught exception trying to print", e);
                                    sb = new StringBuilder();
                                    while (i2 < i7) {
                                        sb.append(iArr[i2]);
                                        sb.append(", ");
                                    }
                                    xi3.f("IntBufferBatchMountItem", sb.toString());
                                    while (i3 < this.f) {
                                        obj = objArr[i3];
                                        if (obj != null) {
                                            strValueOf = String.valueOf(obj);
                                        } else {
                                            strValueOf = "null";
                                        }
                                        xi3.f("IntBufferBatchMountItem", strValueOf);
                                    }
                                    return str;
                                }
                            }
                            i9 = i6;
                            i8 = 1;
                            i10 = i5;
                        } else {
                            str = str;
                            objArr = objArr2;
                            iArr = iArr2;
                            Locale locale6 = Locale.ROOT;
                            Integer numValueOf18 = Integer.valueOf(iArr[i9]);
                            int i21 = i9 + 2;
                            Integer numValueOf19 = Integer.valueOf(iArr[i9 + 1]);
                            i9 += 3;
                            sb2.append(String.format(locale6, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf18, numValueOf19, Integer.valueOf(iArr[i21])}, 3)));
                        }
                        i8 = 1;
                    } else {
                        str = str;
                        objArr = objArr2;
                        iArr = iArr2;
                        i8 = 1;
                        sb2.append(String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(iArr[i9])}, 1)));
                        i9++;
                    }
                    i14++;
                    str = str;
                    objArr2 = objArr;
                    iArr2 = iArr;
                }
            }
            return sb2.toString();
        } catch (Exception e4) {
            e = e4;
            str = str;
        }
    }
}
