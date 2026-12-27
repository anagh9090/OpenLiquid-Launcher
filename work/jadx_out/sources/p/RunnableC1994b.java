package p;

import android.net.Uri;
import android.os.Bundle;

/* renamed from: p.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1994b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23375k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Uri f23376l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f23377m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bundle f23378n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ BinderC1995c f23379o;

    public RunnableC1994b(BinderC1995c binderC1995c, int i6, Uri uri, boolean z5, Bundle bundle) {
        this.f23379o = binderC1995c;
        this.f23375k = i6;
        this.f23376l = uri;
        this.f23377m = z5;
        this.f23378n = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23379o.f23382l.f(this.f23375k, this.f23376l, this.f23377m, this.f23378n);
    }
}
