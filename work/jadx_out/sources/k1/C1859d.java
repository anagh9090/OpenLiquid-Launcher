package k1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import q1.InterfaceC2024c;

/* renamed from: k1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1859d extends p1.b {

    /* renamed from: n, reason: collision with root package name */
    public final Handler f21973n;

    /* renamed from: o, reason: collision with root package name */
    public final int f21974o;

    /* renamed from: p, reason: collision with root package name */
    public final long f21975p;

    /* renamed from: q, reason: collision with root package name */
    public Bitmap f21976q;

    public C1859d(Handler handler, int i6, long j6) {
        this.f21973n = handler;
        this.f21974o = i6;
        this.f21975p = j6;
    }

    @Override // p1.f
    public final void e(Object obj, InterfaceC2024c interfaceC2024c) {
        this.f21976q = (Bitmap) obj;
        Handler handler = this.f21973n;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f21975p);
    }

    @Override // p1.f
    public final void j(Drawable drawable) {
        this.f21976q = null;
    }
}
