package com.newleaf.app.android.victor.player.dialog;

import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.ei1;
import defpackage.j2b;
import defpackage.k5b;
import defpackage.l5b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.rv;
import defpackage.tp4;
import defpackage.tv;
import defpackage.wi;
import defpackage.ws1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.dialog.PlayerContainerDialog$doPlaybackFallbackStrategy$1", f = "PlayerContainerDialog.kt", i = {0, 0, 0, 0}, l = {887}, m = "invokeSuspend", n = {"videoViewHolder", "countNum", "waitTime", "delayUnit"}, nl = {888}, s = {"L$0", "L$1", "I$0", "J$0"}, v = 2)
final class PlayerContainerDialog$doPlaybackFallbackStrategy$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $mCurrentPosition;
    final /* synthetic */ int $mNextPosition;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerDialog$doPlaybackFallbackStrategy$1(a aVar, int i2, int i3, Continuation<? super PlayerContainerDialog$doPlaybackFallbackStrategy$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$mCurrentPosition = i2;
        this.$mNextPosition = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerDialog$doPlaybackFallbackStrategy$1(this.this$0, this.$mCurrentPosition, this.$mNextPosition, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerDialog$doPlaybackFallbackStrategy$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00dc A[Catch: all -> 0x0023, Exception -> 0x0026, CancellationException -> 0x0029, Merged into TryCatch #0 {all -> 0x0023, CancellationException -> 0x0029, Exception -> 0x0026, blocks: (B:6:0x001e, B:44:0x00b0, B:35:0x0088, B:37:0x0091, B:39:0x009b, B:41:0x009f, B:45:0x00b6, B:47:0x00be, B:50:0x00ca, B:52:0x00dc, B:55:0x00e2, B:58:0x011d, B:61:0x0124, B:63:0x012a, B:65:0x0130, B:67:0x0136, B:71:0x0189, B:73:0x01af, B:75:0x01b4, B:77:0x01ba, B:81:0x01e4, B:83:0x01f9, B:86:0x01ff, B:87:0x0214, B:17:0x0035, B:19:0x004c, B:22:0x0052, B:24:0x005a, B:27:0x0065, B:29:0x0072), top: B:93:0x000e }, TRY_LEAVE] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2 A[Catch: all -> 0x0023, Exception -> 0x0026, CancellationException -> 0x0029, Merged into TryCatch #0 {all -> 0x0023, CancellationException -> 0x0029, Exception -> 0x0026, blocks: (B:6:0x001e, B:44:0x00b0, B:35:0x0088, B:37:0x0091, B:39:0x009b, B:41:0x009f, B:45:0x00b6, B:47:0x00be, B:50:0x00ca, B:52:0x00dc, B:55:0x00e2, B:58:0x011d, B:61:0x0124, B:63:0x012a, B:65:0x0130, B:67:0x0136, B:71:0x0189, B:73:0x01af, B:75:0x01b4, B:77:0x01ba, B:81:0x01e4, B:83:0x01f9, B:86:0x01ff, B:87:0x0214, B:17:0x0035, B:19:0x004c, B:22:0x0052, B:24:0x005a, B:27:0x0065, B:29:0x0072), top: B:93:0x000e }, TRY_ENTER, TRY_LEAVE] */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135  */
    /* JADX WARN: Code duplicated, block: B:73:0x01af A[Catch: all -> 0x0023, Exception -> 0x0026, CancellationException -> 0x0029, Merged into TryCatch #0 {all -> 0x0023, CancellationException -> 0x0029, Exception -> 0x0026, blocks: (B:6:0x001e, B:44:0x00b0, B:35:0x0088, B:37:0x0091, B:39:0x009b, B:41:0x009f, B:45:0x00b6, B:47:0x00be, B:50:0x00ca, B:52:0x00dc, B:55:0x00e2, B:58:0x011d, B:61:0x0124, B:63:0x012a, B:65:0x0130, B:67:0x0136, B:71:0x0189, B:73:0x01af, B:75:0x01b4, B:77:0x01ba, B:81:0x01e4, B:83:0x01f9, B:86:0x01ff, B:87:0x0214, B:17:0x0035, B:19:0x004c, B:22:0x0052, B:24:0x005a, B:27:0x0065, B:29:0x0072), top: B:93:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, hd0, k5b] */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, k5b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ad -> B:44:0x00b0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Ref$IntRef ref$IntRef;
        int i2;
        long j;
        ?? M;
        EpisodeEntity episodeEntity;
        String str;
        String chapter_id;
        PlayInfo playInfoH;
        String playURL;
        int i3;
        l5b l5bVar;
        k5b k5bVarA;
        String strH;
        BackupInfo backupInfo;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        try {
            if (i4 == 0) {
                b.b(obj);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                ?? M2 = tv.m(this.this$0.d.getPlayerListView(), this.$mCurrentPosition);
                ref$ObjectRef2.element = M2;
                if (M2 == 0) {
                    Unit unit = Unit.a;
                    rv.S("PlayView", "[Fallback] doPlaybackFallbackStrategy exit");
                    return unit;
                }
                if (this.this$0.b.j1) {
                    rv.C("PlayView", "[Fallback] current user x264 backup stream");
                    Unit unit2 = Unit.a;
                    rv.S("PlayView", "[Fallback] doPlaybackFallbackStrategy exit");
                    return unit2;
                }
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                wi wiVar = ((k5b) ref$ObjectRef2.element).c;
                ref$ObjectRef = ref$ObjectRef2;
                ref$IntRef = ref$IntRef2;
                i2 = wiVar != null ? wiVar.m.n : false ? 30 : 25;
                j = 200;
                if (this.this$0.b.b1 || ((k5b) ref$ObjectRef.element).j() != 5 || ref$IntRef.element > i2) {
                    if (this.this$0.b.b1 && ((k5b) ref$ObjectRef.element).j() == 5) {
                        M = tv.m(this.this$0.d.getPlayerListView(), this.$mCurrentPosition);
                        ref$ObjectRef.element = M;
                        if (M == 0) {
                            Unit unit3 = Unit.a;
                            rv.S("PlayView", "[Fallback] doPlaybackFallbackStrategy exit");
                            return unit3;
                        }
                        a aVar = this.this$0;
                        int i5 = this.$mCurrentPosition;
                        aVar.b.d1 = true;
                        aVar.b.j1 = true;
                        h hVar = aVar.b;
                        hVar.H1.f2230i = true;
                        hVar.W0 = Boxing.boxInt(540);
                        tp4.b(aVar.d.getR(), Boxing.boxFloat(1.0f), null, 2);
                        h hVar2 = aVar.b;
                        hVar2.Y0 = 1.0f;
                        hVar2.C();
                        h hVar3 = aVar.b;
                        com.newleaf.app.android.victor.player.realPlayer.b bVar = hVar3.H1;
                        episodeEntity = hVar3.F;
                        str = "";
                        if (episodeEntity != null || (chapter_id = episodeEntity.getChapter_id()) == null) {
                            chapter_id = "";
                        }
                        playInfoH = bVar.h(chapter_id);
                        if (playInfoH != null || (backupInfo = playInfoH.getBackupInfo()) == null) {
                            playURL = null;
                        } else {
                            playURL = backupInfo.getPlayURL();
                        }
                        a.a(aVar, String.valueOf(playURL));
                        rv.C("PlayView", "[Fallback] updatePlay url begin user low H264 cur=" + i5);
                        M.u(aVar.b.G1);
                        M.m(Boxing.boxFloat(aVar.b.Y0), Boxing.boxLong(aVar.d.getPlayerPositionTime()), true);
                        h hVar4 = aVar.b;
                        M.c("Fallback.needPrepare", hVar4.G1, playInfoH, hVar4.Z0, hVar4.W0, hVar4.j1);
                        i3 = this.$mNextPosition;
                        if (i3 != this.$mCurrentPosition && i3 != -1) {
                            rv.C("PlayView", "[Fallback] updatePlay url begin user low H264 next=" + i3);
                            c0 c0VarFindViewHolderForAdapterPosition = this.this$0.d.getPlayerListView().findViewHolderForAdapterPosition(this.$mNextPosition);
                            l5bVar = c0VarFindViewHolderForAdapterPosition instanceof l5b ? (l5b) c0VarFindViewHolderForAdapterPosition : null;
                            if (l5bVar != null && (k5bVarA = l5bVar.a()) != null) {
                                a aVar2 = this.this$0;
                                k5bVarA.u(aVar2.b.G1);
                                k5bVarA.m(Boxing.boxFloat(aVar2.b.Y0), Boxing.boxLong(0L), true);
                                h hVar5 = aVar2.b;
                                ei1 ei1Var = hVar5.G1;
                                com.newleaf.app.android.victor.player.realPlayer.b bVar2 = hVar5.H1;
                                strH = k5bVarA.h();
                                if (strH == null) {
                                    str = strH;
                                }
                                PlayInfo playInfoH2 = bVar2.h(str);
                                h hVar6 = aVar2.b;
                                k5bVarA.c("Fallback.needPrepare", ei1Var, playInfoH2, hVar6.Z0, hVar6.W0, hVar6.j1);
                            }
                        }
                    }
                    Unit unit4 = Unit.a;
                    rv.S("PlayView", "[Fallback] doPlaybackFallbackStrategy exit");
                    return unit4;
                }
                this.L$0 = ref$ObjectRef;
                this.L$1 = ref$IntRef;
                this.I$0 = i2;
                this.J$0 = j;
                this.label = 1;
                if (l8c.e(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.a;
            }
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.J$0;
            i2 = this.I$0;
            ref$IntRef = (Ref$IntRef) this.L$1;
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            b.b(obj);
            ref$IntRef.element++;
            if (this.this$0.b.b1) {
            }
            if (this.this$0.b.b1) {
                M = tv.m(this.this$0.d.getPlayerListView(), this.$mCurrentPosition);
                ref$ObjectRef.element = M;
                if (M == 0) {
                    Unit unit5 = Unit.a;
                    rv.S("PlayView", "[Fallback] doPlaybackFallbackStrategy exit");
                    return unit5;
                }
                a aVar3 = this.this$0;
                int i6 = this.$mCurrentPosition;
                aVar3.b.d1 = true;
                aVar3.b.j1 = true;
                h hVar7 = aVar3.b;
                hVar7.H1.f2230i = true;
                hVar7.W0 = Boxing.boxInt(540);
                tp4.b(aVar3.d.getR(), Boxing.boxFloat(1.0f), null, 2);
                h hVar8 = aVar3.b;
                hVar8.Y0 = 1.0f;
                hVar8.C();
                h hVar9 = aVar3.b;
                com.newleaf.app.android.victor.player.realPlayer.b bVar3 = hVar9.H1;
                episodeEntity = hVar9.F;
                str = "";
                if (episodeEntity != null) {
                    chapter_id = "";
                } else {
                    chapter_id = "";
                }
                playInfoH = bVar3.h(chapter_id);
                if (playInfoH != null) {
                    playURL = null;
                } else {
                    playURL = null;
                }
                a.a(aVar3, String.valueOf(playURL));
                rv.C("PlayView", "[Fallback] updatePlay url begin user low H264 cur=" + i6);
                M.u(aVar3.b.G1);
                M.m(Boxing.boxFloat(aVar3.b.Y0), Boxing.boxLong(aVar3.d.getPlayerPositionTime()), true);
                h hVar10 = aVar3.b;
                M.c("Fallback.needPrepare", hVar10.G1, playInfoH, hVar10.Z0, hVar10.W0, hVar10.j1);
                i3 = this.$mNextPosition;
                if (i3 != this.$mCurrentPosition) {
                    rv.C("PlayView", "[Fallback] updatePlay url begin user low H264 next=" + i3);
                    c0 c0VarFindViewHolderForAdapterPosition2 = this.this$0.d.getPlayerListView().findViewHolderForAdapterPosition(this.$mNextPosition);
                    if (c0VarFindViewHolderForAdapterPosition2 instanceof l5b) {
                    }
                    if (l5bVar != null) {
                        a aVar4 = this.this$0;
                        k5bVarA.u(aVar4.b.G1);
                        k5bVarA.m(Boxing.boxFloat(aVar4.b.Y0), Boxing.boxLong(0L), true);
                        h hVar11 = aVar4.b;
                        ei1 ei1Var2 = hVar11.G1;
                        com.newleaf.app.android.victor.player.realPlayer.b bVar4 = hVar11.H1;
                        strH = k5bVarA.h();
                        if (strH == null) {
                            str = strH;
                        }
                        PlayInfo playInfoH3 = bVar4.h(str);
                        h hVar12 = aVar4.b;
                        k5bVarA.c("Fallback.needPrepare", ei1Var2, playInfoH3, hVar12.Z0, hVar12.W0, hVar12.j1);
                    }
                }
                return Unit.a;
            }
            Unit unit6 = Unit.a;
            rv.S("PlayView", "[Fallback] doPlaybackFallbackStrategy exit");
            return unit6;
        } catch (CancellationException e) {
            e.printStackTrace();
            rv.C("PlayView", "[Fallback] PlaybackFallbackStrategy," + Unit.a);
        } catch (Exception e2) {
            rv.C("PlayView", "[Fallback] PlaybackFallbackStrategy error " + e2);
        } finally {
            rv.S("PlayView", "[Fallback] doPlaybackFallbackStrategy exit");
        }
    }
}
