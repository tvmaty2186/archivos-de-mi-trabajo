package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.media3.common.util.GlUtil$GlException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rha implements y89, z89 {
    public final /* synthetic */ int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    /* JADX WARN: Code duplicated, block: B:162:0x0492  */
    /* JADX WARN: Code duplicated, block: B:171:0x04cb  */
    public rha(r77 r77Var) {
        int i2;
        Notification.BubbleMetadata bubbleMetadataB;
        Bundle[] bundleArr;
        int i3;
        ArrayList arrayList;
        a77 a77VarL;
        int i4;
        this.a = 5;
        new ArrayList();
        this.c = new Bundle();
        this.f = r77Var;
        Context context = r77Var.a;
        ArrayList arrayList2 = r77Var.S;
        ArrayList arrayList3 = r77Var.c;
        ArrayList arrayList4 = r77Var.d;
        this.d = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.e = l87.a(context, r77Var.H);
        } else {
            this.e = new Notification.Builder(context);
        }
        Notification notification = r77Var.P;
        ((Notification.Builder) this.e).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(r77Var.e).setContentText(r77Var.f).setContentInfo(r77Var.j).setContentIntent(r77Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(r77Var.f4019h, (notification.flags & 128) != 0).setNumber(r77Var.k).setProgress(r77Var.r, r77Var.s, r77Var.t);
        Notification.Builder builder = (Notification.Builder) this.e;
        IconCompat iconCompat = r77Var.f4020i;
        j87.b(builder, iconCompat == null ? null : dr4.g(iconCompat, context));
        ((Notification.Builder) this.e).setSubText(r77Var.p).setUsesChronometer(r77Var.n).setPriority(r77Var.l);
        g87 g87Var = r77Var.o;
        if (g87Var instanceof w77) {
            w77 w77Var = (w77) g87Var;
            PendingIntent pendingIntent = w77Var.f4461h;
            Integer num = w77Var.l;
            a77 a77VarL2 = pendingIntent == null ? w77Var.l(2131231505, R.string.call_notification_hang_up_action, num, R.color.call_notification_decline_color, w77Var.f4462i) : w77Var.l(2131231505, R.string.call_notification_decline_action, num, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = w77Var.g;
            if (pendingIntent2 == null) {
                a77VarL = null;
            } else {
                boolean z = w77Var.j;
                a77VarL = w77Var.l(z ? 2131231503 : 2131231501, z ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, w77Var.k, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList5 = new ArrayList(3);
            arrayList5.add(a77VarL2);
            ArrayList arrayList6 = ((r77) w77Var.b).b;
            if (arrayList6 != null) {
                int size = arrayList6.size();
                i4 = 2;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList6.get(i5);
                    i5++;
                    a77 a77Var = (a77) obj;
                    if (a77Var.g) {
                        arrayList5.add(a77Var);
                    } else if (!a77Var.a.getBoolean("key_action_priority") && i4 > 1) {
                        arrayList5.add(a77Var);
                        i4--;
                    }
                    if (a77VarL != null && i4 == 1) {
                        arrayList5.add(a77VarL);
                        i4--;
                    }
                }
            } else {
                i4 = 2;
            }
            if (a77VarL != null && i4 >= 1) {
                arrayList5.add(a77VarL);
            }
            int size2 = arrayList5.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList5.get(i6);
                i6++;
                b((a77) obj2);
            }
        } else {
            ArrayList arrayList7 = r77Var.b;
            int size3 = arrayList7.size();
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList7.get(i7);
                i7++;
                b((a77) obj3);
            }
        }
        Bundle bundle = r77Var.B;
        if (bundle != null) {
            ((Bundle) this.c).putAll(bundle);
        }
        ((Notification.Builder) this.e).setShowWhen(r77Var.m);
        h87.i((Notification.Builder) this.e, r77Var.x);
        h87.g((Notification.Builder) this.e, r77Var.u);
        h87.j((Notification.Builder) this.e, r77Var.w);
        h87.h((Notification.Builder) this.e, r77Var.v);
        this.b = r77Var.M;
        i87.b((Notification.Builder) this.e, r77Var.A);
        i87.c((Notification.Builder) this.e, r77Var.C);
        i87.f((Notification.Builder) this.e, r77Var.D);
        i87.d((Notification.Builder) this.e, r77Var.E);
        i87.e((Notification.Builder) this.e, notification.sound, notification.audioAttributes);
        String str = "";
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                int size4 = arrayList3.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj4 = arrayList3.get(i8);
                    i8++;
                    sp7 sp7Var = (sp7) obj4;
                    CharSequence charSequence = sp7Var.a;
                    String str2 = sp7Var.c;
                    if (str2 == null) {
                        if (charSequence != null) {
                            str2 = "name:" + ((Object) charSequence);
                        } else {
                            str2 = "";
                        }
                    }
                    arrayList.add(str2);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    yy yyVar = new yy(arrayList2.size() + arrayList.size());
                    yyVar.addAll(arrayList);
                    yyVar.addAll(arrayList2);
                    arrayList2 = new ArrayList(yyVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size5 = arrayList2.size();
            int i9 = 0;
            while (i9 < size5) {
                Object obj5 = arrayList2.get(i9);
                i9++;
                i87.a((Notification.Builder) this.e, (String) obj5);
            }
        }
        if (arrayList4.size() > 0) {
            if (r77Var.B == null) {
                r77Var.B = new Bundle();
            }
            Bundle bundle2 = r77Var.B.getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList4.size()) {
                String string = Integer.toString(i10);
                a77 a77Var2 = (a77) arrayList4.get(i10);
                Bundle bundle5 = new Bundle();
                if (a77Var2.b == null && (i3 = a77Var2.f38h) != 0) {
                    a77Var2.b = IconCompat.c(null, str, i3);
                }
                IconCompat iconCompat2 = a77Var2.b;
                Bundle bundle6 = a77Var2.a;
                ArrayList arrayList8 = arrayList4;
                bundle5.putInt(RewardPlus.ICON, iconCompat2 != null ? iconCompat2.d() : 0);
                bundle5.putCharSequence("title", a77Var2.f39i);
                bundle5.putParcelable("actionIntent", a77Var2.j);
                Bundle bundle7 = bundle6 != null ? new Bundle(bundle6) : new Bundle();
                bundle7.putBoolean("android.support.allowGeneratedReplies", a77Var2.d);
                bundle5.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, bundle7);
                yr8[] yr8VarArr = a77Var2.c;
                if (yr8VarArr == null) {
                    bundleArr = null;
                } else {
                    Bundle[] bundleArr2 = new Bundle[yr8VarArr.length];
                    int i11 = 0;
                    while (i11 < yr8VarArr.length) {
                        yr8 yr8Var = yr8VarArr[i11];
                        yr8[] yr8VarArr2 = yr8VarArr;
                        Bundle bundle8 = new Bundle();
                        int i12 = i11;
                        Bundle[] bundleArr3 = bundleArr2;
                        bundle8.putString("resultKey", yr8Var.a);
                        bundle8.putCharSequence("label", yr8Var.b);
                        bundle8.putCharSequenceArray("choices", yr8Var.c);
                        bundle8.putBoolean("allowFreeFormInput", yr8Var.d);
                        bundle8.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, yr8Var.f);
                        Set set = yr8Var.g;
                        if (set != null && !set.isEmpty()) {
                            ArrayList<String> arrayList9 = new ArrayList<>(set.size());
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                arrayList9.add((String) it.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList9);
                        }
                        bundleArr3[i12] = bundle8;
                        i11 = i12 + 1;
                        yr8VarArr = yr8VarArr2;
                        bundleArr2 = bundleArr3;
                    }
                    bundleArr = bundleArr2;
                }
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", a77Var2.e);
                bundle5.putInt("semanticAction", a77Var2.f);
                bundle4.putBundle(string, bundle5);
                i10++;
                arrayList4 = arrayList8;
                str = str;
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            if (r77Var.B == null) {
                r77Var.B = new Bundle();
            }
            r77Var.B.putBundle("android.car.EXTENSIONS", bundle2);
            ((Bundle) this.c).putBundle("android.car.EXTENSIONS", bundle3);
        }
        Icon icon = r77Var.R;
        if (icon != null) {
            j87.c((Notification.Builder) this.e, icon);
        }
        ((Notification.Builder) this.e).setExtras(r77Var.B);
        k87.e((Notification.Builder) this.e, null);
        RemoteViews remoteViews = r77Var.F;
        if (remoteViews != null) {
            k87.c((Notification.Builder) this.e, remoteViews);
        }
        RemoteViews remoteViews2 = r77Var.G;
        if (remoteViews2 != null) {
            k87.b((Notification.Builder) this.e, remoteViews2);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26) {
            l87.b((Notification.Builder) this.e, r77Var.I);
            l87.e((Notification.Builder) this.e, r77Var.q);
            l87.f((Notification.Builder) this.e, r77Var.J);
            l87.g((Notification.Builder) this.e, r77Var.L);
            l87.d((Notification.Builder) this.e, r77Var.M);
            if (r77Var.z) {
                l87.c((Notification.Builder) this.e, r77Var.y);
            }
            if (TextUtils.isEmpty(r77Var.H)) {
                i2 = 0;
            } else {
                i2 = 0;
                ((Notification.Builder) this.e).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        } else {
            i2 = 0;
        }
        if (i13 >= 28) {
            int size6 = arrayList3.size();
            int i14 = i2;
            while (i14 < size6) {
                Object obj6 = arrayList3.get(i14);
                i14++;
                sp7 sp7Var2 = (sp7) obj6;
                Notification.Builder builder2 = (Notification.Builder) this.e;
                sp7Var2.getClass();
                m87.a(builder2, rp7.b(sp7Var2));
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 29) {
            n87.a((Notification.Builder) this.e, r77Var.N);
            Notification.Builder builder3 = (Notification.Builder) this.e;
            o77 o77Var = r77Var.O;
            if (o77Var == null) {
                bubbleMetadataB = null;
            } else if (i15 >= 30) {
                bubbleMetadataB = n77.b(o77Var);
            } else if (i15 == 29) {
                bubbleMetadataB = m77.b(o77Var);
            } else {
                bubbleMetadataB = null;
            }
            n87.b(builder3, bubbleMetadataB);
            hy5 hy5Var = r77Var.K;
            if (hy5Var != null) {
                n87.d((Notification.Builder) this.e, hy5Var.b);
            }
        }
        if (r77Var.Q) {
            if (((r77) this.f).v) {
                this.b = 2;
            } else {
                this.b = 1;
            }
            ((Notification.Builder) this.e).setVibrate(null);
            ((Notification.Builder) this.e).setSound(null);
            int i16 = notification.defaults & (-4);
            notification.defaults = i16;
            ((Notification.Builder) this.e).setDefaults(i16);
            if (i15 >= 26) {
                if (TextUtils.isEmpty(((r77) this.f).u)) {
                    h87.g((Notification.Builder) this.e, NotificationCompat.GROUP_KEY_SILENT);
                }
                l87.d((Notification.Builder) this.e, this.b);
            }
        }
    }

    public static void c(int i2, int i3, String str) throws GlUtil$GlException {
        int iGlCreateShader = GLES20.glCreateShader(i3);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        yk7.m(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i2, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        yk7.l();
    }

    public static void d(int i2, int i3, String str) throws com.google.android.exoplayer2.util.GlUtil$GlException {
        int iGlCreateShader = GLES20.glCreateShader(i3);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        in7.o(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str, iArr[0] == 1);
        GLES20.glAttachShader(i2, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        in7.n();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0138  */
    @Override // defpackage.z89
    public void a(hl7 hl7Var) {
        tda tdaVar;
        tda tdaVar2;
        SparseArray sparseArray;
        int i2;
        int i3;
        char c;
        SparseArray sparseArray2 = (SparseArray) this.e;
        SparseIntArray sparseIntArray = (SparseIntArray) this.f;
        b31 b31Var = (b31) this.d;
        cla claVar = (cla) this.c;
        SparseArray sparseArray3 = claVar.g;
        SparseBooleanArray sparseBooleanArray = claVar.f456h;
        gz6 gz6Var = claVar.f;
        List list = claVar.c;
        int i4 = claVar.a;
        if (hl7Var.q() != 2) {
            return;
        }
        if (i4 == 1 || i4 == 2 || claVar.m == 1) {
            tdaVar = (tda) list.get(0);
        } else {
            tdaVar = new tda(((tda) list.get(0)).c());
            list.add(tdaVar);
        }
        if ((hl7Var.q() & 128) == 0) {
            return;
        }
        hl7Var.B(1);
        int iV = hl7Var.v();
        hl7Var.B(3);
        hl7Var.c(b31Var.d, 0, 2);
        b31Var.q(0);
        b31Var.t(3);
        claVar.s = b31Var.i(13);
        hl7Var.c(b31Var.d, 0, 2);
        b31Var.q(0);
        b31Var.t(4);
        hl7Var.B(b31Var.i(12));
        if (i4 == 2 && claVar.q == null) {
            hla hlaVarR = gz6Var.r(21, new rl7(21, (String) null, (ArrayList) null, iya.f));
            claVar.q = hlaVarR;
            if (hlaVarR != null) {
                hlaVarR.j(tdaVar, claVar.l, new fla(iV, 21, 8192, 1));
            }
        }
        sparseArray2.clear();
        sparseIntArray.clear();
        int iA = hl7Var.a();
        while (iA > 0) {
            hl7Var.c(b31Var.d, 0, 5);
            b31Var.q(0);
            int i5 = b31Var.i(8);
            b31Var.t(3);
            int i6 = b31Var.i(13);
            b31Var.t(4);
            int i7 = b31Var.i(12);
            int i8 = hl7Var.b;
            int i9 = i8 + i7;
            int i10 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (true) {
                if (hl7Var.b >= i9) {
                    i3 = iA;
                    break;
                }
                int iQ = hl7Var.q();
                i3 = iA;
                int iQ2 = hl7Var.b + hl7Var.q();
                if (iQ2 > i9) {
                    break;
                }
                b31 b31Var2 = b31Var;
                if (iQ == 5) {
                    long jR = hl7Var.r();
                    if (jR == 1094921523) {
                        i10 = 129;
                    } else if (jR == 1161904947) {
                        i10 = 135;
                    } else if (jR == 1094921524) {
                        i10 = 172;
                    } else if (jR == 1212503619) {
                        i10 = 36;
                    }
                } else if (iQ == 106) {
                    iQ2 = iQ2;
                    tdaVar = tdaVar;
                    i10 = 129;
                    iV = iV;
                } else if (iQ == 122) {
                    i10 = 135;
                    iQ2 = iQ2;
                } else if (iQ == 127) {
                    if (hl7Var.q() == 21) {
                        i10 = 172;
                    }
                } else if (iQ == 123) {
                    i10 = 138;
                } else if (iQ == 10) {
                    strTrim = hl7Var.o(3, w51.c).trim();
                } else if (iQ == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (hl7Var.b < iQ2) {
                        String strTrim2 = hl7Var.o(3, w51.c).trim();
                        hl7Var.q();
                        tda tdaVar3 = tdaVar;
                        byte[] bArr = new byte[4];
                        hl7Var.c(bArr, 0, 4);
                        arrayList2.add(new ela(strTrim2, bArr));
                        tdaVar = tdaVar3;
                        iQ2 = iQ2;
                        iV = iV;
                    }
                    iQ2 = iQ2;
                    iV = iV;
                    tdaVar = tdaVar;
                    arrayList = arrayList2;
                    i10 = 89;
                } else {
                    iQ2 = iQ2;
                    iV = iV;
                    tdaVar = tdaVar;
                    if (iQ == 111) {
                        i10 = 257;
                    }
                }
                hl7Var.B(iQ2 - hl7Var.b);
                tdaVar = tdaVar;
                iA = i3;
                iV = iV;
                b31Var = b31Var2;
            }
            b31 b31Var3 = b31Var;
            int i11 = iV;
            tda tdaVar4 = tdaVar;
            hl7Var.A(i9);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(hl7Var.a, i8, i9);
            int i12 = i10;
            rl7 rl7Var = new rl7(i12, strTrim, arrayList, bArrCopyOfRange);
            if (i5 == 6 || i5 == 5) {
                i5 = i12;
            }
            int i13 = i3 - (i7 + 5);
            int i14 = i4 == 2 ? i5 : i6;
            if (sparseBooleanArray.get(i14)) {
                c = 21;
            } else {
                c = 21;
                hla hlaVarR2 = (i4 == 2 && i5 == 21) ? claVar.q : gz6Var.r(i5, rl7Var);
                if (i4 != 2 || i6 < sparseIntArray.get(i14, 8192)) {
                    sparseIntArray.put(i14, i6);
                    sparseArray2.put(i14, hlaVarR2);
                }
            }
            iA = i13;
            tdaVar = tdaVar4;
            iV = i11;
            b31Var = b31Var3;
        }
        int i15 = iV;
        tda tdaVar5 = tdaVar;
        int size = sparseIntArray.size();
        int i16 = 0;
        while (i16 < size) {
            int iKeyAt = sparseIntArray.keyAt(i16);
            int iValueAt = sparseIntArray.valueAt(i16);
            sparseBooleanArray.put(iKeyAt, true);
            claVar.f457i.put(iValueAt, true);
            hla hlaVar = (hla) sparseArray2.valueAt(i16);
            if (hlaVar != null) {
                if (hlaVar != claVar.q) {
                    gi3 gi3Var = claVar.l;
                    i2 = i15;
                    fla flaVar = new fla(i2, iKeyAt, 8192, 1);
                    tdaVar2 = tdaVar5;
                    hlaVar.j(tdaVar2, gi3Var, flaVar);
                } else {
                    tdaVar2 = tdaVar5;
                    i2 = i15;
                }
                sparseArray = sparseArray3;
                sparseArray.put(iValueAt, hlaVar);
            } else {
                tdaVar2 = tdaVar5;
                sparseArray = sparseArray3;
                i2 = i15;
            }
            i16++;
            tdaVar5 = tdaVar2;
            sparseArray3 = sparseArray;
            i15 = i2;
        }
        SparseArray sparseArray4 = sparseArray3;
        if (i4 == 2) {
            if (claVar.n) {
                return;
            }
            claVar.l.endTracks();
            claVar.m = 0;
            claVar.n = true;
            return;
        }
        sparseArray4.remove(this.b);
        int i17 = i4 == 1 ? 0 : claVar.m - 1;
        claVar.m = i17;
        if (i17 == 0) {
            claVar.l.endTracks();
            claVar.n = true;
        }
    }

    public void b(a77 a77Var) {
        int i2;
        if (a77Var.b == null && (i2 = a77Var.f38h) != 0) {
            a77Var.b = IconCompat.c(null, "", i2);
        }
        IconCompat iconCompat = a77Var.b;
        int i3 = a77Var.f;
        boolean z = a77Var.d;
        Bundle bundle = a77Var.a;
        Notification.Action.Builder builderA = j87.a(iconCompat != null ? dr4.g(iconCompat, null) : null, a77Var.f39i, a77Var.j);
        yr8[] yr8VarArr = a77Var.c;
        if (yr8VarArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[yr8VarArr.length];
            for (int i4 = 0; i4 < yr8VarArr.length; i4++) {
                remoteInputArr[i4] = yr8.a(yr8VarArr[i4]);
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                h87.c(builderA, remoteInput);
            }
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        k87.a(builderA, z);
        bundle2.putInt("android.support.action.semanticAction", i3);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            m87.b(builderA, i3);
        }
        if (i5 >= 29) {
            n87.c(builderA, a77Var.g);
        }
        if (i5 >= 31) {
            o87.a(builderA, a77Var.k);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", a77Var.e);
        h87.b(builderA, bundle2);
        h87.a((Notification.Builder) this.e, h87.d(builderA));
    }

    public int e(String str) throws com.google.android.exoplayer2.util.GlUtil$GlException, GlUtil$GlException {
        int i2 = this.a;
        int i3 = this.b;
        switch (i2) {
            case 2:
                int iGlGetAttribLocation = GLES20.glGetAttribLocation(i3, str);
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                yk7.l();
                return iGlGetAttribLocation;
            default:
                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(i3, str);
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                in7.n();
                return iGlGetAttribLocation2;
        }
    }

    public cz6 f() {
        InputStream errorStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.d;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        if (errorStream == null) {
            return null;
        }
        return new cz6(this, errorStream);
    }

    public boolean g(rha rhaVar, int i2) {
        return rhaVar != null && Objects.equals(((ms8[]) this.d)[i2], ((ms8[]) rhaVar.d)[i2]) && Objects.equals(((fg3[]) this.e)[i2], ((fg3[]) rhaVar.e)[i2]);
    }

    public boolean h(rha rhaVar, int i2) {
        return rhaVar != null && iya.a(((ns8[]) this.d)[i2], ((ns8[]) rhaVar.d)[i2]) && iya.a(((gg3[]) this.e)[i2], ((gg3[]) rhaVar.e)[i2]);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0143  */
    @Override // defpackage.y89
    public void i(gl7 gl7Var) {
        sda sdaVar;
        sda sdaVar2;
        SparseArray sparseArray;
        int i2;
        int i3;
        char c;
        SparseArray sparseArray2 = (SparseArray) this.e;
        SparseIntArray sparseIntArray = (SparseIntArray) this.f;
        b31 b31Var = (b31) this.d;
        bla blaVar = (bla) this.c;
        SparseArray sparseArray3 = blaVar.f364h;
        SparseBooleanArray sparseBooleanArray = blaVar.f365i;
        ec2 ec2Var = blaVar.f;
        List list = blaVar.c;
        int i4 = blaVar.a;
        if (gl7Var.t() != 2) {
            return;
        }
        int i5 = 0;
        if (i4 == 1 || i4 == 2 || blaVar.n == 1) {
            sdaVar = (sda) list.get(0);
        } else {
            sdaVar = new sda(((sda) list.get(0)).d());
            list.add(sdaVar);
        }
        if ((gl7Var.t() & 128) == 0) {
            return;
        }
        gl7Var.G(1);
        int iZ = gl7Var.z();
        gl7Var.G(3);
        gl7Var.e(b31Var.d, 0, 2);
        b31Var.q(0);
        b31Var.t(3);
        blaVar.t = b31Var.i(13);
        gl7Var.e(b31Var.d, 0, 2);
        b31Var.q(0);
        b31Var.t(4);
        gl7Var.G(b31Var.i(12));
        if (i4 == 2 && blaVar.r == null) {
            gla glaVarA = ec2Var.a(21, new b17(21, null, 0, null, jya.c));
            blaVar.r = glaVarA;
            if (glaVarA != null) {
                glaVarA.k(sdaVar, blaVar.m, new fla(iZ, 21, 8192, 0));
            }
        }
        sparseArray2.clear();
        sparseIntArray.clear();
        int iA = gl7Var.a();
        while (iA > 0) {
            gl7Var.e(b31Var.d, i5, 5);
            b31Var.q(i5);
            int i6 = b31Var.i(8);
            b31Var.t(3);
            int i7 = b31Var.i(13);
            b31Var.t(4);
            int i8 = b31Var.i(12);
            int i9 = gl7Var.b;
            int i10 = i9 + i8;
            int i11 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            int iT = 0;
            while (true) {
                if (gl7Var.b >= i10) {
                    i3 = iA;
                    break;
                }
                int iT2 = gl7Var.t();
                i3 = iA;
                int iT3 = gl7Var.b + gl7Var.t();
                if (iT3 > i10) {
                    break;
                }
                b31 b31Var2 = b31Var;
                if (iT2 == 5) {
                    long jV = gl7Var.v();
                    if (jV == 1094921523) {
                        i11 = 129;
                    } else if (jV == 1161904947) {
                        i11 = 135;
                    } else if (jV == 1094921524) {
                        i11 = 172;
                    } else if (jV == 1212503619) {
                        i11 = 36;
                    }
                } else if (iT2 == 106) {
                    iT3 = iT3;
                    i11 = 129;
                } else if (iT2 == 122) {
                    i11 = 135;
                    iT3 = iT3;
                } else if (iT2 == 127) {
                    int iT4 = gl7Var.t();
                    if (iT4 == 21) {
                        i11 = 172;
                    } else if (iT4 == 14) {
                        i11 = 136;
                    } else if (iT4 == 33) {
                        i11 = 139;
                    }
                } else if (iT2 == 123) {
                    i11 = 138;
                } else if (iT2 == 10) {
                    iT3 = iT3;
                    strTrim = gl7Var.r(3, StandardCharsets.UTF_8).trim();
                    iT = gl7Var.t();
                } else if (iT2 == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (gl7Var.b < iT3) {
                        String strTrim2 = gl7Var.r(3, StandardCharsets.UTF_8).trim();
                        gl7Var.t();
                        sda sdaVar3 = sdaVar;
                        byte[] bArr = new byte[4];
                        gl7Var.e(bArr, 0, 4);
                        arrayList2.add(new dla(strTrim2, bArr));
                        sdaVar = sdaVar3;
                        iT3 = iT3;
                        iZ = iZ;
                    }
                    iT3 = iT3;
                    iZ = iZ;
                    sdaVar = sdaVar;
                    arrayList = arrayList2;
                    i11 = 89;
                } else {
                    iT3 = iT3;
                    iZ = iZ;
                    sdaVar = sdaVar;
                    if (iT2 == 111) {
                        i11 = 257;
                    }
                }
                gl7Var.G(iT3 - gl7Var.b);
                sdaVar = sdaVar;
                iA = i3;
                b31Var = b31Var2;
                iZ = iZ;
            }
            b31 b31Var3 = b31Var;
            int i12 = iZ;
            sda sdaVar4 = sdaVar;
            gl7Var.F(i10);
            b17 b17Var = new b17(i11, strTrim, iT, arrayList, Arrays.copyOfRange(gl7Var.a, i9, i10));
            if (i6 == 6 || i6 == 5) {
                i6 = i11;
            }
            int i13 = i3 - (i8 + 5);
            int i14 = i4 == 2 ? i6 : i7;
            if (sparseBooleanArray.get(i14)) {
                c = 21;
            } else {
                c = 21;
                gla glaVarA2 = (i4 == 2 && i6 == 21) ? blaVar.r : ec2Var.a(i6, b17Var);
                if (i4 != 2 || i7 < sparseIntArray.get(i14, 8192)) {
                    sparseIntArray.put(i14, i7);
                    sparseArray2.put(i14, glaVarA2);
                }
            }
            iA = i13;
            sdaVar = sdaVar4;
            b31Var = b31Var3;
            iZ = i12;
            i5 = 0;
        }
        int i15 = iZ;
        sda sdaVar5 = sdaVar;
        int size = sparseIntArray.size();
        int i16 = 0;
        while (i16 < size) {
            int iKeyAt = sparseIntArray.keyAt(i16);
            int iValueAt = sparseIntArray.valueAt(i16);
            sparseBooleanArray.put(iKeyAt, true);
            blaVar.j.put(iValueAt, true);
            gla glaVar = (gla) sparseArray2.valueAt(i16);
            if (glaVar != null) {
                if (glaVar != blaVar.r) {
                    i2 = i15;
                    sdaVar2 = sdaVar5;
                    glaVar.k(sdaVar2, blaVar.m, new fla(i2, iKeyAt, 8192, 0));
                } else {
                    sdaVar2 = sdaVar5;
                    i2 = i15;
                }
                sparseArray = sparseArray3;
                sparseArray.put(iValueAt, glaVar);
            } else {
                sdaVar2 = sdaVar5;
                sparseArray = sparseArray3;
                i2 = i15;
            }
            i16++;
            sparseArray3 = sparseArray;
            i15 = i2;
            sdaVar5 = sdaVar2;
        }
        SparseArray sparseArray4 = sparseArray3;
        if (i4 == 2) {
            if (blaVar.o) {
                return;
            }
            blaVar.m.endTracks();
            blaVar.n = 0;
            blaVar.o = true;
            return;
        }
        sparseArray4.remove(this.b);
        int i17 = i4 == 1 ? 0 : blaVar.n - 1;
        blaVar.n = i17;
        if (i17 == 0) {
            blaVar.m.endTracks();
            blaVar.o = true;
        }
    }

    public boolean l(int i2) {
        switch (this.a) {
            case 0:
                return ((ms8[]) this.d)[i2] != null;
            default:
                return ((ns8[]) this.d)[i2] != null;
        }
    }

    @Override // defpackage.z89
    public void j(tda tdaVar, gi3 gi3Var, fla flaVar) {
    }

    @Override // defpackage.y89
    public void k(sda sdaVar, fi3 fi3Var, fla flaVar) {
    }

    public rha(HttpURLConnection httpURLConnection) throws IOException {
        this.a = 4;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        this.d = httpURLConnection;
        int responseCode = httpURLConnection.getResponseCode();
        this.b = responseCode == -1 ? 0 : responseCode;
        this.e = httpURLConnection.getResponseMessage();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                for (String str : entry.getValue()) {
                    if (str != null) {
                        arrayList.add(key);
                        arrayList2.add(str);
                    }
                }
            }
        }
    }

    public /* synthetic */ rha(Object obj, Object obj2, byte[] bArr, Object[] objArr, int i2, int i3) {
        this.a = i3;
        this.d = obj;
        this.e = obj2;
        this.f = bArr;
        this.c = objArr;
        this.b = i2;
    }

    public rha(ns8[] ns8VarArr, gg3[] gg3VarArr, yha yhaVar, h76 h76Var) {
        this.a = 1;
        this.d = ns8VarArr;
        this.e = (gg3[]) gg3VarArr.clone();
        this.f = yhaVar;
        this.c = h76Var;
        this.b = ns8VarArr.length;
    }

    public rha(String str, String str2, int i2) throws com.google.android.exoplayer2.util.GlUtil$GlException, GlUtil$GlException {
        this.a = i2;
        int i3 = 11;
        switch (i2) {
            case 3:
                int iGlCreateProgram = GLES20.glCreateProgram();
                this.b = iGlCreateProgram;
                in7.n();
                d(iGlCreateProgram, 35633, str);
                d(iGlCreateProgram, 35632, str2);
                GLES20.glLinkProgram(iGlCreateProgram);
                int[] iArr = {0};
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                in7.o("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram), iArr[0] == 1);
                GLES20.glUseProgram(iGlCreateProgram);
                this.f = new HashMap();
                int[] iArr2 = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
                this.d = new ck6[iArr2[0]];
                int i4 = 0;
                while (i4 < iArr2[0]) {
                    int i5 = this.b;
                    int[] iArr3 = new int[1];
                    GLES20.glGetProgramiv(i5, 35722, iArr3, 0);
                    int i6 = iArr3[0];
                    byte[] bArr = new byte[i6];
                    int i7 = i4;
                    GLES20.glGetActiveAttrib(i5, i7, i6, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
                    for (int i8 = 0; i8 < i6; i8++) {
                        if (bArr[i8] == 0) {
                            i6 = i8;
                            break;
                        }
                    }
                    String str3 = new String(bArr, 0, i6);
                    GLES20.glGetAttribLocation(i5, str3);
                    ck6 ck6Var = new ck6(i3);
                    ((ck6[]) this.d)[i7] = ck6Var;
                    ((HashMap) this.f).put(str3, ck6Var);
                    i4 = i7 + 1;
                }
                this.c = new HashMap();
                int[] iArr4 = new int[1];
                GLES20.glGetProgramiv(this.b, 35718, iArr4, 0);
                this.e = new ds8[iArr4[0]];
                int i9 = 0;
                while (i9 < iArr4[0]) {
                    int i10 = this.b;
                    int[] iArr5 = new int[1];
                    GLES20.glGetProgramiv(i10, 35719, iArr5, 0);
                    int i11 = iArr5[0];
                    byte[] bArr2 = new byte[i11];
                    int i12 = i9;
                    GLES20.glGetActiveUniform(i10, i12, i11, new int[1], 0, new int[1], 0, new int[1], 0, bArr2, 0);
                    for (int i13 = 0; i13 < i11; i13++) {
                        if (bArr2[i13] == 0) {
                            i11 = i13;
                            break;
                        }
                    }
                    String str4 = new String(bArr2, 0, i11);
                    GLES20.glGetUniformLocation(i10, str4);
                    ds8 ds8Var = new ds8(i3);
                    ((ds8[]) this.e)[i12] = ds8Var;
                    ((HashMap) this.c).put(str4, ds8Var);
                    i9 = i12 + 1;
                }
                in7.n();
                break;
            default:
                int iGlCreateProgram2 = GLES20.glCreateProgram();
                this.b = iGlCreateProgram2;
                yk7.l();
                c(iGlCreateProgram2, 35633, str);
                c(iGlCreateProgram2, 35632, str2);
                GLES20.glLinkProgram(iGlCreateProgram2);
                int[] iArr6 = {0};
                GLES20.glGetProgramiv(iGlCreateProgram2, 35714, iArr6, 0);
                yk7.m("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram2), iArr6[0] == 1);
                GLES20.glUseProgram(iGlCreateProgram2);
                this.f = new HashMap();
                int[] iArr7 = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram2, 35721, iArr7, 0);
                this.d = new h36[iArr7[0]];
                int i14 = 0;
                while (i14 < iArr7[0]) {
                    int i15 = this.b;
                    int[] iArr8 = new int[1];
                    GLES20.glGetProgramiv(i15, 35722, iArr8, 0);
                    int i16 = iArr8[0];
                    byte[] bArr3 = new byte[i16];
                    int i17 = i14;
                    GLES20.glGetActiveAttrib(i15, i17, i16, new int[1], 0, new int[1], 0, new int[1], 0, bArr3, 0);
                    for (int i18 = 0; i18 < i16; i18++) {
                        if (bArr3[i18] == 0) {
                            i16 = i18;
                            break;
                        }
                    }
                    String str5 = new String(bArr3, 0, i16);
                    GLES20.glGetAttribLocation(i15, str5);
                    h36 h36Var = new h36(i3);
                    ((h36[]) this.d)[i17] = h36Var;
                    ((HashMap) this.f).put(str5, h36Var);
                    i14 = i17 + 1;
                }
                this.c = new HashMap();
                int[] iArr9 = new int[1];
                GLES20.glGetProgramiv(this.b, 35718, iArr9, 0);
                this.e = new bs8[iArr9[0]];
                int i19 = 0;
                while (i19 < iArr9[0]) {
                    int i20 = this.b;
                    int[] iArr10 = new int[1];
                    GLES20.glGetProgramiv(i20, 35719, iArr10, 0);
                    int i21 = iArr10[0];
                    byte[] bArr4 = new byte[i21];
                    int i22 = i19;
                    GLES20.glGetActiveUniform(i20, i22, i21, new int[1], 0, new int[1], 0, new int[1], 0, bArr4, 0);
                    for (int i23 = 0; i23 < i21; i23++) {
                        if (bArr4[i23] == 0) {
                            i21 = i23;
                            break;
                        }
                    }
                    String str6 = new String(bArr4, 0, i21);
                    GLES20.glGetUniformLocation(i20, str6);
                    bs8 bs8Var = new bs8(i3);
                    ((bs8[]) this.e)[i22] = bs8Var;
                    ((HashMap) this.c).put(str6, bs8Var);
                    i19 = i22 + 1;
                }
                yk7.l();
                break;
        }
    }

    public rha(ms8[] ms8VarArr, fg3[] fg3VarArr, zha zhaVar, Object obj) {
        this.a = 0;
        bxb.h(ms8VarArr.length == fg3VarArr.length);
        this.d = ms8VarArr;
        this.e = (fg3[]) fg3VarArr.clone();
        this.f = zhaVar;
        this.c = obj;
        this.b = ms8VarArr.length;
    }

    public rha(cla claVar, int i2) {
        this.a = 7;
        this.c = claVar;
        this.d = new b31(new byte[5], 5, 3, (byte) 0);
        this.e = new SparseArray();
        this.f = new SparseIntArray();
        this.b = i2;
    }

    public rha(bla blaVar, int i2) {
        this.a = 6;
        this.c = blaVar;
        this.d = new b31(new byte[5], 5, 2, (byte) 0);
        this.e = new SparseArray();
        this.f = new SparseIntArray();
        this.b = i2;
    }
}
