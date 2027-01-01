package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.newleaf.app.android.victor.R;
import defpackage.bl;
import defpackage.bxb;
import defpackage.cl;
import defpackage.f6c;
import defpackage.gr9;
import defpackage.gz6;
import defpackage.in7;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.l79;
import defpackage.mz8;
import defpackage.o3;
import defpackage.r3;
import defpackage.r32;
import defpackage.sa2;
import defpackage.sa9;
import defpackage.saa;
import defpackage.so;
import defpackage.ta9;
import defpackage.u44;
import defpackage.ua9;
import defpackage.va9;
import defpackage.vc7;
import defpackage.wa9;
import defpackage.x44;
import defpackage.xa9;
import defpackage.xy;
import defpackage.yy;
import defpackage.zk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends r3 {
    public static final int[] z = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public final AndroidComposeView d;
    public int e = Integer.MIN_VALUE;
    public final AccessibilityManager f;
    public final Handler g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gz6 f157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f158i;
    public final gr9 j;
    public final gr9 k;
    public int l;
    public Integer m;
    public final yy n;
    public final kotlinx.coroutines.channels.a o;
    public boolean p;
    public bl q;
    public Map r;
    public final yy s;
    public final LinkedHashMap t;
    public cl u;
    public boolean v;
    public final a w;
    public final ArrayList x;
    public final Function1 y;

    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.platform.a] */
    public c(AndroidComposeView androidComposeView) {
        this.d = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        if (systemService == null) {
            j2b.o("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            throw null;
        }
        this.f = (AccessibilityManager) systemService;
        this.g = new Handler(Looper.getMainLooper());
        this.f157h = new gz6(new b(this), 2);
        this.f158i = Integer.MIN_VALUE;
        this.j = new gr9();
        this.k = new gr9();
        this.l = -1;
        this.n = new yy(0);
        this.o = r32.a(-1, 6, null);
        this.p = true;
        this.r = kotlin.collections.b.d();
        this.s = new yy(0);
        this.t = new LinkedHashMap();
        this.u = new cl(androidComposeView.getSemanticsOwner().a(), kotlin.collections.b.d());
        androidComposeView.addOnAttachStateChangeListener(new zk(this, 0));
        this.w = new Runnable() { // from class: androidx.compose.ui.platform.a
            /* JADX WARN: Code duplicated, block: B:100:0x0259  */
            /* JADX WARN: Code duplicated, block: B:103:0x0266 A[LOOP:2: B:98:0x0255->B:103:0x0266, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:108:0x0274  */
            /* JADX WARN: Code duplicated, block: B:111:0x0288 A[LOOP:3: B:106:0x0270->B:111:0x0288, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:115:0x02c6  */
            /* JADX WARN: Code duplicated, block: B:116:0x02e9  */
            /* JADX WARN: Code duplicated, block: B:120:0x0301  */
            /* JADX WARN: Code duplicated, block: B:125:0x034f  */
            /* JADX WARN: Code duplicated, block: B:127:0x0360  */
            /* JADX WARN: Code duplicated, block: B:128:0x0362  */
            /* JADX WARN: Code duplicated, block: B:132:0x037c  */
            /* JADX WARN: Code duplicated, block: B:134:0x0384  */
            /* JADX WARN: Code duplicated, block: B:137:0x038e  */
            /* JADX WARN: Code duplicated, block: B:142:0x03a6  */
            /* JADX WARN: Code duplicated, block: B:146:0x03b4  */
            /* JADX WARN: Code duplicated, block: B:148:0x03bc  */
            /* JADX WARN: Code duplicated, block: B:149:0x03ca  */
            /* JADX WARN: Code duplicated, block: B:153:0x03dc  */
            /* JADX WARN: Code duplicated, block: B:159:0x03fd  */
            /* JADX WARN: Code duplicated, block: B:161:0x0408  */
            /* JADX WARN: Code duplicated, block: B:163:0x040e  */
            /* JADX WARN: Code duplicated, block: B:167:0x0418  */
            /* JADX WARN: Code duplicated, block: B:173:0x043e  */
            /* JADX WARN: Code duplicated, block: B:178:0x045c  */
            /* JADX WARN: Code duplicated, block: B:180:0x0462  */
            /* JADX WARN: Code duplicated, block: B:183:0x0471  */
            /* JADX WARN: Code duplicated, block: B:186:0x0476  */
            /* JADX WARN: Code duplicated, block: B:189:0x0485  */
            /* JADX WARN: Code duplicated, block: B:197:0x0494  */
            /* JADX WARN: Code duplicated, block: B:202:0x04ab  */
            /* JADX WARN: Code duplicated, block: B:246:0x0102 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:247:0x0215 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:248:0x03a2 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:249:0x039e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:250:0x03d6 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:251:0x0432 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:252:0x0426 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:253:0x04a5 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:258:0x0454 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:259:0x0446 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:260:0x036a A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:261:0x0200 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:262:0x03ae A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:263:0x0225 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:264:0x03f2 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:266:0x00ee A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:267:0x011a A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:268:0x041a A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:269:0x0139 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:270:0x0160 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:271:0x02f9 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:272:0x03e4 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:277:0x026d A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:278:0x026f A[EDGE_INSN: B:278:0x026f->B:105:0x026f BREAK  A[LOOP:2: B:98:0x0255->B:103:0x0266], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:279:0x028b A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:280:0x028d A[EDGE_INSN: B:280:0x028d->B:113:0x028d BREAK  A[LOOP:3: B:106:0x0270->B:111:0x0288], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:31:0x00e0  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
            /* JADX WARN: Code duplicated, block: B:40:0x0108  */
            /* JADX WARN: Code duplicated, block: B:42:0x0110  */
            /* JADX WARN: Code duplicated, block: B:43:0x0112  */
            /* JADX WARN: Code duplicated, block: B:46:0x012d  */
            /* JADX WARN: Code duplicated, block: B:50:0x0155  */
            /* JADX WARN: Code duplicated, block: B:54:0x016e  */
            /* JADX WARN: Code duplicated, block: B:55:0x0174  */
            /* JADX WARN: Code duplicated, block: B:59:0x0188  */
            /* JADX WARN: Code duplicated, block: B:61:0x01a6  */
            /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
            /* JADX WARN: Code duplicated, block: B:65:0x01bb  */
            /* JADX WARN: Code duplicated, block: B:66:0x01c0  */
            /* JADX WARN: Code duplicated, block: B:68:0x01c4  */
            /* JADX WARN: Code duplicated, block: B:70:0x01cb  */
            /* JADX WARN: Code duplicated, block: B:72:0x01d7  */
            /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
            /* JADX WARN: Code duplicated, block: B:78:0x020e  */
            /* JADX WARN: Code duplicated, block: B:81:0x021b  */
            /* JADX WARN: Code duplicated, block: B:85:0x022d  */
            /* JADX WARN: Code duplicated, block: B:88:0x0236  */
            /* JADX WARN: Code duplicated, block: B:92:0x0241  */
            /* JADX WARN: Code duplicated, block: B:95:0x024f  */
            /* JADX WARN: Code duplicated, block: B:96:0x0251  */
            @Override // java.lang.Runnable
            public final void run() {
                ta9 ta9Var;
                int i2;
                l79 l79Var;
                boolean z2;
                androidx.compose.ui.semantics.f fVar;
                androidx.compose.ui.semantics.f fVar2;
                Object value;
                String str;
                boolean zB;
                AndroidComposeView androidComposeView2;
                Map map;
                androidx.compose.ui.semantics.f fVar3;
                mz8 mz8Var;
                AccessibilityEvent accessibilityEventM;
                List list;
                String strW;
                List list2;
                String strW2;
                int iU;
                Object value2;
                androidx.compose.ui.semantics.f fVar4;
                String str2;
                CharSequence charSequence;
                CharSequence charSequence2;
                int length;
                int length2;
                int i3;
                androidx.compose.ui.semantics.c cVar;
                int i4;
                int i5;
                int i6;
                int i7;
                int i8;
                ta9 ta9Var2;
                androidx.compose.ui.semantics.f fVar5;
                so soVar;
                String str3;
                boolean zB2;
                l79 l79VarL;
                Object value3;
                int i9;
                androidx.compose.ui.semantics.f fVar6;
                List list3;
                List list4;
                LinkedHashSet linkedHashSet;
                LinkedHashSet linkedHashSet2;
                Object value4;
                o3 o3Var;
                Object objA;
                boolean z3;
                x44 x44Var;
                c cVar2 = this.a;
                AndroidComposeView androidComposeView3 = cVar2.d;
                androidComposeView3.k(true);
                LinkedHashMap linkedHashMap = cVar2.t;
                cVar2.A(androidComposeView3.getSemanticsOwner().a(), cVar2.u);
                Map mapQ = cVar2.q();
                Integer num = 64;
                mapQ.getClass();
                ArrayList arrayList = cVar2.x;
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                Iterator it = mapQ.keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    cl clVar = (cl) linkedHashMap.get(Integer.valueOf(iIntValue));
                    if (clVar != null) {
                        ta9 ta9Var3 = clVar.a;
                        wa9 wa9Var = (wa9) mapQ.get(Integer.valueOf(iIntValue));
                        androidx.compose.ui.semantics.c cVar3 = wa9Var != null ? wa9Var.a : null;
                        cVar3.getClass();
                        ta9<Map.Entry> ta9Var4 = cVar3.e;
                        int i10 = cVar3.f;
                        boolean z4 = false;
                        for (Map.Entry entry : ta9Var4) {
                            Object key = entry.getKey();
                            androidx.compose.ui.semantics.f fVar7 = androidx.compose.ui.semantics.d.m;
                            if (Intrinsics.b(key, fVar7)) {
                                i2 = i10;
                            } else {
                                i2 = i10;
                                if (!Intrinsics.b(entry.getKey(), androidx.compose.ui.semantics.d.n)) {
                                    z2 = false;
                                }
                                if (z2 || !Intrinsics.b(entry.getValue(), androidx.compose.ui.semantics.b.a(ta9Var3, (androidx.compose.ui.semantics.f) entry.getKey()))) {
                                    fVar = (androidx.compose.ui.semantics.f) entry.getKey();
                                    fVar2 = androidx.compose.ui.semantics.d.d;
                                    if (Intrinsics.b(fVar, fVar2)) {
                                        value = entry.getValue();
                                        if (value == null) {
                                            j2b.o("null cannot be cast to non-null type kotlin.String");
                                            return;
                                        } else {
                                            str = (String) value;
                                            if (ta9Var3.b(fVar2)) {
                                                cVar2.y(iIntValue, 8, str);
                                            }
                                        }
                                    } else {
                                        if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.b)) {
                                            zB = true;
                                        } else {
                                            zB = Intrinsics.b(fVar, androidx.compose.ui.semantics.d.u);
                                        }
                                        if (zB) {
                                            c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                            c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                        } else {
                                            androidComposeView2 = androidComposeView3;
                                            if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.c)) {
                                                c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                                c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                            } else {
                                                fVar3 = androidx.compose.ui.semantics.d.t;
                                                if (Intrinsics.b(fVar, fVar3)) {
                                                    mz8Var = (mz8) androidx.compose.ui.semantics.b.a(cVar3.f(), androidx.compose.ui.semantics.d.o);
                                                    if (mz8Var != null || mz8Var.a != 4) {
                                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                                    } else if (Intrinsics.b(androidx.compose.ui.semantics.b.a(cVar3.f(), fVar3), Boolean.TRUE)) {
                                                        accessibilityEventM = cVar2.m(cVar2.u(iIntValue), 4);
                                                        androidx.compose.ui.semantics.c cVar4 = new androidx.compose.ui.semantics.c(cVar3.a, true);
                                                        list = (List) androidx.compose.ui.semantics.b.a(cVar4.f(), androidx.compose.ui.semantics.d.a);
                                                        if (list != null) {
                                                            strW = bxb.w(list);
                                                        } else {
                                                            strW = null;
                                                        }
                                                        list2 = (List) androidx.compose.ui.semantics.b.a(cVar4.f(), androidx.compose.ui.semantics.d.q);
                                                        if (list2 != null) {
                                                            strW2 = bxb.w(list2);
                                                        } else {
                                                            strW2 = null;
                                                        }
                                                        if (strW != null) {
                                                            accessibilityEventM.setContentDescription(strW);
                                                            Unit unit = Unit.a;
                                                        }
                                                        if (strW2 != null) {
                                                            accessibilityEventM.getText().add(strW2);
                                                        }
                                                        cVar2.v(accessibilityEventM);
                                                    } else {
                                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                                    }
                                                } else if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.a)) {
                                                    iU = cVar2.u(iIntValue);
                                                    value2 = entry.getValue();
                                                    if (value2 == null) {
                                                        j2b.o("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        return;
                                                    }
                                                    cVar2.w(iU, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 4, (List) value2);
                                                } else {
                                                    fVar4 = androidx.compose.ui.semantics.d.r;
                                                    str2 = "";
                                                    if (Intrinsics.b(fVar, fVar4)) {
                                                        if (ta9Var4.b(sa9.g)) {
                                                            charSequence = (so) androidx.compose.ui.semantics.b.a(ta9Var3, fVar4);
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            charSequence2 = (so) androidx.compose.ui.semantics.b.a(ta9Var4, fVar4);
                                                            if (charSequence2 == null) {
                                                                charSequence2 = "";
                                                            }
                                                            length = charSequence.length();
                                                            length2 = charSequence2.length();
                                                            ta9 ta9Var5 = ta9Var3;
                                                            if (length > length2) {
                                                                i3 = length2;
                                                            } else {
                                                                i3 = length;
                                                            }
                                                            cVar = cVar3;
                                                            i4 = 0;
                                                            while (true) {
                                                                i5 = i3;
                                                                if (i4 >= i3) {
                                                                    i6 = length;
                                                                    break;
                                                                }
                                                                i6 = length;
                                                                if (charSequence.charAt(i4) != charSequence2.charAt(i4)) {
                                                                    break;
                                                                }
                                                                i4++;
                                                                i3 = i5;
                                                                length = i6;
                                                            }
                                                            i7 = 0;
                                                            while (true) {
                                                                if (i7 >= i5 - i4) {
                                                                    i8 = i7;
                                                                    break;
                                                                }
                                                                i8 = i7;
                                                                if (charSequence.charAt((i6 - 1) - i7) != charSequence2.charAt((length2 - 1) - i8)) {
                                                                    break;
                                                                } else {
                                                                    i7 = i8 + 1;
                                                                }
                                                            }
                                                            map = mapQ;
                                                            AccessibilityEvent accessibilityEventM2 = cVar2.m(cVar2.u(iIntValue), 16);
                                                            accessibilityEventM2.setFromIndex(i4);
                                                            accessibilityEventM2.setRemovedCount((i6 - i8) - i4);
                                                            accessibilityEventM2.setAddedCount((length2 - i8) - i4);
                                                            accessibilityEventM2.setBeforeText(charSequence);
                                                            accessibilityEventM2.getText().add(c.D(charSequence2));
                                                            cVar2.v(accessibilityEventM2);
                                                            iIntValue = iIntValue;
                                                            i10 = i2;
                                                            ta9Var3 = ta9Var5;
                                                            cVar3 = cVar;
                                                        } else {
                                                            map = mapQ;
                                                            c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 2, 8);
                                                            iIntValue = iIntValue;
                                                            num = num;
                                                            i10 = i2;
                                                            ta9Var3 = ta9Var3;
                                                        }
                                                        i10 = i10;
                                                        iIntValue = iIntValue;
                                                        ta9Var3 = ta9Var3;
                                                        num = num;
                                                        androidComposeView3 = androidComposeView2;
                                                        mapQ = map;
                                                    } else {
                                                        ta9Var2 = ta9Var3;
                                                        cVar = cVar3;
                                                        map = mapQ;
                                                        fVar5 = androidx.compose.ui.semantics.d.s;
                                                        if (Intrinsics.b(fVar, fVar5)) {
                                                            soVar = (so) androidx.compose.ui.semantics.b.a(ta9Var4, fVar4);
                                                            if (soVar != null && (str3 = soVar.a) != null) {
                                                                str2 = str3;
                                                            }
                                                            long j = ((saa) ta9Var4.c(fVar5)).a;
                                                            int i11 = iIntValue;
                                                            iIntValue = i11;
                                                            int i12 = i2;
                                                            ta9Var3 = ta9Var2;
                                                            cVar2.v(cVar2.n(cVar2.u(i11), Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) (j & 4294967295L)), Integer.valueOf(str2.length()), (String) c.D(str2)));
                                                            cVar2.z(i12);
                                                            i10 = i12;
                                                            cVar3 = cVar;
                                                            i10 = i10;
                                                            iIntValue = iIntValue;
                                                            ta9Var3 = ta9Var3;
                                                            num = num;
                                                            androidComposeView3 = androidComposeView2;
                                                            mapQ = map;
                                                        } else {
                                                            iIntValue = iIntValue;
                                                            num = num;
                                                            i10 = i2;
                                                            ta9Var3 = ta9Var2;
                                                            cVar3 = cVar;
                                                            if (Intrinsics.b(fVar, fVar7)) {
                                                                zB2 = true;
                                                            } else {
                                                                zB2 = Intrinsics.b(fVar, androidx.compose.ui.semantics.d.n);
                                                            }
                                                            if (zB2) {
                                                                cVar2.t(cVar3.g);
                                                                l79VarL = f6c.l(iIntValue, arrayList);
                                                                l79VarL.getClass();
                                                                if (androidx.compose.ui.semantics.b.a(ta9Var4, fVar7) != null) {
                                                                    j2b.c();
                                                                    return;
                                                                } else if (androidx.compose.ui.semantics.b.a(ta9Var4, androidx.compose.ui.semantics.d.n) != null) {
                                                                    j2b.c();
                                                                    return;
                                                                } else if (l79VarL.b.contains(l79VarL)) {
                                                                    androidComposeView2.getSnapshotObserver().b(l79VarL, cVar2.y, new AndroidComposeViewAccessibilityDelegateCompat$sendScrollEventIfNeeded$1(l79VarL, cVar2));
                                                                }
                                                            } else if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.k)) {
                                                                value3 = entry.getValue();
                                                                if (value3 == null) {
                                                                    j2b.o("null cannot be cast to non-null type kotlin.Boolean");
                                                                    return;
                                                                }
                                                                if (((Boolean) value3).booleanValue()) {
                                                                    i9 = 8;
                                                                    cVar2.v(cVar2.m(cVar2.u(i10), 8));
                                                                } else {
                                                                    i9 = 8;
                                                                }
                                                                c.x(cVar2, cVar2.u(i10), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, i9);
                                                            } else {
                                                                fVar6 = sa9.o;
                                                                if (Intrinsics.b(fVar, fVar6)) {
                                                                    list3 = (List) ta9Var4.c(fVar6);
                                                                    list4 = (List) androidx.compose.ui.semantics.b.a(ta9Var3, fVar6);
                                                                    if (list4 != null) {
                                                                        linkedHashSet = new LinkedHashSet();
                                                                        if (list3.size() > 0) {
                                                                            list3.get(0).getClass();
                                                                            j2b.c();
                                                                            return;
                                                                        }
                                                                        linkedHashSet2 = new LinkedHashSet();
                                                                        if (list4.size() > 0) {
                                                                            list4.get(0).getClass();
                                                                            j2b.c();
                                                                            return;
                                                                        } else if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                            z4 = true;
                                                                        } else {
                                                                            z4 = false;
                                                                        }
                                                                    } else if (!list3.isEmpty()) {
                                                                        i10 = i10;
                                                                        iIntValue = iIntValue;
                                                                        ta9Var3 = ta9Var3;
                                                                        num = num;
                                                                        androidComposeView3 = androidComposeView2;
                                                                        mapQ = map;
                                                                        z4 = true;
                                                                    }
                                                                } else {
                                                                    if (entry.getValue() instanceof o3) {
                                                                        value4 = entry.getValue();
                                                                        if (value4 == null) {
                                                                            j2b.o("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            return;
                                                                        }
                                                                        o3Var = (o3) value4;
                                                                        objA = androidx.compose.ui.semantics.b.a(ta9Var3, (androidx.compose.ui.semantics.f) entry.getKey());
                                                                        if (o3Var != objA) {
                                                                            if (objA instanceof o3) {
                                                                                String str4 = o3Var.a;
                                                                                o3 o3Var2 = (o3) objA;
                                                                                x44 x44Var2 = o3Var2.b;
                                                                                z3 = Intrinsics.b(str4, o3Var2.a) && ((x44Var = o3Var.b) != null || x44Var2 == null) && (x44Var == null || x44Var2 != null);
                                                                            }
                                                                        }
                                                                        z4 = !z3;
                                                                    } else {
                                                                        z4 = true;
                                                                    }
                                                                    androidComposeView3 = androidComposeView2;
                                                                    mapQ = map;
                                                                }
                                                            }
                                                            i10 = i10;
                                                            iIntValue = iIntValue;
                                                            ta9Var3 = ta9Var3;
                                                            num = num;
                                                            androidComposeView3 = androidComposeView2;
                                                            mapQ = map;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = iIntValue;
                                            map = mapQ;
                                            num = num;
                                            i10 = i2;
                                            ta9Var3 = ta9Var3;
                                            i10 = i10;
                                            iIntValue = iIntValue;
                                            ta9Var3 = ta9Var3;
                                            num = num;
                                            androidComposeView3 = androidComposeView2;
                                            mapQ = map;
                                        }
                                    }
                                }
                                androidComposeView2 = androidComposeView3;
                                map = mapQ;
                                num = num;
                                iIntValue = iIntValue;
                                ta9Var3 = ta9Var3;
                                i10 = i2;
                                i10 = i10;
                                iIntValue = iIntValue;
                                ta9Var3 = ta9Var3;
                                num = num;
                                androidComposeView3 = androidComposeView2;
                                mapQ = map;
                            }
                            l79 l79VarL2 = f6c.l(iIntValue, arrayList2);
                            if (l79VarL2 != null) {
                                l79Var = l79VarL2;
                                z2 = false;
                            } else {
                                l79Var = new l79(iIntValue, arrayList);
                                z2 = true;
                            }
                            arrayList.add(l79Var);
                            if (z2) {
                                fVar = (androidx.compose.ui.semantics.f) entry.getKey();
                                fVar2 = androidx.compose.ui.semantics.d.d;
                                if (Intrinsics.b(fVar, fVar2)) {
                                    value = entry.getValue();
                                    if (value == null) {
                                        j2b.o("null cannot be cast to non-null type kotlin.String");
                                        return;
                                    } else {
                                        str = (String) value;
                                        if (ta9Var3.b(fVar2)) {
                                            cVar2.y(iIntValue, 8, str);
                                        }
                                    }
                                } else {
                                    if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.b)) {
                                        zB = true;
                                    } else {
                                        zB = Intrinsics.b(fVar, androidx.compose.ui.semantics.d.u);
                                    }
                                    if (zB) {
                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                    } else {
                                        androidComposeView2 = androidComposeView3;
                                        if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.c)) {
                                            c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                            c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                        } else {
                                            fVar3 = androidx.compose.ui.semantics.d.t;
                                            if (Intrinsics.b(fVar, fVar3)) {
                                                mz8Var = (mz8) androidx.compose.ui.semantics.b.a(cVar3.f(), androidx.compose.ui.semantics.d.o);
                                                if (mz8Var != null) {
                                                    c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                                    c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                                } else if (Intrinsics.b(androidx.compose.ui.semantics.b.a(cVar3.f(), fVar3), Boolean.TRUE)) {
                                                    accessibilityEventM = cVar2.m(cVar2.u(iIntValue), 4);
                                                    androidx.compose.ui.semantics.c cVar5 = new androidx.compose.ui.semantics.c(cVar3.a, true);
                                                    list = (List) androidx.compose.ui.semantics.b.a(cVar5.f(), androidx.compose.ui.semantics.d.a);
                                                    if (list != null) {
                                                        strW = bxb.w(list);
                                                    } else {
                                                        strW = null;
                                                    }
                                                    list2 = (List) androidx.compose.ui.semantics.b.a(cVar5.f(), androidx.compose.ui.semantics.d.q);
                                                    if (list2 != null) {
                                                        strW2 = bxb.w(list2);
                                                    } else {
                                                        strW2 = null;
                                                    }
                                                    if (strW != null) {
                                                        accessibilityEventM.setContentDescription(strW);
                                                        Unit unit2 = Unit.a;
                                                    }
                                                    if (strW2 != null) {
                                                        accessibilityEventM.getText().add(strW2);
                                                    }
                                                    cVar2.v(accessibilityEventM);
                                                } else {
                                                    c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                                }
                                            } else if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.a)) {
                                                iU = cVar2.u(iIntValue);
                                                value2 = entry.getValue();
                                                if (value2 == null) {
                                                    j2b.o("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                    return;
                                                }
                                                cVar2.w(iU, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 4, (List) value2);
                                            } else {
                                                fVar4 = androidx.compose.ui.semantics.d.r;
                                                str2 = "";
                                                if (Intrinsics.b(fVar, fVar4)) {
                                                    if (ta9Var4.b(sa9.g)) {
                                                        charSequence = (so) androidx.compose.ui.semantics.b.a(ta9Var3, fVar4);
                                                        if (charSequence == null) {
                                                            charSequence = "";
                                                        }
                                                        charSequence2 = (so) androidx.compose.ui.semantics.b.a(ta9Var4, fVar4);
                                                        if (charSequence2 == null) {
                                                            charSequence2 = "";
                                                        }
                                                        length = charSequence.length();
                                                        length2 = charSequence2.length();
                                                        ta9 ta9Var6 = ta9Var3;
                                                        if (length > length2) {
                                                            i3 = length2;
                                                        } else {
                                                            i3 = length;
                                                        }
                                                        cVar = cVar3;
                                                        i4 = 0;
                                                        while (true) {
                                                            i5 = i3;
                                                            if (i4 >= i3) {
                                                                i6 = length;
                                                                break;
                                                            }
                                                            i6 = length;
                                                            if (charSequence.charAt(i4) != charSequence2.charAt(i4)) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i4++;
                                                                i3 = i5;
                                                                length = i6;
                                                            }
                                                        }
                                                        i7 = 0;
                                                        while (true) {
                                                            if (i7 >= i5 - i4) {
                                                                i8 = i7;
                                                                break;
                                                            }
                                                            i8 = i7;
                                                            if (charSequence.charAt((i6 - 1) - i7) != charSequence2.charAt((length2 - 1) - i8)) {
                                                                break;
                                                                break;
                                                            }
                                                            i7 = i8 + 1;
                                                        }
                                                        map = mapQ;
                                                        AccessibilityEvent accessibilityEventM3 = cVar2.m(cVar2.u(iIntValue), 16);
                                                        accessibilityEventM3.setFromIndex(i4);
                                                        accessibilityEventM3.setRemovedCount((i6 - i8) - i4);
                                                        accessibilityEventM3.setAddedCount((length2 - i8) - i4);
                                                        accessibilityEventM3.setBeforeText(charSequence);
                                                        accessibilityEventM3.getText().add(c.D(charSequence2));
                                                        cVar2.v(accessibilityEventM3);
                                                        iIntValue = iIntValue;
                                                        i10 = i2;
                                                        ta9Var3 = ta9Var6;
                                                        cVar3 = cVar;
                                                    } else {
                                                        map = mapQ;
                                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 2, 8);
                                                        iIntValue = iIntValue;
                                                        num = num;
                                                        i10 = i2;
                                                        ta9Var3 = ta9Var3;
                                                    }
                                                    i10 = i10;
                                                    iIntValue = iIntValue;
                                                    ta9Var3 = ta9Var3;
                                                    num = num;
                                                    androidComposeView3 = androidComposeView2;
                                                    mapQ = map;
                                                } else {
                                                    ta9Var2 = ta9Var3;
                                                    cVar = cVar3;
                                                    map = mapQ;
                                                    fVar5 = androidx.compose.ui.semantics.d.s;
                                                    if (Intrinsics.b(fVar, fVar5)) {
                                                        soVar = (so) androidx.compose.ui.semantics.b.a(ta9Var4, fVar4);
                                                        if (soVar != null) {
                                                            str2 = str3;
                                                        }
                                                        long j2 = ((saa) ta9Var4.c(fVar5)).a;
                                                        int i13 = iIntValue;
                                                        iIntValue = i13;
                                                        int i14 = i2;
                                                        ta9Var3 = ta9Var2;
                                                        cVar2.v(cVar2.n(cVar2.u(i13), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)), Integer.valueOf(str2.length()), (String) c.D(str2)));
                                                        cVar2.z(i14);
                                                        i10 = i14;
                                                        cVar3 = cVar;
                                                        i10 = i10;
                                                        iIntValue = iIntValue;
                                                        ta9Var3 = ta9Var3;
                                                        num = num;
                                                        androidComposeView3 = androidComposeView2;
                                                        mapQ = map;
                                                    } else {
                                                        iIntValue = iIntValue;
                                                        num = num;
                                                        i10 = i2;
                                                        ta9Var3 = ta9Var2;
                                                        cVar3 = cVar;
                                                        if (Intrinsics.b(fVar, fVar7)) {
                                                            zB2 = true;
                                                        } else {
                                                            zB2 = Intrinsics.b(fVar, androidx.compose.ui.semantics.d.n);
                                                        }
                                                        if (zB2) {
                                                            cVar2.t(cVar3.g);
                                                            l79VarL = f6c.l(iIntValue, arrayList);
                                                            l79VarL.getClass();
                                                            if (androidx.compose.ui.semantics.b.a(ta9Var4, fVar7) != null) {
                                                                j2b.c();
                                                                return;
                                                            } else if (androidx.compose.ui.semantics.b.a(ta9Var4, androidx.compose.ui.semantics.d.n) != null) {
                                                                j2b.c();
                                                                return;
                                                            } else if (l79VarL.b.contains(l79VarL)) {
                                                                androidComposeView2.getSnapshotObserver().b(l79VarL, cVar2.y, new AndroidComposeViewAccessibilityDelegateCompat$sendScrollEventIfNeeded$1(l79VarL, cVar2));
                                                            }
                                                        } else if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.k)) {
                                                            value3 = entry.getValue();
                                                            if (value3 == null) {
                                                                j2b.o("null cannot be cast to non-null type kotlin.Boolean");
                                                                return;
                                                            }
                                                            if (((Boolean) value3).booleanValue()) {
                                                                i9 = 8;
                                                                cVar2.v(cVar2.m(cVar2.u(i10), 8));
                                                            } else {
                                                                i9 = 8;
                                                            }
                                                            c.x(cVar2, cVar2.u(i10), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, i9);
                                                        } else {
                                                            fVar6 = sa9.o;
                                                            if (Intrinsics.b(fVar, fVar6)) {
                                                                list3 = (List) ta9Var4.c(fVar6);
                                                                list4 = (List) androidx.compose.ui.semantics.b.a(ta9Var3, fVar6);
                                                                if (list4 != null) {
                                                                    linkedHashSet = new LinkedHashSet();
                                                                    if (list3.size() > 0) {
                                                                        list3.get(0).getClass();
                                                                        j2b.c();
                                                                        return;
                                                                    }
                                                                    linkedHashSet2 = new LinkedHashSet();
                                                                    if (list4.size() > 0) {
                                                                        list4.get(0).getClass();
                                                                        j2b.c();
                                                                        return;
                                                                    } else if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                        z4 = true;
                                                                    } else {
                                                                        z4 = true;
                                                                    }
                                                                } else if (!list3.isEmpty()) {
                                                                    i10 = i10;
                                                                    iIntValue = iIntValue;
                                                                    ta9Var3 = ta9Var3;
                                                                    num = num;
                                                                    androidComposeView3 = androidComposeView2;
                                                                    mapQ = map;
                                                                    z4 = true;
                                                                }
                                                            } else {
                                                                if (entry.getValue() instanceof o3) {
                                                                    value4 = entry.getValue();
                                                                    if (value4 == null) {
                                                                        j2b.o("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                        return;
                                                                    }
                                                                    o3Var = (o3) value4;
                                                                    objA = androidx.compose.ui.semantics.b.a(ta9Var3, (androidx.compose.ui.semantics.f) entry.getKey());
                                                                    if (o3Var != objA) {
                                                                        if (objA instanceof o3) {
                                                                            String str5 = o3Var.a;
                                                                            o3 o3Var3 = (o3) objA;
                                                                            x44 x44Var3 = o3Var3.b;
                                                                            if (Intrinsics.b(str5, o3Var3.a)) {
                                                                            }
                                                                        }
                                                                    }
                                                                    z4 = !z3;
                                                                } else {
                                                                    z4 = true;
                                                                }
                                                                androidComposeView3 = androidComposeView2;
                                                                mapQ = map;
                                                            }
                                                        }
                                                        i10 = i10;
                                                        iIntValue = iIntValue;
                                                        ta9Var3 = ta9Var3;
                                                        num = num;
                                                        androidComposeView3 = androidComposeView2;
                                                        mapQ = map;
                                                    }
                                                }
                                            }
                                        }
                                        iIntValue = iIntValue;
                                        map = mapQ;
                                        num = num;
                                        i10 = i2;
                                        ta9Var3 = ta9Var3;
                                        i10 = i10;
                                        iIntValue = iIntValue;
                                        ta9Var3 = ta9Var3;
                                        num = num;
                                        androidComposeView3 = androidComposeView2;
                                        mapQ = map;
                                    }
                                }
                                androidComposeView2 = androidComposeView3;
                                map = mapQ;
                                num = num;
                                iIntValue = iIntValue;
                                ta9Var3 = ta9Var3;
                                i10 = i2;
                                i10 = i10;
                                iIntValue = iIntValue;
                                ta9Var3 = ta9Var3;
                                num = num;
                                androidComposeView3 = androidComposeView2;
                                mapQ = map;
                            } else {
                                fVar = (androidx.compose.ui.semantics.f) entry.getKey();
                                fVar2 = androidx.compose.ui.semantics.d.d;
                                if (Intrinsics.b(fVar, fVar2)) {
                                    value = entry.getValue();
                                    if (value == null) {
                                        j2b.o("null cannot be cast to non-null type kotlin.String");
                                        return;
                                    } else {
                                        str = (String) value;
                                        if (ta9Var3.b(fVar2)) {
                                            cVar2.y(iIntValue, 8, str);
                                        }
                                    }
                                } else {
                                    if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.b)) {
                                        zB = true;
                                    } else {
                                        zB = Intrinsics.b(fVar, androidx.compose.ui.semantics.d.u);
                                    }
                                    if (zB) {
                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                    } else {
                                        androidComposeView2 = androidComposeView3;
                                        if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.c)) {
                                            c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                            c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                        } else {
                                            fVar3 = androidx.compose.ui.semantics.d.t;
                                            if (Intrinsics.b(fVar, fVar3)) {
                                                mz8Var = (mz8) androidx.compose.ui.semantics.b.a(cVar3.f(), androidx.compose.ui.semantics.d.o);
                                                if (mz8Var != null) {
                                                    c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, num, 8);
                                                    c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                                } else if (Intrinsics.b(androidx.compose.ui.semantics.b.a(cVar3.f(), fVar3), Boolean.TRUE)) {
                                                    accessibilityEventM = cVar2.m(cVar2.u(iIntValue), 4);
                                                    androidx.compose.ui.semantics.c cVar6 = new androidx.compose.ui.semantics.c(cVar3.a, true);
                                                    list = (List) androidx.compose.ui.semantics.b.a(cVar6.f(), androidx.compose.ui.semantics.d.a);
                                                    if (list != null) {
                                                        strW = bxb.w(list);
                                                    } else {
                                                        strW = null;
                                                    }
                                                    list2 = (List) androidx.compose.ui.semantics.b.a(cVar6.f(), androidx.compose.ui.semantics.d.q);
                                                    if (list2 != null) {
                                                        strW2 = bxb.w(list2);
                                                    } else {
                                                        strW2 = null;
                                                    }
                                                    if (strW != null) {
                                                        accessibilityEventM.setContentDescription(strW);
                                                        Unit unit3 = Unit.a;
                                                    }
                                                    if (strW2 != null) {
                                                        accessibilityEventM.getText().add(strW2);
                                                    }
                                                    cVar2.v(accessibilityEventM);
                                                } else {
                                                    c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                                                }
                                            } else if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.a)) {
                                                iU = cVar2.u(iIntValue);
                                                value2 = entry.getValue();
                                                if (value2 == null) {
                                                    j2b.o("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                    return;
                                                }
                                                cVar2.w(iU, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 4, (List) value2);
                                            } else {
                                                fVar4 = androidx.compose.ui.semantics.d.r;
                                                str2 = "";
                                                if (Intrinsics.b(fVar, fVar4)) {
                                                    if (ta9Var4.b(sa9.g)) {
                                                        charSequence = (so) androidx.compose.ui.semantics.b.a(ta9Var3, fVar4);
                                                        if (charSequence == null) {
                                                            charSequence = "";
                                                        }
                                                        charSequence2 = (so) androidx.compose.ui.semantics.b.a(ta9Var4, fVar4);
                                                        if (charSequence2 == null) {
                                                            charSequence2 = "";
                                                        }
                                                        length = charSequence.length();
                                                        length2 = charSequence2.length();
                                                        ta9 ta9Var7 = ta9Var3;
                                                        if (length > length2) {
                                                            i3 = length2;
                                                        } else {
                                                            i3 = length;
                                                        }
                                                        cVar = cVar3;
                                                        i4 = 0;
                                                        while (true) {
                                                            i5 = i3;
                                                            if (i4 >= i3) {
                                                                i6 = length;
                                                                break;
                                                            }
                                                            i6 = length;
                                                            if (charSequence.charAt(i4) != charSequence2.charAt(i4)) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i4++;
                                                                i3 = i5;
                                                                length = i6;
                                                            }
                                                        }
                                                        i7 = 0;
                                                        while (true) {
                                                            if (i7 >= i5 - i4) {
                                                                i8 = i7;
                                                                break;
                                                            }
                                                            i8 = i7;
                                                            if (charSequence.charAt((i6 - 1) - i7) != charSequence2.charAt((length2 - 1) - i8)) {
                                                                break;
                                                                break;
                                                            }
                                                            i7 = i8 + 1;
                                                        }
                                                        map = mapQ;
                                                        AccessibilityEvent accessibilityEventM4 = cVar2.m(cVar2.u(iIntValue), 16);
                                                        accessibilityEventM4.setFromIndex(i4);
                                                        accessibilityEventM4.setRemovedCount((i6 - i8) - i4);
                                                        accessibilityEventM4.setAddedCount((length2 - i8) - i4);
                                                        accessibilityEventM4.setBeforeText(charSequence);
                                                        accessibilityEventM4.getText().add(c.D(charSequence2));
                                                        cVar2.v(accessibilityEventM4);
                                                        iIntValue = iIntValue;
                                                        i10 = i2;
                                                        ta9Var3 = ta9Var7;
                                                        cVar3 = cVar;
                                                    } else {
                                                        map = mapQ;
                                                        c.x(cVar2, cVar2.u(iIntValue), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 2, 8);
                                                        iIntValue = iIntValue;
                                                        num = num;
                                                        i10 = i2;
                                                        ta9Var3 = ta9Var3;
                                                    }
                                                    i10 = i10;
                                                    iIntValue = iIntValue;
                                                    ta9Var3 = ta9Var3;
                                                    num = num;
                                                    androidComposeView3 = androidComposeView2;
                                                    mapQ = map;
                                                } else {
                                                    ta9Var2 = ta9Var3;
                                                    cVar = cVar3;
                                                    map = mapQ;
                                                    fVar5 = androidx.compose.ui.semantics.d.s;
                                                    if (Intrinsics.b(fVar, fVar5)) {
                                                        soVar = (so) androidx.compose.ui.semantics.b.a(ta9Var4, fVar4);
                                                        if (soVar != null) {
                                                            str2 = str3;
                                                        }
                                                        long j3 = ((saa) ta9Var4.c(fVar5)).a;
                                                        int i15 = iIntValue;
                                                        iIntValue = i15;
                                                        int i16 = i2;
                                                        ta9Var3 = ta9Var2;
                                                        cVar2.v(cVar2.n(cVar2.u(i15), Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) (j3 & 4294967295L)), Integer.valueOf(str2.length()), (String) c.D(str2)));
                                                        cVar2.z(i16);
                                                        i10 = i16;
                                                        cVar3 = cVar;
                                                        i10 = i10;
                                                        iIntValue = iIntValue;
                                                        ta9Var3 = ta9Var3;
                                                        num = num;
                                                        androidComposeView3 = androidComposeView2;
                                                        mapQ = map;
                                                    } else {
                                                        iIntValue = iIntValue;
                                                        num = num;
                                                        i10 = i2;
                                                        ta9Var3 = ta9Var2;
                                                        cVar3 = cVar;
                                                        if (Intrinsics.b(fVar, fVar7)) {
                                                            zB2 = true;
                                                        } else {
                                                            zB2 = Intrinsics.b(fVar, androidx.compose.ui.semantics.d.n);
                                                        }
                                                        if (zB2) {
                                                            cVar2.t(cVar3.g);
                                                            l79VarL = f6c.l(iIntValue, arrayList);
                                                            l79VarL.getClass();
                                                            if (androidx.compose.ui.semantics.b.a(ta9Var4, fVar7) != null) {
                                                                j2b.c();
                                                                return;
                                                            } else if (androidx.compose.ui.semantics.b.a(ta9Var4, androidx.compose.ui.semantics.d.n) != null) {
                                                                j2b.c();
                                                                return;
                                                            } else if (l79VarL.b.contains(l79VarL)) {
                                                                androidComposeView2.getSnapshotObserver().b(l79VarL, cVar2.y, new AndroidComposeViewAccessibilityDelegateCompat$sendScrollEventIfNeeded$1(l79VarL, cVar2));
                                                            }
                                                        } else if (Intrinsics.b(fVar, androidx.compose.ui.semantics.d.k)) {
                                                            value3 = entry.getValue();
                                                            if (value3 == null) {
                                                                j2b.o("null cannot be cast to non-null type kotlin.Boolean");
                                                                return;
                                                            }
                                                            if (((Boolean) value3).booleanValue()) {
                                                                i9 = 8;
                                                                cVar2.v(cVar2.m(cVar2.u(i10), 8));
                                                            } else {
                                                                i9 = 8;
                                                            }
                                                            c.x(cVar2, cVar2.u(i10), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, i9);
                                                        } else {
                                                            fVar6 = sa9.o;
                                                            if (Intrinsics.b(fVar, fVar6)) {
                                                                list3 = (List) ta9Var4.c(fVar6);
                                                                list4 = (List) androidx.compose.ui.semantics.b.a(ta9Var3, fVar6);
                                                                if (list4 != null) {
                                                                    linkedHashSet = new LinkedHashSet();
                                                                    if (list3.size() > 0) {
                                                                        list3.get(0).getClass();
                                                                        j2b.c();
                                                                        return;
                                                                    }
                                                                    linkedHashSet2 = new LinkedHashSet();
                                                                    if (list4.size() > 0) {
                                                                        list4.get(0).getClass();
                                                                        j2b.c();
                                                                        return;
                                                                    } else if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                        z4 = true;
                                                                    } else {
                                                                        z4 = true;
                                                                    }
                                                                } else if (!list3.isEmpty()) {
                                                                    i10 = i10;
                                                                    iIntValue = iIntValue;
                                                                    ta9Var3 = ta9Var3;
                                                                    num = num;
                                                                    androidComposeView3 = androidComposeView2;
                                                                    mapQ = map;
                                                                    z4 = true;
                                                                }
                                                            } else {
                                                                if (entry.getValue() instanceof o3) {
                                                                    value4 = entry.getValue();
                                                                    if (value4 == null) {
                                                                        j2b.o("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                        return;
                                                                    }
                                                                    o3Var = (o3) value4;
                                                                    objA = androidx.compose.ui.semantics.b.a(ta9Var3, (androidx.compose.ui.semantics.f) entry.getKey());
                                                                    if (o3Var != objA) {
                                                                        if (objA instanceof o3) {
                                                                            String str6 = o3Var.a;
                                                                            o3 o3Var4 = (o3) objA;
                                                                            x44 x44Var4 = o3Var4.b;
                                                                            if (Intrinsics.b(str6, o3Var4.a)) {
                                                                            }
                                                                        }
                                                                    }
                                                                    z4 = !z3;
                                                                } else {
                                                                    z4 = true;
                                                                }
                                                                androidComposeView3 = androidComposeView2;
                                                                mapQ = map;
                                                            }
                                                        }
                                                        i10 = i10;
                                                        iIntValue = iIntValue;
                                                        ta9Var3 = ta9Var3;
                                                        num = num;
                                                        androidComposeView3 = androidComposeView2;
                                                        mapQ = map;
                                                    }
                                                }
                                            }
                                        }
                                        iIntValue = iIntValue;
                                        map = mapQ;
                                        num = num;
                                        i10 = i2;
                                        ta9Var3 = ta9Var3;
                                        i10 = i10;
                                        iIntValue = iIntValue;
                                        ta9Var3 = ta9Var3;
                                        num = num;
                                        androidComposeView3 = androidComposeView2;
                                        mapQ = map;
                                    }
                                }
                                androidComposeView2 = androidComposeView3;
                                map = mapQ;
                                num = num;
                                iIntValue = iIntValue;
                                ta9Var3 = ta9Var3;
                                i10 = i2;
                                i10 = i10;
                                iIntValue = iIntValue;
                                ta9Var3 = ta9Var3;
                                num = num;
                                androidComposeView3 = androidComposeView2;
                                mapQ = map;
                            }
                        }
                        AndroidComposeView androidComposeView4 = androidComposeView3;
                        Map map2 = mapQ;
                        Integer num2 = num;
                        int i17 = iIntValue;
                        ta9 ta9Var8 = ta9Var3;
                        if (!z4) {
                            Iterator it2 = ta9Var8.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!cVar3.f().b((androidx.compose.ui.semantics.f) ((Map.Entry) it2.next()).getKey())) {
                                        z4 = true;
                                        break;
                                    }
                                } else {
                                    z4 = false;
                                    break;
                                }
                            }
                        }
                        if (z4) {
                            c.x(cVar2, cVar2.u(i17), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 0, 8);
                        }
                        num = num2;
                        androidComposeView3 = androidComposeView4;
                        mapQ = map2;
                    }
                }
                AndroidComposeView androidComposeView5 = androidComposeView3;
                yy yyVar = cVar2.s;
                yyVar.getClass();
                xy xyVar = new xy(yyVar);
                while (xyVar.hasNext()) {
                    Integer num3 = (Integer) xyVar.next();
                    wa9 wa9Var2 = (wa9) cVar2.q().get(num3);
                    androidx.compose.ui.semantics.c cVar7 = wa9Var2 != null ? wa9Var2.a : null;
                    if (cVar7 == null || !cVar7.f().b(androidx.compose.ui.semantics.d.d)) {
                        yyVar.remove(num3);
                        num3.getClass();
                        int iIntValue2 = num3.intValue();
                        cl clVar2 = (cl) linkedHashMap.get(num3);
                        cVar2.y(iIntValue2, 32, (clVar2 == null || (ta9Var = clVar2.a) == null) ? null : (String) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.d));
                    }
                }
                linkedHashMap.clear();
                for (Map.Entry entry2 : cVar2.q().entrySet()) {
                    ta9 ta9VarF = ((wa9) entry2.getValue()).a.f();
                    androidx.compose.ui.semantics.f fVar8 = androidx.compose.ui.semantics.d.d;
                    if (ta9VarF.b(fVar8) && yyVar.add(entry2.getKey())) {
                        cVar2.y(((Number) entry2.getKey()).intValue(), 16, (String) ((wa9) entry2.getValue()).a.e.c(fVar8));
                    }
                    linkedHashMap.put(entry2.getKey(), new cl(((wa9) entry2.getValue()).a, cVar2.q()));
                }
                cVar2.u = new cl(androidComposeView5.getSemanticsOwner().a(), cVar2.q());
                cVar2.v = false;
            }
        };
        this.x = new ArrayList();
        this.y = new Function1<l79, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendScrollEventIfNeededLambda$1
            {
                super(1);
            }

            public final void invoke(@NotNull l79 l79Var) {
                l79Var.getClass();
                c cVar = this.this$0;
                int[] iArr = c.z;
                cVar.getClass();
                if (l79Var.b.contains(l79Var)) {
                    cVar.d.getSnapshotObserver().b(l79Var, cVar.y, new AndroidComposeViewAccessibilityDelegateCompat$sendScrollEventIfNeeded$1(l79Var, cVar));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l79) obj);
                return Unit.a;
            }
        };
    }

    public static CharSequence D(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int length = charSequence.length();
        int i2 = DefaultOggSeeker.MATCH_BYTE_RANGE;
        if (length <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(DescriptorProtos$Edition.EDITION_99999_TEST_ONLY_VALUE)) && Character.isLowSurrogate(charSequence.charAt(DefaultOggSeeker.MATCH_BYTE_RANGE))) {
            i2 = 99999;
        }
        return charSequence.subSequence(0, i2);
    }

    public static String r(androidx.compose.ui.semantics.c cVar) {
        so soVar;
        if (cVar == null) {
            return null;
        }
        ta9 ta9Var = cVar.e;
        androidx.compose.ui.semantics.f fVar = androidx.compose.ui.semantics.d.a;
        if (ta9Var.b(fVar)) {
            return bxb.w((List) ta9Var.c(fVar));
        }
        if (ta9Var.b(sa9.g)) {
            so soVar2 = (so) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.r);
            if (soVar2 != null) {
                return soVar2.a;
            }
            return null;
        }
        List list = (List) androidx.compose.ui.semantics.b.a(ta9Var, androidx.compose.ui.semantics.d.q);
        if (list == null || (soVar = (so) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return soVar.a;
    }

    public static /* synthetic */ void x(c cVar, int i2, int i3, Integer num, int i4) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        cVar.w(i2, i3, num, null);
    }

    public final void A(androidx.compose.ui.semantics.c cVar, cl clVar) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listE = cVar.e(false);
        androidx.compose.ui.node.e eVar = cVar.g;
        int size = listE.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.semantics.c cVar2 = (androidx.compose.ui.semantics.c) listE.get(i2);
            Map mapQ = q();
            int i3 = cVar2.f;
            if (mapQ.containsKey(Integer.valueOf(i3))) {
                if (!clVar.b.contains(Integer.valueOf(i3))) {
                    t(eVar);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(i3));
            }
        }
        Iterator it = clVar.b.iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                t(eVar);
                return;
            }
        }
        List listE2 = cVar.e(false);
        int size2 = listE2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            androidx.compose.ui.semantics.c cVar3 = (androidx.compose.ui.semantics.c) listE2.get(i4);
            if (q().containsKey(Integer.valueOf(cVar3.f))) {
                Object obj = this.t.get(Integer.valueOf(cVar3.f));
                obj.getClass();
                A(cVar3, (cl) obj);
            }
        }
    }

    public final void B(androidx.compose.ui.node.e eVar, yy yyVar) {
        androidx.compose.ui.node.e eVarM;
        ua9 ua9VarC;
        if (eVar.q() && !this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(eVar)) {
            ua9 ua9VarC2 = sa2.C(eVar);
            if (ua9VarC2 == null) {
                androidx.compose.ui.node.e eVarM2 = f6c.m(eVar, new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsWrapper$1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar2) {
                        eVar2.getClass();
                        return Boolean.valueOf(sa2.C(eVar2) != null);
                    }
                });
                ua9VarC2 = eVarM2 != null ? sa2.C(eVarM2) : null;
                if (ua9VarC2 == null) {
                    return;
                }
            }
            if (!ua9VarC2.c().b && (eVarM = f6c.m(eVar, new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar2) {
                    ta9 ta9VarC;
                    eVar2.getClass();
                    ua9 ua9VarC3 = sa2.C(eVar2);
                    boolean z2 = false;
                    if (ua9VarC3 != null && (ta9VarC = ua9VarC3.c()) != null && ta9VarC.b) {
                        z2 = true;
                    }
                    return Boolean.valueOf(z2);
                }
            })) != null && (ua9VarC = sa2.C(eVarM)) != null) {
                ua9VarC2 = ua9VarC;
            }
            int i2 = ((va9) ua9VarC2.b).a;
            if (yyVar.add(Integer.valueOf(i2))) {
                x(this, u(i2), VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 1, 8);
            }
        }
    }

    public final boolean C(androidx.compose.ui.semantics.c cVar, int i2, int i3, boolean z2) {
        String strR;
        ta9 ta9Var = cVar.e;
        int i4 = cVar.f;
        androidx.compose.ui.semantics.f fVar = sa9.f;
        if (ta9Var.b(fVar) && f6c.e(cVar)) {
            u44 u44Var = (u44) ((o3) cVar.e.c(fVar)).b;
            if (u44Var != null) {
                return ((Boolean) u44Var.invoke(Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z2))).booleanValue();
            }
        } else if ((i2 != i3 || i3 != this.l) && (strR = r(cVar)) != null) {
            if (i2 < 0 || i2 != i3 || i3 > strR.length()) {
                i2 = -1;
            }
            this.l = i2;
            boolean z3 = strR.length() > 0;
            v(n(u(i4), z3 ? Integer.valueOf(this.l) : null, z3 ? Integer.valueOf(this.l) : null, z3 ? Integer.valueOf(strR.length()) : null, strR));
            z(i4);
            return true;
        }
        return false;
    }

    @Override // defpackage.r3
    public final gz6 b(View view) {
        view.getClass();
        return this.f157h;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086 A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #0 {all -> 0x00a5, blocks: (B:25:0x006c, B:29:0x007e, B:31:0x0086, B:34:0x0091, B:36:0x0096, B:39:0x00a9, B:41:0x00b0, B:42:0x00b9, B:24:0x005d), top: B:49:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[Catch: all -> 0x00a5, TRY_ENTER, TryCatch #0 {all -> 0x00a5, blocks: (B:25:0x006c, B:29:0x007e, B:31:0x0086, B:34:0x0091, B:36:0x0096, B:39:0x00a9, B:41:0x00b0, B:42:0x00b9, B:24:0x005d), top: B:49:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[Catch: all -> 0x00a5, LOOP:0: B:35:0x0094->B:36:0x0096, LOOP_END, TryCatch #0 {all -> 0x00a5, blocks: (B:25:0x006c, B:29:0x007e, B:31:0x0086, B:34:0x0091, B:36:0x0096, B:39:0x00a9, B:41:0x00b0, B:42:0x00b9, B:24:0x005d), top: B:49:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0 A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:25:0x006c, B:29:0x007e, B:31:0x0086, B:34:0x0091, B:36:0x0096, B:39:0x00a9, B:41:0x00b0, B:42:0x00b9, B:24:0x005d), top: B:49:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.c.k(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void l(long j, boolean z2) {
        androidx.compose.ui.semantics.f fVar;
        Collection collectionValues = q().values();
        collectionValues.getClass();
        if (vc7.a(j, vc7.d)) {
            return;
        }
        if (Float.isNaN(vc7.b(j)) || Float.isNaN(vc7.c(j))) {
            j2b.h("Offset argument contained a NaN value.");
            return;
        }
        if (z2) {
            fVar = androidx.compose.ui.semantics.d.n;
        } else {
            if (z2) {
                l2c.g();
                return;
            }
            fVar = androidx.compose.ui.semantics.d.m;
        }
        Collection<wa9> collection = collectionValues;
        if (collection.isEmpty()) {
            return;
        }
        for (wa9 wa9Var : collection) {
            Rect rect = wa9Var.b;
            rect.getClass();
            float f = rect.left;
            float f2 = rect.top;
            float f3 = rect.right;
            float f4 = rect.bottom;
            if (vc7.b(j) >= f && vc7.b(j) < f3 && vc7.c(j) >= f2 && vc7.c(j) < f4 && androidx.compose.ui.semantics.b.a(wa9Var.a.f(), fVar) != null) {
                j2b.c();
                return;
            }
        }
    }

    public final AccessibilityEvent m(int i2, int i3) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
        accessibilityEventObtain.getClass();
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.d;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i2);
        wa9 wa9Var = (wa9) q().get(Integer.valueOf(i2));
        if (wa9Var != null) {
            accessibilityEventObtain.setPassword(wa9Var.a.f().b(androidx.compose.ui.semantics.d.v));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent n(int i2, Integer num, Integer num2, Integer num3, String str) {
        AccessibilityEvent accessibilityEventM = m(i2, 8192);
        if (num != null) {
            accessibilityEventM.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventM.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventM.setItemCount(num3.intValue());
        }
        if (str != null) {
            accessibilityEventM.getText().add(str);
        }
        return accessibilityEventM;
    }

    public final int o(androidx.compose.ui.semantics.c cVar) {
        ta9 ta9Var = cVar.e;
        ta9 ta9Var2 = cVar.e;
        androidx.compose.ui.semantics.f fVar = androidx.compose.ui.semantics.d.a;
        if (!ta9Var.b(androidx.compose.ui.semantics.d.a)) {
            androidx.compose.ui.semantics.f fVar2 = androidx.compose.ui.semantics.d.s;
            if (ta9Var2.b(fVar2)) {
                return (int) (((saa) ta9Var2.c(fVar2)).a & 4294967295L);
            }
        }
        return this.l;
    }

    public final int p(androidx.compose.ui.semantics.c cVar) {
        ta9 ta9Var = cVar.e;
        ta9 ta9Var2 = cVar.e;
        androidx.compose.ui.semantics.f fVar = androidx.compose.ui.semantics.d.a;
        if (!ta9Var.b(androidx.compose.ui.semantics.d.a)) {
            androidx.compose.ui.semantics.f fVar2 = androidx.compose.ui.semantics.d.s;
            if (ta9Var2.b(fVar2)) {
                return (int) (((saa) ta9Var2.c(fVar2)).a >> 32);
            }
        }
        return this.l;
    }

    public final Map q() {
        if (this.p) {
            xa9 semanticsOwner = this.d.getSemanticsOwner();
            semanticsOwner.getClass();
            androidx.compose.ui.semantics.c cVarA = semanticsOwner.a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            androidx.compose.ui.node.e eVar = cVarA.g;
            if (eVar.t && eVar.q()) {
                Region region = new Region();
                region.set(in7.H0(cVarA.d()));
                f6c.q(region, cVarA, linkedHashMap, cVarA);
            }
            this.r = linkedHashMap;
            this.p = false;
        }
        return this.r;
    }

    public final boolean s() {
        AccessibilityManager accessibilityManager = this.f;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public final void t(androidx.compose.ui.node.e eVar) {
        if (this.n.add(eVar)) {
            this.o.f(Unit.a);
        }
    }

    public final int u(int i2) {
        if (i2 == this.d.getSemanticsOwner().a().f) {
            return -1;
        }
        return i2;
    }

    public final boolean v(AccessibilityEvent accessibilityEvent) {
        if (!s()) {
            return false;
        }
        View view = this.d;
        return view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean w(int i2, int i3, Integer num, List list) {
        if (i2 == Integer.MIN_VALUE || !s()) {
            return false;
        }
        AccessibilityEvent accessibilityEventM = m(i2, i3);
        if (num != null) {
            accessibilityEventM.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventM.setContentDescription(bxb.w(list));
        }
        return v(accessibilityEventM);
    }

    public final void y(int i2, int i3, String str) {
        AccessibilityEvent accessibilityEventM = m(u(i2), 32);
        accessibilityEventM.setContentChangeTypes(i3);
        if (str != null) {
            accessibilityEventM.getText().add(str);
        }
        v(accessibilityEventM);
    }

    public final void z(int i2) {
        bl blVar = this.q;
        if (blVar != null) {
            androidx.compose.ui.semantics.c cVar = blVar.a;
            if (i2 != cVar.f) {
                return;
            }
            if (SystemClock.uptimeMillis() - blVar.f <= 1000) {
                AccessibilityEvent accessibilityEventM = m(u(cVar.f), 131072);
                accessibilityEventM.setFromIndex(blVar.d);
                accessibilityEventM.setToIndex(blVar.e);
                accessibilityEventM.setAction(blVar.b);
                accessibilityEventM.setMovementGranularity(blVar.c);
                accessibilityEventM.getText().add(r(cVar));
                v(accessibilityEventM);
            }
        }
        this.q = null;
    }
}
