package p;

import android.os.Bundle;

/* renamed from: p.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1993a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23371k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f23372l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Bundle f23373m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ BinderC1995c f23374n;

    public /* synthetic */ RunnableC1993a(BinderC1995c binderC1995c, String str, Bundle bundle, int i6) {
        this.f23371k = i6;
        this.f23374n = binderC1995c;
        this.f23372l = str;
        this.f23373m = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23371k) {
            case 0:
                this.f23374n.f23382l.a(this.f23372l, this.f23373m);
                return;
            default:
                this.f23374n.f23382l.e(this.f23372l, this.f23373m);
                return;
        }
    }
}
