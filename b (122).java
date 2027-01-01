package androidx.compose.ui.platform;

import android.content.ClipDescription;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.lifecycle.Lifecycle$State;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import defpackage.al;
import defpackage.bp8;
import defpackage.d7b;
import defpackage.dl;
import defpackage.eq6;
import defpackage.f4;
import defpackage.f6c;
import defpackage.gr9;
import defpackage.gx8;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.j4;
import defpackage.jg8;
import defpackage.js1;
import defpackage.ju1;
import defpackage.k98;
import defpackage.l4;
import defpackage.lu0;
import defpackage.m4;
import defpackage.m96;
import defpackage.mz8;
import defpackage.o3;
import defpackage.qk7;
import defpackage.qr5;
import defpackage.raa;
import defpackage.sa2;
import defpackage.sa9;
import defpackage.so;
import defpackage.ta9;
import defpackage.to5;
import defpackage.tu3;
import defpackage.ua9;
import defpackage.vc7;
import defpackage.wa9;
import defpackage.xk;
import defpackage.yzb;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends AccessibilityNodeProvider {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i2, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        androidx.compose.ui.semantics.c cVar;
        String str2;
        RectF rectF;
        accessibilityNodeInfo.getClass();
        str.getClass();
        c cVar2 = this.a;
        wa9 wa9Var = (wa9) cVar2.q().get(Integer.valueOf(i2));
        if (wa9Var == null || (cVar = wa9Var.a) == null) {
            return;
        }
        ta9 ta9Var = cVar.e;
        String strR = c.r(cVar);
        androidx.compose.ui.semantics.f fVar = sa9.a;
        if (!ta9Var.b(fVar) || bundle == null || !str.equals("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            androidx.compose.ui.semantics.f fVar2 = androidx.compose.ui.semantics.d.p;
            if (!ta9Var.b(fVar2) || bundle == null || !str.equals("androidx.compose.ui.semantics.testTag") || (str2 = (String) androidx.compose.ui.semantics.b.a(ta9Var, fVar2)) == null) {
                return;
            }
            accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
            return;
        }
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i4 > 0 && i3 >= 0) {
            if (i3 < (strR != null ? strR.length() : Integer.MAX_VALUE)) {
                ArrayList arrayList = new ArrayList();
                Function1 function1 = (Function1) ((o3) ta9Var.c(fVar)).b;
                boolean z = false;
                if (Intrinsics.b(function1 != null ? (Boolean) function1.invoke(arrayList) : null, Boolean.TRUE)) {
                    raa raaVar = (raa) arrayList.get(0);
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i3 + i5;
                        if (i6 >= raaVar.a.a.a.length()) {
                            arrayList2.add(z);
                            cVar2 = cVar2;
                        } else {
                            eq6 eq6Var = raaVar.b;
                            ArrayList arrayList3 = eq6Var.f2710h;
                            so soVar = eq6Var.a.a;
                            if (i6 < 0 || i6 >= soVar.a.length()) {
                                gx8.k(js1.m(i6, "offset(", ") is out of bounds [0, "), soVar.a.length(), 41);
                                return;
                            }
                            qk7 qk7Var = (qk7) arrayList3.get(ju1.s(i6, arrayList3));
                            androidx.compose.ui.text.platform.a aVar = qk7Var.a;
                            int i7 = qk7Var.b;
                            int iD = jg8.d(i6, i7, qk7Var.c) - i7;
                            androidx.compose.ui.text.android.b bVar = aVar.d;
                            float fA = ((to5) bVar.f.getValue()).a(iD, true);
                            float fA2 = ((to5) bVar.f.getValue()).a(iD + 1, true);
                            int lineForOffset = bVar.b.getLineForOffset(iD);
                            float fC = bVar.c(lineForOffset);
                            float fB = bVar.b(lineForOffset);
                            long jC = lu0.c(0.0f, qk7Var.f);
                            float fB2 = vc7.b(jC) + fA;
                            float fC2 = vc7.c(jC) + fC;
                            float fB3 = vc7.b(jC) + fA2;
                            float fC3 = vc7.c(jC) + fB;
                            AndroidComposeView androidComposeView = cVar2.d;
                            long jL0 = !cVar.g.q() ? vc7.b : lu0.l0(cVar.c());
                            float fB4 = vc7.b(jL0) + fB2;
                            float fC4 = vc7.c(jL0) + fC2;
                            float fB5 = vc7.b(jL0) + fB3;
                            float fC5 = vc7.c(jL0) + fC3;
                            bp8 bp8VarD = cVar.d();
                            float f = bp8VarD.d;
                            float f2 = bp8VarD.b;
                            float f3 = bp8VarD.c;
                            float f4 = bp8VarD.a;
                            bp8 bp8Var = (fB5 <= f4 || f3 <= fB4 || fC5 <= f2 || f <= fC4) ? null : new bp8(Math.max(fB4, f4), Math.max(fC4, f2), Math.min(fB5, f3), Math.min(fC5, f));
                            if (bp8Var != null) {
                                long j = androidComposeView.j(lu0.c(bp8Var.a, bp8Var.b));
                                long j2 = androidComposeView.j(lu0.c(bp8Var.c, bp8Var.d));
                                rectF = new RectF(vc7.b(j), vc7.c(j), vc7.b(j2), vc7.c(j2));
                            } else {
                                rectF = null;
                            }
                            arrayList2.add(rectF);
                        }
                        i5++;
                        i4 = i4;
                        cVar2 = cVar2;
                        z = false;
                    }
                    Bundle extras = accessibilityNodeInfo.getExtras();
                    Object[] array = arrayList2.toArray(new RectF[0]);
                    if (array != null) {
                        extras.putParcelableArray(str, (Parcelable[]) array);
                        return;
                    } else {
                        j2b.o("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        return;
                    }
                }
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    /* JADX WARN: Code duplicated, block: B:252:0x0555  */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i2) {
        androidx.compose.ui.node.f fVarC;
        int i3;
        int iD;
        ta9 ta9VarC;
        boolean zBooleanValue;
        so soVar;
        String str;
        String str2;
        qr5 lifecycle;
        c cVar = this.a;
        AndroidComposeView androidComposeView = cVar.d;
        xk viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycle = viewTreeOwners.a.getLifecycle()) == null) ? null : lifecycle.b()) != Lifecycle$State.DESTROYED) {
            l4 l4VarM = l4.m();
            AccessibilityNodeInfo accessibilityNodeInfo = l4VarM.a;
            wa9 wa9Var = (wa9) cVar.q().get(Integer.valueOf(i2));
            if (wa9Var != null) {
                androidx.compose.ui.semantics.c cVar2 = wa9Var.a;
                if (i2 == -1) {
                    WeakHashMap weakHashMap = d7b.a;
                    Object parentForAccessibility = androidComposeView.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    l4VarM.b = -1;
                    accessibilityNodeInfo.setParent(view);
                } else {
                    if (cVar2.g() == null) {
                        j2b.h(ij6.k(i2, "semanticsNode ", " has null parent"));
                        return null;
                    }
                    androidx.compose.ui.semantics.c cVarG = cVar2.g();
                    cVarG.getClass();
                    int i4 = cVarG.f;
                    int i5 = i4 != androidComposeView.getSemanticsOwner().a().f ? i4 : -1;
                    l4VarM.b = i5;
                    accessibilityNodeInfo.setParent(androidComposeView, i5);
                }
                l4VarM.c = i2;
                accessibilityNodeInfo.setSource(androidComposeView, i2);
                Rect rect = wa9Var.b;
                long j = androidComposeView.j(lu0.c(rect.left, rect.top));
                long j2 = androidComposeView.j(lu0.c(rect.right, rect.bottom));
                accessibilityNodeInfo.setBoundsInScreen(new Rect((int) Math.floor(vc7.b(j)), (int) Math.floor(vc7.c(j)), (int) Math.ceil(vc7.b(j2)), (int) Math.ceil(vc7.c(j2))));
                gr9 gr9Var = cVar.k;
                cVar2.getClass();
                ta9 ta9Var = cVar2.e;
                l4VarM.q("android.view.View");
                androidx.compose.ui.node.e eVar = cVar2.g;
                mz8 mz8Var = (mz8) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.o);
                if (mz8Var != null) {
                    int i6 = mz8Var.a;
                    if (cVar2.c || cVar2.e(false).isEmpty()) {
                        if (i6 == 4) {
                            l4VarM.y(androidComposeView.getContext().getResources().getString(R.string.tab));
                        } else {
                            if (i6 == 0) {
                                str2 = "android.widget.Button";
                            } else if (i6 == 1) {
                                str2 = "android.widget.CheckBox";
                            } else if (i6 == 2) {
                                str2 = "android.widget.Switch";
                            } else if (i6 == 3) {
                                str2 = "android.widget.RadioButton";
                            } else {
                                if (i6 == 5) {
                                    str2 = "android.widget.ImageView";
                                } else {
                                    str = null;
                                }
                                if (i6 == 5 || f6c.m(eVar, new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$populateAccessibilityNodeInfoProperties$1$ancestor$1
                                    @Override // kotlin.jvm.functions.Function1
                                    @NotNull
                                    public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar2) {
                                        ta9 ta9VarC2;
                                        eVar2.getClass();
                                        ua9 ua9VarC = sa2.C(eVar2);
                                        boolean z = false;
                                        if (ua9VarC != null && (ta9VarC2 = ua9VarC.c()) != null && ta9VarC2.b) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                }) == null || ta9Var.b) {
                                    l4VarM.q(str);
                                }
                            }
                            str = str2;
                            if (i6 == 5) {
                                l4VarM.q(str);
                            } else {
                                l4VarM.q(str);
                            }
                        }
                    }
                    Unit unit = Unit.a;
                }
                if (ta9Var.b(sa9.g)) {
                    l4VarM.q("android.widget.EditText");
                }
                if (cVar2.f().b(androidx.compose.ui.semantics.d.q)) {
                    l4VarM.q("android.widget.TextView");
                }
                accessibilityNodeInfo.setPackageName(androidComposeView.getContext().getPackageName());
                List listE = cVar2.e(true);
                int size = listE.size();
                for (int i7 = 0; i7 < size; i7++) {
                    androidx.compose.ui.semantics.c cVar3 = (androidx.compose.ui.semantics.c) listE.get(i7);
                    if (cVar.q().containsKey(Integer.valueOf(cVar3.f))) {
                        AndroidViewHolder androidViewHolder = androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(cVar3.g);
                        if (androidViewHolder != null) {
                            accessibilityNodeInfo.addChild(androidViewHolder);
                        } else {
                            accessibilityNodeInfo.addChild(androidComposeView, cVar3.f);
                        }
                    }
                }
                if (cVar.f158i == i2) {
                    accessibilityNodeInfo.setAccessibilityFocused(true);
                    l4VarM.b(f4.j);
                } else {
                    accessibilityNodeInfo.setAccessibilityFocused(false);
                    l4VarM.b(f4.f2738i);
                }
                tu3 fontFamilyResolver = androidComposeView.getFontFamilyResolver();
                so soVar2 = (so) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.r);
                SpannableString spannableString = (SpannableString) c.D(soVar2 != null ? yzb.N(soVar2, androidComposeView.getDensity(), fontFamilyResolver) : null);
                List list = (List) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.q);
                SpannableString spannableString2 = (SpannableString) c.D((list == null || (soVar = (so) CollectionsKt.firstOrNull(list)) == null) ? null : yzb.N(soVar, androidComposeView.getDensity(), fontFamilyResolver));
                if (spannableString == null) {
                    spannableString = spannableString2;
                }
                l4VarM.D(spannableString);
                androidx.compose.ui.semantics.f fVar = androidx.compose.ui.semantics.d.w;
                if (ta9Var.b(fVar)) {
                    accessibilityNodeInfo.setContentInvalid(true);
                    accessibilityNodeInfo.setError((CharSequence) androidx.compose.ui.semantics.b.a(ta9Var, fVar));
                }
                l4VarM.C((CharSequence) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.b));
                ToggleableState toggleableState = (ToggleableState) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.u);
                if (toggleableState != null) {
                    l4VarM.p(true);
                    int i8 = dl.$EnumSwitchMapping$0[toggleableState.ordinal()];
                    if (i8 == 1) {
                        accessibilityNodeInfo.setChecked(true);
                        if (mz8Var != null && mz8Var.a == 2 && l4VarM.i() == null) {
                            l4VarM.C(androidComposeView.getContext().getResources().getString(R.string.on));
                        }
                    } else if (i8 == 2) {
                        accessibilityNodeInfo.setChecked(false);
                        if (mz8Var != null && mz8Var.a == 2 && l4VarM.i() == null) {
                            l4VarM.C(androidComposeView.getContext().getResources().getString(R.string.off));
                        }
                    } else if (i8 == 3 && l4VarM.i() == null) {
                        l4VarM.C(androidComposeView.getContext().getResources().getString(R.string.indeterminate));
                    }
                    Unit unit2 = Unit.a;
                }
                Boolean bool = (Boolean) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.t);
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (mz8Var != null && mz8Var.a == 4) {
                        accessibilityNodeInfo.setSelected(zBooleanValue2);
                    } else {
                        l4VarM.p(true);
                        accessibilityNodeInfo.setChecked(zBooleanValue2);
                        if (l4VarM.i() == null) {
                            l4VarM.C(zBooleanValue2 ? androidComposeView.getContext().getResources().getString(R.string.selected) : androidComposeView.getContext().getResources().getString(R.string.not_selected));
                        }
                    }
                    Unit unit3 = Unit.a;
                }
                if (!ta9Var.b || cVar2.e(false).isEmpty()) {
                    List list2 = (List) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.a);
                    l4VarM.u(list2 != null ? (String) CollectionsKt.firstOrNull(list2) : null);
                }
                if (ta9Var.b) {
                    l4VarM.z(true);
                }
                String str3 = (String) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.p);
                if (str3 != null) {
                    androidx.compose.ui.semantics.c cVarG2 = cVar2;
                    while (true) {
                        if (cVarG2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        ta9 ta9Var2 = cVarG2.e;
                        androidx.compose.ui.semantics.f fVar2 = androidx.compose.ui.semantics.e.a;
                        if (ta9Var2.b(fVar2)) {
                            zBooleanValue = ((Boolean) ta9Var2.c(fVar2)).booleanValue();
                            break;
                        }
                        cVarG2 = cVarG2.g();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfo.setViewIdResourceName(str3);
                    }
                }
                if (((Unit) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.f165h)) != null) {
                    l4VarM.v(true);
                    Unit unit4 = Unit.a;
                }
                accessibilityNodeInfo.setPassword(cVar2.f().b(androidx.compose.ui.semantics.d.v));
                androidx.compose.ui.semantics.f fVar3 = sa9.g;
                accessibilityNodeInfo.setEditable(ta9Var.b(fVar3));
                accessibilityNodeInfo.setEnabled(f6c.e(cVar2));
                androidx.compose.ui.semantics.f fVar4 = androidx.compose.ui.semantics.d.k;
                accessibilityNodeInfo.setFocusable(ta9Var.b(fVar4));
                if (accessibilityNodeInfo.isFocusable()) {
                    accessibilityNodeInfo.setFocused(((Boolean) ta9Var.c(fVar4)).booleanValue());
                    if (accessibilityNodeInfo.isFocused()) {
                        l4VarM.a(2);
                    } else {
                        l4VarM.a(1);
                    }
                }
                if (cVar2.c) {
                    androidx.compose.ui.semantics.c cVarG3 = cVar2.g();
                    fVarC = cVarG3 != null ? cVarG3.c() : null;
                } else {
                    fVarC = cVar2.c();
                }
                accessibilityNodeInfo.setVisibleToUser(!(fVarC != null ? fVarC.a0() : false) && androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.l) == null);
                if (androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.j) != null) {
                    j2b.c();
                    return null;
                }
                l4VarM.r(false);
                o3 o3Var = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.b);
                if (o3Var != null) {
                    boolean zB = Intrinsics.b(androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.t), Boolean.TRUE);
                    l4VarM.r(!zB);
                    if (f6c.e(cVar2) && !zB) {
                        l4VarM.b(new f4(16, o3Var.a));
                    }
                    Unit unit5 = Unit.a;
                }
                accessibilityNodeInfo.setLongClickable(false);
                o3 o3Var2 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.c);
                if (o3Var2 != null) {
                    accessibilityNodeInfo.setLongClickable(true);
                    if (f6c.e(cVar2)) {
                        l4VarM.b(new f4(32, o3Var2.a));
                    }
                    Unit unit6 = Unit.a;
                }
                o3 o3Var3 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.f4110h);
                if (o3Var3 != null) {
                    l4VarM.b(new f4(16384, o3Var3.a));
                    Unit unit7 = Unit.a;
                }
                if (f6c.e(cVar2)) {
                    o3 o3Var4 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, fVar3);
                    if (o3Var4 != null) {
                        l4VarM.b(new f4(2097152, o3Var4.a));
                        Unit unit8 = Unit.a;
                    }
                    o3 o3Var5 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.f4111i);
                    if (o3Var5 != null) {
                        l4VarM.b(new f4(65536, o3Var5.a));
                        Unit unit9 = Unit.a;
                    }
                    o3 o3Var6 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.j);
                    if (o3Var6 != null) {
                        if (accessibilityNodeInfo.isFocused()) {
                            ClipDescription primaryClipDescription = androidComposeView.getClipboardManager().a.getPrimaryClipDescription();
                            if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/plain") : false) {
                                l4VarM.b(new f4(32768, o3Var6.a));
                            }
                        }
                        Unit unit10 = Unit.a;
                    }
                }
                String strR = c.r(cVar2);
                if (strR != null && strR.length() != 0) {
                    accessibilityNodeInfo.setTextSelection(cVar.p(cVar2), cVar.o(cVar2));
                    o3 o3Var7 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.f);
                    l4VarM.b(new f4(131072, o3Var7 != null ? o3Var7.a : null));
                    l4VarM.a(256);
                    l4VarM.a(512);
                    accessibilityNodeInfo.setMovementGranularities(11);
                    List list3 = (List) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.a);
                    if ((list3 == null || list3.isEmpty()) && ta9Var.b(sa9.a) && (!ta9Var.b(fVar3) || Intrinsics.b(androidx.compose.ui.semantics.b.a(ta9Var, fVar4), Boolean.TRUE))) {
                        androidx.compose.ui.node.e eVarM = f6c.m(eVar, new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1
                            /* JADX WARN: Code duplicated, block: B:12:0x0021  */
                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar2) {
                                boolean z;
                                eVar2.getClass();
                                ua9 ua9VarC = sa2.C(eVar2);
                                ta9 ta9VarC2 = ua9VarC != null ? ua9VarC.c() : null;
                                if (ta9VarC2 != null) {
                                    if (ta9VarC2.b) {
                                        androidx.compose.ui.semantics.f fVar5 = sa9.a;
                                        z = ta9VarC2.b(sa9.g);
                                    }
                                }
                                return Boolean.valueOf(z);
                            }
                        });
                        if (eVarM == null) {
                            accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfo.getMovementGranularities() | 20);
                        } else {
                            ua9 ua9VarC = sa2.C(eVarM);
                            if ((ua9VarC == null || (ta9VarC = ua9VarC.c()) == null) ? false : Intrinsics.b(androidx.compose.ui.semantics.b.a(ta9VarC, fVar4), Boolean.TRUE)) {
                                accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfo.getMovementGranularities() | 20);
                            }
                        }
                    }
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    ArrayList arrayList = new ArrayList();
                    CharSequence charSequenceJ = l4VarM.j();
                    if (charSequenceJ != null && charSequenceJ.length() != 0 && ta9Var.b(sa9.a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (ta9Var.b(androidx.compose.ui.semantics.d.p)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (!arrayList.isEmpty()) {
                        m4.a.a(accessibilityNodeInfo, arrayList);
                    }
                }
                k98 k98Var = (k98) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.c);
                if (k98Var != null) {
                    float f = k98Var.a.a;
                    androidx.compose.ui.semantics.f fVar5 = sa9.e;
                    if (ta9Var.b(fVar5)) {
                        l4VarM.q("android.widget.SeekBar");
                    } else {
                        l4VarM.q("android.widget.ProgressBar");
                    }
                    if (k98Var != k98.b) {
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, f, 0.0f));
                        if (l4VarM.i() == null) {
                            float f2 = f - 0.0f;
                            float fC = jg8.c(f2 == 0.0f ? 0.0f : 0.0f / f2, 0.0f, 1.0f);
                            if (fC == 0.0f) {
                                iD = 0;
                            } else {
                                if (fC == 1.0f) {
                                    iD = 100;
                                } else {
                                    i3 = 1;
                                    iD = jg8.d(m96.c(fC * 100.0f), 1, 99);
                                }
                                l4VarM.C(androidComposeView.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iD)));
                            }
                            i3 = 1;
                            l4VarM.C(androidComposeView.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iD)));
                        } else {
                            i3 = 1;
                        }
                    } else {
                        i3 = 1;
                        if (l4VarM.i() == null) {
                            l4VarM.C(androidComposeView.getContext().getResources().getString(R.string.in_progress));
                        }
                    }
                    if (ta9Var.a.containsKey(fVar5) && f6c.e(cVar2)) {
                        if (0.0f < (f < 0.0f ? 0.0f : f)) {
                            l4VarM.b(f4.k);
                        }
                        if (0.0f <= f) {
                            f = 0.0f;
                        }
                        if (0.0f > f) {
                            l4VarM.b(f4.l);
                        }
                    }
                } else {
                    i3 = 1;
                }
                al.a(l4VarM, cVar2);
                if (androidx.compose.ui.semantics.b.a(cVar2.f(), androidx.compose.ui.semantics.d.f) != null) {
                    j2b.c();
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                if (androidx.compose.ui.semantics.b.a(cVar2.f(), androidx.compose.ui.semantics.d.e) != null) {
                    List listE2 = cVar2.e(false);
                    int size2 = listE2.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        androidx.compose.ui.semantics.c cVar4 = (androidx.compose.ui.semantics.c) listE2.get(i9);
                        if (cVar4.f().b(androidx.compose.ui.semantics.d.t)) {
                            arrayList2.add(cVar4);
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    boolean zA = androidx.compose.ui.platform.accessibility.a.a(arrayList2);
                    l4VarM.s(j4.a(zA ? i3 : arrayList2.size(), zA ? arrayList2.size() : i3, 0, false));
                }
                androidx.compose.ui.platform.accessibility.a.b(l4VarM, cVar2);
                if (androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.m) != null) {
                    j2b.c();
                    return null;
                }
                if (androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.n) != null) {
                    j2b.c();
                    return null;
                }
                l4VarM.x((CharSequence) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.d));
                if (f6c.e(cVar2)) {
                    o3 o3Var8 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.k);
                    if (o3Var8 != null) {
                        l4VarM.b(new f4(262144, o3Var8.a));
                        Unit unit11 = Unit.a;
                    }
                    o3 o3Var9 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.l);
                    if (o3Var9 != null) {
                        l4VarM.b(new f4(524288, o3Var9.a));
                        Unit unit12 = Unit.a;
                    }
                    o3 o3Var10 = (o3) androidx.compose.ui.semantics.b.a(ta9Var, sa9.m);
                    if (o3Var10 != null) {
                        l4VarM.b(new f4(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, o3Var10.a));
                        Unit unit13 = Unit.a;
                    }
                    androidx.compose.ui.semantics.f fVar6 = sa9.o;
                    if (ta9Var.b(fVar6)) {
                        List list4 = (List) ta9Var.c(fVar6);
                        int size3 = list4.size();
                        int[] iArr = c.z;
                        if (size3 >= 32) {
                            j2b.h("Can't have more than 32 custom actions for one widget");
                            return null;
                        }
                        gr9 gr9Var2 = new gr9();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (gr9Var.b(i2)) {
                            Map map = (Map) gr9Var.c(i2);
                            ArrayList arrayList3 = new ArrayList(32);
                            for (int i10 = 0; i10 < 32; i10++) {
                                arrayList3.add(Integer.valueOf(iArr[i10]));
                            }
                            ArrayList arrayList4 = new ArrayList();
                            if (list4.size() > 0) {
                                if (list4.get(0) != null) {
                                    j2b.c();
                                    return null;
                                }
                                map.getClass();
                                throw null;
                            }
                            if (arrayList4.size() > 0) {
                                if (arrayList4.get(0) != null) {
                                    j2b.c();
                                    return null;
                                }
                                ((Number) arrayList3.get(0)).intValue();
                                throw null;
                            }
                        } else if (list4.size() > 0) {
                            list4.get(0).getClass();
                            j2b.c();
                            return null;
                        }
                        cVar.j.d(i2, gr9Var2);
                        gr9Var.d(i2, linkedHashMap);
                        return accessibilityNodeInfo;
                    }
                }
                return accessibilityNodeInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:189:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:194:0x0301  */
    /* JADX WARN: Code duplicated, block: B:197:0x030b  */
    /* JADX WARN: Code duplicated, block: B:199:0x030f  */
    /* JADX WARN: Code duplicated, block: B:281:0x042f  */
    /* JADX WARN: Code duplicated, block: B:284:0x0439  */
    /* JADX WARN: Code duplicated, block: B:286:0x044a  */
    /* JADX WARN: Code duplicated, block: B:287:0x0451  */
    /* JADX WARN: Code duplicated, block: B:290:0x045a  */
    /* JADX WARN: Code duplicated, block: B:292:0x0462  */
    /* JADX WARN: Code duplicated, block: B:294:0x0466  */
    /* JADX WARN: Code duplicated, block: B:297:0x0471  */
    /* JADX WARN: Code duplicated, block: B:298:0x047a  */
    /* JADX WARN: Code duplicated, block: B:300:0x0480  */
    /* JADX WARN: Code duplicated, block: B:302:0x0484  */
    /* JADX WARN: Code duplicated, block: B:305:0x0494  */
    /* JADX WARN: Code duplicated, block: B:306:0x049e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00d3 -> B:55:0x00d4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:55:0x00d4
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int r18, int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instruction units count: 1502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.b.performAction(int, int, android.os.Bundle):boolean");
    }
}
