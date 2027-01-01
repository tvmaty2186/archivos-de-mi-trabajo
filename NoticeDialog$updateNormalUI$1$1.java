package com.newleaf.app.android.victor.dialog;

import android.content.Context;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.opensource.svgaplayer.SVGACache$Type;
import defpackage.b46;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ph6;
import defpackage.q29;
import defpackage.ws1;
import defpackage.x94;
import defpackage.yg4;
import java.io.File;
import java.io.FileInputStream;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.NoticeDialog$updateNormalUI$1$1", f = "NoticeDialog.kt", i = {0, 0}, l = {198}, m = "invokeSuspend", n = {"file", "fileExits"}, nl = {215}, s = {"L$0", "Z$0"}, v = 2)
final class NoticeDialog$updateNormalUI$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ NoticeDetail $detail;
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.NoticeDialog$updateNormalUI$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.NoticeDialog$updateNormalUI$1$1$1", f = "NoticeDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $file;
        final /* synthetic */ boolean $fileExits;
        int label;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, g gVar, File file, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fileExits = z;
            this.this$0 = gVar;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$fileExits, this.this$0, this.$file, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$fileExits) {
                g gVar = this.this$0;
                ph6 ph6Var = new ph6(gVar, 6);
                Set set = x94.a;
                Context context = gVar.getContext();
                context.getClass();
                FileInputStream fileInputStream = new FileInputStream(this.$file);
                SVGACache$Type sVGACache$Type = q29.a;
                String absolutePath = this.$file.getAbsolutePath();
                absolutePath.getClass();
                x94.e(context, fileInputStream, q29.b(absolutePath), ph6Var, null);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeDialog$updateNormalUI$1$1(NoticeDetail noticeDetail, g gVar, Continuation<? super NoticeDialog$updateNormalUI$1$1> continuation) {
        super(2, continuation);
        this.$detail = noticeDetail;
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeDialog$updateNormalUI$1$1(this.$detail, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeDialog$updateNormalUI$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            File file = new File(ex0.e(this.$detail.get_id()));
            boolean zExists = file.exists();
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(zExists, this.this$0, file, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(file);
            this.Z$0 = zExists;
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
