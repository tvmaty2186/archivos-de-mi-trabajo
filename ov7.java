package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.aliyun.player.IPlayer;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import io.adjoe.core.net.k1;
import io.adjoe.core.net.n;
import io.adjoe.core.net.qg;
import io.adjoe.core.net.z6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ov7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ov7(String str, long j, String str2, String str3, Context context) {
        this.a = 2;
        this.c = str;
        this.b = j;
        this.d = str2;
        this.e = str3;
        this.f = context;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01e4  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String sum_clip_id;
        int i2 = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) obj4;
                FragmentActivity fragmentActivity = (FragmentActivity) obj3;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj2;
                MovePlayer movePlayer = (MovePlayer) obj;
                a aVarJ = playerContainerFragment.J();
                long j = playerContainerFragment.r;
                ai aiVar = playerContainerFragment.t;
                InteractEntity interactEntity = aVarJ.s;
                if ((interactEntity != null && interactEntity.getIs_lock() == 1) || !((CommonActivity) fragmentActivity).x) {
                    rv.C("PlayInteract", "startPlay showGuide over but return because lock status or not resume");
                    return Unit.a;
                }
                if (playerContainerFragment.J().A != playerContainerFragment.j || playerContainerFragment.J().z) {
                    aiVar.sendEmptyMessageDelayed(1020, j);
                } else if (ref$BooleanRef.element) {
                    aiVar.sendEmptyMessageDelayed(1021, j);
                }
                InteractClipEntity interactClipEntity = playerContainerFragment.J().t;
                if (interactClipEntity != null && (sum_clip_id = interactClipEntity.getSum_clip_id()) != null) {
                    long j2 = playerContainerFragment.J().X;
                    int i3 = playerContainerFragment.J().A;
                    int i4 = playerContainerFragment.j;
                    boolean z = playerContainerFragment.J().z;
                    InteractEntity interactEntity2 = playerContainerFragment.J().s;
                    String chapter_id = interactEntity2 != null ? interactEntity2.getChapter_id() : null;
                    InteractEntity interactEntity3 = playerContainerFragment.J().s;
                    Integer numValueOf = interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null;
                    InteractPlayletEntity interactPlayletEntity = playerContainerFragment.J().r;
                    String book_id = interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null;
                    StringBuilder sb = new StringBuilder("startPlay b sum_clip_id=");
                    sb.append(sum_clip_id);
                    sb.append(",sessionId=");
                    sb.append(j2);
                    long j3 = this.b;
                    ij6.y(sb, j3, " duration =", ",mLastPosition=");
                    dv9.r(i3, i4, ",mCurPosition= ", ",isFromCache=", sb);
                    sb.append(z);
                    sb.append(",chapterId=");
                    sb.append(chapter_id);
                    sb.append(",chapterOrderId=");
                    sb.append(numValueOf);
                    sb.append(",bId=");
                    sb.append(book_id);
                    rv.S("PlayInteract", sb.toString());
                    ej ejVar = (ej) playerContainerFragment.L();
                    movePlayer.getClass();
                    String str = ejVar.o;
                    StringBuilder sb2 = new StringBuilder("startPlay duration=");
                    sb2.append(j3);
                    sb2.append(",movePlayer=");
                    sb2.append(movePlayer);
                    rv.S("PlayerCore", v10.j(sb2, ",u=", sum_clip_id, ",p=", str));
                    ejVar.n = sum_clip_id;
                    ejVar.v = false;
                    ejVar.w = false;
                    ejVar.t = false;
                    ejVar.g = 0;
                    ejVar.u = 0L;
                    if (MovePlayer.CHANGE_SOURCE != movePlayer) {
                        if (ejVar.d().getParent() != null) {
                            ViewParent parent = ejVar.d().getParent();
                            parent.getClass();
                            ((ViewGroup) parent).removeView(ejVar.d());
                        }
                        t4b t4bVar = ejVar.x;
                        if (t4bVar != null) {
                            t4bVar.m(ejVar.d(), sum_clip_id);
                        }
                    } else {
                        t4b t4bVar2 = ejVar.x;
                        if (t4bVar2 != null) {
                            t4bVar2.m(null, sum_clip_id);
                        }
                    }
                    if (Intrinsics.b(ejVar.k().getCurrentUid(), sum_clip_id)) {
                        rv.C("PlayerCore", "start Play end by resumePlay on the pause video " + ejVar.n);
                        ejVar.g();
                    } else {
                        if (j3 > 0) {
                            ejVar.k().setStartTime(j3, IPlayer.SeekMode.Accurate);
                        }
                        int i5 = aj.$EnumSwitchMapping$1[movePlayer.ordinal()];
                        if (i5 == 1) {
                            ejVar.k().moveTo(sum_clip_id);
                        } else if (i5 == 2) {
                            ejVar.k().moveToNext();
                        } else if (i5 == 3) {
                            ejVar.k().moveToPrev();
                        } else if (i5 == 4) {
                            ejVar.k().moveTo(sum_clip_id);
                        }
                        ij6.x("start play end,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
                    }
                }
                return Unit.a;
            case 1:
                k1.a((z6) obj4, (qg) obj3, (Context) obj2, this.b, (String) obj);
                return null;
            default:
                n.a((String) obj4, this.b, (String) obj3, (String) obj2, (Context) obj);
                return null;
        }
    }

    public /* synthetic */ ov7(int i2, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
    }
}
