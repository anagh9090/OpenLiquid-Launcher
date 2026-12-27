package d1;

import android.content.res.Resources;
import java.io.IOException;

/* renamed from: d1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1712f implements com.bumptech.glide.load.data.e {

    /* renamed from: k, reason: collision with root package name */
    public final Resources.Theme f21061k;

    /* renamed from: l, reason: collision with root package name */
    public final Resources f21062l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f21063m;

    /* renamed from: n, reason: collision with root package name */
    public final int f21064n;

    /* renamed from: o, reason: collision with root package name */
    public Object f21065o;

    public C1712f(Resources.Theme theme, Resources resources, InterfaceC1713g interfaceC1713g, int i6) {
        this.f21061k = theme;
        this.f21062l = resources;
        this.f21063m = interfaceC1713g;
        this.f21064n = i6;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d1.g, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return this.f21063m.a();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d1.g, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        Object obj = this.f21065o;
        if (obj != null) {
            try {
                this.f21063m.d(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        return 1;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [d1.g, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.e
    public final void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d dVar) {
        try {
            Object c6 = this.f21063m.c(this.f21064n, this.f21061k, this.f21062l);
            this.f21065o = c6;
            dVar.h(c6);
        } catch (Resources.NotFoundException e) {
            dVar.g(e);
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
    }
}
