package Y1;

import A1.p;
import U1.g;
import U1.h;
import V1.o;
import W1.AbstractC0144i;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.media.session.i;
import com.luutinhit.launcher6.Launcher;
import q2.C2026a;

/* loaded from: classes.dex */
public final class b extends i {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4107i;

    @Override // android.support.v4.media.session.i
    public U1.c c(Context context, Looper looper, p pVar, Object obj, g gVar, h hVar) {
        switch (this.f4107i) {
            case 2:
                return new j2.h(context, looper, (o) gVar, (o) hVar, pVar);
            case 3:
                pVar.getClass();
                Integer num = (Integer) pVar.f57p;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new C2026a(context, looper, pVar, bundle, gVar, hVar);
            case 4:
                obj.getClass();
                throw new ClassCastException();
            default:
                return super.c(context, looper, pVar, obj, gVar, hVar);
        }
    }

    @Override // android.support.v4.media.session.i
    public U1.c d(Context context, Looper looper, p pVar, Object obj, o oVar, o oVar2) {
        switch (this.f4107i) {
            case 0:
                return new d(context, looper, pVar, (W1.o) obj, oVar, oVar2);
            case 1:
                return new AbstractC0144i(context, looper, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, pVar, oVar, oVar2);
            default:
                return super.d(context, looper, pVar, obj, oVar, oVar2);
        }
    }
}
