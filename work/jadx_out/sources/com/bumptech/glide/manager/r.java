package com.bumptech.glide.manager;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import d1.C1709c;
import d1.C1721o;
import d1.InterfaceC1713g;
import d1.y;

/* loaded from: classes.dex */
public final class r implements s1.g, d1.t, InterfaceC1713g {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6872k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f6873l;

    public /* synthetic */ r(Context context, int i6) {
        this.f6872k = i6;
        this.f6873l = context;
    }

    @Override // d1.InterfaceC1713g
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // d1.InterfaceC1713g
    public Object c(int i6, Resources.Theme theme, Resources resources) {
        return resources.openRawResourceFd(i6);
    }

    @Override // d1.InterfaceC1713g
    public void d(Object obj) {
        ((AssetFileDescriptor) obj).close();
    }

    @Override // s1.g
    public Object get() {
        return (ConnectivityManager) this.f6873l.getSystemService("connectivity");
    }

    @Override // d1.t
    public d1.s w(y yVar) {
        switch (this.f6872k) {
            case 1:
                return new C1709c(this.f6873l, this);
            case 2:
                return new C1721o(this.f6873l, 0);
            case 3:
                return new C1709c(this.f6873l, yVar.b(Integer.class, AssetFileDescriptor.class));
            default:
                return new C1721o(this.f6873l, 2);
        }
    }
}
