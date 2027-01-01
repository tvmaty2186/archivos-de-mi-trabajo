package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import com.facebook.g0;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.a28;
import defpackage.aa0;
import defpackage.ba0;
import defpackage.bh4;
import defpackage.bm6;
import defpackage.bp8;
import defpackage.c05;
import defpackage.c6;
import defpackage.c94;
import defpackage.ca0;
import defpackage.ck6;
import defpackage.d12;
import defpackage.d7b;
import defpackage.ds5;
import defpackage.e92;
import defpackage.ea0;
import defpackage.ee6;
import defpackage.el;
import defpackage.ep5;
import defpackage.es6;
import defpackage.f28;
import defpackage.f6c;
import defpackage.f94;
import defpackage.ff2;
import defpackage.fl;
import defpackage.g09;
import defpackage.gl;
import defpackage.gz6;
import defpackage.haa;
import defpackage.im;
import defpackage.in6;
import defpackage.j09;
import defpackage.j2b;
import defpackage.j7b;
import defpackage.j8c;
import defpackage.jk;
import defpackage.jr0;
import defpackage.jt3;
import defpackage.ju1;
import defpackage.k7b;
import defpackage.ka6;
import defpackage.kl4;
import defpackage.kt3;
import defpackage.l8c;
import defpackage.li7;
import defpackage.lj4;
import defpackage.lk;
import defpackage.ll4;
import defpackage.lsb;
import defpackage.lu0;
import defpackage.lz;
import defpackage.m96;
import defpackage.mi7;
import defpackage.msb;
import defpackage.n7b;
import defpackage.nb;
import defpackage.nl5;
import defpackage.oc;
import defpackage.ou0;
import defpackage.ou3;
import defpackage.oy4;
import defpackage.p57;
import defpackage.pm;
import defpackage.po1;
import defpackage.py4;
import defpackage.q59;
import defpackage.qk;
import defpackage.qr5;
import defpackage.qy4;
import defpackage.r34;
import defpackage.rl;
import defpackage.rl5;
import defpackage.rt3;
import defpackage.s57;
import defpackage.sa2;
import defpackage.ta9;
import defpackage.tl;
import defpackage.tu3;
import defpackage.ua9;
import defpackage.uk;
import defpackage.ul;
import defpackage.va9;
import defpackage.vc7;
import defpackage.vk;
import defpackage.vo9;
import defpackage.wk;
import defpackage.wl5;
import defpackage.x20;
import defpackage.xa9;
import defpackage.xe2;
import defpackage.xk;
import defpackage.xz8;
import defpackage.ye2;
import defpackage.yx0;
import defpackage.z4;
import defpackage.z90;
import defpackage.za9;
import defpackage.zaa;
import defpackage.zg0;
import defpackage.zo5;
import defpackage.zx0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u0004:\u0003¶\u0001\u0006J!\u0010\t\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010.\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R.\u0010;\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00070\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\nR\u001a\u0010A\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010G\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR(\u0010W\u001a\u00020N8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\bO\u0010P\u0012\u0004\bU\u0010V\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010]\u001a\u00020X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R(\u0010e\u001a\u00020^8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b_\u0010_\u0012\u0004\bd\u0010V\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR/\u0010l\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR \u0010s\u001a\u00020m8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\bn\u0010o\u0012\u0004\br\u0010V\u001a\u0004\bp\u0010qR \u0010z\u001a\u00020t8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bu\u0010v\u0012\u0004\by\u0010V\u001a\u0004\bw\u0010xR-\u0010\u0081\u0001\u001a\u00020{2\u0006\u0010\u0017\u001a\u00020{8V@RX\u0096\u008e\u0002¢\u0006\u0013\n\u0004\b|\u0010g\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R3\u0010\u0088\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0017\u001a\u00030\u0082\u00018V@RX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\b\u0083\u0001\u0010g\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u008e\u0001\u001a\u00030\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R \u0010\u0094\u0001\u001a\u00030\u008f\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R \u0010\u009a\u0001\u001a\u00030\u0095\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009d\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¥\u0001\u001a\u00030¢\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u001a\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010¯\u0001\u001a\u00020^8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010aR\u0016\u0010±\u0001\u001a\u00020N8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010RR\u0018\u0010µ\u0001\u001a\u00030²\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001¨\u0006·\u0001"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "Lmi7;", "", "Le92;", "Lkotlin/Function1;", "Lxk;", "", "callback", "setOnViewTreeOwnersAvailable", "(Lkotlin/jvm/functions/Function1;)V", "", "accessibilityId", "Landroid/view/View;", "findViewByAccessibilityIdTraversal", "(I)Landroid/view/View;", "Lep5;", "c", "Lep5;", "getSharedDrawScope", "()Lep5;", "sharedDrawScope", "Lxe2;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lxe2;", "getDensity", "()Lxe2;", "density", "Landroidx/compose/ui/node/e;", "i", "Landroidx/compose/ui/node/e;", "getRoot", "()Landroidx/compose/ui/node/e;", "root", "Lg09;", "j", "Lg09;", "getRootForTest", "()Lg09;", "rootForTest", "Lxa9;", CampaignEx.JSON_KEY_AD_K, "Lxa9;", "getSemanticsOwner", "()Lxa9;", "semanticsOwner", "Lea0;", "m", "Lea0;", "getAutofillTree", "()Lea0;", "autofillTree", "Landroid/content/res/Configuration;", "s", "Lkotlin/jvm/functions/Function1;", "getConfigurationChangeObserver", "()Lkotlin/jvm/functions/Function1;", "setConfigurationChangeObserver", "configurationChangeObserver", "Luk;", "v", "Luk;", "getClipboardManager", "()Luk;", "clipboardManager", "Ljk;", "w", "Ljk;", "getAccessibilityManager", "()Ljk;", "accessibilityManager", "Landroidx/compose/ui/node/j;", "x", "Landroidx/compose/ui/node/j;", "getSnapshotObserver", "()Landroidx/compose/ui/node/j;", "snapshotObserver", "", "y", "Z", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "(Z)V", "getShowLayoutBounds$annotations", "()V", "showLayoutBounds", "Lj7b;", "E", "Lj7b;", "getViewConfiguration", "()Lj7b;", "viewConfiguration", "", "J", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "(J)V", "getLastMatrixRecalculationAnimationTime$ui_release$annotations", "lastMatrixRecalculationAnimationTime", "N", "Lzr6;", "getViewTreeOwners", "()Lxk;", "setViewTreeOwners", "(Lxk;)V", "viewTreeOwners", "Lhaa;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lhaa;", "getTextInputService", "()Lhaa;", "getTextInputService$annotations", "textInputService", "Lou3;", "U", "Lou3;", "getFontLoader", "()Lou3;", "getFontLoader$annotations", "fontLoader", "Ltu3;", "V", "getFontFamilyResolver", "()Ltu3;", "setFontFamilyResolver", "(Ltu3;)V", "fontFamilyResolver", "Landroidx/compose/ui/unit/LayoutDirection;", "a0", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutDirection", "Lbh4;", "b0", "Lbh4;", "getHapticFeedBack", "()Lbh4;", "hapticFeedBack", "Lzaa;", "d0", "Lzaa;", "getTextToolbar", "()Lzaa;", "textToolbar", "La28;", "n0", "La28;", "getPointerIconService", "()La28;", "pointerIconService", "getView", "()Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lrt3;", "getFocusManager", "()Lrt3;", "focusManager", "Llsb;", "getWindowInfo", "()Llsb;", "windowInfo", "Lz90;", "getAutofill", "()Lz90;", "autofill", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "getAndroidViewsHandler$ui_release", "()Landroidx/compose/ui/platform/AndroidViewsHandler;", "androidViewsHandler", "getMeasureIteration", "measureIteration", "getHasPendingMeasureOrLayout", "hasPendingMeasureOrLayout", "Lpy4;", "getInputModeManager", "()Lpy4;", "inputModeManager", "kl4", "ui_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@SuppressLint({"ViewConstructor", "VisibleForTests"})
public final class AndroidComposeView extends ViewGroup implements mi7, g09, e92 {
    public static Class o0;
    public static Method p0;
    public DrawChildContainer A;
    public po1 B;
    public boolean C;
    public final ka6 D;
    public final pm E;
    public long F;
    public final int[] G;
    public final float[] H;
    public final float[] I;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public long lastMatrixRecalculationAnimationTime;
    public boolean K;
    public long L;
    public boolean M;
    public final ParcelableSnapshotMutableState N;
    public Function1 O;
    public final vk P;
    public final nb Q;
    public final wk R;
    public final androidx.compose.ui.text.input.d S;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final haa textInputService;
    public final ul U;
    public final ParcelableSnapshotMutableState V;
    public int W;
    public long a;
    public final ParcelableSnapshotMutableState a0;
    public final boolean b;
    public final p57 b0;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ep5 sharedDrawScope;
    public final qy4 c0;
    public ye2 d;
    public final im d0;
    public final androidx.compose.ui.focus.c e;
    public MotionEvent e0;
    public final msb f;
    public long f0;
    public final wl5 g;
    public final ee6 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gz6 f151h;
    public final es6 h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final androidx.compose.ui.node.e root;
    public final c6 i0;
    public final AndroidComposeView j;
    public final z4 j0;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final xa9 semanticsOwner;
    public boolean k0;
    public final c l;
    public final Function0 l0;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ea0 autofillTree;
    public final yx0 m0;
    public final ArrayList n;
    public final ll4 n0;
    public ArrayList o;
    public boolean p;
    public final in6 q;
    public final ou0 r;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Function1 configurationChangeObserver;
    public final lk t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final uk clipboardManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final jk accessibilityManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final androidx.compose.ui.node.j snapshotObserver;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public boolean showLayoutBounds;
    public AndroidViewsHandler z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v9, types: [wk] */
    public AndroidComposeView(Context context) {
        super(context);
        context.getClass();
        this.a = vc7.d;
        int i2 = 1;
        this.b = true;
        this.sharedDrawScope = new ep5();
        this.d = new ye2(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
        int i3 = 0;
        va9 va9Var = new va9(va9.c.addAndGet(1), false, new Function1<za9, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((za9) obj);
                return Unit.a;
            }

            public final void invoke(@NotNull za9 za9Var) {
                za9Var.getClass();
            }
        });
        androidx.compose.ui.focus.c cVar = new androidx.compose.ui.focus.c();
        this.e = cVar;
        this.f = new msb();
        wl5 wl5Var = new wl5(new Function1<rl5, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m93invokeZmokQxo(((rl5) obj).a);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m93invokeZmokQxo(@NotNull KeyEvent keyEvent) {
                kt3 kt3Var;
                keyEvent.getClass();
                this.this$0.getClass();
                long jC = f6c.c(keyEvent.getKeyCode());
                if (nl5.a(jC, nl5.g)) {
                    kt3Var = new kt3(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (nl5.a(jC, nl5.e)) {
                    kt3Var = new kt3(4);
                } else if (nl5.a(jC, nl5.d)) {
                    kt3Var = new kt3(3);
                } else if (nl5.a(jC, nl5.b)) {
                    kt3Var = new kt3(5);
                } else if (nl5.a(jC, nl5.c)) {
                    kt3Var = new kt3(6);
                } else {
                    if (nl5.a(jC, nl5.f) ? true : nl5.a(jC, nl5.f3731h) ? true : nl5.a(jC, nl5.j)) {
                        kt3Var = new kt3(7);
                    } else {
                        kt3Var = nl5.a(jC, nl5.a) ? true : nl5.a(jC, nl5.f3732i) ? new kt3(8) : null;
                    }
                }
                if (kt3Var == null || keyEvent.getAction() != 0) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(((androidx.compose.ui.focus.c) this.this$0.getFocusManager()).b(kt3Var.a));
            }
        });
        this.g = wl5Var;
        bm6 bm6VarA = androidx.compose.ui.input.rotary.a.a(new Function1<j09, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$rotaryInputModifier$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull j09 j09Var) {
                j09Var.getClass();
                return Boolean.FALSE;
            }
        });
        this.f151h = new gz6(10);
        androidx.compose.ui.node.e eVar = new androidx.compose.ui.node.e(false);
        eVar.B(androidx.compose.ui.layout.e.a);
        eVar.C(va9Var.w(bm6VarA).w(cVar.b).w(wl5Var));
        eVar.A(getDensity());
        this.root = eVar;
        this.j = this;
        this.semanticsOwner = new xa9(getRoot());
        c cVar2 = new c(this);
        this.l = cVar2;
        this.autofillTree = new ea0();
        this.n = new ArrayList();
        this.q = new in6();
        this.r = new ou0(getRoot());
        this.configurationChangeObserver = new Function1<Configuration, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$configurationChangeObserver$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Configuration) obj);
                return Unit.a;
            }

            public final void invoke(@NotNull Configuration configuration) {
                configuration.getClass();
            }
        };
        int i4 = Build.VERSION.SDK_INT;
        this.t = i4 >= 26 ? new lk(this, getAutofillTree()) : null;
        this.clipboardManager = new uk(context);
        jk jkVar = new jk();
        Object systemService = context.getSystemService("accessibility");
        if (systemService == null) {
            j2b.o("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            throw null;
        }
        this.accessibilityManager = jkVar;
        this.snapshotObserver = new androidx.compose.ui.node.j(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$snapshotObserver$1
            {
                super(1);
            }

            public final void invoke(@NotNull Function0<Unit> function0) {
                function0.getClass();
                Handler handler = this.this$0.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                    return;
                }
                Handler handler2 = this.this$0.getHandler();
                if (handler2 != null) {
                    handler2.post(new oc(3, function0));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Function0<Unit>) obj);
                return Unit.a;
            }
        });
        this.D = new ka6(getRoot());
        ViewConfiguration.get(context).getClass();
        this.E = new pm();
        this.F = c05.b;
        this.G = new int[]{0, 0};
        this.H = c94.j();
        this.I = c94.j();
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.L = vc7.c;
        this.M = true;
        ck6 ck6Var = ck6.e;
        this.N = androidx.compose.runtime.e.f(null, ck6Var);
        this.P = new vk(this, i3);
        this.Q = new nb(this, i2);
        this.R = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: wk
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                Class cls = AndroidComposeView.o0;
                AndroidComposeView androidComposeView = this.a;
                androidComposeView.c0.b.setValue(new oy4(z ? 1 : 2));
                jr0.e0(androidComposeView.e.a);
            }
        };
        androidx.compose.ui.text.input.d dVar = new androidx.compose.ui.text.input.d(this);
        this.S = dVar;
        this.textInputService = (haa) d.a.invoke(dVar);
        this.U = new ul(context);
        this.V = androidx.compose.runtime.e.f(new androidx.compose.ui.text.font.a(new rl(context, 0), tl.a(context)), s57.d);
        Configuration configuration = context.getResources().getConfiguration();
        configuration.getClass();
        this.W = i4 >= 31 ? configuration.fontWeightAdjustment : 0;
        Configuration configuration2 = context.getResources().getConfiguration();
        configuration2.getClass();
        int layoutDirection = configuration2.getLayoutDirection();
        LayoutDirection layoutDirection2 = (layoutDirection == 0 || layoutDirection != 1) ? LayoutDirection.Ltr : LayoutDirection.Rtl;
        this.a0 = androidx.compose.runtime.e.f(layoutDirection2, ck6Var);
        this.b0 = new p57(14);
        int i5 = 2;
        this.c0 = new qy4(isInTouchMode() ? 1 : 2, new Function1<oy4, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$_inputModeManager$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m92invokeiuPiT84(((oy4) obj).a);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke-iuPiT84, reason: not valid java name */
            public final Boolean m92invokeiuPiT84(int i6) {
                boolean zRequestFocusFromTouch = true;
                if (i6 == 1) {
                    zRequestFocusFromTouch = this.this$0.isInTouchMode();
                } else if (i6 != 2) {
                    zRequestFocusFromTouch = false;
                } else if (this.this$0.isInTouchMode()) {
                    zRequestFocusFromTouch = this.this$0.requestFocusFromTouch();
                }
                return Boolean.valueOf(zRequestFocusFromTouch);
            }
        });
        final im imVar = new im();
        new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m96invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m96invoke() {
                imVar.getClass();
            }
        };
        TextToolbarStatus textToolbarStatus = TextToolbarStatus.Shown;
        this.d0 = imVar;
        this.g0 = new ee6(28);
        this.h0 = new es6(new Function0[16]);
        this.i0 = new c6(this, i5);
        this.j0 = new z4(this, 7);
        this.l0 = new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m94invoke() {
                MotionEvent motionEvent = this.this$0.e0;
                if (motionEvent != null) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 7 || actionMasked == 9) {
                        this.this$0.f0 = SystemClock.uptimeMillis();
                        AndroidComposeView androidComposeView = this.this$0;
                        androidComposeView.post(androidComposeView.i0);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m94invoke();
                return Unit.a;
            }
        };
        this.m0 = i4 >= 29 ? new zx0() : new j8c(18, false);
        setWillNotDraw(false);
        setFocusable(true);
        if (i4 >= 26) {
            gl.a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        setTransitionGroup(true);
        d7b.o(this, cVar2);
        getRoot().c(this);
        if (i4 >= 29) {
            el.a.a(this);
        }
        this.n0 = new ll4(this);
    }

    public static void a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).m();
            } else if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt);
            }
        }
    }

    public static Pair b(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            return new Pair(0, Integer.valueOf(size));
        }
        if (mode == 0) {
            return new Pair(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return new Pair(Integer.valueOf(size), Integer.valueOf(size));
        }
        g0.e();
        return null;
    }

    public static View c(int i2, View view) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (Intrinsics.b(declaredMethod.invoke(view, null), Integer.valueOf(i2))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    childAt.getClass();
                    View viewC = c(i2, childAt);
                    if (viewC != null) {
                        return viewC;
                    }
                }
            }
        }
        return null;
    }

    public static void e(androidx.compose.ui.node.e eVar) {
        eVar.o();
        es6 es6VarL = eVar.l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e((androidx.compose.ui.node.e) objArr[i3]);
                i3++;
            } while (i3 < i2);
        }
    }

    public static boolean g(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        if (Float.isInfinite(x) || Float.isNaN(x)) {
            return true;
        }
        float y = motionEvent.getY();
        if (Float.isInfinite(y) || Float.isNaN(y)) {
            return true;
        }
        float rawX = motionEvent.getRawX();
        if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
            return true;
        }
        float rawY = motionEvent.getRawY();
        return Float.isInfinite(rawY) || Float.isNaN(rawY);
    }

    private void setFontFamilyResolver(tu3 tu3Var) {
        this.V.setValue(tu3Var);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        this.a0.setValue(layoutDirection);
    }

    private final void setViewTreeOwners(xk xkVar) {
        this.N.setValue(xkVar);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        lk lkVar;
        sparseArray.getClass();
        if (Build.VERSION.SDK_INT < 26 || (lkVar = this.t) == null) {
            return;
        }
        x20.G(lkVar, sparseArray);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        this.l.l(this.a, false);
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        this.l.l(this.a, true);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    public final int d(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.H;
        removeCallbacks(this.i0);
        try {
            this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
            this.m0.f(this, fArr);
            f94.w(fArr, this.I);
            long jR = c94.r(lu0.c(motionEvent.getX(), motionEvent.getY()), fArr);
            this.L = lu0.c(motionEvent.getRawX() - vc7.b(jR), motionEvent.getRawY() - vc7.c(jR));
            boolean z = true;
            this.K = true;
            k(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.e0;
                boolean z2 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            this.r.m();
                        } else if (motionEvent2.getActionMasked() != 10 && z2) {
                            t(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                if (motionEvent.getToolType(0) != 3) {
                    z = false;
                }
                if (!z2 && z && actionMasked2 != 3 && actionMasked2 != 9 && h(motionEvent)) {
                    t(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.e0 = MotionEvent.obtainNoHistory(motionEvent);
                int iS = s(motionEvent);
                Trace.endSection();
                fl.a.a(this, null);
                this.K = false;
                return iS;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.K = false;
            throw th2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (!isAttachedToWindow()) {
            e(getRoot());
        }
        k(true);
        this.p = true;
        qk qkVar = (qk) this.f151h.b;
        Canvas canvas2 = qkVar.a;
        qkVar.a = canvas;
        getRoot().h(qkVar);
        qkVar.r(canvas2);
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((li7) arrayList.get(i2)).i();
            }
        }
        if (ViewLayer.r) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        arrayList.clear();
        this.p = false;
        ArrayList arrayList2 = this.o;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        float fA;
        jt3 jt3Var;
        motionEvent.getClass();
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            if (g(motionEvent) || !isAttachedToWindow()) {
                return super.dispatchGenericMotionEvent(motionEvent);
            }
            return (d(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f = -motionEvent.getAxisValue(26);
        Context context = getContext();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            Method method = n7b.a;
            fA = k7b.b(viewConfiguration);
        } else {
            fA = n7b.a(viewConfiguration, context);
        }
        j09 j09Var = new j09(fA * f, (i2 >= 26 ? k7b.a(viewConfiguration) : n7b.a(viewConfiguration, getContext())) * f, motionEvent.getEventTime());
        androidx.compose.ui.focus.d dVarJ = jr0.j(this.e.a);
        return (dVarJ == null || (jt3Var = dVarJ.f127h) == null || (!jt3Var.e() && !jt3Var.c(j09Var))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0154 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iU;
        androidx.compose.ui.node.f fVar;
        androidx.compose.ui.node.e eVar;
        motionEvent.getClass();
        boolean z = this.k0;
        z4 z4Var = this.j0;
        if (z) {
            removeCallbacks(z4Var);
            z4Var.run();
        }
        if (!g(motionEvent) && isAttachedToWindow()) {
            if (motionEvent.isFromSource(4098) && motionEvent.getToolType(0) == 1) {
                c cVar = this.l;
                AndroidComposeView androidComposeView = cVar.d;
                if (cVar.s()) {
                    int action = motionEvent.getAction();
                    if (action == 7 || action == 9) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        androidComposeView.k(true);
                        lj4 lj4Var = new lj4();
                        androidx.compose.ui.node.e root = androidComposeView.getRoot();
                        long jC = lu0.c(x, y);
                        zo5 zo5Var = androidx.compose.ui.node.e.R;
                        root.getClass();
                        androidx.compose.ui.node.i iVar = root.C;
                        iVar.f.W(androidx.compose.ui.node.f.A, iVar.f.N(jC), lj4Var, true, true);
                        ua9 ua9Var = (ua9) CollectionsKt.W(lj4Var);
                        ua9 ua9VarC = (ua9Var == null || (eVar = ua9Var.a.e) == null) ? null : sa2.C(eVar);
                        if (ua9VarC != null) {
                            bm6 bm6Var = ua9VarC.b;
                            androidx.compose.ui.node.f fVar2 = ua9VarC.a;
                            ta9 ta9VarC = ua9VarC.c();
                            va9 va9Var = (va9) bm6Var;
                            int i2 = va9Var.a;
                            androidx.compose.ui.node.e eVar2 = fVar2.e;
                            if (ta9VarC.b) {
                                ua9 ua9VarB = sa2.B(eVar2);
                                if (ua9VarB != null) {
                                    ua9VarC = ua9VarB;
                                }
                                fVar = ua9VarC.a;
                            } else {
                                fVar = fVar2;
                            }
                            if (ta9VarC.b(androidx.compose.ui.semantics.d.l) || fVar.a0() || androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(fVar2.e) != null) {
                                iU = Integer.MIN_VALUE;
                            } else {
                                iU = cVar.u(va9Var.a);
                            }
                        } else {
                            iU = Integer.MIN_VALUE;
                        }
                        boolean zDispatchGenericMotionEvent = androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                        int i3 = cVar.e;
                        if (i3 != iU) {
                            cVar.e = iU;
                            c.x(cVar, iU, 128, null, 12);
                            c.x(cVar, i3, 256, null, 12);
                        }
                        if (iU == Integer.MIN_VALUE) {
                            return zDispatchGenericMotionEvent;
                        }
                    } else if (action == 10) {
                        int i4 = cVar.e;
                        if (i4 == Integer.MIN_VALUE) {
                            return androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                        }
                        if (i4 != Integer.MIN_VALUE) {
                            cVar.e = Integer.MIN_VALUE;
                            c.x(cVar, Integer.MIN_VALUE, 128, null, 12);
                            c.x(cVar, i4, 256, null, 12);
                            return true;
                        }
                    }
                    return true;
                }
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 7) {
                    if (actionMasked == 10 && h(motionEvent)) {
                        if (motionEvent.getToolType(0) != 3) {
                            MotionEvent motionEvent2 = this.e0;
                            if (motionEvent2 != null) {
                                motionEvent2.recycle();
                            }
                            this.e0 = MotionEvent.obtainNoHistory(motionEvent);
                            this.k0 = true;
                            post(z4Var);
                            return false;
                        }
                        if (motionEvent.getButtonState() == 0) {
                            if ((d(motionEvent) & 1) != 0) {
                                return true;
                            }
                        }
                    } else if ((d(motionEvent) & 1) != 0) {
                        return true;
                    }
                } else if (i(motionEvent)) {
                    if ((d(motionEvent) & 1) != 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        androidx.compose.ui.focus.d dVarU;
        androidx.compose.ui.node.e eVar;
        keyEvent.getClass();
        if (!isFocused()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        wl5 wl5Var = this.g;
        wl5Var.getClass();
        androidx.compose.ui.focus.d dVar = wl5Var.b;
        if (dVar != null && (dVarU = d12.u(dVar)) != null) {
            androidx.compose.ui.node.f fVar = dVarU.l;
            wl5 wl5Var2 = null;
            if (fVar != null && (eVar = fVar.e) != null) {
                es6 es6Var = dVarU.o;
                int i2 = es6Var.c;
                if (i2 > 0) {
                    Object[] objArr = es6Var.a;
                    int i3 = 0;
                    do {
                        wl5 wl5Var3 = (wl5) objArr[i3];
                        if (Intrinsics.b(wl5Var3.d, eVar)) {
                            if (wl5Var2 == null) {
                                wl5Var2 = wl5Var3;
                                break;
                            }
                            androidx.compose.ui.node.e eVar2 = wl5Var3.d;
                            wl5 wl5Var4 = wl5Var2;
                            while (wl5Var4 != wl5Var3) {
                                wl5Var4 = wl5Var4.c;
                                if (wl5Var4 == null || !Intrinsics.b(wl5Var4.d, eVar2)) {
                                    wl5Var2 = wl5Var3;
                                    break;
                                }
                            }
                        }
                        i3++;
                    } while (i3 < i2);
                }
                if (wl5Var2 == null) {
                    wl5Var2 = dVarU.n;
                }
            }
            if (wl5Var2 != null) {
                if (wl5Var2.e(keyEvent)) {
                    return true;
                }
                return wl5Var2.c(keyEvent);
            }
        }
        j2b.h("KeyEvent can't be processed because this key input node is not active.");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.k0) {
            z4 z4Var = this.j0;
            removeCallbacks(z4Var);
            MotionEvent motionEvent2 = this.e0;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.k0 = false;
            } else {
                z4Var.run();
            }
        }
        if (!g(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || i(motionEvent))) {
            int iD = d(motionEvent);
            if ((iD & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iD & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void f(androidx.compose.ui.node.e eVar) {
        int i2 = 0;
        this.D.f(eVar, false);
        es6 es6VarL = eVar.l();
        int i3 = es6VarL.c;
        if (i3 > 0) {
            Object[] objArr = es6VarL.a;
            do {
                f((androidx.compose.ui.node.e) objArr[i2]);
                i2++;
            } while (i2 < i3);
        }
    }

    @Nullable
    public final View findViewByAccessibilityIdTraversal(int accessibilityId) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return c(accessibilityId, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @NotNull
    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this.z == null) {
            Context context = getContext();
            context.getClass();
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(context);
            this.z = androidViewsHandler;
            addView(androidViewsHandler);
        }
        AndroidViewsHandler androidViewsHandler2 = this.z;
        androidViewsHandler2.getClass();
        return androidViewsHandler2;
    }

    @Override // defpackage.mi7
    @Nullable
    public z90 getAutofill() {
        return this.t;
    }

    @Override // defpackage.mi7
    @NotNull
    public ea0 getAutofillTree() {
        return this.autofillTree;
    }

    @NotNull
    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    @Override // defpackage.mi7
    @NotNull
    public xe2 getDensity() {
        return this.d;
    }

    @Override // defpackage.mi7
    @NotNull
    public rt3 getFocusManager() {
        return this.e;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        Unit unit;
        rect.getClass();
        androidx.compose.ui.focus.d dVarJ = jr0.j(this.e.a);
        if (dVarJ != null) {
            bp8 bp8VarY = d12.y(dVarJ);
            rect.left = m96.c(bp8VarY.a);
            rect.top = m96.c(bp8VarY.b);
            rect.right = m96.c(bp8VarY.c);
            rect.bottom = m96.c(bp8VarY.d);
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // defpackage.mi7
    @NotNull
    public tu3 getFontFamilyResolver() {
        return (tu3) this.V.getValue();
    }

    @Override // defpackage.mi7
    @NotNull
    public ou3 getFontLoader() {
        return this.U;
    }

    @Override // defpackage.mi7
    @NotNull
    public bh4 getHapticFeedBack() {
        return this.b0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return !this.D.b.b.isEmpty();
    }

    @Override // defpackage.mi7
    @NotNull
    public py4 getInputModeManager() {
        return this.c0;
    }

    /* JADX INFO: renamed from: getLastMatrixRecalculationAnimationTime$ui_release, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, defpackage.mi7
    @NotNull
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.a0.getValue();
    }

    public long getMeasureIteration() {
        ka6 ka6Var = this.D;
        if (ka6Var.c) {
            return ka6Var.f;
        }
        zg0.p("measureIteration should be only used during the measure/layout pass");
        return 0L;
    }

    @Override // defpackage.mi7
    @NotNull
    public a28 getPointerIconService() {
        return this.n0;
    }

    @NotNull
    public androidx.compose.ui.node.e getRoot() {
        return this.root;
    }

    @NotNull
    public g09 getRootForTest() {
        return this.j;
    }

    @NotNull
    public xa9 getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // defpackage.mi7
    @NotNull
    public ep5 getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // defpackage.mi7
    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // defpackage.mi7
    @NotNull
    public androidx.compose.ui.node.j getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // defpackage.mi7
    @NotNull
    public haa getTextInputService() {
        return this.textInputService;
    }

    @Override // defpackage.mi7
    @NotNull
    public zaa getTextToolbar() {
        return this.d0;
    }

    @Override // defpackage.mi7
    @NotNull
    public j7b getViewConfiguration() {
        return this.E;
    }

    @Nullable
    public final xk getViewTreeOwners() {
        return (xk) this.N.getValue();
    }

    @Override // defpackage.mi7
    @NotNull
    public lsb getWindowInfo() {
        return this.f;
    }

    public final boolean h(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean i(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.e0) != null && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long j(long j) {
        p();
        long jR = c94.r(j, this.H);
        return lu0.c(vc7.b(this.L) + vc7.b(jR), vc7.c(this.L) + vc7.c(jR));
    }

    public final void k(boolean z) {
        Function0 function0;
        ka6 ka6Var = this.D;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        if (z) {
            try {
                function0 = this.l0;
            } finally {
                Trace.endSection();
            }
        } else {
            function0 = null;
        }
        if (ka6Var.c(function0)) {
            requestLayout();
        }
        ka6Var.a(false);
        Unit unit = Unit.a;
    }

    public final void l(li7 li7Var, boolean z) {
        boolean z2 = this.p;
        ArrayList arrayList = this.n;
        if (!z) {
            if (z2 || arrayList.remove(li7Var)) {
                return;
            }
            zg0.p("Failed requirement.");
            return;
        }
        if (!z2) {
            arrayList.add(li7Var);
            return;
        }
        ArrayList arrayList2 = this.o;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            this.o = arrayList2;
        }
        arrayList2.add(li7Var);
    }

    public final void m() {
        if (this.u) {
            getSnapshotObserver().a();
            this.u = false;
        }
        AndroidViewsHandler androidViewsHandler = this.z;
        if (androidViewsHandler != null) {
            a(androidViewsHandler);
        }
        while (true) {
            es6 es6Var = this.h0;
            if (!es6Var.j()) {
                return;
            }
            int i2 = es6Var.c;
            for (int i3 = 0; i3 < i2; i3++) {
                Object[] objArr = es6Var.a;
                Function0 function0 = (Function0) objArr[i3];
                objArr[i3] = null;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            if (i2 > 0) {
                int i4 = es6Var.c;
                if (i2 < i4) {
                    Object[] objArr2 = es6Var.a;
                    lz.g(objArr2, 0, objArr2, i2, i4);
                }
                int i5 = es6Var.c;
                int i6 = i5 - i2;
                int i7 = i5 - 1;
                if (i6 <= i7) {
                    int i8 = i6;
                    while (true) {
                        es6Var.a[i8] = null;
                        if (i8 == i7) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                es6Var.c = i6;
            }
        }
    }

    public final void n(androidx.compose.ui.node.e eVar) {
        eVar.getClass();
        c cVar = this.l;
        cVar.getClass();
        eVar.getClass();
        cVar.p = true;
        if (cVar.s()) {
            cVar.t(eVar);
        }
    }

    public final void o() {
        c cVar = this.l;
        cVar.p = true;
        if (!cVar.s() || cVar.v) {
            return;
        }
        cVar.v = true;
        cVar.g.post(cVar.w);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        qr5 lifecycle;
        ds5 ds5Var;
        lk lkVar;
        super.onAttachedToWindow();
        f(getRoot());
        e(getRoot());
        getSnapshotObserver().a.d();
        if (Build.VERSION.SDK_INT >= 26 && (lkVar = this.t) != null) {
            ca0.a.a(lkVar);
        }
        ds5 ds5VarD = xz8.D(this);
        q59 q59VarJ = l8c.j(this);
        xk viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (ds5VarD != null && q59VarJ != null && (ds5VarD != (ds5Var = viewTreeOwners.a) || q59VarJ != ds5Var))) {
            if (ds5VarD == null) {
                j2b.h("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            if (q59VarJ == null) {
                j2b.h("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
                return;
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.a.getLifecycle()) != null) {
                lifecycle.c(this);
            }
            ds5VarD.getLifecycle().a(this);
            xk xkVar = new xk(ds5VarD, q59VarJ);
            setViewTreeOwners(xkVar);
            Function1 function1 = this.O;
            if (function1 != null) {
                function1.invoke(xkVar);
            }
            this.O = null;
        }
        xk viewTreeOwners2 = getViewTreeOwners();
        viewTreeOwners2.getClass();
        viewTreeOwners2.a.getLifecycle().a(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.P);
        getViewTreeObserver().addOnScrollChangedListener(this.Q);
        getViewTreeObserver().addOnTouchModeChangeListener(this.R);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        this.S.getClass();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        context.getClass();
        this.d = new ye2(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
        int i2 = Build.VERSION.SDK_INT;
        if ((i2 >= 31 ? configuration.fontWeightAdjustment : 0) != this.W) {
            this.W = i2 >= 31 ? configuration.fontWeightAdjustment : 0;
            Context context2 = getContext();
            context2.getClass();
            setFontFamilyResolver(new androidx.compose.ui.text.font.a(new rl(context2, 0), tl.a(context2)));
        }
        this.configurationChangeObserver.invoke(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        editorInfo.getClass();
        this.S.getClass();
        editorInfo.getClass();
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        lk lkVar;
        qr5 lifecycle;
        super.onDetachedFromWindow();
        androidx.compose.runtime.snapshots.e eVar = getSnapshotObserver().a;
        vo9 vo9Var = eVar.g;
        if (vo9Var != null) {
            vo9Var.a();
        }
        eVar.b();
        xk viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (lifecycle = viewTreeOwners.a.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        if (Build.VERSION.SDK_INT >= 26 && (lkVar = this.t) != null) {
            ca0.a.b(lkVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.P);
        getViewTreeObserver().removeOnScrollChangedListener(this.Q);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.R);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        androidx.compose.ui.focus.c cVar = this.e;
        if (!z) {
            ju1.p(cVar.a, true);
            return;
        }
        androidx.compose.ui.focus.d dVar = cVar.a;
        if (dVar.e == FocusStateImpl.Inactive) {
            dVar.J(FocusStateImpl.Active);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.B = null;
        u();
        if (this.z != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        ka6 ka6Var = this.D;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                f(getRoot());
            }
            Pair pairB = b(i2);
            int iIntValue = ((Number) pairB.component1()).intValue();
            int iIntValue2 = ((Number) pairB.component2()).intValue();
            Pair pairB2 = b(i3);
            long jA = sa2.a(iIntValue, iIntValue2, ((Number) pairB2.component1()).intValue(), ((Number) pairB2.component2()).intValue());
            po1 po1Var = this.B;
            if (po1Var == null) {
                this.B = new po1(jA);
                this.C = false;
            } else {
                if (!(po1Var.a == jA)) {
                    this.C = true;
                }
            }
            po1 po1Var2 = ka6Var.f3467h;
            if (po1Var2 == null || po1Var2.a != jA) {
                if (ka6Var.c) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ka6Var.f3467h = new po1(jA);
                androidx.compose.ui.node.e eVar = ka6Var.a;
                eVar.O = true;
                ka6Var.b.a(eVar);
            }
            ka6Var.c(this.l0);
            setMeasuredDimension(getRoot().C.a, getRoot().C.b);
            if (this.z != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().C.a, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().C.b, 1073741824));
            }
            Unit unit = Unit.a;
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
        lk lkVar;
        if (Build.VERSION.SDK_INT < 26 || viewStructure == null || (lkVar = this.t) == null) {
            return;
        }
        ea0 ea0Var = lkVar.b;
        int size = ea0Var.a.size();
        aa0 aa0Var = aa0.a;
        int iA = aa0Var.a(viewStructure, size);
        for (Map.Entry entry : ea0Var.a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                j2b.c();
                return;
            }
            ViewStructure viewStructureB = aa0Var.b(viewStructure, iA);
            if (viewStructureB != null) {
                ba0 ba0Var = ba0.a;
                AutofillId autofillIdA = ba0Var.a(viewStructure);
                autofillIdA.getClass();
                ba0Var.g(viewStructureB, autofillIdA, iIntValue);
                aa0Var.d(viewStructureB, iIntValue, lkVar.a.getContext().getPackageName(), null, null);
                ba0Var.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        ds5Var.getClass();
        setShowLayoutBounds(kl4.g());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        if (this.b) {
            Function1 function1 = d.a;
            LayoutDirection layoutDirection = (i2 == 0 || i2 != 1) ? LayoutDirection.Ltr : LayoutDirection.Rtl;
            setLayoutDirection(layoutDirection);
            androidx.compose.ui.focus.c cVar = this.e;
            cVar.getClass();
            layoutDirection.getClass();
            cVar.c = layoutDirection;
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zG;
        this.f.a.setValue(Boolean.valueOf(z));
        super.onWindowFocusChanged(z);
        if (!z || getShowLayoutBounds() == (zG = kl4.g())) {
            return;
        }
        setShowLayoutBounds(zG);
        e(getRoot());
    }

    public final void p() {
        if (this.K) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            yx0 yx0Var = this.m0;
            float[] fArr = this.H;
            yx0Var.f(this, fArr);
            f94.w(fArr, this.I);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.G;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.L = lu0.c(f - iArr[0], f2 - iArr[1]);
        }
    }

    public final void q(androidx.compose.ui.node.e eVar) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (this.C && eVar != null) {
            while (eVar != null && eVar.x == LayoutNode$UsageByParent.InMeasureBlock) {
                eVar = eVar.j();
            }
            if (eVar == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long r(long j) {
        p();
        float fB = vc7.b(j) - vc7.b(this.L);
        float fC = vc7.c(j) - vc7.c(this.L);
        return c94.r(lu0.c(fB, fC), this.I);
    }

    public final int s(MotionEvent motionEvent) {
        Object objPrevious;
        in6 in6Var = this.q;
        ee6 ee6VarA = in6Var.a(motionEvent, this);
        ou0 ou0Var = this.r;
        if (ee6VarA == null) {
            ou0Var.m();
            return 0;
        }
        List list = (List) ee6VarA.b;
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((f28) objPrevious).e);
        f28 f28Var = (f28) objPrevious;
        if (f28Var != null) {
            this.a = f28Var.d;
        }
        int iL = ou0Var.l(ee6VarA, this, h(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iL & 1) != 0) {
            return iL;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        in6Var.c.delete(pointerId);
        in6Var.b.delete(pointerId);
        return iL;
    }

    public final void setConfigurationChangeObserver(@NotNull Function1<? super Configuration, Unit> function1) {
        function1.getClass();
        this.configurationChangeObserver = function1;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.lastMatrixRecalculationAnimationTime = j;
    }

    public final void setOnViewTreeOwnersAvailable(@NotNull Function1<? super xk, Unit> callback) {
        callback.getClass();
        xk viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            callback.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.O = callback;
    }

    @Override // defpackage.mi7
    public void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(MotionEvent motionEvent, int i2, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i2 != 9 && i2 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((actionIndex < 0 || i5 < actionIndex) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            long j2 = j(lu0.c(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = vc7.b(j2);
            pointerCoords.y = vc7.c(j2);
            i5++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i2, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        motionEventObtain.getClass();
        ee6 ee6VarA = this.q.a(motionEventObtain, this);
        ee6VarA.getClass();
        this.r.l(ee6VarA, this, true);
        motionEventObtain.recycle();
    }

    public final void u() {
        int[] iArr = this.G;
        getLocationOnScreen(iArr);
        long j = this.F;
        int i2 = c05.c;
        int i3 = (int) (j >> 32);
        boolean z = false;
        int i4 = iArr[0];
        if (i3 != i4 || ((int) (j & 4294967295L)) != iArr[1]) {
            this.F = r34.d(i4, iArr[1]);
            z = true;
        }
        this.D.a(z);
    }

    @Override // defpackage.mi7
    @NotNull
    public jk getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // defpackage.mi7
    @NotNull
    public uk getClipboardManager() {
        return this.clipboardManager;
    }

    @ff2
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static /* synthetic */ void getTextInputService$annotations() {
    }

    @NotNull
    public View getView() {
        return this;
    }
}
