package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.z8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1514z8 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1470y8 f15747a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f15748b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f15749c;

    /* renamed from: d, reason: collision with root package name */
    public final double f15750d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15751f;

    /* JADX WARN: Can't wrap try/catch for region: R(18:1|(2:2|3)|(15:5|6|7|8|9|10|11|12|13|14|15|16|17|18|19)|30|6|7|8|9|10|11|12|13|14|15|16|17|18|19) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        E1.k.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
    
        E1.k.f();
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
    
        E1.k.f();
        r0 = 1.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0022, code lost:
    
        E1.k.f();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1514z8(InterfaceC1470y8 interfaceC1470y8) {
        Drawable drawable;
        InterfaceC1722a c6;
        this.f15747a = interfaceC1470y8;
        Uri uri = null;
        try {
            c6 = interfaceC1470y8.c();
        } catch (RemoteException unused) {
            E1.k.f();
        }
        if (c6 != null) {
            drawable = (Drawable) d2.b.U2(c6);
            this.f15748b = drawable;
            uri = this.f15747a.a();
            this.f15749c = uri;
            double d6 = this.f15747a.e();
            this.f15750d = d6;
            int i6 = -1;
            int i7 = this.f15747a.j();
            this.e = i7;
            i6 = this.f15747a.f();
            this.f15751f = i6;
        }
        drawable = null;
        this.f15748b = drawable;
        uri = this.f15747a.a();
        this.f15749c = uri;
        double d62 = this.f15747a.e();
        this.f15750d = d62;
        int i62 = -1;
        int i72 = this.f15747a.j();
        this.e = i72;
        i62 = this.f15747a.f();
        this.f15751f = i62;
    }
}
