package com.permissionx.guolindev.request;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import com.permissionx.guolindev.request.InvisibleFragment;
import defpackage.aa;
import defpackage.ca;
import defpackage.ch0;
import defpackage.i72;
import defpackage.jv8;
import defpackage.oc;
import defpackage.q31;
import defpackage.q55;
import defpackage.so7;
import defpackage.tg3;
import defpackage.y9;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/permissionx/guolindev/request/InvisibleFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "permissionx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InvisibleFragment extends Fragment {
    public final Handler a = new Handler(Looper.getMainLooper());
    public so7 b;
    public q31 c;
    public final ca d;
    public final ca e;
    public final ca f;
    public final ca g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ca f2434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ca f2435i;
    public final ca j;
    public final ca k;
    public final ca l;
    public final ca m;

    public InvisibleFragment() {
        final int i2 = 0;
        ca caVarRegisterForActivityResult = registerForActivityResult(new aa(i2), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i3 = i2;
                final int i4 = 1;
                final int i5 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i3) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i5, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i6 = i4;
                                Boolean bool2 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i6) {
                                    case 0:
                                        bool2.getClass();
                                        final boolean zBooleanValue = bool2.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i7 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i8 = i7;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i8) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool2.getClass();
                                        final boolean zBooleanValue2 = bool2.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i8 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i9 = i8;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i9) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i5));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i4));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i6 = i5;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i6) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i7 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i9 = i7;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i9) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i8 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i9 = i8;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i9) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult.getClass();
        this.d = caVarRegisterForActivityResult;
        final int i3 = 1;
        ca caVarRegisterForActivityResult2 = registerForActivityResult(new aa(i3), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i4 = i3;
                final int i5 = 1;
                final int i6 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i4) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i6, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i7 = i5;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i7) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i8 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i9 = i8;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i9) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i9 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i10 = i9;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i10) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i6));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i5));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i7 = i6;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i7) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i8 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i10 = i8;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i10) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i9 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i10 = i9;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i10) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult2.getClass();
        this.e = caVarRegisterForActivityResult2;
        final int i4 = 2;
        ca caVarRegisterForActivityResult3 = registerForActivityResult(new aa(i4), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i5 = i4;
                final int i6 = 1;
                final int i7 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i5) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i7, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i8 = i6;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i8) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i9 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i10 = i9;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i10) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i10 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i11 = i10;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i11) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i7));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i6));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i8 = i7;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i8) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i9 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i11 = i9;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i11) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i10 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i11 = i10;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i11) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult3.getClass();
        this.f = caVarRegisterForActivityResult3;
        final int i5 = 3;
        ca caVarRegisterForActivityResult4 = registerForActivityResult(new aa(i4), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i6 = i5;
                final int i7 = 1;
                final int i8 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i6) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i8, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i9 = i7;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i9) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i10 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i11 = i10;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i11) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i11 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i12 = i11;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i12) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i8));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i7));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i9 = i8;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i9) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i10 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i12 = i10;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i12) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i11 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i12 = i11;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i12) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult4.getClass();
        this.g = caVarRegisterForActivityResult4;
        final int i6 = 4;
        ca caVarRegisterForActivityResult5 = registerForActivityResult(new aa(i4), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i7 = i6;
                final int i8 = 1;
                final int i9 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i7) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i9, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i10 = i8;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i10) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i11 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i12 = i11;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i12) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i12 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i13 = i12;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i13) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i9));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i8));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i10 = i9;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i10) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i11 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i13 = i11;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i13) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i12 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i13 = i12;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i13) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult5.getClass();
        this.f2434h = caVarRegisterForActivityResult5;
        final int i7 = 5;
        ca caVarRegisterForActivityResult6 = registerForActivityResult(new aa(i4), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i8 = i7;
                final int i9 = 1;
                final int i10 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i8) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i10, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i11 = i9;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i11) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i12 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i13 = i12;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i13) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i13 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i14 = i13;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i14) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i10));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i9));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i11 = i10;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i11) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i12 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i14 = i12;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i14) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i13 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i14 = i13;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i14) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult6.getClass();
        this.f2435i = caVarRegisterForActivityResult6;
        final int i8 = 6;
        ca caVarRegisterForActivityResult7 = registerForActivityResult(new aa(i4), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i9 = i8;
                final int i10 = 1;
                final int i11 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i9) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i11, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i12 = i10;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i12) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i13 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i14 = i13;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i14) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i14 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i15 = i14;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i15) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i11));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i10));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i12 = i11;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i12) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i13 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i15 = i13;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i15) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i14 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i15 = i14;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i15) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult7.getClass();
        this.j = caVarRegisterForActivityResult7;
        final int i9 = 7;
        ca caVarRegisterForActivityResult8 = registerForActivityResult(new aa(i3), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i10 = i9;
                final int i11 = 1;
                final int i12 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i10) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i12, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i13 = i11;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i13) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i14 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i15 = i14;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i15) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i15 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i16 = i15;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i16) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i12));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i11));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i13 = i12;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i13) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i14 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i16 = i14;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i16) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i15 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i16 = i15;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i16) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult8.getClass();
        this.k = caVarRegisterForActivityResult8;
        final int i10 = 8;
        ca caVarRegisterForActivityResult9 = registerForActivityResult(new aa(i4), new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i11 = i10;
                final int i12 = 1;
                final int i13 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i11) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i13, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i14 = i12;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i14) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i15 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i16 = i15;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i16) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i16 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i17 = i16;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i17) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i13));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i12));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i14 = i13;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i14) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i15 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i17 = i15;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i17) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i16 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i17 = i16;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i17) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult9.getClass();
        this.l = caVarRegisterForActivityResult9;
        aa aaVar = new aa(i4);
        final int i11 = 9;
        ca caVarRegisterForActivityResult10 = registerForActivityResult(aaVar, new y9(this) { // from class: o55
            public final /* synthetic */ InvisibleFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i12 = i11;
                final int i13 = 1;
                final int i14 = 0;
                final InvisibleFragment invisibleFragment = this.b;
                switch (i12) {
                    case 0:
                        Map map = (Map) obj;
                        map.getClass();
                        invisibleFragment.m(new r55(i14, invisibleFragment, map));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        bool.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i15 = i13;
                                Boolean bool3 = bool;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i15) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i16 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i17 = i16;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i17) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i17 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i18 = i17;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i18) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 2:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i14));
                        return;
                    case 3:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, i13));
                        return;
                    case 4:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 7));
                        return;
                    case 5:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 4));
                        return;
                    case 6:
                        ((ActivityResult) obj).getClass();
                        invisibleFragment.m(new q55(invisibleFragment, 2));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        invisibleFragment.m(new Function0() { // from class: p55
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i15 = i14;
                                Boolean bool3 = bool2;
                                final InvisibleFragment invisibleFragment2 = invisibleFragment;
                                switch (i15) {
                                    case 0:
                                        bool3.getClass();
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i16 = 0;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i18 = i16;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue;
                                                    switch (i18) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        bool3.getClass();
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        if (invisibleFragment2.k()) {
                                            final int i17 = 1;
                                            invisibleFragment2.m(new Function0() { // from class: s55
                                                /* JADX WARN: Code duplicated, block: B:119:0x016c  */
                                                /* JADX WARN: Code duplicated, block: B:121:0x0170  */
                                                /* JADX WARN: Code duplicated, block: B:124:0x0178  */
                                                /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
                                                /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
                                                /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    q31 q31Var;
                                                    q31 q31Var2;
                                                    int i18 = i17;
                                                    InvisibleFragment invisibleFragment3 = invisibleFragment2;
                                                    boolean z = zBooleanValue2;
                                                    switch (i18) {
                                                        case 0:
                                                            if (z) {
                                                                so7 so7Var = invisibleFragment3.b;
                                                                if (so7Var == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var.f4137h.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var2 = invisibleFragment3.b;
                                                                if (so7Var2 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var2.f4138i.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var3 = invisibleFragment3.b;
                                                                if (so7Var3 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var3.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                q31 q31Var3 = invisibleFragment3.c;
                                                                if (q31Var3 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                so7 so7Var4 = invisibleFragment3.b;
                                                                if (so7Var4 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var4.o != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var5 = invisibleFragment3.b;
                                                                    if (so7Var5 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var = so7Var5.o;
                                                                    tg3Var.getClass();
                                                                    q31 q31Var4 = invisibleFragment3.c;
                                                                    if (q31Var4 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var.a(((ch0) q31Var4).c, arrayList);
                                                                } else if (so7Var4.p == null || zShouldShowRequestPermissionRationale) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    so7 so7Var6 = invisibleFragment3.b;
                                                                    if (so7Var6 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var = so7Var6.p;
                                                                    rx3Var.getClass();
                                                                    q31 q31Var5 = invisibleFragment3.c;
                                                                    if (q31Var5 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var.c(((ch0) q31Var5).d, arrayList2);
                                                                }
                                                                so7 so7Var7 = invisibleFragment3.b;
                                                                if (so7Var7 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var7.f) {
                                                                    q31Var = invisibleFragment3.c;
                                                                    if (q31Var != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                        default:
                                                            if (z) {
                                                                so7 so7Var8 = invisibleFragment3.b;
                                                                if (so7Var8 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var8.f4137h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var9 = invisibleFragment3.b;
                                                                if (so7Var9 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var9.f4138i.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var10 = invisibleFragment3.b;
                                                                if (so7Var10 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                so7Var10.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                q31 q31Var6 = invisibleFragment3.c;
                                                                if (q31Var6 == null) {
                                                                    Intrinsics.h("task");
                                                                    throw null;
                                                                }
                                                                ((ch0) q31Var6).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = invisibleFragment3.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                so7 so7Var11 = invisibleFragment3.b;
                                                                if (so7Var11 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (so7Var11.o != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var12 = invisibleFragment3.b;
                                                                    if (so7Var12 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    tg3 tg3Var2 = so7Var12.o;
                                                                    tg3Var2.getClass();
                                                                    q31 q31Var7 = invisibleFragment3.c;
                                                                    if (q31Var7 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    tg3Var2.a(((ch0) q31Var7).c, arrayList3);
                                                                } else if (so7Var11.p == null || zShouldShowRequestPermissionRationale2) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    so7 so7Var13 = invisibleFragment3.b;
                                                                    if (so7Var13 == null) {
                                                                        Intrinsics.h("pb");
                                                                        throw null;
                                                                    }
                                                                    rx3 rx3Var2 = so7Var13.p;
                                                                    rx3Var2.getClass();
                                                                    q31 q31Var8 = invisibleFragment3.c;
                                                                    if (q31Var8 == null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    rx3Var2.c(((ch0) q31Var8).d, arrayList4);
                                                                }
                                                                so7 so7Var14 = invisibleFragment3.b;
                                                                if (so7Var14 == null) {
                                                                    Intrinsics.h("pb");
                                                                    throw null;
                                                                }
                                                                if (!so7Var14.f) {
                                                                    q31Var2 = invisibleFragment3.c;
                                                                    if (q31Var2 != null) {
                                                                        Intrinsics.h("task");
                                                                        throw null;
                                                                    }
                                                                    ((ch0) q31Var2).b();
                                                                }
                                                            }
                                                            return Unit.a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    case 8:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var = invisibleFragment.c;
                            if (q31Var == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var = invisibleFragment.b;
                            if (so7Var != null) {
                                q31Var.a(new ArrayList(so7Var.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                    default:
                        ((ActivityResult) obj).getClass();
                        if (invisibleFragment.k()) {
                            q31 q31Var2 = invisibleFragment.c;
                            if (q31Var2 == null) {
                                Intrinsics.h("task");
                                throw null;
                            }
                            so7 so7Var2 = invisibleFragment.b;
                            if (so7Var2 != null) {
                                q31Var2.a(new ArrayList(so7Var2.m));
                                return;
                            } else {
                                Intrinsics.h("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        caVarRegisterForActivityResult10.getClass();
        this.m = caVarRegisterForActivityResult10;
    }

    public static Unit h(InvisibleFragment invisibleFragment) {
        if (Build.VERSION.SDK_INT < 26) {
            q31 q31Var = invisibleFragment.c;
            if (q31Var == null) {
                Intrinsics.h("task");
                throw null;
            }
            ((ch0) q31Var).b();
        } else if (invisibleFragment.requireActivity().getPackageManager().canRequestPackageInstalls()) {
            q31 q31Var2 = invisibleFragment.c;
            if (q31Var2 == null) {
                Intrinsics.h("task");
                throw null;
            }
            ((ch0) q31Var2).b();
        } else {
            so7 so7Var = invisibleFragment.b;
            if (so7Var == null) {
                Intrinsics.h("pb");
                throw null;
            }
            tg3 tg3Var = so7Var.o;
            if (tg3Var != null) {
                q31 q31Var3 = invisibleFragment.c;
                if (q31Var3 == null) {
                    Intrinsics.h("task");
                    throw null;
                }
                tg3Var.a(((ch0) q31Var3).c, a.b("android.permission.REQUEST_INSTALL_PACKAGES"));
            }
        }
        return Unit.a;
    }

    public static Unit j(InvisibleFragment invisibleFragment) {
        if (Build.VERSION.SDK_INT < 30) {
            q31 q31Var = invisibleFragment.c;
            if (q31Var == null) {
                Intrinsics.h("task");
                throw null;
            }
            ((ch0) q31Var).b();
        } else if (Environment.isExternalStorageManager()) {
            q31 q31Var2 = invisibleFragment.c;
            if (q31Var2 == null) {
                Intrinsics.h("task");
                throw null;
            }
            ((ch0) q31Var2).b();
        } else {
            so7 so7Var = invisibleFragment.b;
            if (so7Var == null) {
                Intrinsics.h("pb");
                throw null;
            }
            tg3 tg3Var = so7Var.o;
            if (tg3Var != null) {
                q31 q31Var3 = invisibleFragment.c;
                if (q31Var3 == null) {
                    Intrinsics.h("task");
                    throw null;
                }
                tg3Var.a(((ch0) q31Var3).c, a.b("android.permission.MANAGE_EXTERNAL_STORAGE"));
            }
        }
        return Unit.a;
    }

    public final boolean k() {
        return (this.b == null || this.c == null || getContext() == null) ? false : true;
    }

    public final void l() {
        if (k()) {
            if (Settings.canDrawOverlays(requireContext())) {
                q31 q31Var = this.c;
                if (q31Var != null) {
                    ((ch0) q31Var).b();
                    return;
                } else {
                    Intrinsics.h("task");
                    throw null;
                }
            }
            so7 so7Var = this.b;
            if (so7Var == null) {
                Intrinsics.h("pb");
                throw null;
            }
            tg3 tg3Var = so7Var.o;
            if (tg3Var == null) {
                return;
            }
            if (so7Var == null) {
                Intrinsics.h("pb");
                throw null;
            }
            tg3Var.getClass();
            q31 q31Var2 = this.c;
            if (q31Var2 != null) {
                tg3Var.a(((ch0) q31Var2).c, a.b("android.permission.SYSTEM_ALERT_WINDOW"));
            } else {
                Intrinsics.h("task");
                throw null;
            }
        }
    }

    public final void m(Function0 function0) {
        this.a.post(new oc(16, function0));
    }

    public final void n(so7 so7Var, jv8 jv8Var) {
        this.b = so7Var;
        this.c = jv8Var;
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            if (k()) {
                m(new q55(this, 6));
                return;
            }
            return;
        }
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(Uri.parse("package:" + requireActivity().getPackageName()));
        if (intent.resolveActivity(requireActivity().getPackageManager()) == null) {
            intent = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
        }
        this.f2434h.b(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (k()) {
            so7 so7Var = this.b;
            if (so7Var == null) {
                Intrinsics.h("pb");
                throw null;
            }
            i72 i72Var = so7Var.c;
            if (i72Var == null || !i72Var.isShowing()) {
                return;
            }
            i72Var.dismiss();
        }
    }
}
