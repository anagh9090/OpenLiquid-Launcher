package com.luutinhit.launcher6;

import android.graphics.Bitmap;

/* renamed from: com.luutinhit.launcher6.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1654u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurScreenLayout f19152a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19153b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f19154c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19155d;
    public final /* synthetic */ boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19156f;
    public final /* synthetic */ int g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ DragLayer f19157h;

    public /* synthetic */ C1654u(BlurScreenLayout blurScreenLayout, int i6, Bitmap bitmap, int i7, boolean z5, int i8, int i9, DragLayer dragLayer) {
        this.f19152a = blurScreenLayout;
        this.f19153b = i6;
        this.f19154c = bitmap;
        this.f19155d = i7;
        this.e = z5;
        this.f19156f = i8;
        this.g = i9;
        this.f19157h = dragLayer;
    }

    public final void a(boolean z5) {
        BlurScreenLayout blurScreenLayout = this.f19152a;
        int i6 = this.f19153b;
        Bitmap bitmap = this.f19154c;
        int i7 = this.f19155d;
        boolean z6 = this.e;
        int i8 = this.f19156f;
        int i9 = this.g;
        DragLayer dragLayer = this.f19157h;
        if (i6 != blurScreenLayout.f16533I) {
            BlurScreenLayout.z(bitmap);
        } else if (z5) {
            blurScreenLayout.G(i6, i7, new C(bitmap, 1, i8, i9), z6);
        } else {
            BlurScreenLayout.z(bitmap);
            blurScreenLayout.n(dragLayer, i6, i7, z6);
        }
    }
}
