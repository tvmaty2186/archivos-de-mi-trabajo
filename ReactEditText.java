package com.facebook.react.views.textinput;

import android.R;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.Overflow;
import com.facebook.react.views.scroll.ScrollEventType;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactBackgroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactForegroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactStrikethroughSpan;
import com.facebook.react.views.text.internal.span.ReactUnderlineSpan;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.al8;
import defpackage.caa;
import defpackage.d12;
import defpackage.d7b;
import defpackage.e13;
import defpackage.e94;
import defpackage.ey1;
import defpackage.f1;
import defpackage.f9a;
import defpackage.fy1;
import defpackage.g79;
import defpackage.hl8;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.ji7;
import defpackage.jl8;
import defpackage.jm;
import defpackage.jr0;
import defpackage.kh8;
import defpackage.lu0;
import defpackage.mq5;
import defpackage.my1;
import defpackage.n38;
import defpackage.n79;
import defpackage.pl8;
import defpackage.pt;
import defpackage.pv9;
import defpackage.qaa;
import defpackage.qba;
import defpackage.ra9;
import defpackage.rj8;
import defpackage.sh8;
import defpackage.sl8;
import defpackage.sq0;
import defpackage.t34;
import defpackage.t73;
import defpackage.th8;
import defpackage.tv;
import defpackage.uh8;
import defpackage.vh8;
import defpackage.vq5;
import defpackage.wh8;
import defpackage.yp1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0016\u0018\u00002\u00020\u0001:\u0003o\u0085\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u0017\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b#\u0010\u001dJ\u0019\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010\u0006J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b-\u0010\u001dJ\u0015\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020(¢\u0006\u0004\b/\u0010+J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0014¢\u0006\u0004\b1\u0010\u0017J\u0015\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u00020(¢\u0006\u0004\b3\u0010+J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020(¢\u0006\u0004\b5\u0010+J\u0015\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0014¢\u0006\u0004\b7\u0010\u0017J\u0015\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0014¢\u0006\u0004\b9\u0010\u0017J\u0015\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u0014¢\u0006\u0004\b;\u0010\u0017J\u0017\u0010>\u001a\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u00042\b\u0010@\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bA\u0010\u001dR\"\u0010D\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\u0017R\"\u0010L\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u0006R\"\u0010P\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010\u0006R\"\u0010T\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bQ\u0010C\u001a\u0004\bR\u0010E\"\u0004\bS\u0010\u0017R$\u0010Z\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010\u001dR*\u0010b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010j\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010n\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bk\u0010C\u001a\u0004\bl\u0010E\"\u0004\bm\u0010\u0017R\"\u0010t\u001a\b\u0018\u00010oR\u00020\u00008B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR.\u0010y\u001a\u0004\u0018\u00010\u001a2\b\u0010u\u001a\u0004\u0018\u00010\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010V\u001a\u0004\bw\u0010X\"\u0004\bx\u0010\u001dR\"\u0010z\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bz\u0010C\u001a\u0004\bz\u0010E\"\u0004\b{\u0010\u0017R$\u0010|\u001a\u00020\u00142\u0006\u0010|\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b}\u0010E\"\u0004\b~\u0010\u0017R&\u0010\u0081\u0001\u001a\u00020\u00022\u0006\u0010u\u001a\u00020\u00028@@@X\u0080\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010J\"\u0005\b\u0080\u0001\u0010\u0006R'\u0010\u0084\u0001\u001a\u00020\u00022\u0006\u0010u\u001a\u00020\u00028@@@X\u0080\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010J\"\u0005\b\u0083\u0001\u0010\u0006¨\u0006\u0086\u0001"}, d2 = {"Lcom/facebook/react/views/textinput/ReactEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "", "lineHeight", "", "setLineHeight", "(I)V", "Lyp1;", "contentSizeWatcher", "setContentSizeWatcher", "(Lyp1;)V", "Ln79;", "scrollWatcher", "setScrollWatcher", "(Ln79;)V", "Lra9;", "selectionWatcher", "setSelectionWatcher$ReactAndroid_release", "(Lra9;)V", "setSelectionWatcher", "", "onKeyPress", "setOnKeyPress", "(Z)V", "type", "setInputType", "", "placeholder", "setPlaceholder", "(Ljava/lang/String;)V", TtmlNode.ATTR_TTS_FONT_FAMILY, "setFontFamily", "fontWeightString", "setFontWeight", "fontStyleString", "setFontStyle", "fontFeatureSettings", "setFontFeatureSettings", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "", "borderRadius", "setBorderRadius", "(F)V", "style", "setBorderStyle", "letterSpacingPt", "setLetterSpacingPt", "allowFontScaling", "setAllowFontScaling", TtmlNode.ATTR_TTS_FONT_SIZE, "setFontSize", "maxFontSizeMultiplier", "setMaxFontSizeMultiplier", "autoFocus", "setAutoFocus", "selectTextOnFocus", "setSelectTextOnFocus", "contextMenuHidden", "setContextMenuHidden", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "setEventDispatcher", "(Lcom/facebook/react/uimanager/events/EventDispatcher;)V", "overflow", "setOverflow", "i", "Z", "isSettingTextFromJS", "()Z", "setSettingTextFromJS", "l", "I", "getNativeEventCount", "()I", "setNativeEventCount", "nativeEventCount", "n", "getStagedInputType", "setStagedInputType", "stagedInputType", "o", "getContainsImages", "setContainsImages", "containsImages", "p", "Ljava/lang/String;", "getSubmitBehavior", "()Ljava/lang/String;", "setSubmitBehavior", "submitBehavior", "", CampaignEx.JSON_KEY_AD_Q, "Ljava/util/List;", "getDragAndDropFilter", "()Ljava/util/List;", "setDragAndDropFilter", "(Ljava/util/List;)V", "dragAndDropFilter", "Lpv9;", "J", "Lpv9;", "getStateWrapper", "()Lpv9;", "setStateWrapper", "(Lpv9;)V", "stateWrapper", "K", "getDisableTextDiffing$ReactAndroid_release", "setDisableTextDiffing$ReactAndroid_release", "disableTextDiffing", "Lth8;", "M", "Lth8;", "getTextWatcherDelegator", "()Lth8;", "textWatcherDelegator", "value", "N", "getReturnKeyType", "setReturnKeyType", "returnKeyType", "isSettingTextFromState", "setSettingTextFromState", "disableFullscreenUI", "getDisableFullscreenUI", "setDisableFullscreenUI", "getGravityHorizontal$ReactAndroid_release", "setGravityHorizontal$ReactAndroid_release", "gravityHorizontal", "getGravityVertical$ReactAndroid_release", "setGravityVertical$ReactAndroid_release", "gravityVertical", "sh8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ReactEditText extends AppCompatEditText {
    public static final QwertyKeyListener O;
    public String A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public String H;
    public Overflow I;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public pv9 stateWrapper;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public boolean disableTextDiffing;
    public EventDispatcher L;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public th8 textWatcherDelegator;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public String returnKeyType;
    public final InputMethodManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean isSettingTextFromJS;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int nativeEventCount;
    public CopyOnWriteArrayList m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int stagedInputType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean containsImages;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String submitBehavior;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public List dragAndDropFilter;
    public boolean r;
    public ra9 s;
    public yp1 t;
    public n79 u;
    public sh8 v;
    public boolean w;
    public boolean x;
    public final f9a y;
    public boolean z;

    static {
        QwertyKeyListener instanceForFullKeyboard = QwertyKeyListener.getInstanceForFullKeyboard();
        instanceForFullKeyboard.getClass();
        O = instanceForFullKeyboard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactEditText(qba qbaVar) {
        super(qbaVar);
        qbaVar.getClass();
        this.f949h = "ReactEditText";
        this.B = -1;
        this.C = -1;
        this.I = Overflow.VISIBLE;
        Object systemService = qbaVar.getSystemService("input_method");
        systemService.getClass();
        this.g = (InputMethodManager) systemService;
        this.j = getGravity() & 8388615;
        this.k = getGravity() & 112;
        this.nativeEventCount = 0;
        this.isSettingTextFromJS = false;
        this.r = false;
        this.m = null;
        this.stagedInputType = getInputType();
        if (this.v == null) {
            this.v = new sh8();
        }
        this.u = null;
        this.y = new f9a();
        b();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26 && i2 <= 27) {
            setLayerType(1, null);
        }
        d7b.o(this, new vh8(this, isFocusable(), getImportantForAccessibility()));
        uh8 uh8Var = new uh8(this);
        setCustomSelectionActionModeCallback(uh8Var);
        setCustomInsertionActionModeCallback(uh8Var);
    }

    private final th8 getTextWatcherDelegator() {
        if (this.textWatcherDelegator == null) {
            this.textWatcherDelegator = new th8(this);
        }
        return this.textWatcherDelegator;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        textWatcher.getClass();
        if (this.m == null) {
            this.m = new CopyOnWriteArrayList();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(textWatcher);
        }
    }

    public final void b() {
        f9a f9aVar = this.y;
        setTextSize(0, f9aVar.a());
        float fB = f9aVar.b();
        if (Float.isNaN(fB)) {
            return;
        }
        setLetterSpacing(fB);
    }

    public final int c(int i2) {
        int length = 0;
        if (getText() != null) {
            Editable text = getText();
            if (text == null) {
                j2b.h("Required value was null.");
                return 0;
            }
            length = text.length();
        }
        return (int) Math.max(0.0d, Math.min(i2, length));
    }

    public final void d() {
        if (Build.VERSION.SDK_INT > 28 || !isInTouchMode()) {
            super.clearFocus();
        } else {
            View rootView = getRootView();
            rootView.getClass();
            ViewGroup viewGroup = (ViewGroup) rootView;
            int descendantFocusability = viewGroup.getDescendantFocusability();
            viewGroup.setDescendantFocusability(393216);
            super.clearFocus();
            viewGroup.setDescendantFocusability(descendantFocusability);
        }
        this.g.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public final boolean e() {
        return (getInputType() & 131072) != 0;
    }

    public final void f(int i2, int i3) {
        if (i2 == -1 || i3 == -1) {
            return;
        }
        super.setSelection(c(i2), c(i3));
    }

    public final void finalize() {
        jm jmVar = qaa.a;
        qaa.b.remove(Integer.valueOf(getId()));
    }

    public final void g(sl8 sl8Var) {
        f9a f9aVar;
        boolean z;
        if ((getInputType() & 144) == 0 || !Intrinsics.b(getText(), sl8Var.a)) {
            int i2 = sl8Var.b;
            Spannable spannable = sl8Var.a;
            if (i2 >= this.nativeEventCount) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
                Editable text = getText();
                if (text == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                boolean z2 = false;
                Object[] spans = text.getSpans(0, length(), Object.class);
                int length = spans.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    Object obj = spans[i3];
                    int spanFlags = text.getSpanFlags(obj);
                    boolean z3 = (spanFlags & 33) != 33 ? z2 : true;
                    if (obj instanceof al8) {
                        text.removeSpan(obj);
                    }
                    if (z3) {
                        int spanStart = text.getSpanStart(obj);
                        int spanEnd = text.getSpanEnd(obj);
                        text.removeSpan(obj);
                        if (spanStart <= spannableStringBuilder.length() && spanEnd <= spannableStringBuilder.length()) {
                            int i4 = spanStart;
                            while (true) {
                                if (i4 >= spanEnd) {
                                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                                    break;
                                } else if (text.charAt(i4) != spannableStringBuilder.charAt(i4)) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                    i3++;
                    z2 = false;
                }
                f1 f1VarM = mq5.M(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ReactAbsoluteSizeSpan.class));
                while (true) {
                    boolean zHasNext = f1VarM.hasNext();
                    f9aVar = this.y;
                    if (!zHasNext) {
                        break;
                    }
                    Object next = f1VarM.next();
                    ReactAbsoluteSizeSpan reactAbsoluteSizeSpan = (ReactAbsoluteSizeSpan) next;
                    reactAbsoluteSizeSpan.getClass();
                    if (reactAbsoluteSizeSpan.getSize() == f9aVar.a()) {
                        spannableStringBuilder.removeSpan(next);
                    }
                }
                f1 f1VarM2 = mq5.M(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ReactBackgroundColorSpan.class));
                while (f1VarM2.hasNext()) {
                    Object next2 = f1VarM2.next();
                    ReactBackgroundColorSpan reactBackgroundColorSpan = (ReactBackgroundColorSpan) next2;
                    reactBackgroundColorSpan.getClass();
                    int backgroundColor = reactBackgroundColorSpan.getBackgroundColor();
                    Integer numD = lu0.D(this);
                    if (numD != null && backgroundColor == numD.intValue()) {
                        spannableStringBuilder.removeSpan(next2);
                    }
                }
                f1 f1VarM3 = mq5.M(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ReactForegroundColorSpan.class));
                while (f1VarM3.hasNext()) {
                    Object next3 = f1VarM3.next();
                    ReactForegroundColorSpan reactForegroundColorSpan = (ReactForegroundColorSpan) next3;
                    reactForegroundColorSpan.getClass();
                    if (reactForegroundColorSpan.getForegroundColor() == getCurrentTextColor()) {
                        spannableStringBuilder.removeSpan(next3);
                    }
                }
                f1 f1VarM4 = mq5.M(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ReactStrikethroughSpan.class));
                while (f1VarM4.hasNext()) {
                    Object next4 = f1VarM4.next();
                    if ((getPaintFlags() & 16) != 0) {
                        spannableStringBuilder.removeSpan(next4);
                    }
                }
                f1 f1VarM5 = mq5.M(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ReactUnderlineSpan.class));
                while (f1VarM5.hasNext()) {
                    Object next5 = f1VarM5.next();
                    if ((getPaintFlags() & 8) != 0) {
                        spannableStringBuilder.removeSpan(next5);
                    }
                }
                f1 f1VarM6 = mq5.M(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ey1.class));
                while (f1VarM6.hasNext()) {
                    Object next6 = f1VarM6.next();
                    ey1 ey1Var = (ey1) next6;
                    ey1Var.getClass();
                    if (ey1Var.a == f9aVar.b()) {
                        spannableStringBuilder.removeSpan(next6);
                    }
                }
                f1 f1VarM7 = mq5.M(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), my1.class));
                while (f1VarM7.hasNext()) {
                    Object next7 = f1VarM7.next();
                    my1 my1Var = (my1) next7;
                    my1Var.getClass();
                    int i5 = my1Var.a;
                    if (i5 == -1) {
                        i5 = 0;
                    }
                    if (i5 == this.C && Intrinsics.b(my1Var.d, this.A)) {
                        int i6 = my1Var.b;
                        if (i6 == -1) {
                            i6 = 400;
                        }
                        if (i6 == this.B && Intrinsics.b(my1Var.c, getFontFeatureSettings())) {
                            spannableStringBuilder.removeSpan(next7);
                        }
                    }
                }
                this.containsImages = sl8Var.c;
                this.disableTextDiffing = true;
                if (spannable.length() == 0) {
                    setText((CharSequence) null);
                    z = false;
                } else {
                    Editable text2 = getText();
                    if (text2 == null) {
                        j2b.h("Required value was null.");
                        return;
                    } else {
                        z = false;
                        text2.replace(0, length(), spannableStringBuilder);
                    }
                }
                this.disableTextDiffing = z;
                int breakStrategy = getBreakStrategy();
                int i7 = sl8Var.f4134i;
                if (breakStrategy != i7) {
                    setBreakStrategy(i7);
                }
                k();
            }
        }
    }

    public final boolean getContainsImages() {
        return this.containsImages;
    }

    /* JADX INFO: renamed from: getDisableFullscreenUI, reason: from getter */
    public final boolean getR() {
        return this.r;
    }

    /* JADX INFO: renamed from: getDisableTextDiffing$ReactAndroid_release, reason: from getter */
    public final boolean getDisableTextDiffing() {
        return this.disableTextDiffing;
    }

    @Nullable
    public final List<String> getDragAndDropFilter() {
        return this.dragAndDropFilter;
    }

    public final int getGravityHorizontal$ReactAndroid_release() {
        return getGravity() & 8388615;
    }

    public final int getGravityVertical$ReactAndroid_release() {
        return getGravity() & 112;
    }

    public final int getNativeEventCount() {
        return this.nativeEventCount;
    }

    @Nullable
    public final String getReturnKeyType() {
        return this.returnKeyType;
    }

    public final int getStagedInputType() {
        return this.stagedInputType;
    }

    @Nullable
    public final pv9 getStateWrapper() {
        return this.stateWrapper;
    }

    @Nullable
    public final String getSubmitBehavior() {
        return this.submitBehavior;
    }

    public final void h() {
        yp1 yp1Var = this.t;
        if (yp1Var != null) {
            hl8 hl8Var = (hl8) yp1Var;
            ReactEditText reactEditText = hl8Var.a;
            int width = reactEditText.getWidth();
            int height = reactEditText.getHeight();
            if (reactEditText.getLayout() != null) {
                width = reactEditText.getCompoundPaddingRight() + reactEditText.getLayout().getWidth() + reactEditText.getCompoundPaddingLeft();
                height = reactEditText.getCompoundPaddingBottom() + reactEditText.getLayout().getHeight() + reactEditText.getCompoundPaddingTop();
            }
            if (width != hl8Var.d || height != hl8Var.e) {
                hl8Var.e = height;
                hl8Var.d = width;
                EventDispatcher eventDispatcher = hl8Var.b;
                if (eventDispatcher != null) {
                    eventDispatcher.d(new kh8(jr0.S(width), hl8Var.c, jr0.S(height), reactEditText.getId()));
                }
            }
        }
        ReactContext reactContextW = jr0.w(this);
        if (this.stateWrapper != null || reactContextW.isBridgeless()) {
            return;
        }
        jl8 jl8Var = new jl8(this);
        UIManagerModule uIManagerModule = (UIManagerModule) reactContextW.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), jl8Var);
        }
    }

    public final boolean i() {
        boolean zRequestFocus = super.requestFocus(130, null);
        if (isInTouchMode() && getShowSoftInputOnFocus()) {
            this.g.showSoftInput(this, 0);
        }
        return zRequestFocus;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                j2b.h("Required value was null.");
                return;
            }
            f1 f1VarM = mq5.M((caa[]) text.getSpans(0, text.length(), caa.class));
            while (f1VarM.hasNext()) {
                if (((t34) ((caa) f1VarM.next())).l == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View
    public final boolean isLayoutRequested() {
        return false;
    }

    public final boolean j() {
        String str = this.submitBehavior;
        if (str == null) {
            return !e();
        }
        return str.equals("submit") || str.equals("blurAndSubmit");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    public final void k() {
        if (this.stateWrapper == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z = text == null || text.length() == 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (text != null && !z) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e) {
                ReactSoftExceptionLogger.logSoftException(this.f949h, e);
            }
        }
        if (z) {
            if (getHint() != null) {
                CharSequence hint = getHint();
                hint.getClass();
                if (hint.length() > 0) {
                    spannableStringBuilder.append(getHint());
                } else if (e94.x(getId()) != 2) {
                    spannableStringBuilder.append((CharSequence) "I");
                }
            } else if (e94.x(getId()) != 2) {
                spannableStringBuilder.append((CharSequence) "I");
            }
        }
        f9a f9aVar = this.y;
        spannableStringBuilder.setSpan(new ReactAbsoluteSizeSpan(f9aVar.a()), 0, spannableStringBuilder.length(), 16711698);
        spannableStringBuilder.setSpan(new ReactForegroundColorSpan(getCurrentTextColor()), 0, spannableStringBuilder.length(), 16711698);
        Integer numD = lu0.D(this);
        if (numD != null && numD.intValue() != 0) {
            spannableStringBuilder.setSpan(new ReactBackgroundColorSpan(numD.intValue()), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 16) != 0) {
            spannableStringBuilder.setSpan(new ReactStrikethroughSpan(), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            spannableStringBuilder.setSpan(new ReactUnderlineSpan(), 0, spannableStringBuilder.length(), 16711698);
        }
        float fB = f9aVar.b();
        if (!Float.isNaN(fB)) {
            spannableStringBuilder.setSpan(new ey1(fB), 0, spannableStringBuilder.length(), 16711698);
        }
        if (this.C != -1 || this.B != -1 || this.A != null || getFontFeatureSettings() != null) {
            int i2 = this.C;
            int i3 = this.B;
            String fontFeatureSettings = getFontFeatureSettings();
            String str = this.A;
            AssetManager assets = getContext().getAssets();
            assets.getClass();
            spannableStringBuilder.setSpan(new my1(i2, i3, fontFeatureSettings, str, assets), 0, spannableStringBuilder.length(), 16711698);
        }
        float fC = f9aVar.c();
        if (!Float.isNaN(fC)) {
            spannableStringBuilder.setSpan(new fy1(fC), 0, spannableStringBuilder.length(), 16711698);
        }
        spannableStringBuilder.setSpan(new pl8(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        jm jmVar = qaa.a;
        qaa.b.put(Integer.valueOf(getId()), spannableStringBuilder);
    }

    public final void l() {
        String str = this.returnKeyType;
        int i2 = 6;
        if (str != null) {
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        i2 = 7;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        i2 = 3;
                    }
                    break;
                case 3304:
                    if (str.equals("go")) {
                        i2 = 2;
                    }
                    break;
                case 3089282:
                    str.equals("done");
                    break;
                case 3377907:
                    if (str.equals("next")) {
                        i2 = 5;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        i2 = 1;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        i2 = 4;
                    }
                    break;
            }
        }
        if (this.r) {
            i2 |= 33554432;
        }
        setImeOptions(i2);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setTextIsSelectable(true);
        f(selectionStart, selectionEnd);
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                j2b.h("Required value was null.");
                return;
            }
            f1 f1VarM = mq5.M((caa[]) text.getSpans(0, text.length(), caa.class));
            while (f1VarM.hasNext()) {
                pt ptVar = ((t34) ((caa) f1VarM.next())).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
                ptVar.e = true;
                ptVar.d();
            }
        }
        if (this.D && !this.F) {
            i();
        }
        this.F = true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        rj8 rj8Var = d12.c;
        if (rj8Var.enableBridgelessArchitecture() && rj8Var.enableFontScaleChangesUpdatingLayout()) {
            b();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean zEquals;
        editorInfo.getClass();
        ReactContext reactContextW = jr0.w(this);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && this.x) {
            EventDispatcher eventDispatcher = this.L;
            if (eventDispatcher == null) {
                j2b.h("Required value was null.");
                return null;
            }
            inputConnectionOnCreateInputConnection = new wh8((t73) inputConnectionOnCreateInputConnection, reactContextW, this, eventDispatcher);
        }
        if (e()) {
            String str = this.submitBehavior;
            if (str == null) {
                zEquals = !e();
            } else {
                zEquals = str.equals("blurAndSubmit");
            }
            if (zEquals || j()) {
                editorInfo.imeOptions &= -1073741825;
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                j2b.h("Required value was null.");
                return;
            }
            f1 f1VarM = mq5.M((caa[]) text.getSpans(0, text.length(), caa.class));
            while (f1VarM.hasNext()) {
                pt ptVar = ((t34) ((caa) f1VarM.next())).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
                ptVar.e = false;
                ptVar.d();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        dragEvent.getClass();
        List list = this.dragAndDropFilter;
        if (list != null && dragEvent.getAction() == 1) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (dragEvent.getClipDescription().hasMimeType((String) it.next())) {
                }
            }
            return false;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.I != Overflow.VISIBLE) {
            lu0.p(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                j2b.h("Required value was null.");
                return;
            }
            f1 f1VarM = mq5.M((caa[]) text.getSpans(0, text.length(), caa.class));
            while (f1VarM.hasNext()) {
                pt ptVar = ((t34) ((caa) f1VarM.next())).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
                ptVar.e = true;
                ptVar.d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        ra9 ra9Var;
        super.onFocusChanged(z, i2, rect);
        if (!z || (ra9Var = this.s) == null || ra9Var == null) {
            return;
        }
        ((hl8) ra9Var).a(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        keyEvent.getClass();
        if (i2 != 66 || e()) {
            return super.onKeyUp(i2, keyEvent);
        }
        this.g.hideSoftInputFromWindow(getWindowToken(), 0);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        h();
        if (this.G && isFocused()) {
            selectAll();
            this.G = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        n79 n79Var = this.u;
        if (n79Var != null) {
            hl8 hl8Var = (hl8) n79Var;
            ReactEditText reactEditText = hl8Var.a;
            if (hl8Var.d == i2 && hl8Var.e == i3) {
                return;
            }
            n38 n38Var = g79.r;
            g79 g79VarN = tv.N(hl8Var.c, reactEditText.getId(), ScrollEventType.SCROLL, i2, i3, 0.0f, 0.0f, 0, 0, reactEditText.getWidth(), reactEditText.getHeight());
            EventDispatcher eventDispatcher = hl8Var.b;
            if (eventDispatcher != null) {
                eventDispatcher.d(g79VarN);
            }
            hl8Var.d = i2;
            hl8Var.e = i3;
        }
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i2, int i3) {
        ra9 ra9Var;
        super.onSelectionChanged(i2, i3);
        if (this.s == null || !hasFocus() || (ra9Var = this.s) == null) {
            return;
        }
        ((hl8) ra9Var).a(i2, i3);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                j2b.h("Required value was null.");
                return;
            }
            f1 f1VarM = mq5.M((caa[]) text.getSpans(0, text.length(), caa.class));
            while (f1VarM.hasNext()) {
                pt ptVar = ((t34) ((caa) f1VarM.next())).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
                ptVar.e = false;
                ptVar.d();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i2) {
        if (i2 == 16908322) {
            i2 = R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(i2);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.w = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.w) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.w = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        textWatcher.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(textWatcher);
            if (copyOnWriteArrayList.isEmpty()) {
                this.m = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    public final void setAllowFontScaling(boolean allowFontScaling) {
        f9a f9aVar = this.y;
        if (f9aVar.a != allowFontScaling) {
            f9aVar.a = allowFontScaling;
            b();
        }
    }

    public final void setAutoFocus(boolean autoFocus) {
        this.D = autoFocus;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        lu0.n0(this, Integer.valueOf(color));
    }

    public final void setBorderRadius(float borderRadius) {
        lu0.p0(this, (BorderRadiusProp) BorderRadiusProp.getEntries().get(BorderRadiusProp.BORDER_RADIUS.ordinal()), Float.isNaN(borderRadius) ? null : new vq5(jr0.S(borderRadius), LengthPercentageType.POINT));
    }

    public final void setBorderStyle(@Nullable String style) {
        BorderStyle borderStyleA;
        if (style == null) {
            borderStyleA = null;
        } else {
            BorderStyle.Companion.getClass();
            borderStyleA = sq0.a(style);
        }
        lu0.q0(this, borderStyleA);
    }

    public final void setContainsImages(boolean z) {
        this.containsImages = z;
    }

    public final void setContentSizeWatcher(@Nullable yp1 contentSizeWatcher) {
        this.t = contentSizeWatcher;
    }

    public final void setContextMenuHidden(boolean contextMenuHidden) {
        this.E = contextMenuHidden;
    }

    public final void setDisableFullscreenUI(boolean z) {
        this.r = z;
        l();
    }

    public final void setDisableTextDiffing$ReactAndroid_release(boolean z) {
        this.disableTextDiffing = z;
    }

    public final void setDragAndDropFilter(@Nullable List<String> list) {
        this.dragAndDropFilter = list;
    }

    public final void setEventDispatcher(@Nullable EventDispatcher eventDispatcher) {
        this.L = eventDispatcher;
    }

    public final void setFontFamily(@Nullable String fontFamily) {
        this.A = fontFamily;
        this.z = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(@Nullable String fontFeatureSettings) {
        if (Intrinsics.b(fontFeatureSettings, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(fontFeatureSettings);
        this.z = true;
    }

    public final void setFontSize(float fontSize) {
        this.y.b = fontSize;
        b();
    }

    public final void setFontStyle(@Nullable String fontStyleString) {
        int iP = iw6.P(fontStyleString);
        if (iP != this.C) {
            this.C = iP;
            this.z = true;
        }
    }

    public final void setFontWeight(@Nullable String fontWeightString) {
        int iR = iw6.R(fontWeightString);
        if (iR != this.B) {
            this.B = iR;
            this.z = true;
        }
    }

    public final void setGravityHorizontal$ReactAndroid_release(int i2) {
        if (i2 == 0) {
            i2 = this.j;
        }
        setGravity(i2 | (getGravity() & (-8388616)));
    }

    public final void setGravityVertical$ReactAndroid_release(int i2) {
        if (i2 == 0) {
            i2 = this.k;
        }
        setGravity(i2 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int type) {
        Typeface typeface = super.getTypeface();
        super.setInputType(type);
        this.stagedInputType = type;
        super.setTypeface(typeface);
        if (e()) {
            setSingleLine(false);
        }
        if (this.v == null) {
            this.v = new sh8();
        }
        sh8 sh8Var = this.v;
        if (sh8Var != null) {
            sh8Var.a = type;
        }
        super.setKeyListener(sh8Var);
    }

    public final void setLetterSpacingPt(float letterSpacingPt) {
        this.y.d = letterSpacingPt;
        b();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int lineHeight) {
        this.y.c = lineHeight;
    }

    public final void setMaxFontSizeMultiplier(float maxFontSizeMultiplier) {
        f9a f9aVar = this.y;
        if (maxFontSizeMultiplier == f9aVar.g) {
            return;
        }
        f9aVar.e(maxFontSizeMultiplier);
        b();
    }

    public final void setNativeEventCount(int i2) {
        this.nativeEventCount = i2;
    }

    public final void setOnKeyPress(boolean onKeyPress) {
        this.x = onKeyPress;
    }

    public final void setOverflow(@Nullable String overflow) {
        if (overflow == null) {
            this.I = Overflow.VISIBLE;
        } else {
            Overflow.Companion.getClass();
            Overflow overflowA = ji7.a(overflow);
            if (overflowA == null) {
                overflowA = Overflow.VISIBLE;
            }
            this.I = overflowA;
        }
        invalidate();
    }

    public final void setPlaceholder(@Nullable String placeholder) {
        if (Intrinsics.b(placeholder, this.H)) {
            return;
        }
        this.H = placeholder;
        setHint(placeholder);
    }

    public final void setReturnKeyType(@Nullable String str) {
        this.returnKeyType = str;
        l();
    }

    public final void setScrollWatcher(@Nullable n79 scrollWatcher) {
        this.u = scrollWatcher;
    }

    public final void setSelectTextOnFocus(boolean selectTextOnFocus) {
        super.setSelectAllOnFocus(selectTextOnFocus);
        this.G = selectTextOnFocus;
    }

    public final void setSelectionWatcher$ReactAndroid_release(@Nullable ra9 selectionWatcher) {
        this.s = selectionWatcher;
    }

    public final void setSettingTextFromJS(boolean z) {
        this.isSettingTextFromJS = z;
    }

    public final void setStagedInputType(int i2) {
        this.stagedInputType = i2;
    }

    public final void setStateWrapper(@Nullable pv9 pv9Var) {
        this.stateWrapper = pv9Var;
    }

    public final void setSubmitBehavior(@Nullable String str) {
        this.submitBehavior = str;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        drawable.getClass();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                j2b.h("Required value was null.");
                return false;
            }
            f1 f1VarM = mq5.M((caa[]) text.getSpans(0, text.length(), caa.class));
            while (f1VarM.hasNext()) {
                if (((t34) ((caa) f1VarM.next())).l == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    public final void setSettingTextFromState(boolean z) {
    }
}
