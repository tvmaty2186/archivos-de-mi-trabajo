package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import defpackage.abb;
import defpackage.ap1;
import defpackage.aq7;
import defpackage.bbb;
import defpackage.ca;
import defpackage.ce7;
import defpackage.cf7;
import defpackage.ck1;
import defpackage.cr6;
import defpackage.cw1;
import defpackage.d94;
import defpackage.di6;
import defpackage.dq1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.ee7;
import defpackage.ek1;
import defpackage.eq1;
import defpackage.fbb;
import defpackage.ff2;
import defpackage.fh4;
import defpackage.fs5;
import defpackage.ft8;
import defpackage.g44;
import defpackage.gk1;
import defpackage.ha;
import defpackage.hk1;
import defpackage.ht8;
import defpackage.i59;
import defpackage.im0;
import defpackage.j2b;
import defpackage.jh6;
import defpackage.jk1;
import defpackage.k04;
import defpackage.kk1;
import defpackage.lh6;
import defpackage.lk1;
import defpackage.lq6;
import defpackage.mh6;
import defpackage.mk1;
import defpackage.n59;
import defpackage.o59;
import defpackage.p59;
import defpackage.pe7;
import defpackage.q59;
import defpackage.qe7;
import defpackage.qr5;
import defpackage.r59;
import defpackage.rv;
import defpackage.u58;
import defpackage.xla;
import defpackage.y9;
import defpackage.z9;
import defpackage.zd7;
import defpackage.zo8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000è\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 Ô\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\t2\u00020\f2\u00020\r2\u00020\t2\u00020\u000e2\u00020\t:\nÕ\u0001Ö\u0001×\u0001\u009c\u0001Ø\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0015¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u00132\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001b\u0010\u001fJ#\u0010\u001b\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\u001b\u0010\"J#\u0010#\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0013H\u0017¢\u0006\u0004\b$\u0010\u0010J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00132\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00132\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b,\u0010+J)\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u0002002\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u0002002\u0006\u0010-\u001a\u00020\u00192\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010=\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;2\u0006\u0010?\u001a\u00020\u0003H\u0016¢\u0006\u0004\b=\u0010@J'\u0010=\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010B\u001a\u00020AH\u0017¢\u0006\u0004\b=\u0010CJ\u0017\u0010D\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\bD\u0010>J\u000f\u0010E\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u0010\u0010J\u000f\u0010F\u001a\u00020\u0013H\u0017¢\u0006\u0004\bF\u0010\u0010J\u001f\u0010J\u001a\u00020\u00132\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u0019H\u0017¢\u0006\u0004\bJ\u0010KJ)\u0010J\u001a\u00020\u00132\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00192\b\u0010L\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\bJ\u0010MJA\u0010S\u001a\u00020\u00132\u0006\u0010H\u001a\u00020N2\u0006\u0010I\u001a\u00020\u00192\b\u0010O\u001a\u0004\u0018\u00010G2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u0019H\u0017¢\u0006\u0004\bS\u0010TJK\u0010S\u001a\u00020\u00132\u0006\u0010H\u001a\u00020N2\u0006\u0010I\u001a\u00020\u00192\b\u0010O\u001a\u0004\u0018\u00010G2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u00192\b\u0010L\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\bS\u0010UJ)\u0010X\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u00192\b\u0010W\u001a\u0004\u0018\u00010GH\u0015¢\u0006\u0004\bX\u0010YJ-\u0010_\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u00192\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0006\u0010^\u001a\u00020]H\u0017¢\u0006\u0004\b_\u0010`JI\u0010j\u001a\b\u0012\u0004\u0012\u00028\u00000i\"\u0004\b\u0000\u0010a\"\u0004\b\u0001\u0010b2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010c2\u0006\u0010f\u001a\u00020e2\f\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00010g¢\u0006\u0004\bj\u0010kJA\u0010j\u001a\b\u0012\u0004\u0012\u00028\u00000i\"\u0004\b\u0000\u0010a\"\u0004\b\u0001\u0010b2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010c2\f\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00010g¢\u0006\u0004\bj\u0010lJ\u0017\u0010o\u001a\u00020\u00132\u0006\u0010n\u001a\u00020mH\u0017¢\u0006\u0004\bo\u0010pJ\u001b\u0010r\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020m0q¢\u0006\u0004\br\u0010sJ\u001b\u0010t\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020m0q¢\u0006\u0004\bt\u0010sJ\u0017\u0010v\u001a\u00020\u00132\u0006\u0010u\u001a\u00020\u0019H\u0017¢\u0006\u0004\bv\u0010\u001cJ\u001b\u0010w\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190q¢\u0006\u0004\bw\u0010sJ\u001b\u0010x\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190q¢\u0006\u0004\bx\u0010sJ\u0017\u0010y\u001a\u00020\u00132\u0006\u0010H\u001a\u00020GH\u0015¢\u0006\u0004\by\u0010zJ\u001b\u0010{\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020G0q¢\u0006\u0004\b{\u0010sJ\u001b\u0010|\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020G0q¢\u0006\u0004\b|\u0010sJ\u0017\u0010~\u001a\u00020\u00132\u0006\u0010}\u001a\u000200H\u0017¢\u0006\u0004\b~\u0010\u007fJ \u0010~\u001a\u00020\u00132\u0006\u0010}\u001a\u0002002\u0006\u0010n\u001a\u00020mH\u0017¢\u0006\u0005\b~\u0010\u0080\u0001J\u001e\u0010\u0082\u0001\u001a\u00020\u00132\r\u0010)\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010q¢\u0006\u0005\b\u0082\u0001\u0010sJ\u001e\u0010\u0083\u0001\u001a\u00020\u00132\r\u0010)\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010q¢\u0006\u0005\b\u0083\u0001\u0010sJ\u001a\u0010\u0085\u0001\u001a\u00020\u00132\u0007\u0010\u0084\u0001\u001a\u000200H\u0017¢\u0006\u0005\b\u0085\u0001\u0010\u007fJ#\u0010\u0085\u0001\u001a\u00020\u00132\u0007\u0010\u0084\u0001\u001a\u0002002\u0006\u0010n\u001a\u00020mH\u0017¢\u0006\u0006\b\u0085\u0001\u0010\u0080\u0001J\u001e\u0010\u0087\u0001\u001a\u00020\u00132\r\u0010)\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010q¢\u0006\u0005\b\u0087\u0001\u0010sJ\u001e\u0010\u0088\u0001\u001a\u00020\u00132\r\u0010)\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010q¢\u0006\u0005\b\u0088\u0001\u0010sJ\u0011\u0010\u0089\u0001\u001a\u00020\u0013H\u0015¢\u0006\u0005\b\u0089\u0001\u0010\u0010J\u0019\u0010\u008b\u0001\u001a\u00020\u00132\u0007\u0010)\u001a\u00030\u008a\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0019\u0010\u008d\u0001\u001a\u00020\u00132\u0007\u0010)\u001a\u00030\u008a\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u0010R\u0018\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001f\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u0012\u0005\b\u0098\u0001\u0010\u0010R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R!\u0010¤\u0001\u001a\u00030\u009f\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¥\u0001\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b¥\u0001\u0010aR\u0018\u0010§\u0001\u001a\u00030¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010©\u0001\u001a\u00020e8\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R$\u0010®\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020m0q0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R$\u0010°\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190q0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010¯\u0001R$\u0010±\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0q0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010¯\u0001R%\u0010²\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0081\u00010q0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010¯\u0001R%\u0010³\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010q0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010¯\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010¯\u0001R\u0019\u0010µ\u0001\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0019\u0010·\u0001\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¶\u0001R!\u0010¼\u0001\u001a\u00030¸\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0001\u0010¡\u0001\u001a\u0006\bº\u0001\u0010»\u0001R(\u0010Â\u0001\u001a\u00030½\u00018FX\u0086\u0084\u0002¢\u0006\u0017\n\u0006\b¾\u0001\u0010¡\u0001\u0012\u0005\bÁ\u0001\u0010\u0010\u001a\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Ä\u0001\u001a\u0004\u0018\u00010\t8WX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010\u0017R\u0018\u0010È\u0001\u001a\u00030Å\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0018\u0010Ë\u0001\u001a\u00030\u0099\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u0018\u0010Ï\u0001\u001a\u00030Ì\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\bÍ\u0001\u0010Î\u0001R\u0015\u0010Ó\u0001\u001a\u00030Ð\u00018F¢\u0006\b\u001a\u0006\bÑ\u0001\u0010Ò\u0001¨\u0006Ù\u0001"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/core/app/ComponentActivity;", "Ldq1;", "Lds5;", "Lfbb;", "Lfh4;", "Lq59;", "Lzd7;", "Lha;", "", "Lce7;", "Lcf7;", "Lpe7;", "Lqe7;", "Ljh6;", "<init>", "()V", "Landroid/os/Bundle;", "outState", "", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onRetainNonConfigurationInstance", "()Ljava/lang/Object;", "onRetainCustomNonConfigurationInstance", "", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", TJAdUnitConstants.String.BEACON_PARAMS, "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "initializeViewTreeOwners", "Landroid/content/Context;", "peekAvailableContext", "()Landroid/content/Context;", "Lee7;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnContextAvailableListener", "(Lee7;)V", "removeOnContextAvailableListener", "featureId", "Landroid/view/Menu;", "menu", "", "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onMenuItemSelected", "(ILandroid/view/MenuItem;)Z", "onPanelClosed", "(ILandroid/view/Menu;)V", "Ldi6;", "provider", "addMenuProvider", "(Ldi6;)V", "owner", "(Ldi6;Lds5;)V", "Landroidx/lifecycle/Lifecycle$State;", "state", "(Ldi6;Lds5;Landroidx/lifecycle/Lifecycle$State;)V", "removeMenuProvider", "invalidateMenu", "onBackPressed", "Landroid/content/Intent;", "intent", "requestCode", "startActivityForResult", "(Landroid/content/Intent;I)V", "options", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "startIntentSenderForResult", "(Landroid/content/IntentSender;ILandroid/content/Intent;III)V", "(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "I", "O", "Lz9;", "contract", "Landroidx/activity/result/a;", "registry", "Ly9;", "callback", "Lca;", "registerForActivityResult", "(Lz9;Landroidx/activity/result/a;Ly9;)Lca;", "(Lz9;Ly9;)Lca;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lap1;", "addOnConfigurationChangedListener", "(Lap1;)V", "removeOnConfigurationChangedListener", AppLovinEventTypes.USER_COMPLETED_LEVEL, "onTrimMemory", "addOnTrimMemoryListener", "removeOnTrimMemoryListener", "onNewIntent", "(Landroid/content/Intent;)V", "addOnNewIntentListener", "removeOnNewIntentListener", "isInMultiWindowMode", "onMultiWindowModeChanged", "(Z)V", "(ZLandroid/content/res/Configuration;)V", "Llq6;", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Laq7;", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener", "onUserLeaveHint", "Ljava/lang/Runnable;", "addOnUserLeaveHintListener", "(Ljava/lang/Runnable;)V", "removeOnUserLeaveHintListener", "reportFullyDrawn", "Leq1;", "contextAwareHelper", "Leq1;", "Lmh6;", "menuHostHelper", "Lmh6;", "Lo59;", "savedStateRegistryController", "Lo59;", "getSavedStateRegistryController$annotations", "Lebb;", "_viewModelStore", "Lebb;", "Lkk1;", "reportFullyDrawnExecutor", "Lkk1;", "Lg44;", "fullyDrawnReporter$delegate", "Lkotlin/Lazy;", "getFullyDrawnReporter", "()Lg44;", "fullyDrawnReporter", "contentLayoutId", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Ljava/util/concurrent/atomic/AtomicInteger;", "activityResultRegistry", "Landroidx/activity/result/a;", "getActivityResultRegistry", "()Landroidx/activity/result/a;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onConfigurationChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onTrimMemoryListeners", "onNewIntentListeners", "onMultiWindowModeChangedListeners", "onPictureInPictureModeChangedListeners", "onUserLeaveHintListeners", "dispatchingOnMultiWindowModeChanged", "Z", "dispatchingOnPictureInPictureModeChanged", "Lbbb;", "defaultViewModelProviderFactory$delegate", "getDefaultViewModelProviderFactory", "()Lbbb;", "defaultViewModelProviderFactory", "Landroidx/activity/b;", "onBackPressedDispatcher$delegate", "getOnBackPressedDispatcher", "()Landroidx/activity/b;", "getOnBackPressedDispatcher$annotations", "onBackPressedDispatcher", "getLastCustomNonConfigurationInstance", "lastCustomNonConfigurationInstance", "Lqr5;", "getLifecycle", "()Lqr5;", RequestParameters.SUBRESOURCE_LIFECYCLE, "getViewModelStore", "()Lebb;", "viewModelStore", "Lcw1;", "getDefaultViewModelCreationExtras", "()Lcw1;", "defaultViewModelCreationExtras", "Ln59;", "getSavedStateRegistry", "()Ln59;", "savedStateRegistry", "Companion", "ji1", "hk1", "jk1", "lk1", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ComponentActivity extends androidx.core.app.ComponentActivity implements dq1, fbb, fh4, q59, zd7, ha, ce7, cf7, pe7, qe7, jh6 {

    @NotNull
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";

    @NotNull
    private static final hk1 Companion = new hk1();
    public static final /* synthetic */ int w = 0;

    @Nullable
    private ebb _viewModelStore;

    @NotNull
    private final androidx.activity.result.a activityResultRegistry;
    private int contentLayoutId;

    @NotNull
    private final eq1 contextAwareHelper;

    /* JADX INFO: renamed from: defaultViewModelProviderFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy defaultViewModelProviderFactory;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;

    /* JADX INFO: renamed from: fullyDrawnReporter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullyDrawnReporter;

    @NotNull
    private final mh6 menuHostHelper;

    @NotNull
    private final AtomicInteger nextLocalRequestCode;

    /* JADX INFO: renamed from: onBackPressedDispatcher$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy onBackPressedDispatcher;

    @NotNull
    private final CopyOnWriteArrayList<ap1> onConfigurationChangedListeners;

    @NotNull
    private final CopyOnWriteArrayList<ap1> onMultiWindowModeChangedListeners;

    @NotNull
    private final CopyOnWriteArrayList<ap1> onNewIntentListeners;

    @NotNull
    private final CopyOnWriteArrayList<ap1> onPictureInPictureModeChangedListeners;

    @NotNull
    private final CopyOnWriteArrayList<ap1> onTrimMemoryListeners;

    @NotNull
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;

    @NotNull
    private final kk1 reportFullyDrawnExecutor;

    @NotNull
    private final o59 savedStateRegistryController;

    public ComponentActivity() {
        this.contextAwareHelper = new eq1();
        final int i2 = 0;
        this.menuHostHelper = new mh6(new ck1(this, i2));
        p59 p59Var = new p59(this, new u58(this, 16));
        this.savedStateRegistryController = new o59(p59Var);
        this.reportFullyDrawnExecutor = new lk1(this);
        this.fullyDrawnReporter = kotlin.a.b(new Function0<g44>() { // from class: androidx.activity.ComponentActivity$fullyDrawnReporter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final g44 invoke() {
                kk1 kk1Var = this.this$0.reportFullyDrawnExecutor;
                final ComponentActivity componentActivity = this.this$0;
                return new g44(kk1Var, new Function0<Unit>() { // from class: androidx.activity.ComponentActivity$fullyDrawnReporter$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m3invoke();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m3invoke() {
                        componentActivity.reportFullyDrawn();
                    }
                });
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new mk1(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            j2b.h("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().a(new LifecycleEventObserver(this) { // from class: dk1
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
                Window window;
                View viewPeekDecorView;
                int i3 = i2;
                ComponentActivity componentActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = ComponentActivity.w;
                        ds5Var.getClass();
                        lifecycle$Event.getClass();
                        if (lifecycle$Event == Lifecycle$Event.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.b(componentActivity, ds5Var, lifecycle$Event);
                        break;
                }
            }
        });
        final int i3 = 1;
        getLifecycle().a(new LifecycleEventObserver(this) { // from class: dk1
            public final /* synthetic */ ComponentActivity b;

            {
                this.b = this;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
                Window window;
                View viewPeekDecorView;
                int i4 = i3;
                ComponentActivity componentActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = ComponentActivity.w;
                        ds5Var.getClass();
                        lifecycle$Event.getClass();
                        if (lifecycle$Event == Lifecycle$Event.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.b(componentActivity, ds5Var, lifecycle$Event);
                        break;
                }
            }
        });
        getLifecycle().a(new zo8(this, i3));
        p59Var.a();
        i59.b(this);
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new ek1(this, i2));
        addOnContextAvailableListener(new ee7() { // from class: fk1
            @Override // defpackage.ee7
            public final void a(ComponentActivity componentActivity) {
                ComponentActivity.a(this.a, componentActivity);
            }
        });
        this.defaultViewModelProviderFactory = kotlin.a.b(new Function0<r59>() { // from class: androidx.activity.ComponentActivity$defaultViewModelProviderFactory$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final r59 invoke() {
                Application application = this.this$0.getApplication();
                ComponentActivity componentActivity = this.this$0;
                return new r59(application, componentActivity, componentActivity.getIntent() != null ? this.this$0.getIntent().getExtras() : null);
            }
        });
        this.onBackPressedDispatcher = kotlin.a.b(new Function0<b>() { // from class: androidx.activity.ComponentActivity$onBackPressedDispatcher$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final b invoke() {
                b bVar = new b(new ck1(this.this$0, 1));
                ComponentActivity componentActivity = this.this$0;
                if (Build.VERSION.SDK_INT >= 33) {
                    if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                        new Handler(Looper.getMainLooper()).post(new im0(14, componentActivity, bVar));
                        return bVar;
                    }
                    componentActivity.getLifecycle().a(new gk1(0, bVar, componentActivity));
                }
                return bVar;
            }
        });
    }

    public static void a(ComponentActivity componentActivity, Context context) {
        context.getClass();
        Bundle bundleA = componentActivity.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            androidx.activity.result.a aVar = componentActivity.activityResultRegistry;
            LinkedHashMap linkedHashMap = aVar.b;
            LinkedHashMap linkedHashMap2 = aVar.a;
            Bundle bundle = aVar.g;
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                aVar.d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str = stringArrayList.get(i2);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        xla.c(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i2);
                num2.getClass();
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i2);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                aVar.b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }

    public static final void access$ensureViewModelStore(ComponentActivity componentActivity) {
        if (componentActivity._viewModelStore == null) {
            jk1 jk1Var = (jk1) componentActivity.getLastNonConfigurationInstance();
            if (jk1Var != null) {
                componentActivity._viewModelStore = jk1Var.b();
            }
            if (componentActivity._viewModelStore == null) {
                componentActivity._viewModelStore = new ebb();
            }
        }
    }

    public static void b(ComponentActivity componentActivity, ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            componentActivity.contextAwareHelper.b = null;
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().a();
            }
            lk1 lk1Var = (lk1) componentActivity.reportFullyDrawnExecutor;
            ComponentActivity componentActivity2 = lk1Var.d;
            componentActivity2.getWindow().getDecorView().removeCallbacks(lk1Var);
            componentActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(lk1Var);
        }
    }

    public static Bundle c(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        androidx.activity.result.a aVar = componentActivity.activityResultRegistry;
        aVar.getClass();
        LinkedHashMap linkedHashMap = aVar.b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(aVar.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(aVar.g));
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        kk1 kk1Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk1) kk1Var).a(decorView);
        super.addContentView(view, params);
    }

    public void addMenuProvider(@NotNull di6 provider, @NotNull ds5 owner) {
        provider.getClass();
        owner.getClass();
        mh6 mh6Var = this.menuHostHelper;
        mh6Var.b.add(provider);
        mh6Var.a.run();
        qr5 lifecycle = owner.getLifecycle();
        HashMap map = mh6Var.c;
        lh6 lh6Var = (lh6) map.remove(provider);
        if (lh6Var != null) {
            lh6Var.a();
        }
        map.put(provider, new lh6(lifecycle, new gk1(2, mh6Var, provider)));
    }

    @Override // defpackage.ce7
    public final void addOnConfigurationChangedListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void addOnContextAvailableListener(@NotNull ee7 listener) {
        listener.getClass();
        eq1 eq1Var = this.contextAwareHelper;
        eq1Var.getClass();
        ComponentActivity componentActivity = eq1Var.b;
        if (componentActivity != null) {
            listener.a(componentActivity);
        }
        eq1Var.a.add(listener);
    }

    @Override // defpackage.pe7
    public final void addOnMultiWindowModeChangedListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    public final void addOnNewIntentListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onNewIntentListeners.add(listener);
    }

    @Override // defpackage.qe7
    public final void addOnPictureInPictureModeChangedListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // defpackage.cf7
    public final void addOnTrimMemoryListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onTrimMemoryListeners.add(listener);
    }

    public final void addOnUserLeaveHintListener(@NotNull Runnable listener) {
        listener.getClass();
        this.onUserLeaveHintListeners.add(listener);
    }

    @Override // defpackage.ha
    @NotNull
    public final androidx.activity.result.a getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // defpackage.fh4
    @NotNull
    public cw1 getDefaultViewModelCreationExtras() {
        cr6 cr6Var = new cr6(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cr6Var.a;
        if (application != null) {
            Application application2 = getApplication();
            application2.getClass();
            linkedHashMap.put(abb.d, application2);
        }
        linkedHashMap.put(i59.a, this);
        linkedHashMap.put(i59.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(i59.c, extras);
        }
        return cr6Var;
    }

    @Override // defpackage.fh4
    @NotNull
    public bbb getDefaultViewModelProviderFactory() {
        return (bbb) this.defaultViewModelProviderFactory.getValue();
    }

    @NotNull
    public g44 getFullyDrawnReporter() {
        return (g44) this.fullyDrawnReporter.getValue();
    }

    @ff2
    @Nullable
    public Object getLastCustomNonConfigurationInstance() {
        jk1 jk1Var = (jk1) getLastNonConfigurationInstance();
        if (jk1Var != null) {
            return jk1Var.a();
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, defpackage.ds5
    @NotNull
    public qr5 getLifecycle() {
        return super.getLifecycle();
    }

    @Override // defpackage.zd7
    @NotNull
    public final b getOnBackPressedDispatcher() {
        return (b) this.onBackPressedDispatcher.getValue();
    }

    @Override // defpackage.q59
    @NotNull
    public final n59 getSavedStateRegistry() {
        return this.savedStateRegistryController.b;
    }

    @Override // defpackage.fbb
    @NotNull
    public ebb getViewModelStore() {
        if (getApplication() == null) {
            j2b.h("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this._viewModelStore == null) {
            jk1 jk1Var = (jk1) getLastNonConfigurationInstance();
            if (jk1Var != null) {
                this._viewModelStore = jk1Var.b();
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new ebb();
            }
        }
        ebb ebbVar = this._viewModelStore;
        ebbVar.getClass();
        return ebbVar;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        d94.N(decorView5, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    @ff2
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (this.activityResultRegistry.a(requestCode, resultCode, data)) {
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.app.Activity
    @ff2
    public void onBackPressed() {
        getOnBackPressedDispatcher().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        newConfig.getClass();
        super.onConfigurationChanged(newConfig);
        Iterator<ap1> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.a(bundle);
        eq1 eq1Var = this.contextAwareHelper;
        eq1Var.getClass();
        eq1Var.b = this;
        Iterator it = eq1Var.a.iterator();
        while (it.hasNext()) {
            ((ee7) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i2 = ht8.b;
        ft8.b(this);
        int i3 = this.contentLayoutId;
        if (i3 != 0) {
            setContentView(i3);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int featureId, @NotNull Menu menu) {
        menu.getClass();
        if (featureId != 0) {
            return true;
        }
        super.onCreatePanelMenu(featureId, menu);
        mh6 mh6Var = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = mh6Var.b.iterator();
        while (it.hasNext()) {
            ((k04) ((di6) it.next())).a.k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int featureId, @NotNull MenuItem item) {
        item.getClass();
        if (super.onMenuItemSelected(featureId, item)) {
            return true;
        }
        if (featureId == 0) {
            return this.menuHostHelper.a(item);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, @NotNull Configuration newConfig) {
        newConfig.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<ap1> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new lq6(isInMultiWindowMode, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<ap1> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int featureId, @NotNull Menu menu) {
        menu.getClass();
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((k04) ((di6) it.next())).a.q(menu);
        }
        super.onPanelClosed(featureId, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, @NotNull Configuration newConfig) {
        newConfig.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<ap1> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new aq7(isInPictureInPictureMode, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int featureId, @Nullable View view, @NotNull Menu menu) {
        menu.getClass();
        if (featureId != 0) {
            return true;
        }
        super.onPreparePanel(featureId, view, menu);
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((k04) ((di6) it.next())).a.t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    @ff2
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        permissions.getClass();
        grantResults.getClass();
        if (this.activityResultRegistry.a(requestCode, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @ff2
    @Nullable
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    @Nullable
    public final Object onRetainNonConfigurationInstance() {
        jk1 jk1Var;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        ebb ebbVarB = this._viewModelStore;
        if (ebbVarB == null && (jk1Var = (jk1) getLastNonConfigurationInstance()) != null) {
            ebbVarB = jk1Var.b();
        }
        if (ebbVarB == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        jk1 jk1Var2 = new jk1();
        jk1Var2.c(objOnRetainCustomNonConfigurationInstance);
        jk1Var2.d(ebbVarB);
        return jk1Var2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        outState.getClass();
        if (getLifecycle() instanceof fs5) {
            qr5 lifecycle = getLifecycle();
            lifecycle.getClass();
            ((fs5) lifecycle).h(Lifecycle$State.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.b(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Iterator<ap1> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(level));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @Nullable
    public Context peekAvailableContext() {
        return this.contextAwareHelper.b;
    }

    @NotNull
    public final <I, O> ca registerForActivityResult(@NotNull z9 contract, @NotNull androidx.activity.result.a registry, @NotNull y9 callback) {
        contract.getClass();
        registry.getClass();
        callback.getClass();
        return registry.d("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // defpackage.jh6
    public void removeMenuProvider(@NotNull di6 provider) {
        provider.getClass();
        this.menuHostHelper.b(provider);
    }

    @Override // defpackage.ce7
    public final void removeOnConfigurationChangedListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onConfigurationChangedListeners.remove(listener);
    }

    @Override // defpackage.dq1
    public final void removeOnContextAvailableListener(@NotNull ee7 listener) {
        listener.getClass();
        eq1 eq1Var = this.contextAwareHelper;
        eq1Var.getClass();
        eq1Var.a.remove(listener);
    }

    @Override // defpackage.pe7
    public final void removeOnMultiWindowModeChangedListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    public final void removeOnNewIntentListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onNewIntentListeners.remove(listener);
    }

    @Override // defpackage.qe7
    public final void removeOnPictureInPictureModeChangedListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // defpackage.cf7
    public final void removeOnTrimMemoryListener(@NotNull ap1 listener) {
        listener.getClass();
        this.onTrimMemoryListeners.remove(listener);
    }

    public final void removeOnUserLeaveHintListener(@NotNull Runnable listener) {
        listener.getClass();
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (rv.V()) {
                Trace.beginSection(rv.r0("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int layoutResID) {
        initializeViewTreeOwners();
        kk1 kk1Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk1) kk1Var).a(decorView);
        super.setContentView(layoutResID);
    }

    @Override // android.app.Activity
    @ff2
    public void startActivityForResult(@NotNull Intent intent, int requestCode) {
        intent.getClass();
        super.startActivityForResult(intent, requestCode);
    }

    @Override // android.app.Activity
    @ff2
    public void startIntentSenderForResult(@NotNull IntentSender intent, int requestCode, @Nullable Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws IntentSender.SendIntentException {
        intent.getClass();
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags);
    }

    @Override // android.app.Activity
    @ff2
    public void startActivityForResult(@NotNull Intent intent, int requestCode, @Nullable Bundle options) {
        intent.getClass();
        super.startActivityForResult(intent, requestCode, options);
    }

    @Override // android.app.Activity
    @ff2
    public void startIntentSenderForResult(@NotNull IntentSender intent, int requestCode, @Nullable Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, @Nullable Bundle options) throws IntentSender.SendIntentException {
        intent.getClass();
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags, options);
    }

    @Override // android.app.Activity
    public void setContentView(@Nullable View view) {
        initializeViewTreeOwners();
        kk1 kk1Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk1) kk1Var).a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        kk1 kk1Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk1) kk1Var).a(decorView);
        super.setContentView(view, params);
    }

    @NotNull
    public final <I, O> ca registerForActivityResult(@NotNull z9 contract, @NotNull y9 callback) {
        contract.getClass();
        callback.getClass();
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    @Override // android.app.Activity
    @ff2
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<ap1> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new lq6(isInMultiWindowMode));
        }
    }

    @Override // android.app.Activity
    @ff2
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<ap1> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new aq7(isInPictureInPictureMode));
        }
    }

    @Override // defpackage.jh6
    public void addMenuProvider(@NotNull di6 provider) {
        provider.getClass();
        mh6 mh6Var = this.menuHostHelper;
        mh6Var.b.add(provider);
        mh6Var.a.run();
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(@NotNull final di6 provider, @NotNull ds5 owner, @NotNull final Lifecycle$State state) {
        provider.getClass();
        owner.getClass();
        state.getClass();
        final mh6 mh6Var = this.menuHostHelper;
        mh6Var.getClass();
        qr5 lifecycle = owner.getLifecycle();
        HashMap map = mh6Var.c;
        lh6 lh6Var = (lh6) map.remove(provider);
        if (lh6Var != null) {
            lh6Var.a();
        }
        map.put(provider, new lh6(lifecycle, new LifecycleEventObserver() { // from class: kh6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
                mh6 mh6Var2 = mh6Var;
                mh6Var2.getClass();
                Runnable runnable = mh6Var2.a;
                CopyOnWriteArrayList copyOnWriteArrayList = mh6Var2.b;
                Lifecycle$State lifecycle$State = state;
                Lifecycle$Event lifecycle$EventUpTo = Lifecycle$Event.upTo(lifecycle$State);
                di6 di6Var = provider;
                if (lifecycle$Event == lifecycle$EventUpTo) {
                    copyOnWriteArrayList.add(di6Var);
                    runnable.run();
                } else if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    mh6Var2.b(di6Var);
                } else if (lifecycle$Event == Lifecycle$Event.downFrom(lifecycle$State)) {
                    copyOnWriteArrayList.remove(di6Var);
                    runnable.run();
                }
            }
        }));
    }

    public ComponentActivity(int i2) {
        this();
        this.contentLayoutId = i2;
    }
}
