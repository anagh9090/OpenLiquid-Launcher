package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.TextureView;

/* renamed from: com.google.android.gms.internal.ads.Md, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0329Md extends TextureView implements InterfaceC0395Xd {

    /* renamed from: k, reason: collision with root package name */
    public final C0365Sd f9335k;

    /* renamed from: l, reason: collision with root package name */
    public final C0401Yd f9336l;

    public AbstractC0329Md(Context context) {
        super(context);
        this.f9335k = new C0365Sd();
        this.f9336l = new C0401Yd(context, this);
    }

    public void B(int i6) {
    }

    public void C(int i6) {
    }

    public void D(int i6) {
    }

    public void a(int i6) {
    }

    public void g(int i6) {
    }

    public void h(String str, String[] strArr, Integer num) {
        w(str);
    }

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int n();

    public abstract long o();

    public abstract long p();

    public abstract long q();

    public abstract String r();

    public abstract void s();

    public abstract void t();

    public abstract void u(int i6);

    public abstract void v(C0347Pd c0347Pd);

    public abstract void w(String str);

    public abstract void x();

    public abstract void y(float f6, float f7);

    public Integer z() {
        return null;
    }
}
