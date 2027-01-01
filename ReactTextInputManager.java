package com.facebook.react.views.textinput;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.QwertyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.views.scroll.ScrollEventType;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.bl8;
import defpackage.caa;
import defpackage.ch8;
import defpackage.d12;
import defpackage.dk8;
import defpackage.ek8;
import defpackage.ff2;
import defpackage.h13;
import defpackage.hl8;
import defpackage.il8;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.j56;
import defpackage.jl5;
import defpackage.jm;
import defpackage.jr0;
import defpackage.k79;
import defpackage.lb0;
import defpackage.ll8;
import defpackage.lu0;
import defpackage.lw8;
import defpackage.mp5;
import defpackage.nl8;
import defpackage.no0;
import defpackage.ol8;
import defpackage.pj8;
import defpackage.pq1;
import defpackage.pv9;
import defpackage.qaa;
import defpackage.qba;
import defpackage.qh1;
import defpackage.qhc;
import defpackage.qub;
import defpackage.s63;
import defpackage.sl8;
import defpackage.sq0;
import defpackage.t76;
import defpackage.vq5;
import defpackage.xi3;
import defpackage.xl8;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0017\u0018\u0000 ¼\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002½\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J)\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\b\"\u0010#J)\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010$J\u001f\u0010'\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u001bH\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u00103\u001a\u00020,H\u0007¢\u0006\u0004\b4\u0010/J!\u00106\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b6\u00102J!\u00108\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b8\u00102J!\u0010:\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bA\u00102J\u001f\u0010C\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010B\u001a\u00020<H\u0007¢\u0006\u0004\bC\u0010?J!\u0010E\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bE\u00102J\u001f\u0010G\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010F\u001a\u00020<H\u0007¢\u0006\u0004\bG\u0010?J\u001f\u0010I\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010H\u001a\u00020<H\u0007¢\u0006\u0004\bI\u0010?J\u001f\u0010K\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010J\u001a\u00020<H\u0007¢\u0006\u0004\bK\u0010?J\u001f\u0010M\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010L\u001a\u00020,H\u0007¢\u0006\u0004\bM\u0010/J\u001f\u0010O\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010N\u001a\u00020<H\u0007¢\u0006\u0004\bO\u0010?J!\u0010Q\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bQ\u00102J!\u0010S\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bS\u0010TJ!\u0010U\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bU\u0010TJ!\u0010V\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bV\u0010TJ!\u0010W\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bW\u0010TJ\u001f\u0010Y\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010X\u001a\u00020<H\u0007¢\u0006\u0004\bY\u0010?J\u001f\u0010[\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020<H\u0007¢\u0006\u0004\b[\u0010?J\u001f\u0010]\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020<H\u0007¢\u0006\u0004\b]\u0010?J!\u0010^\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b^\u0010TJ!\u0010`\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010_\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b`\u0010TJ!\u0010b\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010a\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bb\u00102J!\u0010d\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010c\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bd\u00102J!\u0010f\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010e\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bf\u00102J\u001f\u0010h\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010g\u001a\u00020\u001bH\u0007¢\u0006\u0004\bh\u0010+J\u001f\u0010j\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010i\u001a\u00020<H\u0007¢\u0006\u0004\bj\u0010?J\u001f\u0010l\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u001bH\u0007¢\u0006\u0004\bl\u0010+J!\u0010n\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010m\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bn\u0010TJ!\u0010p\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010o\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bp\u00102J!\u0010r\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010q\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\br\u0010sJ\u001f\u0010u\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010t\u001a\u00020<H\u0007¢\u0006\u0004\bu\u0010?J\u001f\u0010w\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010v\u001a\u00020<H\u0007¢\u0006\u0004\bw\u0010?J\u001f\u0010z\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010y\u001a\u00020xH\u0007¢\u0006\u0004\bz\u0010{J!\u0010}\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010|\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b}\u00102J!\u0010\u007f\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010~\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u007f\u00102J$\u0010\u0081\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0005\b\u0081\u0001\u0010;J\"\u0010\u0083\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0082\u0001\u001a\u00020<H\u0007¢\u0006\u0005\b\u0083\u0001\u0010?J$\u0010\u0085\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0085\u0001\u00102J,\u0010\u0088\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\u0007\u0010\u0087\u0001\u001a\u00020,H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J$\u0010\u008b\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u008b\u0001\u00102J\"\u0010\u008c\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008c\u0001\u001a\u00020<H\u0007¢\u0006\u0005\b\u008c\u0001\u0010?J\"\u0010\u008e\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008d\u0001\u001a\u00020<H\u0007¢\u0006\u0005\b\u008e\u0001\u0010?J$\u0010\u0090\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0090\u0001\u00102J,\u0010\u0092\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\u0007\u0010\u0091\u0001\u001a\u00020,H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0089\u0001J-\u0010\u0093\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J$\u0010\u0096\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0096\u0001\u00102J\u001a\u0010\u0097\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J$\u0010\u009b\u0001\u001a\u00020!2\u0007\u0010\u0099\u0001\u001a\u00020\t2\u0007\u0010\u009a\u0001\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001d\u0010\u009d\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0019J>\u0010¢\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u009e\u0001\u001a\u00020\u001b2\u0007\u0010\u009f\u0001\u001a\u00020\u001b2\u0007\u0010 \u0001\u001a\u00020\u001b2\u0007\u0010¡\u0001\u001a\u00020\u001bH\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J0\u0010¨\u0001\u001a\u0004\u0018\u00010\u00172\u0006\u0010%\u001a\u00020\u00022\b\u0010¥\u0001\u001a\u00030¤\u00012\b\u0010§\u0001\u001a\u00030¦\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J.\u0010¬\u0001\u001a\u0004\u0018\u00010\u00172\u0006\u0010%\u001a\u00020\u00022\b\u0010¥\u0001\u001a\u00030¤\u00012\b\u0010«\u0001\u001a\u00030ª\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J'\u0010¬\u0001\u001a\u00030°\u00012\t\u0010®\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010¯\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\b¬\u0001\u0010±\u0001J \u0010A\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010²\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0004\bA\u0010+J0\u0010µ\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0014\u0010´\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00060³\u0001\"\u00020\u0006H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001R)\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0011\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001¨\u0006¾\u0001"}, d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/textinput/ReactEditText;", "Lmp5;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/textinput/ReactEditText;", "Lch8;", "createShadowNodeInstance", "()Lch8;", "Lxl8;", "reactTextViewManagerCallback", "(Lxl8;)Lch8;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "", "", "getExportedCustomBubblingEventTypeConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "", "getCommandsMap", "reactEditText", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "", "receiveCommand", "(Lcom/facebook/react/views/textinput/ReactEditText;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/textinput/ReactEditText;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "extraData", "updateExtraData", "(Lcom/facebook/react/views/textinput/ReactEditText;Ljava/lang/Object;)V", "lineHeight", "setLineHeight", "(Lcom/facebook/react/views/textinput/ReactEditText;I)V", "", TtmlNode.ATTR_TTS_FONT_SIZE, "setFontSize", "(Lcom/facebook/react/views/textinput/ReactEditText;F)V", TtmlNode.ATTR_TTS_FONT_FAMILY, "setFontFamily", "(Lcom/facebook/react/views/textinput/ReactEditText;Ljava/lang/String;)V", "maxFontSizeMultiplier", "setMaxFontSizeMultiplier", TtmlNode.ATTR_TTS_FONT_WEIGHT, "setFontWeight", TtmlNode.ATTR_TTS_FONT_STYLE, "setFontStyle", "fontVariant", "setFontVariant", "(Lcom/facebook/react/views/textinput/ReactEditText;Lcom/facebook/react/bridge/ReadableArray;)V", "", "includepad", "setIncludeFontPadding", "(Lcom/facebook/react/views/textinput/ReactEditText;Z)V", "value", "setImportantForAutofill", "onSelectionChange", "setOnSelectionChange", "submitBehavior", "setSubmitBehavior", "onContentSizeChange", "setOnContentSizeChange", "onScroll", "setOnScroll", "onKeyPress", "setOnKeyPress", "letterSpacing", "setLetterSpacing", "allowFontScaling", "setAllowFontScaling", "placeholder", "setPlaceholder", TtmlNode.ATTR_TTS_COLOR, "setPlaceholderTextColor", "(Lcom/facebook/react/views/textinput/ReactEditText;Ljava/lang/Integer;)V", "setSelectionColor", "setSelectionHandleColor", "setCursorColor", "caretHidden", "setCaretHidden", "contextMenuHidden", "setContextMenuHidden", "selectTextOnFocus", "setSelectTextOnFocus", "setColor", "underlineColor", "setUnderlineColor", TtmlNode.ATTR_TTS_TEXT_ALIGN, "setTextAlign", "textAlignVertical", "setTextAlignVertical", "resource", "setInlineImageLeft", "padding", "setInlineImagePadding", "editable", "setEditable", "numLines", "setNumLines", "maxLength", "setMaxLength", "autoComplete", "setTextContentType", "autoCorrect", "setAutoCorrect", "(Lcom/facebook/react/views/textinput/ReactEditText;Ljava/lang/Boolean;)V", "multiline", "setMultiline", "password", "setSecureTextEntry", "Lcom/facebook/react/bridge/Dynamic;", "autoCapitalize", "setAutoCapitalize", "(Lcom/facebook/react/views/textinput/ReactEditText;Lcom/facebook/react/bridge/Dynamic;)V", "keyboardType", "setKeyboardType", "returnKeyType", "setReturnKeyType", "acceptDragAndDropTypes", "setAcceptDragAndDropTypes", "disableFullscreenUI", "setDisableFullscreenUI", "returnKeyLabel", "setReturnKeyLabel", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/textinput/ReactEditText;IF)V", "borderStyle", "setBorderStyle", "showKeyboardOnFocus", "autoFocus", "setAutoFocus", "textDecorationLineString", "setTextDecorationLine", TJAdUnitConstants.String.WIDTH, "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/textinput/ReactEditText;ILjava/lang/Integer;)V", "overflow", "setOverflow", "onAfterUpdateTransaction", "(Lcom/facebook/react/views/textinput/ReactEditText;)V", "reactContext", "editText", "addEventEmitters", "(Lqba;Lcom/facebook/react/views/textinput/ReactEditText;)V", "getExportedViewConstants", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "(Lcom/facebook/react/views/textinput/ReactEditText;IIII)V", "Lbl8;", "props", "Lpv9;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/textinput/ReactEditText;Lbl8;Lpv9;)Ljava/lang/Object;", "Lj56;", "state", "getReactTextUpdate", "(Lcom/facebook/react/views/textinput/ReactEditText;Lbl8;Lj56;)Ljava/lang/Object;", "text", "mostRecentEventCount", "Lsl8;", "(Ljava/lang/String;I)Lsl8;", "mode", "", "hints", "setAutofillHints", "(Lcom/facebook/react/views/textinput/ReactEditText;[Ljava/lang/String;)V", "Lxl8;", "getReactTextViewManagerCallback", "()Lxl8;", "setReactTextViewManagerCallback", "(Lxl8;)V", "Companion", "ll8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactTextInputManager.REACT_CLASS)
public class ReactTextInputManager extends BaseViewManager<ReactEditText, mp5> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;

    @NotNull
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";

    @NotNull
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";

    @NotNull
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";

    @NotNull
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";

    @NotNull
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";

    @NotNull
    private static final String KEYBOARD_TYPE_URI = "url";

    @NotNull
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";

    @NotNull
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;

    @NotNull
    private static final String TAG = "ReactTextInputManager";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;

    @Nullable
    private xl8 reactTextViewManagerCallback;

    @NotNull
    public static final ll8 Companion = new ll8();

    @NotNull
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP = b.h(new Pair("birthdate-day", "birthDateDay"), new Pair("birthdate-full", "birthDateFull"), new Pair("birthdate-month", "birthDateMonth"), new Pair("birthdate-year", "birthDateYear"), new Pair("cc-csc", "creditCardSecurityCode"), new Pair("cc-exp", "creditCardExpirationDate"), new Pair("cc-exp-day", "creditCardExpirationDay"), new Pair("cc-exp-month", "creditCardExpirationMonth"), new Pair("cc-exp-year", "creditCardExpirationYear"), new Pair("cc-number", "creditCardNumber"), new Pair("email", "emailAddress"), new Pair("gender", "gender"), new Pair("name", "personName"), new Pair("name-family", "personFamilyName"), new Pair("name-given", "personGivenName"), new Pair("name-middle", "personMiddleName"), new Pair("name-middle-initial", "personMiddleInitial"), new Pair("name-prefix", "personNamePrefix"), new Pair("name-suffix", "personNameSuffix"), new Pair("password", "password"), new Pair("password-new", "newPassword"), new Pair("postal-address", "postalAddress"), new Pair("postal-address-country", "addressCountry"), new Pair("postal-address-extended", "extendedAddress"), new Pair("postal-address-extended-postal-code", "extendedPostalCode"), new Pair("postal-address-locality", "addressLocality"), new Pair("postal-address-region", "addressRegion"), new Pair("postal-code", "postalCode"), new Pair("street-address", "streetAddress"), new Pair("sms-otp", "smsOTPCode"), new Pair("tel", "phoneNumber"), new Pair("tel-country-code", "phoneCountryCode"), new Pair("tel-national", "phoneNational"), new Pair("tel-device", "phoneNumberDevice"), new Pair(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER), new Pair("username-new", "newUsername"));

    @NotNull
    private static final InputFilter[] EMPTY_FILTERS = new InputFilter[0];

    @NotNull
    private static final String[] DRAWABLE_HANDLE_RESOURCES = {"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};

    @NotNull
    private static final String[] DRAWABLE_HANDLE_FIELDS = {"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$2(qba qbaVar, ReactEditText reactEditText, View view, boolean z) {
        int i2 = qbaVar.b;
        Companion.getClass();
        EventDispatcher eventDispatcherS = jr0.s(qbaVar, reactEditText.getId());
        if (z) {
            if (eventDispatcherS != null) {
                eventDispatcherS.d(new h13(i2, reactEditText.getId(), 2));
            }
        } else {
            if (eventDispatcherS != null) {
                eventDispatcherS.d(new no0(i2, reactEditText.getId()));
            }
            if (eventDispatcherS != null) {
                eventDispatcherS.d(new il8(i2, reactEditText.getId(), String.valueOf(reactEditText.getText()), 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addEventEmitters$lambda$3(ReactEditText reactEditText, qba qbaVar, TextView textView, int i2, KeyEvent keyEvent) {
        boolean zEquals;
        if ((i2 & 255) != 0 || i2 == 0) {
            boolean zE = reactEditText.e();
            boolean zJ = reactEditText.j();
            String str = reactEditText.submitBehavior;
            if (str == null) {
                zEquals = !reactEditText.e();
            } else {
                zEquals = str.equals("blurAndSubmit");
            }
            if (zJ) {
                Companion.getClass();
                EventDispatcher eventDispatcherS = jr0.s(qbaVar, reactEditText.getId());
                if (eventDispatcherS != null) {
                    eventDispatcherS.d(new il8(qbaVar.b, reactEditText.getId(), String.valueOf(reactEditText.getText()), 2));
                }
            }
            if (zEquals) {
                reactEditText.d();
            }
            if (!zEquals && !zJ && zE && i2 != 5 && i2 != 7) {
                return false;
            }
        }
        return true;
    }

    private final void setAutofillHints(ReactEditText view, String... hints) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setAutofillHints((String[]) Arrays.copyOf(hints, hints.length));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NotNull final qba reactContext, @NotNull final ReactEditText editText) {
        reactContext.getClass();
        editText.getClass();
        Companion.getClass();
        editText.setEventDispatcher(jr0.s(reactContext, editText.getId()));
        editText.addTextChangedListener(new ol8(reactContext, editText));
        editText.setOnFocusChangeListener(new s63(1, reactContext, editText));
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: kl8
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return ReactTextInputManager.addEventEmitters$lambda$3(editText, reactContext, textView, i2, keyEvent);
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ch8 createShadowNodeInstance() {
        return new nl8(null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactEditText createViewInstance(@NotNull qba context) {
        context.getClass();
        ReactEditText reactEditText = new ReactEditText(context);
        reactEditText.setInputType(reactEditText.getInputType() & (-131073));
        reactEditText.setReturnKeyType("done");
        reactEditText.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return reactEditText;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Integer> getCommandsMap() {
        return b.h(new Pair("focusTextInput", 1), new Pair("blurTextInput", 2));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(b.h(new Pair("topSubmitEditing", t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onSubmitEditing"), new Pair("captured", "onSubmitEditingCapture"))))), new Pair("topEndEditing", t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onEndEditing"), new Pair("captured", "onEndEditingCapture"))))), new Pair("topKeyPress", t76.c(new Pair("phasedRegistrationNames", b.h(new Pair("bubbled", "onKeyPress"), new Pair("captured", "onKeyPressCapture")))))));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        k79 k79Var = ScrollEventType.Companion;
        ScrollEventType scrollEventType = ScrollEventType.SCROLL;
        k79Var.getClass();
        exportedCustomDirectEventTypeConstants.putAll(t76.c(new Pair(k79.a(scrollEventType), qub.n("registrationName", "onScroll"))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedViewConstants() {
        return t76.c(new Pair("AutoCapitalizationType", b.h(new Pair("none", 0), new Pair("characters", 4096), new Pair("words", 8192), new Pair("sentences", 16384))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    @Nullable
    public final Object getReactTextUpdate(@NotNull ReactEditText view, @NotNull bl8 props, @NotNull j56 state) {
        int i2;
        int i3;
        int i4;
        view.getClass();
        props.getClass();
        state.getClass();
        if (state.getC() == 0) {
            return null;
        }
        j56 j56VarD = state.d(0);
        j56 j56VarD2 = state.d(1);
        jm jmVar = qaa.a;
        Context context = view.getContext();
        context.getClass();
        Spannable spannableH = qaa.h(context, j56VarD, this.reactTextViewManagerCallback);
        String string = j56VarD2.getString(2);
        if (string.equals("simple")) {
            i2 = 0;
        } else {
            i2 = string.equals("balanced") ? 2 : 1;
        }
        int i5 = Build.VERSION.SDK_INT;
        int justificationMode = i5 < 26 ? 0 : view.getJustificationMode();
        int i6 = state.getInt(3);
        boolean zL = qaa.l(j56VarD);
        int gravityHorizontal$ReactAndroid_release = view.getGravityHorizontal$ReactAndroid_release();
        ReadableMap readableMap = props.a;
        if (readableMap.hasKey(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
            String string2 = readableMap.getString(TtmlNode.ATTR_TTS_TEXT_ALIGN);
            if (string2 != null) {
                switch (string2) {
                    case "center":
                        i3 = 1;
                        break;
                    case "justify":
                        i3 = 3;
                        break;
                    case "auto":
                        xi3.o("ReactNative", "Invalid textAlign: ".concat(string2));
                        i3 = 0;
                        break;
                    case "left":
                        if (!zL) {
                            i3 = 3;
                            break;
                        } else {
                            i3 = 5;
                            break;
                        }
                    case "right":
                        if (!zL) {
                            i3 = 5;
                            break;
                        } else {
                            i3 = 3;
                            break;
                        }
                    default:
                        xi3.o("ReactNative", "Invalid textAlign: ".concat(string2));
                        i3 = 0;
                        break;
                }
            } else {
                i3 = 0;
            }
        } else {
            i3 = gravityHorizontal$ReactAndroid_release;
        }
        if (readableMap.hasKey(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
            i4 = (!"justify".equals(readableMap.getString(TtmlNode.ATTR_TTS_TEXT_ALIGN)) || i5 < 26) ? 0 : 1;
        } else {
            i4 = justificationMode;
        }
        return new sl8(spannableH, i6, false, -1.0f, -1.0f, -1.0f, -1.0f, i3, i2, i4);
    }

    @Nullable
    public final xl8 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Class<? extends mp5> getShadowNodeClass() {
        return nl8.class;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@NotNull ReactEditText view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        if (view.z) {
            view.z = false;
            Typeface typeface = view.getTypeface();
            int i2 = view.C;
            int i3 = view.B;
            String str = view.A;
            AssetManager assets = view.getContext().getAssets();
            assets.getClass();
            view.setTypeface(iw6.f(typeface, i2, i3, str, assets));
            boolean z = (view.C == -1 && view.B == -1 && view.A == null && view.getFontFeatureSettings() == null) ? false : true;
            view.setPaintFlags(z ? view.getPaintFlags() | 128 : view.getPaintFlags() & (-129));
            if (d12.c.enableAndroidLinearText()) {
                view.setPaintFlags(z ? view.getPaintFlags() | 64 : view.getPaintFlags() & (-65));
            }
        }
        if (view.getInputType() != view.stagedInputType) {
            int selectionStart = view.getSelectionStart();
            int selectionEnd = view.getSelectionEnd();
            view.setInputType(view.stagedInputType);
            view.f(selectionStart, selectionEnd);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(@NotNull ReactEditText reactEditText, @NotNull String commandId, @Nullable ReadableArray args) {
        reactEditText.getClass();
        commandId.getClass();
        switch (commandId.hashCode()) {
            case -1699362314:
                if (!commandId.equals("blurTextInput")) {
                    return;
                }
                break;
            case 3027047:
                if (!commandId.equals("blur")) {
                    return;
                }
                break;
            case 97604824:
                if (!commandId.equals("focus")) {
                    return;
                }
                reactEditText.i();
                return;
            case 1427010500:
                if (commandId.equals("setTextAndSelection")) {
                    if (args == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    int i2 = args.getInt(0);
                    if (i2 == -1) {
                        return;
                    }
                    int i3 = args.getInt(2);
                    int i4 = args.getInt(3);
                    if (i4 == -1) {
                        i4 = i3;
                    }
                    if (!args.isNull(1)) {
                        sl8 reactTextUpdate = getReactTextUpdate(args.getString(1), i2);
                        reactTextUpdate.getClass();
                        reactEditText.isSettingTextFromJS = true;
                        reactEditText.g(reactTextUpdate);
                        reactEditText.isSettingTextFromJS = false;
                    }
                    if (i2 >= reactEditText.nativeEventCount) {
                        reactEditText.f(i3, i4);
                        return;
                    }
                    return;
                }
                return;
            case 1690703013:
                if (!commandId.equals("focusTextInput")) {
                    return;
                }
                reactEditText.i();
                return;
            default:
                return;
        }
        reactEditText.d();
    }

    @dk8(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(@NotNull ReactEditText view, @Nullable ReadableArray acceptDragAndDropTypes) {
        view.getClass();
        if (acceptDragAndDropTypes == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = acceptDragAndDropTypes.size();
        for (int i2 = 0; i2 < size; i2++) {
            String string = acceptDragAndDropTypes.getString(i2);
            if (string != null) {
                arrayList.add(string);
            }
        }
        view.setDragAndDropFilter(arrayList);
    }

    @dk8(defaultBoolean = true, name = "allowFontScaling")
    public final void setAllowFontScaling(@NotNull ReactEditText view, boolean allowFontScaling) {
        view.getClass();
        view.setAllowFontScaling(allowFontScaling);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    @dk8(name = "autoCapitalize")
    public final void setAutoCapitalize(@NotNull ReactEditText view, @NotNull Dynamic autoCapitalize) {
        int iAsInt;
        String strAsString;
        view.getClass();
        autoCapitalize.getClass();
        if (autoCapitalize.getType() == ReadableType.Number) {
            iAsInt = autoCapitalize.asInt();
        } else if (autoCapitalize.getType() == ReadableType.String && (strAsString = autoCapitalize.asString()) != null) {
            switch (strAsString.hashCode()) {
                case 3387192:
                    if (!strAsString.equals("none")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 0;
                    }
                    break;
                case 113318569:
                    if (!strAsString.equals("words")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 8192;
                    }
                    break;
                case 490141296:
                    strAsString.equals("sentences");
                    iAsInt = 16384;
                    break;
                case 1245424234:
                    if (!strAsString.equals("characters")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 4096;
                    }
                    break;
                default:
                    iAsInt = 16384;
                    break;
            }
        } else {
            iAsInt = 16384;
        }
        Companion.getClass();
        ll8.c(view, AUTOCAPITALIZE_FLAGS, iAsInt);
    }

    @dk8(name = "autoCorrect")
    public final void setAutoCorrect(@NotNull ReactEditText view, @Nullable Boolean autoCorrect) {
        int i2;
        view.getClass();
        ll8 ll8Var = Companion;
        if (Intrinsics.b(autoCorrect, Boolean.TRUE)) {
            i2 = 32768;
        } else {
            i2 = Intrinsics.b(autoCorrect, Boolean.FALSE) ? 524288 : 0;
        }
        ll8Var.getClass();
        ll8.c(view, 557056, i2);
    }

    @dk8(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(@NotNull ReactEditText view, boolean autoFocus) {
        view.getClass();
        view.setAutoFocus(autoFocus);
    }

    @ek8(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(@NotNull ReactEditText view, int index, @Nullable Integer color) {
        view.getClass();
        lu0.o0(view, LogicalEdge.ALL, color);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(@NotNull ReactEditText view, int index, float borderRadius) {
        view.getClass();
        lu0.p0(view, (BorderRadiusProp) BorderRadiusProp.getEntries().get(index), Float.isNaN(borderRadius) ? null : new vq5(borderRadius, LengthPercentageType.POINT));
    }

    @dk8(name = "borderStyle")
    public final void setBorderStyle(@NotNull ReactEditText view, @Nullable String borderStyle) {
        BorderStyle borderStyleA;
        view.getClass();
        if (borderStyle != null) {
            BorderStyle.Companion.getClass();
            borderStyleA = sq0.a(borderStyle);
        } else {
            borderStyleA = null;
        }
        lu0.q0(view, borderStyleA);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(@NotNull ReactEditText view, int index, float width) {
        view.getClass();
        lu0.r0(view, (LogicalEdge) LogicalEdge.getEntries().get(index), Float.valueOf(width));
    }

    @dk8(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(@NotNull ReactEditText view, boolean caretHidden) {
        view.getClass();
        if (view.getStagedInputType() == 32 && ll8.b(Companion)) {
            return;
        }
        view.setCursorVisible(!caretHidden);
    }

    @dk8(customType = "Color", name = TtmlNode.ATTR_TTS_COLOR)
    public final void setColor(@NotNull ReactEditText view, @Nullable Integer color) {
        view.getClass();
        if (color != null) {
            view.setTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColor});
        typedArrayObtainStyledAttributes.getClass();
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            view.setTextColor(colorStateList);
        } else {
            Context context2 = view.getContext();
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException(jl5.h("Could not get default text color from View Context: ", context2 != null ? context2.getClass().getCanonicalName() : "null")));
        }
    }

    @dk8(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(@NotNull ReactEditText view, boolean contextMenuHidden) {
        view.getClass();
        view.setContextMenuHidden(contextMenuHidden);
    }

    @dk8(customType = "Color", name = "cursorColor")
    public final void setCursorColor(@NotNull ReactEditText view, @Nullable Integer color) {
        view.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Drawable textCursorDrawable = view.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                if (color != null) {
                    textCursorDrawable.setColorFilter(new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN));
                } else {
                    textCursorDrawable.clearColorFilter();
                }
                view.setTextCursorDrawable(textCursorDrawable);
                return;
            }
            return;
        }
        if (i2 == 28) {
            return;
        }
        try {
            Field declaredField = view.getClass().getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i3 = declaredField.getInt(view);
            if (i3 == 0) {
                return;
            }
            Drawable drawable = pq1.getDrawable(view.getContext(), i3);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                drawableMutate.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                drawableMutate.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawableMutate, drawableMutate});
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    @dk8(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(@NotNull ReactEditText view, boolean disableFullscreenUI) {
        view.getClass();
        view.setDisableFullscreenUI(disableFullscreenUI);
    }

    @dk8(defaultBoolean = true, name = "editable")
    public final void setEditable(@NotNull ReactEditText view, boolean editable) {
        view.getClass();
        view.setEnabled(editable);
    }

    @dk8(name = TtmlNode.ATTR_TTS_FONT_FAMILY)
    public final void setFontFamily(@NotNull ReactEditText view, @Nullable String fontFamily) {
        view.getClass();
        view.setFontFamily(fontFamily);
    }

    @dk8(defaultFloat = 14.0f, name = TtmlNode.ATTR_TTS_FONT_SIZE)
    public final void setFontSize(@NotNull ReactEditText view, float fontSize) {
        view.getClass();
        view.setFontSize(fontSize);
    }

    @dk8(name = TtmlNode.ATTR_TTS_FONT_STYLE)
    public final void setFontStyle(@NotNull ReactEditText view, @Nullable String fontStyle) {
        view.getClass();
        view.setFontStyle(fontStyle);
    }

    @dk8(name = "fontVariant")
    public final void setFontVariant(@NotNull ReactEditText view, @Nullable ReadableArray fontVariant) {
        view.getClass();
        view.setFontFeatureSettings(iw6.Q(fontVariant));
    }

    @dk8(name = TtmlNode.ATTR_TTS_FONT_WEIGHT)
    public final void setFontWeight(@NotNull ReactEditText view, @Nullable String fontWeight) {
        view.getClass();
        view.setFontWeight(fontWeight);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    @dk8(name = "importantForAutofill")
    public final void setImportantForAutofill(@NotNull ReactEditText view, @Nullable String value) {
        int i2;
        view.getClass();
        if (value == null) {
            i2 = 0;
        } else {
            int iHashCode = value.hashCode();
            if (iHashCode != 3521) {
                if (iHashCode != 119527) {
                    if (iHashCode != 1723649149) {
                        if (iHashCode == 1828836387 && value.equals("yesExcludeDescendants")) {
                            i2 = 4;
                        } else {
                            i2 = 0;
                        }
                    } else if (value.equals("noExcludeDescendants")) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                } else if (value.equals("yes")) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            } else if (value.equals("no")) {
                i2 = 2;
            } else {
                i2 = 0;
            }
        }
        setImportantForAutofill(view, i2);
    }

    @dk8(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(@NotNull ReactEditText view, boolean includepad) {
        view.getClass();
        view.setIncludeFontPadding(includepad);
    }

    @dk8(name = "inlineImageLeft")
    public final void setInlineImageLeft(@NotNull ReactEditText view, @Nullable String resource) {
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        view.setCompoundDrawablesWithIntrinsicBounds(lw8.a(context, resource), 0, 0, 0);
    }

    @dk8(name = "inlineImagePadding")
    public final void setInlineImagePadding(@NotNull ReactEditText view, int padding) {
        view.getClass();
        view.setCompoundDrawablePadding(padding);
    }

    @dk8(name = "keyboardType")
    public final void setKeyboardType(@NotNull ReactEditText view, @Nullable String keyboardType) {
        int i2;
        view.getClass();
        if (KEYBOARD_TYPE_NUMERIC.equalsIgnoreCase(keyboardType)) {
            i2 = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (KEYBOARD_TYPE_NUMBER_PAD.equalsIgnoreCase(keyboardType)) {
            i2 = 2;
        } else if (KEYBOARD_TYPE_DECIMAL_PAD.equalsIgnoreCase(keyboardType)) {
            i2 = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (KEYBOARD_TYPE_EMAIL_ADDRESS.equalsIgnoreCase(keyboardType)) {
            if (ll8.b(Companion)) {
                view.setCursorVisible(false);
            }
            i2 = 33;
        } else if (KEYBOARD_TYPE_PHONE_PAD.equalsIgnoreCase(keyboardType)) {
            i2 = 3;
        } else if (KEYBOARD_TYPE_VISIBLE_PASSWORD.equalsIgnoreCase(keyboardType)) {
            i2 = 144;
        } else {
            i2 = "url".equalsIgnoreCase(keyboardType) ? 16 : 1;
        }
        ll8 ll8Var = Companion;
        ll8Var.getClass();
        ll8.c(view, 15, i2);
        ll8.a(ll8Var, view);
    }

    @dk8(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(@NotNull ReactEditText view, float letterSpacing) {
        view.getClass();
        view.setLetterSpacingPt(letterSpacing);
    }

    @dk8(defaultFloat = 0.0f, name = "lineHeight")
    public final void setLineHeight(@NotNull ReactEditText view, int lineHeight) {
        view.getClass();
        view.setLineHeight(lineHeight);
    }

    @dk8(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public final void setMaxFontSizeMultiplier(@NotNull ReactEditText view, float maxFontSizeMultiplier) {
        view.getClass();
        view.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004b A[PHI: r0
      0x004b: PHI (r0v10 android.text.InputFilter[]) = (r0v8 android.text.InputFilter[]), (r0v0 android.text.InputFilter[]), (r0v0 android.text.InputFilter[]) binds: [B:40:0x0074, B:8:0x0016, B:25:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @dk8(name = "maxLength")
    public final void setMaxLength(@NotNull ReactEditText view, @Nullable Integer maxLength) {
        view.getClass();
        InputFilter[] filters = view.getFilters();
        InputFilter[] inputFilterArr = EMPTY_FILTERS;
        if (maxLength == null) {
            filters.getClass();
            if (filters.length == 0) {
                filters = inputFilterArr;
            } else {
                LinkedList linkedList = new LinkedList();
                int i2 = 0;
                while (true) {
                    if (!(i2 < filters.length)) {
                        break;
                    }
                    int i3 = i2 + 1;
                    try {
                        InputFilter inputFilter = filters[i2];
                        if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                            linkedList.add(inputFilter);
                        }
                        i2 = i3;
                    } catch (ArrayIndexOutOfBoundsException e) {
                        qh1.d(e.getMessage());
                        return;
                    }
                }
                if (linkedList.isEmpty()) {
                    filters = inputFilterArr;
                } else {
                    filters = (InputFilter[]) linkedList.toArray(new InputFilter[0]);
                }
            }
        } else {
            filters.getClass();
            if (filters.length == 0) {
                filters = new InputFilter[]{new InputFilter.LengthFilter(maxLength.intValue())};
            } else {
                int length = filters.length;
                boolean z = false;
                for (int i4 = 0; i4 < length; i4++) {
                    if (filters[i4] instanceof InputFilter.LengthFilter) {
                        filters[i4] = new InputFilter.LengthFilter(maxLength.intValue());
                        z = true;
                    }
                }
                if (!z) {
                    inputFilterArr = new InputFilter[filters.length + 1];
                    System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                    filters[filters.length] = new InputFilter.LengthFilter(maxLength.intValue());
                    filters = inputFilterArr;
                }
            }
        }
        view.setFilters(filters);
    }

    @dk8(defaultBoolean = false, name = "multiline")
    public final void setMultiline(@NotNull ReactEditText view, boolean multiline) {
        view.getClass();
        ll8 ll8Var = Companion;
        int i2 = multiline ? 0 : 131072;
        int i3 = multiline ? 131072 : 0;
        ll8Var.getClass();
        ll8.c(view, i2, i3);
    }

    @dk8(defaultInt = 1, name = "numberOfLines")
    public final void setNumLines(@NotNull ReactEditText view, int numLines) {
        view.getClass();
        view.setLines(numLines);
    }

    @dk8(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(@NotNull ReactEditText view, boolean onContentSizeChange) {
        view.getClass();
        if (onContentSizeChange) {
            view.setContentSizeWatcher(new hl8(view, 0));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @dk8(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(@NotNull ReactEditText view, boolean onKeyPress) {
        view.getClass();
        view.setOnKeyPress(onKeyPress);
    }

    @dk8(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(@NotNull ReactEditText view, boolean onScroll) {
        view.getClass();
        if (onScroll) {
            view.setScrollWatcher(new hl8(view, 1));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @dk8(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(@NotNull ReactEditText view, boolean onSelectionChange) {
        view.getClass();
        if (onSelectionChange) {
            view.setSelectionWatcher$ReactAndroid_release(new hl8(view, 2));
        } else {
            view.setSelectionWatcher$ReactAndroid_release(null);
        }
    }

    @dk8(name = "overflow")
    public final void setOverflow(@NotNull ReactEditText view, @Nullable String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(@NotNull ReactEditText view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    @dk8(name = "placeholder")
    public final void setPlaceholder(@NotNull ReactEditText view, @Nullable String placeholder) {
        view.getClass();
        view.setPlaceholder(placeholder);
    }

    @dk8(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(@NotNull ReactEditText view, @Nullable Integer color) {
        view.getClass();
        if (color != null) {
            view.setHintTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHint});
        typedArrayObtainStyledAttributes.getClass();
        view.setHintTextColor(typedArrayObtainStyledAttributes.getColorStateList(0));
    }

    public final void setReactTextViewManagerCallback(@Nullable xl8 xl8Var) {
        this.reactTextViewManagerCallback = xl8Var;
    }

    @dk8(name = "returnKeyLabel")
    public final void setReturnKeyLabel(@NotNull ReactEditText view, @Nullable String returnKeyLabel) {
        view.getClass();
        view.setImeActionLabel(returnKeyLabel, IME_ACTION_ID);
    }

    @dk8(name = "returnKeyType")
    public final void setReturnKeyType(@NotNull ReactEditText view, @Nullable String returnKeyType) {
        view.getClass();
        view.setReturnKeyType(returnKeyType);
    }

    @dk8(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(@NotNull ReactEditText view, boolean password) {
        view.getClass();
        ll8 ll8Var = Companion;
        int i2 = password ? 128 : 0;
        ll8Var.getClass();
        ll8.c(view, 144, i2);
        ll8.a(ll8Var, view);
    }

    @dk8(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(@NotNull ReactEditText view, boolean selectTextOnFocus) {
        view.getClass();
        view.setSelectTextOnFocus(selectTextOnFocus);
    }

    @dk8(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(@NotNull ReactEditText view, @Nullable Integer color) {
        view.getClass();
        if (color != null) {
            view.setHighlightColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setHighlightColor(qhc.B(context));
    }

    @dk8(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(@NotNull ReactEditText view, @Nullable Integer color) {
        view.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Drawable textSelectHandle = view.getTextSelectHandle();
            Drawable drawableMutate = textSelectHandle != null ? textSelectHandle.mutate() : null;
            if (drawableMutate == null) {
                j2b.h("Required value was null.");
                return;
            }
            Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
            Drawable drawableMutate2 = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
            if (drawableMutate2 == null) {
                j2b.h("Required value was null.");
                return;
            }
            Drawable textSelectHandleRight = view.getTextSelectHandleRight();
            Drawable drawableMutate3 = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
            if (drawableMutate3 == null) {
                j2b.h("Required value was null.");
                return;
            }
            if (color != null) {
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN);
                drawableMutate.setColorFilter(blendModeColorFilter);
                drawableMutate2.setColorFilter(blendModeColorFilter);
                drawableMutate3.setColorFilter(blendModeColorFilter);
            } else {
                drawableMutate.clearColorFilter();
                drawableMutate2.clearColorFilter();
                drawableMutate3.clearColorFilter();
            }
            view.setTextSelectHandle(drawableMutate);
            view.setTextSelectHandleLeft(drawableMutate2);
            view.setTextSelectHandleRight(drawableMutate3);
            return;
        }
        if (i2 == 28) {
            return;
        }
        int length = DRAWABLE_HANDLE_RESOURCES.length;
        for (int i3 = 0; i3 < length; i3++) {
            try {
                Field declaredField = view.getClass().getDeclaredField(DRAWABLE_HANDLE_RESOURCES[i3]);
                declaredField.setAccessible(true);
                int i4 = declaredField.getInt(view);
                if (i4 == 0) {
                    return;
                }
                Drawable drawable = pq1.getDrawable(view.getContext(), i4);
                Drawable drawableMutate4 = drawable != null ? drawable.mutate() : null;
                if (drawableMutate4 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (color != null) {
                    drawableMutate4.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
                } else {
                    drawableMutate4.clearColorFilter();
                }
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(view);
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Field declaredField3 = obj.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i3]);
                declaredField3.setAccessible(true);
                declaredField3.set(obj, drawableMutate4);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
        }
    }

    @dk8(name = "submitBehavior")
    public final void setSubmitBehavior(@NotNull ReactEditText view, @Nullable String submitBehavior) {
        view.getClass();
        view.setSubmitBehavior(submitBehavior);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
    
        if (r6.equals(com.tiktok.util.TTConst.TRACK_TYPE_AUTO) == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @defpackage.dk8(name = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_TEXT_ALIGN)
    @android.annotation.SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlign(@org.jetbrains.annotations.NotNull com.facebook.react.views.textinput.ReactEditText r5, @org.jetbrains.annotations.Nullable java.lang.String r6) {
        /*
            r4 = this;
            r5.getClass()
            java.lang.String r4 = "justify"
            boolean r4 = r4.equals(r6)
            r0 = 3
            r1 = 1
            r2 = 26
            if (r4 == 0) goto L1a
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r2) goto L16
            r5.setJustificationMode(r1)
        L16:
            r5.setGravityHorizontal$ReactAndroid_release(r0)
            return
        L1a:
            int r4 = android.os.Build.VERSION.SDK_INT
            r3 = 0
            if (r4 < r2) goto L22
            r5.setJustificationMode(r3)
        L22:
            if (r6 == 0) goto L6b
            int r4 = r6.hashCode()
            switch(r4) {
                case -1364013995: goto L50;
                case 3005871: goto L47;
                case 3317767: goto L3a;
                case 108511772: goto L2c;
                default: goto L2b;
            }
        L2b:
            goto L58
        L2c:
            java.lang.String r4 = "right"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L35
            goto L58
        L35:
            r4 = 5
            r5.setGravityHorizontal$ReactAndroid_release(r4)
            return
        L3a:
            java.lang.String r4 = "left"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L43
            goto L58
        L43:
            r5.setGravityHorizontal$ReactAndroid_release(r0)
            return
        L47:
            java.lang.String r4 = "auto"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L6b
            goto L58
        L50:
            java.lang.String r4 = "center"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L67
        L58:
            java.lang.String r4 = "Invalid textAlign: "
            java.lang.String r4 = r4.concat(r6)
            java.lang.String r6 = "ReactNative"
            defpackage.xi3.o(r6, r4)
            r5.setGravityHorizontal$ReactAndroid_release(r3)
            return
        L67:
            r5.setGravityHorizontal$ReactAndroid_release(r1)
            return
        L6b:
            r5.setGravityHorizontal$ReactAndroid_release(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlign(com.facebook.react.views.textinput.ReactEditText, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r3.equals(com.tiktok.util.TTConst.TRACK_TYPE_AUTO) == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @defpackage.dk8(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlignVertical(@org.jetbrains.annotations.NotNull com.facebook.react.views.textinput.ReactEditText r2, @org.jetbrains.annotations.Nullable java.lang.String r3) {
        /*
            r1 = this;
            r2.getClass()
            r1 = 0
            if (r3 == 0) goto L52
            int r0 = r3.hashCode()
            switch(r0) {
                case -1383228885: goto L35;
                case -1364013995: goto L26;
                case 115029: goto L17;
                case 3005871: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L3d
        Le:
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L52
            goto L3d
        L17:
            java.lang.String r0 = "top"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L20
            goto L3d
        L20:
            r1 = 48
            r2.setGravityVertical$ReactAndroid_release(r1)
            return
        L26:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2f
            goto L3d
        L2f:
            r1 = 16
            r2.setGravityVertical$ReactAndroid_release(r1)
            return
        L35:
            java.lang.String r0 = "bottom"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
        L3d:
            java.lang.String r0 = "Invalid textAlignVertical: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            defpackage.xi3.o(r0, r3)
            r2.setGravityVertical$ReactAndroid_release(r1)
            return
        L4c:
            r1 = 80
            r2.setGravityVertical$ReactAndroid_release(r1)
            return
        L52:
            r2.setGravityVertical$ReactAndroid_release(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlignVertical(com.facebook.react.views.textinput.ReactEditText, java.lang.String):void");
    }

    @dk8(name = "autoComplete")
    public final void setTextContentType(@NotNull ReactEditText view, @Nullable String autoComplete) {
        view.getClass();
        if (autoComplete == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if ("off".equals(autoComplete)) {
            setImportantForAutofill(view, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (!map.containsKey(autoComplete)) {
            xi3.o("ReactNative", "Invalid autoComplete: ".concat(autoComplete));
            setImportantForAutofill(view, 2);
            return;
        }
        String[] strArr = new String[1];
        String str = map.get(autoComplete);
        if (str == null) {
            j2b.h("Required value was null.");
        } else {
            strArr[0] = str;
            setAutofillHints(view, strArr);
        }
    }

    @dk8(name = "textDecorationLine")
    public final void setTextDecorationLine(@NotNull ReactEditText view, @Nullable String textDecorationLineString) {
        Collection collectionL0;
        view.getClass();
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (textDecorationLineString == null) {
            return;
        }
        List<String> listSplit = new Regex(" ").split(textDecorationLineString, 0);
        if (listSplit.isEmpty()) {
            collectionL0 = EmptyList.INSTANCE;
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            } else {
                collectionL0 = EmptyList.INSTANCE;
                break;
            }
        }
        for (String str : (String[]) collectionL0.toArray(new String[0])) {
            if (Intrinsics.b(str, TtmlNode.UNDERLINE)) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (Intrinsics.b(str, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @dk8(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(@NotNull ReactEditText view, @Nullable Integer underlineColor) {
        view.getClass();
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable drawableMutate = background.mutate();
                if (drawableMutate == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                background = drawableMutate;
            } catch (NullPointerException e) {
                xi3.g(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e);
            }
        }
        if (underlineColor == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(underlineColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @dk8(defaultBoolean = true, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(@NotNull ReactEditText view, boolean showKeyboardOnFocus) {
        view.getClass();
        view.setShowSoftInputOnFocus(showKeyboardOnFocus);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(@NotNull ReactEditText view, @NotNull Object extraData) {
        view.getClass();
        extraData.getClass();
        if (extraData instanceof sl8) {
            sl8 sl8Var = (sl8) extraData;
            Spannable spannable = sl8Var.a;
            int paddingLeft = (int) sl8Var.d;
            int paddingTop = (int) sl8Var.e;
            int paddingRight = (int) sl8Var.f;
            int paddingBottom = (int) sl8Var.g;
            int length = -1;
            if (paddingLeft != -1 || paddingTop != -1 || paddingRight != -1 || paddingBottom != -1) {
                if (paddingLeft == -1) {
                    paddingLeft = view.getPaddingLeft();
                }
                if (paddingTop == -1) {
                    paddingTop = view.getPaddingTop();
                }
                if (paddingRight == -1) {
                    paddingRight = view.getPaddingRight();
                }
                if (paddingBottom == -1) {
                    paddingBottom = view.getPaddingBottom();
                }
                view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            }
            if (sl8Var.c) {
                int i2 = caa.a;
                lb0.Q(spannable, view);
            }
            if (view.getSelectionStart() == view.getSelectionEnd()) {
                Editable text = view.getText();
                length = spannable.length() - ((text != null ? text.length() : 0) - view.getSelectionStart());
            }
            int i3 = length;
            view.g(sl8Var);
            if (sl8Var.b >= view.nativeEventCount) {
                view.f(length, i3);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Object updateState(@NotNull ReactEditText view, @NotNull bl8 props, @NotNull pv9 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        QwertyKeyListener qwertyKeyListener = ReactEditText.O;
        if (view.getStateWrapper() == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(view, props, stateDataMapBuffer);
        }
        return null;
    }

    @NotNull
    public final ch8 createShadowNodeInstance(@Nullable xl8 reactTextViewManagerCallback) {
        return new nl8(reactTextViewManagerCallback);
    }

    private final void setImportantForAutofill(ReactEditText view, int mode) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setImportantForAutofill(mode);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @ff2
    public void receiveCommand(@NotNull ReactEditText reactEditText, int commandId, @Nullable ReadableArray args) {
        reactEditText.getClass();
        if (commandId == 1) {
            receiveCommand(reactEditText, "focus", args);
        } else if (commandId == 2) {
            receiveCommand(reactEditText, "blur", args);
        } else {
            if (commandId != 4) {
                return;
            }
            receiveCommand(reactEditText, "setTextAndSelection", args);
        }
    }

    private final sl8 getReactTextUpdate(String text, int mostRecentEventCount) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) text);
        return new sl8(spannableStringBuilder, mostRecentEventCount, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0);
    }
}
