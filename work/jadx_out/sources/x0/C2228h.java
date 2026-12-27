package x0;

import android.content.Context;
import androidx.lifecycle.G;
import com.google.android.gms.ads.internal.util.p;
import w0.InterfaceC2175b;

/* renamed from: x0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2228h implements InterfaceC2175b, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final Context f25010k;

    /* renamed from: l, reason: collision with root package name */
    public final String f25011l;

    /* renamed from: m, reason: collision with root package name */
    public final p f25012m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f25013n;

    /* renamed from: o, reason: collision with root package name */
    public final v4.e f25014o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f25015p;

    public C2228h(Context context, String str, p pVar, boolean z5) {
        I4.d.e(context, "context");
        I4.d.e(pVar, "callback");
        this.f25010k = context;
        this.f25011l = str;
        this.f25012m = pVar;
        this.f25013n = z5;
        this.f25014o = new v4.e(new G(2, this));
    }

    public final C2227g a() {
        return (C2227g) this.f25014o.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f25014o.f24396l != v4.f.f24399c) {
            a().close();
        }
    }

    @Override // w0.InterfaceC2175b
    public final void setWriteAheadLoggingEnabled(boolean z5) {
        if (this.f25014o.f24396l != v4.f.f24399c) {
            C2227g a6 = a();
            I4.d.e(a6, "sQLiteOpenHelper");
            a6.setWriteAheadLoggingEnabled(z5);
        }
        this.f25015p = z5;
    }

    @Override // w0.InterfaceC2175b
    public final C2223c v() {
        return a().a(true);
    }
}
